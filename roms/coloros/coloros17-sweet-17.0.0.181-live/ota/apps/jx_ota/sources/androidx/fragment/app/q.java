package androidx.fragment.app;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.lifecycle.runtime.R$id;

/* JADX INFO: loaded from: classes.dex */
public class q extends u implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {
    public Handler Y;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public boolean f1729h0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public Dialog f1731j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public boolean f1732k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public boolean f1733l0;
    public boolean m0;
    public final g Z = new g(this, 1);

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final m f1723a0 = new m(this);

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final n f1724b0 = new n(this);

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f1725c0 = 0;
    public int d0 = 0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public boolean f1726e0 = true;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public boolean f1727f0 = true;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public int f1728g0 = -1;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final o f1730i0 = new o(this);

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public boolean f1734n0 = false;

    @Override // androidx.fragment.app.u
    public final void D() {
        this.J = true;
        Dialog dialog = this.f1731j0;
        if (dialog != null) {
            this.f1732k0 = true;
            dialog.setOnDismissListener(null);
            this.f1731j0.dismiss();
            if (!this.f1733l0) {
                onDismiss(this.f1731j0);
            }
            this.f1731j0 = null;
            this.f1734n0 = false;
        }
    }

    @Override // androidx.fragment.app.u
    public final void E() {
        this.J = true;
        if (!this.m0 && !this.f1733l0) {
            this.f1733l0 = true;
        }
        this.U.removeObserver(this.f1730i0);
    }

