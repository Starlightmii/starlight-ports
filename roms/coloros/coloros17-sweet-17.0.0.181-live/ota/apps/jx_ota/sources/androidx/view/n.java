package androidx.view;

import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.fragment.app.d0;
import androidx.fragment.app.k0;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.b0;
import androidx.lifecycle.r;
import androidx.lifecycle.y;
import com.oplus.otaui.activity.AgreementActivity;
import java.util.ArrayDeque;
import java.util.Iterator;
import qd.f;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Runnable f345a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public OnBackInvokedDispatcher f347e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayDeque f346b = new ArrayDeque();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f348f = false;
    public final j c = new j(this, 0);
    public final OnBackInvokedCallback d = l.a(new b(this, 2));

    public n(Runnable runnable) {
        this.f345a = runnable;
    }

    public final void a(y yVar, d0 d0Var) {
        r lifecycle = yVar.getLifecycle();
        if (((b0) lifecycle).c == Lifecycle$State.DESTROYED) {
            return;
        }
        d0Var.f1661b.add(new OnBackPressedDispatcher$LifecycleOnBackPressedCancellable(this, lifecycle, d0Var));
        c();
        d0Var.c = this.c;
    }

    public final void b() {
        Iterator itDescendingIterator = this.f346b.descendingIterator();
        while (itDescendingIterator.hasNext()) {
            d0 d0Var = (d0) itDescendingIterator.next();
            if (d0Var.f1660a) {
                switch (d0Var.d) {
                    case 0:
                        k0 k0Var = (k0) d0Var.f1662e;
                        k0Var.u(true);
                        if (!k0Var.f1688h.f1660a) {
                            k0Var.f1687g.b();
                        } else {
                            k0Var.K();
                        }
                        break;
                    default:
                        f fVarD = f.d();
                        AgreementActivity agreementActivity = (AgreementActivity) d0Var.f1662e;
                        fVarD.i(agreementActivity, agreementActivity.G);
                        break;
                }
                return;
            }
        }
        Runnable runnable = this.f345a;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void c() {
        boolean z10;
        Iterator itDescendingIterator = this.f346b.descendingIterator();
        while (true) {
            if (!itDescendingIterator.hasNext()) {
                z10 = false;
                break;
            } else if (((d0) itDescendingIterator.next()).f1660a) {
                z10 = true;
                break;
            }
        }
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.f347e;
        if (onBackInvokedDispatcher != null) {
            OnBackInvokedCallback onBackInvokedCallback = this.d;
            if (z10 && !this.f348f) {
                l.b(onBackInvokedDispatcher, 0, onBackInvokedCallback);
                this.f348f = true;
            } else {
                if (z10 || !this.f348f) {
                    return;
                }
                l.c(onBackInvokedDispatcher, onBackInvokedCallback);
                this.f348f = false;
            }
        }
    }
}
