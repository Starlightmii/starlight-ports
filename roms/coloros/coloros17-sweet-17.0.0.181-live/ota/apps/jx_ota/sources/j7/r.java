package j7;

import com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$MethodToInvoke;

/* JADX INFO: loaded from: classes.dex */
public final class r extends com.google.crypto.tink.shaded.protobuf.f0 {
    private static final r DEFAULT_INSTANCE;
    public static final int KEY_SIZE_FIELD_NUMBER = 2;
    public static final int PARAMS_FIELD_NUMBER = 1;
    private static volatile com.google.crypto.tink.shaded.protobuf.c1 PARSER;
    private int keySize_;
    private t params_;

    static {
        r rVar = new r();
        DEFAULT_INSTANCE = rVar;
        com.google.crypto.tink.shaded.protobuf.f0.k(r.class, rVar);
    }

    public static r m() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f0
    public final Object d(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke) {
        switch (q.f10383a[generatedMessageLite$MethodToInvoke.ordinal()]) {
            case 1:
                return new r();
            case 2:
                return new e(DEFAULT_INSTANCE);
            case 3:
                return new com.google.crypto.tink.shaded.protobuf.g1(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\t\u0002\u000b", new Object[]{"params_", "keySize_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                com.google.crypto.tink.shaded.protobuf.c1 e0Var = PARSER;
                if (e0Var == null) {
                    synchronized (r.class) {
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

    public final int n() {
        return this.keySize_;
    }

    public final t o() {
        t tVar = this.params_;
        return tVar == null ? t.m() : tVar;
    }
}
