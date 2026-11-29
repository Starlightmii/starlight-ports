package a8;

import android.graphics.Path;
import android.graphics.PathMeasure;
import com.allawn.cryptography.algorithm.AesUtil;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.Random;
import javax.crypto.Cipher;
import l7.l;

/* JADX INFO: loaded from: classes.dex */
public final class b extends ThreadLocal {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f163a;

    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        switch (this.f163a) {
            case 0:
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss 'GMT'", Locale.US);
                simpleDateFormat.setLenient(false);
                simpleDateFormat.setTimeZone(c.f164a);
                return simpleDateFormat;
            case 1:
                try {
                    return (Cipher) l.f11381e.a("AES/GCM-SIV/NoPadding");
                } catch (GeneralSecurityException e3) {
                    throw new IllegalStateException(e3);
                }
            case 2:
                SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss 'GMT'", Locale.US);
                simpleDateFormat2.setLenient(false);
                simpleDateFormat2.setTimeZone(cg.b.f2949e);
                return simpleDateFormat2;
            case 3:
                return Boolean.FALSE;
            case 4:
                try {
                    return Cipher.getInstance(AesUtil.TRANSFORMATION);
                } catch (Exception e10) {
                    throw new RuntimeException("Failed to create Cipher", e10);
                }
            case 5:
                return new byte[16];
            case 6:
                return new Random();
            case 7:
                try {
                    return (Cipher) l.f11381e.a(AesUtil.TRANSFORMATION);
                } catch (GeneralSecurityException e11) {
                    throw new IllegalStateException(e11);
                }
            case 8:
                try {
                    return (Cipher) l.f11381e.a("AES/ECB/NOPADDING");
                } catch (GeneralSecurityException e12) {
                    throw new IllegalStateException(e12);
                }
            case 9:
                try {
                    return (Cipher) l.f11381e.a("AES/CTR/NOPADDING");
                } catch (GeneralSecurityException e13) {
                    throw new IllegalStateException(e13);
                }
            case 10:
                try {
                    return (Cipher) l.f11381e.a("AES/GCM/NoPadding");
                } catch (GeneralSecurityException e14) {
                    throw new IllegalStateException(e14);
                }
            case 11:
                SecureRandom secureRandom = new SecureRandom();
                secureRandom.nextLong();
                return secureRandom;
            case 12:
                return new PathMeasure();
            case 13:
                return new Path();
            case 14:
                return new Path();
            case 15:
                return new float[4];
            case 16:
                try {
                    return MessageDigest.getInstance("MD5");
                } catch (Exception unused) {
                    return null;
                }
            default:
                return 0L;
        }
    }
}
