package n7;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f7332a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final char f7333b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f7334c;
    public final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f7335e;

    public e(ArrayList arrayList, char c5, double d, String str, String str2) {
        this.f7332a = arrayList;
        this.f7333b = c5;
        this.f7334c = d;
        this.d = str;
        this.f7335e = str2;
    }

    public static int a(char c5, String str, String str2) {
        return str2.hashCode() + ((str.hashCode() + (c5 * 31)) * 31);
    }

    public final int hashCode() {
        return a(this.f7333b, this.f7335e, this.d);
    }
}
