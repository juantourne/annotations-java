package org.example;

import org.example.model.Person;
import org.example.model.User;
import org.example.processor.SerializerProcessor;

import java.lang.reflect.InvocationTargetException;

public class Main {
    static void main() throws InvocationTargetException, IllegalAccessException {
        var processor = new SerializerProcessor();
        System.out.println(processor.serializer(new Person(1, "João da Silva", 26)));
        System.out.println(processor.serializer(new User(2, "Maria Silva", 30, 3222.24)));
    }
}
