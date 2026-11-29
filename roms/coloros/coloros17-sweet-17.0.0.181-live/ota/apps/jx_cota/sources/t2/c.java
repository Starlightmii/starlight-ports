package t2;

import android.util.Base64;
import j2.f;
import j2.g;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;
import javax.crypto.SecretKey;
import org.json.JSONException;
import org.json.JSONObject;
import v1.h;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AtomicLong f9364a = new AtomicLong();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Pattern f9365b = Pattern.compile("([a-zA-Z0-9]([a-zA-Z0-9\\-]{0,61}[a-zA-Z0-9])?\\.)+[a-zA-Z]{2,6}");

    public static String a(String str, SecretKey secretKey) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        String string = jSONObject.getString("cipher");
        String string2 = jSONObject.getString("iv");
        byte[] bArrDecode = Base64.decode(string, 2);
        byte[] bArrDecode2 = Base64.decode(string2, 2);
        j2.c cVar = new j2.c();
        cVar.f6443a = 1;
        cVar.f6445c = bArrDecode;
        cVar.f6444b = secretKey;
        cVar.d = bArrDecode2;
        return new String(h.a(cVar.a()), StandardCharsets.UTF_8);
    }

    public static void b(f fVar, g gVar) {
        gVar.f6453a = "cota_encrypted_transmission";
        gVar.f6454b = fVar.f6450a;
        gVar.f6455c = ((long) fVar.f6452c) * 1000;
        long jCurrentTimeMillis = System.currentTimeMillis() + gVar.f6455c;
        if (fVar.d) {
            gVar.d = (com.heytap.mcssdk.constant.a.f5014q * jCurrentTimeMillis) + ((long) new SecureRandom().nextInt(10000));
        } else {
            gVar.d = f9364a.getAndIncrement();
        }
        gVar.f6456e = jCurrentTimeMillis;
    }
}
