package com.heytap.mspsdk.core;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import com.opos.process.bridge.client.BaseProviderClient;
import com.opos.process.bridge.provider.BridgeDispatchException;
import com.opos.process.bridge.provider.BridgeExecuteException;

/* JADX INFO: loaded from: classes.dex */
public final class MspCoreModule$Client extends BaseProviderClient implements MspCoreModule$Interface {
    public static final String TARGET_CLASS = "com.heytap.msp.v2.ipcchannel.provider.MspCoreModule";

    public MspCoreModule$Client(Context context) {
        this(context, null);
    }

    @Override // com.heytap.mspsdk.core.MspCoreModule$Interface
    public final IBinder getCoreBinder() throws BridgeExecuteException, BridgeDispatchException {
        checkMainThread();
        Object objCallForResult = callForResult(this.mContext, TARGET_CLASS, this.mTargetIdentify, 0, new Object[0]);
        checkNullResultType(objCallForResult, IBinder.class);
        if (objCallForResult == null || (objCallForResult instanceof IBinder)) {
            return (IBinder) objCallForResult;
        }
        throw new BridgeExecuteException("return value is not match:" + objCallForResult, 102004);
    }

    @Override // com.opos.process.bridge.client.BaseProviderClient
    public String getTargetClass() {
        return "com.heytap.msp.v2.ipcchannel.provider.MspCoreProvider";
    }

    public MspCoreModule$Client(Context context, Bundle bundle) {
        super(context, null, bundle);
        this.defaultAuthorities = new String[]{"com.heytap.htms.MspCoreProvider"};
    }
}
