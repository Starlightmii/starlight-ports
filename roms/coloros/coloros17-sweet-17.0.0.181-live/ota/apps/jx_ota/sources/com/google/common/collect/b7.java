package com.google.common.collect;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public abstract class b7 implements z6 {
    public boolean equals(Object obj) {
        if (!(obj instanceof z6)) {
            return false;
        }
        z6 z6Var = (z6) obj;
        return getCount() == z6Var.getCount() && Objects.equals(getElement(), z6Var.getElement());
    }

    public int hashCode() {
        Object element = getElement();
        return getCount() ^ (element == null ? 0 : element.hashCode());
    }

    @Override // com.google.common.collect.z6
    public String toString() {
        String strValueOf = String.valueOf(getElement());
        int count = getCount();
        if (count == 1) {
            return strValueOf;
        }
        return strValueOf + " x " + count;
    }
}
