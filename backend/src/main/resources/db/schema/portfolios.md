# Portfolios

## 1. Table Information

| 항목 | 내용 |
|---|---|
| Table | `portfolios` |
| Description | 공개·관리자 포트폴리오 정보 |
| Primary Key | `id` |
| Database | MySQL 8.4 |
| Migration | `V3__create_portfolios.sql` |

## 2. Columns

| Column | Type | NULL | Key | Description |
|---|---|---|---|---|
| id | BIGINT | NO | PK | 포트폴리오 ID |
| title | VARCHAR(100) | NO | | 프로젝트 제목 |
| category | VARCHAR(50) | NO | | 서비스 분야 코드 |
| description | VARCHAR(1000) | YES | | 프로젝트 설명 |
| thumbnail_path | VARCHAR(1000) | NO | | 썸네일 파일 저장 경로 |
| link_url | VARCHAR(500) | YES | | 프로젝트 외부 링크 |
| visible | BOOLEAN | NO | | 공개 여부 |
| featured | BOOLEAN | NO | | 메인 대표 노출 여부 |
| sort_order | INT | NO | | 목록 정렬 순서 |
| created_at | DATETIME | NO | | 등록 일시 |
| updated_at | DATETIME | NO | | 수정 일시 |

## 3. Defaults and Generated Values

| Column | Setting |
|---|---|
| id | AUTO_INCREMENT |
| visible | DEFAULT `true` |
| featured | DEFAULT `false` |
| sort_order | DEFAULT `0` |
| created_at | DEFAULT CURRENT_TIMESTAMP |
| updated_at | DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP |

## 4. Category Values

포트폴리오 분야는 `ServiceType`을 사용하지만, `UNDECIDED`는 문의 전용이므로 포트폴리오에는 저장하지 않음

| Value | Display Name |
|---|---|
| WEBSITE | 웹사이트 구축 |
| WEB_SERVICE | 웹 서비스 개발 |
| DEVOPS | 인프라 · DevOps |
| MAINTENANCE | 유지보수 · 운영 |

## 5. Constraints and Indexes

| Constraint / Index | Column | Description |
|---|---|---|
| PRIMARY KEY | `id` | 포트폴리오를 고유하게 식별 |
| CHECK | `category` | 허용된 서비스 분야만 저장 |
| CHECK | `sort_order` | 0 이상만 허용 |
| INDEX | `visible, sort_order, id` | 공개 목록 정렬 조회 최적화 |
| INDEX | `category` | 분야별 포트폴리오 조회 최적화 |

## 6. Visibility and Featured Rules

- `visible = true`인 항목만 공개 포트폴리오 API에서 반환
- `visible = false`인 항목은 관리자 API에서만 조회
- `featured = true`인 항목은 메인 화면 대표 포트폴리오 후보가 됨
- 메인 화면에서는 `featured = true`인 항목을 `sort_order ASC, id DESC` 순서로 조회
- `sort_order`가 낮을수록 먼저 노출

## 7. File Rules

- 썸네일 원본 파일은 DB가 아니라 `${ITDO_UPLOAD_DIR}/portfolios/` 아래에 저장
- `thumbnail_path`에는 저장된 파일 경로만 기록
- 파일명은 UUID로 생성해 같은 원본 파일명이 충돌하지 않게 함
- 허용 확장자는 `jpg`, `jpeg`, `png`, `webp`로 제한
- 썸네일 교체 또는 포트폴리오 삭제 시 기존 파일도 함께 삭제

## 8. API Mapping

| API field | Database column |
|---|---|
| `id` | `portfolios.id` |
| `title` | `portfolios.title` |
| `category` | `portfolios.category` |
| `description` | `portfolios.description` |
| `thumbnailUrl` | `thumbnail_path`를 공개 URL로 변환 |
| `linkUrl` | `portfolios.link_url` |
| `visible` | `portfolios.visible` |
| `featured` | `portfolios.featured` |
| `sortOrder` | `portfolios.sort_order` |
| `createdAt` | `portfolios.created_at` |
| `updatedAt` | `portfolios.updated_at` |

## 9. References

- API: `docs/api-spec.md` — #2, #3, #20–#24
- Migration: `../migration/V3__create_portfolios.sql`
- Upload rules: `docs/api-spec.md` — §2.8
