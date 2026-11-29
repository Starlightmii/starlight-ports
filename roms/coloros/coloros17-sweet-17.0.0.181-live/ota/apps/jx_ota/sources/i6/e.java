package i6;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.database.Cursor;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import androidx.preference.EditTextPreference;
import androidx.preference.Preference;
import androidx.preference.R$string;
import com.allawn.cryptography.algorithm.AesUtil;
import com.allawn.cryptography.util.KeyUtil;
import com.customer.feedback.sdk.util.LogUtil;
import com.google.android.gms.dynamite.DynamiteModule$DynamiteLoaderClassLoader;
import com.google.android.gms.dynamite.DynamiteModule$LoadingException;
import com.google.gson.internal.LinkedTreeMap;
import com.heytap.msp.okipc.client.Converter;
import com.oplus.drs.base.util.Supplier;
import dalvik.system.DelegateLastClassLoader;
import io.protostuff.runtime.t4;
import java.io.IOException;
import java.lang.reflect.Field;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.Provider;
import java.util.ArrayDeque;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicLong;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
public class e implements androidx.core.widget.l, androidx.preference.o, com.coui.animatekit.core.handler.a, com.google.common.base.o, com.google.gson.internal.i, Supplier, com.oplus.drs.core.upload.gate.j, com.oplus.drs.rom.sdk.comm.c, io.protostuff.runtime.a, l7.m, zb.a, okhttp3.b, okhttp3.o, com.google.android.datatransport.runtime.dagger.internal.b, Converter {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static e f9789b;
    public static final e c = new e(17);
    public static SecretKeySpec d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9790a;

    public /* synthetic */ e(int i9) {
        this.f9790a = i9;
    }

    public static void i(h9.c cVar, h9.d dVar, boolean z10) {
        String str = cVar.f9582i;
        if (o9.e.z(str)) {
            if (z10) {
                if (dVar.f9603i != 4) {
                    v8.d.j("DebugOverridePolicy", "applyOverrides.status: " + dVar.f9603i + " -> ONLINE, appId=" + str);
                    dVar.f9603i = 4;
                    return;
                }
                return;
            }
            int i9 = cVar.f9589p;
            a9.b bVarQ = o9.e.q(str);
            Integer num = null;
            if (bVarQ != null && bVarQ.c == 1 && (i9 == 0 || i9 == 1 || i9 == 2)) {
                num = 2;
            }
            if (num != null) {
                v8.d.e("DebugOverridePolicy", "applyOverrides.uploadType: " + cVar.f9589p + " -> " + num + ", appId=" + str);
                cVar.f9589p = num.intValue();
            }
        }
    }

    public static String n(String str, String str2) {
        if (str == null) {
            return null;
        }
        try {
            Cipher cipher = Cipher.getInstance(AesUtil.TRANSFORMATION);
            cipher.init(1, d, new IvParameterSpec(Base64.decode(str2, 0)));
            byte[] bytes = str.getBytes(kotlin.text.c.f10965a);
            kotlin.jvm.internal.j.f(bytes, "this as java.lang.String).getBytes(charset)");
            return Base64.encodeToString(cipher.doFinal(bytes), 2);
        } catch (Exception e3) {
            LogUtil.e("AESCounter", "AES-CTR encrypt error", e3);
            return null;
        }
    }

