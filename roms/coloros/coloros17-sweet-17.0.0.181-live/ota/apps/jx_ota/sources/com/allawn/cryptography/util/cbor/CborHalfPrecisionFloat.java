package com.allawn.cryptography.util.cbor;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class CborHalfPrecisionFloat extends CborOther {
    private final float mValue;

    public CborHalfPrecisionFloat(float f3) {
        super(CborOtherEnum.IEEE_754_HALF_PRECISION_FLOAT);
        this.mValue = f3;
    }

    @Override // com.allawn.cryptography.util.cbor.CborOther, com.allawn.cryptography.util.cbor.CborObject
    public boolean equals(Object obj) {
        if (obj instanceof CborHalfPrecisionFloat) {
            return super.equals(obj) && this.mValue == ((CborHalfPrecisionFloat) obj).mValue;
        }
        return false;
    }

    public float getValue() {
        return this.mValue;
    }

    @Override // com.allawn.cryptography.util.cbor.CborOther, com.allawn.cryptography.util.cbor.CborObject
    public int hashCode() {
        return Objects.hash(Integer.valueOf(super.hashCode()), Float.valueOf(this.mValue));
    }

    @Override // com.allawn.cryptography.util.cbor.CborOther
    public String toString() {
        if (getTag() == -1) {
            return String.valueOf(this.mValue);
        }
        return getTag() + "(" + this.mValue + ")";
    }

    @Override // com.allawn.cryptography.util.cbor.CborOther, com.allawn.cryptography.util.cbor.CborObject
    public Float toJavaObject() {
        return Float.valueOf(this.mValue);
    }

    public CborHalfPrecisionFloat(float f3, long j2) {
        super(CborOtherEnum.IEEE_754_HALF_PRECISION_FLOAT, j2);
        this.mValue = f3;
    }
}
