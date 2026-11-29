package com.google.common.hash;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public interface Funnel<T> extends Serializable {
    void funnel(T t4, a0 a0Var);
}