    public static j8.a o(String str) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.setRequestMethod("GET");
        httpURLConnection.connect();
        return new j8.a(httpURLConnection);
    }

    @Override // com.google.common.base.o
    public Object apply(Object obj) {
        return Long.valueOf(((AtomicLong) obj).get());
    }

    @Override // l7.m
    public Object b(String str, Provider provider) {
        return provider == null ? KeyFactory.getInstance(str) : KeyFactory.getInstance(str, provider);
    }

    @Override // com.oplus.drs.core.upload.gate.j
    public com.oplus.drs.core.upload.gate.b c(com.oplus.drs.core.upload.gate.b bVar) {
        return new com.oplus.drs.core.upload.gate.b(bVar.f7574a, 2);
    }

    @Override // com.heytap.msp.okipc.client.Converter
    public Object convert(Object obj) throws IOException {
        switch (this.f9790a) {
            case 26:
                byte[] bArr = (byte[]) obj;
                if (bArr == null) {
                    return null;
                }
                String strTrim = new String(bArr, StandardCharsets.UTF_8).trim();
                if (strTrim.isEmpty()) {
                    return null;
                }
                try {
                    return Integer.valueOf(Integer.parseInt(strTrim));
                } catch (NumberFormatException e3) {
                    throw new IOException("invalid ipcFreq format: ".concat(strTrim), e3);
                }
            case 27:
                return null;
            default:
                byte[] bArr2 = (byte[]) obj;
                if (bArr2 == null) {
                    return null;
                }
                String strTrim2 = new String(bArr2, StandardCharsets.UTF_8).trim();
                if (strTrim2.isEmpty()) {
                    return null;
                }
                return Boolean.valueOf(Boolean.parseBoolean(strTrim2));
        }
    }

    @Override // androidx.preference.o
    public CharSequence e(Preference preference) {
        EditTextPreference editTextPreference = (EditTextPreference) preference;
        if (!TextUtils.isEmpty(editTextPreference.Z)) {
            return editTextPreference.Z;
        }
        return editTextPreference.f1886a.getString(R$string.not_set);
    }

    @Override // zb.a
    public boolean filter(Thread thread, Throwable th) {
        return true;
    }

    @Override // com.coui.animatekit.core.handler.a
    public void g(com.coui.animatekit.core.handler.c cVar) {
    }

    @Override // com.oplus.drs.base.util.Supplier, lf.a
    public Object get() {
        switch (this.f9790a) {
            case 11:
                return v8.k.d() ? com.oplus.drs.core.schduler.d.c : com.oplus.drs.core.schduler.d.f7537b;
            default:
                return new a5.h(Executors.newSingleThreadExecutor(), 2);
        }
    }

    @Override // zb.a
    public String getModuleVersion() {
        PackageInfo packageInfoV = hg.c.v(a8.e.s());
        return String.valueOf(packageInfoV != null ? packageInfoV.versionCode : 0);
    }

    @Override // io.protostuff.runtime.a
    public c7.g h(Field field) {
        return new t4(field);
    }

    public synchronized String j() {
        String strEncodeToString;
        try {
            if (d == null) {
                KeyGenerator keyGenerator = KeyGenerator.getInstance(KeyUtil.AES);
                keyGenerator.init(128);
                d = new SecretKeySpec(keyGenerator.generateKey().getEncoded(), KeyUtil.AES);
            }
            SecretKeySpec secretKeySpec = d;
            strEncodeToString = Base64.encodeToString(secretKeySpec != null ? secretKeySpec.getEncoded() : null, 2);
            kotlin.jvm.internal.j.f(strEncodeToString, "encodeToString(mSecretKe….encoded, Base64.NO_WRAP)");
        } catch (Throwable th) {
            throw th;
        }
        return strEncodeToString;
    }

    @Override // com.google.gson.internal.i
    public Object l() {
        switch (this.f9790a) {
            case 7:
                return new ArrayDeque();
            case 8:
                return new ConcurrentHashMap();
            default:
                return new LinkedTreeMap();
        }
    }

    public boolean p() {
        return this instanceof f;
    }

    public void q(float f3, float f10, float f11, v vVar) {
        vVar.d(f3, 0.0f);
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00a0 A[Catch: all -> 0x003d, TryCatch #9 {all -> 0x003d, blocks: (B:10:0x002d, B:12:0x0039, B:49:0x00a9, B:17:0x0042, B:19:0x0048, B:21:0x004e, B:26:0x0055, B:28:0x0059, B:31:0x0062, B:33:0x006a, B:36:0x0071, B:40:0x0086, B:41:0x008e, B:39:0x0078, B:44:0x0093, B:47:0x0096, B:48:0x00a0, B:18:0x0045), top: B:142:0x002d, inners: #7 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x0174  */
    public int r(Context context, boolean z10) {
        int i9;
        Cursor cursor;
        try {
            synchronized (u4.b.class) {
                Boolean bool = u4.b.c;
                boolean z11 = true;
                Cursor cursor2 = null;
                if (bool == null) {
                    try {
                        Field declaredField = context.getApplicationContext().getClassLoader().loadClass(DynamiteModule$DynamiteLoaderClassLoader.class.getName()).getDeclaredField("sClassLoader");
                        synchronized (declaredField.getDeclaringClass()) {
                            try {
                                ClassLoader classLoader = (ClassLoader) declaredField.get(null);
                                if (classLoader == ClassLoader.getSystemClassLoader()) {
                                    bool = Boolean.FALSE;
                                } else if (classLoader != null) {
                                    try {
                                        u4.b.d(classLoader);
                                    } catch (DynamiteModule$LoadingException unused) {
                                    }
                                    bool = Boolean.TRUE;
                                } else {
                                    if (!u4.b.b(context)) {
                                        return 0;
                                    }
                                    if (u4.b.f13258e) {
                                        declaredField.set(null, ClassLoader.getSystemClassLoader());
                                        bool = Boolean.FALSE;
                                    } else {
                                        Boolean bool2 = Boolean.TRUE;
                                        if (bool2.equals(null)) {
                                            declaredField.set(null, ClassLoader.getSystemClassLoader());
                                            bool = Boolean.FALSE;
                                        } else {
                                            try {
                                                int iC = u4.b.c(context, z10, true);
                                                String str = u4.b.d;
                                                if (str != null && !str.isEmpty()) {
                                                    ClassLoader classLoaderE0 = u4.d.e0();
                                                    if (classLoaderE0 == null) {
                                                        String str2 = u4.b.d;
                                                        i4.l.d(str2);
                                                        classLoaderE0 = new DelegateLastClassLoader(str2, ClassLoader.getSystemClassLoader());
                                                    }
                                                    u4.b.d(classLoaderE0);
                                                    declaredField.set(null, classLoaderE0);
                                                    u4.b.c = bool2;
                                                }
                                                return iC;
                                            } catch (DynamiteModule$LoadingException unused2) {
                                                declaredField.set(null, ClassLoader.getSystemClassLoader());
                                                bool = Boolean.FALSE;
                                            }
                                        }
                                    }
                                }
                                u4.b.c = bool;
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException e3) {
                        String string = e3.toString();
                        StringBuilder sb2 = new StringBuilder(string.length() + 30);
                        sb2.append("Failed to load module via V2: ");
                        sb2.append(string);
                        Log.w("DynamiteModule", sb2.toString());
                        bool = Boolean.FALSE;
                    }
                }
                if (bool.booleanValue()) {
                    try {
                        return u4.b.c(context, z10, false);
                    } catch (DynamiteModule$LoadingException e10) {
                        String message = e10.getMessage();
                        StringBuilder sb3 = new StringBuilder(String.valueOf(message).length() + 42);
                        sb3.append("Failed to retrieve remote module version: ");
                        sb3.append(message);
                        Log.w("DynamiteModule", sb3.toString());
                        return 0;
                    }
                }
                u4.f fVarE = u4.b.e(context);
                try {
                    if (fVarE == null) {
                        return 0;
                    }
                    try {
                        Parcel parcelA = fVarE.a(6, fVarE.b());
                        int i10 = parcelA.readInt();
                        parcelA.recycle();
                        if (i10 < 3) {
                            if (i10 == 2) {
                                Log.w("DynamiteModule", "IDynamite loader version = 2, no high precision latency measurement.");
                                com.google.android.gms.dynamic.a aVar = new com.google.android.gms.dynamic.a(context);
                                Parcel parcelB = fVarE.b();
                                com.google.android.gms.internal.common.e.c(parcelB, aVar);
                                parcelB.writeString("com.google.android.gms.googlecertificates");
                                parcelB.writeInt(z10 ? 1 : 0);
                                Parcel parcelA2 = fVarE.a(5, parcelB);
                                i9 = parcelA2.readInt();
                                parcelA2.recycle();
                            } else {
                                Log.w("DynamiteModule", "IDynamite loader version < 2, falling back to getModuleVersion2");
                                com.google.android.gms.dynamic.a aVar2 = new com.google.android.gms.dynamic.a(context);
                                Parcel parcelB2 = fVarE.b();
                                com.google.android.gms.internal.common.e.c(parcelB2, aVar2);
                                parcelB2.writeString("com.google.android.gms.googlecertificates");
                                parcelB2.writeInt(z10 ? 1 : 0);
                                Parcel parcelA3 = fVarE.a(3, parcelB2);
                                i9 = parcelA3.readInt();
                                parcelA3.recycle();
                            }
                            return i9;
                        }
                        ThreadLocal threadLocal = u4.b.f13261h;
                        u4.e eVar = (u4.e) threadLocal.get();
                        if (eVar != null && (cursor = eVar.f13273a) != null) {
                            return cursor.getInt(0);
                        }
                        Cursor cursor3 = (Cursor) com.google.android.gms.dynamic.a.a(fVarE.g(new com.google.android.gms.dynamic.a(context), z10, ((Long) u4.b.f13262i.get()).longValue()));
                        if (cursor3 != null) {
                            try {
                                if (cursor3.moveToFirst()) {
                                    int i11 = cursor3.getInt(0);
                                    if (i11 > 0) {
                                        u4.e eVar2 = (u4.e) threadLocal.get();
                                        if (eVar2 == null || eVar2.f13273a != null) {
                                            z11 = false;
                                        } else {
                                            eVar2.f13273a = cursor3;
                                        }
                                        cursor2 = z11 ? null : cursor3;
                                    }
                                    if (cursor2 != null) {
                                        cursor2.close();
                                    }
                                    return i11;
                                }
                            } catch (RemoteException e11) {
                                e = e11;
                                cursor2 = cursor3;
                                String message2 = e.getMessage();
                                StringBuilder sb4 = new StringBuilder(String.valueOf(message2).length() + 42);
                                sb4.append("Failed to retrieve remote module version: ");
                                sb4.append(message2);
                                Log.w("DynamiteModule", sb4.toString());
                                if (cursor2 == null) {
                                    return 0;
                                }
                                cursor2.close();
                                return 0;
                            } catch (Throwable th2) {
                                th = th2;
                                cursor2 = cursor3;
                                if (cursor2 != null) {
                                    cursor2.close();
                                }
                                throw th;
                            }
                        }
                        Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                        if (cursor3 == null) {
                            return 0;
                        }
                        cursor3.close();
                        return 0;
                    } catch (RemoteException e12) {
                        e = e12;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
        } catch (Throwable th4) {
            try {
                i4.l.d(context);
            } catch (Exception e13) {
                Log.e("CrashUtils", "Error adding exception to DropBox!", e13);
            }
            throw th4;
        }
    }
}
