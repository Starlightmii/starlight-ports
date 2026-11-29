package com.oplus.account.netrequest.intercepter;

import android.text.TextUtils;
import android.util.Base64;
import com.allawn.cryptography.algorithm.AesUtil;
import com.allawn.cryptography.util.KeyUtil;
import com.oplus.account.netrequest.annotation.AcNeedEncrypt;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import okhttp3.MediaType;
import okhttp3.f0;
import okhttp3.j0;
import okhttp3.k0;
import okhttp3.m0;
import okhttp3.y;

/* JADX INFO: loaded from: classes.dex */
public final class i extends c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f7210b = a8.a.f162b;
    public static final byte[] c = a8.a.c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MediaType f7211a = MediaType.parse("application/json; charset=UTF-8");

    @Override // okhttp3.z
    public final k0 intercept(y yVar) {
        String str;
        eg.f fVar = (eg.f) yVar;
        f0 f0Var = fVar.f8760e;
        if (isIgnoreIntercept(f0Var)) {
            e9.a.G("AcIntercept.Decrypt", "ignore intercept!");
            return fVar.b(f0Var);
        }
        k0 k0VarB = fVar.b(f0Var);
        if (((AcNeedEncrypt) a8.e.t(f0Var, AcNeedEncrypt.class)) == null) {
            e9.a.G("AcIntercept.Decrypt", "ignore intercept! AcNeedEncrypt null");
            return k0VarB;
        }
        if (isDebugSkipInterceptor(f0Var)) {
            e9.a.G("AcIntercept.Decrypt", "ignore intercept! debug skip");
            return k0VarB;
        }
        if (233 == k0VarB.b()) {
            e9.a.G("AcIntercept.Decrypt", "not intercept!, response http code is: " + Integer.valueOf(k0VarB.d));
            return k0VarB;
        }
        if (222 == k0VarB.b()) {
            return k0VarB;
        }
        String strE = k0VarB.f12211g.e();
        byte[] bArr = f7210b;
        byte[] bArr2 = c;
        try {
            byte[] bArrDecode = Base64.decode(strE, 2);
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, KeyUtil.AES);
            Cipher cipher = Cipher.getInstance(AesUtil.TRANSFORMATION);
            cipher.init(2, secretKeySpec, new IvParameterSpec(bArr2));
            str = new String(cipher.doFinal(bArrDecode), a8.a.f161a);
        } catch (Exception e3) {
            e9.a.k("AcIntercept.Aes", "decrypt base64Data:" + strE);
            e9.a.k("AcIntercept.Aes", "decrypt Exception:" + e3.getMessage());
            e3.printStackTrace();
            str = "";
        }
        if (TextUtils.isEmpty(str)) {
            e9.a.k("AcIntercept.Decrypt", "intercept decryptedBody is empty");
        }
        eg.g gVarC = m0.c(str, this.f7211a);
        j0 j0VarE = k0VarB.e();
        j0VarE.f12196g = gVarC;
        return j0VarE.a();
    }
}
