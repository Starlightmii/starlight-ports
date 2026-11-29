package com.heytap.nearx.tangramconfig.api;

import com.heytap.nearx.tangramconfig.BuildConfig;
import com.heytap.nearx.tangramconfig.TangramConfigCtrl;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/heytap/nearx/tangramconfig/api/AreaHost;", "", "Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;", "cloudConfig", "Lkotlin/n;", "onAttach", "(Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;)V", "", "getConfigUpdateUrl", "()Ljava/lang/String;", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface AreaHost {
    /* JADX INFO: renamed from: getConfigUpdateUrl */
    String getConfigUrl();

    void onAttach(TangramConfigCtrl cloudConfig);
}
