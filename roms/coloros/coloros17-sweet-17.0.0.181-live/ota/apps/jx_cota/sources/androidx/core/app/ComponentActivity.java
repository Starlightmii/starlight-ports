package androidx.core.app;

import android.app.Activity;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.lifecycle.l0;
import androidx.lifecycle.n0;
import androidx.lifecycle.o;
import androidx.lifecycle.u;
import androidx.lifecycle.w;
import i0.h;
import i0.o0;
import java.util.WeakHashMap;
import ka.i;

/* JADX INFO: loaded from: classes.dex */
public class ComponentActivity extends Activity implements u, h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w f1256a = new w(this);

    @Override // i0.h
    public final boolean c(KeyEvent keyEvent) {
        i.e(keyEvent, "event");
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        i.e(keyEvent, "event");
        i.d(getWindow().getDecorView(), "window.decorView");
        WeakHashMap weakHashMap = o0.f6329a;
        return c(keyEvent);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        i.e(keyEvent, "event");
        i.d(getWindow().getDecorView(), "window.decorView");
        WeakHashMap weakHashMap = o0.f6329a;
        return super.dispatchKeyShortcutEvent(keyEvent);
    }

    public o getLifecycle() {
        return this.f1256a;
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int i7 = n0.f1720a;
        l0.b(this);
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        i.e(bundle, "outState");
        this.f1256a.g();
        super.onSaveInstanceState(bundle);
    }
}
