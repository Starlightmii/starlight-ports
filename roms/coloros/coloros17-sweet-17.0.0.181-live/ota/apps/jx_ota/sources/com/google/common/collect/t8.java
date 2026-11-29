package com.google.common.collect;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public abstract class t8 implements m8 {
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof m8)) {
            return false;
        }
        m8 m8Var = (m8) obj;
        return Objects.equals(getRowKey(), m8Var.getRowKey()) && Objects.equals(getColumnKey(), m8Var.getColumnKey()) && Objects.equals(getValue(), m8Var.getValue());
    }

    public int hashCode() {
        return Objects.hash(getRowKey(), getColumnKey(), getValue());
    }

    public String toString() {
        return "(" + getRowKey() + "," + getColumnKey() + ")=" + getValue();
    }
}
