package q7;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p7.m;

/* JADX INFO: loaded from: classes.dex */
public final class g extends b {
    public final k7.d C;
    public final c D;

    public g(com.oplus.anim.i iVar, e eVar, c cVar, com.oplus.anim.a aVar) {
        super(iVar, eVar);
        this.D = cVar;
        k7.d dVar = new k7.d(iVar, this, new m("__container", eVar.f8448a, false), aVar);
        this.C = dVar;
        List list = Collections.EMPTY_LIST;
        dVar.c(list, list);
    }

    @Override // q7.b, k7.e
    public final void a(RectF rectF, Matrix matrix, boolean z10) {
        super.a(rectF, matrix, z10);
        this.C.a(rectF, this.f8435n, z10);
    }

    @Override // q7.b
    public final void k(Canvas canvas, Matrix matrix, int i7) {
        this.C.e(canvas, matrix, i7);
    }

    @Override // q7.b
    public final r7.c l() {
        r7.c cVar = this.f8437p.f8468w;
        return cVar != null ? cVar : this.D.f8437p.f8468w;
    }

    @Override // q7.b
    public final f0.c m() {
        f0.c cVar = this.f8437p.f8469x;
        return cVar != null ? cVar : this.D.f8437p.f8469x;
    }

    @Override // q7.b
    public final void q(n7.f fVar, int i7, ArrayList arrayList, n7.f fVar2) {
        this.C.g(fVar, i7, arrayList, fVar2);
    }
}
