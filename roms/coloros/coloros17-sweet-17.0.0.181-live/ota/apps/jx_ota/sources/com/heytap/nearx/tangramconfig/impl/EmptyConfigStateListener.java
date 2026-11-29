package com.heytap.nearx.tangramconfig.impl;

import com.heytap.backup.sdk.common.plugin.BRPluginConfig;
import com.heytap.backup.sdk.common.utils.Constants;
import com.heytap.nearx.tangramconfig.BuildConfig;
import com.heytap.nearx.tangramconfig.api.IConfigStateListener;
import com.heytap.nearx.tangramconfig.bean.ConfigData;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u0003\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\u00020\u00052\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000e\u001a\u00020\u00052\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\r0\bH\u0016¢\u0006\u0004\b\u000e\u0010\fJ\u001d\u0010\u000f\u001a\u00020\u00052\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\r0\bH\u0016¢\u0006\u0004\b\u000f\u0010\fJ\u0017\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0019\u0010\u0017J\u001f\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ/\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001c\u0010\u001eJ1\u0010\"\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u00132\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\tH\u0016¢\u0006\u0004\b%\u0010\u0012¨\u0006&"}, d2 = {"Lcom/heytap/nearx/tangramconfig/impl/EmptyConfigStateListener;", "Lcom/heytap/nearx/tangramconfig/api/IConfigStateListener;", "<init>", "()V", "stateListener", "Lkotlin/n;", "addConfigStateListener", "(Lcom/heytap/nearx/tangramconfig/api/IConfigStateListener;)V", "", "", "configIdList", "onConfigBuild", "(Ljava/util/List;)V", "Lcom/heytap/nearx/tangramconfig/bean/ConfigData;", "onHardCodeLoaded", "onCacheConfigLoaded", "configId", "onConfigVersionChecking", "(Ljava/lang/String;)V", "", "configType", BRPluginConfig.VERSION, "onConfigNewVersion", "(ILjava/lang/String;I)V", ClientDataEntity.COL_STATUS, "onConfigLoading", "configData", Constants.MessagerConstants.PATH_KEY, "onConfigUpdated", "(Lcom/heytap/nearx/tangramconfig/bean/ConfigData;Ljava/lang/String;)V", "(ILjava/lang/String;ILjava/lang/String;)V", "errorCode", "", "e", "onConfigLoadFailed", "(ILjava/lang/String;ILjava/lang/Throwable;)V", "networkType", "onNetStateChanged", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public class EmptyConfigStateListener implements IConfigStateListener {
    @Override // com.heytap.nearx.tangramconfig.api.IConfigStateListener
    public void addConfigStateListener(IConfigStateListener stateListener) {
        j.g(stateListener, "stateListener");
    }

    @Override // com.heytap.nearx.tangramconfig.api.IConfigStateListener
    public void onCacheConfigLoaded(List<ConfigData> configIdList) {
        j.g(configIdList, "configIdList");
    }

    @Override // com.heytap.nearx.tangramconfig.api.IConfigStateListener
    public void onConfigBuild(List<String> configIdList) {
        j.g(configIdList, "configIdList");
    }

    @Override // com.heytap.nearx.tangramconfig.api.IConfigStateListener
    public void onConfigLoadFailed(int configType, String configId, int errorCode, Throwable e3) {
        j.g(configId, "configId");
    }

    @Override // com.heytap.nearx.tangramconfig.api.IConfigStateListener
    public void onConfigLoading(int configType, String configId, int status) {
        j.g(configId, "configId");
    }

    @Override // com.heytap.nearx.tangramconfig.api.IConfigStateListener
    public void onConfigNewVersion(int configType, String configId, int version) {
        j.g(configId, "configId");
    }

    @Override // com.heytap.nearx.tangramconfig.api.IConfigStateListener
    public void onConfigUpdated(int configType, String configId, int version, String path) {
        j.g(configId, "configId");
        j.g(path, "path");
    }

    @Override // com.heytap.nearx.tangramconfig.api.IConfigStateListener
    public void onConfigVersionChecking(String configId) {
        j.g(configId, "configId");
    }

    @Override // com.heytap.nearx.tangramconfig.api.IConfigStateListener
    public void onHardCodeLoaded(List<ConfigData> configIdList) {
        j.g(configIdList, "configIdList");
    }

    @Override // com.heytap.nearx.tangramconfig.api.IConfigStateListener
    public void onNetStateChanged(String networkType) {
        j.g(networkType, "networkType");
    }

    @Override // com.heytap.nearx.tangramconfig.api.IConfigStateListener
    public void onConfigUpdated(ConfigData configData, String path) {
        j.g(configData, "configData");
        j.g(path, "path");
    }
}
