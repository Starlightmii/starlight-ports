package com.accountservice;

import com.heytap.usercenter.accountsdk.AcExtension;
import com.platform.usercenter.account.ams.helper.AcProcessForegroundMonitor;

/* JADX INFO: loaded from: classes.dex */
public final class a0 implements AcExtension {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f2975a;

    public a0(boolean z10) {
        this.f2975a = z10;
    }

    @Override // com.heytap.usercenter.accountsdk.AcExtension
    public boolean isForeground() {
        return AcProcessForegroundMonitor.getInstance().isForeground();
    }

    @Override // com.heytap.usercenter.accountsdk.AcExtension
    public boolean isShowAcPage() {
        return this.f2975a;
    }
}
