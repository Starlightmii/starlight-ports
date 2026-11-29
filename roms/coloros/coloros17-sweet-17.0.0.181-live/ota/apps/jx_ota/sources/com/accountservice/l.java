package com.accountservice;

import com.oplus.account.netrequest.annotation.AcNeedEncrypt;
import com.platform.usercenter.account.ams.apis.beans.AcCheckUpgradeRequest;
import com.platform.usercenter.account.ams.apis.beans.AcCheckUpgradeResponse;
import com.platform.usercenter.common.net.newnet.data.AcIdSdkNetResponse;
import com.platform.usercenter.common.net.newnet.interceptor.AcIdSdkPreHeaderInterceptor;

/* JADX INFO: loaded from: classes.dex */
public interface l {
    @ch.o("uc/v1/verification/check-upgrade")
    @AcNeedEncrypt(version = "v1")
    retrofit2.c<AcIdSdkNetResponse<AcCheckUpgradeResponse, Object>> a(@ch.i(AcIdSdkPreHeaderInterceptor.HEADER_BIZ_APPID) String str, @ch.i(AcIdSdkPreHeaderInterceptor.HEADER_BIZ_APPKEY) String str2, @ch.a AcCheckUpgradeRequest acCheckUpgradeRequest);
}
