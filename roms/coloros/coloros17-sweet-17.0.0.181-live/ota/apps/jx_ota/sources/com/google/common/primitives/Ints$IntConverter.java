package com.google.common.primitives;

import com.google.common.base.l;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
final class Ints$IntConverter extends l implements Serializable {
    static final l INSTANCE = new Ints$IntConverter();
    private static final long serialVersionUID = 1;

    private Ints$IntConverter() {
    }

    private Object readResolve() {
        return INSTANCE;
    }

    public String toString() {
        return "Ints.stringConverter()";
    }

    @Override // com.google.common.base.l
    public String doBackward(Integer num) {
        return num.toString();
    }

    @Override // com.google.common.base.l
    public Integer doForward(String str) {
        return Integer.decode(str);
    }
}
