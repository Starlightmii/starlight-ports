package j7;

import com.google.crypto.tink.proto.KeyStatusType;
import com.google.crypto.tink.proto.OutputPrefixType;
import com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$MethodToInvoke;

/* JADX INFO: loaded from: classes.dex */
public final class c2 extends com.google.crypto.tink.shaded.protobuf.f0 {
    private static final c2 DEFAULT_INSTANCE;
    public static final int KEY_DATA_FIELD_NUMBER = 1;
    public static final int KEY_ID_FIELD_NUMBER = 3;
    public static final int OUTPUT_PREFIX_TYPE_FIELD_NUMBER = 4;
    private static volatile com.google.crypto.tink.shaded.protobuf.c1 PARSER = null;
    public static final int STATUS_FIELD_NUMBER = 2;
    private t1 keyData_;
    private int keyId_;
    private int outputPrefixType_;
    private int status_;

    static {
        c2 c2Var = new c2();
        DEFAULT_INSTANCE = c2Var;
        com.google.crypto.tink.shaded.protobuf.f0.k(c2.class, c2Var);
    }

    public static void m(c2 c2Var, t1 t1Var) {
        c2Var.getClass();
        c2Var.keyData_ = t1Var;
    }

    public static void n(c2 c2Var, OutputPrefixType outputPrefixType) {
        c2Var.getClass();
        c2Var.outputPrefixType_ = outputPrefixType.getNumber();
    }

    public static void o(c2 c2Var, KeyStatusType keyStatusType) {
        c2Var.getClass();
        c2Var.status_ = keyStatusType.getNumber();
    }

    public static void p(c2 c2Var, int i9) {
        c2Var.keyId_ = i9;
    }

    public static b2 v() {
        return (b2) DEFAULT_INSTANCE.c();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f0
    public final Object d(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke) {
        switch (z1.f10398a[generatedMessageLite$MethodToInvoke.ordinal()]) {
            case 1:
                return new c2();
            case 2:
                return new b2(DEFAULT_INSTANCE);
            case 3:
                return new com.google.crypto.tink.shaded.protobuf.g1(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\t\u0002\f\u0003\u000b\u0004\f", new Object[]{"keyData_", "status_", "keyId_", "outputPrefixType_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                com.google.crypto.tink.shaded.protobuf.c1 e0Var = PARSER;
                if (e0Var == null) {
                    synchronized (c2.class) {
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

    public final t1 q() {
        t1 t1Var = this.keyData_;
        return t1Var == null ? t1.p() : t1Var;
    }

    public final int r() {
        return this.keyId_;
    }

    public final OutputPrefixType s() {
        OutputPrefixType outputPrefixTypeForNumber = OutputPrefixType.forNumber(this.outputPrefixType_);
        return outputPrefixTypeForNumber == null ? OutputPrefixType.UNRECOGNIZED : outputPrefixTypeForNumber;
    }

    public final KeyStatusType t() {
        KeyStatusType keyStatusTypeForNumber = KeyStatusType.forNumber(this.status_);
        return keyStatusTypeForNumber == null ? KeyStatusType.UNRECOGNIZED : keyStatusTypeForNumber;
    }

    public final boolean u() {
        return this.keyData_ != null;
    }
}
