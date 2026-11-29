package l1;

import com.airbnb.lottie.x;
import g1.t;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class o implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6934a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k1.b f6935b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f6936c;
    public final k1.a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final k1.a f6937e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final k1.b f6938f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f6939g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f6940h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f6941i;
    public final boolean j;

    public o(String str, k1.b bVar, ArrayList arrayList, k1.a aVar, k1.a aVar2, k1.b bVar2, int i7, int i10, float f2, boolean z10) {
        this.f6934a = str;
        this.f6935b = bVar;
        this.f6936c = arrayList;
        this.d = aVar;
        this.f6937e = aVar2;
        this.f6938f = bVar2;
        this.f6939g = i7;
        this.f6940h = i10;
        this.f6941i = f2;
        this.j = z10;
    }

    @Override // l1.b
    public final g1.d a(x xVar, com.airbnb.lottie.j jVar, m1.b bVar) {
        return new t(xVar, bVar, this);
    }
}
