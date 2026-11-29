package okhttp3;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class e0 {
    public static Protocol a(String protocol) throws IOException {
        kotlin.jvm.internal.j.g(protocol, "protocol");
        Protocol protocol2 = Protocol.HTTP_1_0;
        if (!protocol.equals(protocol2.protocol)) {
            protocol2 = Protocol.HTTP_1_1;
            if (!protocol.equals(protocol2.protocol)) {
                protocol2 = Protocol.H2_PRIOR_KNOWLEDGE;
                if (!protocol.equals(protocol2.protocol)) {
                    protocol2 = Protocol.HTTP_2;
                    if (!protocol.equals(protocol2.protocol)) {
                        protocol2 = Protocol.SPDY_3;
                        if (!protocol.equals(protocol2.protocol)) {
                            protocol2 = Protocol.QUIC;
                            if (!protocol.equals(protocol2.protocol)) {
                                throw new IOException("Unexpected protocol: ".concat(protocol));
                            }
                        }
                    }
                }
            }
        }
        return protocol2;
    }
}
