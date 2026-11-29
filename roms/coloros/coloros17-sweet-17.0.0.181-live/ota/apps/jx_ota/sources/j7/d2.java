package j7;

import com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$MethodToInvoke;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class d2 extends com.google.crypto.tink.shaded.protobuf.f0 {
    private static final d2 DEFAULT_INSTANCE;
    public static final int KEY_FIELD_NUMBER = 2;
    private static volatile com.google.crypto.tink.shaded.protobuf.c1 PARSER = null;
    public static final int PRIMARY_KEY_ID_FIELD_NUMBER = 1;
    private com.google.crypto.tink.shaded.protobuf.k0 key_ = com.google.crypto.tink.shaded.protobuf.f1.d;
    private int primaryKeyId_;

    static {
        d2 d2Var = new d2();
        DEFAULT_INSTANCE = d2Var;
        com.google.crypto.tink.shaded.protobuf.f0.k(d2.class, d2Var);
    }

    public static void m(d2 d2Var, int i9) {
        d2Var.primaryKeyId_ = i9;
    }

    public static void n(d2 d2Var, c2 c2Var) {
        d2Var.getClass();
        com.google.crypto.tink.shaded.protobuf.k0 k0Var = d2Var.key_;
        if (!((com.google.crypto.tink.shaded.protobuf.b) k0Var).f6808a) {
            int size = k0Var.size();
            d2Var.key_ = k0Var.c(size == 0 ? 10 : size * 2);
        }
        d2Var.key_.add(c2Var);
    }

    public static a2 s() {
        return (a2) DEFAULT_INSTANCE.c();
    }

    public static d2 t(byte[] bArr, com.google.crypto.tink.shaded.protobuf.x xVar) {
        return (d2) com.google.crypto.tink.shaded.protobuf.f0.j(DEFAULT_INSTANCE, bArr, xVar);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f0
    public final Object d(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke) {
        switch (z1.f10398a[generatedMessageLite$MethodToInvoke.ordinal()]) {
            case 1:
                return new d2();
            case 2:
                return new a2(DEFAULT_INSTANCE);
            case 3:
                return new com.google.crypto.tink.shaded.protobuf.g1(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{"primaryKeyId_", "key_", c2.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                com.google.crypto.tink.shaded.protobuf.c1 e0Var = PARSER;
                if (e0Var == null) {
                    synchronized (d2.class) {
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

    public final c2 o(int i9) {
        return (c2) this.key_.get(i9);
    }

    public final int p() {
        return this.key_.size();
    }

    public final List q() {
        return this.key_;
    }

    public final int r() {
        return this.primaryKeyId_;
    }
}
