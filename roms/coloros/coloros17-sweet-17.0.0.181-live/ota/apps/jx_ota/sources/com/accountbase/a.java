package com.accountbase;

import android.text.TextUtils;
import androidx.lifecycle.g0;
import com.heytap.usercenter.accountsdk.helper.AccountPrefUtils;
import com.heytap.usercenter.accountsdk.model.BasicUserInfo;
import com.heytap.usercenter.accountsdk.model.IpcAccountEntity;
import com.platform.usercenter.BaseApp;
import com.platform.usercenter.basic.core.mvvm.ComputableLiveData;
import com.platform.usercenter.tools.log.UCLogUtil;

/* JADX INFO: loaded from: classes.dex */
class a {

    /* JADX INFO: renamed from: com.accountbase.a$a, reason: collision with other inner class name */
    public class C0000a extends ComputableLiveData<BasicUserInfo> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ IpcAccountEntity f2952a;

        public C0000a(IpcAccountEntity ipcAccountEntity) {
            this.f2952a = ipcAccountEntity;
        }

        @Override // com.platform.usercenter.basic.core.mvvm.ComputableLiveData
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public BasicUserInfo compute() {
            IpcAccountEntity ipcAccountEntity = this.f2952a;
            if (ipcAccountEntity == null) {
                return null;
            }
            String str = !TextUtils.isEmpty(ipcAccountEntity.accountName) ? this.f2952a.accountName : null;
            if (!TextUtils.isEmpty(this.f2952a.ssoid)) {
                str = this.f2952a.ssoid;
            }
            if (!TextUtils.isEmpty(str)) {
                return AccountPrefUtils.getUserInfo(BaseApp.mContext, str);
            }
            UCLogUtil.i("LocalUserInfoDataSourcecacheKey is null");
            return null;
        }
    }

    public g0 a(IpcAccountEntity ipcAccountEntity) {
        return new C0000a(ipcAccountEntity).getLiveData();
    }

    public void a(IpcAccountEntity ipcAccountEntity, BasicUserInfo basicUserInfo) {
        if (basicUserInfo == null) {
            return;
        }
        String str = !TextUtils.isEmpty(ipcAccountEntity.accountName) ? ipcAccountEntity.accountName : null;
        if (!TextUtils.isEmpty(ipcAccountEntity.ssoid)) {
            str = ipcAccountEntity.ssoid;
        }
        if (TextUtils.isEmpty(str)) {
            UCLogUtil.i("LocalUserInfoDataSourcecacheKey is null");
            return;
        }
        UCLogUtil.i("LocalUserInfoDataSourcesave data success");
        basicUserInfo.validTime = System.currentTimeMillis() + 600000;
        AccountPrefUtils.saveUserInfo(BaseApp.mContext, str, basicUserInfo);
    }
}
