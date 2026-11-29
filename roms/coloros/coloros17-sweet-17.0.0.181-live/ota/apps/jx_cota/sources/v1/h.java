package v1;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import com.oplus.cota.R;
import com.oplus.cota.main.activity.GuideActivity;
import com.oplus.os.OplusBuild;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.IvParameterSpec;
import o1.p;
import org.json.JSONException;
import org.json.JSONObject;
import r8.g0;
import r8.t;
import r8.y;
import x1.b0;

/* JADX INFO: loaded from: classes.dex */
public abstract class h {
    public static byte[] a(j2.c cVar) throws c2.c {
        SecretKey secretKey = (SecretKey) cVar.f6444b;
        byte[] bArr = (byte[]) cVar.f6445c;
        try {
            if (bArr == null) {
                throw new k2.c("iv is null");
            }
            if (!(secretKey instanceof SecretKey)) {
                throw new InvalidKeyException("Only supports 'SecretKey' type, not '" + secretKey.getClass().getName() + "'. Please reset a SecretKey.");
            }
            SecretKey secretKey2 = secretKey;
            int i7 = cVar.f6443a;
            if (i7 == 0) {
                i7 = 2;
            }
            Cipher cipher = Cipher.getInstance(a0.c.b(i7));
            int iC = n.f.c(i7);
            if (iC != 0) {
                if (iC != 1 && iC != 2) {
                    throw new k2.b(a0.c.b(i7));
                }
                cipher.init(2, secretKey2, new IvParameterSpec(bArr));
            } else {
                cipher.init(2, secretKey2, new GCMParameterSpec(128, bArr));
                byte[] bArr2 = (byte[]) cVar.d;
                if (bArr2 != null) {
                    cipher.updateAAD(bArr2);
                }
            }
            return cipher.doFinal((byte[]) cVar.f6446e);
        } catch (InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException | k2.b | k2.c e10) {
            throw new c2.c(e10);
        }
    }

    public static y b(j2.c cVar) throws c2.c {
        byte[] bArr;
        SecretKey secretKey = (SecretKey) cVar.f6444b;
        try {
            if (!(secretKey instanceof SecretKey)) {
                throw new InvalidKeyException("Only supports 'SecretKey' type, not '" + secretKey.getClass().getName() + "'. Please reset a SecretKey.");
            }
            SecretKey secretKey2 = secretKey;
            int i7 = cVar.f6443a;
            if (i7 == 0) {
                i7 = 2;
            }
            Cipher cipher = Cipher.getInstance(a0.c.b(i7));
            byte[] bArr2 = (byte[]) cVar.f6445c;
            if (bArr2 != null) {
                int iC = n.f.c(i7);
                if (iC != 0) {
                    if (iC != 1 && iC != 2) {
                        throw new k2.b(a0.c.b(i7));
                    }
                    cipher.init(1, secretKey2, new IvParameterSpec(bArr2));
                } else {
                    cipher.init(1, secretKey2, new GCMParameterSpec(128, bArr2));
                }
            } else {
                cipher.init(1, secretKey2);
            }
            if (i7 == 1 && (bArr = (byte[]) cVar.d) != null) {
                cipher.updateAAD(bArr);
            }
            return new y(cipher.doFinal((byte[]) cVar.f6446e), cipher.getIV());
        } catch (InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException | k2.b | k2.c e10) {
            throw new c2.c(e10);
        }
    }

