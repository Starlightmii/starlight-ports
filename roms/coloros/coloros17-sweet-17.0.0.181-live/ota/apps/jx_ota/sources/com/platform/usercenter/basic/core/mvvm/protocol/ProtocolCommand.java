package com.platform.usercenter.basic.core.mvvm.protocol;

import androidx.lifecycle.g0;

/* JADX INFO: loaded from: classes2.dex */
public interface ProtocolCommand<ResultType> {
    g0 asLiveData();

    void handle();
}
