#!/usr/bin/env python3
"""풀이 명세(docs/PROBLEMS.md)와 분포(docs/DISTRIBUTION.md)를 생성한다.

사용법 (저장소 루트에서):
    python3 scripts/gen_spec.py

- 폴더 구조(src/BaekJoon/<태그>/P<번호>[_n].ext 또는 P<번호>[_n]/Main.java)를 스캔한다.
- 최초/최근 날짜는 git 이력(rename 추적)에서 가져온다. shallow clone이면
  `git fetch --unshallow` 후 실행해야 날짜가 정확하다.
- docs/tiers.json 이 있으면 티어/제목을 함께 출력한다 (scripts/fetch_tiers.py로 생성).
  없으면 각 폴더 README.md 표에 적힌 티어(예: `| G2 |`)만 사용한다.
"""
import collections
import json
import os
import re
import subprocess
import sys

ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
DOCS = os.path.join(ROOT, "docs")
BOJ_DIR = "src/BaekJoon"
PGS_DIR = "src/Programmers"
CT_DIR = "src/Coding_Test"
CODE_EXT = {"java", "py", "cpp", "c", "js", "kt", "sql"}
NAME_RX = re.compile(r"^(?:AP|P|Q|B)?(\d{4,6})(?:_([A-Za-z0-9_]+))?$")
TIER_NAMES = ["Unrated"] + [f"{t}{n}" for t in "BSGPDR" for n in (5, 4, 3, 2, 1)]
TIER_GROUP = {"B": "Bronze", "S": "Silver", "G": "Gold", "P": "Platinum", "D": "Diamond", "R": "Ruby"}
NON_TAG_DIRS = {"_Before_Tagging", "_Contest", "ROKA"}


def git_dates():
    """path -> (first_date, last_date), rename을 따라간다."""
    out = subprocess.run(
        ["git", "log", "--reverse", "--format=@@%ad", "--date=short", "--name-status", "-M", "--", "src"],
        cwd=ROOT, capture_output=True, text=True, check=True,
    ).stdout
    first, last, cur = {}, {}, None
    for line in out.splitlines():
        if line.startswith("@@"):
            cur = line[2:]
            continue
        parts = line.split("\t")
        if len(parts) < 2:
            continue
        st = parts[0]
        if st.startswith("R") and len(parts) == 3:
            old, new = parts[1], parts[2]
            first[new] = first.pop(old, cur)
            last[new] = last.pop(old, cur)
            if st != "R100":
                last[new] = cur
        elif st in ("A", "M"):
            first.setdefault(parts[1], cur)
            last[parts[1]] = cur
    return first, last


def scan(base, first, last):
    """{문제번호: [파일 정보...]}, 번호를 못 붙인 파일 목록"""
    probs = collections.defaultdict(list)
    others = []
    for dp, dn, fn in os.walk(os.path.join(ROOT, base)):
        dn[:] = sorted(d for d in dn if d != "__pycache__")
        for f in sorted(fn):
            stem, ext = os.path.splitext(f)
            ext = ext.lstrip(".")
            if ext not in CODE_EXT:
                continue
            path = os.path.relpath(os.path.join(dp, f), ROOT).replace(os.sep, "/")
            rel = os.path.relpath(path, base).split("/")
            cat = rel[0] if len(rel) > 1 else "(root)"
            m = NAME_RX.match(stem)
            if not m and len(rel) >= 3:
                m = NAME_RX.match(rel[-2])  # P1234/Main.java 형식
            if not m:
                others.append(path)
                continue
            probs[int(m.group(1))].append(dict(
                path=path, cat=cat, lang=ext, label="/".join(rel[1:]),
                first=first.get(path, ""), last=last.get(path, ""),
            ))
    return probs, others


def readme_tiers():
    """폴더 README 표의 `[번호](...) | G2 |` 패턴에서 티어를 읽는다."""
    rx = re.compile(r"\[(\d{4,6})\][^|\n]*\|\s*([BSGPDR][1-5])\s*\|")
    tiers = {}
    for dp, _, fn in os.walk(os.path.join(ROOT, BOJ_DIR)):
        if "README.md" in fn:
            with open(os.path.join(dp, "README.md"), encoding="utf-8") as fh:
                for num, tier in rx.findall(fh.read()):
                    tiers[int(num)] = dict(tier=tier, source="README")
    return tiers


