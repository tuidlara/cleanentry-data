package com.arthur.cleanentry.schema;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

import java.util.UUID;

// representa uma regra de validação configurada para um campo
@Entity
@Table(name = "field_rules")
@Getter
@Setter
@NoArgsConstructor
public class FieldRule {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "field_id", nullable = false)
    private SchemaField field;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private RuleType type;

    // armazena o parametro da regra quando necessário
    @Column(columnDefinition = "TEXT")
    private String value;
}