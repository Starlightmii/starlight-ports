package androidx.security.crypto;

import c7.f;
import com.google.crypto.tink.KeyTemplate$OutputPrefixType;
import com.google.crypto.tink.proto.HashType;
import j7.e0;
import j7.f0;
import j7.h0;
import j7.i0;
import java.util.Collections;
import java.util.HashMap;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes.dex */
public final class EncryptedFile$FileEncryptionScheme {
    public static final EncryptedFile$FileEncryptionScheme AES256_GCM_HKDF_4KB;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ EncryptedFile$FileEncryptionScheme[] f2272a;
    private final f mStreamingAeadKeyTemplate;

    static {
        HashType hashType = HashType.SHA256;
        h0 h0VarT = i0.t();
        h0VarT.d();
        i0.m((i0) h0VarT.f6817b);
        h0VarT.d();
        i0.n((i0) h0VarT.f6817b);
        h0VarT.d();
        i0.o((i0) h0VarT.f6817b, hashType);
        i0 i0Var = (i0) h0VarT.b();
        e0 e0VarO = f0.o();
        e0VarO.d();
        f0.n((f0) e0VarO.f6817b);
        e0VarO.d();
        f0.m((f0) e0VarO.f6817b, i0Var);
        f0 f0Var = (f0) e0VarO.b();
        d7.d[] dVarArr = {new d7.d(12, l7.c.class)};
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
        EncryptedFile$FileEncryptionScheme encryptedFile$FileEncryptionScheme = new EncryptedFile$FileEncryptionScheme(f.a("type.googleapis.com/google.crypto.tink.AesGcmHkdfStreamingKey", f0Var.b(), KeyTemplate$OutputPrefixType.RAW));
        AES256_GCM_HKDF_4KB = encryptedFile$FileEncryptionScheme;
        f2272a = new EncryptedFile$FileEncryptionScheme[]{encryptedFile$FileEncryptionScheme};
    }

    public EncryptedFile$FileEncryptionScheme(f fVar) {
        super("AES256_GCM_HKDF_4KB", 0);
        this.mStreamingAeadKeyTemplate = fVar;
    }

    public static EncryptedFile$FileEncryptionScheme valueOf(String str) {
        return (EncryptedFile$FileEncryptionScheme) Enum.valueOf(EncryptedFile$FileEncryptionScheme.class, str);
    }

    public static EncryptedFile$FileEncryptionScheme[] values() {
        return (EncryptedFile$FileEncryptionScheme[]) f2272a.clone();
    }

    public f getKeyTemplate() {
        return this.mStreamingAeadKeyTemplate;
    }
}
