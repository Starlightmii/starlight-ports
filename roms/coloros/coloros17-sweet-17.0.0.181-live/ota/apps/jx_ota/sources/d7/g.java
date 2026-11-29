package d7;

import c7.h;
import c7.o;
import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import com.google.crypto.tink.shaded.protobuf.w0;
import j7.w1;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Map;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class g implements c7.a {
    public static final byte[] c = new byte[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w1 f8488a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f8489b;

    public g(w1 w1Var, b bVar) {
        this.f8488a = w1Var;
        this.f8489b = bVar;
    }

    @Override // c7.a
    public final byte[] a(byte[] bArr, byte[] bArr2) {
        w0 w0Var;
        w1 w1Var = this.f8488a;
        Logger logger = o.f2757a;
        synchronized (o.class) {
            try {
                h hVar = o.b(w1Var.r()).f2756a;
                Class cls = (Class) hVar.f2751b;
                if (!((Map) hVar.c).keySet().contains(cls) && !Void.class.equals(cls)) {
                    throw new IllegalArgumentException("Given internalKeyMananger " + hVar.toString() + " does not support primitive class " + cls.getName());
                }
                if (!((Boolean) o.d.get(w1Var.r())).booleanValue()) {
                    throw new GeneralSecurityException("newKey-operation not permitted for key type " + w1Var.r());
                }
                ByteString byteStringS = w1Var.s();
                try {
                    c7.g gVarO = hVar.o();
                    w0 w0VarN = gVarO.n(byteStringS);
                    gVarO.q(w0VarN);
                    w0Var = (w0) gVarO.i(w0VarN);
                } catch (InvalidProtocolBufferException e3) {
                    throw new GeneralSecurityException("Failures parsing proto of type ".concat(((Class) hVar.o().f2749b).getName()), e3);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        byte[] bArrB = ((com.google.crypto.tink.shaded.protobuf.a) w0Var).b();
        byte[] bArrA = this.f8489b.a(bArrB, c);
        byte[] bArrA2 = ((c7.a) o.c(this.f8488a.r(), bArrB)).a(bArr, bArr2);
        return ByteBuffer.allocate(bArrA.length + 4 + bArrA2.length).putInt(bArrA.length).put(bArrA).put(bArrA2).array();
    }

    @Override // c7.a
    public final byte[] b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        try {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            int i9 = byteBufferWrap.getInt();
            if (i9 <= 0 || i9 > bArr.length - 4) {
                throw new GeneralSecurityException("invalid ciphertext");
            }
            byte[] bArr3 = new byte[i9];
            byteBufferWrap.get(bArr3, 0, i9);
            byte[] bArr4 = new byte[byteBufferWrap.remaining()];
            byteBufferWrap.get(bArr4, 0, byteBufferWrap.remaining());
            return ((c7.a) o.c(this.f8488a.r(), this.f8489b.b(bArr3, c))).b(bArr4, bArr2);
        } catch (IndexOutOfBoundsException | NegativeArraySizeException | BufferUnderflowException e3) {
            throw new GeneralSecurityException("invalid ciphertext", e3);
        }
    }
}
