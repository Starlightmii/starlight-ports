package u1;

import b2.o;

/* JADX INFO: loaded from: classes.dex */
public final class g {
    public static final o d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9562a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Class[] f9563b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public d f9564c = null;

    static {
        b2.c.b(t1.d.class);
        o oVar = new o();
        oVar.put("int", "I");
        oVar.put("boolean", "Z");
        oVar.put("byte", "B");
        oVar.put("char", "C");
        oVar.put("short", "S");
        oVar.put("float", "F");
        oVar.put("long", "J");
        oVar.put("double", "D");
        d = oVar;
    }

    public g(String str, Class[] clsArr) {
        this.f9562a = str;
        this.f9563b = clsArr;
    }

    public final String[] a() {
        d dVar = this.f9564c;
        if (dVar == null || !dVar.f9542e) {
            return new String[0];
        }
        StringBuilder sb = dVar.d;
        return (sb.length() != 0 ? sb.substring(1) : "").split(",");
    }
}
