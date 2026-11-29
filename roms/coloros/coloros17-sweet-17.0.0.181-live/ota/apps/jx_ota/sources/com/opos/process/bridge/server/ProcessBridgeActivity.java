package com.opos.process.bridge.server;

import android.app.Activity;
import android.os.Bundle;
import android.util.LruCache;
import com.opos.process.bridge.dispatch.IActivityDispatcher;
import com.opos.process.bridge.provider.BundleUtil;
import com.opos.process.bridge.provider.ProcessBridgeLog;
import he.b;

/* JADX INFO: loaded from: classes2.dex */
public class ProcessBridgeActivity extends Activity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LruCache f8400a = new LruCache(1000);

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getIntent() == null || getIntent().getExtras() == null) {
            finish();
            return;
        }
        String strDecodeParamsGetTargetClass = BundleUtil.decodeParamsGetTargetClass(getIntent().getExtras());
        LruCache lruCache = f8400a;
        IActivityDispatcher iActivityDispatcher = (IActivityDispatcher) lruCache.get(strDecodeParamsGetTargetClass);
        if (iActivityDispatcher != null) {
            iActivityDispatcher.dispatch(this);
            return;
        }
        String str = "com.opos.process.bridge.dispatch." + strDecodeParamsGetTargetClass.substring(strDecodeParamsGetTargetClass.lastIndexOf(".") + 1) + "$Dispatcher";
        try {
            Class<?> cls = Class.forName(str);
            if (IActivityDispatcher.class.isAssignableFrom(cls)) {
                IActivityDispatcher iActivityDispatcher2 = (IActivityDispatcher) cls.newInstance();
                lruCache.put(strDecodeParamsGetTargetClass, iActivityDispatcher2);
                iActivityDispatcher2.dispatch(this);
            }
        } catch (ClassNotFoundException e3) {
            ProcessBridgeLog.e("ProcessBridgeActivity", "dispatcher:" + str, e3);
            b.f9711g.a(102001, getClass().getName(), getCallingPackage(), e3.getMessage());
        } catch (Exception e10) {
            ProcessBridgeLog.e("ProcessBridgeActivity", "dispatcher:" + str, e10);
            b.f9711g.a(101008, getClass().getName(), getCallingPackage(), e10.getMessage());
        }
    }
}
