package j7;

import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$MethodToInvoke;

/* JADX INFO: loaded from: classes.dex */
public final class j1 extends com.google.crypto.tink.shaded.protobuf.f0 {
    private static final j1 DEFAULT_INSTANCE;
    public static final int ENCRYPTED_KEYSET_FIELD_NUMBER = 2;
    public static final int KEYSET_INFO_FIELD_NUMBER = 3;
    private static volatile com.google.crypto.tink.shaded.protobuf.c1 PARSER;
    private ByteString encryptedKeyset_ = ByteString.EMPTY;
    private i2 keysetInfo_;

    static {
        j1 j1Var = new j1();
        DEFAULT_INSTANCE = j1Var;
        com.google.crypto.tink.shaded.protobuf.f0.k(j1.class, j1Var);
    }

    public static void m(j1 j1Var, ByteString byteString) {
        j1Var.getClass();
        byteString.getClass();
        j1Var.encryptedKeyset_ = byteString;
    }

    public static void n(j1 j1Var, i2 i2Var) {
        j1Var.getClass();
        j1Var.keysetInfo_ = i2Var;
    }

    public static i1 p() {
        return (i1) DEFAULT_INSTANCE.c();
    }

    public static j1 q(byte[] bArr, com.google.crypto.tink.shaded.protobuf.x xVar) {
        return (j1) com.google.crypto.tink.shaded.protobuf.f0.j(DEFAULT_INSTANCE, bArr, xVar);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f0
    public final Object d(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke) {
        switch (h1.f10370a[generatedMessageLite$MethodToInvoke.ordinal()]) {
            case 1:
                return new j1();
            case 2:
                return new i1(DEFAULT_INSTANCE);
            case 3:
                return new com.google.crypto.tink.shaded.protobuf.g1(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0002\u0003\u0002\u0000\u0000\u0000\u0002\n\u0003\t", new Object[]{"encryptedKeyset_", "keysetInfo_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                com.google.crypto.tink.shaded.protobuf.c1 e0Var = PARSER;
                if (e0Var == null) {
                    synchronized (j1.class) {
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

    public final ByteString o() {
        return this.encryptedKeyset_;
    }
}
