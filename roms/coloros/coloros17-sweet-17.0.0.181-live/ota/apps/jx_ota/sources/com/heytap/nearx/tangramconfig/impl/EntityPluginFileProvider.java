package com.heytap.nearx.tangramconfig.impl;

import com.heytap.backup.sdk.common.plugin.BRPluginConfig;
import com.heytap.nearx.tangramconfig.BuildConfig;
import com.heytap.nearx.tangramconfig.api.EntityProvider;
import com.heytap.nearx.tangramconfig.bean.ConfigTrace;
import com.heytap.nearx.tangramconfig.bean.ConfigTraceKt;
import com.heytap.nearx.tangramconfig.bean.EntityQueryParams;
import com.heytap.nearx.tangramconfig.bean.PluginInfo;
import com.heytap.nearx.tangramconfig.bean.TapManifest;
import com.heytap.nearx.tangramconfig.stat.Const;
import com.heytap.nearx.tangramconfig.statistic.Statistics;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.collections.n;
import kotlin.collections.o;
import kotlin.io.b;
import kotlin.jvm.internal.j;
import o9.e;
import sf.c;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\f\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u001b\u001a\u00020\u00072\u0018\u0010\u001a\u001a\u0014\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00070\u0018¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b \u0010!R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\"R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010#R\u0016\u0010$\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R*\u0010\u001a\u001a\u0016\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010&¨\u0006'"}, d2 = {"Lcom/heytap/nearx/tangramconfig/impl/EntityPluginFileProvider;", "Lcom/heytap/nearx/tangramconfig/api/EntityProvider;", "Lcom/heytap/nearx/tangramconfig/bean/TapManifest;", "Lcom/heytap/nearx/tangramconfig/bean/ConfigTrace;", "configTrace", "<init>", "(Lcom/heytap/nearx/tangramconfig/bean/ConfigTrace;)V", "Lkotlin/n;", "notifyFileChanged", "()V", "", "returnData", "downloadExceptionHandle", "(Ljava/util/List;)V", "", "hasInit", "()Z", "", "configId", "", BRPluginConfig.VERSION, "moduleName", "onConfigChanged", "(Ljava/lang/String;ILjava/lang/String;)V", "Lkotlin/Function2;", "Ljava/io/File;", "fileListener", "observeFileChanged", "(Lsf/c;)V", "Lcom/heytap/nearx/tangramconfig/bean/EntityQueryParams;", "queryParams", "", "queryEntities", "(Lcom/heytap/nearx/tangramconfig/bean/EntityQueryParams;)Ljava/util/List;", "Lcom/heytap/nearx/tangramconfig/bean/ConfigTrace;", "Ljava/lang/String;", "configFile", "Ljava/io/File;", "Lsf/c;", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class EntityPluginFileProvider implements EntityProvider<TapManifest> {
    private File configFile;
    private final String configId;
    private final ConfigTrace configTrace;
    private c fileListener;

    public EntityPluginFileProvider(ConfigTrace configTrace) {
        j.g(configTrace, "configTrace");
        this.configTrace = configTrace;
        this.configId = configTrace.getConfigId();
        this.configFile = new File(configTrace.getConfigPath());
    }

    private final void downloadExceptionHandle(List<TapManifest> returnData) {
        int currStep = this.configTrace.getCurrStep();
        if (currStep == -8) {
            returnData.add(new TapManifest(this.configId, Integer.valueOf(this.configTrace.getConfigVersion()), EmptyList.INSTANCE, null, Boolean.FALSE, 1, null, 64, null));
            return;
        }
        if (currStep == -3) {
            returnData.add(new TapManifest(this.configId, -2, EmptyList.INSTANCE, null, Boolean.FALSE, 1, null, 64, null));
        } else if (currStep == -2) {
            returnData.add(new TapManifest(this.configId, -3, EmptyList.INSTANCE, null, Boolean.FALSE, 2, null, 64, null));
        } else {
            if (currStep != -1) {
                return;
            }
            returnData.add(new TapManifest(this.configId, Integer.valueOf(this.configTrace.getConfigVersion()), EmptyList.INSTANCE, null, Boolean.FALSE, 1, null, 64, null));
        }
    }

    private final void notifyFileChanged() {
        c cVar = this.fileListener;
        if (cVar != null) {
            cVar.invoke(this.configId, this.configFile);
        }
    }

    @Override // com.heytap.nearx.tangramconfig.api.EntityProvider
    public boolean hasInit() {
        return this.configFile.exists();
    }

    public final void observeFileChanged(c fileListener) {
        j.g(fileListener, "fileListener");
        if (j.b(this.fileListener, fileListener)) {
            return;
        }
        this.fileListener = fileListener;
        if (ConfigTraceKt.isExist(this.configTrace.getState()) || ConfigTraceKt.isFailed(this.configTrace.getState())) {
            notifyFileChanged();
        }
    }

    @Override // com.heytap.nearx.tangramconfig.api.EntityProvider
    public void onConfigChanged(String configId, int version, String moduleName) {
        j.g(configId, "configId");
        j.g(moduleName, "moduleName");
        File file = new File(this.configTrace.getConfigPath());
        if (j.b(this.configTrace.getConfigId(), configId) && file.exists()) {
            this.configFile = file;
            notifyFileChanged();
        }
    }

    @Override // com.heytap.nearx.tangramconfig.api.EntityProvider
    public List<TapManifest> queryEntities(EntityQueryParams queryParams) {
        j.g(queryParams, "queryParams");
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        CopyOnWriteArrayList copyOnWriteArrayList2 = new CopyOnWriteArrayList();
        downloadExceptionHandle(copyOnWriteArrayList);
        if (!copyOnWriteArrayList.isEmpty()) {
            Statistics.INSTANCE.recordQueryStatistic(this.configTrace, copyOnWriteArrayList.isEmpty() ? "false" : "true");
            return copyOnWriteArrayList;
        }
        if (!this.configFile.exists() || !this.configFile.isDirectory()) {
            Statistics.INSTANCE.recordQueryStatistic(this.configTrace, e.E(new TapManifest(null, null, null, null, null, null, null, 127, null)).isEmpty() ? "false" : "true");
            return e.E(new TapManifest(null, null, null, null, null, null, null, 127, null));
        }
        File[] fileArrListFiles = this.configFile.listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                if (j.b(file.getName(), Const.TAPMANIFEST)) {
                    byte[] bArrC = b.c(file);
                    if (file.canRead() && bArrC.length != 0) {
                        copyOnWriteArrayList.add(TapManifest.ADAPTER.decode(bArrC));
                    }
                } else {
                    String name = file.getName();
                    j.f(name, "it.name");
                    String absolutePath = file.getAbsolutePath();
                    j.f(absolutePath, "it.absolutePath");
                    concurrentHashMap.put(name, absolutePath);
                }
            }
        }
        int i9 = 0;
        for (Object obj : ((TapManifest) copyOnWriteArrayList.get(0)).getPluginList()) {
            int i10 = i9 + 1;
            if (i9 < 0) {
                o.t0();
                throw null;
            }
            PluginInfo pluginInfo = (PluginInfo) obj;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : concurrentHashMap.entrySet()) {
                String str = (String) entry.getKey();
                String pluginName = pluginInfo.getPluginName();
                j.d(pluginName);
                if (kotlin.text.o.a0(str, pluginName)) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            copyOnWriteArrayList2.add(PluginInfo.copy$default(pluginInfo, pluginInfo.getPluginName(), pluginInfo.getMd5(), pluginInfo.getSize(), (String) n.z0(linkedHashMap.values()), null, 16, null));
            i9 = i10;
        }
        Object obj2 = copyOnWriteArrayList.get(0);
        j.f(obj2, "returnData[0]");
        copyOnWriteArrayList.set(0, TapManifest.copy$default((TapManifest) obj2, ((TapManifest) copyOnWriteArrayList.get(0)).getArtifactId(), ((TapManifest) copyOnWriteArrayList.get(0)).getArtifactVersion(), copyOnWriteArrayList2, ((TapManifest) copyOnWriteArrayList.get(0)).getExtInfo(), Boolean.TRUE, 0, null, 64, null));
        Statistics.INSTANCE.recordQueryStatistic(this.configTrace, copyOnWriteArrayList.isEmpty() ? "false" : "true");
        return copyOnWriteArrayList;
    }
}
