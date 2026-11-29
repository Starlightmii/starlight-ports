package h1;

import com.airbnb.lottie.g0;

/* JADX INFO: loaded from: classes.dex */
public final class f extends q8.b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q8.b f6131e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(q8.b bVar) {
        super(12);
        this.f6131e = bVar;
    }

    @Override // q8.b
    public final Object k(r1.b bVar) {
        Float f2 = (Float) ((g0) this.f6131e.f8474c);
        if (f2 == null) {
            return null;
        }
        return Float.valueOf(f2.floatValue() * 2.55f);
    }
}
