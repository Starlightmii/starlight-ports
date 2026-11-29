package y;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import com.allawn.cryptography.entity.ExceptionCode;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final io.protostuff.b f13630a = new io.protostuff.b(16);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ThreadPoolExecutor f13631b;
    public static final Object c;
    public static final k.j d;

    static {
        j jVar = new j();
        jVar.f13636a = "fonts-androidx";
        jVar.f13637b = 10;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, ExceptionCode.ACCESS_ID_INCONSISTENT_ERROR, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), jVar);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        f13631b = threadPoolExecutor;
        c = new Object();
        d = new k.j();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0020 A[EDGE_INSN: B:10:0x0020->B:24:0x003d BREAK  A[LOOP:0: B:17:0x002d->B:23:0x003a]] */
    public static f a(String str, Context context, com.oplus.ota.enterprise.download.b bVar, int i9) {
        io.protostuff.b bVar2 = f13630a;
        Typeface typeface = (Typeface) bVar2.b(str);
        if (typeface != null) {
            return new f(typeface);
        }
        try {
            androidx.appcompat.app.i iVarA = c.a(context, bVar);
            int i10 = 1;
            h[] hVarArr = (h[]) iVarA.f477b;
            int i11 = iVarA.f476a;
            if (i11 != 0) {
                if (i11 != 1) {
                    i10 = -3;
                    break;
                }
                i10 = -2;
            } else if (hVarArr != null && hVarArr.length != 0) {
                i10 = 0;
                for (h hVar : hVarArr) {
                    int i12 = hVar.f13634e;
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
            Typeface typefaceA = u.g.a(context, hVarArr, i9);
            if (typefaceA == null) {
                return new f(-3);
            }
            bVar2.d(str, typefaceA);
            return new f(typefaceA);
        } catch (PackageManager.NameNotFoundException unused) {
            return new f(-1);
        }
    }
}
