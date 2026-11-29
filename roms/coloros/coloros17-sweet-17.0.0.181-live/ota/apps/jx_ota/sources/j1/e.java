package j1;

import androidx.core.view.z;

/* JADX INFO: loaded from: classes.dex */
public final class e extends androidx.dynamicanimation.animation.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z f10279a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f10280b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(String str, z zVar, f fVar) {
        super(str);
        this.f10279a = zVar;
        this.f10280b = fVar;
    }

    @Override // androidx.dynamicanimation.animation.g
    public final float getValue(Object obj) {
        float f3;
        switch (this.f10279a.f1416a) {
            case 6:
                f3 = ((c) obj).f10274s;
                break;
            case 7:
                f3 = ((c) obj).f10275t;
                break;
            case 8:
                f3 = ((h) obj).f10295q;
                break;
            case 9:
                f3 = ((k) obj).f10309r;
                break;
            default:
                f3 = ((k) obj).f10310s;
                break;
        }
        return Float.valueOf(f3).floatValue();
    }

    @Override // androidx.dynamicanimation.animation.g
    public final void setValue(Object obj, float f3) {
        this.f10280b.a(obj, f3);
    }
}
