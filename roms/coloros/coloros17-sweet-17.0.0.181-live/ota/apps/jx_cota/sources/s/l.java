package s;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class l extends p {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f8738g;

    @Override // s.p
    public final boolean b(float f2, long j, View view, o.e eVar) {
        switch (this.f8738g) {
            case 0:
                view.setAlpha(a(f2, j, view, eVar));
                break;
            case 1:
                view.setElevation(a(f2, j, view, eVar));
                break;
            case 2:
                view.setRotation(a(f2, j, view, eVar));
                break;
            case 3:
                view.setRotationX(a(f2, j, view, eVar));
                break;
            case 4:
                view.setRotationY(a(f2, j, view, eVar));
                break;
            case 5:
                view.setScaleX(a(f2, j, view, eVar));
                break;
            case 6:
                view.setScaleY(a(f2, j, view, eVar));
                break;
            case 7:
                view.setTranslationX(a(f2, j, view, eVar));
                break;
            case 8:
                view.setTranslationY(a(f2, j, view, eVar));
                break;
            default:
                view.setTranslationZ(a(f2, j, view, eVar));
                break;
        }
        return this.d;
    }
}
