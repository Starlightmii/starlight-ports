package mg;

import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean[] f11633a = new boolean[256];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f11634b = new byte[256];
    public final byte[] c = new byte[18002];
    public final byte[] d = new byte[18002];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int[] f11635e = new int[256];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[][] f11636f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[][] f11637g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int[][] f11638h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int[] f11639i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int[] f11640j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final char[] f11641k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final char[][] f11642l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final byte[] f11643m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int[] f11644n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final byte[] f11645o;

    public a(int i9) {
        Class cls = Integer.TYPE;
        this.f11636f = (int[][]) Array.newInstance((Class<?>) cls, 6, 258);
        this.f11637g = (int[][]) Array.newInstance((Class<?>) cls, 6, 258);
        this.f11638h = (int[][]) Array.newInstance((Class<?>) cls, 6, 258);
        this.f11639i = new int[6];
        this.f11640j = new int[257];
        this.f11641k = new char[256];
        this.f11642l = (char[][]) Array.newInstance((Class<?>) Character.TYPE, 6, 258);
        this.f11643m = new byte[6];
        this.f11645o = new byte[i9 * 100000];
    }
}
