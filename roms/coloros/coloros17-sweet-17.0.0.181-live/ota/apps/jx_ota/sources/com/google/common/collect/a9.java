package com.google.common.collect;

import java.util.ConcurrentModificationException;

/* JADX INFO: loaded from: classes.dex */
public final class a9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public z8 f6273a;

    public final void a(z8 z8Var, z8 z8Var2) {
        if (this.f6273a != z8Var) {
            throw new ConcurrentModificationException();
        }
        this.f6273a = z8Var2;
    }
}
