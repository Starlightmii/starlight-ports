package com.accountbase;

import androidx.lifecycle.g0;
import com.heytap.usercenter.accountsdk.http.AccountBasicParam;
import com.heytap.usercenter.accountsdk.http.UCServiceApi;
import com.heytap.usercenter.accountsdk.model.BasicUserInfo;
import com.platform.usercenter.basic.core.mvvm.BaseApiResponse;

/* JADX INFO: loaded from: classes.dex */
class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final UCServiceApi f2954a;

    public class a extends BaseApiResponse<BasicUserInfo> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f2955a;

        public a(String str) {
            this.f2955a = str;
        }

        @Override // com.platform.usercenter.basic.core.mvvm.BaseApiResponse
        public g0 createCall() {
            return b.this.f2954a.queryUserBasicInfo(new AccountBasicParam(this.f2955a));
        }
    }

    public b(UCServiceApi uCServiceApi) {
        this.f2954a = uCServiceApi;
    }

    public g0 a(String str) {
        return new a(str).asLiveData();
    }
}
