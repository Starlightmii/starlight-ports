package ig;

import javax.net.ssl.SSLSocket;
import org.conscrypt.Conscrypt;

/* JADX INFO: loaded from: classes2.dex */
public final class i implements k {
    @Override // ig.k
    public final boolean a(SSLSocket sSLSocket) {
        boolean z10 = hg.g.d;
        return hg.e.b() && Conscrypt.isConscrypt(sSLSocket);
    }

    @Override // ig.k
    public final m b(SSLSocket sSLSocket) {
        return new j();
    }
}
