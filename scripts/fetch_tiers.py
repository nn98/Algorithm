#!/usr/bin/env python3
"""solved.ac API로 푼 BOJ 문제들의 티어/제목/태그를 받아 docs/tiers.json 에 저장한다.

사용법 (저장소 루트, 로컬 PC에서 — 클라우드 IP는 solved.ac Cloudflare에 막힐 수 있음):
    python3 scripts/gen_spec.py      # docs/boj_ids.txt 생성
    python3 scripts/fetch_tiers.py   # docs/tiers.json 생성
    python3 scripts/gen_spec.py      # 티어 포함해서 다시 생성
"""
import json
import os
import time
import urllib.request

ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
IDS = os.path.join(ROOT, "docs", "boj_ids.txt")
OUT = os.path.join(ROOT, "docs", "tiers.json")
API = "https://solved.ac/api/v3/problem/lookup?problemIds="


def main():
    with open(IDS, encoding="utf-8") as fh:
        ids = [line.strip() for line in fh if line.strip()]
    result = {}
    for i in range(0, len(ids), 100):
        batch = ids[i:i + 100]
        req = urllib.request.Request(API + ",".join(batch), headers={"Accept": "application/json"})
        with urllib.request.urlopen(req, timeout=20) as resp:
            for p in json.load(resp):
                tags = []
                for t in p.get("tags", []):
                    names = {d["language"]: d["name"] for d in t.get("displayNames", [])}
                    tags.append(names.get("ko") or t.get("key"))
                result[str(p["problemId"])] = dict(level=p.get("level", 0), title=p.get("titleKo", ""), tags=tags)
        print(f"{min(i + 100, len(ids))}/{len(ids)}")
        time.sleep(0.5)
    with open(OUT, "w", encoding="utf-8") as fh:
        json.dump(result, fh, ensure_ascii=False, indent=1, sort_keys=True)
    print(f"saved {len(result)} -> {OUT}")


if __name__ == "__main__":
    main()
