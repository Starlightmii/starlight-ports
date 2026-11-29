package l7;

import java.io.Serializable;
import java.security.InvalidAlgorithmParameterException;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
public final class p implements i7.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11387a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f11388b;
    public final int c;
    public final Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Serializable f11389e;

    public p(int i9, String str, String str2, String str3) {
        this.f11387a = 1;
        this.f11388b = str;
        this.d = str2;
        this.c = i9;
        this.f11389e = str3;
    }

    @Override // i7.a
    public byte[] a(int i9, byte[] bArr) throws InvalidAlgorithmParameterException {
        if (i9 > this.c) {
            throw new InvalidAlgorithmParameterException("tag size too big");
        }
        o oVar = (o) this.d;
        ((Mac) oVar.get()).update(bArr);
        return Arrays.copyOf(((Mac) oVar.get()).doFinal(), i9);
    }

    public String toString() {
        switch (this.f11387a) {
            case 1:
                StringBuilder sb2 = new StringBuilder("ProcessedInfo{ipcSessionId='");
                sb2.append(this.f11388b);
                sb2.append("', tackInfoId='");
                sb2.append((String) this.d);
                sb2.append("', code=");
                sb2.append(this.c);
                sb2.append(", message='");
                return androidx.view.e.p(sb2, (String) this.f11389e, "'}");
            default:
                return super.toString();
        }
    }

    public p(String str, SecretKeySpec secretKeySpec) throws NoSuchAlgorithmException, InvalidAlgorithmParameterException {
        byte b4 = 0;
        this.f11387a = 0;
        o oVar = new o(this);
        this.d = oVar;
        this.f11388b = str;
        this.f11389e = secretKeySpec;
        if (secretKeySpec.getEncoded().length >= 16) {
            switch (str.hashCode()) {
                case -1823053428:
                    if (!str.equals("HMACSHA1")) {
                        b4 = -1;
                    }
                    break;
                case 392315118:
                    b4 = !str.equals("HMACSHA256") ? (byte) -1 : (byte) 1;
                    break;
                case 392316170:
                    b4 = !str.equals("HMACSHA384") ? (byte) -1 : (byte) 2;
                    break;
                case 392317873:
                    b4 = !str.equals("HMACSHA512") ? (byte) -1 : (byte) 3;
                    break;
                default:
                    b4 = -1;
                    break;
            }
            switch (b4) {
                case 0:
                    this.c = 20;
                    break;
                case 1:
                    this.c = 32;
                    break;
                case 2:
                    this.c = 48;
                    break;
                case 3:
                    this.c = 64;
                    break;
                default:
                    throw new NoSuchAlgorithmException("unknown Hmac algorithm: ".concat(str));
            }
            oVar.get();
            return;
        }
        throw new InvalidAlgorithmParameterException("key size too small, need at least 16 bytes");
    }

    public p(String str, String str2) {
        this.f11387a = 1;
        this.c = 0;
        this.f11389e = "Success";
        this.f11388b = str;
        this.d = str2;
    }
}
