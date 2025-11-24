create schema if not exists app;

create table app.products
(
    id         SERIAL PRIMARY KEY,
    title      VARCHAR(50) NOT NULL CHECK (length(trim(title)) >= 3),
    details    VARCHAR(1000),
    price      NUMERIC(38, 2) NOT NULL ,
    created_at TIMESTAMP WITHOUT TIME ZONE NOT NULL DEFAULT (now() AT TIME ZONE 'utc'),
    updated_at TIMESTAMP WITHOUT TIME ZONE NOT NULL DEFAULT (now() AT TIME ZONE 'utc')
);