package com.allawn.cryptography.util.cbor;

import dc.a;

/* JADX INFO: loaded from: classes.dex */
public class CborSimpleValue extends CborOther {
    private final CborSimpleValueEnum mSimpleValue;
    private final int mValue;

    public CborSimpleValue(CborSimpleValueEnum cborSimpleValueEnum) {
        super(CborOtherEnum.SIMPLE_VALUE);
        this.mValue = cborSimpleValueEnum.getValue();
        this.mSimpleValue = cborSimpleValueEnum;
    }

    public CborSimpleValueEnum getSimpleValueType() {
        return this.mSimpleValue;
    }

    public int getValue() {
        return this.mValue;
    }

    @Override // com.allawn.cryptography.util.cbor.CborOther, com.allawn.cryptography.util.cbor.CborObject
    public Object toJavaObject() {
        CborSimpleValueEnum cborSimpleValueEnum = this.mSimpleValue;
        if (cborSimpleValueEnum == CborSimpleValueEnum.TRUE) {
            return Boolean.TRUE;
        }
        if (cborSimpleValueEnum == CborSimpleValueEnum.FALSE) {
            return Boolean.FALSE;
        }
        return null;
    }

    @Override // com.allawn.cryptography.util.cbor.CborOther
    public String toString() {
        CborSimpleValueEnum cborSimpleValueEnum = this.mSimpleValue;
        return (cborSimpleValueEnum == CborSimpleValueEnum.RESERVED || cborSimpleValueEnum == CborSimpleValueEnum.UNASSIGNED) ? a.h(new StringBuilder("simple("), this.mValue, ")") : cborSimpleValueEnum.toString();
    }

    public CborSimpleValue(CborSimpleValueEnum cborSimpleValueEnum, long j2) {
        this(cborSimpleValueEnum);
        setTag(j2);
    }

    public CborSimpleValue(int i9) {
        super(i9 <= 23 ? CborOtherEnum.SIMPLE_VALUE : CborOtherEnum.SIMPLE_VALUE_FOLLOWING_BYTE);
        this.mSimpleValue = CborSimpleValueEnum.getType(i9);
        this.mValue = i9;
    }

    public CborSimpleValue(int i9, long j2) {
        this(i9);
        setTag(j2);
    }
}
