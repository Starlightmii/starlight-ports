package f8;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f8879a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final char f8880b;
    public final double c;
    public final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f8881e;

    public e(ArrayList arrayList, char c, double d, String str, String str2) {
        this.f8879a = arrayList;
        this.f8880b = c;
        this.c = d;
        this.d = str;
        this.f8881e = str2;
    }

    public static int a(char c, String str, String str2) {
        return str2.hashCode() + dc.a.b(c * 31, 31, str);
    }

    public final int hashCode() {
        return a(this.f8880b, this.f8881e, this.d);
    }
}
