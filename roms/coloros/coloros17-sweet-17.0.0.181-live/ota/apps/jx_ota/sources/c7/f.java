package c7;

import com.google.crypto.tink.KeyTemplate$OutputPrefixType;
import com.google.crypto.tink.proto.OutputPrefixType;
import com.google.crypto.tink.shaded.protobuf.ByteString;
import j7.v1;
import j7.w1;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w1 f2747a;

    public f(w1 w1Var) {
        this.f2747a = w1Var;
    }

    public static f a(String str, byte[] bArr, KeyTemplate$OutputPrefixType keyTemplate$OutputPrefixType) {
        OutputPrefixType outputPrefixType;
        v1 v1VarT = w1.t();
        v1VarT.d();
        w1.m((w1) v1VarT.f6817b, str);
        ByteString byteStringCopyFrom = ByteString.copyFrom(bArr);
        v1VarT.d();
        w1.n((w1) v1VarT.f6817b, byteStringCopyFrom);
        int i9 = e.f2746b[keyTemplate$OutputPrefixType.ordinal()];
        if (i9 == 1) {
            outputPrefixType = OutputPrefixType.TINK;
        } else if (i9 == 2) {
            outputPrefixType = OutputPrefixType.LEGACY;
        } else if (i9 == 3) {
            outputPrefixType = OutputPrefixType.RAW;
        } else {
            if (i9 != 4) {
                throw new IllegalArgumentException("Unknown output prefix type");
            }
            outputPrefixType = OutputPrefixType.CRUNCHY;
        }
        v1VarT.d();
        w1.o((w1) v1VarT.f6817b, outputPrefixType);
        return new f((w1) v1VarT.b());
    }
}
