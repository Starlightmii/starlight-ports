package com.google.common.reflect;

import android.content.Context;
import android.location.LocationManager;
import android.security.keystore.KeyGenParameterSpec;
import android.text.TextUtils;
import android.view.Choreographer;
import androidx.appcompat.app.s0;
import androidx.appcompat.widget.c0;
import androidx.security.crypto.MasterKey$KeyScheme;
import com.allawn.cryptography.util.KeyUtil;
import com.google.common.collect.ImmutableList;
import java.io.IOException;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyStore;
import java.security.ProviderException;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
public class w implements i7.a, com.google.android.datatransport.runtime.dagger.internal.b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static w f6706e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6707a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f6708b;
    public Object c;
    public Object d;

    public /* synthetic */ w(Object obj, int i9, Object obj2, Object obj3) {
        this.f6707a = i9;
        this.f6708b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // i7.a
    public byte[] a(int i9, byte[] bArr) throws BadPaddingException, IllegalBlockSizeException, InvalidKeyException, InvalidAlgorithmParameterException {
        byte[] bArrU;
        if (i9 > 16) {
            throw new InvalidAlgorithmParameterException("outputLength too large, max is 16 bytes");
        }
        Cipher cipher = (Cipher) l7.l.f11381e.a("AES/ECB/NoPadding");
        cipher.init(1, (SecretKeySpec) this.f6708b);
        int iMax = Math.max(1, (int) Math.ceil(((double) bArr.length) / 16.0d));
        if (iMax * 16 == bArr.length) {
            bArrU = a8.e.T(bArr, (iMax - 1) * 16, (byte[]) this.c, 0, 16);
        } else {
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, (iMax - 1) * 16, bArr.length);
            if (bArrCopyOfRange.length >= 16) {
                throw new IllegalArgumentException("x must be smaller than a block.");
            }
            byte[] bArrCopyOf = Arrays.copyOf(bArrCopyOfRange, 16);
            bArrCopyOf[bArrCopyOfRange.length] = -128;
            bArrU = a8.e.U(bArrCopyOf, (byte[]) this.d);
        }
        byte[] bArrDoFinal = new byte[16];
        for (int i10 = 0; i10 < iMax - 1; i10++) {
            bArrDoFinal = cipher.doFinal(a8.e.T(bArrDoFinal, 0, bArr, i10 * 16, 16));
        }
        return Arrays.copyOf(cipher.doFinal(a8.e.U(bArrU, bArrDoFinal)), i9);
    }

    public a7.a b() throws GeneralSecurityException, IOException {
        MasterKey$KeyScheme masterKey$KeyScheme = (MasterKey$KeyScheme) this.d;
        if (masterKey$KeyScheme == null && ((KeyGenParameterSpec) this.f6708b) == null) {
            throw new IllegalArgumentException("build() called before setKeyGenParameterSpec or setKeyScheme.");
        }
        if (masterKey$KeyScheme == MasterKey$KeyScheme.AES256_GCM) {
            this.f6708b = new KeyGenParameterSpec.Builder((String) this.c, 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").setKeySize(256).build();
        }
        KeyGenParameterSpec keyGenParameterSpec = (KeyGenParameterSpec) this.f6708b;
        if (keyGenParameterSpec == null) {
            throw new NullPointerException("KeyGenParameterSpec was null after build() check");
        }
        int i9 = androidx.security.crypto.e.f2284a;
        if (keyGenParameterSpec.getKeySize() != 256) {
            throw new IllegalArgumentException("invalid key size, want 256 bits got " + keyGenParameterSpec.getKeySize() + " bits");
        }
        if (!Arrays.equals(keyGenParameterSpec.getBlockModes(), new String[]{"GCM"})) {
            throw new IllegalArgumentException("invalid block mode, want GCM got " + Arrays.toString(keyGenParameterSpec.getBlockModes()));
        }
        if (keyGenParameterSpec.getPurposes() != 3) {
            throw new IllegalArgumentException("invalid purposes mode, want PURPOSE_ENCRYPT | PURPOSE_DECRYPT got " + keyGenParameterSpec.getPurposes());
        }
        if (!Arrays.equals(keyGenParameterSpec.getEncryptionPaddings(), new String[]{"NoPadding"})) {
            throw new IllegalArgumentException("invalid padding mode, want NoPadding got " + Arrays.toString(keyGenParameterSpec.getEncryptionPaddings()));
        }
        if (keyGenParameterSpec.isUserAuthenticationRequired() && keyGenParameterSpec.getUserAuthenticationValidityDurationSeconds() < 1) {
            throw new IllegalArgumentException("per-operation authentication is not supported (UserAuthenticationValidityDurationSeconds must be >0)");
        }
        String keystoreAlias = keyGenParameterSpec.getKeystoreAlias();
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        if (!keyStore.containsAlias(keystoreAlias)) {
            try {
                KeyGenerator keyGenerator = KeyGenerator.getInstance(KeyUtil.AES, "AndroidKeyStore");
                keyGenerator.init(keyGenParameterSpec);
                keyGenerator.generateKey();
            } catch (ProviderException e3) {
                throw new GeneralSecurityException(e3.getMessage(), e3);
            }
        }
        return new a7.a(keyGenParameterSpec.getKeystoreAlias(), (KeyGenParameterSpec) this.f6708b);
    }

    public void c(String str) {
        nc.a aVar = (nc.a) this.d;
        aVar.getClass();
        try {
            aVar.getWritableDatabase().delete("download_info", "_id=?", new String[]{str});
            aVar.getWritableDatabase().delete("download_piece_info", "downloadInfoId=?", new String[]{str});
        } catch (Exception e3) {
            s4.a.k("DatabaseHelper", "delete failed:" + e3.toString());
        }
    }

    public long d(String str) {
        long jLongValue;
        if (!((AtomicBoolean) this.c).get()) {
            v8.d.k("AssignNumberManager", "AssignNumberManager not initialized, call init() first");
            e();
        }
        synchronized (((ConcurrentHashMap) this.d)) {
            try {
                Long l4 = (Long) ((ConcurrentHashMap) this.d).get(str);
                jLongValue = 1;
                if (l4 != null) {
                    if (l4.longValue() >= 9223372036854710272L) {
                        v8.d.e("AssignNumberManager", "Counter for appId[" + str + "] reached MAX_VALUE, reset to 0");
                    } else {
                        jLongValue = 1 + l4.longValue();
                    }
                }
                ((ConcurrentHashMap) this.d).put(str, Long.valueOf(jLongValue));
            } catch (Throwable th) {
                throw th;
            }
        }
        if (((w8.b) this.f6708b) != null && !TextUtils.isEmpty(str)) {
            ((ThreadPoolExecutor) r8.e.a()).execute(new y8.a(this, str, jLongValue));
        }
        v8.d.e("AssignNumberManager", "Assigned sequence number [" + jLongValue + "] for appId[" + str + "]");
        return jLongValue;
    }

    public synchronized void e() {
        try {
            if (((AtomicBoolean) this.c).get()) {
                return;
            }
            w8.b bVarA = w8.b.a(q8.a.f12648b, "drs_app_storage");
            this.f6708b = bVarA;
            String[] strArrD = bVarA.d();
            if (strArrD == null || strArrD.length <= 0) {
                v8.d.e("AssignNumberManager", "inited counter is empty");
            } else {
                for (String str : strArrD) {
                    ((ConcurrentHashMap) this.d).put(str, Long.valueOf(((w8.b) this.f6708b).b(str, 0L)));
                }
            }
            ((AtomicBoolean) this.c).set(true);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0057  */
    public boolean equals(Object obj) {
        switch (this.f6707a) {
            case 0:
                boolean z10 = u.f6704a;
                boolean z11 = true;
                GenericDeclaration genericDeclaration = (GenericDeclaration) this.f6708b;
                String str = (String) this.c;
                if (z10) {
                    if (obj == null || !Proxy.isProxyClass(obj.getClass()) || !(Proxy.getInvocationHandler(obj) instanceof x)) {
                        return false;
                    }
                    w wVar = ((x) Proxy.getInvocationHandler(obj)).f6710a;
                    if (!str.equals((String) wVar.c) || !genericDeclaration.equals((GenericDeclaration) wVar.f6708b) || !((ImmutableList) this.d).equals((ImmutableList) wVar.d)) {
                        z11 = false;
                    }
                } else {
                    if (!(obj instanceof TypeVariable)) {
                        return false;
                    }
                    TypeVariable typeVariable = (TypeVariable) obj;
                    if (!str.equals(typeVariable.getName()) || !genericDeclaration.equals(typeVariable.getGenericDeclaration())) {
                        z11 = false;
                    }
                }
                return z11;
            default:
                return super.equals(obj);
        }
    }

    public void f(int i9, String str, Throwable th) {
        com.oplus.drs.rom.sdk.comm.log.c.c("DRS_SDK_COMMON_DrsChannelManager", "getSwitchConfig failed, code=%s, msg=%s", th, Integer.valueOf(i9), str);
        ((boolean[]) this.c)[0] = false;
        ((CountDownLatch) this.d).countDown();
    }

    public void g(MasterKey$KeyScheme masterKey$KeyScheme) {
        if (androidx.security.crypto.d.f2283a[masterKey$KeyScheme.ordinal()] != 1) {
            throw new IllegalArgumentException("Unsupported scheme: " + masterKey$KeyScheme);
        }
        if (((KeyGenParameterSpec) this.f6708b) != null) {
            throw new IllegalArgumentException("KeyScheme set after setting a KeyGenParamSpec");
        }
        this.d = masterKey$KeyScheme;
    }

    @Override // lf.a
    public Object get() {
        return new q3.f(new w1.f(), new x3.b(), (t3.b) ((sc.b) this.f6708b).get(), (u3.g) ((c0) this.c).get(), (u3.i) ((ta.b) this.d).get());
    }

    public int hashCode() {
        switch (this.f6707a) {
            case 0:
                return ((String) this.c).hashCode() ^ ((GenericDeclaration) this.f6708b).hashCode();
            default:
                return super.hashCode();
        }
    }

    public String toString() {
        switch (this.f6707a) {
            case 0:
                return (String) this.c;
            default:
                return super.toString();
        }
    }

    public w(Context context, androidx.appcompat.app.i iVar) {
        this.f6707a = 7;
        this.f6708b = context;
        this.c = iVar;
        this.d = new nc.a(context, iVar);
    }

    public w(int i9) {
        this.f6707a = i9;
        switch (i9) {
            case 9:
                this.f6708b = null;
                this.c = new AtomicBoolean(false);
                this.d = new ConcurrentHashMap();
                break;
        }
    }

    public w(byte[] bArr) throws InvalidKeyException, InvalidAlgorithmParameterException {
        this.f6707a = 6;
        l7.s.a(bArr.length);
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, KeyUtil.AES);
        this.f6708b = secretKeySpec;
        Cipher cipher = (Cipher) l7.l.f11381e.a("AES/ECB/NoPadding");
        cipher.init(1, secretKeySpec);
        byte[] bArrO = v6.a.o(cipher.doFinal(new byte[16]));
        this.c = bArrO;
        this.d = v6.a.o(bArrO);
    }

    public w(Context context, LocationManager locationManager) {
        this.f6707a = 1;
        this.d = new s0();
        this.f6708b = context;
        this.c = locationManager;
    }

    public w(Context context) {
        this.f6707a = 2;
        context.getApplicationContext();
        this.c = "_androidx_security_master_key_";
    }

    public w(w9.a aVar) {
        this.f6707a = 5;
        this.f6707a = 5;
        this.f6708b = aVar;
        this.c = Choreographer.getInstance();
        this.d = new androidx.dynamicanimation.animation.a(this, 1);
    }

    public w(GenericDeclaration genericDeclaration, String str, Type[] typeArr) {
        this.f6707a = 0;
        y.b(typeArr, "bound for type variable");
        genericDeclaration.getClass();
        this.f6708b = genericDeclaration;
        str.getClass();
        this.c = str;
        this.d = ImmutableList.copyOf(typeArr);
    }
}
