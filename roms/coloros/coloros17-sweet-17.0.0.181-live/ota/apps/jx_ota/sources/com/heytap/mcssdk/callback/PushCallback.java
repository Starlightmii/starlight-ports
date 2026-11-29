package com.heytap.mcssdk.callback;

import com.heytap.mcssdk.mode.SubscribeResult;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface PushCallback {
    void onGetAliases(int i9, List<SubscribeResult> list);

    void onGetNotificationStatus(int i9, int i10);

    void onGetPushStatus(int i9, int i10);

    void onGetTags(int i9, List<SubscribeResult> list);

    void onGetUserAccounts(int i9, List<SubscribeResult> list);

    void onRegister(int i9, String str);

    void onSetAliases(int i9, List<SubscribeResult> list);

    void onSetPushTime(int i9, String str);

    void onSetTags(int i9, List<SubscribeResult> list);

    void onSetUserAccounts(int i9, List<SubscribeResult> list);

    void onUnRegister(int i9);

    void onUnsetAliases(int i9, List<SubscribeResult> list);

    void onUnsetTags(int i9, List<SubscribeResult> list);

    void onUnsetUserAccounts(int i9, List<SubscribeResult> list);
}
