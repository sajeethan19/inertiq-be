-- 14 NOV 2025

create schema users;

create table users.students
(
    student_id     integer generated always as identity
        constraint students_pk
            primary key,
    username       varchar(30)           not null
        constraint students_pk_2
            unique,
    firstname      varchar(30)           not null,
    lastname       varchar(30),
    email          varchar(100)          not null
        constraint students_pk_3
            unique,
    profile_img    varchar,
    hased_password varchar               not null,
    deleted        boolean default false not null,
    createdon      timestamp             not null,
    deletedon      timestamp             not null
);

