package org.example.model;

import org.example.annotation.SerializerType;

import static org.example.annotation.FieldFormatEnum.SNAKE_CASE;

@SerializerType(fieldFormat = SNAKE_CASE)
public record User(long id, String fullName, int age, double salary) {

}
