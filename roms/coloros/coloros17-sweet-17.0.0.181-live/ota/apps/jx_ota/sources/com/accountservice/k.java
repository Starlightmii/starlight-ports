package com.accountservice;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.os.IBinder;
import com.platform.usercenter.account.ams.apis.AcCallback;
import com.platform.usercenter.account.ams.apis.AcInnerCallbackWrapper;
import com.platform.usercenter.account.ams.apis.beans.AcApiResponse;
import com.platform.usercenter.account.ams.ipc.IAmsBinder;
import com.platform.usercenter.account.ams.ipc.RequestConstant;
import com.platform.usercenter.account.ams.ipc.ResponseEnum;
import com.platform.usercenter.account.ams.trace.AcChainManager;
import com.platform.usercenter.account.ams.trace.AcTraceConstant;
import com.platform.usercenter.common.util.AcLogUtil;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static IAmsBinder f3003b;
    public static Boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static String f3004e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static IBinder.DeathRecipient f3005f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f3002a = new k();
    public static final ArrayList<AcInnerCallbackWrapper> c = new ArrayList<>();

    public static final void b(Context context) {
        kotlin.jvm.internal.j.g(context, "$context");
        StringBuilder sb2 = new StringBuilder("Binder is dead! callback size: ");
        ArrayList<AcInnerCallbackWrapper> arrayList = c;
        sb2.append(arrayList.size());
        AcLogUtil.e("BinderProvider", sb2.toString());
        f3002a.a();
        long jCurrentTimeMillis = System.currentTimeMillis();
        for (AcInnerCallbackWrapper acInnerCallbackWrapper : arrayList) {
            AcChainManager.addChainNode(acInnerCallbackWrapper.getTraceId(), context, new LinkedHashMap(), jCurrentTimeMillis, System.currentTimeMillis(), AcTraceConstant.METHOD_ID_BINDER_DEPTH, null, null, null, (512 & 512) != 0 ? null : null);
            AcCallback<Object> callback = acInnerCallbackWrapper.getCallback();
            ResponseEnum responseEnum = ResponseEnum.REMOTE_SERVICE_DEAD;
            callback.call(new AcApiResponse(responseEnum.getCode(), responseEnum.getRemark(), null, 4, null));
        }
        c.clear();
    }

    public static final String c(Context context) {
        kotlin.jvm.internal.j.g(context, "context");
        if (f3002a.d(context)) {
            return f3004e;
        }
        return null;
    }

    public final IBinder.DeathRecipient a(Context context) {
        if (f3005f == null) {
            f3005f = new com.heytap.mspsdk.core.b(context, 2);
        }
        IBinder.DeathRecipient deathRecipient = f3005f;
        kotlin.jvm.internal.j.e(deathRecipient, "null cannot be cast to non-null type android.os.IBinder.DeathRecipient");
        return deathRecipient;
    }

    public final boolean d(Context context) {
        kotlin.jvm.internal.j.g(context, "context");
        Boolean bool = d;
        if (bool != null) {
            return bool.booleanValue();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider(RequestConstant.BINDER_PROVIDER_AUTHORITY, PackageManager.ComponentInfoFlags.of(0L));
        f3004e = providerInfoResolveContentProvider != null ? providerInfoResolveContentProvider.packageName : null;
        boolean z10 = providerInfoResolveContentProvider != null;
        AcLogUtil.i("BinderProvider", "isProviderExist " + z10 + ", cost: " + (System.currentTimeMillis() - jCurrentTimeMillis) + ", pkg: " + f3004e);
        d = Boolean.valueOf(z10);
        return z10;
    }

    public final void a(AcInnerCallbackWrapper callback) {
        kotlin.jvm.internal.j.g(callback, "callback");
        AcLogUtil.i("BinderProvider", "unregister callback : " + callback);
        c.remove(callback);
    }

    public final void a() {
        f3003b = null;
        d = null;
        f3004e = null;
    }
}
