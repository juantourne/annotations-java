package org.example.annotations.annotation.model;

import org.example.annotations.annotation.FieldFormatEnum;
import org.example.annotations.annotation.SerializerMethod;
import org.example.annotations.annotation.SerializerType;

@SerializerType(fieldFormat = FieldFormatEnum.PASCAL_CASE, prettify = false)
public class Person {

    private long id;

    private String name;

    private int age;

    public Person() {
    }

    public Person(long id, String name, int age) {
        this.id = id;
        this.age = age;
        this.name = name;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @SerializerMethod("firstPersonName")
    public String firstName() {
        return name.split(" ")[0];
    }

}
