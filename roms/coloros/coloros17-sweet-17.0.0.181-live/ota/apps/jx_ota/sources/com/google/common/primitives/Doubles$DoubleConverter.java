package com.google.common.primitives;

import com.google.common.base.l;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
final class Doubles$DoubleConverter extends l implements Serializable {
    static final l INSTANCE = new Doubles$DoubleConverter();
    private static final long serialVersionUID = 1;

    private Doubles$DoubleConverter() {
    }

    private Object readResolve() {
        return INSTANCE;
    }

    public String toString() {
        return "Doubles.stringConverter()";
    }

    @Override // com.google.common.base.l
    public String doBackward(Double d) {
        return d.toString();
    }

    @Override // com.google.common.base.l
    public Double doForward(String str) {
        return Double.valueOf(str);
    }
}
