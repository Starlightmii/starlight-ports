package com.heytap.nearx.tangramconfig.api;

import com.heytap.nearx.tangramconfig.BuildConfig;
import com.heytap.nearx.tangramconfig.bean.CheckupdateInfo;
import com.heytap.nearx.tangramconfig.bean.ConfigVersionInfo;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\bf\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014J\u0017\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0000H&¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\fH&¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\fH&¢\u0006\u0004\b\u0013\u0010\u0012¨\u0006\u0015"}, d2 = {"Lcom/heytap/nearx/tangramconfig/api/IConfigUpdateListener;", "", "updateListener", "Lkotlin/n;", "addConfigUpdateListener", "(Lcom/heytap/nearx/tangramconfig/api/IConfigUpdateListener;)V", "Lcom/heytap/nearx/tangramconfig/api/CheckUpdateStatus;", ClientDataEntity.COL_STATUS, "onCheckUpdateStatus", "(Lcom/heytap/nearx/tangramconfig/api/CheckUpdateStatus;)V", "Lcom/heytap/nearx/tangramconfig/bean/CheckupdateInfo;", "checkupdateInfo", "Lcom/heytap/nearx/tangramconfig/bean/ConfigVersionInfo;", "configVersionInfo", "onConfigUpdateProgress", "(Lcom/heytap/nearx/tangramconfig/bean/CheckupdateInfo;Lcom/heytap/nearx/tangramconfig/bean/ConfigVersionInfo;)V", "state", "onConfigUpdateAfter", "(Lcom/heytap/nearx/tangramconfig/bean/ConfigVersionInfo;)V", "onConfigUpdateFailed", "Companion", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface IConfigUpdateListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/nearx/tangramconfig/api/IConfigUpdateListener$Companion;", "", "()V", "DEFAULT", "Lcom/heytap/nearx/tangramconfig/api/IConfigUpdateListener;", "getDEFAULT", "()Lcom/heytap/nearx/tangramconfig/api/IConfigUpdateListener;", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final IConfigUpdateListener DEFAULT = new IConfigUpdateListener() { // from class: com.heytap.nearx.tangramconfig.api.IConfigUpdateListener$Companion$DEFAULT$1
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
        };

        private Companion() {
        }

        public final IConfigUpdateListener getDEFAULT() {
            return DEFAULT;
        }
    }

    void addConfigUpdateListener(IConfigUpdateListener updateListener);

    void onCheckUpdateStatus(CheckUpdateStatus status);

    void onConfigUpdateAfter(ConfigVersionInfo state);

    void onConfigUpdateFailed(ConfigVersionInfo state);

    void onConfigUpdateProgress(CheckupdateInfo checkupdateInfo, ConfigVersionInfo configVersionInfo);
}
