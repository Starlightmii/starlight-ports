package com.heytap.mcssdk;

import android.app.Activity;
import android.content.Context;
import d7.d;
import d7.e;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
interface b {
    void cancelNotification(JSONObject jSONObject);

    void clearNotificationAdvanceCallback();

    @Deprecated
    void clearNotificationType();

    @Deprecated
    void clearNotificationType(JSONObject jSONObject);

    void clearNotifications();

    void clearNotifications(JSONObject jSONObject);

    void disableAppNotificationSwitch(e eVar);

    void enableAppNotificationSwitch(e eVar);

    void getAppNotificationSwitch(d7.c cVar);

    void getNotificationStatus();

    void getNotificationStatus(JSONObject jSONObject);

    void getRegister();

    void getRegister(JSONObject jSONObject);

    String getRegisterID();

    void openNotificationSettings();

    void openNotificationSettings(JSONObject jSONObject);

    void pausePush();

    void pausePush(JSONObject jSONObject);

    void register(Context context, String str, String str2, d7.a aVar);

    void register(Context context, String str, String str2, JSONObject jSONObject, d7.a aVar);

    void requestNotificationAdvance(Activity activity, d dVar, int i7);

    void requestNotificationPermission();

    void resumePush();

    void resumePush(JSONObject jSONObject);

    @Deprecated
    void setNotificationType(int i7);

    @Deprecated
    void setNotificationType(int i7, JSONObject jSONObject);

    void setPushTime(List<Integer> list, int i7, int i10, int i11, int i12);

    void setPushTime(List<Integer> list, int i7, int i10, int i11, int i12, JSONObject jSONObject);

    void setRegisterID(String str);

    void unRegister();

    void unRegister(JSONObject jSONObject);
}
