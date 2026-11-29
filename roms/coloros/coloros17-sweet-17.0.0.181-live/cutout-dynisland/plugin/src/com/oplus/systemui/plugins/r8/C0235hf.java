package com.oplus.systemui.plugins.r8;

import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.net.UnknownServiceException;
import java.nio.channels.ClosedChannelException;
import javax.net.ssl.SSLException;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.hf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0235hf implements Cf {
    @Override // com.oplus.systemui.plugins.r8.Cf
    public final void onResult(Object obj) {
        Throwable th = (Throwable) obj;
        com.heytap.log.core.a aVar = AbstractC0579tp.a;
        if (!(th instanceof SocketException) && !(th instanceof ClosedChannelException) && !(th instanceof InterruptedIOException) && !(th instanceof ProtocolException) && !(th instanceof SSLException) && !(th instanceof UnknownHostException) && !(th instanceof UnknownServiceException)) {
            throw new IllegalStateException("Unable to parse composition", th);
        }
        AbstractC0068bf.c("Unable to load composition.", th);
    }
}
