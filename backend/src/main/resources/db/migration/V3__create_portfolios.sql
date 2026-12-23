create table portfolios (
    id bigint auto_increment primary key,
    title varchar(100) not null,
    category varchar(50) not null,
    description varchar(1000),
    thumbnail_path varchar(1000) not null,
    link_url varchar(500),
    visible boolean not null default true,
    featured boolean not null default false,
    sort_order int not null default 0,
    created_at datetime not null default current_timestamp,
    updated_at datetime not null default current_timestamp on update current_timestamp,

    constraint chk_portfolios_category check (
        category in ('WEBSITE', 'WEB_SERVICE', 'DEVOPS', 'MAINTENANCE')
    ),
    constraint chk_portfolios_sort_order check (sort_order >= 0),
    index idx_portfolios_public_order (visible, sort_order, id),
    index idx_portfolios_category (category)
);
