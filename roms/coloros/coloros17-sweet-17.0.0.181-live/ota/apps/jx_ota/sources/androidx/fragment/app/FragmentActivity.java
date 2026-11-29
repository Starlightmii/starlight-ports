package androidx.fragment.app;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.Lifecycle$State;
import androidx.view.ComponentActivity;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes.dex */
public class FragmentActivity extends ComponentActivity implements q.c {
    public boolean A;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f1607z;
    public final f x = new f(new x(this), 1);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final androidx.lifecycle.b0 f1606y = new androidx.lifecycle.b0(this);
    public boolean B = true;

    public FragmentActivity() {
        ((androidx.appcompat.widget.b0) this.f313e.d).e("android:support:fragments", new v(this));
        f0(new w(this));
    }

    public static boolean i0(k0 k0Var, Lifecycle$State lifecycle$State) {
        boolean zI0 = false;
        for (u uVar : k0Var.c.f()) {
            if (uVar != null) {
                x xVar = uVar.f1770y;
                if ((xVar == null ? null : xVar.f1788s) != null) {
                    zI0 |= i0(uVar.j(), lifecycle$State);
                }
                s0 s0Var = uVar.T;
                if (s0Var != null) {
                    s0Var.c();
                    if (s0Var.f1752b.c.isAtLeast(Lifecycle$State.STARTED)) {
                        androidx.lifecycle.b0 b0Var = uVar.T.f1752b;
                        b0Var.d("setCurrentState");
                        b0Var.f(lifecycle$State);
                        zI0 = true;
                    }
                }
                if (uVar.S.c.isAtLeast(Lifecycle$State.STARTED)) {
                    androidx.lifecycle.b0 b0Var2 = uVar.S;
                    b0Var2.d("setCurrentState");
                    b0Var2.f(lifecycle$State);
                    zI0 = true;
                }
            }
        }
        return zI0;
    }

    @Override // android.app.Activity
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        printWriter.print(str);
        printWriter.print("Local FragmentActivity ");
        printWriter.print(Integer.toHexString(System.identityHashCode(this)));
        printWriter.println(" State:");
        String str2 = str + "  ";
        printWriter.print(str2);
        printWriter.print("mCreated=");
        printWriter.print(this.f1607z);
        printWriter.print(" mResumed=");
        printWriter.print(this.A);
        printWriter.print(" mStopped=");
        printWriter.print(this.B);
        if (getApplication() != null) {
            new a8.d(this, Q()).l(printWriter, str2);
        }
        ((x) this.x.f1667b).f1787r.r(str, fileDescriptor, printWriter, strArr);
    }

    public final k0 h0() {
        return ((x) this.x.f1667b).f1787r;
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onActivityResult(int i9, int i10, Intent intent) {
        this.x.b();
        super.onActivityResult(i9, i10, intent);
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        f fVar = this.x;
        fVar.b();
        super.onConfigurationChanged(configuration);
        ((x) fVar.f1667b).f1787r.h();
    }

    @Override // androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f1606y.e(Lifecycle$Event.ON_CREATE);
        k0 k0Var = ((x) this.x.f1667b).f1787r;
        k0Var.f1704y = false;
        k0Var.f1705z = false;
        k0Var.F.f1712h = false;
        k0Var.p(1);
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i9, Menu menu) {
        if (i9 != 0) {
            super.onCreatePanelMenu(i9, menu);
            return true;
        }
        super.onCreatePanelMenu(i9, menu);
        ((x) this.x.f1667b).f1787r.j(menu, getMenuInflater());
        return true;
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View viewOnCreateView = ((x) this.x.f1667b).f1787r.f1686f.onCreateView(view, str, context, attributeSet);
        return viewOnCreateView == null ? super.onCreateView(view, str, context, attributeSet) : viewOnCreateView;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ((x) this.x.f1667b).f1787r.k();
        this.f1606y.e(Lifecycle$Event.ON_DESTROY);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public final void onLowMemory() {
        super.onLowMemory();
        for (u uVar : ((x) this.x.f1667b).f1787r.c.f()) {
            if (uVar != null) {
                uVar.P();
            }
        }
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i9, MenuItem menuItem) {
        if (super.onMenuItemSelected(i9, menuItem)) {
            return true;
        }
        f fVar = this.x;
        if (i9 == 0) {
            return ((x) fVar.f1667b).f1787r.l(menuItem);
        }
        if (i9 != 6) {
            return false;
        }
        return ((x) fVar.f1667b).f1787r.i();
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public final void onMultiWindowModeChanged(boolean z10) {
        for (u uVar : ((x) this.x.f1667b).f1787r.c.f()) {
            if (uVar != null) {
                uVar.R(z10);
            }
        }
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        this.x.b();
        super.onNewIntent(intent);
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i9, Menu menu) {
        if (i9 == 0) {
            ((x) this.x.f1667b).f1787r.m();
        }
        super.onPanelClosed(i9, menu);
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.A = false;
        ((x) this.x.f1667b).f1787r.p(5);
        this.f1606y.e(Lifecycle$Event.ON_PAUSE);
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z10) {
        for (u uVar : ((x) this.x.f1667b).f1787r.c.f()) {
            if (uVar != null) {
                uVar.S(z10);
            }
        }
    }

    @Override // android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        this.f1606y.e(Lifecycle$Event.ON_RESUME);
        k0 k0Var = ((x) this.x.f1667b).f1787r;
        k0Var.f1704y = false;
        k0Var.f1705z = false;
        k0Var.F.f1712h = false;
        k0Var.p(7);
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public final boolean onPreparePanel(int i9, View view, Menu menu) {
        if (i9 != 0) {
            super.onPreparePanel(i9, view, menu);
            return true;
        }
        super.onPreparePanel(0, view, menu);
        ((x) this.x.f1667b).f1787r.o();
        return true;
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public final void onRequestPermissionsResult(int i9, String[] strArr, int[] iArr) {
        this.x.b();
        super.onRequestPermissionsResult(i9, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onResume() {
        f fVar = this.x;
        fVar.b();
        super.onResume();
        this.A = true;
        ((x) fVar.f1667b).f1787r.u(true);
    }

    @Override // android.app.Activity
    public void onStart() {
        f fVar = this.x;
        fVar.b();
        super.onStart();
        this.B = false;
        boolean z10 = this.f1607z;
        x xVar = (x) fVar.f1667b;
        if (!z10) {
            this.f1607z = true;
            k0 k0Var = xVar.f1787r;
            k0Var.f1704y = false;
            k0Var.f1705z = false;
            k0Var.F.f1712h = false;
            k0Var.p(4);
        }
        xVar.f1787r.u(true);
        this.f1606y.e(Lifecycle$Event.ON_START);
        k0 k0Var2 = xVar.f1787r;
        k0Var2.f1704y = false;
        k0Var2.f1705z = false;
        k0Var2.F.f1712h = false;
        k0Var2.p(5);
    }

    @Override // android.app.Activity
    public final void onStateNotSaved() {
        this.x.b();
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        this.B = true;
        while (i0(h0(), Lifecycle$State.CREATED)) {
        }
        k0 k0Var = ((x) this.x.f1667b).f1787r;
        k0Var.f1705z = true;
        k0Var.F.f1712h = true;
        k0Var.p(4);
        this.f1606y.e(Lifecycle$Event.ON_STOP);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View viewOnCreateView = ((x) this.x.f1667b).f1787r.f1686f.onCreateView(null, str, context, attributeSet);
        return viewOnCreateView == null ? super.onCreateView(str, context, attributeSet) : viewOnCreateView;
    }
}
