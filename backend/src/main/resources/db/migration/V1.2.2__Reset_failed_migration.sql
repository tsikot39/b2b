-- Reset failed migration V1.2.1
-- Remove the failed migration entry from flyway_schema_history
DELETE FROM flyway_schema_history WHERE version = '1.2.1';
