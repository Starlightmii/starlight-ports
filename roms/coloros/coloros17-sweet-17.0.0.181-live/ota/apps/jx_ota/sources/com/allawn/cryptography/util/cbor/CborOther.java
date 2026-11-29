package com.allawn.cryptography.util.cbor;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class CborOther extends CborObject {
    private final CborOtherEnum mOtherType;

    public CborOther(CborOtherEnum cborOtherEnum) {
        this(cborOtherEnum, -1L);
    }

    @Override // com.allawn.cryptography.util.cbor.CborObject
    public boolean equals(Object obj) {
        if (obj instanceof CborOther) {
            return super.equals(obj) && this.mOtherType == ((CborOther) obj).getOtherType();
        }
        return false;
    }

    public CborOtherEnum getOtherType() {
        return this.mOtherType;
    }

    @Override // com.allawn.cryptography.util.cbor.CborObject
    public int hashCode() {
        return Objects.hash(Integer.valueOf(super.hashCode()), this.mOtherType);
    }

    @Override // com.allawn.cryptography.util.cbor.CborObject
    public Object toJavaObject() {
        return null;
    }

    public String toString() {
        return this.mOtherType.name();
    }

    public CborOther(CborOtherEnum cborOtherEnum, long j2) {
        super(7, j2);
        this.mOtherType = cborOtherEnum;
    }
}
