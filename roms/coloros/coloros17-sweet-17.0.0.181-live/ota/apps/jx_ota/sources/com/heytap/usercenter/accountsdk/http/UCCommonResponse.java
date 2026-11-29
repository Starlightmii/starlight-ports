package com.heytap.usercenter.accountsdk.http;

import android.text.TextUtils;
import com.heytap.mcssdk.mode.CommandMessage;
import com.heytap.mcssdk.mode.Message;
import com.heytap.msp.v2.result.BaseAppError;
import com.heytap.usercenter.accountsdk.helper.Base64Helper;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import com.platform.usercenter.basic.annotation.Keep;
import com.platform.usercenter.network.header.UCHeaderHelperV2;
import com.platform.usercenter.tools.algorithm.XORUtils;
import com.platform.usercenter.tools.json.JsonUtil;
import com.platform.usercenter.tools.log.UCLogUtil;
import java.io.UnsupportedEncodingException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@Keep
@Deprecated
public abstract class UCCommonResponse<T> implements UCBaseResult {
    private static final String TAG = "UCCommonResponse";
    public T data;
    public ErrorResp error;
    public boolean success;

    @Keep
    public static class ErrorResp {
        public String code;
        public String message;
    }

    public String getCode() {
        ErrorResp errorResp = this.error;
        return errorResp != null ? errorResp.code : "0";
    }

    public String getMessage() {
        ErrorResp errorResp = this.error;
        return errorResp != null ? errorResp.message : "nothing happen";
    }

    public boolean isSuccess() {
        return this.success;
    }

    public void loadCommonJson(JSONObject jSONObject, UCCommonResponse<T> uCCommonResponse) {
        if (jSONObject == null || uCCommonResponse == null) {
            return;
        }
        try {
            uCCommonResponse.success = JsonUtil.getjsonBoolean(jSONObject, BaseAppError.CODE_SUCCESS_INFO);
            ErrorResp errorResp = new ErrorResp();
            String str = JsonUtil.getjsonString(jSONObject, "error");
            if (!TextUtils.isEmpty(str)) {
                JSONObject jSONObject2 = new JSONObject(str);
                errorResp.code = JsonUtil.getjsonString(jSONObject2, CommandMessage.CODE);
                errorResp.message = JsonUtil.getjsonString(jSONObject2, Message.MESSAGE);
                uCCommonResponse.error = errorResp;
            }
            String str2 = JsonUtil.getjsonString(jSONObject, ClientDataEntity.COL_DATA);
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            try {
                uCCommonResponse.data = parserData(new JSONObject(str2));
            } catch (JSONException e3) {
                UCLogUtil.detailE("JSONException = " + e3.getMessage());
                uCCommonResponse.data = parserData(str2);
            }
        } catch (JSONException e10) {
            UCLogUtil.e(TAG, e10.toString());
        }
    }

    public T parserData(String str) {
        return null;
    }

    public abstract T parserData(JSONObject jSONObject);

    public void setSuccess(boolean z10) {
        this.success = z10;
    }

    @Override // com.heytap.usercenter.accountsdk.http.UCBaseResult
    public UCCommonResponse<T> parseNetworkResponse(byte[] bArr) {
        try {
            String str = new String(bArr, UCHeaderHelperV2.UTF_8);
            UCLogUtil.i("parseNetworkResponse UCCommonResponse body = " + XORUtils.encrypt(Base64Helper.base64Encode(str), 8));
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            loadCommonJson(new JSONObject(str), this);
            return this;
        } catch (UnsupportedEncodingException e3) {
            UCLogUtil.e(TAG, e3.toString());
            return null;
        } catch (JSONException e10) {
            UCLogUtil.e(TAG, e10.toString());
            return null;
        }
    }
}
