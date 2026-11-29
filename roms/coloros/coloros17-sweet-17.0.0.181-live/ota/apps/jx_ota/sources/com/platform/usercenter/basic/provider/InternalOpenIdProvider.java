package com.platform.usercenter.basic.provider;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import com.oplus.ota.enterprise.download.b;
import com.platform.usercenter.tools.log.UCLogUtil;
import s4.a;

/* JADX INFO: loaded from: classes2.dex */
public class InternalOpenIdProvider<T> implements IOpenIdProvider<OpenIdBean> {
    private static final String NULL_OUID_MARK = "0000000000000000000000000000000000000000000000000000000000000000";
    private static final String TAG = "InternalOpenIdProvider";
    private final Context mContext;

    public InternalOpenIdProvider(Context context) {
        this.mContext = context;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.platform.usercenter.basic.provider.IOpenIdProvider
    public OpenIdBean create() {
        String str;
        String str2;
        String str3;
        String str4;
        try {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                UCLogUtil.i(TAG, "StdIDSDK Cannot run on MainThread");
                return null;
            }
            a.D(this.mContext);
            if (!a.F()) {
                UCLogUtil.i(TAG, "isSupported stdId = false");
                return null;
            }
            b bVarA = a.A(27);
            String str5 = (String) bVarA.f8018b;
            if (TextUtils.isEmpty(str5)) {
                UCLogUtil.i(TAG, "1 is NULL");
                str = "";
            } else {
                str = str5;
            }
            String str6 = (String) bVarA.c;
            if (TextUtils.isEmpty(str6) || TextUtils.equals(NULL_OUID_MARK, str6)) {
                UCLogUtil.i(TAG, "2 is NULL");
                str2 = "";
            } else {
                str2 = str6;
            }
            String str7 = (String) bVarA.f8020f;
            if (TextUtils.isEmpty(str7)) {
                UCLogUtil.i(TAG, "4 is NULL");
                str3 = "";
            } else {
                str3 = str7;
            }
            String str8 = (String) bVarA.f8019e;
            if (TextUtils.isEmpty(str8)) {
                UCLogUtil.i(TAG, "5 is NULL");
                str4 = "";
            } else {
                str4 = str8;
            }
            return new OpenIdBean(str, str2, "", str3, str4);
        } catch (Exception e3) {
            UCLogUtil.e(TAG, e3);
            return null;
        } catch (NoClassDefFoundError e10) {
            UCLogUtil.e(TAG, e10.getMessage());
            return null;
        }
    }
}
