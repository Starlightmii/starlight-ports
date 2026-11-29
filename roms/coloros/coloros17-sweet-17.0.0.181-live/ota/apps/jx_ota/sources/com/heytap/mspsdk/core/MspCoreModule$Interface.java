package com.heytap.mspsdk.core;

import android.os.IBinder;
import com.opos.process.bridge.provider.BridgeDispatchException;
import com.opos.process.bridge.provider.BridgeExecuteException;

/* JADX INFO: loaded from: classes.dex */
public interface MspCoreModule$Interface {
    IBinder getCoreBinder() throws BridgeExecuteException, BridgeDispatchException;
}
