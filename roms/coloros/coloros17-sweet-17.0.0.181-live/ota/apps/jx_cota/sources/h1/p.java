package h1;

import android.graphics.PointF;
import com.airbnb.lottie.g0;

/* JADX INFO: loaded from: classes.dex */
public final class p extends q8.b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r1.b f6156e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q8.b f6157f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ j1.b f6158g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(r1.b bVar, q8.b bVar2, j1.b bVar3) {
        super(12);
        this.f6156e = bVar;
        this.f6157f = bVar2;
        this.f6158g = bVar3;
    }

    @Override // q8.b
    public final Object k(r1.b bVar) {
        float f2 = bVar.f8491a;
        float f10 = bVar.f8492b;
        String str = ((j1.b) bVar.f8493c).f6414a;
        String str2 = ((j1.b) bVar.d).f6414a;
        float f11 = bVar.f8494e;
        float f12 = bVar.f8495f;
        float f13 = bVar.f8496g;
        r1.b bVar2 = this.f6156e;
        bVar2.f8491a = f2;
        bVar2.f8492b = f10;
        bVar2.f8493c = str;
        bVar2.d = str2;
        bVar2.f8494e = f11;
        bVar2.f8495f = f12;
        bVar2.f8496g = f13;
        String str3 = (String) ((g0) this.f6157f.f8474c);
        j1.b bVar3 = (j1.b) (bVar.f8495f == 1.0f ? bVar.d : bVar.f8493c);
        String str4 = bVar3.f6415b;
        float f14 = bVar3.f6416c;
        int i7 = bVar3.d;
        int i10 = bVar3.f6417e;
        float f15 = bVar3.f6418f;
        float f16 = bVar3.f6419g;
        int i11 = bVar3.f6420h;
        int i12 = bVar3.f6421i;
        float f17 = bVar3.j;
        boolean z10 = bVar3.f6422k;
        PointF pointF = bVar3.f6423l;
        PointF pointF2 = bVar3.f6424m;
        j1.b bVar4 = this.f6158g;
        bVar4.f6414a = str3;
        bVar4.f6415b = str4;
        bVar4.f6416c = f14;
        bVar4.d = i7;
        bVar4.f6417e = i10;
        bVar4.f6418f = f15;
        bVar4.f6419g = f16;
        bVar4.f6420h = i11;
        bVar4.f6421i = i12;
        bVar4.j = f17;
        bVar4.f6422k = z10;
        bVar4.f6423l = pointF;
        bVar4.f6424m = pointF2;
        return bVar4;
    }
}
