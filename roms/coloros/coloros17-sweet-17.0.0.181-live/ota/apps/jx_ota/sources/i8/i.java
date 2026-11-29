package i8;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import h8.m;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final class i extends c {
    public final c8.d C;
    public final e D;

    public i(com.oplus.anim.i iVar, g gVar, e eVar, com.oplus.anim.a aVar) {
        super(iVar, gVar);
        this.D = eVar;
        c8.d dVar = new c8.d(iVar, this, new m("__container", gVar.f9894a, false), aVar);
        this.C = dVar;
        dVar.c(Collections.emptyList(), Collections.emptyList());
    }

    @Override // i8.c, c8.e
    public final void a(RectF rectF, Matrix matrix, boolean z10) {
        super.a(rectF, matrix, z10);
        this.C.a(rectF, this.f9881n, z10);
    }

    @Override // i8.c
    public final void k(Canvas canvas, Matrix matrix, int i9) {
        this.C.e(canvas, matrix, i9);
    }

    @Override // i8.c
    public final j8.b l() {
        j8.b bVar = this.f9883p.f9914w;
        return bVar != null ? bVar : this.D.f9883p.f9914w;
    }

    @Override // i8.c
    public final sc.b m() {
        sc.b bVar = this.f9883p.x;
        return bVar != null ? bVar : this.D.f9883p.x;
    }

    @Override // i8.c
    public final void q(f8.f fVar, int i9, ArrayList arrayList, f8.f fVar2) {
        this.C.h(fVar, i9, arrayList, fVar2);
    }
}
