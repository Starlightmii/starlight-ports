package com.oplus.systemui.plugins.r8;

import android.content.Context;
import android.content.pm.PackageManager;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Ri {
    public static final Mj a = new Mj();
    public static final Object b = new Object();
    public static C0730z8 c = null;

    public static C0730z8 a() {
        C0730z8 c0730z8 = new C0730z8(19);
        c = c0730z8;
        Mj mj = a;
        mj.getClass();
        if (AbstractFutureC0721z.g.j(mj, null, c0730z8)) {
            AbstractFutureC0721z.b(mj);
        }
        return c;
    }

    public static void b(Context context, boolean z) {
        Qi qiA;
        int i;
        if (z || c == null) {
            synchronized (b) {
                if (!z) {
                    try {
                        if (c != null) {
                            return;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                File file = new File(new File("/data/misc/profiles/ref/", context.getPackageName()), "primary.prof");
                long length = file.length();
                int i2 = 0;
                boolean z2 = file.exists() && length > 0;
                File file2 = new File(new File("/data/misc/profiles/cur/0/", context.getPackageName()), "primary.prof");
                long length2 = file2.length();
                boolean z3 = file2.exists() && length2 > 0;
                try {
                    long j = Pi.a(context.getApplicationContext().getPackageManager(), context).lastUpdateTime;
                    File file3 = new File(context.getFilesDir(), "profileInstalled");
                    if (file3.exists()) {
                        try {
                            qiA = Qi.a(file3);
                        } catch (IOException unused) {
                            a();
                            return;
                        }
                    } else {
                        qiA = null;
                    }
                    if (qiA != null && qiA.c == j && (i = qiA.b) != 2) {
                        i2 = i;
                    } else if (z2) {
                        i2 = 1;
                    } else if (z3) {
                        i2 = 2;
                    }
                    if (z && z3 && i2 != 1) {
                        i2 = 2;
                    }
                    if (qiA != null && qiA.b == 2 && i2 == 1 && length < qiA.d) {
                        i2 = 3;
                    }
                    Qi qi = new Qi(1, i2, j, length2);
                    if (qiA == null || !qiA.equals(qi)) {
                        try {
                            qi.b(file3);
                        } catch (IOException unused2) {
                        }
                    }
                    a();
                } catch (PackageManager.NameNotFoundException unused3) {
                    a();
                }
            }
        }
    }
}
