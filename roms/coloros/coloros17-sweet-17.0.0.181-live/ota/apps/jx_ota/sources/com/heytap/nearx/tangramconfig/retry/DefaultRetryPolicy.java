package com.heytap.nearx.tangramconfig.retry;

import android.content.Context;
import com.heytap.common.Logger;
import com.heytap.nearx.tangramconfig.BuildConfig;
import com.heytap.nearx.tangramconfig.TangramConfigCtrl;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0003J\u0017\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/heytap/nearx/tangramconfig/retry/DefaultRetryPolicy;", "Lcom/heytap/nearx/tangramconfig/retry/IRetryPolicy;", "<init>", "()V", "Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;", "cloudConfigCtrl", "Landroid/content/Context;", "context", "", "", "map", "Lkotlin/n;", "attach", "(Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;Landroid/content/Context;Ljava/util/Map;)V", "onRetrySuccess", "", "getRetryTime", "()J", "onNetChanged", "tag", "onCheckUpdateFailed", "(Ljava/lang/String;)V", "cloudCtrl", "Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DefaultRetryPolicy implements IRetryPolicy {
    private TangramConfigCtrl cloudCtrl;

    @Override // com.heytap.nearx.tangramconfig.retry.IRetryPolicy
    public void attach(TangramConfigCtrl cloudConfigCtrl, Context context, Map<String, String> map) {
        j.g(cloudConfigCtrl, "cloudConfigCtrl");
        j.g(context, "context");
        j.g(map, "map");
        this.cloudCtrl = cloudConfigCtrl;
    }

    @Override // com.heytap.nearx.tangramconfig.retry.IRetryPolicy
    public long getRetryTime() {
        return 30000L;
    }

    @Override // com.heytap.nearx.tangramconfig.retry.IRetryPolicy
    public void onCheckUpdateFailed(String tag) {
        Logger logger;
        j.g(tag, "tag");
        TangramConfigCtrl tangramConfigCtrl = this.cloudCtrl;
        if (tangramConfigCtrl == null || (logger = tangramConfigCtrl.getLogger()) == null) {
            return;
        }
        Logger.d$default(logger, "DefaultRetryPolicyTAG", "request failed.....default policy catch", null, null, 12, null);
    }

    @Override // com.heytap.nearx.tangramconfig.retry.IRetryPolicy
    public void onNetChanged() {
    }

    @Override // com.heytap.nearx.tangramconfig.retry.IRetryPolicy
    public void onRetrySuccess() {
    }
}
