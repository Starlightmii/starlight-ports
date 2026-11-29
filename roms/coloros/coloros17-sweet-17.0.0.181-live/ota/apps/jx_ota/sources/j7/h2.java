package j7;

import com.google.crypto.tink.proto.KeyStatusType;
import com.google.crypto.tink.proto.OutputPrefixType;
import com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$MethodToInvoke;

/* JADX INFO: loaded from: classes.dex */
public final class h2 extends com.google.crypto.tink.shaded.protobuf.f0 {
    private static final h2 DEFAULT_INSTANCE;
    public static final int KEY_ID_FIELD_NUMBER = 3;
    public static final int OUTPUT_PREFIX_TYPE_FIELD_NUMBER = 4;
    private static volatile com.google.crypto.tink.shaded.protobuf.c1 PARSER = null;
    public static final int STATUS_FIELD_NUMBER = 2;
    public static final int TYPE_URL_FIELD_NUMBER = 1;
    private int keyId_;
    private int outputPrefixType_;
    private int status_;
    private String typeUrl_ = "";

    static {
        h2 h2Var = new h2();
        DEFAULT_INSTANCE = h2Var;
        com.google.crypto.tink.shaded.protobuf.f0.k(h2.class, h2Var);
    }

    public static void m(h2 h2Var, String str) {
        h2Var.getClass();
        str.getClass();
        h2Var.typeUrl_ = str;
    }

    public static void n(h2 h2Var, OutputPrefixType outputPrefixType) {
        h2Var.getClass();
        h2Var.outputPrefixType_ = outputPrefixType.getNumber();
    }

    public static void o(h2 h2Var, KeyStatusType keyStatusType) {
        h2Var.getClass();
        h2Var.status_ = keyStatusType.getNumber();
    }

    public static void p(h2 h2Var, int i9) {
        h2Var.keyId_ = i9;
    }

    public static g2 r() {
        return (g2) DEFAULT_INSTANCE.c();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f0
    public final Object d(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke) {
        switch (e2.f10361a[generatedMessageLite$MethodToInvoke.ordinal()]) {
            case 1:
                return new h2();
            case 2:
                return new g2(DEFAULT_INSTANCE);
            case 3:
                return new com.google.crypto.tink.shaded.protobuf.g1(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001Ȉ\u0002\f\u0003\u000b\u0004\f", new Object[]{"typeUrl_", "status_", "keyId_", "outputPrefixType_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                com.google.crypto.tink.shaded.protobuf.c1 e0Var = PARSER;
                if (e0Var == null) {
                    synchronized (h2.class) {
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

    public final int q() {
        return this.keyId_;
    }
}
