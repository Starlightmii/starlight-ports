package h7;

import c7.g;
import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.shaded.protobuf.w0;
import com.google.crypto.tink.shaded.protobuf.x;
import j7.f;
import j7.h;
import java.security.GeneralSecurityException;
import l7.r;

/* JADX INFO: loaded from: classes.dex */
public final class a extends g {
    @Override // c7.g
    public final Object i(w0 w0Var) {
        f fVar = (f) w0Var;
        j7.b bVarS = j7.c.s();
        bVarS.d();
        j7.c.m((j7.c) bVarS.f6817b);
        ByteString byteStringCopyFrom = ByteString.copyFrom(r.a(fVar.m()));
        bVarS.d();
        j7.c.n((j7.c) bVarS.f6817b, byteStringCopyFrom);
        h hVarN = fVar.n();
        bVarS.d();
        j7.c.o((j7.c) bVarS.f6817b, hVarN);
        return (j7.c) bVarS.b();
    }

    @Override // c7.g
    public final w0 n(ByteString byteString) {
        return f.o(byteString, x.a());
    }

    @Override // c7.g
    public final void q(w0 w0Var) throws GeneralSecurityException {
        f fVar = (f) w0Var;
        d7.f.x(fVar.n());
        if (fVar.m() != 32) {
            throw new GeneralSecurityException("AesCmacKey size wrong, must be 32 bytes");
        }
    }
}
