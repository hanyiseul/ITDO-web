# 문의 테이블

## 1. 테이블 정보

| 항목 | 내용 |
|---|---|
| 테이블 | `inquiries` |
| 설명 | 공개 프로젝트 문의 정보 |
| 기본 키 | `id` |
| 마이그레이션 | `V2__create_inquiries.sql` |

## 2. 문의 컬럼

| 컬럼 | 자료형 | NULL | 키 | 설명 |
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
| attachment_size | BIGINT | YES | | 파일 크기 (바이트) |
| created_at | DATETIME | NO | | 접수 시각 |
| updated_at | DATETIME | NO | | 마지막 수정 시각 |

## 3. 문의 서비스 선택

`services`는 여러 값을 받을 수 있어 선택한 서비스마다 `inquiry_services`에 한 행을 저장
서비스 코드는 API 명세의 `ServiceType` 값으로 제한

| 컬럼 | 자료형 | NULL | 키 | 설명 |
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

- 기본 키: `(inquiry_id, service_type)`
- 문의를 삭제하면 해당 문의의 서비스 선택도 함께 삭제
- `UNDECIDED`는 문의에서만 허용하며, 포트폴리오에서는 애플리케이션 검증으로 거부

## 4. 일정과 상태 값

| 필드 | 허용 값 |
|---|---|
| schedule | `WITHIN_1_MONTH`, `ONE_TO_THREE_MONTHS`, `AFTER_3_MONTHS`, `UNDECIDED` |
| status | `RECEIVED`, `IN_PROGRESS`, `COMPLETED` |

새 문의는 `RECEIVED` 상태로 시작한다.

## 5. 기본값과 인덱스

| 컬럼 | 설정 |
|---|---|
| id | AUTO_INCREMENT |
| status | DEFAULT `RECEIVED` |
| created_at | DEFAULT CURRENT_TIMESTAMP |
| updated_at | DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP |
| created_at | 보유 기간 정리와 날짜 범위 조회를 위한 인덱스 |

## 6. 데이터 규칙

- `budget`는 현재 예산 입력 화면이 숨겨져 있고 요청에서도 생략할 수 있으므로 NULL을 허용
- `website`는 봇을 확인하기 위한 허니팟 요청 필드이며 DB에 저장하지 않음
- `privacyAgreed`는 동의 시각으로 변환해 `privacy_agreed_at`에 저장
- 업로드한 파일 내용은 디스크에 저장하고, DB에는 파일의 메타데이터와 경로만 저장
- 문의와 첨부파일은 접수일로부터 1년 뒤 삭제
- 연락처와 이메일 주소는 로그에 기록하지 않음

## 7. API 매핑

| API 필드 | DB 위치 |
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
| multipart `file` | 첨부파일 메타데이터 컬럼; 파일 내용은 디스크 |

## 8. 참고 문서

- API: `docs/api-spec.md` — #1, §2.7–§2.9, §9
- Migration: `../migration/V2__create_inquiries.sql`
