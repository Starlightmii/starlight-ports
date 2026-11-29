package androidx.constraintlayout.motion.widget;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class e extends j {
    public final /* synthetic */ int d;

    @Override // androidx.constraintlayout.motion.widget.j
    public final void c(View view, float f3) {
        switch (this.d) {
            case 0:
                view.setAlpha(a(f3));
                break;
            case 1:
                view.setElevation(a(f3));
                break;
            case 2:
                view.setRotation(a(f3));
                break;
            case 3:
                view.setRotationX(a(f3));
                break;
            case 4:
                view.setRotationY(a(f3));
                break;
            case 5:
                view.setScaleX(a(f3));
                break;
            case 6:
                view.setScaleY(a(f3));
                break;
            case 7:
                view.setTranslationX(a(f3));
                break;
            case 8:
                view.setTranslationY(a(f3));
                break;
            default:
                view.setTranslationZ(a(f3));
                break;
        }
    }
}
