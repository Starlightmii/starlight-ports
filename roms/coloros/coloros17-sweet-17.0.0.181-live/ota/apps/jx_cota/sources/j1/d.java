package j1;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f6428a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final char f6429b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f6430c;
    public final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f6431e;

    public d(ArrayList arrayList, char c5, double d, String str, String str2) {
        this.f6428a = arrayList;
        this.f6429b = c5;
        this.f6430c = d;
        this.d = str;
        this.f6431e = str2;
    }

    public static int a(char c5, String str, String str2) {
        return str2.hashCode() + ((str.hashCode() + (c5 * 31)) * 31);
    }

    public final int hashCode() {
        return a(this.f6429b, this.f6431e, this.d);
    }
}
