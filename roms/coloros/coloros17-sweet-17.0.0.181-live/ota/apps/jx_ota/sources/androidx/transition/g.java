package androidx.transition;

import android.view.View;
import androidx.appcompat.widget.g3;

/* JADX INFO: loaded from: classes.dex */
public final class g extends q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2309a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f2310b;

    public /* synthetic */ g() {
        this.f2309a = 2;
    }

    @Override // androidx.transition.q, androidx.transition.o
    public void a() {
        switch (this.f2309a) {
            case 2:
                v vVar = (v) this.f2310b;
                if (!vVar.d) {
                    vVar.start();
                    vVar.d = true;
                }
                break;
        }
    }

    @Override // androidx.transition.o
    public final void e(p pVar) {
        switch (this.f2309a) {
            case 0:
                g3 g3Var = y.f2333a;
                ((View) this.f2310b).setTransitionAlpha(1.0f);
                pVar.removeListener(this);
                break;
            case 1:
                ((p) this.f2310b).runAnimators();
                pVar.removeListener(this);
                break;
            default:
                v vVar = (v) this.f2310b;
                int i9 = vVar.c - 1;
                vVar.c = i9;
                if (i9 == 0) {
                    vVar.d = false;
                    vVar.end();
                }
                pVar.removeListener(this);
                break;
        }
    }

    public /* synthetic */ g(Object obj, int i9) {
        this.f2309a = i9;
        this.f2310b = obj;
    }
}
