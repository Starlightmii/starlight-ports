package androidx.recyclerview.widget;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class w1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2084a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2085b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f2086c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f2087e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int[] f2088f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ StaggeredGridLayoutManager f2089g;

    public w1(StaggeredGridLayoutManager staggeredGridLayoutManager) {
        this.f2089g = staggeredGridLayoutManager;
        a();
    }

    public final void a() {
        this.f2084a = -1;
        this.f2085b = Integer.MIN_VALUE;
        this.f2086c = false;
        this.d = false;
        this.f2087e = false;
        int[] iArr = this.f2088f;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
    }
}
