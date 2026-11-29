package androidx.view;

import android.view.inputmethod.InputMethodManager;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.w;
import androidx.lifecycle.y;

/* JADX INFO: loaded from: classes.dex */
final class ImmLeaksCleaner implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f328a;

    @Override // androidx.lifecycle.w
    public final void onStateChanged(y yVar, Lifecycle$Event lifecycle$Event) {
        if (lifecycle$Event != Lifecycle$Event.ON_DESTROY) {
            return;
        }
        if (f328a == 0) {
            try {
                f328a = 2;
                InputMethodManager.class.getDeclaredField("mServedView").setAccessible(true);
                InputMethodManager.class.getDeclaredField("mNextServedView").setAccessible(true);
                InputMethodManager.class.getDeclaredField("mH").setAccessible(true);
                f328a = 1;
            } catch (NoSuchFieldException unused) {
            }
        }
        if (f328a == 1) {
            throw null;
        }
    }
}
