package j7;

import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$MethodToInvoke;

/* JADX INFO: loaded from: classes.dex */
public final class s2 extends com.google.crypto.tink.shaded.protobuf.f0 {
    private static final s2 DEFAULT_INSTANCE;
    public static final int DEK_TEMPLATE_FIELD_NUMBER = 2;
    public static final int KEK_URI_FIELD_NUMBER = 1;
    private static volatile com.google.crypto.tink.shaded.protobuf.c1 PARSER;
    private w1 dekTemplate_;
    private String kekUri_ = "";

    static {
        s2 s2Var = new s2();
        DEFAULT_INSTANCE = s2Var;
        com.google.crypto.tink.shaded.protobuf.f0.k(s2.class, s2Var);
    }

    public static s2 m() {
        return DEFAULT_INSTANCE;
    }

    public static s2 p(ByteString byteString, com.google.crypto.tink.shaded.protobuf.x xVar) {
        return (s2) com.google.crypto.tink.shaded.protobuf.f0.i(DEFAULT_INSTANCE, byteString, xVar);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f0
    public final Object d(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke) {
        switch (r2.f10385a[generatedMessageLite$MethodToInvoke.ordinal()]) {
            case 1:
                return new s2();
            case 2:
                return new e(DEFAULT_INSTANCE);
            case 3:
                return new com.google.crypto.tink.shaded.protobuf.g1(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002\t", new Object[]{"kekUri_", "dekTemplate_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                com.google.crypto.tink.shaded.protobuf.c1 e0Var = PARSER;
                if (e0Var == null) {
                    synchronized (s2.class) {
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

    public final w1 n() {
        w1 w1Var = this.dekTemplate_;
        return w1Var == null ? w1.p() : w1Var;
    }

    public final String o() {
        return this.kekUri_;
    }
}
