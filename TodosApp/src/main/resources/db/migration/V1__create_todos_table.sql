CREATE TABLE todos (
    id bigserial primary key,
    title varchar(255) not null,
    description varchar(255) not null,
    owner varchar(255) not nulL,
    created_at timestamp with time zone not null default now(),
    updated_at timestamp with time zone not null default now()
);