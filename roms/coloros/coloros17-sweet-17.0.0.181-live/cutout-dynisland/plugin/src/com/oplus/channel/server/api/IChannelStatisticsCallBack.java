package com.oplus.channel.server.api;

import android.os.Bundle;

/* JADX INFO: loaded from: classes2.dex */
public interface IChannelStatisticsCallBack {
    void onCreateChannelError(String str, Bundle bundle);

    void onReceiveUIDataError(String str, Bundle bundle);
}
