package com.heytap.nearx.tangramconfig.impl;

import androidx.view.e;
import com.heytap.backup.sdk.common.plugin.BRPluginConfig;
import com.heytap.backup.sdk.common.utils.Constants;
import com.heytap.common.Logger;
import com.heytap.nearx.tangramconfig.BuildConfig;
import com.heytap.nearx.tangramconfig.api.IConfigStateListener;
import com.heytap.nearx.tangramconfig.api.IFilePath;
import com.heytap.nearx.tangramconfig.bean.ConfigData;
import com.heytap.nearx.tangramconfig.bean.ConfigTrace;
import com.heytap.nearx.tangramconfig.datasource.DataSourceManager;
import com.heytap.nearx.tangramconfig.datasource.DirConfig;
import com.oplus.drs.statistics.DataTypeConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.collections.n;
import kotlin.collections.t;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u0003\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\f\u001a\u00020\u000b*\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u000e\u001a\u00020\u000b*\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u001d\u0010\u0012\u001a\n \u0011*\u0004\u0018\u00010\u00100\u00102\u0006\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u0018\u001a\u0010\u0012\f\u0012\n \u0011*\u0004\u0018\u00010\n0\n0\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001b\u001a\u00020\u000b2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\n0\u0017H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010\u001f\u001a\u00020\u000b2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0017H\u0016¢\u0006\u0004\b\u001f\u0010\u001cJ\u001d\u0010 \u001a\u00020\u000b2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0017H\u0016¢\u0006\u0004\b \u0010\u001cJ\u0017\u0010!\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b!\u0010\rJ'\u0010%\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010$\u001a\u00020\"H\u0016¢\u0006\u0004\b%\u0010&J'\u0010(\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010'\u001a\u00020\"H\u0016¢\u0006\u0004\b(\u0010&J\u001f\u0010+\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020\u001d2\u0006\u0010*\u001a\u00020\nH\u0016¢\u0006\u0004\b+\u0010,J/\u0010+\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010$\u001a\u00020\"2\u0006\u0010*\u001a\u00020\nH\u0016¢\u0006\u0004\b+\u0010-J1\u00101\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010.\u001a\u00020\"2\b\u00100\u001a\u0004\u0018\u00010/H\u0016¢\u0006\u0004\b1\u00102J\u0017\u00104\u001a\u00020\u000b2\u0006\u00103\u001a\u00020\nH\u0016¢\u0006\u0004\b4\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00105R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00106R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00107R\u001a\u00109\u001a\b\u0012\u0004\u0012\u00020\n088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R \u0010<\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00100;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00020\u0001088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010:¨\u0006?"}, d2 = {"Lcom/heytap/nearx/tangramconfig/impl/CloudConfigStateListener;", "Lcom/heytap/nearx/tangramconfig/api/IConfigStateListener;", "Lcom/heytap/nearx/tangramconfig/datasource/DataSourceManager;", "callback", "Lcom/heytap/nearx/tangramconfig/datasource/DirConfig;", "dirConfig", "Lcom/heytap/common/Logger;", "logger", "<init>", "(Lcom/heytap/nearx/tangramconfig/datasource/DataSourceManager;Lcom/heytap/nearx/tangramconfig/datasource/DirConfig;Lcom/heytap/common/Logger;)V", "", "Lkotlin/n;", "out", "(Ljava/lang/String;)V", "w", "configId", "Lcom/heytap/nearx/tangramconfig/bean/ConfigTrace;", "kotlin.jvm.PlatformType", "trace", "(Ljava/lang/String;)Lcom/heytap/nearx/tangramconfig/bean/ConfigTrace;", "stateListener", "addConfigStateListener", "(Lcom/heytap/nearx/tangramconfig/api/IConfigStateListener;)V", "", "checkingList", "()Ljava/util/List;", "configIdList", "onConfigBuild", "(Ljava/util/List;)V", "Lcom/heytap/nearx/tangramconfig/bean/ConfigData;", "configList", "onHardCodeLoaded", "onCacheConfigLoaded", "onConfigVersionChecking", "", "configType", BRPluginConfig.VERSION, "onConfigNewVersion", "(ILjava/lang/String;I)V", "step", "onConfigLoading", "configData", Constants.MessagerConstants.PATH_KEY, "onConfigUpdated", "(Lcom/heytap/nearx/tangramconfig/bean/ConfigData;Ljava/lang/String;)V", "(ILjava/lang/String;ILjava/lang/String;)V", "currentStep", "", "e", "onConfigLoadFailed", "(ILjava/lang/String;ILjava/lang/Throwable;)V", "networkType", "onNetStateChanged", "Lcom/heytap/nearx/tangramconfig/datasource/DataSourceManager;", "Lcom/heytap/nearx/tangramconfig/datasource/DirConfig;", "Lcom/heytap/common/Logger;", "Ljava/util/concurrent/CopyOnWriteArrayList;", "buildConfigList", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Ljava/util/concurrent/ConcurrentHashMap;", "configMap", "Ljava/util/concurrent/ConcurrentHashMap;", "stateListeners", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class CloudConfigStateListener implements IConfigStateListener {
    private final CopyOnWriteArrayList<String> buildConfigList;
    private final DataSourceManager callback;
    private final ConcurrentHashMap<String, ConfigTrace> configMap;
    private final DirConfig dirConfig;
    private final Logger logger;
    private final CopyOnWriteArrayList<IConfigStateListener> stateListeners;

    public CloudConfigStateListener(DataSourceManager callback, DirConfig dirConfig, Logger logger) {
        j.g(callback, "callback");
        j.g(dirConfig, "dirConfig");
        j.g(logger, "logger");
        this.callback = callback;
        this.dirConfig = dirConfig;
        this.logger = logger;
        this.buildConfigList = new CopyOnWriteArrayList<>();
        this.configMap = new ConcurrentHashMap<>();
        this.stateListeners = new CopyOnWriteArrayList<>();
    }

    private final void out(String str) {
        Logger.d$default(this.logger, "ConfigState", str, null, null, 12, null);
    }

    private final void w(String str) {
        Logger.w$default(this.logger, "ConfigState", str, null, null, 12, null);
    }

    @Override // com.heytap.nearx.tangramconfig.api.IConfigStateListener
    public void addConfigStateListener(IConfigStateListener stateListener) {
        j.g(stateListener, "stateListener");
        if (this.stateListeners.contains(stateListener)) {
            return;
        }
        this.stateListeners.add(stateListener);
    }

    public final List<String> checkingList() {
        ConcurrentHashMap<String, ConfigTrace> concurrentHashMap = this.configMap;
        if (concurrentHashMap == null || concurrentHashMap.isEmpty()) {
            return this.buildConfigList;
        }
        CopyOnWriteArrayList<String> copyOnWriteArrayList = this.buildConfigList;
        Set<String> setKeySet = this.configMap.keySet();
        j.f(setKeySet, "configMap.keys");
        ArrayList arrayList = new ArrayList();
        for (Object obj : setKeySet) {
            if (!this.buildConfigList.contains((String) obj)) {
                arrayList.add(obj);
            }
        }
        return n.F0(copyOnWriteArrayList, arrayList);
    }

    @Override // com.heytap.nearx.tangramconfig.api.IConfigStateListener
    public void onCacheConfigLoaded(List<ConfigData> configList) {
        j.g(configList, "configList");
        out("onConfig cached .. " + configList);
        for (ConfigData configData : configList) {
            this.dirConfig.updateConfigVersion$com_heytap_nearx_tangramconfig(configData.getConfigId(), configData.getConfigVersion());
            if (this.configMap.get(configData.getConfigId()) == null) {
                this.configMap.put(configData.getConfigId(), new ConfigTrace(this.dirConfig, configData.getConfigId(), configData.getConfigType(), configData.getConfigVersion(), false, this.buildConfigList.contains(configData.getConfigId()), 0, 0, null, 0L, 976, null));
                out("new Trace[" + configData.getConfigId() + "] is create when onCacheConfigLoaded....");
            } else {
                ConfigTrace configTrace = this.configMap.get(configData.getConfigId());
                j.d(configTrace);
                ConfigTrace configTrace2 = configTrace;
                configTrace2.setConfigType(configData.getConfigType());
                configTrace2.setConfigVersion(configData.getConfigVersion());
                configTrace2.setPreload(this.buildConfigList.contains(configData.getConfigId()));
            }
            ConfigTrace configTrace3 = this.configMap.get(configData.getConfigId());
            if (configTrace3 != null) {
                configTrace3.setConfigPath(IFilePath.DefaultImpls.filePath$default(configTrace3.getDirConfig(), configData.getConfigId(), configData.getConfigVersion(), configData.getConfigType(), null, 8, null));
                configTrace3.changeState(1);
            }
        }
        Iterator it = n.K0(this.stateListeners).iterator();
        while (it.hasNext()) {
            ((IConfigStateListener) it.next()).onCacheConfigLoaded(configList);
        }
    }

    @Override // com.heytap.nearx.tangramconfig.api.IConfigStateListener
    public void onConfigBuild(List<String> configIdList) {
        j.g(configIdList, "configIdList");
        out("onConfigBuild and preload.. " + configIdList);
        if (configIdList.isEmpty()) {
            return;
        }
        synchronized (this.buildConfigList) {
            try {
                CopyOnWriteArrayList<String> copyOnWriteArrayList = this.buildConfigList;
                ArrayList arrayList = new ArrayList();
                for (Object obj : configIdList) {
                    if (!this.buildConfigList.contains((String) obj)) {
                        arrayList.add(obj);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ConfigTrace configTrace = this.configMap.get((String) it.next());
                    if (configTrace != null) {
                        configTrace.setPreload(true);
                    }
                }
                t.w0(copyOnWriteArrayList, arrayList);
            } catch (Throwable th) {
                throw th;
            }
        }
        Iterator it2 = n.K0(this.stateListeners).iterator();
        while (it2.hasNext()) {
            ((IConfigStateListener) it2.next()).onConfigBuild(configIdList);
        }
    }

    @Override // com.heytap.nearx.tangramconfig.api.IConfigStateListener
    public void onConfigLoadFailed(int configType, String configId, int currentStep, Throwable e3) {
        j.g(configId, "configId");
        StringBuilder sb2 = new StringBuilder("onConfig loading failed.. [");
        sb2.append(configId);
        sb2.append(", ");
        e.A(sb2, configType, "] -> ", currentStep, "(message:");
        sb2.append(e3);
        sb2.append(')');
        w(sb2.toString());
        ConfigTrace configTrace = this.configMap.get(configId);
        if (configTrace != null) {
            configTrace.setCurrStep(currentStep);
            configTrace.changeState(200);
        }
        Iterator it = n.K0(this.stateListeners).iterator();
        while (it.hasNext()) {
            ((IConfigStateListener) it.next()).onConfigLoadFailed(configType, configId, currentStep, e3);
        }
        DataSourceManager dataSourceManager = this.callback;
        if (e3 == null) {
            e3 = new IllegalStateException(e.f(currentStep, "download failed, current step is "));
        }
        dataSourceManager.onFailure(e3);
    }

    @Override // com.heytap.nearx.tangramconfig.api.IConfigStateListener
    public void onConfigLoading(int configType, String configId, int step) {
        j.g(configId, "configId");
        if (this.configMap.get(configId) == null) {
            this.configMap.put(configId, new ConfigTrace(this.dirConfig, configId, 0, 0, false, false, 0, 0, null, 0L, DataTypeConstants.SETTING_KEY, null));
            out("new Trace[" + configId + "] is create when onConfigLoading....");
        }
        ConfigTrace configTrace = this.configMap.get(configId);
        if (configTrace != null) {
            configTrace.setCurrStep(step);
            configTrace.changeState(40);
        }
        Iterator it = n.K0(this.stateListeners).iterator();
        while (it.hasNext()) {
            ((IConfigStateListener) it.next()).onConfigLoading(configType, configId, step);
        }
    }

    @Override // com.heytap.nearx.tangramconfig.api.IConfigStateListener
    public void onConfigNewVersion(int configType, String configId, int version) {
        String str;
        j.g(configId, "configId");
        if (this.configMap.get(configId) == null) {
            str = configId;
            this.configMap.put(str, new ConfigTrace(this.dirConfig, configId, 0, 0, false, false, 0, 0, null, 0L, DataTypeConstants.SETTING_KEY, null));
            out("new Trace[" + str + "] is create when onConfigNewVersion....");
        } else {
            str = configId;
        }
        ConfigTrace configTrace = this.configMap.get(str);
        String str2 = str;
        if (configTrace != null) {
            configTrace.setConfigType(configType);
            configTrace.changeState(20);
        }
        Iterator it = n.K0(this.stateListeners).iterator();
        while (it.hasNext()) {
            ((IConfigStateListener) it.next()).onConfigNewVersion(configType, str2, version);
        }
        this.callback.callOnConfigChecked$com_heytap_nearx_tangramconfig(str2, configType, version);
    }

    @Override // com.heytap.nearx.tangramconfig.api.IConfigStateListener
    public void onConfigUpdated(ConfigData configData, String path) {
        j.g(configData, "configData");
        j.g(path, "path");
        onConfigUpdated(configData.getConfigType(), configData.getConfigId(), configData.getConfigVersion(), path);
    }

    @Override // com.heytap.nearx.tangramconfig.api.IConfigStateListener
    public void onConfigVersionChecking(String configId) {
        CloudConfigStateListener cloudConfigStateListener;
        j.g(configId, "configId");
        if (this.configMap.get(configId) == null) {
            this.configMap.put(configId, new ConfigTrace(this.dirConfig, configId, 0, 0, false, this.buildConfigList.contains(configId), 0, 0, null, 0L, 988, null));
            cloudConfigStateListener = this;
            cloudConfigStateListener.out("new Trace[" + configId + "] is create when onConfigVersionChecking....");
        } else {
            cloudConfigStateListener = this;
        }
        ConfigTrace configTrace = cloudConfigStateListener.configMap.get(configId);
        if (configTrace != null) {
            configTrace.changeState(10);
        }
        Iterator it = n.K0(cloudConfigStateListener.stateListeners).iterator();
        while (it.hasNext()) {
            ((IConfigStateListener) it.next()).onConfigVersionChecking(configId);
        }
    }

    @Override // com.heytap.nearx.tangramconfig.api.IConfigStateListener
    public void onHardCodeLoaded(List<ConfigData> configList) {
        j.g(configList, "configList");
        out("on hardcoded Configs copied and preload.. " + configList);
        for (ConfigData configData : configList) {
            if (this.configMap.get(configData.getConfigId()) == null) {
                this.configMap.put(configData.getConfigId(), new ConfigTrace(this.dirConfig, configData.getConfigId(), configData.getConfigType(), configData.getConfigVersion(), true, this.buildConfigList.contains(configData.getConfigId()), 0, 0, null, 0L, 960, null));
                out("new Trace[" + configData.getConfigId() + "] is create when onHardCodeLoaded....");
            } else {
                ConfigTrace configTrace = this.configMap.get(configData.getConfigId());
                j.d(configTrace);
                ConfigTrace configTrace2 = configTrace;
                configTrace2.setConfigType(configData.getConfigType());
                configTrace2.setConfigVersion(configData.getConfigVersion());
                configTrace2.setHardcode(true);
                configTrace2.setPreload(this.buildConfigList.contains(configData.getConfigId()));
            }
        }
        Iterator it = n.K0(this.stateListeners).iterator();
        while (it.hasNext()) {
            ((IConfigStateListener) it.next()).onHardCodeLoaded(configList);
        }
    }

    @Override // com.heytap.nearx.tangramconfig.api.IConfigStateListener
    public void onNetStateChanged(String networkType) {
        j.g(networkType, "networkType");
        Iterator it = n.K0(this.stateListeners).iterator();
        while (it.hasNext()) {
            ((IConfigStateListener) it.next()).onNetStateChanged(networkType);
        }
    }

    public final ConfigTrace trace(String configId) {
        j.g(configId, "configId");
        ConcurrentHashMap<String, ConfigTrace> concurrentHashMap = this.configMap;
        ConfigTrace configTrace = concurrentHashMap.get(configId);
        if (configTrace == null) {
            ConfigTrace configTrace2 = new ConfigTrace(this.dirConfig, configId, 0, 0, false, false, 0, 0, null, 0L, DataTypeConstants.SETTING_KEY, null);
            out(dc.a.u("new Trace[", configId, "] is created."));
            configTrace = configTrace2;
            ConfigTrace configTracePutIfAbsent = concurrentHashMap.putIfAbsent(configId, configTrace);
            if (configTracePutIfAbsent != null) {
                configTrace = configTracePutIfAbsent;
            }
        }
        return configTrace;
    }

    @Override // com.heytap.nearx.tangramconfig.api.IConfigStateListener
    public void onConfigUpdated(int configType, String configId, int version, String path) {
        int i9;
        String str;
        j.g(configId, "configId");
        j.g(path, "path");
        out("onConfigUpdated .. [" + configId + ", " + configType + ", " + version + "] -> " + path);
        if (path.length() > 0) {
            this.dirConfig.updateConfigVersion$com_heytap_nearx_tangramconfig(configId, version);
        }
        if (this.configMap.get(configId) == null) {
            this.configMap.put(configId, new ConfigTrace(this.dirConfig, configId, 0, 0, false, false, 0, 0, null, 0L, DataTypeConstants.SETTING_KEY, null));
            out("new Trace[" + configId + "] is create when onConfigUpdated....");
        }
        ConfigTrace configTrace = this.configMap.get(configId);
        if (configTrace != null) {
            configTrace.setConfigType(configType);
            str = path;
            configTrace.setConfigPath(str);
            i9 = version;
            configTrace.setConfigVersion(i9);
            configTrace.changeState(i9 > 0 ? 101 : -8);
        } else {
            i9 = version;
            str = path;
        }
        Iterator it = n.K0(this.stateListeners).iterator();
        while (it.hasNext()) {
            ((IConfigStateListener) it.next()).onConfigUpdated(configType, configId, i9, str);
        }
        this.callback.onResult(new ConfigData(configId, configType, version, 0, null));
    }
}
