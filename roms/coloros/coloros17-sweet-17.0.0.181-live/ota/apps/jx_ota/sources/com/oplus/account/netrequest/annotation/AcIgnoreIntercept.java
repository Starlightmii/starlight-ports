package com.oplus.account.netrequest.annotation;

import androidx.annotation.Keep;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import okhttp3.z;

/* JADX INFO: loaded from: classes.dex */
@Target({ElementType.METHOD})
@Keep
@Retention(RetentionPolicy.RUNTIME)
public @interface AcIgnoreIntercept {
    Class<? extends z>[] value() default {};
}
