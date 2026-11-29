package com.google.common.primitives;

import com.google.common.base.l;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
final class Floats$FloatConverter extends l implements Serializable {
    static final l INSTANCE = new Floats$FloatConverter();
    private static final long serialVersionUID = 1;

    private Floats$FloatConverter() {
    }

    private Object readResolve() {
        return INSTANCE;
    }

    public String toString() {
        return "Floats.stringConverter()";
    }

    @Override // com.google.common.base.l
    public String doBackward(Float f3) {
        return f3.toString();
    }

    @Override // com.google.common.base.l
    public Float doForward(String str) {
        return Float.valueOf(str);
    }
}
