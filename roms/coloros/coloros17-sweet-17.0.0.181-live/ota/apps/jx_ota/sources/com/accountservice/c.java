package com.accountservice;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.platform.usercenter.account.ams.ipc.ResponseEnum;
import com.platform.usercenter.common.constants.AcConstants;
import com.platform.usercenter.common.util.AcJsonUtils;
import com.platform.usercenter.common.util.AcLogUtil;
import com.platform.usercenter.sdk.verifysystembasic.callback.VerifySysCallBack;
import com.platform.usercenter.sdk.verifysystembasic.data.AcOperateType;
import com.platform.usercenter.sdk.verifysystembasic.data.AcResultData;
import com.platform.usercenter.sdk.verifysystembasic.data.AcVerifyResultData;
import com.platform.usercenter.sdk.verifysystembasic.data.VerifyParam;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static VerifySysCallBack f2981b;
    public static VerifyParam c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f2980a = new c();
    public static final a d = new a(Looper.getMainLooper());

    public static final class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            kotlin.jvm.internal.j.g(msg, "msg");
            VerifySysCallBack verifySysCallBack = c.f2981b;
            if (verifySysCallBack == null) {
                AcLogUtil.e("ApkInfoUtil", "mCallBack is null");
                return;
            }
            if (!msg.getData().isEmpty()) {
                StringBuilder sbA = g.a("msg data: ");
                sbA.append(msg.getData());
                AcLogUtil.i("ApkInfoUtil", sbA.toString());
            }
            Bundle data = msg.getData();
            AcResultData acResultData = (AcResultData) AcJsonUtils.stringToClass(data != null ? data.getString(AcConstants.KEY_REQUEST_INTENT_EXTRA_VERIFY_RESULT) : null, AcResultData.class);
            if (acResultData == null) {
                AcLogUtil.e("ApkInfoUtil", "data is null");
                AcVerifyResultData acVerifyResultData = new AcVerifyResultData();
                VerifyParam verifyParam = c.c;
                acVerifyResultData.setCode(kotlin.jvm.internal.j.b(verifyParam != null ? verifyParam.getOperateType() : null, AcOperateType.COMPLETE_TYPE) ? ResponseEnum.COMPLETE_RESULT_CODE_FAILED.getCode() : ResponseEnum.VERIFY_RESULT_CODE_FAILED.getCode());
                acVerifyResultData.setMsg("data is null");
                VerifyParam verifyParam2 = c.c;
                acVerifyResultData.setBusinessId(verifyParam2 != null ? verifyParam2.getBusinessId() : null);
                VerifyParam verifyParam3 = c.c;
                acVerifyResultData.setRequestCode(verifyParam3 != null ? verifyParam3.getRequestCode() : null);
                verifySysCallBack.callBack(acVerifyResultData);
                return;
            }
            ResponseEnum responseEnum = ResponseEnum.VERIFY_RESULT_CODE_FAILED;
            int code = responseEnum.getCode();
            int code2 = responseEnum.getCode();
            String remark = responseEnum.getRemark();
            String code3 = acResultData.getCode();
            if (kotlin.jvm.internal.j.b(code3, AcConstants.VERIFY_RESULT_CODE_CANCEL)) {
                ResponseEnum responseEnum2 = ResponseEnum.VERIFY_RESULT_CODE_CANCEL;
                code = responseEnum2.getCode();
                code2 = responseEnum2.getCode();
                remark = responseEnum2.getRemark();
            } else if (kotlin.jvm.internal.j.b(code3, AcConstants.VERIFY_RESULT_CODE_FAILED)) {
                code = responseEnum.getCode();
                code2 = responseEnum.getCode();
                remark = responseEnum.getRemark();
            } else if (kotlin.jvm.internal.j.b(code3, AcConstants.COMPLETE_RESULT_CODE_CANCEL)) {
                ResponseEnum responseEnum3 = ResponseEnum.COMPLETE_RESULT_CODE_CANCEL;
                code = responseEnum3.getCode();
                code2 = responseEnum3.getCode();
                remark = responseEnum3.getRemark();
            } else if (kotlin.jvm.internal.j.b(code3, AcConstants.COMPLETE_RESULT_CODE_FAILED)) {
                ResponseEnum responseEnum4 = ResponseEnum.COMPLETE_RESULT_CODE_FAILED;
                code = responseEnum4.getCode();
                code2 = responseEnum4.getCode();
                remark = responseEnum4.getRemark();
            } else if (kotlin.jvm.internal.j.b(code3, AcConstants.COMPLETE_RESULT_CODE_EXIST)) {
                ResponseEnum responseEnum5 = ResponseEnum.COMPLETE_RESULT_CODE_EXIST;
                code = responseEnum5.getCode();
                code2 = responseEnum5.getCode();
                remark = responseEnum5.getRemark();
            }
            try {
                String originalCode = acResultData.getOriginalCode();
                Integer numValueOf = originalCode != null ? Integer.valueOf(Integer.parseInt(originalCode)) : null;
                kotlin.jvm.internal.j.d(numValueOf);
                code2 = numValueOf.intValue();
            } catch (Exception e3) {
                AcLogUtil.e("ApkInfoUtil", "originalCode parseInt error", e3);
            }
            if (kotlin.jvm.internal.j.b(AcConstants.VERIFY_RESULT_CODE_SUCCESS, acResultData.getCode()) || kotlin.jvm.internal.j.b(AcConstants.COMPLETE_RESULT_CODE_SUCCESS, acResultData.getCode())) {
                ResponseEnum responseEnum6 = ResponseEnum.SUCCESS;
                code = responseEnum6.getCode();
                code2 = responseEnum6.getCode();
                remark = responseEnum6.getRemark();
            }
            if (code2 > 0) {
                remark = String.valueOf(acResultData.getMsg());
                code = code2;
            }
            AcVerifyResultData acVerifyResultData2 = new AcVerifyResultData();
            acVerifyResultData2.setCode(code);
            acVerifyResultData2.setMsg(remark);
            acVerifyResultData2.setBusinessId(acResultData.getBusinessId());
            acVerifyResultData2.setRequestCode(acResultData.getRequestCode());
            acVerifyResultData2.setTicket(acResultData.getTicket());
            verifySysCallBack.callBack(acVerifyResultData2);
            removeCallbacksAndMessages(null);
        }
    }

    public static final boolean a(Context context, String pkgName) {
        kotlin.jvm.internal.j.g(context, "context");
        kotlin.jvm.internal.j.g(pkgName, "pkgName");
        boolean z10 = context.getPackageManager().getApplicationInfo(pkgName, 128).metaData.getBoolean("verify_sdk_enable", false);
        AcLogUtil.i("ApkInfoUtil", "verifySdkEnable=" + z10);
        return z10;
    }
}