def load_tiers():
    tiers = readme_tiers()
    path = os.path.join(DOCS, "tiers.json")
    if os.path.exists(path):
        with open(path, encoding="utf-8") as fh:
            for k, v in json.load(fh).items():
                lvl = int(v.get("level", 0))
                tiers[int(k)] = dict(tier=TIER_NAMES[lvl], title=v.get("title", ""),
                                     tags=v.get("tags", []), source="solved.ac")
    return tiers


def primary_cat(files):
    c = collections.Counter(f["cat"] for f in files)
    return sorted(c.items(), key=lambda kv: (-kv[1], kv[0]))[0][0]


def bar(n, mx, width=30):
    return "█" * max(1, round(width * n / mx)) if n else ""


def link_files(files, prefix="../"):
    return " ".join(f"[{f['label']}]({prefix}{f['path']})" for f in sorted(files, key=lambda f: f["path"]))


def write_problems(boj, pgs, ct_dirs, tiers, others):
    by_cat = collections.defaultdict(list)
    for num, files in boj.items():
        by_cat[primary_cat(files)].append(num)
    order = sorted(by_cat, key=lambda c: (c in NON_TAG_DIRS, -len(by_cat[c]), c))
    has_tier = any(t["source"] == "solved.ac" for t in tiers.values())

    L = ["# 전체 문제 풀이 명세", "",
         "> `python3 scripts/gen_spec.py` 로 생성됨 — 직접 수정하지 말 것.", "",
         f"- BOJ: **{len(boj)}문제** / {sum(len(v) for v in boj.values())}개 풀이 파일",
         f"- Programmers: **{len(pgs)}문제** / {sum(len(v) for v in pgs.values())}개 풀이 파일",
         f"- Coding_Test: {len(ct_dirs)}회차",
         "- 분류는 폴더(= solved.ac 태그 기준 재분류) 기준. 한 문제가 여러 폴더에 있으면 파일이 많은 쪽을 대표 분류로 두고 `기타 분류`에 표기.",
         "- `시도` = 해당 문제의 풀이 파일 수(재풀이/실패본 포함). 날짜는 git 최초 추가/최근 수정일.",
         "- 티어: " + ("solved.ac(docs/tiers.json) + README 표기" if has_tier else
                      "README 표기분만 있음. 전체 티어는 `python3 scripts/fetch_tiers.py` 실행 후 재생성"),
         "", "## 목차", ""]
    for c in order:
        L.append(f"- [{c}](#{c.lower()}) ({len(by_cat[c])})")
    L += ["- [Programmers](#programmers)", "- [Coding_Test](#coding_test)", ""]

    for c in order:
        L += [f"## {c}", "", "| 문제 | 티어 | 언어 | 시도 | 최초 | 최근 | 기타 분류 | 파일 |",
              "|---|---|---|---:|---|---|---|---|"]
        for num in sorted(by_cat[c]):
            files = boj[num]
            t = tiers.get(num, {})
            title = f" {t['title']}" if t.get("title") else ""
            langs = "/".join(sorted({f["lang"] for f in files}))
            firsts = [f["first"] for f in files if f["first"]]
            lasts = [f["last"] for f in files if f["last"]]
            extra = ", ".join(sorted({f["cat"] for f in files} - {c}))
            L.append(f"| [{num}](https://www.acmicpc.net/problem/{num}){title} | {t.get('tier', '')} | {langs} | "
                     f"{len(files)} | {min(firsts) if firsts else ''} | {max(lasts) if lasts else ''} | {extra} | "
                     f"{link_files(files)} |")
        L.append("")

    L += ["## Programmers", "", "| 문제 | 분류 | 언어 | 시도 | 최초 | 최근 | 파일 |", "|---|---|---|---:|---|---|---|"]
    for num in sorted(pgs, key=lambda n: (primary_cat(pgs[n]), n)):
        files = pgs[num]
        firsts = [f["first"] for f in files if f["first"]]
        L.append(f"| [{num}](https://school.programmers.co.kr/learn/courses/30/lessons/{num}) | {primary_cat(files)} | "
                 f"{'/'.join(sorted({f['lang'] for f in files}))} | {len(files)} | {min(firsts) if firsts else ''} | "
                 f"{max(f['last'] for f in files)} | {link_files(files)} |")
    L += ["", "## Coding_Test", "", "| 회사 | 회차 | 파일 수 |", "|---|---|---:|"]
    for company, test, n in ct_dirs:
        L.append(f"| {company} | [{test}](../{CT_DIR}/{company}/{test}) | {n} |")
    L += ["", "## 번호 없는 BOJ 파일 (템플릿/연습/대회)", ""]
    L += [f"- [{p}](../{p})" for p in sorted(others)]
    return "\n".join(L) + "\n"


