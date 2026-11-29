package com.airbnb.lottie;

import android.content.Context;
import java.lang.ref.WeakReference;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2835a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WeakReference f2836b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f2837c;
    public final /* synthetic */ int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f2838e;

    public /* synthetic */ n(WeakReference weakReference, Context context, int i7, String str, int i10) {
        this.f2835a = i10;
        this.f2836b = weakReference;
        this.f2837c = context;
        this.d = i7;
        this.f2838e = str;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f2835a) {
            case 0:
                Context context = (Context) this.f2836b.get();
                if (context == null) {
                    context = this.f2837c;
                }
                return o.e(this.d, context, this.f2838e);
            default:
                Context context2 = (Context) this.f2836b.get();
                if (context2 == null) {
                    context2 = this.f2837c;
                }
                return com.oplus.anim.t.e(this.d, context2, this.f2838e);
        }
    }
}
