import json, os, re, sys                      # 표준 라이브러리만 사용 (Java로 치면 java.util, java.io 정도)
import requests                               # HTTP 요청 라이브러리 (Java의 HttpClient 역할)

NOTION_TOKEN = os.environ["NOTION_TOKEN"]     # 예: "ntn_abc123..." — 깃허브 Secrets에서 주입됨
DATABASE_ID = os.environ["NOTION_DATABASE_ID"]  # 예: "1a2b3c4d5e6f..." — 노션 DB URL에 있는 32자리 ID
REPO = os.environ["GITHUB_REPOSITORY"]        # 예: "myid/algorithm" — Actions가 자동으로 넣어줌

HEADERS = {
    "Authorization": f"Bearer {NOTION_TOKEN}",  # 노션 통합 토큰으로 인증
    "Notion-Version": "2022-06-28",             # 노션 API 버전 (database_id로 페이지 생성하는 방식)
    "Content-Type": "application/json",
}

# 백준허브 커밋 메시지 예: "[Gold V] Title: 평범한 배낭, Time: 252 ms, Memory: 47472 KB -BaekjoonHub"
MSG_RE = re.compile(r"^\[(?P<tier>[^\]]+)\]\s*Title:\s*(?P<title>.+?),\s*Time:\s*(?P<time>[^,]+),\s*Memory:\s*(?P<mem>.+?)\s*-BaekjoonHub")

EXT_LANG = {".java": "Java", ".py": "Python", ".js": "JavaScript", ".cc": "C++", ".cpp": "C++",
            ".c": "C", ".kt": "Kotlin", ".sql": "SQL"}  # 확장자 → 언어 이름 (".java" → "Java")


def already_exists(platform, number):
    """같은 플랫폼·번호가 이미 DB에 있으면 True (같은 문제를 다시 풀었을 때 중복 방지)"""
    body = {"filter": {"and": [
        {"property": "번호", "number": {"equals": number}},          # 예: 번호 == 12865
        {"property": "플랫폼", "select": {"equals": platform}},      # 예: 플랫폼 == "백준"
    ]}}
    r = requests.post(f"https://api.notion.com/v1/databases/{DATABASE_ID}/query", headers=HEADERS, json=body)
    r.raise_for_status()                                             # 4xx/5xx면 예외 (Java의 throw)
    return len(r.json()["results"]) > 0


def read_tags(readme_path, sha):
    """백준허브 README의 '### 분류' 칸을 읽어서 태그 목록으로 돌려줌"""
    r = requests.get(f"https://api.github.com/repos/{REPO}/contents/{requests.utils.quote(readme_path)}",  # README 파일 내용 요청
                     params={"ref": sha},                                    # 이 커밋 시점의 README
                     headers={"Authorization": f"Bearer {os.environ['GITHUB_TOKEN']}",
                              "Accept": "application/vnd.github.raw"})     # JSON 말고 본문 그대로 받기
    if r.status_code != 200:
        return []                                                          # README를 못 읽어도 나머지는 그대로 등록
    m = re.search(r"###\s*분류\s*\n(.*?)(?:\n###|\Z)", r.text, re.S)       # "### 분류" 다음부터 다음 "###" 전까지
    if not m:
        return []
    return [t.strip() for t in m.group(1).replace("\n", ",").split(",") if t.strip()]  # "스택, 구현" → ["스택", "구현"]


def main():
    with open(os.environ["GITHUB_EVENT_PATH"], encoding="utf-8") as f:
        event = json.load(f)                                         # 푸시 이벤트 전체 JSON (커밋 목록 포함)

    for commit in event.get("commits", []):                          # 한 번에 여러 커밋이 올 수도 있어서 반복
        m = MSG_RE.match(commit["message"])                          # 백준허브 커밋인지 정규식으로 판별
        if not m:
            print(f"skip: 백준허브 커밋 아님 → {commit['message'][:60]}")  # 직접 한 커밋(README 수정 등)은 건너뜀
            continue

        print(f"백준허브 커밋 발견: {commit['message']}")              # 로그에 어떤 커밋을 처리하는지 남김
        gh = requests.get(f"https://api.github.com/repos/{REPO}/commits/{commit['id']}",   # 이 커밋에서 바뀐 파일 목록을 깃허브에 직접 물어봄
                          headers={"Authorization": f"Bearer {os.environ['GITHUB_TOKEN']}"})  # Actions가 주는 기본 토큰
        gh.raise_for_status()
        changed = [f["filename"] for f in gh.json().get("files", [])]  # 예: ["백준/Bronze/15552. 빠른 A＋B/README.md", "백준/Bronze/15552. 빠른 A＋B/빠른 A＋B.java"]
        code_files = [p for p in changed if os.path.splitext(p)[1] in EXT_LANG]  # 코드 파일만 남김 → [".../빠른 A＋B.java"]
        if not code_files:
            print(f"skip: 코드 파일을 못 찾음. 바뀐 파일 = {changed}")   # 왜 건너뛰었는지 로그에 남김
            continue
        path = code_files[0]
        parts = path.split("/")                                      # ["백준", "Gold", "12865. 평범한 배낭", "평범한 배낭.java"]
        platform = parts[0]                                          # "백준" 또는 "프로그래머스"
        folder = parts[-2]                                           # "12865. 평범한 배낭"
        number = int(re.match(r"(\d+)", folder).group(1))            # 12865
        lang = EXT_LANG[os.path.splitext(path)[1]]                   # "Java"

        if already_exists(platform, number):
            print(f"skip: {platform} {number} 이미 있음")
            continue

        problem_url = (f"https://www.acmicpc.net/problem/{number}" if platform == "백준"
                       else f"https://school.programmers.co.kr/learn/courses/30/lessons/{number}")
        code_url = f"https://github.com/{REPO}/blob/{commit['id']}/{requests.utils.quote(path)}"  # 커밋 시점 코드 링크
        readme = os.path.dirname(path) + "/README.md"                     # 코드와 같은 폴더의 README.md
        tags = read_tags(readme, commit["id"])                            # 예: ["스택", "자료 구조"]

        page = {
            "parent": {"database_id": DATABASE_ID},
            "properties": {
                "제목": {"title": [{"text": {"content": m["title"]}}]},     # "평범한 배낭"
                "번호": {"number": number},                                  # 12865
                "플랫폼": {"select": {"name": platform}},                     # "백준"
                "티어": {"select": {"name": m["tier"]}},                      # "Gold V"
                "언어": {"select": {"name": lang}},                           # "Java"
                "풀이일": {"date": {"start": commit["timestamp"][:10]}},       # "2026-12-08"
                "문제": {"url": problem_url},                                 # 백준 문제 페이지
                "코드": {"url": code_url},                                    # 깃허브 코드 페이지
                "시간": {"rich_text": [{"text": {"content": m["time"]}}]},    # "252 ms"
                "메모리": {"rich_text": [{"text": {"content": m["mem"]}}]},   # "47472 KB"
                "분류": {"multi_select": [{"name": t} for t in tags]},        # [{"name": "스택"}, {"name": "자료 구조"}]
            },
        }
        r = requests.post("https://api.notion.com/v1/pages", headers=HEADERS, json=page)
        if r.status_code >= 400:
            print(r.text, file=sys.stderr)                            # 실패 원인(속성 이름 불일치 등) 출력
            r.raise_for_status()
        print(f"added: [{m['tier']}] {number}. {m['title']}")


if __name__ == "__main__":
    main()                                                            # Java의 public static void main 진입점
