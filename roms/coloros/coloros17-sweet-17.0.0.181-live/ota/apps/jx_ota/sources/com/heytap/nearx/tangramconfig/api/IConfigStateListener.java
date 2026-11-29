package com.heytap.nearx.tangramconfig.api;

import com.heytap.backup.sdk.common.plugin.BRPluginConfig;
import com.heytap.backup.sdk.common.utils.Constants;
import com.heytap.nearx.tangramconfig.BuildConfig;
import com.heytap.nearx.tangramconfig.bean.ConfigData;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u0003\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0000H&¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u00020\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H&¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\f\u001a\u00020\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006H&¢\u0006\u0004\b\f\u0010\nJ\u001d\u0010\r\u001a\u00020\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006H&¢\u0006\u0004\b\r\u0010\nJ\u0017\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0007H&¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0011H&¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0011H&¢\u0006\u0004\b\u0017\u0010\u0015J\u001f\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0007H&¢\u0006\u0004\b\u001a\u0010\u001bJ/\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0007H&¢\u0006\u0004\b\u001a\u0010\u001cJ3\u0010 \u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u00112\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001eH&¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020\u0007H&¢\u0006\u0004\b#\u0010\u0010¨\u0006$"}, d2 = {"Lcom/heytap/nearx/tangramconfig/api/IConfigStateListener;", "", "stateListener", "Lkotlin/n;", "addConfigStateListener", "(Lcom/heytap/nearx/tangramconfig/api/IConfigStateListener;)V", "", "", "configIdList", "onConfigBuild", "(Ljava/util/List;)V", "Lcom/heytap/nearx/tangramconfig/bean/ConfigData;", "onHardCodeLoaded", "onCacheConfigLoaded", "configId", "onConfigVersionChecking", "(Ljava/lang/String;)V", "", "configType", BRPluginConfig.VERSION, "onConfigNewVersion", "(ILjava/lang/String;I)V", ClientDataEntity.COL_STATUS, "onConfigLoading", "configData", Constants.MessagerConstants.PATH_KEY, "onConfigUpdated", "(Lcom/heytap/nearx/tangramconfig/bean/ConfigData;Ljava/lang/String;)V", "(ILjava/lang/String;ILjava/lang/String;)V", "errorCode", "", "e", "onConfigLoadFailed", "(ILjava/lang/String;ILjava/lang/Throwable;)V", "networkType", "onNetStateChanged", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface IConfigStateListener {

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void onConfigLoadFailed$default(IConfigStateListener iConfigStateListener, int i9, String str, int i10, Throwable th, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onConfigLoadFailed");
            }
            if ((i11 & 8) != 0) {
                th = null;
            }
            iConfigStateListener.onConfigLoadFailed(i9, str, i10, th);
        }
    }

    void addConfigStateListener(IConfigStateListener stateListener);

    void onCacheConfigLoaded(List<ConfigData> configIdList);

    void onConfigBuild(List<String> configIdList);

    void onConfigLoadFailed(int configType, String configId, int errorCode, Throwable e3);

    void onConfigLoading(int configType, String configId, int status);

    void onConfigNewVersion(int configType, String configId, int version);

    void onConfigUpdated(int configType, String configId, int version, String path);

    void onConfigUpdated(ConfigData configData, String path);

    void onConfigVersionChecking(String configId);

    void onHardCodeLoaded(List<ConfigData> configIdList);

    void onNetStateChanged(String networkType);
}