    public static String c(Context context) {
        Object objA;
        Object obj = null;
        if (context == null) {
            pa.d.q("TransitionUtils", "getBootRegPage, param error, return");
            return null;
        }
        try {
            objA = h9.a.a(context.getContentResolver(), "bootreg_page");
        } catch (Throwable th) {
            objA = ra.i.a(th);
        }
        Throwable thA = w9.h.a(objA);
        if (thA == null) {
            obj = objA;
        } else {
            okio.a.p("getBootRegPage, got an exception: ", thA.getMessage(), "TransitionUtils");
        }
        String str = (String) obj;
        pa.d.b("TransitionUtils", "getBootRegPage, value: " + str);
        return str;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0036  */
    public static String d() {
        byte b10;
        try {
            String str = Build.BRAND;
            int iHashCode = str.hashCode();
            if (iHashCode != -934971466) {
                if (iHashCode != 2432928) {
                    if (iHashCode == 343319808 && str.equals("OnePlus")) {
                        b10 = 1;
                    } else {
                        b10 = -1;
                    }
                } else if (str.equals("OPPO")) {
                    b10 = 0;
                } else {
                    b10 = -1;
                }
            } else if (str.equals("realme")) {
                b10 = 2;
            } else {
                b10 = -1;
            }
            if (b10 == 0) {
                return "0";
            }
            if (b10 != 1) {
                return b10 != 2 ? "" : "2";
            }
            return "1";
        } catch (Exception e10) {
            g0.d("QueryHeaderUtil", "getBrandTypes " + e10.getMessage());
            return "";
        }
    }

    public static String e(Context context) {
        boolean z10;
        StringBuilder sb = new StringBuilder();
        boolean z11 = true;
        if (t.b().f8638e) {
            sb.append(1);
        } else {
            if (b0.v(context.getContentResolver(), "com.oplus.cota.query_cota")) {
                sb.append(0);
                z10 = true;
            } else {
                z10 = false;
            }
            if (b0.v(context.getContentResolver(), "com.oplus.cota.query_enterprise")) {
                if (z10) {
                    sb.append(",");
                }
                sb.append(1);
            } else {
                z11 = z10;
            }
            if (!r8.a.i0()) {
                if (r8.a.i0() ? false : b0.v(context.getContentResolver(), "com.oplus.cota.query_pac")) {
                    if (z11) {
                        sb.append(",");
                    }
                    sb.append(2);
                }
            }
        }
        return sb.toString();
    }

    public static String f(Context context) {
        Exception e10;
        String strI;
        MessageDigest messageDigest;
        try {
            strI = r8.a.I(context);
            try {
                if (TextUtils.isEmpty(strI) || (messageDigest = MessageDigest.getInstance("SHA-256")) == null) {
                    return "";
                }
                messageDigest.update(strI.getBytes(StandardCharsets.UTF_8));
                return Base64.encodeToString(messageDigest.digest(), 0).trim();
            } catch (Exception e11) {
                e10 = e11;
                z2.i.a(e10, new StringBuilder("getGUID Exception:"), "QueryHeaderUtil");
                return strI;
            }
        } catch (Exception e12) {
            e10 = e12;
            strI = "";
        }
    }

    public static String g(Context context) {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(context.getString(R.string.OS_prefix));
        String str2 = "beta";
        String str3 = OplusBuild.VERSION.RELEASE;
        if (str3 != null) {
            try {
                String lowerCase = str3.toLowerCase(Locale.US);
                if (lowerCase.endsWith("alpha")) {
                    str2 = "alpha";
                } else if (!lowerCase.endsWith("beta")) {
                    str2 = "";
                }
                str = lowerCase.split("_")[0].substring(1) + str2;
            } catch (Exception unused) {
                g0.b("QueryHeaderUtil", "get ro.build.version.oplusrom error!");
                str = "V1.0.0";
            }
        } else {
            str = "V1.0.0";
        }
        sb.append(str);
        return sb.toString();
    }

    public static String h(int i7) {
        switch (i7) {
            case 1:
                return "error";
            case 2:
                return "int";
            case 3:
                return "float";
            case 4:
                return "string";
            case 5:
                return "iso8601";
            case 6:
                return "true";
            case 7:
                return "false";
            case 8:
                return "null";
            case 9:
                return "new";
            case 10:
                return "(";
            case 11:
                return ")";
            case 12:
                return "{";
            case 13:
                return "}";
            case 14:
                return "[";
            case 15:
                return "]";
            case 16:
                return ",";
            case 17:
                return ":";
            case 18:
                return "ident";
            case 19:
                return "fieldName";
            case 20:
                return "EOF";
            case 21:
                return "Set";
            case 22:
                return "TreeSet";
            case 23:
                return "undefined";
            case 24:
                return ";";
            case 25:
                return ".";
            case 26:
                return "hex";
            default:
                return "Unknown";
        }
    }

    public static k1.a i(p1.c cVar, com.airbnb.lottie.j jVar) {
        return new k1.a(p.a(cVar, jVar, 1.0f, o1.f.f7486b, false), 0);
    }

    public static k1.b j(p1.b bVar, com.airbnb.lottie.j jVar, boolean z10) {
        return new k1.b(p.a(bVar, jVar, z10 ? q1.g.c() : 1.0f, o1.f.f7487c, false), 0);
    }

    public static k1.a k(p1.c cVar, com.airbnb.lottie.j jVar, int i7) {
        kotlinx.coroutines.scheduling.i iVar = new kotlinx.coroutines.scheduling.i();
        iVar.f6807a = i7;
        ArrayList arrayListA = p.a(cVar, jVar, 1.0f, iVar, false);
        for (int i10 = 0; i10 < arrayListA.size(); i10++) {
            r1.a aVar = (r1.a) arrayListA.get(i10);
            l1.c cVar2 = (l1.c) aVar.f8478b;
            l1.c cVar3 = (l1.c) aVar.f8479c;
            if (cVar2 != null && cVar3 != null) {
                float[] fArr = cVar2.f6880a;
                int length = fArr.length;
                float[] fArr2 = cVar3.f6880a;
                if (length != fArr2.length) {
                    int length2 = fArr.length + fArr2.length;
                    float[] fArr3 = new float[length2];
                    System.arraycopy(fArr, 0, fArr3, 0, fArr.length);
                    System.arraycopy(fArr2, 0, fArr3, fArr.length, fArr2.length);
                    Arrays.sort(fArr3);
                    float f2 = Float.NaN;
                    int i11 = 0;
                    for (int i12 = 0; i12 < length2; i12++) {
                        float f10 = fArr3[i12];
                        if (f10 != f2) {
                            fArr3[i11] = f10;
                            i11++;
                            f2 = fArr3[i12];
                        }
                    }
                    float[] fArrCopyOfRange = Arrays.copyOfRange(fArr3, 0, i11);
                    aVar = new r1.a(cVar2.b(fArrCopyOfRange), cVar3.b(fArrCopyOfRange));
                }
            }
            arrayListA.set(i10, aVar);
        }
        return new k1.a(arrayListA, 1);
    }

    public static k1.a l(p1.c cVar, com.airbnb.lottie.j jVar) {
        return new k1.a(p.a(cVar, jVar, 1.0f, o1.f.d, false), 2);
    }

    public static k1.a m(p1.c cVar, com.airbnb.lottie.j jVar) {
        return new k1.a(p.a(cVar, jVar, q1.g.c(), o1.f.f7489f, true), 3);
    }

    public static aa.k n(aa.k kVar, aa.k kVar2) {
        ka.i.e(kVar2, "context");
        return kVar2 == aa.l.f198a ? kVar : (aa.k) kVar2.j(kVar, aa.c.f191c);
    }

    public static final void o(GuideActivity guideActivity, String str) {
        Object objA;
        pa.d.b("TransitionUtils", "setBootRegPage, page: " + str);
        if (guideActivity == null || str == null || sa.m.E(str)) {
            pa.d.q("TransitionUtils", "setBootRegPage, param error, return");
            return;
        }
        try {
            objA = Boolean.valueOf(h9.a.c(guideActivity.getContentResolver(), "bootreg_page", str));
        } catch (Throwable th) {
            objA = ra.i.a(th);
        }
        Throwable thA = w9.h.a(objA);
        if (thA != null) {
            okio.a.p("setBootRegPage, got an exception: ", thA.getMessage(), "TransitionUtils");
        }
    }

    public static String p(HashMap map) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        for (String str : map.keySet()) {
            j2.a aVar = (j2.a) map.get(str);
            if (aVar == null) {
                throw new NullPointerException(a0.c.o("scene(", str, ") not found in cryptoConfigs."));
            }
            jSONObject.put(str, aVar.a());
        }
        return jSONObject.toString();
    }
}
