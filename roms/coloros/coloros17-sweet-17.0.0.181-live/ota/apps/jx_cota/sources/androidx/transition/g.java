package androidx.transition;

import android.view.View;
import androidx.appcompat.widget.f3;

/* JADX INFO: loaded from: classes.dex */
public final class g extends v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2172a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f2173b;

    public /* synthetic */ g() {
        this.f2172a = 2;
    }

    @Override // androidx.transition.v, androidx.transition.t
    public void b(u uVar) {
        switch (this.f2172a) {
            case 2:
                a0 a0Var = (a0) this.f2173b;
                if (!a0Var.d) {
                    a0Var.start();
                    a0Var.d = true;
                }
                break;
        }
    }

    @Override // androidx.transition.t
    public final void e(u uVar) {
        switch (this.f2172a) {
            case 0:
                f3 f3Var = d0.f2160a;
                ((View) this.f2173b).setTransitionAlpha(1.0f);
                uVar.removeListener(this);
                break;
            case 1:
                ((u) this.f2173b).runAnimators();
                uVar.removeListener(this);
                break;
            default:
                a0 a0Var = (a0) this.f2173b;
                int i7 = a0Var.f2148c - 1;
                a0Var.f2148c = i7;
                if (i7 == 0) {
                    a0Var.d = false;
                    a0Var.end();
                }
                uVar.removeListener(this);
                break;
        }
    }

    public /* synthetic */ g(int i7, Object obj) {
        this.f2172a = i7;
        this.f2173b = obj;
    }
}
