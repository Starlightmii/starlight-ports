package j7;

import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$MethodToInvoke;

/* JADX INFO: loaded from: classes.dex */
public final class x2 extends com.google.crypto.tink.shaded.protobuf.f0 {
    private static final x2 DEFAULT_INSTANCE;
    public static final int KEY_VALUE_FIELD_NUMBER = 3;
    private static volatile com.google.crypto.tink.shaded.protobuf.c1 PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private ByteString keyValue_ = ByteString.EMPTY;
    private int version_;

    static {
        x2 x2Var = new x2();
        DEFAULT_INSTANCE = x2Var;
        com.google.crypto.tink.shaded.protobuf.f0.k(x2.class, x2Var);
    }

    public static void m(x2 x2Var) {
        x2Var.version_ = 0;
    }

    public static void n(x2 x2Var, ByteString byteString) {
        x2Var.getClass();
        byteString.getClass();
        x2Var.keyValue_ = byteString;
    }

    public static w2 q() {
        return (w2) DEFAULT_INSTANCE.c();
    }

    public static x2 r(ByteString byteString, com.google.crypto.tink.shaded.protobuf.x xVar) {
        return (x2) com.google.crypto.tink.shaded.protobuf.f0.i(DEFAULT_INSTANCE, byteString, xVar);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f0
    public final Object d(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke) {
        switch (v2.f10392a[generatedMessageLite$MethodToInvoke.ordinal()]) {
            case 1:
                return new x2();
            case 2:
                return new w2(DEFAULT_INSTANCE);
            case 3:
                return new com.google.crypto.tink.shaded.protobuf.g1(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0003\u0002\u0000\u0000\u0000\u0001\u000b\u0003\n", new Object[]{"version_", "keyValue_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                com.google.crypto.tink.shaded.protobuf.c1 e0Var = PARSER;
                if (e0Var == null) {
                    synchronized (x2.class) {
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
        return this.keyValue_;
    }

    public final int p() {
        return this.version_;
    }
}
