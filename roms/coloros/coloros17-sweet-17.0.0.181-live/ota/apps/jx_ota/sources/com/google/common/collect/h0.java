package com.google.common.collect;

/* JADX INFO: loaded from: classes.dex */
public abstract class h0 implements m7 {
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof m7) {
            return asRanges().equals(((m7) obj).asRanges());
        }
        return false;
    }

    public final int hashCode() {
        return asRanges().hashCode();
    }

    public final String toString() {
        return asRanges().toString();
    }
}
