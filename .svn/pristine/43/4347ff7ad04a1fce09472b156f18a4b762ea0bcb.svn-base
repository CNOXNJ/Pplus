package com.csc.fsg.life.biz.meta;

import java.lang.annotation.*;

@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface MetaData {
    int size() default 0;
    int occurrenceCount() default 1;
    int scale() default 0;
    int offset() default 0;
    boolean required() default false;
    String avref() default "";
    boolean forceAvmBase() default false;
}