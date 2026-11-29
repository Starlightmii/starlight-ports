package t;

import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes.dex */
public final class m implements Interpolator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9228a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o.e f9229b;

    public /* synthetic */ m(o.e eVar, int i7) {
        this.f9228a = i7;
        this.f9229b = eVar;
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f2) {
        switch (this.f9228a) {
            case 0:
                break;
            case 1:
                break;
        }
        return (float) this.f9229b.a(f2);
    }
}
