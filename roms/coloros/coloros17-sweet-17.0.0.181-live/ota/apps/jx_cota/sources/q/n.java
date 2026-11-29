package q;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static int f8345f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f8346a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8347b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8348c;
    public ArrayList d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8349e;

    public final void a(ArrayList arrayList) {
        int size = this.f8346a.size();
        if (this.f8349e != -1 && size > 0) {
            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                n nVar = (n) arrayList.get(i7);
                if (this.f8349e == nVar.f8347b) {
                    c(this.f8348c, nVar);
                }
            }
        }
        if (size == 0) {
            arrayList.remove(this);
        }
    }

    public final int b(n.c cVar, int i7) {
        int iN;
        int iN2;
        ArrayList arrayList = this.f8346a;
        if (arrayList.size() == 0) {
            return 0;
        }
        p.f fVar = (p.f) ((p.e) arrayList.get(0)).V;
        cVar.t();
        fVar.b(cVar, false);
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            ((p.e) arrayList.get(i10)).b(cVar, false);
        }
        if (i7 == 0 && fVar.D0 > 0) {
            p.k.a(fVar, cVar, arrayList, 0);
        }
        if (i7 == 1 && fVar.E0 > 0) {
            p.k.a(fVar, cVar, arrayList, 1);
        }
        try {
            cVar.p();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        this.d = new ArrayList();
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            p.e eVar = (p.e) arrayList.get(i11);
            r2.b bVar = new r2.b(23);
            new WeakReference(eVar);
            n.c.n(eVar.J);
            n.c.n(eVar.K);
            n.c.n(eVar.L);
            n.c.n(eVar.M);
            n.c.n(eVar.N);
            this.d.add(bVar);
        }
        if (i7 == 0) {
            iN = n.c.n(fVar.J);
            iN2 = n.c.n(fVar.L);
            cVar.t();
        } else {
            iN = n.c.n(fVar.K);
            iN2 = n.c.n(fVar.M);
            cVar.t();
        }
        return iN2 - iN;
    }

    public final void c(int i7, n nVar) {
        ArrayList arrayList = this.f8346a;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            p.e eVar = (p.e) obj;
            ArrayList arrayList2 = nVar.f8346a;
            if (!arrayList2.contains(eVar)) {
                arrayList2.add(eVar);
            }
            int i11 = nVar.f8347b;
            if (i7 == 0) {
                eVar.f8055s0 = i11;
            } else {
                eVar.f8057t0 = i11;
            }
        }
        this.f8349e = nVar.f8347b;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        int i7 = this.f8348c;
        if (i7 == 0) {
            str = "Horizontal";
        } else if (i7 == 1) {
            str = "Vertical";
        } else {
            str = i7 == 2 ? "Both" : "Unknown";
        }
        sb.append(str);
        sb.append(" [");
        String strL = okio.a.l(sb, this.f8347b, "] <");
        ArrayList arrayList = this.f8346a;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            StringBuilder sbB = n.f.b(strL, StringUtils.SPACE);
            sbB.append(((p.e) obj).f8039k0);
            strL = sbB.toString();
        }
        return a0.c.n(strL, " >");
    }
}
