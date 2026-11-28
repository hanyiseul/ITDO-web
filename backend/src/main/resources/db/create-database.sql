-- database 생성
create database if not exists itdo
character set utf8mb4 
collate utf8mb4_unicode_ci;

-- 계정 생성
create user 'itdo'@'localhost' identified by 'itdo1234';

-- 권한 부여
grant all privileges on itdo.* to 'itdo'@'localhost';
