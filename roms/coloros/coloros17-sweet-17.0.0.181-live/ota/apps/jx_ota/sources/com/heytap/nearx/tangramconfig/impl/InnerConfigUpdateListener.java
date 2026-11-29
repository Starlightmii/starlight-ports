package com.heytap.nearx.tangramconfig.impl;

import androidx.appcompat.app.l0;
import androidx.emoji2.text.k;
import com.heytap.nearx.tangramconfig.BuildConfig;
import com.heytap.nearx.tangramconfig.TangramConfigCtrl;
import com.heytap.nearx.tangramconfig.api.CheckUpdateStatus;
import com.heytap.nearx.tangramconfig.api.IConfigUpdateListener;
import com.heytap.nearx.tangramconfig.bean.CheckupdateInfo;
import com.heytap.nearx.tangramconfig.bean.ConfigVersionInfo;
import com.heytap.nearx.tangramconfig.observable.Scheduler;
import com.heytap.nearx.tangramconfig.util.ThreadUtil;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0017\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00010\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/heytap/nearx/tangramconfig/impl/InnerConfigUpdateListener;", "Lcom/heytap/nearx/tangramconfig/api/IConfigUpdateListener;", "Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;", "controller", "<init>", "(Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;)V", "updateListener", "Lkotlin/n;", "addConfigUpdateListener", "(Lcom/heytap/nearx/tangramconfig/api/IConfigUpdateListener;)V", "Lcom/heytap/nearx/tangramconfig/api/CheckUpdateStatus;", ClientDataEntity.COL_STATUS, "onCheckUpdateStatus", "(Lcom/heytap/nearx/tangramconfig/api/CheckUpdateStatus;)V", "Lcom/heytap/nearx/tangramconfig/bean/CheckupdateInfo;", "checkupdateInfo", "Lcom/heytap/nearx/tangramconfig/bean/ConfigVersionInfo;", "configVersionInfo", "onConfigUpdateProgress", "(Lcom/heytap/nearx/tangramconfig/bean/CheckupdateInfo;Lcom/heytap/nearx/tangramconfig/bean/ConfigVersionInfo;)V", "state", "onConfigUpdateAfter", "(Lcom/heytap/nearx/tangramconfig/bean/ConfigVersionInfo;)V", "onConfigUpdateFailed", "Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;", "getController", "()Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;", "Ljava/util/concurrent/CopyOnWriteArrayList;", "updateListeners", "Ljava/util/concurrent/CopyOnWriteArrayList;", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class InnerConfigUpdateListener implements IConfigUpdateListener {
    private final TangramConfigCtrl controller;
    private final CopyOnWriteArrayList<IConfigUpdateListener> updateListeners;

    public InnerConfigUpdateListener(TangramConfigCtrl controller) {
        j.g(controller, "controller");
        this.controller = controller;
        this.updateListeners = new CopyOnWriteArrayList<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCheckUpdateStatus$lambda$1(InnerConfigUpdateListener this$0, CheckUpdateStatus status) {
        j.g(this$0, "this$0");
        j.g(status, "$status");
        Iterator<T> it = this$0.updateListeners.iterator();
        while (it.hasNext()) {
            try {
                ((IConfigUpdateListener) it.next()).onCheckUpdateStatus(status);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onConfigUpdateAfter$lambda$5(InnerConfigUpdateListener this$0, ConfigVersionInfo state) {
        j.g(this$0, "this$0");
        j.g(state, "$state");
        Iterator<T> it = this$0.updateListeners.iterator();
        while (it.hasNext()) {
            try {
                ((IConfigUpdateListener) it.next()).onConfigUpdateAfter(state);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onConfigUpdateFailed$lambda$7(InnerConfigUpdateListener this$0, ConfigVersionInfo state) {
        j.g(this$0, "this$0");
        j.g(state, "$state");
        Iterator<T> it = this$0.updateListeners.iterator();
        while (it.hasNext()) {
            ((IConfigUpdateListener) it.next()).onConfigUpdateFailed(state);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onConfigUpdateProgress$lambda$3(InnerConfigUpdateListener this$0, CheckupdateInfo checkupdateInfo, ConfigVersionInfo configVersionInfo) {
        j.g(this$0, "this$0");
        j.g(checkupdateInfo, "$checkupdateInfo");
        j.g(configVersionInfo, "$configVersionInfo");
        Iterator<T> it = this$0.updateListeners.iterator();
        while (it.hasNext()) {
            try {
                ((IConfigUpdateListener) it.next()).onConfigUpdateProgress(checkupdateInfo, configVersionInfo);
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.heytap.nearx.tangramconfig.api.IConfigUpdateListener
    public void addConfigUpdateListener(IConfigUpdateListener updateListener) {
        j.g(updateListener, "updateListener");
        CopyOnWriteArrayList<IConfigUpdateListener> copyOnWriteArrayList = this.updateListeners;
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.contains(updateListener)) {
            return;
        }
        this.updateListeners.add(updateListener);
    }

    public final TangramConfigCtrl getController() {
        return this.controller;
    }

    @Override // com.heytap.nearx.tangramconfig.api.IConfigUpdateListener
    public void onCheckUpdateStatus(CheckUpdateStatus status) {
        j.g(status, "status");
        ThreadUtil.executeInThreadPool(new l0(17, this, status));
    }

    @Override // com.heytap.nearx.tangramconfig.api.IConfigUpdateListener
    public void onConfigUpdateAfter(ConfigVersionInfo state) {
        j.g(state, "state");
        ThreadUtil.executeInThreadPool(new a(this, state, 0));
    }

    @Override // com.heytap.nearx.tangramconfig.api.IConfigUpdateListener
    public void onConfigUpdateFailed(ConfigVersionInfo state) {
        j.g(state, "state");
        Scheduler.INSTANCE.executeIO(new a(this, state, 1));
    }

    @Override // com.heytap.nearx.tangramconfig.api.IConfigUpdateListener
    public void onConfigUpdateProgress(CheckupdateInfo checkupdateInfo, ConfigVersionInfo configVersionInfo) {
        j.g(checkupdateInfo, "checkupdateInfo");
        j.g(configVersionInfo, "configVersionInfo");
        ThreadUtil.executeInThreadPool(new k(this, 5, checkupdateInfo, configVersionInfo));
    }
}
