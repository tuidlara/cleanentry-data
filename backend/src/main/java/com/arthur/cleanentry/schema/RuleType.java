package com.arthur.cleanentry.schema;

// define os tipos de regras de validação disponíveis para os campos
public enum RuleType {
    MIN_LENGTH,
    MAX_LENGTH,
    MIN_VALUE,
    MAX_VALUE,
    REGEX,
    EMAIL,
    CPF,
    UNIQUE,
    ALLOWED_VALUES,
    DIGITS_ONLY
}