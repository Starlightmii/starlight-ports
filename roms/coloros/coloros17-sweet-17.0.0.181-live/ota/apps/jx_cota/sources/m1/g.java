package m1;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import com.airbnb.lottie.x;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import l1.m;

/* JADX INFO: loaded from: classes.dex */
public final class g extends b {
    public final g1.e C;
    public final c D;

    public g(x xVar, e eVar, c cVar, com.airbnb.lottie.j jVar) {
        super(xVar, eVar);
        this.D = cVar;
        g1.e eVar2 = new g1.e(xVar, this, new m("__container", eVar.f7119a, false), jVar);
        this.C = eVar2;
        List list = Collections.EMPTY_LIST;
        eVar2.c(list, list);
    }

    @Override // m1.b, g1.f
    public final void a(RectF rectF, Matrix matrix, boolean z10) {
        super.a(rectF, matrix, z10);
        this.C.a(rectF, this.f7106n, z10);
    }

    @Override // m1.b
    public final void j(Canvas canvas, Matrix matrix, int i7) {
        this.C.e(canvas, matrix, i7);
    }

    @Override // m1.b
    public final n1.d k() {
        n1.d dVar = this.f7108p.f7139w;
        return dVar != null ? dVar : this.D.f7108p.f7139w;
    }

    @Override // m1.b
    public final f0.c l() {
        f0.c cVar = this.f7108p.f7140x;
        return cVar != null ? cVar : this.D.f7108p.f7140x;
    }

    @Override // m1.b
    public final void p(j1.e eVar, int i7, ArrayList arrayList, j1.e eVar2) {
        this.C.h(eVar, i7, arrayList, eVar2);
    }
}
