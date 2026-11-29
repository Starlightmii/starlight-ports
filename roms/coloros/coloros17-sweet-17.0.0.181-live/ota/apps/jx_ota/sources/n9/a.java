package n9;

import a8.d;
import h9.c;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import l7.p;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f11880a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f11881b;
    public final ArrayList c;
    public final HashMap d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f11882e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f11883f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f11884g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f11885h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final HashSet f11886i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f11887j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f11888k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f11889l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f11890m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final HashMap f11891n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final long f11892o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public d f11893p;

    public a(String str, List list) {
        this.d = new HashMap();
        this.f11882e = new ArrayList();
        this.f11883f = new ArrayList();
        this.f11884g = new ArrayList();
        this.f11885h = new ArrayList();
        this.f11886i = new HashSet();
        this.f11887j = false;
        this.f11888k = false;
        this.f11889l = 0;
        this.f11890m = 0;
        this.f11891n = new HashMap();
        this.f11892o = 0L;
        this.f11880a = str;
        this.f11881b = new ArrayList(list);
        this.c = new ArrayList();
        if (list.isEmpty()) {
            return;
        }
        this.f11892o = ((r9.b) list.get(0)).c();
    }

    public final void a(r9.b bVar, int i9) {
        if (i9 == -1002) {
            this.f11890m++;
        } else if (i9 == -1001) {
            this.f11889l++;
        }
        this.f11884g.add(new p(this.f11880a, bVar.d));
    }

    public final void b(r9.b bVar) {
        this.f11884g.add(new p(this.f11880a, bVar.d));
    }

    public final boolean c() {
        return !this.c.isEmpty();
    }

    public final void d(String str, String str2) {
        if (str != null) {
            HashMap map = this.f11891n;
            Map map2 = (Map) map.get(str);
            if (map2 == null) {
                map2 = new HashMap();
                map.put(str, map2);
            }
            Integer num = (Integer) map2.get(str2);
            if (num == null) {
                map2.put(str2, 1);
            } else {
                map2.put(str2, Integer.valueOf(num.intValue() + 1));
            }
        }
    }

    public a(String str, ArrayList arrayList) {
        this.d = new HashMap();
        this.f11882e = new ArrayList();
        this.f11883f = new ArrayList();
        this.f11884g = new ArrayList();
        this.f11885h = new ArrayList();
        this.f11886i = new HashSet();
        this.f11887j = false;
        this.f11888k = false;
        this.f11889l = 0;
        this.f11890m = 0;
        this.f11891n = new HashMap();
        this.f11892o = 0L;
        this.f11880a = str;
        this.f11881b = new ArrayList();
        this.c = new ArrayList(arrayList);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            c cVar = (c) it.next();
            String strValueOf = cVar.f9581h;
            if (strValueOf == null) {
                strValueOf = String.valueOf(System.nanoTime());
            }
            this.d.put(strValueOf, cVar);
        }
    }
}
