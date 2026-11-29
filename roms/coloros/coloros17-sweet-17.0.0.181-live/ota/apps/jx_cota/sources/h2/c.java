package h2;

import android.util.Base64;
import com.coui.appcompat.progressbar.q;
import i2.d;
import j2.e;
import j2.f;
import j2.g;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.util.HashMap;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import org.json.JSONException;
import org.json.JSONObject;
import r8.y;
import v1.h;

/* JADX INFO: loaded from: classes.dex */
public final class c implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e2.b f6181a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q f6182b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f6183c;
    public final Object d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f6184e = new Object();

    public c(e2.b bVar, q qVar, HashMap map) {
        this.f6181a = bVar;
        this.f6182b = qVar;
        this.f6183c = map;
    }

    @Override // j2.e
    public final String a(byte[] bArr, String str) throws c2.c {
        try {
            g gVarE = e(str);
            if (!(gVarE instanceof d)) {
                gVarE = c(str);
            }
            if (!this.f6183c.containsKey("cota_encrypted_transmission")) {
                synchronized (this.f6184e) {
                    try {
                        if (!this.f6183c.containsKey("cota_encrypted_transmission")) {
                            i2.c cVarD = d(str, (d) gVarE);
                            t2.b.a("RsaDigitalEnvelopeFunction", "encrypt start packing digital envelopes, using server public key version " + cVarD.f6359c);
                            this.f6183c.put("cota_encrypted_transmission", cVarD);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            SecretKey secretKey = ((d) gVarE).f6360f;
            j2.d dVar = gVarE.f6454b;
            dVar.getClass();
            j2.c cVar = new j2.c();
            cVar.f6443a = a0.c.e(dVar.f6448a);
            cVar.f6445c = bArr;
            cVar.f6444b = secretKey;
            return b.c(h.b(cVar.a()));
        } catch (InvalidKeyException | NoSuchAlgorithmException | InvalidKeySpecException | k2.b | k2.c | k2.d | JSONException e10) {
            throw new c2.c(e10);
        }
    }

    @Override // j2.e
    public final byte[] b(String str, String str2) throws c2.c {
        try {
            JSONObject jSONObject = new JSONObject(str);
            byte[] bArrDecode = Base64.decode(jSONObject.getString("cipher"), 2);
            byte[] bArrDecode2 = Base64.decode(jSONObject.getString("iv"), 2);
            g gVarE = e(str2);
            if (gVarE == null) {
                throw new InvalidKeySpecException("The key is not generated or the key has expired in scene(cota_encrypted_transmission)");
            }
            SecretKey secretKey = ((d) gVarE).f6360f;
            j2.d dVar = gVarE.f6454b;
            dVar.getClass();
            j2.c cVar = new j2.c();
            cVar.f6443a = a0.c.e(dVar.f6448a);
            cVar.f6445c = bArrDecode;
            cVar.f6444b = secretKey;
            cVar.d = bArrDecode2;
            return h.a(cVar.a());
        } catch (c2.c | InvalidKeySpecException | k2.b | k2.c | k2.d | JSONException e10) {
            throw new c2.c(e10);
        }
    }

    public final d c(String str) throws NoSuchAlgorithmException {
        f fVarD = this.f6181a.d("cota_encrypted_transmission");
        e2.b bVar = this.f6181a;
        d dVar = new d();
        t2.c.b(fVarD, dVar);
        j2.d dVar2 = fVarD.f6450a;
        dVar2.getClass();
        int i7 = dVar2.f6449b;
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
        keyGenerator.init(i7);
        dVar.f6360f = keyGenerator.generateKey();
        t2.b.a("RsaDigitalEnvelopeUtil", "createAndSaveSceneData generate a latest secret key.");
        if (fVarD.d) {
            synchronized (b.f6180b) {
                try {
                    g gVarE = bVar.e(str);
                    if (gVarE == null || gVarE.a() || !(gVarE instanceof d)) {
                        t2.b.a("RsaDigitalEnvelopeUtil", "createAndSaveSceneData adopt and save to cryptoCore");
                        bVar.g(str, dVar);
                    } else {
                        dVar = (d) gVarE;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        synchronized (this.d) {
            try {
                g gVarI = ((y) this.f6182b.f3684b).i(str);
                if (gVarI instanceof d) {
                    dVar = (d) gVarI;
                } else {
                    t2.b.a("RsaDigitalEnvelopeFunction", "createAndSaveSceneData adopt and save to session");
                    ((y) this.f6182b.f3684b).a(str, dVar);
                    this.f6183c.remove("cota_encrypted_transmission");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return dVar;
    }

    public final i2.c d(String str, d dVar) throws c2.c, InvalidKeyException {
        e2.b bVar = this.f6181a;
        boolean zContains = bVar.f5553f.contains(str);
        g2.a aVar = bVar.f5556i;
        PublicKey publicKey = null;
        long j = 0;
        if (!zContains) {
            try {
                if (bVar.a(str)) {
                    m2.b bVarC = aVar.c(str).c();
                    publicKey = bVarC.d.getPublicKey();
                    j = bVarC.f7151e;
                }
            } catch (k2.a unused) {
                t2.b.a("RsaDigitalEnvelopeFunction", "createRsaCryptoConfig No valid domain name set.");
            }
            if (publicKey == null) {
                t2.b.a("RsaDigitalEnvelopeFunction", "createRsaCryptoConfig missing " + str + " online certificate.");
            }
        }
        long j3 = j;
        if (publicKey == null) {
            aVar.a(str);
            if (publicKey == null) {
                t2.b.a("RsaDigitalEnvelopeFunction", "createRsaCryptoConfig missing " + str + " hardcoded public key.");
            }
        }
        if (publicKey == null) {
            throw new InvalidKeyException("Missing biz public key.");
        }
        if (publicKey.getAlgorithm().equals("RSA")) {
            return new i2.c(Base64.encodeToString(b.a(dVar.f6360f, publicKey), 2), dVar.d, j3);
        }
        throw new InvalidKeyException("Current scene only supports rsa key, not " + publicKey.getAlgorithm() + ". Please specify the correct biz or biz public Key.");
    }

    public final g e(String str) {
        e2.b bVar = this.f6181a;
        f fVarD = bVar.d("cota_encrypted_transmission");
        q qVar = this.f6182b;
        g gVarI = ((y) qVar.f3684b).i(str);
        if (gVarI != null || !fVarD.d) {
            return gVarI;
        }
        g gVarE = bVar.e(str);
        if (gVarE == null || gVarE.a()) {
            return null;
        }
        ((y) qVar.f3684b).a(str, gVarE);
        return gVarE;
    }
}
