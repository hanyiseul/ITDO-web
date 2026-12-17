# API Response Codes

| 항목 | 내용 |
|---|---|
| 문서 버전 | v1.1 |
| 대상 | Frontend · Backend 공통 |
| 관련 문서 | [`api-spec.md`](./api-spec.md) |

## 변경 이력

| 버전 | 날짜 | 내용 |
|---|---|---|
| v1.1 | 2026-12-17 | 쿠키 JWT 확정에 따라 토큰 코드 추가. 문의·포트폴리오·파일 도메인 코드 추가. 삭제 응답을 `200 DELETED`로 통일 |
| v1.0 | 2026-12-17 | 최초 작성 |

---

## 1. 응답 형식

모든 JSON 응답은 아래 Envelope를 사용합니다.

| Field | Type | Description |
|---|---|---|
| `success` | Boolean | HTTP 2xx이면 `true` |
| `code` | String | 아래 정의된 코드 상수 |
| `message` | String | 사용자에게 보여 줄 수 있는 한국어 문구 |
| `data` | Any \| null | 성공 시 결과. 실패 시 `null` (단 `VALIDATION_ERROR`는 필드별 메시지) |

### 1.1 Success

```json
{
  "success": true,
  "code": "CREATED",
  "message": "관리자 가입 신청이 완료되었습니다.",
  "data": 1
}
```

### 1.2 Error

```json
{
  "success": false,
  "code": "DUPLICATE_USERNAME",
  "message": "이미 사용 중인 아이디입니다.",
  "data": null
}
```

### 1.3 Validation Error

`data`에 `{ 필드명: 메시지 }`를 담습니다.

```json
{
  "success": false,
  "code": "VALIDATION_ERROR",
  "message": "입력값이 올바르지 않습니다.",
  "data": {
    "password": "size must be between 8 and 72"
  }
}
```

---

## 2. Success Codes

| Code | HTTP | Message | 사용 |
|---|---:|---|---|
| `SUCCESS` | 200 | 요청이 성공했습니다. | 조회, 토큰 재발급 |
| `CREATED` | 201 | 생성되었습니다. | 등록 (`data`: 생성 id) |
| `UPDATED` | 200 | 수정되었습니다. | 수정·상태 변경 |
| `DELETED` | 200 | 삭제되었습니다. | 삭제 |
| `LOGIN_SUCCESS` | 200 | 로그인되었습니다. | 로그인 |
| `LOGOUT_SUCCESS` | 200 | 로그아웃되었습니다. | 로그아웃 |

API별로 더 구체적인 문구가 필요하면 코드는 그대로 두고 `message`만 바꿔 응답합니다 (예: `CREATED` + "문의가 접수되었습니다.").

---

## 3. Error Codes

### 3.1 Common

| Code | HTTP | Message | 발생 조건 |
|---|---:|---|---|
| `INVALID_REQUEST` | 400 | 잘못된 요청입니다. | JSON 파싱 실패, 타입·Enum 불일치 |
| `UNAUTHORIZED` | 401 | 인증이 실패했습니다. | 인증 필요 API에 토큰 없음 |
| `FORBIDDEN` | 403 | 접근 권한이 없습니다. | 권한 부족 (ADMIN → MASTER 전용 API) |
| `NOT_FOUND` | 404 | 요청한 리소스를 찾을 수 없습니다. | 없는 경로·리소스 |
| `CONFLICT` | 409 | 데이터가 충돌합니다. | 도메인 코드가 없는 일반 충돌 |
| `VALIDATION_ERROR` | 422 | 입력값이 올바르지 않습니다. | Bean Validation 실패 |
| `TOO_MANY_REQUESTS` | 429 | 요청이 너무 많습니다. 잠시 후 다시 시도해 주세요. | 호출 제한 초과 |
| `INTERNAL_SERVER_ERROR` | 500 | 서버 오류가 발생했습니다. | 처리되지 않은 예외 |

### 3.2 Authentication

