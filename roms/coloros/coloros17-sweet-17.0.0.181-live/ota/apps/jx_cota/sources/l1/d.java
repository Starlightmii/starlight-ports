package l1;

import android.graphics.Path;
import com.airbnb.lottie.x;

/* JADX INFO: loaded from: classes.dex */
public final class d implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6882a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Path.FillType f6883b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k1.a f6884c;
    public final k1.a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final k1.a f6885e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final k1.a f6886f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f6887g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f6888h;

    public d(String str, int i7, Path.FillType fillType, k1.a aVar, k1.a aVar2, k1.a aVar3, k1.a aVar4, boolean z10) {
        this.f6882a = i7;
        this.f6883b = fillType;
        this.f6884c = aVar;
        this.d = aVar2;
        this.f6885e = aVar3;
        this.f6886f = aVar4;
        this.f6887g = str;
        this.f6888h = z10;
    }

    @Override // l1.b
    public final g1.d a(x xVar, com.airbnb.lottie.j jVar, m1.b bVar) {
        return new g1.i(xVar, jVar, bVar, this);
    }
}
