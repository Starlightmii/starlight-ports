package com.allawn.cryptography.util.cbor;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class CborDoublePrecisionFloat extends CborOther {
    private final double mValue;

    public CborDoublePrecisionFloat(double d) {
        super(CborOtherEnum.IEEE_754_DOUBLE_PRECISION_FLOAT);
        this.mValue = d;
    }

    @Override // com.allawn.cryptography.util.cbor.CborOther, com.allawn.cryptography.util.cbor.CborObject
    public boolean equals(Object obj) {
        if (obj instanceof CborDoublePrecisionFloat) {
            return super.equals(obj) && this.mValue == ((CborDoublePrecisionFloat) obj).mValue;
        }
        return false;
    }

    public double getValue() {
        return this.mValue;
    }

    @Override // com.allawn.cryptography.util.cbor.CborOther, com.allawn.cryptography.util.cbor.CborObject
    public int hashCode() {
        return Objects.hash(Integer.valueOf(super.hashCode()), Double.valueOf(this.mValue));
    }

    @Override // com.allawn.cryptography.util.cbor.CborOther
    public String toString() {
        if (getTag() == -1) {
            return String.valueOf(this.mValue);
        }
        return getTag() + "(" + this.mValue + ")";
    }

    @Override // com.allawn.cryptography.util.cbor.CborOther, com.allawn.cryptography.util.cbor.CborObject
    public Double toJavaObject() {
        return Double.valueOf(this.mValue);
    }

    public CborDoublePrecisionFloat(double d, long j2) {
        super(CborOtherEnum.IEEE_754_DOUBLE_PRECISION_FLOAT, j2);
        this.mValue = d;
    }
}
