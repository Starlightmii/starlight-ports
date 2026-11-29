package j7;

import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$MethodToInvoke;

/* JADX INFO: loaded from: classes.dex */
public final class p extends com.google.crypto.tink.shaded.protobuf.f0 {
    private static final p DEFAULT_INSTANCE;
    public static final int KEY_VALUE_FIELD_NUMBER = 3;
    public static final int PARAMS_FIELD_NUMBER = 2;
    private static volatile com.google.crypto.tink.shaded.protobuf.c1 PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private ByteString keyValue_ = ByteString.EMPTY;
    private t params_;
    private int version_;

    static {
        p pVar = new p();
        DEFAULT_INSTANCE = pVar;
        com.google.crypto.tink.shaded.protobuf.f0.k(p.class, pVar);
    }

    public static void m(p pVar) {
        pVar.version_ = 0;
    }

    public static void n(p pVar, t tVar) {
        pVar.getClass();
        tVar.getClass();
        pVar.params_ = tVar;
    }

    public static void o(p pVar, ByteString byteString) {
        pVar.getClass();
        byteString.getClass();
        pVar.keyValue_ = byteString;
    }

    public static p p() {
        return DEFAULT_INSTANCE;
    }

    public static o t() {
        return (o) DEFAULT_INSTANCE.c();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f0
    public final Object d(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke) {
        switch (n.f10378a[generatedMessageLite$MethodToInvoke.ordinal()]) {
            case 1:
                return new p();
            case 2:
                return new o(DEFAULT_INSTANCE);
            case 3:
                return new com.google.crypto.tink.shaded.protobuf.g1(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\t\u0003\n", new Object[]{"version_", "params_", "keyValue_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                com.google.crypto.tink.shaded.protobuf.c1 e0Var = PARSER;
                if (e0Var == null) {
                    synchronized (p.class) {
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

    public final t r() {
        t tVar = this.params_;
        return tVar == null ? t.m() : tVar;
    }

    public final int s() {
        return this.version_;
    }
}
