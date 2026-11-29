package com.accountservice;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.platform.usercenter.account.ams.apis.AcCallback;
import com.platform.usercenter.account.ams.apis.beans.AcApiResponse;
import com.platform.usercenter.account.ams.ipc.ResponseEnum;
import com.platform.usercenter.common.constants.AcConstants;
import com.platform.usercenter.common.util.AcJsonUtils;
import com.platform.usercenter.common.util.AcLogUtil;
import com.platform.usercenter.sdk.teenageauth.AcTeenagerVerifyResult;
import com.platform.usercenter.sdk.verifysystembasic.data.AcResultData;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static AcCallback<AcApiResponse<AcTeenagerVerifyResult>> f2977b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f2976a = new b();
    public static final a c = new a(Looper.getMainLooper());

    public static final class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            kotlin.jvm.internal.j.g(msg, "msg");
            AcCallback<AcApiResponse<AcTeenagerVerifyResult>> acCallback = b.f2977b;
            if (acCallback == null) {
                AcLogUtil.e("ApkInfoUtil", "mCallBack is null");
                return;
            }
            Bundle data = msg.getData();
            AcResultData acResultData = (AcResultData) AcJsonUtils.stringToClass(data != null ? data.getString("KEY_REQUEST_INTENT_EXTRA_RESULT") : null, AcResultData.class);
            if (acResultData == null) {
                AcLogUtil.e("ApkInfoUtil", "data is null");
                ResponseEnum responseEnum = ResponseEnum.TEENATE_VERIFY_RESULT_NULL;
                acCallback.call(new AcApiResponse<>(responseEnum.getCode(), responseEnum.getRemark(), null, 4, null));
                return;
            }
            ResponseEnum responseEnum2 = ResponseEnum.TEENATE_VERIFY_RESULT_CODE_FAILED;
            int code = responseEnum2.getCode();
            int code2 = responseEnum2.getCode();
            String remark = responseEnum2.getRemark();
            if (kotlin.jvm.internal.j.b(acResultData.getCode(), AcConstants.TEENAGE_VERIFY_RESULT_CODE_CANCEL)) {
                ResponseEnum responseEnum3 = ResponseEnum.TEENATE_RESULT_CODE_CANCEL;
                code = responseEnum3.getCode();
                code2 = responseEnum3.getCode();
                remark = responseEnum3.getRemark();
            }
            try {
                String originalCode = acResultData.getOriginalCode();
                Integer numValueOf = originalCode != null ? Integer.valueOf(Integer.parseInt(originalCode)) : null;
                kotlin.jvm.internal.j.d(numValueOf);
                code2 = numValueOf.intValue();
            } catch (Exception e3) {
                AcLogUtil.e("ApkInfoUtil", "originalCode parseInt error", e3);
            }
            if (kotlin.jvm.internal.j.b(AcConstants.TEENAGE_VERIFY_RESULT_CODE_SUCCESS, acResultData.getCode())) {
                ResponseEnum responseEnum4 = ResponseEnum.SUCCESS;
                code = responseEnum4.getCode();
                code2 = responseEnum4.getCode();
                remark = responseEnum4.getRemark();
            }
            if (code2 > 0) {
                remark = String.valueOf(acResultData.getMsg());
                code = code2;
            }
            acCallback.call(new AcApiResponse<>(code, remark, new AcTeenagerVerifyResult(acResultData.getTicket())));
            removeCallbacksAndMessages(null);
        }
    }

    public static final boolean a(Context context, String pkgName) {
        kotlin.jvm.internal.j.g(context, "context");
        kotlin.jvm.internal.j.g(pkgName, "pkgName");
        boolean z10 = context.getPackageManager().getApplicationInfo(pkgName, 128).metaData.getBoolean("teenage_verify_sdk_enable", false);
        AcLogUtil.i("ApkInfoUtil", "teenage_verify_sdk_enable=" + z10);
        return z10;
    }
}
