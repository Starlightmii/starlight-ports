package io.protostuff;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes2.dex */
@Retention(RetentionPolicy.RUNTIME)
public @interface t {
    String alias() default "";

    int groupFilter() default 0;

    int value();
}
