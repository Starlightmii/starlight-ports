package t1;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import s1.m0;
import v1.k;
import x1.o0;

/* JADX INFO: loaded from: classes.dex */
@Retention(RetentionPolicy.RUNTIME)
public @interface d {
    boolean alphabetic() default true;

    boolean asm() default true;

    Class autoTypeCheckHandler() default k.class;

    Class builder() default Void.class;

    Class deserializer() default Void.class;

    String[] ignores() default {};

    String[] includes() default {};

    Class mappingTo() default Void.class;

    m0 naming() default m0.f8817b;

    String[] orders() default {};

    v1.c[] parseFeatures() default {};

    Class[] seeAlso() default {};

    boolean serializeEnumAsJavaBean() default false;

    Class serializer() default Void.class;

    o0[] serialzeFeatures() default {};

    Class[] serialzeFilters() default {};

    String typeKey() default "";

    String typeName() default "";
}
