package com.allawn.cryptography.util.cbor;

import androidx.view.e;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class CborTextString extends CborObject {
    private static final String NULL = "null";
    private boolean mChunked;
    private final String mValue;

    public CborTextString(String str) {
        this(str, -1L);
    }

    @Override // com.allawn.cryptography.util.cbor.CborObject
    public boolean equals(Object obj) {
        if (!(obj instanceof CborTextString)) {
            return false;
        }
        CborTextString cborTextString = (CborTextString) obj;
        return this.mChunked == cborTextString.mChunked && super.equals(obj) && this.mValue.equals(cborTextString.mValue);
    }

    public String getValue() {
        return this.mValue;
    }

    @Override // com.allawn.cryptography.util.cbor.CborObject
    public int hashCode() {
        if (this.mValue == null) {
            return 0;
        }
        return this.mValue.hashCode() + Objects.hash(Integer.valueOf(super.hashCode()), Boolean.valueOf(this.mChunked));
    }

    public boolean isChunked() {
        return this.mChunked;
    }

    public CborTextString setChunked(boolean z10) {
        this.mChunked = z10;
        return this;
    }

    public String toString() {
        if (this.mValue == null) {
            return NULL;
        }
        if (getTag() == -1) {
            return e.p(new StringBuilder("\""), this.mValue, "\"");
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getTag());
        sb2.append("(\"");
        return e.p(sb2, this.mValue, "\")");
    }

    public CborTextString(String str, long j2) {
        super(3, j2);
        this.mChunked = false;
        this.mValue = str;
    }

    @Override // com.allawn.cryptography.util.cbor.CborObject
    public String toJavaObject() {
        return this.mValue;
    }
}
