package com.platform.usercenter.basic.core.mvvm;

import androidx.lifecycle.g0;
import com.platform.usercenter.basic.core.mvvm.protocol.ProtocolCommand;

/* JADX INFO: loaded from: classes2.dex */
public class BaseNetworkBound<ResultType> {
    private final ProtocolCommand<ResultType> mCommand;

    public BaseNetworkBound(ProtocolCommand<ResultType> protocolCommand) {
        this.mCommand = protocolCommand;
        handle();
    }

    private void handle() {
        this.mCommand.handle();
    }

    public g0 asLiveData() {
        return this.mCommand.asLiveData();
    }
}
