## 일정 관리 앱 만들기

### 📅일정 관리 API 명세서
- - -
#### 1. 일정생성(POST)
- URL : /schedules
- Method : POST
- Request Body:

```
{
  "scheduleName": "할 일 제목",
  "scheduleContents": "할 일 내용",
  "name": "작성자명",
  "password": "비밀번호123"
}
```

- Response (201 Created) :

```
{
  "id": 1,
  "scheduleName": "할 일 제목",
  "scheduleContents": "할 일 내용 상세",
  "name": "작성자명",
  "createdAt": "2026-04-13T17:00:00",
  "modifiedAt": "2026-04-13T17:00:00"
}
```

#### 2. 전체 일정 목록 조회
- URL : /schedules
- Method : GET
- Query Parameter:
    - name(Optional): 작성자명으로 검색 시 사용
- Response (200 OK) :
```
[
  {
    "id": 1,
    "scheduleName": "첫 번째 할 일",
    "name": "김형준",
    "createdAt": "2026-04-13T14:00:00",
    "modifiedAt": "2026-04-13T14:00:00"
  },
  {
    "id": 2,
    "scheduleName": "두 번째 할 일",
    "name": "김준형",
    "createdAt": "2026-04-13T15:10:00",
    "modifiedAt": "2026-04-13T15:20:00"
  }
]
```

#### 3. 선택 일정 단건 조회
- URL : /schedules/{scheduleId}
- Method : GET
- Response (200 OK) :
```
{
  "id": 1,
  "scheduleName": "할 일 제목",
  "scheduleContents": "할 일 내용 상세",
  "name": "작성자명",
  "createdAt": "2026-04-13T15:00:00",
  "modifiedAt": "2026-04-13T15:00:00"
}
```

#### 4. 선택한 일정 수정
- URL : /schedules/{scheduleID}
- Method : PATCH(PUT)
- Request Body:
```
{
  "scheduleName": "수정된 제목",
  "name": "수정된 작성자명",
  "password": "비밀번호"
}
```

- Response (200 OK) :
```
{
  "id": 1,
  "scheduleName": "수정된 제목",
  "scheduleContents": "기존 내용(변경 불가)",
  "name": "수정된 작성자명",
  "createdAt": "2026-04-13T15:00:00",
  "modifiedAt": "2026-04-13T16:00:00"
}
```

#### 5. 선택한 일정 삭제
- URL : /schedules/{schedulseId}
- Method : Delete
- Request Body :
```
{
  "password": "비밀번호123"
}
```

- Response (204 No Content) :
- 성공 시 바디 응답 없음
- - -
### ERD 구조
<img width="791" height="231" alt="제목 없는 다이어그램 drawio (1)" src="https://github.com/user-attachments/assets/68ac6f84-6f01-4d42-80d6-087252663652" />
