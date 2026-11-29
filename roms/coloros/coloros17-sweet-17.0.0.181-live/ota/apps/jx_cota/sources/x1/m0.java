package x1;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f10306a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f10307b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f10308c = null;
    public final ArrayList d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f10309e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f10310f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f10311g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f10312h = null;

    public final void b(x xVar) {
        ArrayList arrayList = xVar.f10308c;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                throw okio.a.e(it);
            }
        }
        ArrayList arrayList2 = this.f10308c;
        if (arrayList2 != null) {
            Iterator it2 = arrayList2.iterator();
            if (it2.hasNext()) {
                throw okio.a.e(it2);
            }
        }
    }

    public final void d(x xVar) {
        ArrayList arrayList = xVar.f10310f;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                throw okio.a.e(it);
            }
        }
        ArrayList arrayList2 = this.f10310f;
        if (arrayList2 != null) {
            Iterator it2 = arrayList2.iterator();
            if (it2.hasNext()) {
                throw okio.a.e(it2);
            }
        }
    }

    public final void e(x xVar, String str) {
        ArrayList arrayList = xVar.f10309e;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                throw okio.a.e(it);
            }
        }
        ArrayList arrayList2 = this.f10309e;
        if (arrayList2 != null) {
            Iterator it2 = arrayList2.iterator();
            if (it2.hasNext()) {
                throw okio.a.e(it2);
            }
        }
    }

    public final Object f(x xVar, i iVar, Object obj, int i7) {
        boolean z10;
        if (obj != null) {
            int i10 = xVar.j.f10318c;
            o0 o0Var = o0.WriteNonStringValueAsString;
            if ((o0.a(i10, i7, o0Var) || !(iVar == null || (((b2.d) iVar.f10276b).f2448i & o0Var.f10352a) == 0)) && (((z10 = obj instanceof Number)) || (obj instanceof Boolean))) {
                String str = (!z10 || iVar == null) ? null : (String) iVar.f10277c;
                obj = str != null ? new DecimalFormat(str).format(obj) : obj.toString();
            } else if (iVar != null && ((b2.d) iVar.f10276b).f2453o) {
                obj = s1.a.c((String) obj);
            }
        }
        ArrayList arrayList = xVar.d;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                throw okio.a.e(it);
            }
        }
        ArrayList arrayList2 = this.d;
        if (arrayList2 != null) {
            Iterator it2 = arrayList2.iterator();
            if (it2.hasNext()) {
                throw okio.a.e(it2);
            }
        }
        ArrayList arrayList3 = xVar.f10312h;
        if (arrayList3 != null) {
            Iterator it3 = arrayList3.iterator();
            if (it3.hasNext()) {
                throw okio.a.e(it3);
            }
        }
        ArrayList arrayList4 = this.f10312h;
        if (arrayList4 != null) {
            Iterator it4 = arrayList4.iterator();
            if (it4.hasNext()) {
                throw okio.a.e(it4);
            }
        }
        return obj;
    }
}
