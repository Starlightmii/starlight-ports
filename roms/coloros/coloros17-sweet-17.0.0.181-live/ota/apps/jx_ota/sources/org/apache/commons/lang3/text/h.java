package org.apache.commons.lang3.text;

/* JADX INFO: loaded from: classes2.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f12386a = new e(',');

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e f12387b = new e('\t');
    public static final f c = new f(" \t\n\r\f".toCharArray());
    public static final g d = new g(1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final e f12388e = new e('\"');

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final g f12389f;

    static {
        new f("'\"".toCharArray());
        f12389f = new g(0);
    }

    public abstract int a(int i9, char[] cArr);
}
