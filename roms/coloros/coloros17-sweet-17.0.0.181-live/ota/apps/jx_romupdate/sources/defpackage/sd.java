package defpackage;

import android.os.Handler;
import java.lang.invoke.VarHandle;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import org.apache.commons.compress.archivers.tar.TarArchiveEntry;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class sd {
    public u1 a;
    public g0 b;
    public HashMap c;
    public Handler d;
    public ic e;
    public boolean f;
    public int g;

    public final void a() {
        n2 n2Var = (n2) this.b.b;
        synchronized (n2Var.a) {
            ((ConcurrentHashMap) n2Var.b).clear();
        }
        this.c.clear();
    }

    public final String b(String str) throws y5 {
        try {
            if (this.f) {
                throw new td();
            }
            n2 n2VarL = g8.L(str);
            String str2 = (String) n2VarL.a;
            String str3 = (String) n2VarL.b;
            bd bdVarF = f();
            String str4 = bdVarF.d;
            String str5 = bdVarF.b;
            if ("AES".equals(str5)) {
                return yb.h(str2, str4, str3);
            }
            throw new k8(str5);
        } catch (cd | InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException | k8 | JSONException | td e) {
            throw new y5(e);
        }
    }

    public final String c(String str) throws y5 {
        try {
            if (this.f) {
                throw new td();
            }
            ad adVarE = e();
            bd bdVarF = f();
            String str2 = bdVarF.d;
            String strJ = yb.j();
            String str3 = bdVarF.b;
            if (!"AES".equals(str3)) {
                throw new k8(str3);
            }
            String strM = g8.M(yb.i(str, str2, strJ), strJ);
            this.c.put("TEST_SCENE_1", new w5(dd.b(bdVarF.d, adVarE.a), bdVarF.e, adVarE.b));
            return strM;
        } catch (cd | InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | InvalidKeySpecException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException | k8 | JSONException | td e) {
            throw new y5(e);
        }
    }

    public final String d(String... strArr) throws y5 {
        List<String> listAsList = Arrays.asList(strArr);
        try {
            if (this.f) {
                throw new td();
            }
            HashMap map = new HashMap();
            for (String str : listAsList) {
                w5 w5Var = (w5) this.c.get(str);
                if (w5Var == null) {
                    throw new NullPointerException("scene(" + str + ") not found in cryptoConfigs.");
                }
                map.put(str, w5Var);
            }
            return yb.u(map);
        } catch (NullPointerException | JSONException | td e) {
            throw new y5(e);
        }
    }

    public final ad e() {
        return this.a.b();
    }

    public final bd f() throws cd {
        bd bdVarA;
        this.a.b();
        u1 u1Var = this.a;
        synchronized (u1Var.c) {
            u1Var.b();
            n2 n2Var = (n2) ((n2) u1Var.e).a;
            synchronized (n2Var.a) {
                bdVarA = (bd) ((ConcurrentHashMap) n2Var.b).get("TEST_SCENE_1");
            }
            if (bdVarA == null || System.currentTimeMillis() > bdVarA.f) {
                ad adVar = (ad) ((HashMap) u1Var.d).get("TEST_SCENE_1");
                if (adVar == null) {
                    throw new cd();
                }
                bdVarA = dd.a(adVar);
                n2 n2Var2 = (n2) u1Var.e;
                n2 n2Var3 = (n2) n2Var2.a;
                synchronized (n2Var3.a) {
                    ((ConcurrentHashMap) n2Var3.b).put(bdVarA.a, bdVarA);
                }
                Handler handler = (Handler) n2Var2.b;
                x5 x5Var = new x5();
                x5Var.a = n2Var2;
                x5Var.b = bdVarA;
                VarHandle.storeStoreFence();
                handler.postDelayed(x5Var, bdVarA.c * TarArchiveEntry.MILLIS_PER_SECOND);
            }
        }
        return bdVarA;
    }
}
