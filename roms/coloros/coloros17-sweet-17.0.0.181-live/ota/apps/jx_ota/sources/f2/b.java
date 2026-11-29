package f2;

import android.util.Log;
import android.view.View;
import com.coui.appcompat.button.COUIButton;
import j1.m;
import j1.p;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements g1.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8791a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8792b;

    public /* synthetic */ b(Object obj, int i9) {
        this.f8791a = i9;
        this.f8792b = obj;
    }

    @Override // g1.c
    public final void a(m mVar) {
        Object obj = this.f8792b;
        switch (this.f8791a) {
            case 0:
                d dVar = (d) obj;
                dVar.getClass();
                float f3 = mVar.c;
                float f10 = mVar.d;
                View view = dVar.d;
                if (view == null && dVar.f8795e == null) {
                    f3 = 1.0f;
                    f10 = 1.0f;
                }
                if (view == null) {
                    c cVar = dVar.f8795e;
                    if (cVar != null) {
                        cVar.onScaleUpdate(f3);
                    }
                } else {
                    view.setPivotX(view.getWidth() / 2.0f);
                    View view2 = dVar.d;
                    view2.setPivotY(view2.getHeight() / 2.0f);
                    dVar.d.setScaleX(f3);
                    dVar.d.setScaleY(f10);
                }
                break;
            case 1:
                p pVar = (p) obj;
                View view3 = pVar.f10323h;
                if (view3 != null) {
                    s4.a.T(view3, mVar.c, mVar.d, false);
                    s4.a.V(pVar.f10323h, mVar.a(), mVar.b(), false);
                }
                if (p.A) {
                    Log.d("COUIViewTouchAnimator", "onAnimationUpdate: getScaleX=" + mVar.c + " getScaleY=" + mVar.d + " getTranslateX=" + mVar.a() + " getTranslateY=" + mVar.b());
                }
                break;
            default:
                int i9 = COUIButton.f3342f0;
                COUIButton cOUIButton = (COUIButton) obj;
                cOUIButton.getClass();
                cOUIButton.setTranslationX(mVar.a());
                cOUIButton.setTranslationY(mVar.b());
                cOUIButton.setScaleX(mVar.c);
                cOUIButton.setScaleY(mVar.d);
                break;
        }
    }
}
