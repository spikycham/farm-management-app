CREATE TYPE user_role AS ENUM (
    'ROOT',
    'ADMIN',
    'COLLECTOR',
    'USER'
);

ALTER TABLE users ALTER COLUMN role DROP DEFAULT;
ALTER TABLE users ALTER COLUMN role TYPE user_role USING role::text::user_role;