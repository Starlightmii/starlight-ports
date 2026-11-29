package com.heytap.nearx.tangramconfig.impl;

import com.heytap.nearx.tangramconfig.BuildConfig;
import com.heytap.nearx.tangramconfig.TangramConfigCtrl;
import com.heytap.nearx.tangramconfig.api.AreaHost;
import com.heytap.nearx.tangramconfig.strategy.Fields;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/heytap/nearx/tangramconfig/impl/FixedAreaCodeHost;", "Lcom/heytap/nearx/tangramconfig/api/AreaHost;", "", Fields.CONFIG_URL, "<init>", "(Ljava/lang/String;)V", "Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;", "cloudConfig", "Lkotlin/n;", "onAttach", "(Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;)V", "getConfigUpdateUrl", "()Ljava/lang/String;", "Ljava/lang/String;", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class FixedAreaCodeHost implements AreaHost {
    private final String configUrl;

    public FixedAreaCodeHost(String configUrl) {
        j.g(configUrl, "configUrl");
        this.configUrl = configUrl;
    }

    @Override // com.heytap.nearx.tangramconfig.api.AreaHost
    /* JADX INFO: renamed from: getConfigUpdateUrl, reason: from getter */
    public String getConfigUrl() {
        return this.configUrl;
    }

    @Override // com.heytap.nearx.tangramconfig.api.AreaHost
    public void onAttach(TangramConfigCtrl cloudConfig) {
        j.g(cloudConfig, "cloudConfig");
    }
}
