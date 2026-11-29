package androidx.security.crypto;

import c7.f;
import com.google.crypto.tink.KeyTemplate$OutputPrefixType;
import j7.n0;
import j7.o0;
import java.util.Collections;
import java.util.HashMap;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes.dex */
public final class EncryptedSharedPreferences$PrefValueEncryptionScheme {
    public static final EncryptedSharedPreferences$PrefValueEncryptionScheme AES256_GCM;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ EncryptedSharedPreferences$PrefValueEncryptionScheme[] f2275a;
    private final f mAeadKeyTemplate;

    static {
        KeyTemplate$OutputPrefixType keyTemplate$OutputPrefixType = KeyTemplate$OutputPrefixType.TINK;
        n0 n0VarO = o0.o();
        n0VarO.d();
        o0.m((o0) n0VarO.f6817b);
        o0 o0Var = (o0) n0VarO.b();
        d7.d[] dVarArr = {new d7.d(3, c7.a.class)};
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
        EncryptedSharedPreferences$PrefValueEncryptionScheme encryptedSharedPreferences$PrefValueEncryptionScheme = new EncryptedSharedPreferences$PrefValueEncryptionScheme(f.a("type.googleapis.com/google.crypto.tink.AesGcmKey", o0Var.b(), keyTemplate$OutputPrefixType));
        AES256_GCM = encryptedSharedPreferences$PrefValueEncryptionScheme;
        f2275a = new EncryptedSharedPreferences$PrefValueEncryptionScheme[]{encryptedSharedPreferences$PrefValueEncryptionScheme};
    }

    public EncryptedSharedPreferences$PrefValueEncryptionScheme(f fVar) {
        super("AES256_GCM", 0);
        this.mAeadKeyTemplate = fVar;
    }

    public static EncryptedSharedPreferences$PrefValueEncryptionScheme valueOf(String str) {
        return (EncryptedSharedPreferences$PrefValueEncryptionScheme) Enum.valueOf(EncryptedSharedPreferences$PrefValueEncryptionScheme.class, str);
    }

    public static EncryptedSharedPreferences$PrefValueEncryptionScheme[] values() {
        return (EncryptedSharedPreferences$PrefValueEncryptionScheme[]) f2275a.clone();
    }

    public f getKeyTemplate() {
        return this.mAeadKeyTemplate;
    }
}
