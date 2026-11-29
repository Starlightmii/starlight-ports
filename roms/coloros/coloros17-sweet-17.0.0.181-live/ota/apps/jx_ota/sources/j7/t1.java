package j7;

import com.google.crypto.tink.proto.KeyData$KeyMaterialType;
import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$MethodToInvoke;

/* JADX INFO: loaded from: classes.dex */
public final class t1 extends com.google.crypto.tink.shaded.protobuf.f0 {
    private static final t1 DEFAULT_INSTANCE;
    public static final int KEY_MATERIAL_TYPE_FIELD_NUMBER = 3;
    private static volatile com.google.crypto.tink.shaded.protobuf.c1 PARSER = null;
    public static final int TYPE_URL_FIELD_NUMBER = 1;
    public static final int VALUE_FIELD_NUMBER = 2;
    private int keyMaterialType_;
    private String typeUrl_ = "";
    private ByteString value_ = ByteString.EMPTY;

    static {
        t1 t1Var = new t1();
        DEFAULT_INSTANCE = t1Var;
        com.google.crypto.tink.shaded.protobuf.f0.k(t1.class, t1Var);
    }

    public static void m(t1 t1Var, String str) {
        t1Var.getClass();
        str.getClass();
        t1Var.typeUrl_ = str;
    }

    public static void n(t1 t1Var, ByteString byteString) {
        t1Var.getClass();
        t1Var.value_ = byteString;
    }

    public static void o(t1 t1Var, KeyData$KeyMaterialType keyData$KeyMaterialType) {
        t1Var.getClass();
        t1Var.keyMaterialType_ = keyData$KeyMaterialType.getNumber();
    }

    public static t1 p() {
        return DEFAULT_INSTANCE;
    }

    public static s1 t() {
        return (s1) DEFAULT_INSTANCE.c();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f0
    public final Object d(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke) {
        switch (r1.f10384a[generatedMessageLite$MethodToInvoke.ordinal()]) {
            case 1:
                return new t1();
            case 2:
                return new s1(DEFAULT_INSTANCE);
            case 3:
                return new com.google.crypto.tink.shaded.protobuf.g1(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\n\u0003\f", new Object[]{"typeUrl_", "value_", "keyMaterialType_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                com.google.crypto.tink.shaded.protobuf.c1 e0Var = PARSER;
                if (e0Var == null) {
                    synchronized (t1.class) {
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

    public final KeyData$KeyMaterialType q() {
        KeyData$KeyMaterialType keyData$KeyMaterialTypeForNumber = KeyData$KeyMaterialType.forNumber(this.keyMaterialType_);
        return keyData$KeyMaterialTypeForNumber == null ? KeyData$KeyMaterialType.UNRECOGNIZED : keyData$KeyMaterialTypeForNumber;
    }

    public final String r() {
        return this.typeUrl_;
    }

    public final ByteString s() {
        return this.value_;
    }
}
