package com.google.common.primitives;

import com.google.common.base.l;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
final class Shorts$ShortConverter extends l implements Serializable {
    static final l INSTANCE = new Shorts$ShortConverter();
    private static final long serialVersionUID = 1;

    private Shorts$ShortConverter() {
    }

    private Object readResolve() {
        return INSTANCE;
    }

    public String toString() {
        return "Shorts.stringConverter()";
    }

    @Override // com.google.common.base.l
    public String doBackward(Short sh) {
        return sh.toString();
    }

    @Override // com.google.common.base.l
    public Short doForward(String str) {
        return Short.decode(str);
    }
}
