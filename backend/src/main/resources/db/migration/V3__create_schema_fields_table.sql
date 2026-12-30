CREATE TABLE schema_fields (
    id UUID PRIMARY KEY,
    schema_id UUID NOT NULL,
    name VARCHAR(100) NOT NULL,
    type VARCHAR(20) NOT NULL,
    required BOOLEAN NOT NULL,
    position INTEGER NOT NULL,

    CONSTRAINT fk_schema_fields_schema
        FOREIGN KEY (schema_id) REFERENCES schemas(id),

    CONSTRAINT uk_schema_fields_name
        UNIQUE (schema_id, name),

    CONSTRAINT chk_schema_fields_position
        CHECK (position >= 0)
);