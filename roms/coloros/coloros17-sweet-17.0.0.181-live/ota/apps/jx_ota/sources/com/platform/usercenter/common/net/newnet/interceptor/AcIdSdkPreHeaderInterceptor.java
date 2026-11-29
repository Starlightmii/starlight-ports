package com.platform.usercenter.common.net.newnet.interceptor;

import android.content.Context;
import androidx.annotation.Keep;
import com.oplus.account.netrequest.intercepter.c;
import com.oplus.ota.enterprise.download.b;
import com.platform.usercenter.common.constants.AcConstants;
import com.platform.usercenter.common.util.AcApkInfoHelper;
import com.platform.usercenter.common.util.AcLogUtil;
import eg.f;
import okhttp3.k0;
import okhttp3.y;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class AcIdSdkPreHeaderInterceptor extends c {
    public static final String HEADER_BIZ_APPID = "X-Biz-AppId";
    public static final String HEADER_BIZ_APPKEY = "X-Biz-AppKey";
    private static final String HEADER_BIZ_PACKAGE = "X-Biz-Package";
    private static final String HEADER_BIZ_VERSION = "X-Biz-Version";
    private static final String TAG = "AcIntercept._AcIdSdkPreHeaderInterceptor";
    private Context mContext;

    public AcIdSdkPreHeaderInterceptor(Context context) {
        this.mContext = context;
    }

    @Override // okhttp3.z
    public k0 intercept(y yVar) {
        f fVar = (f) yVar;
        b bVarC = fVar.f8760e.c();
        try {
            bVarC.a(HEADER_BIZ_PACKAGE, "" + this.mContext.getPackageName());
            StringBuilder sb2 = new StringBuilder("");
            Context context = this.mContext;
            sb2.append(AcApkInfoHelper.getVersionName(context, context.getPackageName()));
            bVarC.a(HEADER_BIZ_VERSION, sb2.toString());
            bVarC.a("X-SDK-VERSION", "1.4.1");
            bVarC.a("X-SDK-TYPE", AcConstants.ID_SDK_TYPE);
        } catch (Exception e3) {
            AcLogUtil.e(TAG, "intercept exception e = " + e3);
        }
        return fVar.b(bVarC.b());
    }
}
