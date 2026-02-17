package com.csc.fsg.life.biz.meta;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* Modifications: ENH988 */

@Target({ElementType.TYPE, ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
public @interface ServiceMetaData {
    String functionalId() default "";
    String eventType() default "";
    boolean validate() default false;
    boolean transaction() default false;
    int isolationLevel() default -1;
}