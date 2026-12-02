package org.example.annotations.annotation.model;

import org.example.annotations.annotation.SerializerType;

import static org.example.annotations.annotation.FieldFormatEnum.SNAKE_CASE;

@SerializerType(fieldFormat = SNAKE_CASE)
public record User(long id, String fullName, int age, double salary) {

}
