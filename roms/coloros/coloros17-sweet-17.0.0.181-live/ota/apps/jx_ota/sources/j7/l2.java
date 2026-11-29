package j7;

import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$MethodToInvoke;

/* JADX INFO: loaded from: classes.dex */
public final class l2 extends com.google.crypto.tink.shaded.protobuf.f0 {
    private static final l2 DEFAULT_INSTANCE;
    public static final int PARAMS_FIELD_NUMBER = 2;
    private static volatile com.google.crypto.tink.shaded.protobuf.c1 PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private n2 params_;
    private int version_;

    static {
        l2 l2Var = new l2();
        DEFAULT_INSTANCE = l2Var;
        com.google.crypto.tink.shaded.protobuf.f0.k(l2.class, l2Var);
    }

    public static void m(l2 l2Var) {
        l2Var.version_ = 0;
    }

    public static void n(l2 l2Var, n2 n2Var) {
        l2Var.getClass();
        n2Var.getClass();
        l2Var.params_ = n2Var;
    }

    public static k2 q() {
        return (k2) DEFAULT_INSTANCE.c();
    }

    public static l2 r(ByteString byteString, com.google.crypto.tink.shaded.protobuf.x xVar) {
        return (l2) com.google.crypto.tink.shaded.protobuf.f0.i(DEFAULT_INSTANCE, byteString, xVar);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f0
    public final Object d(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke) {
        switch (j2.f10373a[generatedMessageLite$MethodToInvoke.ordinal()]) {
            case 1:
                return new l2();
            case 2:
                return new k2(DEFAULT_INSTANCE);
            case 3:
                return new com.google.crypto.tink.shaded.protobuf.g1(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\t", new Object[]{"version_", "params_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                com.google.crypto.tink.shaded.protobuf.c1 e0Var = PARSER;
                if (e0Var == null) {
                    synchronized (l2.class) {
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

    public final n2 o() {
        n2 n2Var = this.params_;
        return n2Var == null ? n2.m() : n2Var;
    }

    public final int p() {
        return this.version_;
    }
}
