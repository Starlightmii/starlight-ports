package org.apache.commons.compress.harmony.unpack200.bytecode;

/* JADX INFO: loaded from: classes.dex */
public abstract class CPConstantNumber extends CPConstant {
    public CPConstantNumber(byte b10, Object obj, int i7) {
        super(b10, obj, i7);
    }

    public Number getNumber() {
        return (Number) getValue();
    }
}
