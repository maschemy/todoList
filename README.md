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

- - -
### 프로젝트 구조 설명

#### 1. 일정 생성
- 일정 생성 시, 포함되어야할 데이터
  - 일정 제목, 일정 내용, 작성자명, 비밀번호, 작성/수정일을 저장
- 각 일정의 고유 식별자를(ID)를 자동으로 생성하여 관리
- 최초 생성 시, 수정일은 작성일과 동일
- 작성일, 수정일 필드는 JPA Auditing을 활요하여 적용
- API 응답에 비밀번호는 제외해야 한다.

#### 2. 일정 조회
**전체 일정 조회**
- 작성자명을 기준으로 등록된 일정 목록을 전부 조회
  - 작성자명은 조회 조건으로 포함될 수도 있고, 포함되지 않을 수도 있다.
  - 하나의 API로 작성해야 함
- 수정일 기준 내림차순으로 정렬
- API 응답에 비밀번호는 제외해야 한다.

**선택 일정 조회**
- 선택한 일정 단건의 정보를 조회할 수 있다.
  - 일정의 고유 식별자(ID)를 사용하여 조회한다.
- API 응답에 비밀번호는 제외해야 한다.

#### 3. 일정 수정
**선택한 일정 수정**
- 선택한 일정 중 일정 제목, 작성자명만 수정 가능
  - 서버에 일정 수정을 요청할 때 비밀번호를 함께 전달한다.
  - 작성일은 변경할 수 없으며, 수정일은 수정 완료 시, 수정한 시점으로 변경되어야 한다.
- API 응답에 비밀번호는 제외해야 한다.

#### 4. 일정 삭제
**선택한 일정 삭제**
- 선택한 일정을 삭제할 수 있다.
  - 서버에 일정 삭제를 요청할 때 비밀번호를 함께 전달한다.

#### 5. 댓글 생성
**댓글 생성(댓글 작성하기)**
- 일정에 댓글을 작성할 수 있다.
- 댓글 생성시, 포함되어야할 데이터
  - 댓글 내용, 작성자명, 비밀번호, 작성/수정일, 일정 고유식별자(ID)를 저장
- 각 일정의 고유 식별자(ID)를 자동으로 생성하여 관리
- 작성일, 수정일 필드는 JPA Auditing을 활용하여 적용한다.
- 하나의 일정에는 댓글을 10개까지만 작성할 수 있다.
- API 응답에 비밀번호는 제외해야 한다.
- - -
### 트러블슈팅
1. 비연관 관계에서의 데이터 조립 문제
- 문제: 일정 단건 조회 시 해당 일정에 속한 댓글 목록을 함께 보여줘야 하지만, 객체 참조 연관관계가 없어 한 번의 조회로 데이터를 가져올 수 없음.

- 원인: JPA의 @ManyToOne 등을 사용하지 않고 Long 타입의 ID값만 저장하는 방식을 택했기 때문에 객체 간의 직접적인 연결 고리가 없음.

- 해결: ScheduleService에서 ScheduleRepository로 일정 정보를 먼저 조회한 뒤, CommentRepository에서 findAllByScheduleId 메서드를 추가로 호출하여 데이터를 수동으로 조립(Mapping)하여 해결함.


2.. 수정/삭제 시 비밀번호 검증 로직의 위치 고민
- 문제: 일정 수정이나 삭제 시 비밀번호가 일치해야 하는데, 이 검증 로직을 Controller와 Service 중 어디에 둘지 고민함.

- 원인: Controller에서 검증하면 Service 코드가 깔끔해지지만, 비즈니스 규칙(비밀번호가 맞아야 수정 가능)은 Service 레이어에서 관리하는 것이 객체지향적 설계에 적합하다고 판단함.

- 해결: Service 레이어 내에서 findById로 엔티티를 꺼낸 후, 엔티티의 비밀번호와 사용자가 입력한 비밀번호를 .equals()로 비교하여 일치하지 않을 경우 IllegalArgumentException을 던지도록 구현함.
  
