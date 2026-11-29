package androidx.activity;

import android.view.inputmethod.InputMethodManager;
import androidx.lifecycle.s;
import androidx.lifecycle.u;

/* JADX INFO: loaded from: classes.dex */
final class ImmLeaksCleaner implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f221a;

    @Override // androidx.lifecycle.s
    public final void a(u uVar, androidx.lifecycle.m mVar) {
        if (mVar != androidx.lifecycle.m.ON_DESTROY) {
            return;
        }
        if (f221a == 0) {
            try {
                f221a = 2;
                InputMethodManager.class.getDeclaredField("mServedView").setAccessible(true);
                InputMethodManager.class.getDeclaredField("mNextServedView").setAccessible(true);
                InputMethodManager.class.getDeclaredField("mH").setAccessible(true);
                f221a = 1;
            } catch (NoSuchFieldException unused) {
            }
        }
        if (f221a == 1) {
            throw null;
        }
    }
}
