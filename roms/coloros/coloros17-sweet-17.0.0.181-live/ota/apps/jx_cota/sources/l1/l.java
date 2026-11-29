package l1;

import android.graphics.Path;
import com.airbnb.lottie.x;

/* JADX INFO: loaded from: classes.dex */
public final class l implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f6923a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Path.FillType f6924b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f6925c;
    public final k1.a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final k1.a f6926e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f6927f;

    public l(String str, boolean z10, Path.FillType fillType, k1.a aVar, k1.a aVar2, boolean z11) {
        this.f6925c = str;
        this.f6923a = z10;
        this.f6924b = fillType;
        this.d = aVar;
        this.f6926e = aVar2;
        this.f6927f = z11;
    }

    @Override // l1.b
    public final g1.d a(x xVar, com.airbnb.lottie.j jVar, m1.b bVar) {
        return new g1.h(xVar, bVar, this);
    }

    public final String toString() {
        return "ShapeFill{color=, fillEnabled=" + this.f6923a + '}';
    }
}
