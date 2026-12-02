package org.example.annotations.annotation;

import org.example.annotations.annotation.model.Person;
import org.example.annotations.annotation.model.User;
import org.example.annotations.annotation.processor.SerializerProcessor;

import java.lang.reflect.InvocationTargetException;

public class Main {
    static void main() throws InvocationTargetException, IllegalAccessException {
        var processor = new SerializerProcessor();
        System.out.println(processor.serializer(new Person(1, "João da Silva", 26)));
        System.out.println(processor.serializer(new User(2, "Maria Silva", 30, 3222.24)));
    }
}
