package com.google.common.base;

import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public abstract class i {
    public static i compile(String str) {
        str.getClass();
        return new JdkPattern(Pattern.compile(str));
    }

    public static boolean isPcreLike() {
        return true;
    }

    public abstract int flags();

    public abstract h matcher(CharSequence charSequence);

    public abstract String pattern();
}
