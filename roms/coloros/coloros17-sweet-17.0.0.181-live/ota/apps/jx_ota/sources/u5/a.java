package u5;

import android.animation.TypeEvaluator;

/* JADX INFO: loaded from: classes.dex */
public final class a implements TypeEvaluator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f13274b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f13275a = new d();

    @Override // android.animation.TypeEvaluator
    public final Object evaluate(float f3, Object obj, Object obj2) {
        d dVar = (d) obj;
        d dVar2 = (d) obj2;
        float f10 = dVar.f13278a;
        float f11 = 1.0f - f3;
        float f12 = (dVar2.f13278a * f3) + (f10 * f11);
        float f13 = dVar.f13279b;
        float f14 = (dVar2.f13279b * f3) + (f13 * f11);
        float f15 = dVar.c;
        float f16 = f3 * dVar2.c;
        d dVar3 = this.f13275a;
        dVar3.f13278a = f12;
        dVar3.f13279b = f14;
        dVar3.c = f16 + (f11 * f15);
        return dVar3;
    }
}
