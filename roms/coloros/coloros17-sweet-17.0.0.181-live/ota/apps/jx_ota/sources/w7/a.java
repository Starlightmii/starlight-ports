package w7;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes.dex */
@Retention(RetentionPolicy.RUNTIME)
public @interface a {
    String[] formHeaderKey() default {""};

    String[] toReplacedHeaderKey() default {""};
}
