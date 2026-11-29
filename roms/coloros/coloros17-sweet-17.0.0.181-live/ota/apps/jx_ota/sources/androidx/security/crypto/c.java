package androidx.security.crypto;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.appcompat.widget.c0;
import c7.o;
import com.oplus.ota.shelf.s;
import d7.f;
import fa.j;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import l7.g;

/* JADX INFO: loaded from: classes.dex */
public final class c implements SharedPreferences {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f2280a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f2281b = new ArrayList();
    public final String c;
    public final c7.a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c7.d f2282e;

    public c(String str, SharedPreferences sharedPreferences, c7.a aVar, c7.d dVar) {
        this.c = str;
        this.f2280a = sharedPreferences;
        this.d = aVar;
        this.f2282e = dVar;
    }

    public static c a(Context context, String str, a7.a aVar, EncryptedSharedPreferences$PrefKeyEncryptionScheme encryptedSharedPreferences$PrefKeyEncryptionScheme, EncryptedSharedPreferences$PrefValueEncryptionScheme encryptedSharedPreferences$PrefValueEncryptionScheme) {
        j jVarM;
        j jVarM2;
        String str2 = aVar.f158b;
        int i9 = f7.a.f8859a;
        o.f(new f(8), true);
        o.g(new f7.c());
        d7.a.a();
        Context applicationContext = context.getApplicationContext();
        c0 c0Var = new c0(2);
        c0Var.f718e = encryptedSharedPreferences$PrefKeyEncryptionScheme.getKeyTemplate();
        c0Var.F(applicationContext, "__androidx_security_crypto_encrypted_prefs_key_keyset__", str);
        String str3 = "android-keystore://" + str2;
        if (!str3.startsWith("android-keystore://")) {
            throw new IllegalArgumentException("key URI must start with android-keystore://");
        }
        c0Var.c = str3;
        s sVarC = c0Var.c();
        synchronized (sVarC) {
            jVarM = ((j8.b) sVarC.f8189a).m();
        }
        c0 c0Var2 = new c0(2);
        c0Var2.f718e = encryptedSharedPreferences$PrefValueEncryptionScheme.getKeyTemplate();
        c0Var2.F(applicationContext, "__androidx_security_crypto_encrypted_prefs_value_keyset__", str);
        String str4 = "android-keystore://" + str2;
        if (!str4.startsWith("android-keystore://")) {
            throw new IllegalArgumentException("key URI must start with android-keystore://");
        }
        c0Var2.c = str4;
        s sVarC2 = c0Var2.c();
        synchronized (sVarC2) {
            jVarM2 = ((j8.b) sVarC2.f8189a).m();
        }
        return new c(str, applicationContext.getSharedPreferences(str, 0), (c7.a) jVarM2.u(c7.a.class), (c7.d) jVarM.u(c7.d.class));
    }

    public static boolean d(String str) {
        return "__androidx_security_crypto_encrypted_prefs_key_keyset__".equals(str) || "__androidx_security_crypto_encrypted_prefs_value_keyset__".equals(str);
    }

    public final String b(String str) {
        if (str == null) {
            str = "__NULL__";
        }
        try {
            try {
                return new String(g.b(this.f2282e.a(str.getBytes(StandardCharsets.UTF_8), this.c.getBytes())), "US-ASCII");
            } catch (UnsupportedEncodingException e3) {
                throw new AssertionError(e3);
            }
        } catch (GeneralSecurityException e10) {
            throw new SecurityException("Could not encrypt key. " + e10.getMessage(), e10);
        }
    }

