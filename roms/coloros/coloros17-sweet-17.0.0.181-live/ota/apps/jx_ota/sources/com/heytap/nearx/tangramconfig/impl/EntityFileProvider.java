package com.heytap.nearx.tangramconfig.impl;

import com.heytap.backup.sdk.common.plugin.BRPluginConfig;
import com.heytap.nearx.tangramconfig.BuildConfig;
import com.heytap.nearx.tangramconfig.api.EntityProvider;
import com.heytap.nearx.tangramconfig.bean.ConfigTrace;
import com.heytap.nearx.tangramconfig.bean.ConfigTraceKt;
import com.heytap.nearx.tangramconfig.bean.EntityQueryParams;
import com.heytap.nearx.tangramconfig.statistic.Statistics;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import o9.e;
import sf.c;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\b\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ'\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0013\u001a\u00020\u00072\u0018\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001dR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001eR\u0016\u0010\u001f\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R*\u0010\u0012\u001a\u0016\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010!¨\u0006\""}, d2 = {"Lcom/heytap/nearx/tangramconfig/impl/EntityFileProvider;", "Lcom/heytap/nearx/tangramconfig/api/EntityProvider;", "Ljava/io/File;", "Lcom/heytap/nearx/tangramconfig/bean/ConfigTrace;", "configTrace", "<init>", "(Lcom/heytap/nearx/tangramconfig/bean/ConfigTrace;)V", "Lkotlin/n;", "notifyFileChanged", "()V", "", "configId", "", BRPluginConfig.VERSION, "configName", "onConfigChanged", "(Ljava/lang/String;ILjava/lang/String;)V", "Lkotlin/Function2;", "fileListener", "observeFileChanged", "(Lsf/c;)V", "", "hasInit", "()Z", "Lcom/heytap/nearx/tangramconfig/bean/EntityQueryParams;", "queryParams", "", "queryEntities", "(Lcom/heytap/nearx/tangramconfig/bean/EntityQueryParams;)Ljava/util/List;", "Lcom/heytap/nearx/tangramconfig/bean/ConfigTrace;", "Ljava/lang/String;", "configFile", "Ljava/io/File;", "Lsf/c;", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class EntityFileProvider implements EntityProvider<File> {
    private File configFile;
    private final String configId;
    private final ConfigTrace configTrace;
    private c fileListener;

    public EntityFileProvider(ConfigTrace configTrace) {
        j.g(configTrace, "configTrace");
        this.configTrace = configTrace;
        this.configId = configTrace.getConfigId();
        this.configFile = new File(configTrace.getConfigPath());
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
    public void onConfigChanged(String configId, int version, String configName) {
        j.g(configId, "configId");
        j.g(configName, "configName");
        File file = new File(this.configTrace.getConfigPath());
        if (version < 0 && !file.exists() && j.b(this.configTrace.getConfigId(), configId)) {
            this.configFile = new File(this.configTrace.getConfigPath());
            notifyFileChanged();
        } else if (j.b(this.configTrace.getConfigId(), configId) && file.exists()) {
            this.configFile = file;
            notifyFileChanged();
        }
    }

    @Override // com.heytap.nearx.tangramconfig.api.EntityProvider
    public List<File> queryEntities(EntityQueryParams queryParams) {
        j.g(queryParams, "queryParams");
        if (!j.b(this.configFile.getAbsolutePath(), this.configTrace.getConfigPath())) {
            this.configFile = new File(this.configTrace.getConfigPath());
        }
        List<File> listE = e.E(this.configFile);
        Statistics.INSTANCE.recordQueryStatistic(this.configTrace, !listE.isEmpty() ? "true" : "false");
        return listE;
    }
}
