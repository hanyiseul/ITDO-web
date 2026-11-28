create table admin_accounts (
    id bigint auto_increment primary key,
    username varchar(50) not null unique,
    password varchar(255) not null,
    name varchar(255) not null,
    email varchar(255) not null,
    role varchar(50) not null,
    status varchar(20) not null,
    master_slot tinyint
        generated always as(
            case
                when role = 'MASTER' then 1
                else null
            end
    ) stored,
    processed_by bigint,
    processed_at datetime,
    rejection_reason varchar(500),
    created_at datetime not null default current_timestamp,
    updated_at datetime not null default current_timestamp on update current_timestamp,

    foreign key (processed_by) references admin_accounts(id),
    constraint admin_role check(role in ('MASTER', 'ADMIN')),
    constraint admin_status check(status in ('PENDING', 'ACTIVE', 'INACTIVE', 'REJECTED', 'DELETED')),
    constraint master_status check((role = 'MASTER' and status = 'ACTIVE') or role = 'ADMIN'),
    constraint unique_master_slot unique(master_slot)
)