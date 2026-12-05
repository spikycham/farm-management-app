CREATE TYPE user_role AS ENUM (
    'Root',
    'Admin',
    'Collector',
    'User'
);

ALTER TABLE users ALTER COLUMN role DROP DEFAULT;
ALTER TABLE users ALTER COLUMN role TYPE user_role USING role::text::user_role;