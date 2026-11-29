package com.platform.usercenter.account.ams.broadcast;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import androidx.appcompat.app.n;
import com.accountservice.g;
import com.platform.usercenter.account.ams.ILogoutCallback;
import com.platform.usercenter.common.constants.AcConstants;
import com.platform.usercenter.common.util.AcLogUtil;
import com.platform.usercenter.common.util.AcRequestHelper;
import com.platform.usercenter.common.util.AcThreadPoolUtils;
import com.platform.usercenter.tools.algorithm.XORUtils;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
public final class AcIDAccountOperateReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static ArrayList<ILogoutCallback> f8424a = new ArrayList<>();

    public static final void b(Context context) {
        j.g(context, "$context");
        AcRequestHelper.a(context);
    }

    public final void a(Context context) {
        AcLogUtil.i("AcAccountOperateReceiver", "receive logout and verify clear data");
        AcThreadPoolUtils.INSTANCE.runOnIoThread(new n(context, 7));
        AcLogUtil.i("AcAccountOperateReceiver", "callback to biz. size: " + f8424a.size());
        Iterator<ILogoutCallback> it = f8424a.iterator();
        while (it.hasNext()) {
            it.next().onLogout();
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        j.g(context, "context");
        j.d(intent);
        String action = intent.getAction();
        StringBuilder sbA = g.a("onReceive action = ");
        sbA.append(XORUtils.encrypt(action, 8));
        sbA.append(",RECEIVER PKG = ");
        sbA.append(context.getPackageName());
        AcLogUtil.i("AcAccountOperateReceiver", sbA.toString());
        if (TextUtils.isEmpty(action)) {
            return;
        }
        if (j.b(AcConstants.getProviderUsercenterAccountLogoutXor8(), action) || j.b(AcConstants.ACTION_USERCENTER_ACCOUNT_LOGOUT, action)) {
            a(context);
        }
    }
}
