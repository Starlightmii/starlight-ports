package i8;

import com.oplus.anim.model.layer.Layer$LayerType;
import com.oplus.anim.model.layer.Layer$MatteType;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f9894a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.oplus.anim.a f9895b;
    public final String c;
    public final long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Layer$LayerType f9896e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f9897f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f9898g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List f9899h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final g8.d f9900i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f9901j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f9902k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f9903l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f9904m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final float f9905n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final float f9906o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final float f9907p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final g8.a f9908q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final jc.i f9909r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final g8.b f9910s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final List f9911t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Layer$MatteType f9912u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final boolean f9913v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final j8.b f9914w;
    public final sc.b x;

    public g(List list, com.oplus.anim.a aVar, String str, long j2, Layer$LayerType layer$LayerType, long j3, String str2, List list2, g8.d dVar, int i9, int i10, int i11, float f3, float f10, float f11, float f12, g8.a aVar2, jc.i iVar, List list3, Layer$MatteType layer$MatteType, g8.b bVar, boolean z10, j8.b bVar2, sc.b bVar3) {
        this.f9894a = list;
        this.f9895b = aVar;
        this.c = str;
        this.d = j2;
        this.f9896e = layer$LayerType;
        this.f9897f = j3;
        this.f9898g = str2;
        this.f9899h = list2;
        this.f9900i = dVar;
        this.f9901j = i9;
        this.f9902k = i10;
        this.f9903l = i11;
        this.f9904m = f3;
        this.f9905n = f10;
        this.f9906o = f11;
        this.f9907p = f12;
        this.f9908q = aVar2;
        this.f9909r = iVar;
        this.f9911t = list3;
        this.f9912u = layer$MatteType;
        this.f9910s = bVar;
        this.f9913v = z10;
        this.f9914w = bVar2;
        this.x = bVar3;
    }

    public final String a(String str) {
        int i9;
        StringBuilder sbS = androidx.view.e.s(str);
        sbS.append(this.c);
        sbS.append("\n");
        com.oplus.anim.a aVar = this.f9895b;
        g gVar = (g) aVar.f7242h.d(null, this.f9897f);
        if (gVar != null) {
            sbS.append("\t\tParents: ");
            sbS.append(gVar.c);
            for (g gVar2 = (g) aVar.f7242h.d(null, gVar.f9897f); gVar2 != null; gVar2 = (g) aVar.f7242h.d(null, gVar2.f9897f)) {
                sbS.append("->");
                sbS.append(gVar2.c);
            }
            sbS.append(str);
            sbS.append("\n");
        }
        List list = this.f9899h;
        if (!list.isEmpty()) {
            sbS.append(str);
            sbS.append("\tMasks: ");
            sbS.append(list.size());
            sbS.append("\n");
        }
        int i10 = this.f9901j;
        if (i10 != 0 && (i9 = this.f9902k) != 0) {
            sbS.append(str);
            sbS.append("\tBackground: ");
            sbS.append(String.format(Locale.US, "%dx%d %X\n", Integer.valueOf(i10), Integer.valueOf(i9), Integer.valueOf(this.f9903l)));
        }
        List list2 = this.f9894a;
        if (!list2.isEmpty()) {
            sbS.append(str);
            sbS.append("\tShapes:\n");
            for (Object obj : list2) {
                sbS.append(str);
                sbS.append("\t\t");
                sbS.append(obj);
                sbS.append("\n");
            }
        }
        return sbS.toString();
    }

    public final String toString() {
        return a("");
    }
}
