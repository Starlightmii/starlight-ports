package androidx.core.app;

import android.app.Activity;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.core.view.j;
import androidx.core.view.t0;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.ReportFragment;
import androidx.lifecycle.b0;
import androidx.lifecycle.r;
import androidx.lifecycle.y;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class ComponentActivity extends Activity implements y, j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b0 f1346a = new b0(this);

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (getWindow().getDecorView() != null) {
            WeakHashMap weakHashMap = t0.f1408a;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        if (getWindow().getDecorView() != null) {
            WeakHashMap weakHashMap = t0.f1408a;
        }
        return super.dispatchKeyShortcutEvent(keyEvent);
    }

    public r getLifecycle() {
        return this.f1346a;
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ReportFragment.b(this);
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        Lifecycle$State lifecycle$State = Lifecycle$State.CREATED;
        b0 b0Var = this.f1346a;
        b0Var.d("markState");
        b0Var.d("setCurrentState");
        b0Var.f(lifecycle$State);
        super.onSaveInstanceState(bundle);
    }

    public void y() {
        invalidateOptionsMenu();
    }
}
