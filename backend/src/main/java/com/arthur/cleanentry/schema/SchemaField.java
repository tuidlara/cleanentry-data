package com.arthur.cleanentry.schema;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

import java.util.UUID;

// representa um campo personalizado pertencente a um schema definido pelo usuario
@Entity
@Table(name = "schema_fields")
@Getter
@Setter
@NoArgsConstructor
public class SchemaField {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "schema_id", nullable = false)
    private Schema schema;

    @Column(nullable = false, length = 100)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private FieldType type;

    @Column(nullable = false)
    private boolean required;

    @Column(nullable = false)
    private int position;
}