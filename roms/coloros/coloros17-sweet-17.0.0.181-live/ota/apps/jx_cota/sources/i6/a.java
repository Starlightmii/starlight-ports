package i6;

import android.animation.TypeEvaluator;

/* JADX INFO: loaded from: classes.dex */
public final class a implements TypeEvaluator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f6382b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f6383a = new d();

    @Override // android.animation.TypeEvaluator
    public final Object evaluate(float f2, Object obj, Object obj2) {
        d dVar = (d) obj;
        d dVar2 = (d) obj2;
        float f10 = dVar.f6386a;
        float f11 = 1.0f - f2;
        float f12 = (dVar2.f6386a * f2) + (f10 * f11);
        float f13 = dVar.f6387b;
        float f14 = (dVar2.f6387b * f2) + (f13 * f11);
        float f15 = dVar.f6388c;
        float f16 = f2 * dVar2.f6388c;
        d dVar3 = this.f6383a;
        dVar3.f6386a = f12;
        dVar3.f6387b = f14;
        dVar3.f6388c = f16 + (f11 * f15);
        return dVar3;
    }
}
