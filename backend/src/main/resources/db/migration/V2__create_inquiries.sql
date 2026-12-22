create table inquiries (
    id bigint auto_increment primary key,
    name varchar(255) not null,
    company varchar(255),
    phone varchar(20) not null,
    email varchar(255) not null,
    budget varchar(255),
    schedule varchar(30),
    message varchar(5000),
    reference_url varchar(500),
    privacy_agreed_at datetime not null,
    status varchar(20) not null default 'RECEIVED',
    admin_memo varchar(2000),
    attachment_path varchar(1000),
    attachment_original_name varchar(255),
    attachment_content_type varchar(255),
    attachment_size bigint,
    created_at datetime not null default current_timestamp,
    updated_at datetime not null default current_timestamp on update current_timestamp,

    constraint chk_inquiries_status check (status in ('RECEIVED', 'IN_PROGRESS', 'COMPLETED')),
    constraint chk_inquiries_schedule check (schedule is null or schedule in ('WITHIN_1_MONTH', 'ONE_TO_THREE_MONTHS', 'AFTER_3_MONTHS', 'UNDECIDED')),
    index idx_inquiries_created_at (created_at)
);

create table inquiry_services (
    inquiry_id bigint not null,
    service_type varchar(50) not null,

    primary key (inquiry_id, service_type),
    constraint chk_inquiry_services_type check (service_type in ('WEBSITE', 'WEB_SERVICE', 'DEVOPS', 'MAINTENANCE', 'UNDECIDED')),
    constraint fk_inquiry_services_inquiry foreign key (inquiry_id) references inquiries(id) on delete cascade
);
