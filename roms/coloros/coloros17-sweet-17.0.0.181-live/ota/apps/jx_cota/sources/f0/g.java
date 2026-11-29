package f0;

import a0.k;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import l.l;
import r8.m0;

/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l.f f5650a = new l.f(16);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ThreadPoolExecutor f5651b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f5652c;
    public static final l d;

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 10000, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new j(0));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        f5651b = threadPoolExecutor;
        f5652c = new Object();
        d = new l();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0020 A[EDGE_INSN: B:10:0x0020->B:24:0x003d BREAK  A[LOOP:0: B:17:0x002d->B:23:0x003a]] */
    public static f a(String str, Context context, c cVar, int i7) {
        l.f fVar = f5650a;
        Typeface typeface = (Typeface) fVar.a(str);
        if (typeface != null) {
            return new f(typeface);
        }
        try {
            m0 m0VarA = b.a(context, cVar);
            int i10 = 1;
            h[] hVarArr = (h[]) m0VarA.f8581b;
            int i11 = m0VarA.f8580a;
            if (i11 != 0) {
                if (i11 != 1) {
                    i10 = -3;
                    break;
                }
                i10 = -2;
            } else if (hVarArr != null && hVarArr.length != 0) {
                i10 = 0;
                for (h hVar : hVarArr) {
                    int i12 = hVar.f5656e;
                    if (i12 != 0) {
                        if (i12 >= 0) {
                            i10 = i12;
                            break;
                        }
                        i10 = -3;
                        break;
                    }
                }
            }
            if (i10 != 0) {
                return new f(i10);
            }
            Typeface typefaceA = k.a(context, hVarArr, i7);
            if (typefaceA == null) {
                return new f(-3);
            }
            fVar.b(str, typefaceA);
            return new f(typefaceA);
        } catch (PackageManager.NameNotFoundException unused) {
            return new f(-1);
        }
    }
}
