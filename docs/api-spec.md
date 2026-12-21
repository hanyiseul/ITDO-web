# ITDO API Specification

| 항목 | 내용 |
|---|---|
| 문서 버전 | v1.2 |
| 대상 | Frontend(Next.js) · Backend(Spring Boot) 공통 |
| Base URL | `https://{api-host}` (로컬: `http://localhost:8080`) |
| 총 API 수 | **24개** (v1.0 출시 범위 19 · 후속 5) |
| 상세 스키마 | Swagger UI `/swagger-ui/index.html` (springdoc) |
| 관련 문서 | [`api-response-codes.md`](./api-response-codes.md) · `backend/src/main/resources/db/schema/` |

## 변경 이력

| 버전 | 날짜 | 내용 |
|---|---|---|
| v1.2 | 2026-12-21 | 기획 변경에 따라 문의 접수 API 수정 |
| v1.1 | 2026-12-17 | 인증을 쿠키 기반 JWT로 확정, 토큰 재발급(#8) 추가 및 번호 재정렬. 예산 자유 입력, 개인정보 보유 1년, CORS 허용 Origin, 메일 발송 방식 반영 |
| v1.0 | 2026-12-17 | 최초 작성 |

---

## 1. 개요

### 1.1 API 목록

범위: **R** = v1.0 출시 범위, **N** = 후속(Next)

| # | Domain | Method | Endpoint | Description | Auth | 범위 |
|---:|---|---|---|---|---|:---:|
| 1 | Inquiry | POST | `/api/public/inquiries` | 프로젝트 문의 접수 | Public | R |
| 2 | Portfolio | GET | `/api/public/portfolios` | 포트폴리오 목록 | Public | R |
| 3 | Portfolio | GET | `/api/public/portfolios/{id}` | 포트폴리오 상세 | Public | N |
| 4 | Auth | POST | `/api/admin/auth/signup` | 관리자 가입 신청 | Public | R |
| 5 | Auth | GET | `/api/admin/auth/check-username` | 아이디 사용 가능 여부 | Public | N |
| 6 | Auth | POST | `/api/admin/auth/login` | 로그인 | Public | R |
| 7 | Auth | POST | `/api/admin/auth/logout` | 로그아웃 | Admin | R |
| 8 | Auth | POST | `/api/admin/auth/refresh` | Access Token 재발급 | Refresh Token | R |
| 9 | Auth | GET | `/api/admin/auth/me` | 현재 로그인 관리자 조회 | Admin | R |
| 10 | Account | GET | `/api/admin/accounts` | 관리자 계정 목록 | Master | R |
| 11 | Account | PATCH | `/api/admin/accounts/{id}/approve` | 가입 승인 | Master | R |
| 12 | Account | PATCH | `/api/admin/accounts/{id}/reject` | 가입 반려 | Master | R |
| 13 | Account | PATCH | `/api/admin/accounts/{id}/status` | 계정 활성/비활성 | Master | N |
| 14 | Account | DELETE | `/api/admin/accounts/{id}` | 계정 삭제 (논리) | Master | N |
| 15 | Inquiry | GET | `/api/admin/inquiries` | 문의 목록 | Admin | R |
| 16 | Inquiry | GET | `/api/admin/inquiries/{id}` | 문의 상세 | Admin | R |
| 17 | Inquiry | PATCH | `/api/admin/inquiries/{id}` | 문의 상태·메모 수정 | Admin | R |
| 18 | Inquiry | GET | `/api/admin/inquiries/{id}/attachment` | 첨부파일 다운로드 | Admin | R |
| 19 | Inquiry | DELETE | `/api/admin/inquiries/{id}` | 문의 삭제 | Admin | N |
| 20 | Portfolio | GET | `/api/admin/portfolios` | 포트폴리오 목록 (비공개 포함) | Admin | R |
| 21 | Portfolio | GET | `/api/admin/portfolios/{id}` | 포트폴리오 상세 | Admin | R |
| 22 | Portfolio | POST | `/api/admin/portfolios` | 포트폴리오 등록 | Admin | R |
| 23 | Portfolio | PUT | `/api/admin/portfolios/{id}` | 포트폴리오 수정 | Admin | R |
| 24 | Portfolio | DELETE | `/api/admin/portfolios/{id}` | 포트폴리오 삭제 | Admin | R |

| Domain | R | N | 합계 |
|---|---:|---:|---:|
| Public (Inquiry, Portfolio) | 2 | 1 | 3 |
| Auth | 5 | 1 | 6 |
| Account | 3 | 2 | 5 |
| Inquiry (Admin) | 4 | 1 | 5 |
| Portfolio (Admin) | 5 | 0 | 5 |
| **Total** | **19** | **5** | **24** |

### 1.2 권한

| Auth | 조건 | 미충족 시 |
|---|---|---|
| Public | 없음 | — |
| Admin | 유효한 Access Token (ADMIN, MASTER) | `401 UNAUTHORIZED` · `TOKEN_EXPIRED` · `INVALID_TOKEN` |
| Master | Admin + `role = MASTER` | `403 FORBIDDEN` |
| Refresh Token | 유효한 Refresh Token 쿠키 | `401 INVALID_TOKEN` |

경로 규칙 (SecurityFilterChain)

| Pattern | 정책 |
|---|---|
| `/api/public/**` | permitAll |
| `/api/admin/auth/signup`, `/login`, `/refresh`, `/check-username` | permitAll (`/refresh`는 컨트롤러에서 Refresh Token 검증) |
| `/api/admin/accounts/**` | hasRole(MASTER) |
| `/api/admin/**` | authenticated |
| `/swagger-ui/**`, `/v3/api-docs/**` | 개발 환경만 permitAll, 운영 비활성 |

---

## 2. 공통 규약

### 2.1 요청

| 항목 | 규칙 |
|---|---|
| Content-Type | `application/json; charset=UTF-8`. 파일 포함 요청은 `multipart/form-data` |
| Multipart | JSON 본문은 `request` 파트(`Content-Type: application/json`), 파일은 별도 파트 |
| 필드 명명 | JSON은 camelCase, DB는 snake_case |
| Enum | 대문자 상수 문자열 (`"WEBSITE"`). 표시 문구 변환은 Frontend 책임 |
| 빈 값 | 선택 필드 미입력은 생략 또는 `null`. 빈 문자열은 서버에서 `null`로 정규화 |

### 2.2 응답

모든 JSON 응답은 공통 Envelope를 사용합니다. 코드 정의는 [`api-response-codes.md`](./api-response-codes.md).

```json
{
  "success": true,
  "code": "SUCCESS",
  "message": "요청이 성공했습니다.",
  "data": {}
}
```

| 항목 | 규칙 |
|---|---|
| `success` | HTTP 2xx이면 `true` |
| `code` | SuccessCode / ErrorCode 상수. **Frontend 분기는 `message`가 아닌 `code` 기준** |
| `message` | 사용자 노출 가능한 한국어 문구 |
| `data` | 실패 시 `null`. 단 `VALIDATION_ERROR`는 `{ "필드명": "메시지" }` |
| 예외 | 파일 다운로드(#18) 성공 응답은 바이너리 |

성공 코드 사용 기준

| 상황 | HTTP | code | data |
|---|---:|---|---|
| 조회 | 200 | `SUCCESS` | 조회 결과 |
| 생성 | 201 | `CREATED` | 생성된 리소스 id |
| 수정 | 200 | `UPDATED` | `null` |
| 삭제 | 200 | `DELETED` | `null` |
| 로그인 / 로그아웃 | 200 | `LOGIN_SUCCESS` / `LOGOUT_SUCCESS` | 관리자 정보 / `null` |

### 2.3 공통 에러

각 API 섹션에는 아래를 제외한 도메인 에러만 기재합니다.

| Code | HTTP | 발생 조건 |
|---|---:|---|
| `INVALID_REQUEST` | 400 | JSON 파싱 실패, 타입·Enum 불일치, 필수 파트 누락 |
| `UNAUTHORIZED` | 401 | 인증 필요 API에 Access Token 쿠키 없음 |
| `TOKEN_EXPIRED` | 401 | Access Token 만료 → 재발급(#8) 후 재시도 |
| `INVALID_TOKEN` | 401 | 서명 불일치·형식 오류 등 위조/손상 토큰 |
| `FORBIDDEN` | 403 | 권한 부족, CSRF 토큰 불일치 |
| `NOT_FOUND` | 404 | 존재하지 않는 경로·하위 리소스 |
| `VALIDATION_ERROR` | 422 | Bean Validation 실패 |
| `TOO_MANY_REQUESTS` | 429 | 호출 제한 초과 (§2.7) |
| `INTERNAL_SERVER_ERROR` | 500 | 처리되지 않은 예외. 스택 트레이스는 응답에 포함하지 않음 |

### 2.4 페이지네이션

관리자 목록 API(#10, #15, #20) 공통.

| Query | 기본값 | 제약 |
|---|---|---|
| `page` | 0 | 0 이상 (0-based) |
| `size` | 20 | 1~100 |

```json
{
  "content": [],
  "page": 0,
  "size": 20,
  "totalElements": 57,
  "totalPages": 3
}
```

Spring `Page` 객체를 그대로 직렬화하지 않고 위 형태의 `PageResponse<T>`로 변환합니다.

### 2.5 날짜·시간

| 항목 | 규칙 |
|---|---|
| 형식 | ISO-8601 `yyyy-MM-dd'T'HH:mm:ss` (예: `2026-12-17T19:00:00`) |
| 시간대 | Asia/Seoul (KST). 서버 JVM·DB 세션 시간대 모두 KST로 고정 |

### 2.6 인증 · 쿠키 · CSRF · CORS

**배포 구성**: 사용자 사이트, 관리자 사이트, API 서버를 서로 다른 Origin으로 분리하되 **같은 등록 도메인의 서브도메인**으로 둡니다 (예: `itdo.example`, `admin.itdo.example`, `api.itdo.example`). 아래 쿠키 정책은 이 전제(Same-Site)를 기준으로 합니다.

**토큰**

| 항목 | Access Token | Refresh Token |
|---|---|---|
| 형식 | JWT (HS256, 서명 키: 환경변수 `ITDO_JWT_SECRET`) | 랜덤 문자열 (JWT 아님) |
| 쿠키 이름 | `ITDO_AT` | `ITDO_RT` |
| 만료 | 30분 | 14일 |
| 쿠키 Path | `/` | `/api/admin/auth` (재발급·로그아웃 요청에만 전송) |
| 쿠키 속성 | `HttpOnly`, `Secure`(운영), `SameSite=Strict` | 동일 |
| Claims / 저장 | `sub`(admin id), `role`, `iat`, `exp` | 서버 DB에 SHA-256 해시로 저장 (`admin_refresh_tokens`) |

**흐름**

1. 로그인(#6) 성공 → 두 쿠키 발급
2. 인증 API 호출 시 브라우저가 `ITDO_AT` 자동 전송 → `JwtAuthenticationFilter`가 서명·만료 검증 (DB 조회 없음)
3. `401 TOKEN_EXPIRED` 수신 → Frontend가 재발급(#8) 1회 호출 후 원래 요청 재시도. 재발급도 실패하면 로그인 화면으로 이동
4. 재발급 시 Refresh Token을 교체(Rotation)하고 계정 상태를 다시 확인 → 비활성·삭제된 계정은 최대 30분 안에 접근 차단
5. 로그아웃(#7) → DB의 Refresh Token 삭제, 두 쿠키 만료

**CSRF · CORS**

| 항목 | 규칙 |
|---|---|
| CSRF | Spring Security CSRF 비활성. 근거: 인증 쿠키가 `SameSite=Strict`라 외부 사이트 요청에는 쿠키가 전송되지 않음 + CORS Origin 제한 |
| CORS 허용 Origin | 사용자 사이트 URL, 관리자 사이트 URL만. 환경변수 `ITDO_CORS_ORIGINS` (쉼표 구분, 로컬 예: `http://localhost:3000`) |
| CORS 기타 | `allowCredentials=true`, Methods `GET, POST, PUT, PATCH, DELETE`, `OPTIONS` preflight 허용 |
| Frontend 요청 | `fetch(..., { credentials: "include" })` |
| Session | `SessionCreationPolicy.STATELESS` |

> 운영 도메인이 서로 다른 등록 도메인으로 바뀌면(Cross-Site) `SameSite=None` + CSRF 토큰이 필요합니다. 이 경우 §2.6을 개정합니다.

### 2.7 보안 · 남용 방지

| 대상 | 정책 |
|---|---|
| `POST /api/public/inquiries` | IP당 10분 5회 제한(초과 시 429). Honeypot 필드 `website`가 비어 있지 않으면 저장하지 않고 201 응답 |
| `POST /api/admin/auth/login` | 같은 아이디 5회 연속 실패 시 10분 잠금 → 잠금 중 `ACCOUNT_LOCKED` |
| 로그인 에러 | 아이디 없음/비밀번호 불일치를 구분하지 않음(`INVALID_CREDENTIALS`). 계정 상태 에러는 비밀번호 검증 성공 후에만 반환 |
| 응답 DTO | 엔티티 직접 반환 금지. `password` 등 민감 필드 미포함 |
| 로그 | 비밀번호, 토큰, 문의 연락처·이메일 등 개인정보는 로그에 남기지 않음 |
| 개인정보 보유 | 문의 데이터는 접수일(`created_at`)로부터 **1년** 보관 후 파기. 매일 03:00(KST) 배치(`@Scheduled`)가 기한 지난 문의와 첨부파일을 물리 삭제. 개인정보 수집·이용 동의 문구에 보유 기간 1년 명시 |

### 2.7.1 메일 발송

| 항목 | 규칙 |
|---|---|
| 구현 | `spring-boot-starter-mail` (`JavaMailSender`) + SMTP |
| SMTP 제공자 | 회사 도메인 메일의 SMTP 우선. 사용 불가 시 AWS SES(SMTP 인터페이스) — 코드 변경 없이 설정값만 교체 |
| 설정 | 환경변수 `ITDO_MAIL_HOST`, `ITDO_MAIL_PORT`, `ITDO_MAIL_USERNAME`, `ITDO_MAIL_PASSWORD`, `ITDO_MAIL_FROM`, `ITDO_MAIL_NOTIFY_TO` |
| 발송 시점 | 문의 저장 트랜잭션 커밋 후 (`@TransactionalEventListener(phase = AFTER_COMMIT)`) |
| 비동기 | `@Async`. 메일 실패가 API 응답을 지연시키거나 실패시키지 않음 |
| 발송 대상 | ① 고객: 접수 확인 메일 ② 내부 담당자(`ITDO_MAIL_NOTIFY_TO`): 신규 문의 알림 (관리자 상세 링크 포함, 개인정보 본문 최소화) |
| 실패 처리 | 에러 로그 기록. 재시도 없음 (v1.0) |
| 발신 주소 | 회사 도메인 주소 (예: `no-reply@{회사 도메인}`). 스팸 분류 방지를 위해 도메인 SPF·DKIM 설정 필요 |

### 2.8 파일

| 항목 | 문의 첨부 (#1) | 포트폴리오 썸네일 (#22, #23) |
|---|---|---|
| 허용 형식 | pdf, doc, docx, ppt, pptx, hwp, hwpx, zip | jpg, jpeg, png, webp |
| 최대 크기 | 10MB | 5MB |
| 검증 | 확장자 + MIME 타입 | 확장자 + MIME 타입 |
| 저장 경로 | `${ITDO_UPLOAD_DIR}/inquiries/{yyyy}/{MM}/{uuid}.{ext}` | `${ITDO_UPLOAD_DIR}/portfolios/{uuid}.{ext}` |
| 저장 파일명 | UUID (원본 파일명은 DB에만 저장) | UUID |
| 공개 여부 | 비공개. #17로만 다운로드 | 공개. `/uploads/portfolios/**` 정적 제공 |
| 삭제 | 문의 삭제 시 함께 삭제 | 교체·삭제 시 기존 파일 삭제 |

`spring.servlet.multipart.max-file-size=10MB`, `max-request-size=12MB`. 한도 초과는 `FILE_TOO_LARGE`로 변환.

### 2.9 Enum

| Enum | 값 | 표시 문구 |
|---|---|---|
| `ServiceType` | `WEBSITE` | 웹사이트 구축 |
| | `WEB_SERVICE` | 웹 서비스 개발 |
| | `DEVOPS` | 인프라 · DevOps |
| | `MAINTENANCE` | 유지보수 · 운영 |
| | `UNDECIDED` | 아직 모르겠어요 (문의 전용) |
| `Schedule` | `WITHIN_1_MONTH` · `ONE_TO_THREE_MONTHS` · `AFTER_3_MONTHS` · `UNDECIDED` | 1개월 이내 · 1–3개월 · 3개월 이후 · 미정 |
| `InquiryStatus` | `RECEIVED` · `IN_PROGRESS` · `COMPLETED` | 접수 · 상담 중 · 완료 |
| `AdminRole` | `MASTER` · `ADMIN` | 최고 관리자 · 관리자 |
| `AdminStatus` | `PENDING` · `ACTIVE` · `INACTIVE` · `REJECTED` · `DELETED` | 승인 대기 · 활성 · 비활성 · 반려 · 삭제 |

### 2.10 버전 관리

URL에 버전을 두지 않습니다(현재 v1). 하위 호환이 깨지는 변경이 생기면 `/api/v2/**`를 신설하고 기존 경로는 일정 기간 유지합니다. 필드 추가는 호환 변경으로 간주하며, Frontend는 모르는 필드를 무시합니다.

---

## 3. Public API

### #1 문의 접수

`POST /api/public/inquiries` · Public · `multipart/form-data`

**Parts**

| Part | Type | Required | Description |
|---|---|:---:|---|
| `request` | JSON | Y | 문의 내용 |
| `file` | File | N | 기획서·RFP (§2.8) |

**`request`**

| Field | Type | Required | Constraint | Description |
|---|---|:---:|---|---|
| `name` | String | Y | 1–50 | 이름 |
| `company` | String | N | ≤100 | 회사 / 브랜드 |
| `phone` | String | Y | `^[0-9-]{9,20}$` | 연락처 |
| `email` | String | Y | Email, ≤255 | 이메일 |
| `services` | ServiceType[] | N | 중복 불가 | 필요한 서비스. 화면의 `svc` 체크박스에서 선택한 항목. 미선택 가능 |
| `budget` | String | N | ≤100 | 화면의 예산 라디오에서 고른 항목. 기본값은 `미정`; 실제 예산 구간명은 기획에서 확정한 뒤 반영 |
| `schedule` | Schedule | N | | 희망 오픈 시기 |
| `message` | String | N | ≤5000 | 프로젝트 내용 |
| `referenceUrl` | String | N | URL(http/https), ≤500 | 참고 사이트 |
| `privacyAgreed` | Boolean | Y | `true` | 개인정보 수집·이용 동의 |
| `website` | String | N | — | 선택형 봇 방지 입력. 화면에는 보이지 않고 DB에 저장하지 않음 (§2.7) |

```json
{
  "name": "홍길동",
  "company": "길동상사",
  "phone": "010-1234-5678",
  "email": "hong@example.com",
  "services": ["WEBSITE", "MAINTENANCE"],
  "budget": "미정",
  "schedule": "WITHIN_1_MONTH",
  "message": "회사 홈페이지 리뉴얼 문의드립니다.",
  "referenceUrl": "https://example.com",
  "privacyAgreed": true
}
```

**화면 필드 매핑**

| 화면 입력 이름과 값 | API 요청 필드와 값 |
|---|---|
| `svc=웹사이트 구축` | `services=WEBSITE` |
| `svc=웹 서비스 개발` | `services=WEB_SERVICE` |
| `svc=인프라 · DevOps` | `services=DEVOPS` |
| `svc=유지보수 · 운영` | `services=MAINTENANCE` |
| `svc=아직 모르겠어요` | `services=UNDECIDED` |
| `budget` | `budget`에 선택한 라디오 값. 구간 라벨은 기획 자리표시자를 확정한 뒤 반영 |
| `when=1개월 이내` | `schedule=WITHIN_1_MONTH` |
| `when=1–3개월` | `schedule=ONE_TO_THREE_MONTHS` |
| `when=3개월 이후` | `schedule=AFTER_3_MONTHS` |
| `when=미정` | `schedule=UNDECIDED` |
| `ref` | `referenceUrl` |
| `agree` | `privacyAgreed=true` |
| `file` | multipart의 `file` 파트 |

**Response** `201 CREATED`

```json
{ "success": true, "code": "CREATED", "message": "문의가 접수되었습니다.", "data": 12 }
```

**Errors**

| Code | HTTP | Condition |
|---|---:|---|
| `INVALID_FILE` | 400 | 허용되지 않은 파일 형식 |
| `FILE_TOO_LARGE` | 413 | 크기 초과 |

**Side effects**: `status = RECEIVED`로 저장. 커밋 후 고객 접수 확인 메일 + 내부 알림 메일 비동기 발송 (§2.7.1). 메일 실패와 무관하게 201 응답.

---

### #2 포트폴리오 목록

`GET /api/public/portfolios` · Public

`visible = true`만 반환. 정렬: `sortOrder ASC, id DESC`.

**Query**

| Name | Type | Required | Description |
|---|---|:---:|---|
| `category` | ServiceType | N | 분야 필터 (`UNDECIDED` 불가) |
| `featured` | Boolean | N | `true`: 메인 노출 항목만 |
| `limit` | Integer | N | 1–50, 최대 반환 개수 |

사용처: Work `?category=DEVOPS` · Home `?featured=true&limit=4`

**Response** `200 SUCCESS` — 배열(페이지 없음)

```json
[
  {
    "id": 3,
    "title": "OO 쇼핑몰 리뉴얼",
    "category": "WEBSITE",
    "thumbnailUrl": "/uploads/portfolios/5f1c...e2.webp",
    "linkUrl": "https://example.com"
  }
]
```

---

### #3 포트폴리오 상세 `N`

`GET /api/public/portfolios/{id}` · Public

**Response** `200 SUCCESS` — #21 응답에서 `visible`, `featured`, `sortOrder` 제외

**Errors**: `PORTFOLIO_NOT_FOUND` 404 (미존재 또는 `visible = false`)

---

## 4. Auth API

### #4 관리자 가입 신청

`POST /api/admin/auth/signup` · Public

**Request**

| Field | Type | Required | Constraint |
|---|---|:---:|---|
| `username` | String | Y | ≤50 |
| `password` | String | Y | 8–72 (BCrypt 입력 한도) |
| `name` | String | Y | ≤255 |
| `email` | String | Y | Email, ≤255 |

**Response** `201 CREATED` — `data`: 계정 id

**Errors**

| Code | HTTP | Condition |
|---|---:|---|
| `DUPLICATE_USERNAME` | 409 | 아이디 중복 (`DELETED` 계정 포함) |

**Side effects**: `role = ADMIN`, `status = PENDING`으로 저장. 승인 전 로그인 불가.

---

### #5 아이디 사용 가능 여부 `N`

`GET /api/admin/auth/check-username?username={username}` · Public

**Response** `200 SUCCESS`

```json
{ "available": false }
```

---

### #6 로그인

`POST /api/admin/auth/login` · Public

**Request**

```json
{ "username": "eddy", "password": "********" }
```

**Response** `200 LOGIN_SUCCESS` + `Set-Cookie: ITDO_AT`, `ITDO_RT` (§2.6). 토큰 값은 Body에 포함하지 않음

```json
{ "id": 1, "username": "eddy", "name": "에디", "role": "ADMIN" }
```

**Errors** (판정 순서대로)

| Code | HTTP | Condition |
|---|---:|---|
| `ACCOUNT_LOCKED` | 423 | 연속 실패로 잠금 중 (§2.7) |
| `INVALID_CREDENTIALS` | 401 | 아이디 없음 또는 비밀번호 불일치 |
| `ACCOUNT_PENDING` | 403 | `PENDING` |
| `ACCOUNT_REJECTED` | 403 | `REJECTED` |
| `ACCOUNT_INACTIVE` | 403 | `INACTIVE`, `DELETED` |

---

### #7 로그아웃

`POST /api/admin/auth/logout` · Admin

DB의 해당 Refresh Token 삭제 + `ITDO_AT`, `ITDO_RT` 쿠키 만료(`Max-Age=0`). Access Token이 만료된 상태에서도 성공 처리(멱등).

**Response** `200 LOGOUT_SUCCESS`

---

### #8 Access Token 재발급

`POST /api/admin/auth/refresh` · Refresh Token 쿠키 · Body 없음

`ITDO_RT` 검증 → 계정 상태 확인 → 새 Access Token + 새 Refresh Token 발급(기존 Refresh Token 폐기).

**Response** `200 SUCCESS` + `Set-Cookie: ITDO_AT`, `ITDO_RT`, `data: null`

**Errors**

| Code | HTTP | Condition |
|---|---:|---|
| `INVALID_TOKEN` | 401 | Refresh Token 없음·만료·DB에 없음(이미 사용/로그아웃) |
| `ACCOUNT_INACTIVE` | 403 | 발급 이후 계정이 `INACTIVE`/`DELETED`로 변경됨 |

실패 시 두 쿠키를 만료시키고, Frontend는 로그인 화면으로 이동합니다.

---

### #9 현재 로그인 관리자 조회

`GET /api/admin/auth/me` · Admin

**Response** `200 SUCCESS` — #6 응답 `data`와 동일 (DB 기준 최신 정보)

Frontend는 관리자 영역 진입 시 호출합니다. `TOKEN_EXPIRED`면 #8 후 재시도, 그 외 401이면 로그인 화면으로 이동, `role`로 Master 메뉴 노출을 결정합니다.

---

## 5. Account API (Master)

### #10 관리자 계정 목록

`GET /api/admin/accounts` · Master

**Query**: `status`(AdminStatus, 미지정 시 `DELETED` 제외 전체), `page`, `size`. 정렬: `createdAt DESC`

**Response** `200 SUCCESS` — Page of:

```json
{
  "id": 5,
  "username": "newbie",
  "name": "신입",
  "email": "newbie@example.com",
  "role": "ADMIN",
  "status": "PENDING",
  "processedBy": null,
  "processedAt": null,
  "rejectionReason": null,
  "createdAt": "2026-12-17T19:00:00"
}
```

---

### #11 가입 승인

`PATCH /api/admin/accounts/{id}/approve` · Master · Body 없음

`PENDING → ACTIVE`. `processed_by` = 현재 관리자 id, `processed_at` = 현재 시각.

**Response** `200 UPDATED`

**Errors**

| Code | HTTP | Condition |
|---|---:|---|
| `ADMIN_NOT_FOUND` | 404 | 계정 없음 |
| `ACCOUNT_ALREADY_PROCESSED` | 409 | 현재 상태가 `PENDING`이 아님 |

---

### #12 가입 반려

`PATCH /api/admin/accounts/{id}/reject` · Master

**Request**

| Field | Type | Required | Constraint |
|---|---|:---:|---|
| `reason` | String | N | ≤500 |

`PENDING → REJECTED`. `processed_by`, `processed_at`, `rejection_reason` 저장.

**Response** `200 UPDATED` · **Errors**: #10과 동일

---

### #13 계정 활성/비활성 `N`

`PATCH /api/admin/accounts/{id}/status` · Master

**Request**: `{ "status": "INACTIVE" }` — `ACTIVE` ↔ `INACTIVE`만 허용

**Response** `200 UPDATED`

**Errors**

| Code | HTTP | Condition |
|---|---:|---|
| `ADMIN_NOT_FOUND` | 404 | 계정 없음 |
| `MASTER_ACCOUNT_PROTECTED` | 403 | 대상이 MASTER |
| `INVALID_STATUS_TRANSITION` | 409 | 현재 상태가 `ACTIVE`/`INACTIVE`가 아니거나 허용되지 않은 값 |

---

### #14 계정 삭제 `N`

`DELETE /api/admin/accounts/{id}` · Master

논리 삭제(`status = DELETED`). 아이디 재사용 불가.

**Response** `200 DELETED`

**Errors**: `ADMIN_NOT_FOUND` 404 · `MASTER_ACCOUNT_PROTECTED` 403

---

## 6. Inquiry API (Admin)

### #15 문의 목록

`GET /api/admin/inquiries` · Admin

**Query**

| Name | Type | Description |
|---|---|---|
| `status` | InquiryStatus | 상태 필터 |
| `keyword` | String | 이름·회사·이메일 부분 일치 |
| `from`, `to` | Date (`yyyy-MM-dd`) | 접수일 범위 |
| `page`, `size` | Integer | §2.4 |

정렬: `createdAt DESC`

**Response** `200 SUCCESS` — Page of:

```json
{
  "id": 12,
  "name": "홍길동",
  "company": "길동상사",
  "services": ["WEBSITE", "MAINTENANCE"],
  "status": "RECEIVED",
  "hasAttachment": true,
  "createdAt": "2026-12-17T19:00:00"
}
```

---

### #16 문의 상세

`GET /api/admin/inquiries/{id}` · Admin

**Response** `200 SUCCESS`

```json
{
  "id": 12,
  "name": "홍길동",
  "company": "길동상사",
  "phone": "010-1234-5678",
  "email": "hong@example.com",
  "services": ["WEBSITE", "MAINTENANCE"],
  "budget": "미정",
  "schedule": "WITHIN_1_MONTH",
  "message": "회사 홈페이지 리뉴얼 문의드립니다.",
  "referenceUrl": "https://example.com",
  "attachment": { "originalName": "RFP.pdf", "size": 204800 },
  "status": "IN_PROGRESS",
  "adminMemo": "12/18 통화 예정",
  "createdAt": "2026-12-17T19:00:00",
  "updatedAt": "2026-12-17T20:00:00"
}
```

`attachment`는 첨부가 없으면 `null`.

**Errors**: `INQUIRY_NOT_FOUND` 404

---

### #17 문의 상태·메모 수정

`PATCH /api/admin/inquiries/{id}` · Admin

전달된 필드만 반영(Partial update).

| Field | Type | Required | Constraint |
|---|---|:---:|---|
| `status` | InquiryStatus | N | |
| `adminMemo` | String | N | ≤2000 |

**Response** `200 UPDATED` · **Errors**: `INQUIRY_NOT_FOUND` 404

---

### #18 첨부파일 다운로드

`GET /api/admin/inquiries/{id}/attachment` · Admin

**Response** `200` (binary)

| Header | Value |
|---|---|
| `Content-Type` | 저장된 MIME 타입 |
| `Content-Disposition` | `attachment; filename*=UTF-8''{URL 인코딩된 원본 파일명}` |
| `Cache-Control` | `no-store` |

**Errors** (JSON): `INQUIRY_NOT_FOUND` 404 · `ATTACHMENT_NOT_FOUND` 404

---

### #19 문의 삭제 `N`

`DELETE /api/admin/inquiries/{id}` · Admin

물리 삭제(첨부파일 포함). 고객의 파기 요청 등 수동 삭제 용도 (기간 만료 파기는 §2.7 배치가 처리).

**Response** `200 DELETED` · **Errors**: `INQUIRY_NOT_FOUND` 404

---

## 7. Portfolio API (Admin)

### #20 포트폴리오 목록

`GET /api/admin/portfolios` · Admin

**Query**: `category`, `visible`(Boolean), `page`, `size`. 정렬: `sortOrder ASC, id DESC`

**Response** `200 SUCCESS` — Page of:

```json
{
  "id": 3,
  "title": "OO 쇼핑몰 리뉴얼",
  "category": "WEBSITE",
  "thumbnailUrl": "/uploads/portfolios/5f1c...e2.webp",
  "visible": true,
  "featured": true,
  "sortOrder": 1,
  "createdAt": "2026-12-17T19:00:00"
}
```

---

### #21 포트폴리오 상세

`GET /api/admin/portfolios/{id}` · Admin

**Response** `200 SUCCESS`

```json
{
  "id": 3,
  "title": "OO 쇼핑몰 리뉴얼",
  "category": "WEBSITE",
  "description": "반응형 리뉴얼 및 CMS 연동",
  "thumbnailUrl": "/uploads/portfolios/5f1c...e2.webp",
  "linkUrl": "https://example.com",
  "visible": true,
  "featured": true,
  "sortOrder": 1,
  "createdAt": "2026-12-17T19:00:00",
  "updatedAt": "2026-12-17T20:00:00"
}
```

**Errors**: `PORTFOLIO_NOT_FOUND` 404

---

### #22 포트폴리오 등록

`POST /api/admin/portfolios` · Admin · `multipart/form-data`

**Parts**

| Part | Type | Required | Description |
|---|---|:---:|---|
| `request` | JSON | Y | 아래 필드 |
| `thumbnail` | File | Y | 대표 이미지 (§2.8), 권장 비율 16:11 |

**`request`**

| Field | Type | Required | Constraint | Default |
|---|---|:---:|---|---|
| `title` | String | Y | ≤100 | |
| `category` | ServiceType | Y | `UNDECIDED` 불가 | |
| `description` | String | N | ≤1000 | |
| `linkUrl` | String | N | URL(http/https), ≤500 | |
| `visible` | Boolean | N | | `true` |
| `featured` | Boolean | N | | `false` |
| `sortOrder` | Integer | N | 0–9999 | `0` |

**Response** `201 CREATED` — `data`: 포트폴리오 id

**Errors**: `INVALID_FILE` 400 · `FILE_TOO_LARGE` 413

---

### #23 포트폴리오 수정

`PUT /api/admin/portfolios/{id}` · Admin · `multipart/form-data`

`request`는 #21과 동일하며 전체 필드를 전송(Full replace). `thumbnail`은 선택: 전송 시 교체 후 기존 파일 삭제, 미전송 시 유지.

**Response** `200 UPDATED`

**Errors**: `PORTFOLIO_NOT_FOUND` 404 · `INVALID_FILE` 400 · `FILE_TOO_LARGE` 413

---

### #24 포트폴리오 삭제

`DELETE /api/admin/portfolios/{id}` · Admin

물리 삭제(썸네일 파일 포함). 일시 비노출은 #22의 `visible = false` 사용.

**Response** `200 DELETED` · **Errors**: `PORTFOLIO_NOT_FOUND` 404

---

## 8. 신규 응답 코드

`api-response-codes.md`에 도메인 섹션으로 추가할 코드입니다.

| Section | Code | HTTP | Message | Used by |
|---|---|---:|---|---|
| Common | `TOO_MANY_REQUESTS` | 429 | 요청이 너무 많습니다. 잠시 후 다시 시도해 주세요. | #1 |
| Authentication | `TOKEN_EXPIRED` | 401 | 인증이 만료되었습니다. | 인증 API 전체 |
| Authentication | `INVALID_TOKEN` | 401 | 유효하지 않은 인증 정보입니다. | 인증 API 전체, #8 |
| Authentication | `ACCOUNT_LOCKED` | 423 | 로그인 시도가 많아 잠시 후 다시 시도해 주세요. | #6 |
| Admin Accounts | `ACCOUNT_ALREADY_PROCESSED` | 409 | 이미 처리된 가입 신청입니다. | #11, #12 |
| Admin Accounts | `MASTER_ACCOUNT_PROTECTED` | 403 | 최고 관리자 계정은 변경할 수 없습니다. | #13, #14 |
| Admin Accounts | `INVALID_STATUS_TRANSITION` | 409 | 변경할 수 없는 계정 상태입니다. | #13 |
| Inquiries | `INQUIRY_NOT_FOUND` | 404 | 문의를 찾을 수 없습니다. | #16–#19 |
| Inquiries | `ATTACHMENT_NOT_FOUND` | 404 | 첨부파일이 없습니다. | #18 |
| Portfolios | `PORTFOLIO_NOT_FOUND` | 404 | 포트폴리오를 찾을 수 없습니다. | #3, #21, #23, #24 |
| Files | `INVALID_FILE` | 400 | 허용되지 않는 파일 형식입니다. | #1, #22, #23 |
| Files | `FILE_TOO_LARGE` | 413 | 파일 크기가 제한을 초과했습니다. | #1, #22, #23 |

## 9. 데이터 모델

| Table | Status | Key columns |
|---|---|---|
| `admin_accounts` | 존재 (V1) | — |
| `inquiries` | 신규 | name, company, phone, email, budget, schedule, message, reference_url, privacy_agreed_at, status, admin_memo, attachment_path, attachment_original_name, attachment_content_type, attachment_size, created_at, updated_at |
| `admin_refresh_tokens` | 신규 | admin_id (FK), token_hash (UK), expires_at, created_at. 만료 행은 보유 기간 배치에서 함께 정리 |
| `inquiry_services` | 신규 | inquiry_id (FK, cascade delete), service_type. PK(inquiry_id, service_type) |
| `portfolios` | 신규 | title, category, description, thumbnail_path, link_url, visible, featured, sort_order, created_at, updated_at |

- `privacy_agreed_at`: 동의 여부 대신 동의 시각을 저장(증빙 목적).
- `budget`: VARCHAR(100), 화면에서 선택한 예산 항목 문자열.
- `created_at`에 인덱스 (보유 기간 배치 조회용).

## 10. 결정 사항

| # | 항목 | 결정 | 반영 |
|---:|---|---|---|
| 1 | 인증 방식 | 쿠키 기반 JWT (Access 30분 + Refresh 14일, Rotation) | §2.6, #6–#9 |
| 2 | 배포 구성 | 사용자·관리자·API 분리, 같은 도메인의 서브도메인. CORS는 사용자·관리자 URL만 허용 | §2.6 |
| 3 | 예산 | 문의 화면에서 라디오 항목 하나 선택. 실제 예산 구간명은 기획 자리표시자를 확정한 뒤 반영 | #1, §9 |
| 4 | 개인정보 보유 기간 | 접수일로부터 1년, 일일 배치로 파기 | §2.7 |
| 5 | 메일 발송 | Spring Mail + SMTP, 비동기·커밋 후 발송 | §2.7.1 |

## 11. 미결 사항

| # | 항목 | 영향 |
|---:|---|---|
| 1 | SMTP 제공자 (회사 메일 SMTP 사용 가능 여부) | §2.7.1 설정값 |
| 2 | 운영 도메인명 | `ITDO_CORS_ORIGINS`, 쿠키 Domain |