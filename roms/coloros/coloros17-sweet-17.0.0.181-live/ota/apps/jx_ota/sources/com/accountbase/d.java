package com.accountbase;

import android.text.TextUtils;
import android.util.Log;
import androidx.lifecycle.g0;
import com.heytap.usercenter.accountsdk.http.UCProviderRepository;
import com.heytap.usercenter.accountsdk.http.UCServiceApi;
import com.heytap.usercenter.accountsdk.model.BasicUserInfo;
import com.heytap.usercenter.accountsdk.model.IpcAccountEntity;
import com.platform.usercenter.basic.core.mvvm.BaseNetworkBound;
import com.platform.usercenter.basic.core.mvvm.ProtocolHelper;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static d f2971a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.accountbase.a f2972b;
    private final b c;
    private final ProtocolHelper d = new ProtocolHelper();

    public class a extends c<BasicUserInfo, BasicUserInfo> {
        final /* synthetic */ IpcAccountEntity d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f2973e;

        public a(IpcAccountEntity ipcAccountEntity, boolean z10) {
            this.d = ipcAccountEntity;
            this.f2973e = z10;
        }

        @Override // com.accountbase.c
        public g0 c() {
            return d.this.f2972b.a(this.d);
        }

        @Override // com.accountbase.c
        public void a(BasicUserInfo basicUserInfo) {
            d.this.f2972b.a(this.d, basicUserInfo);
        }

        @Override // com.accountbase.c
        public String b() {
            return this.d.authToken;
        }

        @Override // com.accountbase.c
        public g0 a(String str) {
            return d.this.c.a(str);
        }

        @Override // com.accountbase.c
        public boolean b(BasicUserInfo basicUserInfo) {
            Log.i("userCenterIpc", "UserInfoRepositoryshouldFetch start foreground = " + this.f2973e);
            if (basicUserInfo == null) {
                Log.i("userCenterIpc", "UserInfoRepositoryshouldFetch end basicUserinfo == null ");
                return true;
            }
            if (!this.f2973e && !TextUtils.isEmpty(basicUserInfo.ssoid) && !TextUtils.isEmpty(this.d.ssoid) && !TextUtils.equals(basicUserInfo.ssoid, this.d.ssoid)) {
                return true;
            }
            boolean zEquals = TextUtils.equals(basicUserInfo.userName, this.d.accountName);
            boolean zEquals2 = TextUtils.equals(basicUserInfo.accountName, this.d.showUserName);
            boolean zEquals3 = TextUtils.equals(basicUserInfo.avatarUrl, this.d.avatar);
            if (zEquals && zEquals2 && zEquals3) {
                boolean z10 = this.f2973e && basicUserInfo.validTime < System.currentTimeMillis();
                Log.i("userCenterIpc", "UserInfoRepositoryshouldFetch end fetch = " + z10);
                return z10;
            }
            Log.i("userCenterIpc", "UserInfoRepositoryshouldFetch end fieldEqual not equal userNameEquals = " + zEquals + ", accountNameEquals = " + zEquals2 + ", avatarUrlEquals = " + zEquals3);
            return true;
        }
    }

    private d(com.accountbase.a aVar, b bVar) {
        this.f2972b = aVar;
        this.c = bVar;
    }

    public static d a() {
        if (f2971a == null) {
            f2971a = new d(new com.accountbase.a(), new b((UCServiceApi) UCProviderRepository.provideAccountService(UCServiceApi.class)));
        }
        return f2971a;
    }

    public g0 a(boolean z10, IpcAccountEntity ipcAccountEntity) {
        return this.d.runIfNotRunning("queryUserInfo", new BaseNetworkBound(new a(ipcAccountEntity, z10)).asLiveData());
    }
}
