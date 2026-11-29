package com.heytap.mspsdk.proxy;

import android.content.Context;
import android.text.TextUtils;
import com.heytap.msp.ipc.Constants;
import com.heytap.msp.ipc.client.TargetInfo;
import com.heytap.msp.ipc.client.TargetModifier;
import com.heytap.msp.ipc.server.ServerFilter;
import com.heytap.mspsdk.core.MspCoreState;
import com.heytap.mspsdk.log.MspLog;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class IPCPackageModifier implements TargetModifier, ServerFilter {
    private final MspCoreState mspState;

    public IPCPackageModifier(MspCoreState mspCoreState) {
        this.mspState = mspCoreState;
    }

    @Override // com.heytap.msp.ipc.server.ServerFilter
    public TargetInfo filter(Context context, List<TargetInfo> list) {
        if (list != null && !list.isEmpty()) {
            for (TargetInfo targetInfo : list) {
                if (TextUtils.equals(targetInfo.getPackageName(), this.mspState.packageName())) {
                    MspLog.iIgnore("ApiProxy", "filter target = " + targetInfo);
                    return targetInfo;
                }
            }
        }
        return null;
    }

    @Override // com.heytap.msp.ipc.client.TargetModifier
    public TargetInfo modify(Context context, TargetInfo targetInfo) {
        String packageName = targetInfo.getPackageName();
        MspCoreState mspCoreState = this.mspState;
        if (mspCoreState != null) {
            packageName = mspCoreState.packageName();
        }
        String authority = targetInfo.getAuthority();
        String action = targetInfo.getAction();
        if (!TextUtils.isEmpty(authority) && authority.contains(Constants.APPLICATION_ID)) {
            String strReplace = authority.replace(Constants.APPLICATION_ID, packageName);
            MspLog.v("ApiProxy", "replace package = " + strReplace);
            return TargetInfo.fromAuth(packageName, strReplace);
        }
        if (TextUtils.isEmpty(action)) {
            return targetInfo;
        }
        if (action.contains(Constants.APPLICATION_ID)) {
            action = action.replace(Constants.APPLICATION_ID, packageName);
            MspLog.v("ApiProxy", "replace package = " + action);
        }
        return TargetInfo.fromAction(packageName, action);
    }
}
