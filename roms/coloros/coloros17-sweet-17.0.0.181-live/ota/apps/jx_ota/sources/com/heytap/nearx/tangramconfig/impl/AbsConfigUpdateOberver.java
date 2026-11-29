package com.heytap.nearx.tangramconfig.impl;

import com.heytap.nearx.tangramconfig.BuildConfig;
import com.heytap.nearx.tangramconfig.api.CheckUpdateStatus;
import com.heytap.nearx.tangramconfig.api.IConfigUpdateListener;
import com.heytap.nearx.tangramconfig.bean.CheckupdateInfo;
import com.heytap.nearx.tangramconfig.bean.ConfigVersionInfo;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0015\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/heytap/nearx/tangramconfig/impl/AbsConfigUpdateOberver;", "Lcom/heytap/nearx/tangramconfig/api/IConfigUpdateListener;", "<init>", "()V", "updateListener", "Lkotlin/n;", "addConfigUpdateListener", "(Lcom/heytap/nearx/tangramconfig/api/IConfigUpdateListener;)V", "Lcom/heytap/nearx/tangramconfig/api/CheckUpdateStatus;", ClientDataEntity.COL_STATUS, "onCheckUpdateStatus", "(Lcom/heytap/nearx/tangramconfig/api/CheckUpdateStatus;)V", "Lcom/heytap/nearx/tangramconfig/bean/CheckupdateInfo;", "checkupdateInfo", "Lcom/heytap/nearx/tangramconfig/bean/ConfigVersionInfo;", "configVersionInfo", "onConfigUpdateProgress", "(Lcom/heytap/nearx/tangramconfig/bean/CheckupdateInfo;Lcom/heytap/nearx/tangramconfig/bean/ConfigVersionInfo;)V", "state", "onConfigUpdateAfter", "(Lcom/heytap/nearx/tangramconfig/bean/ConfigVersionInfo;)V", "onConfigUpdateFailed", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class AbsConfigUpdateOberver implements IConfigUpdateListener {
    @Override // com.heytap.nearx.tangramconfig.api.IConfigUpdateListener
    public void addConfigUpdateListener(IConfigUpdateListener updateListener) {
        j.g(updateListener, "updateListener");
    }

    @Override // com.heytap.nearx.tangramconfig.api.IConfigUpdateListener
    public void onCheckUpdateStatus(CheckUpdateStatus status) {
        j.g(status, "status");
    }

    @Override // com.heytap.nearx.tangramconfig.api.IConfigUpdateListener
    public void onConfigUpdateAfter(ConfigVersionInfo state) {
        j.g(state, "state");
    }

    @Override // com.heytap.nearx.tangramconfig.api.IConfigUpdateListener
    public void onConfigUpdateFailed(ConfigVersionInfo state) {
        j.g(state, "state");
    }

    @Override // com.heytap.nearx.tangramconfig.api.IConfigUpdateListener
    public void onConfigUpdateProgress(CheckupdateInfo checkupdateInfo, ConfigVersionInfo configVersionInfo) {
        j.g(checkupdateInfo, "checkupdateInfo");
        j.g(configVersionInfo, "configVersionInfo");
    }
}
