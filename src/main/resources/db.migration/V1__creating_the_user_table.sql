create table users
(
    id             uuid         not null
        constraint users_pk
            primary key,
    email          varchar(255) not null
        constraint users_unique_email
            unique,
    password_harsh varchar(255)
);

