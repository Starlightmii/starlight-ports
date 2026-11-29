package com.oplus.systemui.plugins.r8;

import android.content.ContentProviderClient;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.text.TextUtils;
import com.oplus.drs.statistics.comm.sender.SendResult$Code;
import java.util.UUID;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class Ti implements InterfaceC0647w9 {
    public static volatile Ti b;
    public final Context a;

    public Ti(Context context, int i) {
        switch (i) {
            case 1:
                this.a = context.getApplicationContext();
                break;
            default:
                Context applicationContext = context.getApplicationContext();
                this.a = applicationContext != null ? applicationContext : context;
                break;
        }
    }

    public static Ti d(Context context) {
        Ti ti;
        Ti ti2 = b;
        if (ti2 != null) {
            return ti2;
        }
        synchronized (Ti.class) {
            try {
                ti = b;
                if (ti == null) {
                    ti = new Ti(context, 0);
                    b = ti;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return ti;
    }

    public static boolean i(Throwable th) {
        for (int i = 0; th != null && i < 5; i++) {
            if (th instanceof DeadObjectException) {
                return true;
            }
            String name = th.getClass().getName();
            if (name.contains("DeadObject") || name.contains("DeadSystem")) {
                return true;
            }
            th = th.getCause();
        }
        return false;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0647w9
    public void a(AbstractC0423o8 abstractC0423o8) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new ThreadFactoryC0088c7("EmojiCompatInitializer", 0));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new com.oplus.systemui.livealert.classic.origin.d(this, abstractC0423o8, threadPoolExecutor, 7));
    }

    public Bundle b(String str, String str2, Bundle bundle) {
        Context context = this.a;
        ContentProviderClient contentProviderClientD = R7.h(context).d();
        if (contentProviderClientD == null) {
            AbstractC0594uc.K("DRS_SDK_COMM_ProviderIpcClient", "call: acquire client null, method=".concat(str));
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            Bundle bundleCall = contentProviderClientD.call(str, str2, bundle);
            StringBuilder sb = new StringBuilder("call ok: method=");
            sb.append(str);
            sb.append(", hasResult=");
            sb.append(bundleCall != null);
            sb.append(", costMs=");
            sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
            AbstractC0594uc.f("DRS_SDK_COMM_ProviderIpcClient", sb.toString());
            return bundleCall;
        } catch (Throwable th) {
            if (i(th)) {
                R7.h(context).c();
            }
            StringBuilder sbO = com.heytap.log.a.o("call ", str, " failed, costMs=");
            sbO.append(System.currentTimeMillis() - jCurrentTimeMillis);
            AbstractC0594uc.h("DRS_SDK_COMM_ProviderIpcClient", sbO.toString());
            return null;
        }
    }

    public String c(String str, int i, int i2, String str2, boolean z, String str3, String str4) {
        Bundle bundle = new Bundle();
        bundle.putString("appId", str);
        bundle.putInt("eventVersion", i);
        bundle.putInt("sampleVersion", i2);
        if (str2 != null) {
            bundle.putString("duid", str2);
        }
        bundle.putBoolean("forceFull", z);
        if (str3 != null && !str3.isEmpty()) {
            bundle.putString("filterDigest", str3);
        }
        if (str4 != null && !str4.isEmpty()) {
            bundle.putString("rtDigest", str4);
        }
        StringBuilder sbL = com.heytap.log.a.l(i, "getEventRulesSync: appId=", str, ", evVer=", ", sampleVer=");
        sbL.append(i2);
        sbL.append(", forceFull=");
        sbL.append(z);
        sbL.append(", hasDigest=");
        sbL.append((str3 == null || str4 == null) ? false : true);
        AbstractC0594uc.f("DRS_SDK_COMM_ProviderIpcClient", sbL.toString());
        Bundle bundleB = b("getEventRules", str, bundle);
        if (bundleB == null) {
            AbstractC0594uc.K("DRS_SDK_COMM_ProviderIpcClient", "getEventRulesSync: null response, appId=" + str);
            return null;
        }
        String string = bundleB.getString("response");
        StringBuilder sbO = com.heytap.log.a.o("getEventRulesSync: appId=", str, ", rulesLen=");
        sbO.append(string != null ? string.length() : -1);
        AbstractC0594uc.m("DRS_SDK_COMM_ProviderIpcClient", sbO.toString());
        return string;
    }

    public Long e() {
        Bundle bundleB = b("getServerTime", null, null);
        if (bundleB == null) {
            AbstractC0594uc.K("DRS_SDK_COMM_ProviderIpcClient", "getServerTimeSync: null response");
            return null;
        }
        String string = bundleB.getString("response");
        if (string == null || string.isEmpty()) {
            AbstractC0594uc.K("DRS_SDK_COMM_ProviderIpcClient", "getServerTimeSync: empty response");
            return null;
        }
        try {
            long j = Long.parseLong(string.trim());
            if (j <= 0) {
                return null;
            }
            return Long.valueOf(j);
        } catch (Throwable unused) {
            AbstractC0594uc.K("DRS_SDK_COMM_ProviderIpcClient", "getServerTimeSync: parse failed, value=".concat(string));
            return null;
        }
    }

    public Boolean f(String str) {
        AbstractC0594uc.f("DRS_SDK_COMM_ProviderIpcClient", "getSwitchConfigDcsSync: pkg=" + str);
        Bundle bundleB = b("getSwitchConfigDcs", str, null);
        if (bundleB == null) {
            AbstractC0594uc.K("DRS_SDK_COMM_ProviderIpcClient", "getSwitchConfigDcsSync: null response, pkg=" + str);
            return null;
        }
        String string = bundleB.getString("response");
        if (string == null || string.isEmpty()) {
            AbstractC0594uc.K("DRS_SDK_COMM_ProviderIpcClient", "getSwitchConfigDcsSync: empty response string, pkg=" + str);
            return null;
        }
        boolean z = Boolean.parseBoolean(string.trim());
        AbstractC0594uc.m("DRS_SDK_COMM_ProviderIpcClient", "getSwitchConfigDcsSync: pkg=" + str + ", useDrs=" + z);
        return Boolean.valueOf(z);
    }

    public Boolean g(String str) {
        AbstractC0594uc.f("DRS_SDK_COMM_ProviderIpcClient", "getSwitchConfigSync: pkg=" + str);
        Bundle bundleB = b("getSwitchConfig", str, null);
        if (bundleB == null) {
            AbstractC0594uc.K("DRS_SDK_COMM_ProviderIpcClient", "getSwitchConfigSync: null response, pkg=" + str);
            return null;
        }
        String string = bundleB.getString("response");
        if (string == null || string.isEmpty()) {
            AbstractC0594uc.K("DRS_SDK_COMM_ProviderIpcClient", "getSwitchConfigSync: empty response string, pkg=" + str);
            return null;
        }
        boolean z = Boolean.parseBoolean(string.trim());
        AbstractC0594uc.m("DRS_SDK_COMM_ProviderIpcClient", "getSwitchConfigSync: pkg=" + str + ", useDrs=" + z);
        return Boolean.valueOf(z);
    }

    public C0667x1 h(byte[] bArr, String str) {
        C0667x1 c0667x1;
        if (bArr.length == 0) {
            AbstractC0594uc.K("DRS_SDK_COMM_ProviderIpcClient", "doInsert: empty body, path=track");
            return new C0667x1(21, SendResult$Code.e, "empty_body");
        }
        Context context = this.a;
        ContentProviderClient contentProviderClientD = R7.h(context).d();
        SendResult$Code sendResult$Code = SendResult$Code.d;
        if (contentProviderClientD == null) {
            AbstractC0594uc.h("DRS_SDK_COMM_ProviderIpcClient", "doInsert: acquire client null, path=track, bodyLen=" + bArr.length);
            return new C0667x1(21, sendResult$Code, "acquire_client_null");
        }
        Uri uri = Uri.parse("content://com.oplus.framework.network.drs.sdk.track/track");
        ContentValues contentValues = new ContentValues(2);
        contentValues.put("body", bArr);
        if (TextUtils.isEmpty(str)) {
            str = UUID.randomUUID().toString();
        }
        contentValues.put("requestId", str);
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            Uri uriInsert = contentProviderClientD.insert(uri, contentValues);
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            if (uriInsert == null) {
                AbstractC0594uc.h("DRS_SDK_COMM_ProviderIpcClient", "doInsert: insert returned null, path=track, bodyLen=" + bArr.length + ", costMs=" + jCurrentTimeMillis2);
                return new C0667x1(21, sendResult$Code, "insert_returned_null");
            }
            AbstractC0594uc.f("DRS_SDK_COMM_ProviderIpcClient", "doInsert ok: path=track, bodyLen=" + bArr.length + ", reqId=" + str + ", costMs=" + jCurrentTimeMillis2);
            return new C0667x1(21, SendResult$Code.b, (Object) null);
        } catch (IllegalStateException e) {
            String message = e.getMessage();
            if (message != null && (message.startsWith("DRS:BUSY:") || message.startsWith("DRS:QUOTA:"))) {
                StringBuilder sbO = com.heytap.log.a.o("flow controlled, path=track, msg=", message, ", costMs=");
                sbO.append(System.currentTimeMillis() - jCurrentTimeMillis);
                AbstractC0594uc.K("DRS_SDK_COMM_ProviderIpcClient", sbO.toString());
                return new C0667x1(21, SendResult$Code.c, message);
            }
            StringBuilder sbO2 = com.heytap.log.a.o("insert ISE, path=track, msg=", message, ": ");
            sbO2.append(e.getMessage());
            AbstractC0594uc.h("DRS_SDK_COMM_ProviderIpcClient", sbO2.toString());
            c0667x1 = new C0667x1(21, sendResult$Code, "ise: " + message);
            return c0667x1;
        } catch (Throwable th) {
            if (i(th)) {
                AbstractC0594uc.h("DRS_SDK_COMM_ProviderIpcClient", "DeadObjectException, evict & failover, path=track, costMs=" + (System.currentTimeMillis() - jCurrentTimeMillis));
                R7.h(context).c();
                return new C0667x1(21, sendResult$Code, "dead_object");
            }
            AbstractC0594uc.h("DRS_SDK_COMM_ProviderIpcClient", "insert exception, path=track, costMs=" + (System.currentTimeMillis() - jCurrentTimeMillis));
            c0667x1 = new C0667x1(21, sendResult$Code, "insert_exception: ".concat(th.getClass().getSimpleName()));
            return c0667x1;
        }
    }

    public void j(byte[] bArr) {
        if (bArr.length == 0) {
            return;
        }
        Context context = this.a;
        ContentProviderClient contentProviderClientD = R7.h(context).d();
        if (contentProviderClientD == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putByteArray("body", bArr);
        try {
            Bundle bundleCall = contentProviderClientD.call("reportException", null, bundle);
            if (bundleCall == null) {
                AbstractC0594uc.K("DRS_SDK_COMM_ProviderIpcClient", "reportException: provider returned null, fallback to legacy");
            } else {
                bundleCall.getBoolean("success", false);
            }
        } catch (Throwable th) {
            if (i(th)) {
                R7.h(context).c();
            }
            AbstractC0594uc.h("DRS_SDK_COMM_ProviderIpcClient", "reportException failed: " + th.getMessage());
        }
    }
}
