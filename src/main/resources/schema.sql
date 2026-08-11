create table if not exists items(
    id bigint auto_increment primary key,
    item_name varchar(100) not null,
    item_number varchar(50) not null,
    item_description varchar(255),
    is_available boolean not null default true,
    expiration_date varchar(10)
);