package id;

import android.content.Context;
import android.text.TextUtils;
import androidx.view.e;
import com.allawn.cryptography.Crypto;
import com.allawn.cryptography.Session;
import com.allawn.cryptography.algorithm.AesUtil;
import com.allawn.cryptography.util.KeyUtil;
import hd.f;
import java.security.MessageDigest;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import n8.g;
import n8.l;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f9942a = {"oppo1997", "baed2017", "java7865", "231uiedn", "09e32ji6", "0oiu3jdy", "0pej387l", "2dkliuyt", "20odiuye", "87j3id7w"};

    public static Session a() {
        return Crypto.acquireSession("ota", null);
    }

    public static void b(com.oplus.ota.enterprise.download.b bVar, Context context, Session session) {
        String strV0 = g.v0(f.a(context));
        bVar.a("deviceId", strV0);
        bVar.a("x-otci-deviceId", strV0);
    }

    public static void c(com.oplus.ota.enterprise.download.b bVar, Context context, Session session) {
        if (context == null) {
            return;
        }
        b(bVar, context, session);
    }

    public static String d(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(bArr);
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb2 = new StringBuilder();
            for (byte b4 : bArrDigest) {
                int i9 = b4 & 255;
                if ((i9 >> 4) == 0) {
                    sb2.append("0");
                    sb2.append(Integer.toHexString(i9));
                } else {
                    sb2.append(Integer.toHexString(i9));
                }
            }
            return sb2.toString();
        } catch (Exception e3) {
            e3.printStackTrace();
            return null;
        }
    }

    public static String e(String str) {
        int i9;
        String strSubstring = str.substring(0, str.length() - 15);
        String strSubstring2 = str.substring(str.length() - 15, str.length());
        String strSubstring3 = strSubstring2.substring(0, 1);
        if (TextUtils.isEmpty(strSubstring3)) {
            i9 = 0;
        } else {
            try {
                i9 = Integer.parseInt(strSubstring3);
            } catch (NumberFormatException unused) {
                i9 = 0;
            }
        }
        String strL = e.l(f9942a[i9], strSubstring2.substring(4, 12));
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(strL.getBytes(), KeyUtil.AES);
            String strD = d(strL.getBytes());
            int length = strD.length() / 2;
            byte[] bArr = new byte[length];
            for (int i10 = 0; i10 < length; i10++) {
                int i11 = i10 * 2;
                bArr[i10] = Integer.valueOf(strD.substring(i11, i11 + 2), 16).byteValue();
            }
            IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr);
            Cipher cipher = Cipher.getInstance(AesUtil.TRANSFORMATION);
            cipher.init(2, secretKeySpec, ivParameterSpec);
            byte[] bytes = strSubstring.getBytes();
            c cVar = new c(0, c.f9948g);
            if (bytes != null && bytes.length != 0) {
                b bVar = new b();
                cVar.a(bytes, bytes.length, bVar);
                cVar.a(bytes, -1, bVar);
                int i12 = bVar.c;
                byte[] bArr2 = new byte[i12];
                c.e(bArr2, i12, bVar);
                bytes = bArr2;
            }
            return new String(cipher.doFinal(bytes));
        } catch (Exception e3) {
            e3.printStackTrace();
            return null;
        }
    }

    public static String f(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        Session sessionA = a();
        try {
            return sessionA.decrypt(str, "ota");
        } catch (Exception e3) {
            l.d("OtaCryptoEnvelope", "decryptString failed: " + e3.getMessage());
            return "";
        } finally {
            i(sessionA);
        }
    }

    public static String g(String str, Session session) {
        if (!TextUtils.isEmpty(str) && session != null) {
            try {
                return session.encrypt(str, "ota");
            } catch (Exception e3) {
                dc.a.o(e3, new StringBuilder("encryptString failed: "), "OtaCryptoEnvelope");
            }
        }
        return "";
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:5:0x0005
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public static java.lang.String h(com.allawn.cryptography.Session r3) {
        /*
            java.lang.String r0 = ""
            return r0
            return r0
            java.lang.String r1 = "ota"
            java.lang.String[] r1 = new java.lang.String[]{r1}     // Catch: java.lang.Exception -> L10
            java.lang.String r3 = r3.getHeader(r1)     // Catch: java.lang.Exception -> L10
            return r3
        L10:
            r3 = move-exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "getCipherInfo failed: "
            r1.<init>(r2)
            java.lang.String r2 = "OtaCryptoEnvelope"
            dc.a.o(r3, r1, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: id.a.h(com.allawn.cryptography.Session):java.lang.String");
    }

    public static void i(Session session) {
        if (session != null) {
            Crypto.releaseSession(session);
        }
    }
}