def write_distribution(boj, pgs, tiers):
    total = len(boj)
    L = ["# 풀이 분포", "", "> `python3 scripts/gen_spec.py` 로 생성됨 — 직접 수정하지 말 것.", ""]

    # 분류별
    stat = collections.defaultdict(lambda: dict(p=0, f=0, retry=0, recent=0, lang=collections.Counter(), last=""))
    for num, files in boj.items():
        c = primary_cat(files)
        s = stat[c]
        s["p"] += 1
        s["f"] += len(files)
        s["retry"] += len(files) > 1
        first = min((f["first"] for f in files if f["first"]), default="")
        s["recent"] += first >= "2025"
        s["last"] = max(s["last"], max(f["last"] for f in files))
        for f in files:
            s["lang"][f["lang"]] += 1
    mx = max(s["p"] for s in stat.values())
    L += ["## 분류(폴더)별", "",
          "`재시도율` = 풀이 파일이 2개 이상인 문제 비율 (한 번에 못 풀었거나 다시 푼 문제). `2025~` = 2025년 이후 처음 푼 문제 수.", "",
          "| 분류 | 문제 | 비율 | 파일 | 파일/문제 | 재시도율 | 2025~ | 최근 활동 | 언어(파일) | |",
          "|---|---:|---:|---:|---:|---:|---:|---|---|---|"]
    for c, s in sorted(stat.items(), key=lambda kv: -kv[1]["p"]):
        langs = " ".join(f"{k}:{v}" for k, v in s["lang"].most_common())
        L.append(f"| {c} | {s['p']} | {100 * s['p'] / total:.1f}% | {s['f']} | {s['f'] / s['p']:.2f} | "
                 f"{100 * s['retry'] / s['p']:.0f}% | {s['recent']} | {s['last']} | {langs} | `{bar(s['p'], mx)}` |")

    # 연도별
    yr = collections.Counter(min((f["first"] for f in fs if f["first"]), default="????")[:4] for fs in boj.values())
    mx = max(yr.values())
    L += ["", "## 연도별 신규 풀이 (BOJ, 최초 커밋 기준)", "", "| 연도 | 문제 | |", "|---|---:|---|"]
    L += [f"| {y} | {n} | `{bar(n, mx)}` |" for y, n in sorted(yr.items())]

    # 연도 x 분류 (상위 분류)
    top = [c for c, _ in sorted(stat.items(), key=lambda kv: -kv[1]["p"]) if c not in NON_TAG_DIRS][:14]
    years = sorted(yr)
    grid = collections.defaultdict(collections.Counter)
    for fs in boj.values():
        y = min((f["first"] for f in fs if f["first"]), default="????")[:4]
        grid[primary_cat(fs)][y] += 1
    L += ["", "## 연도 × 분류 (상위 14개 분류)", "", "| 분류 | " + " | ".join(years) + " |",
          "|---|" + "---:|" * len(years)]
    for c in top:
        L.append(f"| {c} | " + " | ".join(str(grid[c][y] or "") for y in years) + " |")

    # 언어
    lang = collections.Counter()
    for fs in boj.values():
        ls = {f["lang"] for f in fs}
        lang["+".join(sorted(ls))] += 1
    L += ["", "## 언어별 (문제 기준)", "", "| 언어 | 문제 |", "|---|---:|"]
    L += [f"| {k} | {v} |" for k, v in lang.most_common()]

    # 티어
    tiered = {n: tiers[n]["tier"] for n in boj if n in tiers}
    L += ["", "## 티어 분포", ""]
    if not any(t["source"] == "solved.ac" for t in tiers.values()):
        L += [f"solved.ac 데이터 없음 (README에 티어가 적힌 {len(tiered)}문제만 집계). "
              "`python3 scripts/fetch_tiers.py && python3 scripts/gen_spec.py` 로 채울 수 있음.", ""]
    if tiered:
        grp = collections.Counter(TIER_GROUP.get(t[0], "Unrated") for t in tiered.values())
        mx = max(grp.values())
        L += ["| 티어 | 문제 | |", "|---|---:|---|"]
        for g in ["Bronze", "Silver", "Gold", "Platinum", "Diamond", "Ruby", "Unrated"]:
            if grp[g]:
                L.append(f"| {g} | {grp[g]} | `{bar(grp[g], mx)}` |")
        gold = collections.Counter(t for t in tiered.values() if t[0] == "G")
        if gold:
            L += ["", "| 골드 세부 | 문제 |", "|---|---:|"]
            L += [f"| {g} | {gold[g]} |" for g in ["G5", "G4", "G3", "G2", "G1"]]
        # 분류 x 티어그룹
        ct = collections.defaultdict(collections.Counter)
        for n, t in tiered.items():
            ct[primary_cat(boj[n])][TIER_GROUP.get(t[0], "Unrated")] += 1
        cols = ["Bronze", "Silver", "Gold", "Platinum", "Diamond"]
        L += ["", "| 분류 | " + " | ".join(cols) + " |", "|---|" + "---:|" * len(cols)]
        for c in sorted(ct, key=lambda c: -sum(ct[c].values())):
            L.append(f"| {c} | " + " | ".join(str(ct[c][g] or "") for g in cols) + " |")

    # 재시도 상위
    L += ["", "## 재시도 많은 문제 Top 30", "", "| 문제 | 분류 | 티어 | 파일 수 |", "|---|---|---|---:|"]
    for num, fs in sorted(boj.items(), key=lambda kv: (-len(kv[1]), kv[0]))[:30]:
        L.append(f"| [{num}](https://www.acmicpc.net/problem/{num}) | {primary_cat(fs)} | "
                 f"{tiers.get(num, {}).get('tier', '')} | {len(fs)} |")

    # Programmers
    pc = collections.Counter(primary_cat(fs) for fs in pgs.values())
    L += ["", "## Programmers 분류별", "", "| 분류 | 문제 |", "|---|---:|"]
    L += [f"| {k} | {v} |" for k, v in pc.most_common()]
    return "\n".join(L) + "\n"


