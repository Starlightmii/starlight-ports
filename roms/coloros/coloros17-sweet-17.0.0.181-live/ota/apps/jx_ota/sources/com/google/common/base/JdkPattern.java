package com.google.common.base;

import java.io.Serializable;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
final class JdkPattern extends i implements Serializable {
    private static final long serialVersionUID = 0;
    private final Pattern pattern;

    public JdkPattern(Pattern pattern) {
        pattern.getClass();
        this.pattern = pattern;
    }

    @Override // com.google.common.base.i
    public int flags() {
        return this.pattern.flags();
    }

    @Override // com.google.common.base.i
    public h matcher(CharSequence charSequence) {
        return new q(this.pattern.matcher(charSequence));
    }

    @Override // com.google.common.base.i
    public String pattern() {
        return this.pattern.pattern();
    }

    public String toString() {
        return this.pattern.toString();
    }
}
