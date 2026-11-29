package f4;

import android.content.Context;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.internal.zzac;
import com.google.android.gms.common.internal.zzad;
import com.google.android.gms.common.zzt;
import com.google.android.gms.dynamite.DynamiteModule$LoadingException;

/* JADX INFO: loaded from: classes.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f8816a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g f8817b;
    public static volatile zzad c;
    public static final Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Context f8818e;

    static {
        new g(h.b("0\u0082\u0005È0\u0082\u0003° \u0003\u0002\u0001\u0002\u0002\u0014\u007f¢fú§p\u0085xb±"), 0);
        new g(h.b("0\u0082\u0006\u00040\u0082\u0003ì \u0003\u0002\u0001\u0002\u0002\u0014QÕÛ\u0004÷XçB\u0086<"), 1);
        new g(h.b("0\u0082\u0005È0\u0082\u0003° \u0003\u0002\u0001\u0002\u0002\u0014\u0010\u008ae\bsù/\u008eQí"), 2);
        new g(h.b("0\u0082\u0006\u00040\u0082\u0003ì \u0003\u0002\u0001\u0002\u0002\u0014\u0003£²\u00ad×árÊkì"), 3);
        f8816a = new g(h.b("0\u0082\u0004C0\u0082\u0003+ \u0003\u0002\u0001\u0002\u0002\t\u0000Âà\u0087FdJ0\u008d0"), 4);
        f8817b = new g(h.b("0\u0082\u0004¨0\u0082\u0003\u0090 \u0003\u0002\u0001\u0002\u0002\t\u0000Õ\u0085¸l}ÓNõ0"), 5);
        d = new Object();
    }

    public static void a() {
        if (c != null) {
            return;
        }
        i4.l.d(f8818e);
        synchronized (d) {
            try {
                if (c == null) {
                    try {
                        c = zzac.zzb((IBinder) u4.b.a(f8818e, u4.b.f13257b).f13266a.getClassLoader().loadClass("com.google.android.gms.common.GoogleCertificatesImpl").newInstance());
                    } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e3) {
                        throw new DynamiteModule$LoadingException("Failed to instantiate module class: ".concat("com.google.android.gms.common.GoogleCertificatesImpl"), e3, null);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static n b(String str, i iVar, boolean z10, boolean z11) {
        try {
            a();
            i4.l.d(f8818e);
            try {
                return c.zze(new zzt(str, iVar, z10, z11), new com.google.android.gms.dynamic.a(f8818e.getPackageManager())) ? n.d : new m(new j(z10, str, iVar));
            } catch (RemoteException e3) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e3);
                return n.c("module call", e3);
            }
        } catch (DynamiteModule$LoadingException e10) {
            Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e10);
            return n.c("module init: ".concat(String.valueOf(e10.getMessage())), e10);
        }
    }
}
