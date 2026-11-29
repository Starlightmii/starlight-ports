package d8;

import android.graphics.PointF;
import com.oplus.anim.d0;
import com.oplus.anim.model.DocumentData$Justification;

/* JADX INFO: loaded from: classes.dex */
public final class p extends com.oplus.drs.core.rt.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m8.a f8524e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.oplus.drs.core.rt.c f8525f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ f8.b f8526g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(m8.a aVar, com.oplus.drs.core.rt.c cVar, f8.b bVar) {
        super(12);
        this.f8524e = aVar;
        this.f8525f = cVar;
        this.f8526g = bVar;
    }

    @Override // com.oplus.drs.core.rt.c
    public final Object g(m8.a aVar) {
        float f3 = aVar.f11539a;
        float f10 = aVar.f11540b;
        String str = ((f8.b) aVar.c).f8864a;
        String str2 = ((f8.b) aVar.d).f8864a;
        float f11 = aVar.f11541e;
        float f12 = aVar.f11542f;
        float f13 = aVar.f11543g;
        m8.a aVar2 = this.f8524e;
        aVar2.f11539a = f3;
        aVar2.f11540b = f10;
        aVar2.c = str;
        aVar2.d = str2;
        aVar2.f11541e = f11;
        aVar2.f11542f = f12;
        aVar2.f11543g = f13;
        String str3 = (String) ((d0) this.f8525f.c);
        f8.b bVar = (f8.b) (aVar.f11542f == 1.0f ? aVar.d : aVar.c);
        String str4 = bVar.f8865b;
        float f14 = bVar.c;
        DocumentData$Justification documentData$Justification = bVar.d;
        int i9 = bVar.f8866e;
        float f15 = bVar.f8867f;
        float f16 = bVar.f8868g;
        int i10 = bVar.f8869h;
        int i11 = bVar.f8870i;
        float f17 = bVar.f8871j;
        boolean z10 = bVar.f8872k;
        PointF pointF = bVar.f8873l;
        PointF pointF2 = bVar.f8874m;
        f8.b bVar2 = this.f8526g;
        bVar2.f8864a = str3;
        bVar2.f8865b = str4;
        bVar2.c = f14;
        bVar2.d = documentData$Justification;
        bVar2.f8866e = i9;
        bVar2.f8867f = f15;
        bVar2.f8868g = f16;
        bVar2.f8869h = i10;
        bVar2.f8870i = i11;
        bVar2.f8871j = f17;
        bVar2.f8872k = z10;
        bVar2.f8873l = pointF;
        bVar2.f8874m = pointF2;
        return bVar2;
    }
}
