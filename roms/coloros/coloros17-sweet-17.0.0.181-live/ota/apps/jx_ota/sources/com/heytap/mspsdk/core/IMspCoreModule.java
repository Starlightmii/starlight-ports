package com.heytap.mspsdk.core;

import android.os.IBinder;
import com.heytap.msp.ipc.annotation.IPCBridgeMethod;
import com.heytap.msp.ipc.annotation.IPCModule;
import com.heytap.msp.ipc.annotation.IPCType;

/* JADX INFO: loaded from: classes.dex */
@IPCModule(authsOrActions = {"${applicationId}.MspCoreProvider"}, ipcType = IPCType.PROVIDER, targetComponentClass = "com.heytap.msp.v2.ipcchannel.provider.MspCoreProvider", targetModuleClass = MspCoreModule$Client.TARGET_CLASS)
public interface IMspCoreModule {
    @IPCBridgeMethod(methodId = 0)
    IBinder getCoreBinder();
}