    @Override // androidx.fragment.app.u
    public final LayoutInflater F(Bundle bundle) {
        LayoutInflater layoutInflaterF = super.F(bundle);
        boolean z10 = this.f1727f0;
        if (!z10 || this.f1729h0) {
            if (Log.isLoggable("FragmentManager", 2)) {
                String str = "getting layout inflater for DialogFragment " + this;
                if (this.f1727f0) {
                    Log.d("FragmentManager", "mCreatingDialog = true: " + str);
                } else {
                    Log.d("FragmentManager", "mShowsDialog = false: " + str);
                }
            }
            return layoutInflaterF;
        }
        if (z10 && !this.f1734n0) {
            try {
                this.f1729h0 = true;
                Dialog dialogB0 = b0();
                this.f1731j0 = dialogB0;
                if (this.f1727f0) {
                    int i9 = this.f1725c0;
                    if (i9 == 1 || i9 == 2) {
                        dialogB0.requestWindowFeature(1);
                    } else if (i9 == 3) {
                        Window window = dialogB0.getWindow();
                        if (window != null) {
                            window.addFlags(24);
                        }
                        dialogB0.requestWindowFeature(1);
                    }
                    Context contextK = k();
                    if (contextK instanceof Activity) {
                        this.f1731j0.setOwnerActivity((Activity) contextK);
                    }
                    this.f1731j0.setCancelable(this.f1726e0);
                    this.f1731j0.setOnCancelListener(this.f1723a0);
                    this.f1731j0.setOnDismissListener(this.f1724b0);
                    this.f1734n0 = true;
                } else {
                    this.f1731j0 = null;
                }
                this.f1729h0 = false;
            } catch (Throwable th) {
                this.f1729h0 = false;
                throw th;
            }
        }
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.d("FragmentManager", "get layout inflater for DialogFragment " + this + " from dialog context");
        }
        Dialog dialog = this.f1731j0;
        return dialog != null ? layoutInflaterF.cloneInContext(dialog.getContext()) : layoutInflaterF;
    }

    @Override // androidx.fragment.app.u
    public void J(Bundle bundle) {
        Dialog dialog = this.f1731j0;
        if (dialog != null) {
            Bundle bundleOnSaveInstanceState = dialog.onSaveInstanceState();
            bundleOnSaveInstanceState.putBoolean("android:dialogShowing", false);
            bundle.putBundle("android:savedDialogState", bundleOnSaveInstanceState);
        }
        int i9 = this.f1725c0;
        if (i9 != 0) {
            bundle.putInt("android:style", i9);
        }
        int i10 = this.d0;
        if (i10 != 0) {
            bundle.putInt("android:theme", i10);
        }
        boolean z10 = this.f1726e0;
        if (!z10) {
            bundle.putBoolean("android:cancelable", z10);
        }
        boolean z11 = this.f1727f0;
        if (!z11) {
            bundle.putBoolean("android:showsDialog", z11);
        }
        int i11 = this.f1728g0;
        if (i11 != -1) {
            bundle.putInt("android:backStackId", i11);
        }
    }

    @Override // androidx.fragment.app.u
    public void K() {
        this.J = true;
        Dialog dialog = this.f1731j0;
        if (dialog != null) {
            this.f1732k0 = false;
            dialog.show();
            View decorView = this.f1731j0.getWindow().getDecorView();
            decorView.setTag(R$id.view_tree_lifecycle_owner, this);
            decorView.setTag(androidx.lifecycle.viewmodel.R$id.view_tree_view_model_store_owner, this);
            decorView.setTag(androidx.p001savedstate.R$id.view_tree_saved_state_registry_owner, this);
        }
    }

    @Override // androidx.fragment.app.u
    public void L() {
        this.J = true;
        Dialog dialog = this.f1731j0;
        if (dialog != null) {
            dialog.hide();
        }
    }

    @Override // androidx.fragment.app.u
    public final void N(Bundle bundle) {
        Bundle bundle2;
        this.J = true;
        if (this.f1731j0 == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.f1731j0.onRestoreInstanceState(bundle2);
    }

    @Override // androidx.fragment.app.u
    public final void O(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle bundle2;
        super.O(layoutInflater, viewGroup, bundle);
        if (this.L != null || this.f1731j0 == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.f1731j0.onRestoreInstanceState(bundle2);
    }

    public final void a0(boolean z10, boolean z11) {
        if (this.f1733l0) {
            return;
        }
        this.f1733l0 = true;
        this.m0 = false;
        Dialog dialog = this.f1731j0;
        if (dialog != null) {
            dialog.setOnDismissListener(null);
            this.f1731j0.dismiss();
            if (!z11) {
                if (Looper.myLooper() == this.Y.getLooper()) {
                    onDismiss(this.f1731j0);
                } else {
                    this.Y.post(this.Z);
                }
            }
        }
        this.f1732k0 = true;
        if (this.f1728g0 >= 0) {
            k0 k0VarM = m();
            int i9 = this.f1728g0;
            if (i9 < 0) {
                throw new IllegalArgumentException(androidx.view.e.f(i9, "Bad id: "));
            }
            k0VarM.s(new j0(k0VarM, i9), false);
            this.f1728g0 = -1;
            return;
        }
        a aVar = new a(m());
        k0 k0Var = this.x;
        if (k0Var != null && k0Var != aVar.f1648q) {
            throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + toString() + " is already attached to a FragmentManager.");
        }
        aVar.b(new r0(3, this));
        if (z10) {
            aVar.d(true);
        } else {
            aVar.d(false);
        }
    }

    public Dialog b0() {
        if (Log.isLoggable("FragmentManager", 3)) {
            Log.d("FragmentManager", "onCreateDialog called for DialogFragment " + this);
        }
        return new Dialog(U(), this.d0);
    }

    public void c0(k0 k0Var, String str) {
        this.f1733l0 = false;
        this.m0 = true;
        k0Var.getClass();
        a aVar = new a(k0Var);
        aVar.e(0, this, str, 1);
        aVar.d(false);
    }

    @Override // androidx.fragment.app.u
    public final s4.a g() {
        return new p(this, new r(this));
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        if (this.f1732k0) {
            return;
        }
        if (Log.isLoggable("FragmentManager", 3)) {
            Log.d("FragmentManager", "onDismiss called for DialogFragment " + this);
        }
        a0(true, true);
    }

    @Override // androidx.fragment.app.u
    public final void x(FragmentActivity fragmentActivity) {
        super.x(fragmentActivity);
        this.U.observeForever(this.f1730i0);
        if (this.m0) {
            return;
        }
        this.f1733l0 = false;
    }

    @Override // androidx.fragment.app.u
    public void z(Bundle bundle) {
        super.z(bundle);
        this.Y = new Handler();
        this.f1727f0 = this.C == 0;
        if (bundle != null) {
            this.f1725c0 = bundle.getInt("android:style", 0);
            this.d0 = bundle.getInt("android:theme", 0);
            this.f1726e0 = bundle.getBoolean("android:cancelable", true);
            this.f1727f0 = bundle.getBoolean("android:showsDialog", this.f1727f0);
            this.f1728g0 = bundle.getInt("android:backStackId", -1);
        }
    }
}
