package h2;

import android.util.Base64;
import com.coui.appcompat.progressbar.q;
import j2.d;
import j2.e;
import j2.f;
import j2.g;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.util.HashMap;
import java.util.concurrent.TimeoutException;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONException;
import org.json.JSONObject;
import r8.y;
import v1.h;

/* JADX INFO: loaded from: classes.dex */
public final class a implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6173a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e2.b f6174b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f6175c;
    public final q d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap f6176e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f6177f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f6178g;

    public a(e2.b bVar, HashMap map, q qVar, HashMap map2, int i7) {
        this.f6173a = i7;
        switch (i7) {
            case 1:
                this.f6177f = new Object();
                this.f6178g = new Object();
                this.f6174b = bVar;
                this.f6175c = map;
                this.d = qVar;
                this.f6176e = map2;
                break;
            default:
                this.f6177f = new Object();
                this.f6178g = new Object();
                this.f6174b = bVar;
                this.f6175c = map;
                this.d = qVar;
                this.f6176e = map2;
                break;
        }
    }

    @Override // j2.e
    public final String a(byte[] bArr, String str) throws c2.c {
        switch (this.f6173a) {
            case 0:
                try {
                    g gVarE = e(str);
                    if (!(gVarE instanceof i2.b)) {
                        gVarE = c(str);
                    }
                    SecretKeySpec secretKeySpec = ((i2.b) gVarE).f6354f;
                    d dVar = gVarE.f6454b;
                    dVar.getClass();
                    j2.c cVar = new j2.c();
                    cVar.f6443a = a0.c.e(dVar.f6448a);
                    cVar.f6445c = bArr;
                    cVar.f6444b = secretKeySpec;
                    String strC = b.c(h.b(cVar.a()));
                    if (!this.f6176e.containsKey("cota_encrypted_transmission")) {
                        synchronized (this.f6178g) {
                            try {
                                if (!this.f6176e.containsKey("cota_encrypted_transmission")) {
                                    String strEncodeToString = Base64.encodeToString((byte[]) ((i2.b) gVarE).f6355g.f8510a, 2);
                                    long j = gVarE.d;
                                    long j3 = ((i2.b) gVarE).f6356h;
                                    t2.b.a("EccDigitalEnvelopeFunction", "encrypt start packing digital envelopes, using server public key version " + j3);
                                    this.f6176e.put("cota_encrypted_transmission", new i2.a(strEncodeToString, j, j3, null, null));
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                            break;
                        }
                    }
                    return strC;
                } catch (InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | InvalidKeySpecException | k2.b | k2.c | k2.d | JSONException e10) {
                    throw new c2.c(e10);
                }
            default:
                try {
                    g gVarF = f(str);
                    if (!(gVarF instanceof o2.c)) {
                        d(str);
                        gVarF = null;
                    }
                    ((o2.c) gVarF).getClass();
                    throw null;
                } catch (InvalidKeyException | TimeoutException | k2.b | k2.c | k2.d | JSONException e11) {
                    throw new c2.c(e11);
                }
        }
    }

    @Override // j2.e
    public final byte[] b(String str, String str2) throws c2.c {
        switch (this.f6173a) {
            case 0:
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    byte[] bArrDecode = Base64.decode(jSONObject.getString("cipher"), 2);
                    byte[] bArrDecode2 = Base64.decode(jSONObject.getString("iv"), 2);
                    g gVarE = e(str2);
                    if (gVarE == null) {
                        throw new InvalidKeySpecException("The key is not generated or the key has expired in scene(cota_encrypted_transmission)");
                    }
                    SecretKeySpec secretKeySpec = ((i2.b) gVarE).f6354f;
                    d dVar = gVarE.f6454b;
                    dVar.getClass();
                    j2.c cVar = new j2.c();
                    cVar.f6443a = a0.c.e(dVar.f6448a);
                    cVar.f6445c = bArrDecode;
                    cVar.f6444b = secretKeySpec;
                    cVar.d = bArrDecode2;
                    return h.a(cVar.a());
                } catch (c2.c | InvalidKeySpecException | k2.b | k2.c | k2.d | JSONException e10) {
                    throw new c2.c(e10);
                }
            default:
                try {
                    g gVarF = f(str2);
                    if (!(gVarF instanceof o2.c)) {
                        throw new InvalidKeySpecException("The key is not generated scene(cota_encrypted_transmission)");
                    }
                    ((o2.c) gVarF).getClass();
                    throw null;
                } catch (InvalidKeySpecException | k2.d | JSONException e11) {
                    throw new c2.c(e11);
                }
        }
    }

    public i2.b c(String str) throws InvalidKeyException {
        f fVarD = this.f6174b.d("cota_encrypted_transmission");
        if (this.f6175c.get("cota_encrypted_transmission") != null) {
            throw new ClassCastException();
        }
        e2.b bVar = this.f6174b;
        PublicKey publicKey = null;
        long j = 0;
        if (!bVar.f5553f.contains(str)) {
            try {
                if (bVar.a(str)) {
                    m2.b bVarC = bVar.f5556i.c(str).c();
                    publicKey = bVarC.d.getPublicKey();
                    j = bVarC.f7151e;
                }
            } catch (k2.a unused) {
                t2.b.a("EciesDigitalEnvelopeUtil", "createAndSaveSceneData no valid domain name set");
            }
            if (publicKey == null) {
                t2.b.a("EciesDigitalEnvelopeUtil", "createAndSaveSceneData missing " + str + " online certificate");
            }
        }
        if (publicKey == null) {
            bVar.f5556i.a(str);
            if (publicKey == null) {
                t2.b.a("EciesDigitalEnvelopeUtil", "createAndSaveSceneData missing " + str + " hardcoded public key");
            }
        }
        if (publicKey == null) {
            throw new InvalidKeyException("Missing biz public key.");
        }
        if (!publicKey.getAlgorithm().equals("EC")) {
            throw new InvalidKeyException("Current scene only supports EC key, not " + publicKey.getAlgorithm() + ". Please specify the correct biz or biz public key.");
        }
        i2.b bVar2 = new i2.b();
        t2.c.b(fVarD, bVar2);
        r7.b bVar3 = new r7.b();
        bVar2.f6354f = b.b(publicKey, fVarD.f6450a.f6449b / 8, bVar3);
        bVar2.f6355g = bVar3;
        bVar2.f6356h = j;
        t2.b.a("EciesDigitalEnvelopeUtil", "createAndSaveSceneData negotiate a latest secret key");
        if (fVarD.d) {
            synchronized (b.f6179a) {
                try {
                    g gVarE = bVar.e(str);
                    if (gVarE == null || gVarE.a() || !(gVarE instanceof i2.b)) {
                        bVar.g(str, bVar2);
                        t2.b.a("EciesDigitalEnvelopeUtil", "createAndSaveSceneData adopt and save to cryptoCore");
                    } else {
                        bVar2 = (i2.b) gVarE;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        synchronized (this.f6177f) {
            try {
                g gVarI = ((y) this.d.f3684b).i(str);
                if (gVarI instanceof i2.b) {
                    bVar2 = (i2.b) gVarI;
                } else {
                    t2.b.a("EccDigitalEnvelopeFunction", "createAndSaveSceneData adopt and save to session");
                    ((y) this.d.f3684b).a(str, bVar2);
                    this.f6176e.remove("cota_encrypted_transmission");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return bVar2;
    }

    public o2.c d(String str) {
        o2.c cVar;
        synchronized (this.f6177f) {
            try {
                g gVarI = ((y) this.d.f3684b).i(str);
                if (!(gVarI instanceof o2.c)) {
                    e2.b bVar = this.f6174b;
                    if (this.f6175c.get("cota_encrypted_transmission") != null) {
                        throw new ClassCastException();
                    }
                    bVar.getClass();
                    throw new k2.c("DeviceId is null");
                }
                cVar = (o2.c) gVarI;
            } catch (Throwable th) {
                throw th;
            }
        }
        return cVar;
    }

    public g e(String str) {
        e2.b bVar = this.f6174b;
        f fVarD = bVar.d("cota_encrypted_transmission");
        q qVar = this.d;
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

    public g f(String str) {
        e2.b bVar = this.f6174b;
        f fVarD = bVar.d("cota_encrypted_transmission");
        q qVar = this.d;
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
