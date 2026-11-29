package com.allawn.cryptography.util.cbor;

import androidx.view.e;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class CborTag extends CborObject {
    private final long mValue;

    public CborTag(long j2) {
        super(6, -1L);
        this.mValue = j2;
    }

    @Override // com.allawn.cryptography.util.cbor.CborObject
    public boolean equals(Object obj) {
        if (obj instanceof CborTag) {
            return super.equals(obj) && this.mValue == ((CborTag) obj).mValue;
        }
        return false;
    }

    public long getValue() {
        return this.mValue;
    }

    @Override // com.allawn.cryptography.util.cbor.CborObject
    public int hashCode() {
        return Objects.hash(Integer.valueOf(super.hashCode()), Long.valueOf(this.mValue));
    }

    @Override // com.allawn.cryptography.util.cbor.CborObject
    public Object toJavaObject() {
        return null;
    }

    public String toString() {
        return e.n(new StringBuilder("Tag("), this.mValue, ")");
    }
}
