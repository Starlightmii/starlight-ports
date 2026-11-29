package c2;

import android.os.Handler;
import android.os.Looper;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f2656b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AtomicBoolean f2657c = new AtomicBoolean(false);
    public static volatile b d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e2.b f2658a;

    public static d a() {
        androidx.activity.b bVar;
        e2.b bVar2 = c().f2658a;
        d dVar = (d) bVar2.f5549a.a();
        if (dVar == null) {
            dVar = new d(bVar2, bVar2.j);
        }
        dVar.f2665h = false;
        Handler handler = dVar.f2663f;
        if (handler != null && (bVar = dVar.f2664g) != null) {
            handler.removeCallbacks(bVar);
        }
        if (dVar.f2663f == null) {
            dVar.f2663f = new Handler(Looper.getMainLooper());
        }
        if (dVar.f2664g == null) {
            dVar.f2664g = new androidx.activity.b(6, dVar);
        }
        dVar.f2663f.postDelayed(dVar.f2664g, ((long) dVar.j) * 1000);
        dVar.f2661c = "cota";
        return dVar;
    }

    public static long b() throws k2.a {
        e2.b bVar = c().f2658a;
        g2.a aVar = bVar.f5556i;
        bVar.b("cota");
        bVar.j();
        try {
            if (bVar.a("cota")) {
                return aVar.c("cota").c().f7151e;
            }
        } catch (k2.a unused) {
            t2.b.a("CryptoCore", "getBizCertVersion No valid domain name set.");
        }
        aVar.a("cota");
        throw new k2.a("missing biz certificate.");
    }

    public static b c() {
        if (d == null) {
            synchronized (f2656b) {
                try {
                    if (d == null) {
                        d = new b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return d;
    }

    public static void d(d dVar) {
        e2.b bVar = c().f2658a;
        bVar.getClass();
        if (dVar.f2665h) {
            return;
        }
        dVar.f2663f.removeCallbacks(dVar.f2664g);
        dVar.a();
        bVar.f5549a.c(dVar);
    }

    public static boolean e(long j, byte[] bArr, byte[] bArr2) {
        e2.b bVar = c().f2658a;
        bVar.getClass();
        try {
            bVar.b("cota");
            bVar.j();
            PublicKey publicKeyC = bVar.c(j);
            if (publicKeyC == null) {
                throw new k2.a("missing biz certificate.");
            }
            Signature signature = Signature.getInstance(a0.c.g(3));
            signature.initVerify(publicKeyC);
            signature.update(bArr);
            return signature.verify(bArr2);
        } catch (InvalidKeyException | NoSuchAlgorithmException | SignatureException | k2.a e10) {
            throw new a(e10);
        }
    }
}
