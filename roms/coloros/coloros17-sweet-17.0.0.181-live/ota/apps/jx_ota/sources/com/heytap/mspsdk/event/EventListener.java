package com.heytap.mspsdk.event;

/* JADX INFO: loaded from: classes.dex */
public interface EventListener {
    void onAssembleTargetBundleEnd();

    void onAssembleTargetBundleStart();

    void onCallEnd();

    void onCallException();

    void onCallInvoke();

    void onCallInvokeEnd();

    default void onCallStart() {
    }

    void onCheckCoreBinderEnd();

    void onCheckCoreBinderStart();

    void onCheckMspVersionEnd();

    void onCheckMspVersionStart();

    void onCheckTargetCpEnd();

    void onCheckTargetCpStart();

    void onCoreActivityResult();

    void onCoreActivityStart();

    void onRelativeConnectDetectEnd();

    void onRelativeConnectDetectStart();
}
