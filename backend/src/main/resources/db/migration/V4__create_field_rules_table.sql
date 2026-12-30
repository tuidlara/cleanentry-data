CREATE TABLE field_rules (
    id UUID PRIMARY KEY,
    field_id UUID NOT NULL,
    type VARCHAR(30) NOT NULL,
    value TEXT,

    CONSTRAINT fk_field_rules_field
        FOREIGN KEY (field_id) REFERENCES schema_fields(id),

    CONSTRAINT uk_field_rules_type
        UNIQUE (field_id, type)
);