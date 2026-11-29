package com.oplus.channel.server.factory;

import com.heytap.log.a;
import com.oplus.channel.server.ClientConfig;
import com.oplus.channel.server.IClientPuller;
import com.oplus.channel.server.utils.LogUtil;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class PullerFactory {
    public static final PullerFactory INSTANCE = new PullerFactory();
    private static final String TAG = "PullerFactory";

    private PullerFactory() {
    }

    public final IClientPuller createPuller(String serverAuthority, String clientName, ClientConfig clientConfig) {
        Intrinsics.checkNotNullParameter(serverAuthority, "serverAuthority");
        Intrinsics.checkNotNullParameter(clientName, "clientName");
        Intrinsics.checkNotNullParameter(clientConfig, "clientConfig");
        StringBuilder sb = new StringBuilder("createPuller serverAuthority = [");
        a.z(sb, serverAuthority, "], clientName = [", clientName, "], clientConfig = [");
        sb.append(clientConfig);
        sb.append(']');
        LogUtil.d(TAG, sb.toString());
        int aliveType = clientConfig.getAliveType();
        if (aliveType != 1) {
            return (aliveType == 2 || aliveType == 3) ? new AlwaysPuller(serverAuthority, clientName, clientConfig) : new DefaultPuller(serverAuthority, clientName);
        }
        return new CallPuller(serverAuthority, clientName, clientConfig);
    }
}
