package q7;

import androidx.emoji2.text.t;
import java.util.List;
import java.util.Locale;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f8448a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.oplus.anim.a f8449b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f8450c;
    public final long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f8451e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f8452f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f8453g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List f8454h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final o7.d f8455i;
    public final int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f8456k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f8457l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f8458m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final float f8459n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final float f8460o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final float f8461p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final o7.a f8462q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final t f8463r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final o7.b f8464s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final List f8465t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f8466u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final boolean f8467v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final r7.c f8468w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final f0.c f8469x;

    public e(List list, com.oplus.anim.a aVar, String str, long j, int i7, long j3, String str2, List list2, o7.d dVar, int i10, int i11, int i12, float f2, float f10, float f11, float f12, o7.a aVar2, t tVar, List list3, int i13, o7.b bVar, boolean z10, r7.c cVar, f0.c cVar2) {
        this.f8448a = list;
        this.f8449b = aVar;
        this.f8450c = str;
        this.d = j;
        this.f8451e = i7;
        this.f8452f = j3;
        this.f8453g = str2;
        this.f8454h = list2;
        this.f8455i = dVar;
        this.j = i10;
        this.f8456k = i11;
        this.f8457l = i12;
        this.f8458m = f2;
        this.f8459n = f10;
        this.f8460o = f11;
        this.f8461p = f12;
        this.f8462q = aVar2;
        this.f8463r = tVar;
        this.f8465t = list3;
        this.f8466u = i13;
        this.f8464s = bVar;
        this.f8467v = z10;
        this.f8468w = cVar;
        this.f8469x = cVar2;
    }

    public final String a(String str) {
        int i7;
        StringBuilder sbA = n.f.a(str);
        sbA.append(this.f8450c);
        sbA.append(StringUtils.LF);
        com.oplus.anim.a aVar = this.f8449b;
        e eVar = (e) aVar.f5138h.c(this.f8452f, null);
        if (eVar != null) {
            sbA.append("\t\tParents: ");
            sbA.append(eVar.f8450c);
            for (e eVar2 = (e) aVar.f5138h.c(eVar.f8452f, null); eVar2 != null; eVar2 = (e) aVar.f5138h.c(eVar2.f8452f, null)) {
                sbA.append("->");
                sbA.append(eVar2.f8450c);
            }
            sbA.append(str);
            sbA.append(StringUtils.LF);
        }
        List list = this.f8454h;
        if (!list.isEmpty()) {
            sbA.append(str);
            sbA.append("\tMasks: ");
            sbA.append(list.size());
            sbA.append(StringUtils.LF);
        }
        int i10 = this.j;
        if (i10 != 0 && (i7 = this.f8456k) != 0) {
            sbA.append(str);
            sbA.append("\tBackground: ");
            sbA.append(String.format(Locale.US, "%dx%d %X\n", Integer.valueOf(i10), Integer.valueOf(i7), Integer.valueOf(this.f8457l)));
        }
        List list2 = this.f8448a;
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
