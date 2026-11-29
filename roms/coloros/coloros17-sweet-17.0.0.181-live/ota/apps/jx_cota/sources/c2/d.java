package c2;

import android.os.Handler;
import com.coui.appcompat.progressbar.q;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import k2.e;
import n.f;
import org.json.JSONException;
import r8.y;
import v1.h;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e2.b f2659a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f2661c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Handler f2663f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public androidx.activity.b f2664g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2665h;
    public final int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f2667k = new Object();
    public final q d = new q(9);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap f2662e = new HashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final HashMap f2666i = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f2660b = new HashMap();

    public d(e2.b bVar, int i7) {
        this.j = 60;
        this.f2659a = bVar;
        this.j = i7;
    }

    public final void a() {
        y yVar = (y) this.d.f3684b;
        synchronized (yVar.f8691b) {
            ((ConcurrentHashMap) yVar.f8692c).clear();
        }
        this.f2662e.clear();
        this.f2666i.clear();
        synchronized (this.f2667k) {
            this.f2660b.clear();
        }
    }

    public final String b(String str) throws c {
        e2.b bVar = this.f2659a;
        try {
            if (this.f2665h) {
                throw new e();
            }
            bVar.j();
            j2.e eVarD = d();
            String str2 = this.f2661c;
            bVar.b(str2);
            return new String(eVarD.b(str, str2), StandardCharsets.UTF_8);
        } catch (k2.a | k2.b | k2.d | e e10) {
            t2.b.b("Session", "decrypt error. " + e10);
            throw new c(e10);
        }
    }

    public final String c(String str) throws c {
        e2.b bVar = this.f2659a;
        try {
            if (this.f2665h) {
                throw new e();
            }
            bVar.j();
            j2.e eVarD = d();
            byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
            String str2 = this.f2661c;
            bVar.b(str2);
            return eVarD.a(bytes, str2);
        } catch (k2.a | k2.b | k2.d | e e10) {
            t2.b.b("Session", "encrypt error. " + e10);
            throw new c(e10);
        }
    }

    public final j2.e d() {
        String str;
        int i7 = this.f2659a.d("cota_encrypted_transmission").f6451b;
        synchronized (this.f2667k) {
            try {
                switch (f.c(i7)) {
                    case 0:
                        if (!this.f2660b.containsKey("rsa")) {
                            this.f2660b.put("rsa", new h2.c(this.f2659a, this.d, this.f2662e));
                        }
                        return (j2.e) this.f2660b.get("rsa");
                    case 1:
                        if (!this.f2660b.containsKey("ecc")) {
                            this.f2660b.put("ecc", new h2.a(this.f2659a, this.f2666i, this.d, this.f2662e, 0));
                        }
                        return (j2.e) this.f2660b.get("ecc");
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        if (!this.f2660b.containsKey("noise")) {
                            this.f2660b.put("noise", new h2.a(this.f2659a, this.f2666i, this.d, this.f2662e, 1));
                        }
                        return (j2.e) this.f2660b.get("noise");
                    default:
                        switch (i7) {
                            case 1:
                                str = "RSA";
                                break;
                            case 2:
                                str = "EC";
                                break;
                            case 3:
                                str = "NOISE_NN";
                                break;
                            case 4:
                                str = "NOISE_NK";
                                break;
                            case 5:
                                str = "NOISE_KK";
                                break;
                            case 6:
                                str = "NOISE_IK";
                                break;
                            case 7:
                                str = "NOISE_IX";
                                break;
                            default:
                                throw null;
                        }
                        throw new k2.b(str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final String e(String... strArr) throws c {
        List<String> listAsList = Arrays.asList(strArr);
        try {
            if (this.f2665h) {
                throw new e();
            }
            HashMap map = new HashMap();
            for (String str : listAsList) {
                j2.a aVar = (j2.a) this.f2662e.get(str);
                if (aVar == null) {
                    throw new NullPointerException("scene(" + str + ") not found in cryptoConfigs.");
                }
                map.put(str, aVar);
            }
            return h.p(map);
        } catch (NullPointerException | e | JSONException e10) {
            t2.b.b("Session", "getHeader error. " + e10);
            throw new c(e10);
        }
    }
}
