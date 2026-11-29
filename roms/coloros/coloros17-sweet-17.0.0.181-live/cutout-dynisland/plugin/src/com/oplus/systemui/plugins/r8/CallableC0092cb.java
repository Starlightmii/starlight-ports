package com.oplus.systemui.plugins.r8;

import android.content.Context;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.cb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class CallableC0092cb implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ N6 d;
    public final /* synthetic */ int e;

    public /* synthetic */ CallableC0092cb(String str, Context context, N6 n6, int i, int i2) {
        this.a = i2;
        this.b = str;
        this.c = context;
        this.d = n6;
        this.e = i;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.a) {
            case 0:
                return AbstractC0175fb.a(this.b, this.c, this.d, this.e);
            default:
                try {
                    return AbstractC0175fb.a(this.b, this.c, this.d, this.e);
                } catch (Throwable unused) {
                    return new C0147eb(-3);
                }
        }
    }
}
