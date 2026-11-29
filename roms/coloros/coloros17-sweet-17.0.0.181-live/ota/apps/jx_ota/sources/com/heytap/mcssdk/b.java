package com.heytap.mcssdk;

import android.content.Context;
import com.heytap.mcssdk.callback.PushCallback;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
interface b extends c {
    @Deprecated
    void clearNotificationType();

    void clearNotifications();

    void getAliases();

    void getNotificationStatus();

    void getRegister();

    String getRegisterID();

    void getTags();

    @Deprecated
    void getUserAccounts();

    void openNotificationSettings();

    void pausePush();

    void register(Context context, String str, String str2, PushCallback pushCallback);

    void requestNotificationPermission();

    void resumePush();

    void setAliases(List<String> list);

    @Deprecated
    void setNotificationType(int i9);

    void setPushTime(List<Integer> list, int i9, int i10, int i11, int i12);

    void setRegisterID(String str);

    void setTags(List<String> list);

    @Deprecated
    void setUserAccount(String str);

    @Deprecated
    void setUserAccounts(List<String> list);

    void unRegister();

    void unsetAlias(String str);

    @Deprecated
    void unsetAliases(List<String> list);

    void unsetTags(List<String> list);

    @Deprecated
    void unsetUserAccounts(List<String> list);
}
