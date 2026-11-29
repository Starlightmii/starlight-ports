package androidx.recyclerview.widget;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class a2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2034b;
    public boolean c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f2035e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int[] f2036f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ StaggeredGridLayoutManager f2037g;

    public a2(StaggeredGridLayoutManager staggeredGridLayoutManager) {
        this.f2037g = staggeredGridLayoutManager;
        a();
    }

    public final void a() {
        this.f2033a = -1;
        this.f2034b = Integer.MIN_VALUE;
        this.c = false;
        this.d = false;
        this.f2035e = false;
        int[] iArr = this.f2036f;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
    }
}
