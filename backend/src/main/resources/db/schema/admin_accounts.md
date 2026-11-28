# Admin Accounts

## 1. Table Information

| 항목 | 내용 |
|---|---|
| Table | `admin_accounts` |
| Description | 관리자 계정 정보 |
| Primary Key | `id` |
| Database | MySQL 8.4 |
| Migration | `V1__create_admin_accounts.sql` |

## 2. Columns

| Column | Type | NULL | Key | Description |
|---|---|---|---|---|
| id | BIGINT | NO | PK | 계정 ID |
| username | VARCHAR(50) | NO | UK | 로그인 아이디 |
| password | VARCHAR(255) | NO | | 비밀번호 해시 |
| name | VARCHAR(255) | NO | | 관리자 이름 |
| email | VARCHAR(255) | NO | | 이메일 |
| role | VARCHAR(50) | NO | | 관리자 권한 |
| status | VARCHAR(20) | NO | | 계정 상태 |
| master_slot | TINYINT | YES | UK | MASTER 중복 제한용 생성 컬럼 |
| processed_by | BIGINT | YES | FK | 처리 관리자 ID |
| processed_at | DATETIME | YES | | 처리 일시 |
| rejection_reason | VARCHAR(500) | YES | | 반려 사유 |
| created_at | DATETIME | NO | | 생성 일시 |
| updated_at | DATETIME | NO | | 수정 일시 |

### Default & Generated Values

| Column | Setting |
|---|---|
| id | AUTO_INCREMENT |
| master_slot | GENERATED ALWAYS AS |
| created_at | DEFAULT CURRENT_TIMESTAMP |
| updated_at | DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP |

## 3. Role

| Value | Description |
|---|---|
| MASTER | 최고 관리자 |
| ADMIN | 일반 관리자 |

- MASTER 계정은 최대 1개까지 등록 가능
- MASTER 계정의 상태는 `ACTIVE`로 제한

## 4. Status

| Value | Description |
|---|---|
| PENDING | 승인 대기 |
| ACTIVE | 활성 |
| INACTIVE | 비활성 |
| REJECTED | 가입 반려 |
| DELETED | 삭제 |

계정 삭제 시 레코드는 유지하고 `status`를 `DELETED`로 변경한다.

## 5. Constraints

| Constraint | Column | Description |
|---|---|---|
| PRIMARY KEY | id | 기본키 |
| UNIQUE | username | 아이디 중복 방지 |
| UNIQUE | master_slot | MASTER 계정 중복 방지 |
| FOREIGN KEY | processed_by | `admin_accounts.id` 참조 |
| CHECK | role | MASTER, ADMIN만 허용 |
| CHECK | status | 지정된 상태만 허용 |
| CHECK | master_status | MASTER는 ACTIVE만 허용 |

### MASTER Account

`master_slot`은 `role` 값에 따라 자동 생성

| role | master_slot |
|---|---|
| MASTER | 1 |
| ADMIN | NULL |

`master_slot`에 UNIQUE를 적용해 MASTER 계정이 두 개 이상 등록 불가능
MySQL에서는 UNIQUE 컬럼에 여러 개의 NULL 값을 허용

## 6. Account Processing

`processed_by`는 가입 승인 또는 반려를 처리한 관리자 계정의 ID를 저장

- `processed_by`: 처리 관리자 ID
- `processed_at`: 처리 일시
- `rejection_reason`: 반려 사유

초기 MASTER 계정 등 승인·반려 절차를 거치지 않은 계정은 처리 정보가 NULL

## 7. Data Management Rules

| 항목 | 규칙 |
|---|---|
| Username | 중복 불가, DELETED 상태에서도 재사용 불가 |
| Email | 중복 허용 |
| Password | BCrypt 해시 저장 |
| Account Deletion | 논리적 삭제 |
| MASTER Deletion | 서비스 로직에서 제한 |
| MASTER Role Change | 서비스 로직에서 제한 |

## 8. References

- Migration: `../migration/V1__create_admin_accounts.sql`
- Database Configuration: `../application.properties`