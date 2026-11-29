package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class q4 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ int a;
    public /* synthetic */ ia b;

    public /* synthetic */ q4(int i) {
        this.a = i;
    }

    private final void a(View view) {
    }

    private final void b(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        int i = this.a;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        switch (this.a) {
            case 0:
                t4 t4Var = (t4) this.b;
                ViewTreeObserver viewTreeObserver = t4Var.x;
                if (viewTreeObserver != null) {
                    if (!viewTreeObserver.isAlive()) {
                        t4Var.x = view.getViewTreeObserver();
                    }
                    t4Var.x.removeGlobalOnLayoutListener(t4Var.i);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
            default:
                fe feVar = (fe) this.b;
                ViewTreeObserver viewTreeObserver2 = feVar.o;
                if (viewTreeObserver2 != null) {
                    if (!viewTreeObserver2.isAlive()) {
                        feVar.o = view.getViewTreeObserver();
                    }
                    feVar.o.removeGlobalOnLayoutListener(feVar.i);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
        }
    }
}
