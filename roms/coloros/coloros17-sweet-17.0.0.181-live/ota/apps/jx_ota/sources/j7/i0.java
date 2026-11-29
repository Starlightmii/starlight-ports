package j7;

import com.google.crypto.tink.proto.HashType;
import com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$MethodToInvoke;

/* JADX INFO: loaded from: classes.dex */
public final class i0 extends com.google.crypto.tink.shaded.protobuf.f0 {
    public static final int CIPHERTEXT_SEGMENT_SIZE_FIELD_NUMBER = 1;
    private static final i0 DEFAULT_INSTANCE;
    public static final int DERIVED_KEY_SIZE_FIELD_NUMBER = 2;
    public static final int HKDF_HASH_TYPE_FIELD_NUMBER = 3;
    private static volatile com.google.crypto.tink.shaded.protobuf.c1 PARSER;
    private int ciphertextSegmentSize_;
    private int derivedKeySize_;
    private int hkdfHashType_;

    static {
        i0 i0Var = new i0();
        DEFAULT_INSTANCE = i0Var;
        com.google.crypto.tink.shaded.protobuf.f0.k(i0.class, i0Var);
    }

    public static void m(i0 i0Var) {
        i0Var.ciphertextSegmentSize_ = 4096;
    }

    public static void n(i0 i0Var) {
        i0Var.derivedKeySize_ = 32;
    }

    public static void o(i0 i0Var, HashType hashType) {
        i0Var.getClass();
        i0Var.hkdfHashType_ = hashType.getNumber();
    }

    public static i0 q() {
        return DEFAULT_INSTANCE;
    }

    public static h0 t() {
        return (h0) DEFAULT_INSTANCE.c();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f0
    public final Object d(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke) {
        switch (g0.f10363a[generatedMessageLite$MethodToInvoke.ordinal()]) {
            case 1:
                return new i0();
            case 2:
                return new h0(DEFAULT_INSTANCE);
            case 3:
                return new com.google.crypto.tink.shaded.protobuf.g1(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\u000b\u0003\f", new Object[]{"ciphertextSegmentSize_", "derivedKeySize_", "hkdfHashType_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                com.google.crypto.tink.shaded.protobuf.c1 e0Var = PARSER;
                if (e0Var == null) {
                    synchronized (i0.class) {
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

    public final int p() {
        return this.ciphertextSegmentSize_;
    }

    public final int r() {
        return this.derivedKeySize_;
    }

    public final HashType s() {
        HashType hashTypeForNumber = HashType.forNumber(this.hkdfHashType_);
        return hashTypeForNumber == null ? HashType.UNRECOGNIZED : hashTypeForNumber;
    }
}
