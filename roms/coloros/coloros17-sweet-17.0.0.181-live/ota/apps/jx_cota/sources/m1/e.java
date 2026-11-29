package m1;

import androidx.emoji2.text.t;
import java.util.List;
import java.util.Locale;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f7119a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.airbnb.lottie.j f7120b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f7121c;
    public final long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f7122e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f7123f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f7124g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List f7125h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final k1.d f7126i;
    public final int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f7127k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f7128l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f7129m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final float f7130n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final float f7131o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final float f7132p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final k1.a f7133q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final t f7134r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final k1.b f7135s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final List f7136t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f7137u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final boolean f7138v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final n1.d f7139w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final f0.c f7140x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f7141y;

    public e(List list, com.airbnb.lottie.j jVar, String str, long j, int i7, long j3, String str2, List list2, k1.d dVar, int i10, int i11, int i12, float f2, float f10, float f11, float f12, k1.a aVar, t tVar, List list3, int i13, k1.b bVar, boolean z10, n1.d dVar2, f0.c cVar, int i14) {
        this.f7119a = list;
        this.f7120b = jVar;
        this.f7121c = str;
        this.d = j;
        this.f7122e = i7;
        this.f7123f = j3;
        this.f7124g = str2;
        this.f7125h = list2;
        this.f7126i = dVar;
        this.j = i10;
        this.f7127k = i11;
        this.f7128l = i12;
        this.f7129m = f2;
        this.f7130n = f10;
        this.f7131o = f11;
        this.f7132p = f12;
        this.f7133q = aVar;
        this.f7134r = tVar;
        this.f7136t = list3;
        this.f7137u = i13;
        this.f7135s = bVar;
        this.f7138v = z10;
        this.f7139w = dVar2;
        this.f7140x = cVar;
        this.f7141y = i14;
    }

    public final String a(String str) {
        int i7;
        StringBuilder sbA = n.f.a(str);
        sbA.append(this.f7121c);
        sbA.append(StringUtils.LF);
        com.airbnb.lottie.j jVar = this.f7120b;
        e eVar = (e) jVar.f2821i.c(this.f7123f, null);
        if (eVar != null) {
            sbA.append("\t\tParents: ");
            sbA.append(eVar.f7121c);
            for (e eVar2 = (e) jVar.f2821i.c(eVar.f7123f, null); eVar2 != null; eVar2 = (e) jVar.f2821i.c(eVar2.f7123f, null)) {
                sbA.append("->");
                sbA.append(eVar2.f7121c);
            }
            sbA.append(str);
            sbA.append(StringUtils.LF);
        }
        List list = this.f7125h;
        if (!list.isEmpty()) {
            sbA.append(str);
            sbA.append("\tMasks: ");
            sbA.append(list.size());
            sbA.append(StringUtils.LF);
        }
        int i10 = this.j;
        if (i10 != 0 && (i7 = this.f7127k) != 0) {
            sbA.append(str);
            sbA.append("\tBackground: ");
            sbA.append(String.format(Locale.US, "%dx%d %X\n", Integer.valueOf(i10), Integer.valueOf(i7), Integer.valueOf(this.f7128l)));
        }
        List list2 = this.f7119a;
        if (!list2.isEmpty()) {
            sbA.append(str);
            sbA.append("\tShapes:\n");
            for (Object obj : list2) {
                sbA.append(str);
                sbA.append("\t\t");
                sbA.append(obj);
                sbA.append(StringUtils.LF);
            }
        }
        return sbA.toString();
    }

    public final String toString() {
        return a("");
    }
}
