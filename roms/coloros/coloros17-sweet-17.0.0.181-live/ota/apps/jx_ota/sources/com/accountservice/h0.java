package com.accountservice;

import com.heytap.usercenter.accountsdk.utils.StatusCodeUtil;
import com.platform.usercenter.account.ams.ipc.ResponseEnum;
import com.platform.usercenter.common.util.AcLogUtil;

/* JADX INFO: loaded from: classes.dex */
public final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h0 f2992a = new h0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f2993b = Integer.parseInt(StatusCodeUtil.ERROR_CODE_NO_ACCOUNT_LOGIN);
    public static final int c = Integer.parseInt(StatusCodeUtil.ERROR_CODE_ACCOUNT_LOGIN_FAIL);
    public static final int d = Integer.parseInt(StatusCodeUtil.ERROR_CODE_IPC);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f2994e = Integer.parseInt(StatusCodeUtil.ERROR_CODE_NO_NETWORT_CONNECT);

    public final int a(int i9) {
        int code;
        if (i9 == 30001002 || i9 == c) {
            code = ResponseEnum.AUTH_LOGIN_ERROR.getCode();
        } else if (i9 == 30001004) {
            code = ResponseEnum.CANCEL.getCode();
        } else if (i9 == 30001007) {
            code = ResponseEnum.REMOTE_CALLED_APP_ILLEGAL.getCode();
        } else if (i9 == 30003042 || i9 == f2993b) {
            code = ResponseEnum.ERROR_NOT_AUTH.getCode();
        } else if (i9 == 30003043) {
            code = ResponseEnum.ERROR_REMOTE_SERVICE_NOT_EXIST.getCode();
        } else if (i9 == 30003046) {
            code = ResponseEnum.AUTH_NOT_SHOW_PAGE.getCode();
        } else if (i9 == d) {
            code = ResponseEnum.REMOTE_DATA_NULL.getCode();
        } else {
            code = i9 == f2994e ? ResponseEnum.NETWORK_UNKNOWN_ERROR.getCode() : i9;
        }
        if (code != i9) {
            AcLogUtil.i("AcResponseHelper", "oldCode " + i9 + " transferToNewCode " + code);
        }
        return code;
    }

    public final int a(String str) {
        if (str != null && str.length() != 0) {
            try {
                return a(Integer.parseInt(str));
            } catch (Exception unused) {
                AcLogUtil.e("AcResponseHelper", "old code is not int: " + str);
                return ResponseEnum.ERROR_UNKNOWN_INNER_ERROR.getCode();
            }
        }
        AcLogUtil.e("AcResponseHelper", "old code is null");
        return ResponseEnum.ERROR_UNKNOWN_INNER_ERROR.getCode();
    }
}
