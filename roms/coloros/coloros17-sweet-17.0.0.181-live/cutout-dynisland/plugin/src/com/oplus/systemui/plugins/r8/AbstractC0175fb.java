package com.oplus.systemui.plugins.r8;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.fb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0175fb {
    public static final Kf a = new Kf(16);
    public static final ThreadPoolExecutor b;
    public static final Object c;
    public static final Xl d;

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 10000, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new Ij(0));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        b = threadPoolExecutor;
        c = new Object();
        d = new Xl(0);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0020 A[EDGE_INSN: B:10:0x0020->B:24:0x003d BREAK  A[LOOP:0: B:17:0x002d->B:23:0x003a]] */
    public static C0147eb a(String str, Context context, N6 n6, int i) {
        Kf kf = a;
        Typeface typeface = (Typeface) kf.a(str);
        if (typeface != null) {
            return new C0147eb(typeface);
        }
        try {
            C0108d c0108dS = AbstractC0423o8.s(context, n6);
            int i2 = 1;
            C0342lb[] c0342lbArr = (C0342lb[]) c0108dS.c;
            int i3 = c0108dS.b;
            if (i3 != 0) {
                if (i3 != 1) {
                    i2 = -3;
                    break;
                }
                i2 = -2;
            } else if (c0342lbArr != null && c0342lbArr.length != 0) {
                i2 = 0;
                for (C0342lb c0342lb : c0342lbArr) {
                    int i4 = c0342lb.e;
                    if (i4 != 0) {
                        if (i4 >= 0) {
                            i2 = i4;
                            break;
                        }
                        i2 = -3;
                        break;
                    }
                }
            }
            if (i2 != 0) {
                return new C0147eb(i2);
            }
            Typeface typefaceA = Ho.a(context, c0342lbArr, i);
            if (typefaceA == null) {
                return new C0147eb(-3);
            }
            kf.b(str, typefaceA);
            return new C0147eb(typefaceA);
        } catch (PackageManager.NameNotFoundException unused) {
            return new C0147eb(-1);
        }
    }
}