    public final Object c(String str) {
        if (d(str)) {
            throw new SecurityException(androidx.view.e.l(str, " is a reserved key for the encryption keyset."));
        }
        if (str == null) {
            str = "__NULL__";
        }
        try {
            String strB = b(str);
            String string = this.f2280a.getString(strB, null);
            if (string == null) {
                return null;
            }
            byte[] bArrA = g.a(string);
            c7.a aVar = this.d;
            Charset charset = StandardCharsets.UTF_8;
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(aVar.b(bArrA, strB.getBytes(charset)));
            byteBufferWrap.position(0);
            switch (a.f2277a[EncryptedSharedPreferences$EncryptedType.fromId(byteBufferWrap.getInt()).ordinal()]) {
                case 1:
                    int i9 = byteBufferWrap.getInt();
                    ByteBuffer byteBufferSlice = byteBufferWrap.slice();
                    byteBufferWrap.limit(i9);
                    String string2 = charset.decode(byteBufferSlice).toString();
                    if (string2.equals("__NULL__")) {
                        return null;
                    }
                    return string2;
                case 2:
                    return Integer.valueOf(byteBufferWrap.getInt());
                case 3:
                    return Long.valueOf(byteBufferWrap.getLong());
                case 4:
                    return Float.valueOf(byteBufferWrap.getFloat());
                case 5:
                    return Boolean.valueOf(byteBufferWrap.get() != 0);
                case 6:
                    k.c cVar = new k.c(0);
                    while (byteBufferWrap.hasRemaining()) {
                        int i10 = byteBufferWrap.getInt();
                        ByteBuffer byteBufferSlice2 = byteBufferWrap.slice();
                        byteBufferSlice2.limit(i10);
                        byteBufferWrap.position(byteBufferWrap.position() + i10);
                        cVar.add(StandardCharsets.UTF_8.decode(byteBufferSlice2).toString());
                    }
                    if (cVar.c == 1 && "__NULL__".equals(cVar.f10558b[0])) {
                        return null;
                    }
                    return cVar;
                default:
                    return null;
            }
        } catch (GeneralSecurityException e3) {
            throw new SecurityException("Could not decrypt value. " + e3.getMessage(), e3);
        }
    }

    @Override // android.content.SharedPreferences
    public final boolean contains(String str) {
        if (d(str)) {
            throw new SecurityException(androidx.view.e.l(str, " is a reserved key for the encryption keyset."));
        }
        return this.f2280a.contains(b(str));
    }

    @Override // android.content.SharedPreferences
    public final SharedPreferences.Editor edit() {
        return new b(this, this.f2280a.edit());
    }

    @Override // android.content.SharedPreferences
    public final Map getAll() {
        HashMap map = new HashMap();
        for (Map.Entry<String, ?> entry : this.f2280a.getAll().entrySet()) {
            if (!d(entry.getKey())) {
                try {
                    String str = new String(this.f2282e.b(g.a(entry.getKey()), this.c.getBytes()), StandardCharsets.UTF_8);
                    if (str.equals("__NULL__")) {
                        str = null;
                    }
                    map.put(str, c(str));
                } catch (GeneralSecurityException e3) {
                    throw new SecurityException("Could not decrypt key. " + e3.getMessage(), e3);
                }
            }
        }
        return map;
    }

    @Override // android.content.SharedPreferences
    public final boolean getBoolean(String str, boolean z10) {
        Object objC = c(str);
        return (objC == null || !(objC instanceof Boolean)) ? z10 : ((Boolean) objC).booleanValue();
    }

    @Override // android.content.SharedPreferences
    public final float getFloat(String str, float f3) {
        Object objC = c(str);
        return (objC == null || !(objC instanceof Float)) ? f3 : ((Float) objC).floatValue();
    }

    @Override // android.content.SharedPreferences
    public final int getInt(String str, int i9) {
        Object objC = c(str);
        return (objC == null || !(objC instanceof Integer)) ? i9 : ((Integer) objC).intValue();
    }

    @Override // android.content.SharedPreferences
    public final long getLong(String str, long j2) {
        Object objC = c(str);
        return (objC == null || !(objC instanceof Long)) ? j2 : ((Long) objC).longValue();
    }

    @Override // android.content.SharedPreferences
    public final String getString(String str, String str2) {
        Object objC = c(str);
        return (objC == null || !(objC instanceof String)) ? str2 : (String) objC;
    }

    @Override // android.content.SharedPreferences
    public final Set getStringSet(String str, Set set) {
        Object objC = c(str);
        Set cVar = objC instanceof Set ? (Set) objC : new k.c(0);
        return cVar.size() > 0 ? cVar : set;
    }

    @Override // android.content.SharedPreferences
    public final void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.f2281b.add(onSharedPreferenceChangeListener);
    }

    @Override // android.content.SharedPreferences
    public final void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.f2281b.remove(onSharedPreferenceChangeListener);
    }
}
