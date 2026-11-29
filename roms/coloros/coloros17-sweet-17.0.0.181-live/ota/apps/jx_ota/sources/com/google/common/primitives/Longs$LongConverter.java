package com.google.common.primitives;

import com.google.common.base.l;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
final class Longs$LongConverter extends l implements Serializable {
    static final l INSTANCE = new Longs$LongConverter();
    private static final long serialVersionUID = 1;

    private Longs$LongConverter() {
    }

    private Object readResolve() {
        return INSTANCE;
    }

    public String toString() {
        return "Longs.stringConverter()";
    }

    @Override // com.google.common.base.l
    public String doBackward(Long l4) {
        return l4.toString();
    }

    @Override // com.google.common.base.l
    public Long doForward(String str) {
        return Long.decode(str);
    }
}
