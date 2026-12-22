# Inquiries

## 1. Table Information

| 항목 | 내용 |
|---|---|
| Table | `inquiries` |
| Description | 공개 프로젝트 문의 정보 |
| Primary Key | `id` |
| Migration | `V2__create_inquiries.sql` |

## 2. Inquiry Columns

| Column | Type | NULL | Key | Description |
|---|---|---|---|---|
| id | BIGINT | NO | PK | 문의 ID |
| name | VARCHAR(255) | NO | | 문의자 이름 |
| company | VARCHAR(255) | YES | | 회사 또는 브랜드 |
| phone | VARCHAR(20) | NO | | 연락처 |
| email | VARCHAR(255) | NO | | 이메일 |
| budget | VARCHAR(255) | YES | | 예산 선택 항목 (현재 요청에서 생략) |
| schedule | VARCHAR(30) | YES | | 희망 오픈 시기 코드 |
| message | VARCHAR(5000) | YES | | 프로젝트 내용 |
| reference_url | VARCHAR(500) | YES | | 참고 사이트 URL |
| privacy_agreed_at | DATETIME | NO | | 개인정보 수집·이용 동의 시각 |
| status | VARCHAR(20) | NO | | 문의 처리 상태 |
| admin_memo | VARCHAR(2000) | YES | | 관리자 메모 |
| attachment_path | VARCHAR(1000) | YES | | UUID 파일 저장 경로 |
| attachment_original_name | VARCHAR(255) | YES | | 업로드한 원본 파일명 |
| attachment_content_type | VARCHAR(255) | YES | | 파일 MIME 타입 |
| attachment_size | BIGINT | YES | | 파일 크기 (byte) |
| created_at | DATETIME | NO | | 접수 시각 |
| updated_at | DATETIME | NO | | 마지막 수정 시각 |

## 3. Inquiry Service Selections

`services`는 여러 값을 받을 수 있어 선택한 서비스마다 `inquiry_services`에 한 행을 저장한다. 서비스 코드는 API 명세의 `ServiceType` 값으로 제한한다.

| Column | Type | NULL | Key | Description |
|---|---|---|---|---|
| inquiry_id | BIGINT | NO | PK, FK | 문의 ID |
| service_type | VARCHAR(50) | NO | PK | 선택한 `ServiceType` 코드 |

| Value | Display Name |
|---|---|
| WEBSITE | 웹사이트 구축 |
| WEB_SERVICE | 웹 서비스 개발 |
| DEVOPS | 인프라 · DevOps |
| MAINTENANCE | 유지보수 · 운영 |
| UNDECIDED | 아직 모르겠어요 (문의 전용) |

- Primary Key: `(inquiry_id, service_type)`
- Deleting an inquiry deletes its service selections.
- `UNDECIDED` is accepted for inquiries only; portfolio use is rejected by application validation.

## 4. Schedule and Status Values

| Field | Allowed Values |
|---|---|
| schedule | `WITHIN_1_MONTH`, `ONE_TO_THREE_MONTHS`, `AFTER_3_MONTHS`, `UNDECIDED` |
| status | `RECEIVED`, `IN_PROGRESS`, `COMPLETED` |

A new inquiry starts with `RECEIVED` status.

## 5. Defaults and Indexes

| Column | Setting |
|---|---|
| id | AUTO_INCREMENT |
| status | DEFAULT `RECEIVED` |
| created_at | DEFAULT CURRENT_TIMESTAMP |
| updated_at | DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP |
| created_at | INDEX for retention cleanup and date-range queries |

## 6. Data Rules

- `budget` is nullable because the budget input is currently hidden and omitted from requests.
- `website` is a honeypot request field and is not stored in the database.
- `privacyAgreed` is stored as the consent time in `privacy_agreed_at`.
- Uploaded file contents are stored on disk; the database stores file metadata and path.
- Inquiries and their attachments are deleted one year after receipt.
- Contact details and email addresses are not written to logs.

## 7. API Mapping

| API field | Database location |
|---|---|
| `name` | `inquiries.name` |
| `company` | `inquiries.company` |
| `phone` | `inquiries.phone` |
| `email` | `inquiries.email` |
| `services[]` | `inquiry_services.service_type` |
| `budget` | `inquiries.budget` |
| `schedule` | `inquiries.schedule` |
| `message` | `inquiries.message` |
| `referenceUrl` | `inquiries.reference_url` |
| `privacyAgreed` | `inquiries.privacy_agreed_at` |
| multipart `file` | attachment metadata columns; file bytes on disk |

## 8. References

- API: `docs/api-spec.md` — #1, §2.7–§2.9, §9
- Migration: `../migration/V2__create_inquiries.sql`
