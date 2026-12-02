package org.example.annotations.annotation;

import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import static java.lang.annotation.ElementType.TYPE;
import static java.lang.annotation.RetentionPolicy.RUNTIME;
import static org.example.annotations.annotation.FieldFormatEnum.CAMEL_CASE;

@Retention(RUNTIME)
@Target(TYPE)
public @interface SerializerType {

    FieldFormatEnum fieldFormat() default CAMEL_CASE;

    boolean prettify() default true;

}
