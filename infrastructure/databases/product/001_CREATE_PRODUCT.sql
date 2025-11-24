DO $$
BEGIN
    IF NOT EXISTS (SELECT FROM pg_database WHERE datname = 'product') THEN
       CREATE DATABASE product;
END IF;
END $$;