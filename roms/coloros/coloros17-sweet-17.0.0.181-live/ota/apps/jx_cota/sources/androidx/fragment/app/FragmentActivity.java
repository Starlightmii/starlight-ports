package androidx.fragment.app;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;
import androidx.activity.ComponentActivity;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes.dex */
public class FragmentActivity extends ComponentActivity implements w.c {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final /* synthetic */ int f1445x = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f1448u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f1449v;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final u f1446s = new u(3, new a0(this));

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final androidx.lifecycle.w f1447t = new androidx.lifecycle.w(this);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f1450w = true;

    public FragmentActivity() {
        this.f206e.f10888b.c("android:support:lifecycle", new androidx.activity.d(1, this));
        h(new z(0, this));
        this.f213m.add(new z(1, this));
        p(new androidx.activity.e(this, 1));
    }

    public static boolean r(p0 p0Var) {
        boolean zR = false;
        for (Fragment fragment : p0Var.f1568c.f()) {
            if (fragment != null) {
                if (fragment.getHost() != null) {
                    zR |= r(fragment.getChildFragmentManager());
                }
                h1 h1Var = fragment.mViewLifecycleOwner;
                androidx.lifecycle.n nVar = androidx.lifecycle.n.d;
                if (h1Var != null) {
                    h1Var.b();
                    if (h1Var.f1529c.d.compareTo(nVar) >= 0) {
                        fragment.mViewLifecycleOwner.f1529c.g();
                        zR = true;
                    }
                }
                if (fragment.mLifecycleRegistry.d.compareTo(nVar) >= 0) {
                    fragment.mLifecycleRegistry.g();
                    zR = true;
                }
            }
        }
        return zR;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.app.Activity
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        if (strArr != null && strArr.length != 0) {
            String str2 = strArr[0];
            switch (str2.hashCode()) {
                case -645125871:
                    if (str2.equals("--translation")) {
                        return;
                    }
                    break;
                case 100470631:
                    if (str2.equals("--dump-dumpable")) {
                        return;
                    }
                    break;
                case 472614934:
                    if (str2.equals("--list-dumpables")) {
                        return;
                    }
                    break;
                case 1159329357:
                    if (str2.equals("--contentcapture")) {
                        return;
                    }
                    break;
                case 1455016274:
                    if (str2.equals("--autofill")) {
                        return;
                    }
                    break;
            }
        }
        printWriter.print(str);
        printWriter.print("Local FragmentActivity ");
        printWriter.print(Integer.toHexString(System.identityHashCode(this)));
        printWriter.println(" State:");
        String str3 = str + "  ";
        printWriter.print(str3);
        printWriter.print("mCreated=");
        printWriter.print(this.f1448u);
        printWriter.print(" mResumed=");
        printWriter.print(this.f1449v);
        printWriter.print(" mStopped=");
        printWriter.print(this.f1450w);
        if (getApplication() != null) {
            t8.a aVar = new t8.a(getViewModelStore(), x0.b.f10227e);
            String canonicalName = x0.b.class.getCanonicalName();
            if (canonicalName == null) {
                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
            }
            l.m mVar = ((x0.b) aVar.k(x0.b.class, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(canonicalName))).d;
            if (mVar.f6875c > 0) {
                printWriter.print(str3);
                printWriter.println("Loaders:");
                if (mVar.f6875c > 0) {
                    if (mVar.f6874b[0] != null) {
                        throw new ClassCastException();
                    }
                    printWriter.print(str3);
                    printWriter.print("  #");
                    printWriter.print(mVar.f6873a[0]);
                    printWriter.print(": ");
                    throw null;
                }
            }
        }
        ((a0) this.f1446s.f1601b).d.u(str, fileDescriptor, printWriter, strArr);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i7, int i10, Intent intent) {
        this.f1446s.a();
        super.onActivityResult(i7, i10, intent);
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f1447t.e(androidx.lifecycle.m.ON_CREATE);
        q0 q0Var = ((a0) this.f1446s.f1601b).d;
        q0Var.E = false;
        q0Var.F = false;
        q0Var.L.f1596i = false;
        q0Var.t(1);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View viewOnCreateView = ((a0) this.f1446s.f1601b).d.f1570f.onCreateView(view, str, context, attributeSet);
        return viewOnCreateView == null ? super.onCreateView(view, str, context, attributeSet) : viewOnCreateView;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ((a0) this.f1446s.f1601b).d.k();
        this.f1447t.e(androidx.lifecycle.m.ON_DESTROY);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i7, MenuItem menuItem) {
        if (super.onMenuItemSelected(i7, menuItem)) {
            return true;
        }
        if (i7 == 6) {
            return ((a0) this.f1446s.f1601b).d.i(menuItem);
        }
        return false;
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.f1449v = false;
        ((a0) this.f1446s.f1601b).d.t(5);
        this.f1447t.e(androidx.lifecycle.m.ON_PAUSE);
    }

    @Override // android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        this.f1447t.e(androidx.lifecycle.m.ON_RESUME);
        q0 q0Var = ((a0) this.f1446s.f1601b).d;
        q0Var.E = false;
        q0Var.F = false;
        q0Var.L.f1596i = false;
        q0Var.t(7);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i7, String[] strArr, int[] iArr) {
        this.f1446s.a();
        super.onRequestPermissionsResult(i7, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onResume() {
        u uVar = this.f1446s;
        uVar.a();
        super.onResume();
        this.f1449v = true;
        ((a0) uVar.f1601b).d.x(true);
    }

    @Override // android.app.Activity
    public void onStart() {
        u uVar = this.f1446s;
        uVar.a();
        super.onStart();
        this.f1450w = false;
        boolean z10 = this.f1448u;
        a0 a0Var = (a0) uVar.f1601b;
        if (!z10) {
            this.f1448u = true;
            q0 q0Var = a0Var.d;
            q0Var.E = false;
            q0Var.F = false;
            q0Var.L.f1596i = false;
            q0Var.t(4);
        }
        a0Var.d.x(true);
        this.f1447t.e(androidx.lifecycle.m.ON_START);
        q0 q0Var2 = a0Var.d;
        q0Var2.E = false;
        q0Var2.F = false;
        q0Var2.L.f1596i = false;
        q0Var2.t(5);
    }

    @Override // android.app.Activity
    public final void onStateNotSaved() {
        this.f1446s.a();
    }

    @Override // android.app.Activity
    public void onStop() {
        u uVar;
        super.onStop();
        this.f1450w = true;
        do {
            uVar = this.f1446s;
        } while (r(((a0) uVar.f1601b).d));
        q0 q0Var = ((a0) uVar.f1601b).d;
        q0Var.F = true;
        q0Var.L.f1596i = true;
        q0Var.t(4);
        this.f1447t.e(androidx.lifecycle.m.ON_STOP);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View viewOnCreateView = ((a0) this.f1446s.f1601b).d.f1570f.onCreateView(null, str, context, attributeSet);
        return viewOnCreateView == null ? super.onCreateView(str, context, attributeSet) : viewOnCreateView;
    }
}
