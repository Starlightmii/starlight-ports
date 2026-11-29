package j7;

import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$MethodToInvoke;

/* JADX INFO: loaded from: classes.dex */
public final class k extends com.google.crypto.tink.shaded.protobuf.f0 {
    public static final int AES_CTR_KEY_FIELD_NUMBER = 2;
    private static final k DEFAULT_INSTANCE;
    public static final int HMAC_KEY_FIELD_NUMBER = 3;
    private static volatile com.google.crypto.tink.shaded.protobuf.c1 PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private p aesCtrKey_;
    private m1 hmacKey_;
    private int version_;

    static {
        k kVar = new k();
        DEFAULT_INSTANCE = kVar;
        com.google.crypto.tink.shaded.protobuf.f0.k(k.class, kVar);
    }

    public static void m(k kVar) {
        kVar.version_ = 0;
    }

    public static void n(k kVar, p pVar) {
        kVar.getClass();
        pVar.getClass();
        kVar.aesCtrKey_ = pVar;
    }

    public static void o(k kVar, m1 m1Var) {
        kVar.getClass();
        m1Var.getClass();
        kVar.hmacKey_ = m1Var;
    }

    public static j s() {
        return (j) DEFAULT_INSTANCE.c();
    }

    public static k t(ByteString byteString, com.google.crypto.tink.shaded.protobuf.x xVar) {
        return (k) com.google.crypto.tink.shaded.protobuf.f0.i(DEFAULT_INSTANCE, byteString, xVar);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f0
    public final Object d(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke) {
        switch (i.f10371a[generatedMessageLite$MethodToInvoke.ordinal()]) {
            case 1:
                return new k();
            case 2:
                return new j(DEFAULT_INSTANCE);
            case 3:
                return new com.google.crypto.tink.shaded.protobuf.g1(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\t\u0003\t", new Object[]{"version_", "aesCtrKey_", "hmacKey_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                com.google.crypto.tink.shaded.protobuf.c1 e0Var = PARSER;
                if (e0Var == null) {
                    synchronized (k.class) {
                        try {
                            e0Var = PARSER;
                            if (e0Var == null) {
                                e0Var = new com.google.crypto.tink.shaded.protobuf.e0();
                                PARSER = e0Var;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                }
                return e0Var;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public final p p() {
        p pVar = this.aesCtrKey_;
        return pVar == null ? p.p() : pVar;
    }

    public final m1 q() {
        m1 m1Var = this.hmacKey_;
        return m1Var == null ? m1.p() : m1Var;
    }

    public final int r() {
        return this.version_;
    }
}