| Code | HTTP | Message | 발생 조건 |
|---|---:|---|---|
| `INVALID_CREDENTIALS` | 401 | 아이디 또는 비밀번호가 일치하지 않습니다. | 아이디 없음 또는 비밀번호 불일치 (구분하지 않음) |
| `TOKEN_EXPIRED` | 401 | 인증이 만료되었습니다. | Access Token 만료 → Frontend는 재발급 후 재시도 |
| `INVALID_TOKEN` | 401 | 유효하지 않은 인증 정보입니다. | 서명 불일치·형식 오류, Refresh Token 없음·만료·폐기 |
| `ACCOUNT_LOCKED` | 423 | 로그인 시도가 많아 잠시 후 다시 시도해 주세요. | 연속 로그인 실패로 잠금 |

### 3.3 Admin Accounts

| Code | HTTP | Message | 발생 조건 |
|---|---:|---|---|
| `DUPLICATE_USERNAME` | 409 | 이미 사용 중인 아이디입니다. | 가입 시 아이디 중복 (DELETED 포함) |
| `ADMIN_NOT_FOUND` | 404 | 관리자 계정을 찾을 수 없습니다. | 없는 계정 id |
| `ACCOUNT_PENDING` | 403 | 승인 대기 중인 계정입니다. | 로그인 시 `PENDING` |
| `ACCOUNT_REJECTED` | 403 | 가입이 반려된 계정입니다. | 로그인 시 `REJECTED` |
| `ACCOUNT_INACTIVE` | 403 | 사용할 수 없는 계정입니다. | 로그인·재발급 시 `INACTIVE`/`DELETED` |
| `ACCOUNT_ALREADY_PROCESSED` | 409 | 이미 처리된 가입 신청입니다. | `PENDING`이 아닌 계정 승인·반려 |
| `MASTER_ACCOUNT_PROTECTED` | 403 | 최고 관리자 계정은 변경할 수 없습니다. | MASTER 계정 상태 변경·삭제 |
| `INVALID_STATUS_TRANSITION` | 409 | 변경할 수 없는 계정 상태입니다. | 허용되지 않은 상태 변경 |

### 3.4 Inquiries

| Code | HTTP | Message | 발생 조건 |
|---|---:|---|---|
| `INQUIRY_NOT_FOUND` | 404 | 문의를 찾을 수 없습니다. | 없는 문의 id |
| `ATTACHMENT_NOT_FOUND` | 404 | 첨부파일이 없습니다. | 첨부 없는 문의의 다운로드 요청 |

### 3.5 Portfolios

| Code | HTTP | Message | 발생 조건 |
|---|---:|---|---|
| `PORTFOLIO_NOT_FOUND` | 404 | 포트폴리오를 찾을 수 없습니다. | 없는 id, 공개 API에서 비공개 항목 |

### 3.6 Files

| Code | HTTP | Message | 발생 조건 |
|---|---:|---|---|
| `INVALID_FILE` | 400 | 허용되지 않는 파일 형식입니다. | 확장자·MIME 불일치 |
| `FILE_TOO_LARGE` | 413 | 파일 크기가 제한을 초과했습니다. | 크기 초과 (`MaxUploadSizeExceededException` 포함) |

---

## 4. 규칙

- HTTP Status와 `code`는 별개로 관리합니다. Frontend 분기는 `message`가 아닌 `code` 기준입니다.
- 도메인 전용 코드가 있으면 공통 코드보다 우선 사용합니다 (예: `NOT_FOUND` 대신 `INQUIRY_NOT_FOUND`).
- 새 코드는 기존 코드와 중복되지 않게 해당 도메인 섹션에 추가하고, 변경 이력에 기록합니다.
- 코드 이름은 한번 배포하면 바꾸지 않습니다. 문구(`message`)는 바꿔도 됩니다.
- 에러 응답에 스택 트레이스·SQL 등 내부 정보를 넣지 않습니다.
- 모든 응답이 같은 Envelope를 갖도록 `204 No Content`는 사용하지 않고, 삭제도 `200 DELETED`로 응답합니다.

## 5. References

- API 명세: [`api-spec.md`](./api-spec.md)
- 관리자 계정 스키마: [`admin_accounts.md`](../backend/src/main/resources/db/schema/admin_accounts.md)
- Java 구현: `backend/src/main/java/com/itdo/backend/global/exception/ErrorCode.java`
