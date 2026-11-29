package androidx.security.crypto;

import c7.f;
import com.google.crypto.tink.KeyTemplate$OutputPrefixType;
import j7.y0;
import j7.z0;
import java.util.Collections;
import java.util.HashMap;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes.dex */
public final class EncryptedSharedPreferences$PrefKeyEncryptionScheme {
    public static final EncryptedSharedPreferences$PrefKeyEncryptionScheme AES256_SIV;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ EncryptedSharedPreferences$PrefKeyEncryptionScheme[] f2274a;
    private final f mDeterministicAeadKeyTemplate;

    static {
        KeyTemplate$OutputPrefixType keyTemplate$OutputPrefixType = KeyTemplate$OutputPrefixType.TINK;
        y0 y0VarO = z0.o();
        y0VarO.d();
        z0.m((z0) y0VarO.f6817b);
        z0 z0Var = (z0) y0VarO.b();
        d7.d[] dVarArr = {new d7.d(9, c7.d.class)};
        HashMap map = new HashMap();
        d7.d dVar = dVarArr[0];
        boolean zContainsKey = map.containsKey(dVar.f8486a);
        Class cls = dVar.f8486a;
        if (zContainsKey) {
            throw new IllegalArgumentException(androidx.view.e.j(cls, new StringBuilder("KeyTypeManager constructed with duplicate factories for primitive ")));
        }
        map.put(cls, dVar);
        Class cls2 = dVarArr[0].f8486a;
        Collections.unmodifiableMap(map);
        EncryptedSharedPreferences$PrefKeyEncryptionScheme encryptedSharedPreferences$PrefKeyEncryptionScheme = new EncryptedSharedPreferences$PrefKeyEncryptionScheme(f.a("type.googleapis.com/google.crypto.tink.AesSivKey", z0Var.b(), keyTemplate$OutputPrefixType));
        AES256_SIV = encryptedSharedPreferences$PrefKeyEncryptionScheme;
        f2274a = new EncryptedSharedPreferences$PrefKeyEncryptionScheme[]{encryptedSharedPreferences$PrefKeyEncryptionScheme};
    }

    public EncryptedSharedPreferences$PrefKeyEncryptionScheme(f fVar) {
        super("AES256_SIV", 0);
        this.mDeterministicAeadKeyTemplate = fVar;
    }

    public static EncryptedSharedPreferences$PrefKeyEncryptionScheme valueOf(String str) {
        return (EncryptedSharedPreferences$PrefKeyEncryptionScheme) Enum.valueOf(EncryptedSharedPreferences$PrefKeyEncryptionScheme.class, str);
    }

    public static EncryptedSharedPreferences$PrefKeyEncryptionScheme[] values() {
        return (EncryptedSharedPreferences$PrefKeyEncryptionScheme[]) f2274a.clone();
    }

    public f getKeyTemplate() {
        return this.mDeterministicAeadKeyTemplate;
    }
}
