package com.oplus.anim;

import java.io.ByteArrayInputStream;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7358b;

    public /* synthetic */ t(Object obj, int i9) {
        this.f7357a = i9;
        this.f7358b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f7357a) {
            case 0:
                return x.c((ByteArrayInputStream) this.f7358b, null);
            default:
                return new l((a) this.f7358b);
        }
    }
}