def main():
    first, last = git_dates()
    boj, others = scan(BOJ_DIR, first, last)
    pgs, _ = scan(PGS_DIR, first, last)
    ct_dirs = []
    for company in sorted(os.listdir(os.path.join(ROOT, CT_DIR))):
        cdir = os.path.join(ROOT, CT_DIR, company)
        if os.path.isdir(cdir):
            for test in sorted(os.listdir(cdir)):
                tdir = os.path.join(cdir, test)
                if os.path.isdir(tdir):
                    n = sum(len(f) for _, _, f in os.walk(tdir))
                    ct_dirs.append((company, test, n))
    tiers = load_tiers()
    os.makedirs(DOCS, exist_ok=True)
    with open(os.path.join(DOCS, "PROBLEMS.md"), "w", encoding="utf-8") as fh:
        fh.write(write_problems(boj, pgs, ct_dirs, tiers, others))
    with open(os.path.join(DOCS, "DISTRIBUTION.md"), "w", encoding="utf-8") as fh:
        fh.write(write_distribution(boj, pgs, tiers))
    with open(os.path.join(DOCS, "boj_ids.txt"), "w", encoding="utf-8") as fh:
        fh.write("\n".join(str(n) for n in sorted(boj)) + "\n")
    print(f"BOJ {len(boj)} / Programmers {len(pgs)} / tiers {len(tiers)} -> docs/PROBLEMS.md, docs/DISTRIBUTION.md",
          file=sys.stderr)


if __name__ == "__main__":
    main()
