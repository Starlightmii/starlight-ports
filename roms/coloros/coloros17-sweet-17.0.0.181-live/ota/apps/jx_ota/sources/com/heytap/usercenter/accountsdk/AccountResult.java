package com.heytap.usercenter.accountsdk;

import android.text.TextUtils;
import com.platform.usercenter.basic.annotation.Keep;
import com.platform.usercenter.tools.log.UCLogUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@Keep
public class AccountResult {
    private static final String ACCOUNT_NAME = "accountName";
    private static final String CAN_JUMP_TO_BIND = "canJump2Bind";
    private static final String CONST_AVATAR = "avatar";
    private static final String IS_NAME_MODIFIED = "isNameModified";
    private static final String IS_NEED_BIND = "isNeedBind";
    private static final String OLD_USER_NAME = "oldUserName";
    private static final String RESULT_CODE = "resultCode";
    private static final String RESULT_MSG = "resultMsg";
    private static final String TAG = "AccountResult";
    public String accountName;
    private String avatar;
    private boolean canJump2Bind;
    private boolean isNameModified;
    private boolean isNeedBind;
    private String oldUserName;
    private int resultCode;
    private String resultMsg;

    public AccountResult() {
    }

    public static AccountResult fromJson(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        AccountResult accountResult = new AccountResult();
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.isNull(ACCOUNT_NAME) && jSONObject.get(ACCOUNT_NAME) != JSONObject.NULL) {
                accountResult.setAccountName(jSONObject.getString(ACCOUNT_NAME));
            }
            if (!jSONObject.isNull(OLD_USER_NAME) && jSONObject.get(OLD_USER_NAME) != JSONObject.NULL) {
                accountResult.setOldUserName(jSONObject.getString(OLD_USER_NAME));
            }
            if (!jSONObject.isNull(IS_NEED_BIND) && jSONObject.get(IS_NEED_BIND) != JSONObject.NULL) {
                accountResult.setNeedBind(jSONObject.getBoolean(IS_NEED_BIND));
            }
            if (!jSONObject.isNull(CAN_JUMP_TO_BIND) && jSONObject.get(CAN_JUMP_TO_BIND) != JSONObject.NULL) {
                accountResult.setCanJump2Bind(jSONObject.getBoolean(CAN_JUMP_TO_BIND));
            }
            if (!jSONObject.isNull(IS_NAME_MODIFIED) && jSONObject.get(IS_NAME_MODIFIED) != JSONObject.NULL) {
                accountResult.setNameModified(jSONObject.getBoolean(IS_NAME_MODIFIED));
            }
            if (!jSONObject.isNull(RESULT_CODE) && jSONObject.get(RESULT_CODE) != JSONObject.NULL) {
                int i9 = jSONObject.getInt(RESULT_CODE);
                if (i9 < 30000000) {
                    i9 += 30000000;
                }
                accountResult.setResultCode(i9);
            }
            if (!jSONObject.isNull(RESULT_MSG) && jSONObject.get(RESULT_MSG) != JSONObject.NULL) {
                accountResult.setResultMsg(jSONObject.getString(RESULT_MSG));
            }
            if (!jSONObject.isNull(CONST_AVATAR) && jSONObject.get(CONST_AVATAR) != JSONObject.NULL) {
                accountResult.setAvatar(jSONObject.getString(CONST_AVATAR));
            }
        } catch (JSONException e3) {
            UCLogUtil.e(TAG, e3.toString());
        }
        return accountResult;
    }

    public static String toJson(AccountResult accountResult) {
        if (accountResult == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(ACCOUNT_NAME, accountResult.getAccountName());
            jSONObject.put(OLD_USER_NAME, accountResult.getOldUserName());
            jSONObject.put(IS_NEED_BIND, accountResult.isNeedBind());
            jSONObject.put(CAN_JUMP_TO_BIND, accountResult.isCanJump2Bind());
            jSONObject.put(IS_NAME_MODIFIED, accountResult.isNameModified());
            jSONObject.put(RESULT_CODE, accountResult.getResultCode());
            jSONObject.put(RESULT_MSG, accountResult.getResultMsg());
            jSONObject.put(CONST_AVATAR, accountResult.getAvatar());
            return jSONObject.toString();
        } catch (JSONException e3) {
            UCLogUtil.e(e3.getMessage());
            return null;
        }
    }

    public String getAccountName() {
        return this.accountName;
    }

    public String getAvatar() {
        return this.avatar;
    }

    public String getOldUserName() {
        return this.oldUserName;
    }

    public int getResultCode() {
        return this.resultCode;
    }

    public String getResultMsg() {
        return this.resultMsg;
    }

    public boolean isCanJump2Bind() {
        return this.canJump2Bind;
    }

    public boolean isNameModified() {
        return this.isNameModified;
    }

    public boolean isNeedBind() {
        return this.isNeedBind;
    }

    public void setAccountName(String str) {
        this.accountName = str;
    }

    public void setAvatar(String str) {
        this.avatar = str;
    }

    public void setCanJump2Bind(boolean z10) {
        this.canJump2Bind = z10;
    }

    public void setNameModified(boolean z10) {
        this.isNameModified = z10;
    }

    public void setNeedBind(boolean z10) {
        this.isNeedBind = z10;
    }

    public void setOldUserName(String str) {
        this.oldUserName = str;
    }

    public void setResultCode(int i9) {
        this.resultCode = i9;
    }

    public void setResultMsg(String str) {
        this.resultMsg = str;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("AccountResult{accountName='");
        sb2.append(this.accountName);
        sb2.append("', oldUserName='");
        sb2.append(this.oldUserName);
        sb2.append("', avatar='");
        sb2.append(this.avatar);
        sb2.append("', isNeedBind=");
        sb2.append(this.isNeedBind);
        sb2.append(", canJump2Bind=");
        sb2.append(this.canJump2Bind);
        sb2.append(", isNameModified=");
        sb2.append(this.isNameModified);
        sb2.append(", resultCode=");
        sb2.append(this.resultCode);
        sb2.append(", resultMsg='");
        return androidx.view.e.p(sb2, this.resultMsg, "'}");
    }

    public AccountResult(int i9, String str, String str2, String str3, String str4, boolean z10, boolean z11, boolean z12) {
        this.resultCode = i9;
        this.resultMsg = str;
        this.accountName = str2;
        this.oldUserName = str3;
        this.avatar = str4;
        this.isNameModified = z12;
        this.isNeedBind = z10;
        this.canJump2Bind = z11;
    }
}
