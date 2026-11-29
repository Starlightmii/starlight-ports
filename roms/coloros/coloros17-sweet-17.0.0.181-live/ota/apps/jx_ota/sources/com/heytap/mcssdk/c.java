package com.heytap.mcssdk;

import android.content.Context;
import com.heytap.mcssdk.callback.PushCallback;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
interface c {
    @Deprecated
    void clearNotificationType(JSONObject jSONObject);

    void clearNotifications(JSONObject jSONObject);

    void getAliases(JSONObject jSONObject);

    void getNotificationStatus(JSONObject jSONObject);

    void getRegister(JSONObject jSONObject);

    void getTags(JSONObject jSONObject);

    void getUserAccounts(JSONObject jSONObject);

    void openNotificationSettings(JSONObject jSONObject);

    void pausePush(JSONObject jSONObject);

    void register(Context context, String str, String str2, JSONObject jSONObject, PushCallback pushCallback);

    void resumePush(JSONObject jSONObject);

    void setAliases(List<String> list, JSONObject jSONObject);

    @Deprecated
    void setNotificationType(int i9, JSONObject jSONObject);

    void setPushTime(List<Integer> list, int i9, int i10, int i11, int i12, JSONObject jSONObject);

    void setTags(List<String> list, JSONObject jSONObject);

    @Deprecated
    void setUserAccount(String str, JSONObject jSONObject);

    @Deprecated
    void setUserAccounts(List<String> list, JSONObject jSONObject);

    void unRegister(JSONObject jSONObject);

    void unsetAlias(String str, JSONObject jSONObject);

    @Deprecated
    void unsetAliases(List<String> list, JSONObject jSONObject);

    void unsetTags(List<String> list, JSONObject jSONObject);

    @Deprecated
    void unsetUserAccounts(List<String> list, JSONObject jSONObject);
}
