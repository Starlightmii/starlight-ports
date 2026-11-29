package hd;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f9706a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9707b = 0;
    public ArrayList c;
    public HashMap d;

    public x(String str) {
        this.f9706a = new File(str);
    }

    public final Map a() {
        return this.d;
    }

    public final File b() {
        return this.f9706a;
    }

    public final List c() {
        if (this.c == null) {
            this.c = ec.g.k(this.f9706a, "META-INF/com/android/metadata");
        }
        return this.c;
    }

    public final int d() {
        return this.f9707b;
    }

    public x(String str, ArrayList arrayList) {
        this.f9706a = new File(str);
        this.c = arrayList;
    }
}
