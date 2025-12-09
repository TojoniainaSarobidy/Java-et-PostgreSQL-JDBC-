CREATE USER product_manager_user WITH PASSWORD '123456';
CREATE DATABASE product_management_db;
ALTER SHEMA public OWNER TO product_manager_user;
GRANT ALL PRIVILEGES ON SCHEMA public TO product_manager_user;