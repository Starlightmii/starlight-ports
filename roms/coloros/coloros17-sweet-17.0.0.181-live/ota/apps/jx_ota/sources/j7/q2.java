package j7;

import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$MethodToInvoke;

/* JADX INFO: loaded from: classes.dex */
public final class q2 extends com.google.crypto.tink.shaded.protobuf.f0 {
    private static final q2 DEFAULT_INSTANCE;
    public static final int PARAMS_FIELD_NUMBER = 2;
    private static volatile com.google.crypto.tink.shaded.protobuf.c1 PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private s2 params_;
    private int version_;

    static {
        q2 q2Var = new q2();
        DEFAULT_INSTANCE = q2Var;
        com.google.crypto.tink.shaded.protobuf.f0.k(q2.class, q2Var);
    }

    public static void m(q2 q2Var) {
        q2Var.version_ = 0;
    }

    public static void n(q2 q2Var, s2 s2Var) {
        q2Var.getClass();
        s2Var.getClass();
        q2Var.params_ = s2Var;
    }

    public static p2 q() {
        return (p2) DEFAULT_INSTANCE.c();
    }

    public static q2 r(ByteString byteString, com.google.crypto.tink.shaded.protobuf.x xVar) {
        return (q2) com.google.crypto.tink.shaded.protobuf.f0.i(DEFAULT_INSTANCE, byteString, xVar);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f0
    public final Object d(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke) {
        switch (o2.f10380a[generatedMessageLite$MethodToInvoke.ordinal()]) {
            case 1:
                return new q2();
            case 2:
                return new p2(DEFAULT_INSTANCE);
            case 3:
                return new com.google.crypto.tink.shaded.protobuf.g1(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\t", new Object[]{"version_", "params_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                com.google.crypto.tink.shaded.protobuf.c1 e0Var = PARSER;
                if (e0Var == null) {
                    synchronized (q2.class) {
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

    public final s2 o() {
        s2 s2Var = this.params_;
        return s2Var == null ? s2.m() : s2Var;
    }

    public final int p() {
        return this.version_;
    }
}
