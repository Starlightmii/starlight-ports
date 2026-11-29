package androidx.constraintlayout.motion.widget;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class j0 extends n0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f1020g;

    @Override // androidx.constraintlayout.motion.widget.n0
    public final boolean b(float f3, long j2, View view, w wVar) {
        switch (this.f1020g) {
            case 0:
                view.setAlpha(a(f3, j2, view, wVar));
                break;
            case 1:
                view.setElevation(a(f3, j2, view, wVar));
                break;
            case 2:
                view.setRotation(a(f3, j2, view, wVar));
                break;
            case 3:
                view.setRotationX(a(f3, j2, view, wVar));
                break;
            case 4:
                view.setRotationY(a(f3, j2, view, wVar));
                break;
            case 5:
                view.setScaleX(a(f3, j2, view, wVar));
                break;
            case 6:
                view.setScaleY(a(f3, j2, view, wVar));
                break;
            case 7:
                view.setTranslationX(a(f3, j2, view, wVar));
                break;
            case 8:
                view.setTranslationY(a(f3, j2, view, wVar));
                break;
            default:
                view.setTranslationZ(a(f3, j2, view, wVar));
                break;
        }
        return this.d;
    }
}
