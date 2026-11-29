package com.oplus.channel.server;

/* JADX INFO: loaded from: classes.dex */
public interface IClientPuller {
    void destroy();

    String getClientName();

    boolean pullClient(boolean z, Object obj);
}
