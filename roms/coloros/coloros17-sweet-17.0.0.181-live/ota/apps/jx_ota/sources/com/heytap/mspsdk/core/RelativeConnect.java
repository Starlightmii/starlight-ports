package com.heytap.mspsdk.core;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.IBinder;
import android.os.RemoteException;
import com.heytap.msp.IMspCoreBinder;
import com.heytap.mspsdk.log.MspLog;
import com.heytap.mspsdk.proxy.InvokeRequest;
import com.heytap.mspsdk.util.ContentProviderHelper;

/* JADX INFO: loaded from: classes.dex */
public class RelativeConnect {
    private static final String TAG = "RelativeConnect";
    private static volatile boolean hasCheckedRelativeConnectivity;
    private static volatile boolean isRelativeConnectable;
    private static volatile boolean needRestWhenCoreDead;

    public static synchronized void checkMspRelativeConnectivity(MspCoreState mspCoreState, InvokeRequest invokeRequest) {
        if (invokeRequest == null) {
            return;
        }
        invokeRequest.putTimeRecorder("checkRStart");
        if (isRelativeConnectable) {
            return;
        }
        if (hasCheckedRelativeConnectivity) {
            return;
        }
        invokeRequest.putTimeRecorder("realCheckStart");
        realCheck(mspCoreState, invokeRequest);
        invokeRequest.putTimeRecorder("realCheckEnd");
        hasCheckedRelativeConnectivity = true;
    }

    public static boolean hasCheck() {
        return hasCheckedRelativeConnectivity;
    }

    public static boolean isRelativeConnectable() {
        return isRelativeConnectable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$realCheck$0() {
        MspLog.iIgnore(TAG, "msp is exit");
        isRelativeConnectable = false;
        hasCheckedRelativeConnectivity = false;
    }

    public static void onCoreBinderDied() {
        if (needRestWhenCoreDead) {
            reset();
        }
    }

    private static void realCheck(MspCoreState mspCoreState, InvokeRequest invokeRequest) {
        Context context = SdkRunTime.getInstance().getContext();
        if (mspCoreState.enableRelativeCheck(context)) {
            if (SdkRunTime.getInstance().isCoreBinderExist()) {
                needRestWhenCoreDead = true;
            }
            Cursor cursorUnstableQuery = null;
            try {
                invokeRequest.putTimeRecorder("checkProviderStart");
                cursorUnstableQuery = ContentProviderHelper.unstableQuery(context, Uri.parse("content://com.heytap.msp.v2.dectect.provider"));
                if (cursorUnstableQuery != null) {
                    MspLog.iIgnore(TAG, "relative connect check success");
                    IBinder binder = cursorUnstableQuery.getExtras().getBinder("msp-core");
                    if (binder != null) {
                        isRelativeConnectable = true;
                        try {
                            IMspCoreBinder.Stub.asInterface(binder).asBinder().linkToDeath(new a(), 0);
                        } catch (RemoteException e3) {
                            e3.printStackTrace();
                            isRelativeConnectable = false;
                        }
                    }
                }
                invokeRequest.putTimeRecorder("checkProviderEnd");
            } catch (Exception e10) {
                isRelativeConnectable = false;
                e10.printStackTrace();
                MspLog.iIgnore(TAG, "relative connect check failed");
            } finally {
                if (cursorUnstableQuery != null) {
                    try {
                        cursorUnstableQuery.close();
                    } catch (Exception unused) {
                    }
                }
            }
        }
    }

    public static void reset() {
        hasCheckedRelativeConnectivity = false;
        isRelativeConnectable = false;
        needRestWhenCoreDead = false;
    }
}
