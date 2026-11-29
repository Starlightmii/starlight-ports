package j7;

import com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$MethodToInvoke;

/* JADX INFO: loaded from: classes.dex */
public final class i2 extends com.google.crypto.tink.shaded.protobuf.f0 {
    private static final i2 DEFAULT_INSTANCE;
    public static final int KEY_INFO_FIELD_NUMBER = 2;
    private static volatile com.google.crypto.tink.shaded.protobuf.c1 PARSER = null;
    public static final int PRIMARY_KEY_ID_FIELD_NUMBER = 1;
    private com.google.crypto.tink.shaded.protobuf.k0 keyInfo_ = com.google.crypto.tink.shaded.protobuf.f1.d;
    private int primaryKeyId_;

    static {
        i2 i2Var = new i2();
        DEFAULT_INSTANCE = i2Var;
        com.google.crypto.tink.shaded.protobuf.f0.k(i2.class, i2Var);
    }

    public static void m(i2 i2Var, int i9) {
        i2Var.primaryKeyId_ = i9;
    }

    public static void n(i2 i2Var, h2 h2Var) {
        i2Var.getClass();
        com.google.crypto.tink.shaded.protobuf.k0 k0Var = i2Var.keyInfo_;
        if (!((com.google.crypto.tink.shaded.protobuf.b) k0Var).f6808a) {
            int size = k0Var.size();
            i2Var.keyInfo_ = k0Var.c(size == 0 ? 10 : size * 2);
        }
        i2Var.keyInfo_.add(h2Var);
    }

    public static f2 p() {
        return (f2) DEFAULT_INSTANCE.c();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f0
    public final Object d(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke) {
        switch (e2.f10361a[generatedMessageLite$MethodToInvoke.ordinal()]) {
            case 1:
                return new i2();
            case 2:
                return new f2(DEFAULT_INSTANCE);
            case 3:
                return new com.google.crypto.tink.shaded.protobuf.g1(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{"primaryKeyId_", "keyInfo_", h2.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                com.google.crypto.tink.shaded.protobuf.c1 e0Var = PARSER;
                if (e0Var == null) {
                    synchronized (i2.class) {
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

    public final h2 o() {
        return (h2) this.keyInfo_.get(0);
    }
}
