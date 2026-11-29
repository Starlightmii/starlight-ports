package x1;

import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b2.d[] f10229a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f10230b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j0 f10231c;
    public final boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap f10232e = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10233f = 9;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f10234g;

    public a(b2.d[] dVarArr, j0 j0Var, String str, boolean z10, boolean z11) {
        this.f10229a = dVarArr;
        this.f10230b = str;
        this.f10231c = j0Var;
        this.d = z10;
        this.f10234g = z11 || ((Class) j0Var.f10282b).isEnum();
    }

    public final int a(String str) {
        HashMap map = this.f10232e;
        if (((Integer) map.get(str)) == null) {
            int i7 = this.f10233f;
            this.f10233f = i7 + 1;
            map.put(str, Integer.valueOf(i7));
        }
        return ((Integer) map.get(str)).intValue();
    }

    public final int b(String str) {
        HashMap map = this.f10232e;
        if (((Integer) map.get(str)) == null) {
            map.put(str, Integer.valueOf(this.f10233f));
            this.f10233f += 2;
        }
        return ((Integer) map.get(str)).intValue();
    }
}
