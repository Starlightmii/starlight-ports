package j7;

import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$MethodToInvoke;

/* JADX INFO: loaded from: classes.dex */
public final class w extends com.google.crypto.tink.shaded.protobuf.f0 {
    private static final w DEFAULT_INSTANCE;
    public static final int KEY_VALUE_FIELD_NUMBER = 3;
    public static final int PARAMS_FIELD_NUMBER = 2;
    private static volatile com.google.crypto.tink.shaded.protobuf.c1 PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private ByteString keyValue_ = ByteString.EMPTY;
    private a0 params_;
    private int version_;

    static {
        w wVar = new w();
        DEFAULT_INSTANCE = wVar;
        com.google.crypto.tink.shaded.protobuf.f0.k(w.class, wVar);
    }

    public static void m(w wVar) {
        wVar.version_ = 0;
    }

    public static void n(w wVar, a0 a0Var) {
        wVar.getClass();
        a0Var.getClass();
        wVar.params_ = a0Var;
    }

    public static void o(w wVar, ByteString byteString) {
        wVar.getClass();
        byteString.getClass();
        wVar.keyValue_ = byteString;
    }

    public static v s() {
        return (v) DEFAULT_INSTANCE.c();
    }

    public static w t(ByteString byteString, com.google.crypto.tink.shaded.protobuf.x xVar) {
        return (w) com.google.crypto.tink.shaded.protobuf.f0.i(DEFAULT_INSTANCE, byteString, xVar);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f0
    public final Object d(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke) {
        switch (u.f10389a[generatedMessageLite$MethodToInvoke.ordinal()]) {
            case 1:
                return new w();
            case 2:
                return new v(DEFAULT_INSTANCE);
            case 3:
                return new com.google.crypto.tink.shaded.protobuf.g1(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\t\u0003\n", new Object[]{"version_", "params_", "keyValue_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                com.google.crypto.tink.shaded.protobuf.c1 e0Var = PARSER;
                if (e0Var == null) {
                    synchronized (w.class) {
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

    public final ByteString p() {
        return this.keyValue_;
    }

    public final a0 q() {
        a0 a0Var = this.params_;
        return a0Var == null ? a0.m() : a0Var;
    }

    public final int r() {
        return this.version_;
    }
}
