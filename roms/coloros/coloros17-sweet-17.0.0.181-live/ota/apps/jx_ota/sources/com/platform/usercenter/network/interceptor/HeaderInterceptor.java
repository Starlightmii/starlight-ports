package com.platform.usercenter.network.interceptor;

import android.content.Context;
import com.oplus.ota.enterprise.download.b;
import com.platform.usercenter.BaseApp;
import com.platform.usercenter.network.header.IBizHeaderManager;
import com.platform.usercenter.network.header.UCHeaderHelperV1;
import com.platform.usercenter.network.header.UCHeaderHelperV2;
import com.platform.usercenter.network.header.UcOpenIdHeaderHelper;
import com.platform.usercenter.tools.datastructure.StringUtil;
import com.platform.usercenter.tools.device.UCDeviceInfoUtil;
import com.platform.usercenter.tools.log.UCLogUtil;
import eg.f;
import java.io.IOException;
import java.util.Map;
import okhttp3.f0;
import okhttp3.k0;
import okhttp3.y;
import okhttp3.z;

/* JADX INFO: loaded from: classes2.dex */
public class HeaderInterceptor implements z {
    private static final String TAG = "HeaderInterceptor";
    private final Context mContext;
    private final IBizHeaderManager mHeaderManager;

    public HeaderInterceptor(Context context, IBizHeaderManager iBizHeaderManager) {
        this.mContext = context;
        this.mHeaderManager = iBizHeaderManager;
    }

    @Override // okhttp3.z
    public k0 intercept(y yVar) throws IOException {
        f0 f0VarB = ((f) yVar).f8760e;
        try {
            Map<String, String> mapBuildHeader = UCHeaderHelperV1.buildHeader(this.mContext, this.mHeaderManager);
            mapBuildHeader.putAll(UCHeaderHelperV2.buildHeader(this.mContext, this.mHeaderManager));
            mapBuildHeader.putAll(new UcOpenIdHeaderHelper(this.mHeaderManager).getOpenIdHeader(BaseApp.mContext));
            if (!mapBuildHeader.isEmpty()) {
                for (Map.Entry<String, String> entry : mapBuildHeader.entrySet()) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    if (!StringUtil.isEmpty(key) && !StringUtil.isEmpty(value)) {
                        String valueEncoded = UCDeviceInfoUtil.getValueEncoded(value.trim());
                        b bVarC = f0VarB.c();
                        bVarC.a(key.trim(), valueEncoded);
                        f0VarB = bVarC.b();
                    }
                }
            }
        } catch (Exception e3) {
            UCLogUtil.e(TAG, e3);
        }
        try {
            return ((f) yVar).b(f0VarB);
        } catch (Exception e10) {
            UCLogUtil.e(TAG, e10);
            throw new IOException(e10);
        }
    }
}
