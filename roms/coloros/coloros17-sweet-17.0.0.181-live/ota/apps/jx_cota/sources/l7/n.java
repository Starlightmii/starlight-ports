package l7;

import android.graphics.PointF;
import com.airbnb.lottie.g0;

/* JADX INFO: loaded from: classes.dex */
public final class n extends q8.b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r1.b f7035e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q8.b f7036f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ n7.b f7037g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(r1.b bVar, q8.b bVar2, n7.b bVar3) {
        super(13);
        this.f7035e = bVar;
        this.f7036f = bVar2;
        this.f7037g = bVar3;
    }

    @Override // q8.b
    public final Object l(r1.b bVar) {
        float f2 = bVar.f8491a;
        float f10 = bVar.f8492b;
        String str = ((n7.b) bVar.f8493c).f7316a;
        String str2 = ((n7.b) bVar.d).f7316a;
        float f11 = bVar.f8494e;
        float f12 = bVar.f8495f;
        float f13 = bVar.f8496g;
        r1.b bVar2 = this.f7035e;
        bVar2.f8491a = f2;
        bVar2.f8492b = f10;
        bVar2.f8493c = str;
        bVar2.d = str2;
        bVar2.f8494e = f11;
        bVar2.f8495f = f12;
        bVar2.f8496g = f13;
        String str3 = (String) ((g0) this.f7036f.f8474c);
        n7.b bVar3 = (n7.b) (bVar.f8495f == 1.0f ? bVar.d : bVar.f8493c);
        String str4 = bVar3.f7317b;
        float f14 = bVar3.f7318c;
        int i7 = bVar3.d;
        int i10 = bVar3.f7319e;
        float f15 = bVar3.f7320f;
        float f16 = bVar3.f7321g;
        int i11 = bVar3.f7322h;
        int i12 = bVar3.f7323i;
        float f17 = bVar3.j;
        boolean z10 = bVar3.f7324k;
        PointF pointF = bVar3.f7325l;
        PointF pointF2 = bVar3.f7326m;
        n7.b bVar4 = this.f7037g;
        bVar4.f7316a = str3;
        bVar4.f7317b = str4;
        bVar4.f7318c = f14;
        bVar4.d = i7;
        bVar4.f7319e = i10;
        bVar4.f7320f = f15;
        bVar4.f7321g = f16;
        bVar4.f7322h = i11;
        bVar4.f7323i = i12;
        bVar4.j = f17;
        bVar4.f7324k = z10;
        bVar4.f7325l = pointF;
        bVar4.f7326m = pointF2;
        return bVar4;
    }
}
