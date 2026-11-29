package com.google.gson.internal.sql;

import com.google.gson.m;
import java.sql.Date;
import java.sql.Timestamp;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f7091a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f7092b;
    public static final a c;
    public static final m d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final m f7093e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final m f7094f;

    static {
        boolean z10;
        try {
            Class.forName("java.sql.Date");
            z10 = true;
        } catch (ClassNotFoundException unused) {
            z10 = false;
        }
        f7091a = z10;
        if (z10) {
            f7092b = new a(0, Date.class);
            c = new a(1, Timestamp.class);
            d = SqlDateTypeAdapter.f7085b;
            f7093e = SqlTimeTypeAdapter.f7087b;
            f7094f = SqlTimestampTypeAdapter.f7089b;
            return;
        }
        f7092b = null;
        c = null;
        d = null;
        f7093e = null;
        f7094f = null;
    }
}
