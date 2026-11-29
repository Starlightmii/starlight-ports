package ve;

import android.text.TextUtils;
import android.util.Base64;
import c2.e;
import com.accountservice.v;
import com.allawn.cryptography.util.KeyUtil;
import com.platform.account.net.utils.d;
import com.platform.usercenter.network.header.HeaderConstant;
import com.platform.usercenter.network.header.UCHeaderHelperV1;
import com.platform.usercenter.network.header.UCHeaderHelperV2;
import com.platform.usercenter.network.interceptor.SecurityRequestInterceptor;
import eg.f;
import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.SecureRandom;
import java.security.spec.X509EncodedKeySpec;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import kotlin.reflect.w;
import okhttp3.MediaType;
import okhttp3.f0;
import okhttp3.i0;
import okhttp3.j0;
import okhttp3.k0;
import okhttp3.m0;
import okhttp3.y;
import okio.Buffer;
import org.json.JSONObject;
import p3.k;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends se.a {
    public static final String c = com.platform.account.net.utils.b.c("cmq");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v f13462a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile k f13463b;

    public c(v vVar) {
        this.f13462a = vVar;
    }

    public static e b(k0 k0Var, k kVar) {
        String strE;
        m0 m0Var = k0Var.f12211g;
        if (m0Var == null) {
            return new e(10095221, "responseBody is null", k0Var, 5);
        }
        int iB = k0Var.b();
        if (!k0Var.d()) {
            return new e(10095220, androidx.view.e.f(iB, "response code is "), k0Var, 5);
        }
        okhttp3.v vVar = k0Var.f12210f;
        if (iB == 222) {
            String strA = vVar.a("X-Signature");
            if (strA == null || "".equals(strA)) {
                return new e(10095222, "signature is null", k0Var, 5);
            }
            boolean zIsEmpty = TextUtils.isEmpty((String) kVar.f12546f);
            boolean zIsEmpty2 = TextUtils.isEmpty((String) kVar.f12547g);
            int i9 = 10095223;
            if (!zIsEmpty && !zIsEmpty2) {
                String strF = d.f((String) kVar.f12546f);
                String strF2 = d.f((String) kVar.f12547g);
                if (!d.a(strF, strA) && !d.a(strF2, strA)) {
                    return new e(i9, "v1 v2 decryptResponse code is signature is".concat(strA), k0Var, 5);
                }
            } else if (!zIsEmpty && !d.a(d.f((String) kVar.f12546f), strA)) {
                return new e(i9, "v1 decryptResponse code is signature is".concat(strA), k0Var, 5);
            }
            return new e(iB, "response decrypt downgrade", k0Var, 5);
        }
        String strA2 = null;
        try {
            strE = m0Var.e();
        } catch (IOException e3) {
            ne.a.a("SecurityRequestInterceptor", "responseBody.string error = " + e3.getMessage());
            strE = null;
        }
        try {
            strA2 = com.platform.account.net.utils.b.a(strE, kVar.f12543a, kVar.f12544b);
        } catch (Exception e10) {
            ne.a.a("SecurityKey", "decrypt = " + e10);
        }
        if (strA2 == null) {
            return new e(10095224, "decrypt is null", k0Var, 5);
        }
        String strA3 = vVar.a(SecurityRequestInterceptor.Header.HEADER_X_SESSION_TICKET);
        kVar.f12545e = strA3 != null ? strA3 : "";
        j0 j0VarE = k0Var.e();
        j0VarE.f12196g = m0.c(strA2, m0Var.b());
        return new e(10095219, "decrypt is success", j0VarE.a(), 5);
    }

    @Override // okhttp3.z
    public final k0 intercept(y yVar) {
        String utf8;
        k kVar;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        f0 f0Var;
        e eVar;
        String strEncodeToString;
        f fVar = (f) yVar;
        f0 f0Var2 = fVar.f8760e;
        if (!a(f0Var2)) {
            ne.a.e("SecurityRequestInterceptor", "no need intercept");
            return fVar.b(f0Var2);
        }
        i0 i0Var = f0Var2.d;
        String strConcat = "SecurityRequestInterceptor:".concat(f0Var2.d().b());
        if (i0Var == null) {
            ne.a.e(strConcat, "srcBody is null");
            return fVar.b(f0Var2);
        }
        try {
            Buffer buffer = new Buffer();
            i0Var.c(buffer);
            utf8 = buffer.readUtf8();
        } catch (Exception e3) {
            ne.a.a("SecurityRequestInterceptor", "body is parse error = " + e3.getMessage());
            utf8 = null;
        }
        if (utf8 == null) {
            ne.a.e(strConcat, "body to str is null");
            return fVar.b(f0Var2);
        }
        k kVar2 = this.f13463b;
        if (kVar2 == null) {
            kVar = new k();
            kVar.f12545e = "";
            kVar.f12546f = "";
            kVar.f12547g = "";
            byte[] bArr = new byte[16];
            new SecureRandom().nextBytes(bArr);
            kVar.f12544b = bArr;
            kVar.c = Base64.encodeToString(bArr, 10);
            byte[] bArr2 = new byte[16];
            new SecureRandom().nextBytes(bArr2);
            String strEncodeToString2 = Base64.encodeToString(bArr2, 10);
            kVar.f12543a = strEncodeToString2;
            try {
                Cipher cipher = Cipher.getInstance("RSA/NONE/PKCS1Padding");
                int i9 = 2;
                cipher.init(1, KeyFactory.getInstance(KeyUtil.RSA).generatePublic(new X509EncodedKeySpec(Base64.decode("MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQDpgSW5VkZ6/xvh+wMXezrOokNdiupuvuMj4RVJy44byWDupl4H37z907A26RVdFzMeyLUQB4rsDIaXdxCODlljWW+/K96uF5MsDtOFUBw7VlOclIjcYTv/YDQEul8JoXoOuy1Yf3b5sbTpTuVTcl97tAuLJ8PoGe2K7N3B1eUQqQIDAQAB", 2))));
                byte[] bytes = strEncodeToString2.getBytes(StandardCharsets.UTF_8);
                int blockSize = cipher.getBlockSize();
                int outputSize = cipher.getOutputSize(blockSize);
                int length = bytes.length;
                byte[] bArr3 = new byte[(length % blockSize == 0 ? length / blockSize : 1 + (length / blockSize)) * outputSize];
                int i10 = 0;
                int i11 = length;
                while (i11 >= blockSize) {
                    byte[] bArr4 = bArr3;
                    cipher.doFinal(bytes, i10 * blockSize, blockSize, bArr4, i10 * outputSize);
                    i11 -= blockSize;
                    i10++;
                    bArr3 = bArr4;
                    i9 = i9;
                }
                int i12 = i11;
                byte[] bArr5 = bArr3;
                int i13 = i9;
                if (i12 > 0) {
                    cipher.doFinal(bytes, i10 * blockSize, i12, bArr5, i10 * outputSize);
                }
                strEncodeToString = Base64.encodeToString(bArr5, i13);
            } catch (Exception e10) {
                ne.a.a("RsaCoder", e10.toString());
                strEncodeToString = null;
            }
            kVar.d = strEncodeToString;
            this.f13463b = kVar;
        } else {
            kVar = kVar2;
        }
        if ("".equals(utf8)) {
            str = "request body is empty";
            str2 = null;
        } else {
            String strA = k.a(kVar, utf8);
            str = strA == null ? "encrypt body fail" : "encrypt body success";
            str2 = strA;
        }
        String strQ = w.q(ke.a.f10835a, this.f13462a);
        HashMap map = new HashMap(4);
        map.put(HeaderConstant.HEADER_X_PROTOCOL_VERSION, "3.0");
        map.put(UCHeaderHelperV2.X_PROTOCOL_VERSION, "3.0");
        String strA2 = k.a(kVar, strQ);
        String str8 = str;
        String str9 = str2;
        if (strA2 == null) {
            map.put("Accept", HeaderConstant.HEAD_V_APPLICATION_JSON);
            str4 = "3.0";
            f0Var2 = f0Var2;
            str3 = HeaderConstant.HEADER_SECURITY_CONTENT_TYPE;
            str5 = UCHeaderHelperV2.X_PROTOCOL_VERSION;
        } else {
            kVar.f12546f = strA2;
            map.put("Accept", HeaderConstant.HEADER_SECURITY_CONTENT_TYPE);
            str3 = HeaderConstant.HEADER_SECURITY_CONTENT_TYPE;
            map.put("X-Security", strA2);
            String str10 = re.a.f12807a;
            str4 = "3.0";
            String str11 = (String) kVar.d;
            map.put(str10, str11);
            String str12 = (String) kVar.c;
            str5 = UCHeaderHelperV2.X_PROTOCOL_VERSION;
            map.put(UCHeaderHelperV1.HEADER_X_I_V, str12);
            if (!"".equals((String) kVar.f12545e)) {
                map.put(SecurityRequestInterceptor.Header.HEADER_X_SESSION_TICKET, (String) kVar.f12545e);
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(c, str11);
                jSONObject.put("iv", str12);
                jSONObject.put("sessionTicket", (String) kVar.f12545e);
                String string = jSONObject.toString();
                if (string.contains("\\/")) {
                    string = string.replace("\\/", "/");
                }
                String strEncode = URLEncoder.encode(string, "UTF-8");
                String strEncode2 = URLEncoder.encode(strA2, "UTF-8");
                kVar.f12547g = strEncode2;
                map.put(UCHeaderHelperV2.X_SAFETY, strEncode2);
                map.put(UCHeaderHelperV2.HeaderXProtocol.X_PROTOCOL, strEncode);
            } catch (Exception e11) {
                map.put(UCHeaderHelperV2.X_SAFETY, "");
                map.put(UCHeaderHelperV2.HeaderXProtocol.X_PROTOCOL, "");
                ne.a.a("SecurityRequestInterceptor", "v2 header is error = " + e11);
            }
        }
        int i14 = 11095219;
        if (HeaderConstant.HEAD_V_APPLICATION_JSON.equals(map.get("Accept"))) {
            this.f13463b = null;
            com.oplus.ota.enterprise.download.b bVarC = f0Var2.c();
            bVarC.a("Accept", HeaderConstant.HEAD_V_APPLICATION_JSON);
            str6 = str4;
            str7 = str5;
            bVarC.a(str7, str6);
            eVar = new e(11095221, "head is encrypt fail", bVarC.b(), 4);
            f0Var = f0Var2;
        } else {
            str6 = str4;
            str7 = str5;
            f0Var = f0Var2;
            sc.c cVarI = f0Var.c.i();
            for (Map.Entry entry : map.entrySet()) {
                cVarI.y((String) entry.getKey(), (String) entry.getValue());
            }
            com.oplus.ota.enterprise.download.b bVarC2 = f0Var.c();
            bVarC2.d = cVarI.e().i();
            if (str9 != null) {
                bVarC2.e(i0.create(MediaType.parse(str3.concat("; charset=UTF-8")), str9));
            }
            eVar = new e(i14, str8, bVarC2.b(), 4);
        }
        if (eVar.f2714b != 11095219) {
            ne.a.e(strConcat, (String) eVar.c);
            return fVar.b((f0) eVar.d);
        }
        e eVarB = b(fVar.b((f0) eVar.d), kVar);
        for (int i15 = 1; i15 <= 2; i15++) {
            int i16 = eVarB.f2714b;
            if (i16 == 10095219 || i16 == 10095220) {
                return (k0) eVarB.d;
            }
            if (i16 == 10095221 || i16 == 10095222 || i16 == 10095223) {
                ne.a.e(strConcat, (String) eVarB.c);
                this.f13463b = null;
                return (k0) eVarB.d;
            }
            if (i16 == 10095224 || i16 == 222) {
                ((k0) eVarB.d).close();
                if (i15 == 2) {
                    break;
                }
                ne.a.e(strConcat, "start second request = " + ((String) eVarB.c));
                eVarB = b(fVar.b((f0) eVar.d), kVar);
            }
        }
        ne.a.e(strConcat, "second request fail, retry request to plant text");
        this.f13463b = null;
        com.oplus.ota.enterprise.download.b bVarC3 = f0Var.c();
        bVarC3.a("Accept", HeaderConstant.HEAD_V_APPLICATION_JSON);
        bVarC3.a(str7, str6);
        return fVar.b(bVarC3.b());
    }
}
