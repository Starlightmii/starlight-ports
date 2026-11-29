package com.squareup.wire;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes2.dex */
@Retention(RetentionPolicy.RUNTIME)
public @interface m {
    String adapter();

    String keyAdapter() default "";

    WireField$Label label() default WireField$Label.OPTIONAL;

    boolean redacted() default false;

    int tag();
}
