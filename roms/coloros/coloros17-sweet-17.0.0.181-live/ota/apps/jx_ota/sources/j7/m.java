package j7;

import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$MethodToInvoke;

/* JADX INFO: loaded from: classes.dex */
public final class m extends com.google.crypto.tink.shaded.protobuf.f0 {
    public static final int AES_CTR_KEY_FORMAT_FIELD_NUMBER = 1;
    private static final m DEFAULT_INSTANCE;
    public static final int HMAC_KEY_FORMAT_FIELD_NUMBER = 2;
    private static volatile com.google.crypto.tink.shaded.protobuf.c1 PARSER;
    private r aesCtrKeyFormat_;
    private o1 hmacKeyFormat_;

    static {
        m mVar = new m();
        DEFAULT_INSTANCE = mVar;
        com.google.crypto.tink.shaded.protobuf.f0.k(m.class, mVar);
    }

    public static m o(ByteString byteString, com.google.crypto.tink.shaded.protobuf.x xVar) {
        return (m) com.google.crypto.tink.shaded.protobuf.f0.i(DEFAULT_INSTANCE, byteString, xVar);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f0
    public final Object d(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke) {
        switch (l.f10375a[generatedMessageLite$MethodToInvoke.ordinal()]) {
            case 1:
                return new m();
            case 2:
                return new e(DEFAULT_INSTANCE);
            case 3:
                return new com.google.crypto.tink.shaded.protobuf.g1(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\t\u0002\t", new Object[]{"aesCtrKeyFormat_", "hmacKeyFormat_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                com.google.crypto.tink.shaded.protobuf.c1 e0Var = PARSER;
                if (e0Var == null) {
                    synchronized (m.class) {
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

    public final r m() {
        r rVar = this.aesCtrKeyFormat_;
        return rVar == null ? r.m() : rVar;
    }

    public final o1 n() {
        o1 o1Var = this.hmacKeyFormat_;
        return o1Var == null ? o1.m() : o1Var;
    }
}
