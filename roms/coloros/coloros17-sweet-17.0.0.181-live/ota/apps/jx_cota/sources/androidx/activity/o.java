package androidx.activity;

import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o f247a = new o();

    public final OnBackInvokedCallback a(ja.a aVar) {
        ka.i.e(aVar, "onBackInvoked");
        return new n(0, aVar);
    }

    public final void b(Object obj, int i7, Object obj2) {
        ka.i.e(obj, "dispatcher");
        ka.i.e(obj2, "callback");
        ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(i7, (OnBackInvokedCallback) obj2);
    }

    public final void c(Object obj, Object obj2) {
        ka.i.e(obj, "dispatcher");
        ka.i.e(obj2, "callback");
        ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
    }
}
