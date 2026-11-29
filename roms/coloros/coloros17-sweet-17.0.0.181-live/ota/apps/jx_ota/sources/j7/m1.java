package j7;

import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$MethodToInvoke;

/* JADX INFO: loaded from: classes.dex */
public final class m1 extends com.google.crypto.tink.shaded.protobuf.f0 {
    private static final m1 DEFAULT_INSTANCE;
    public static final int KEY_VALUE_FIELD_NUMBER = 3;
    public static final int PARAMS_FIELD_NUMBER = 2;
    private static volatile com.google.crypto.tink.shaded.protobuf.c1 PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private ByteString keyValue_ = ByteString.EMPTY;
    private q1 params_;
    private int version_;

    static {
        m1 m1Var = new m1();
        DEFAULT_INSTANCE = m1Var;
        com.google.crypto.tink.shaded.protobuf.f0.k(m1.class, m1Var);
    }

    public static void m(m1 m1Var) {
        m1Var.version_ = 0;
    }

    public static void n(m1 m1Var, q1 q1Var) {
        m1Var.getClass();
        q1Var.getClass();
        m1Var.params_ = q1Var;
    }

    public static void o(m1 m1Var, ByteString byteString) {
        m1Var.getClass();
        byteString.getClass();
        m1Var.keyValue_ = byteString;
    }

    public static m1 p() {
        return DEFAULT_INSTANCE;
    }

    public static l1 t() {
        return (l1) DEFAULT_INSTANCE.c();
    }

    public static m1 u(ByteString byteString, com.google.crypto.tink.shaded.protobuf.x xVar) {
        return (m1) com.google.crypto.tink.shaded.protobuf.f0.i(DEFAULT_INSTANCE, byteString, xVar);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f0
    public final Object d(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke) {
        switch (k1.f10374a[generatedMessageLite$MethodToInvoke.ordinal()]) {
            case 1:
                return new m1();
            case 2:
                return new l1(DEFAULT_INSTANCE);
            case 3:
                return new com.google.crypto.tink.shaded.protobuf.g1(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\t\u0003\n", new Object[]{"version_", "params_", "keyValue_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                com.google.crypto.tink.shaded.protobuf.c1 e0Var = PARSER;
                if (e0Var == null) {
                    synchronized (m1.class) {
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

    public final ByteString q() {
        return this.keyValue_;
    }

    public final q1 r() {
        q1 q1Var = this.params_;
        return q1Var == null ? q1.m() : q1Var;
    }

    public final int s() {
        return this.version_;
    }
}
