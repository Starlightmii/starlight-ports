package com.opos.process.bridge.dispatch;

import android.app.Activity;
import androidx.view.e;
import com.opos.process.bridge.provider.BundleUtil;
import com.opos.process.bridge.provider.ProcessBridgeLog;
import com.opos.process.bridge.provider.ThreadLocalUtil;
import he.b;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseActivityDispatcher implements IActivityDispatcher {
    private static final String TAG = "BaseActivityDispatcher";

    @Override // com.opos.process.bridge.dispatch.IActivityDispatcher
    public void dispatch(Activity activity) {
        ProcessBridgeLog.d(TAG, "dispatch this");
        if (activity.getIntent() == null || activity.getIntent().getExtras() == null) {
            activity.finish();
            return;
        }
        activity.getIntent().getExtras().getBundle("extras");
        HashMap map = new HashMap();
        String strDecodeParamsGetTargetClass = BundleUtil.decodeParamsGetTargetClass(activity.getIntent().getExtras());
        activity.getCallingPackage();
        b bVar = b.f9711g;
        bVar.getClass();
        ProcessBridgeLog.d("ProcessBridgeServer", "getServerInterceptors:");
        Iterator it = bVar.f9713b.iterator();
        if (it.hasNext()) {
            throw e.e(it);
        }
        int iDecodeParamsGetMethodId = BundleUtil.decodeParamsGetMethodId(activity.getIntent().getExtras());
        ProcessBridgeLog.d(TAG, "targetClass:" + strDecodeParamsGetTargetClass + ", methodId:" + iDecodeParamsGetMethodId);
        activity.getCallingPackage();
        ProcessBridgeLog.d("ProcessBridgeServer", "getServerMethodInterceptors:");
        Iterator it2 = bVar.c.iterator();
        if (it2.hasNext()) {
            throw e.e(it2);
        }
        try {
            Object[] objArrDecodeParamsGetArgs = BundleUtil.decodeParamsGetArgs(activity.getIntent().getExtras());
            ThreadLocalUtil.put(map);
            ProcessBridgeLog.d(TAG, "dispatch ");
            dispatch(activity, strDecodeParamsGetTargetClass, iDecodeParamsGetMethodId, objArrDecodeParamsGetArgs);
            ThreadLocalUtil.remove((Set<String>) map.keySet());
        } catch (Exception e3) {
            b.f9711g.a(101008, activity.getClass().getName(), activity.getCallingPackage(), e3.getMessage());
        }
    }

    public abstract void dispatch(Activity activity, String str, int i9, Object[] objArr);
}
