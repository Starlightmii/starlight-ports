package io.protostuff.runtime;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes2.dex */
public abstract class s4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Unsafe f10180a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b4 f10181b;
    public static final d4 c;
    public static final f4 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final h4 f10182e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final j4 f10183f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final l4 f10184g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final n4 f10185h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final p4 f10186i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final r4 f10187j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final i3 f10188k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final k3 f10189l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final m3 f10190m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final o3 f10191n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final q3 f10192o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final s3 f10193p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final u3 f10194q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final w3 f10195r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final y3 f10196s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final a4 f10197t;

    static {
        Unsafe unsafe;
        try {
            Field declaredField = Unsafe.class.getDeclaredField("theUnsafe");
            declaredField.setAccessible(true);
            unsafe = (Unsafe) declaredField.get(null);
        } catch (Exception unused) {
            unsafe = Unsafe.getUnsafe();
        }
        f10180a = unsafe;
        f10181b = new b4();
        c = new d4();
        d = new f4();
        f10182e = new h4();
        f10183f = new j4();
        f10184g = new l4();
        f10185h = new n4();
        f10186i = new p4();
        f10187j = new r4();
        f10188k = new i3();
        f10189l = new k3();
        f10190m = new m3();
        f10191n = new o3();
        f10192o = new q3();
        f10193p = new s3();
        f10194q = new u3();
        f10195r = new w3();
        f10196s = new y3();
        f10197t = new a4();
    }
}
