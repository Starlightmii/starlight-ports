package com.airbnb.lottie;

import java.io.ByteArrayInputStream;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2830a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ByteArrayInputStream f2831b;

    public /* synthetic */ l(ByteArrayInputStream byteArrayInputStream, int i7) {
        this.f2830a = i7;
        this.f2831b = byteArrayInputStream;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f2830a) {
            case 0:
                return o.c(this.f2831b, null);
            default:
                return com.oplus.anim.t.c(this.f2831b, null);
        }
    }
}
