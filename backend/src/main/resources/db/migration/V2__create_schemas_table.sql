CREATE TABLE schemas (
    id UUID PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    description VARCHAR(500),
    owner_id UUID NOT NULL,
    created_at TIMESTAMP WITH TIME ZONE NOT NULL,
    updated_at TIMESTAMP WITH TIME ZONE NOT NULL,

    CONSTRAINT fk_schemas_owner
        FOREIGN KEY (owner_id) REFERENCES users(id)
);

-- otimiza as consultas de schemas pertencentes a um usuario
CREATE INDEX idx_schemas_owner_id ON schemas(owner_id);