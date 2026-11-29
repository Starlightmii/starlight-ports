package ta;

import a8.e;
import android.content.ContentProviderClient;
import android.content.ContentValues;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.net.Uri;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.text.TextUtils;
import androidx.appcompat.R$attr;
import androidx.appcompat.R$bool;
import androidx.appcompat.R$dimen;
import androidx.appcompat.R$styleable;
import com.heytap.msp.okipc.Constants;
import com.heytap.msp.v2.result.BaseAppError;
import com.oplus.drs.core.provider.DrsTrackProvider;
import com.oplus.drs.rom.sdk.comm.sender.SendResult$Code;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile c f13184b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f13185a;

    public static c c(Context context) {
        c cVar = new c();
        cVar.f13185a = context;
        return cVar;
    }

    public static c e(Context context) {
        c cVar = f13184b;
        if (cVar == null) {
            synchronized (c.class) {
                try {
                    cVar = f13184b;
                    if (cVar == null) {
                        cVar = new c();
                        cVar.f13185a = e.u(context);
                        f13184b = cVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return cVar;
    }

    public static boolean i(Throwable th) {
        for (int i9 = 0; th != null && i9 < 5; i9++) {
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

    public Bundle a(String str, String str2, Bundle bundle) {
        Context context = this.f13185a;
        ContentProviderClient contentProviderClientC = b.d(context).c();
        if (contentProviderClientC == null) {
            com.oplus.drs.rom.sdk.comm.log.c.g("DRS_SDK_COMM_ProviderIpcClient", "call: acquire client null, method=%s", null, str);
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            Bundle bundleCall = contentProviderClientC.call(str, str2, bundle);
            com.oplus.drs.rom.sdk.comm.log.c.b("DRS_SDK_COMM_ProviderIpcClient", "call ok: method=%s, hasResult=%s, costMs=%s", str, Boolean.valueOf(bundleCall != null), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            return bundleCall;
        } catch (Throwable th) {
            if (i(th)) {
                b.d(context).b();
            }
            com.oplus.drs.rom.sdk.comm.log.c.c("DRS_SDK_COMM_ProviderIpcClient", "call %s failed, costMs=%s", th, str, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            return null;
        }
    }

    public a8.d b(String str, String str2, byte[] bArr) {
        Object obj = null;
        if (bArr.length == 0) {
            com.oplus.drs.rom.sdk.comm.log.c.g("DRS_SDK_COMM_ProviderIpcClient", "doInsert: empty body, path=%s", null, str);
            return new a8.d(20, SendResult$Code.INTERNAL_ERROR, "empty_body");
        }
        Context context = this.f13185a;
        ContentProviderClient contentProviderClientC = b.d(context).c();
        if (contentProviderClientC == null) {
            com.oplus.drs.rom.sdk.comm.log.c.c("DRS_SDK_COMM_ProviderIpcClient", "doInsert: acquire client null, path=%s, bodyLen=%s", null, str, Integer.valueOf(bArr.length));
            return new a8.d(20, SendResult$Code.TRANSPORT_ERROR, "acquire_client_null");
        }
        Uri uri = Uri.parse("content://com.oplus.framework.network.drs.sdk.track/".concat(str));
        ContentValues contentValues = new ContentValues(2);
        contentValues.put(Constants.BODY, bArr);
        if (TextUtils.isEmpty(str2)) {
            str2 = UUID.randomUUID().toString();
        }
        contentValues.put("requestId", str2);
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            Uri uriInsert = contentProviderClientC.insert(uri, contentValues);
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            if (uriInsert != null) {
                com.oplus.drs.rom.sdk.comm.log.c.b("DRS_SDK_COMM_ProviderIpcClient", "doInsert ok: path=%s, bodyLen=%s, reqId=%s, costMs=%s", str, Integer.valueOf(bArr.length), str2, Long.valueOf(jCurrentTimeMillis2));
                return new a8.d(20, SendResult$Code.OK, obj);
            }
            com.oplus.drs.rom.sdk.comm.log.c.c("DRS_SDK_COMM_ProviderIpcClient", "doInsert: insert returned null, path=%s, bodyLen=%s, costMs=%s", null, str, Integer.valueOf(bArr.length), Long.valueOf(jCurrentTimeMillis2));
            return new a8.d(20, SendResult$Code.TRANSPORT_ERROR, "insert_returned_null");
        } catch (IllegalStateException e3) {
            String message = e3.getMessage();
            if (message != null && (message.startsWith("DRS:BUSY:") || message.startsWith("DRS:QUOTA:"))) {
                com.oplus.drs.rom.sdk.comm.log.c.g("DRS_SDK_COMM_ProviderIpcClient", "flow controlled, path=%s, msg=%s, costMs=%s", null, str, message, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                return new a8.d(20, SendResult$Code.FLOW_CONTROLLED, message);
            }
            com.oplus.drs.rom.sdk.comm.log.c.c("DRS_SDK_COMM_ProviderIpcClient", "insert ISE, path=%s, msg=%s", e3, str, message);
            return new a8.d(20, SendResult$Code.TRANSPORT_ERROR, "ise: " + message);
        } catch (Throwable th) {
            if (i(th)) {
                com.oplus.drs.rom.sdk.comm.log.c.c("DRS_SDK_COMM_ProviderIpcClient", "DeadObjectException, evict & failover, path=%s, costMs=%s", th, str, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                b.d(context).b();
                return new a8.d(20, SendResult$Code.TRANSPORT_ERROR, "dead_object");
            }
            com.oplus.drs.rom.sdk.comm.log.c.c("DRS_SDK_COMM_ProviderIpcClient", "insert exception, path=%s, costMs=%s", th, str, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            return new a8.d(20, SendResult$Code.TRANSPORT_ERROR, "insert_exception: ".concat(th.getClass().getSimpleName()));
        }
    }

    public String d(String str, int i9, int i10, String str2, boolean z10) {
        Bundle bundle = new Bundle();
        bundle.putString("appId", str);
        bundle.putInt(DrsTrackProvider.ARG_EVENT_VERSION, i9);
        bundle.putInt(DrsTrackProvider.ARG_SAMPLE_VERSION, i10);
        if (str2 != null) {
            bundle.putString("duid", str2);
        }
        bundle.putBoolean(DrsTrackProvider.ARG_FORCE_FULL, z10);
        com.oplus.drs.rom.sdk.comm.log.c.b("DRS_SDK_COMM_ProviderIpcClient", "getEventRulesSync: appId=%s, evVer=%s, sampleVer=%s, forceFull=%s", str, Integer.valueOf(i9), Integer.valueOf(i10), Boolean.valueOf(z10));
        Bundle bundleA = a(DrsTrackProvider.METHOD_GET_EVENT_RULES, str, bundle);
        if (bundleA == null) {
            com.oplus.drs.rom.sdk.comm.log.c.g("DRS_SDK_COMM_ProviderIpcClient", "getEventRulesSync: null response, appId=%s", null, str);
            return null;
        }
        String string = bundleA.getString(DrsTrackProvider.BUNDLE_KEY_RESPONSE);
        com.oplus.drs.rom.sdk.comm.log.c.e("DRS_SDK_COMM_ProviderIpcClient", "getEventRulesSync: appId=%s, rulesLen=%s", str, Integer.valueOf(string != null ? string.length() : -1));
        return string;
    }

    public int f() {
        Configuration configuration = this.f13185a.getResources().getConfiguration();
        int i9 = configuration.screenWidthDp;
        int i10 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp > 600 || i9 > 600) {
            return 5;
        }
        if (i9 > 960 && i10 > 720) {
            return 5;
        }
        if (i9 > 720 && i10 > 960) {
            return 5;
        }
        if (i9 >= 500) {
            return 4;
        }
        if (i9 > 640 && i10 > 480) {
            return 4;
        }
        if (i9 <= 480 || i10 <= 640) {
            return i9 >= 360 ? 3 : 2;
        }
        return 4;
    }

    public Boolean g(String str) {
        com.oplus.drs.rom.sdk.comm.log.c.b("DRS_SDK_COMM_ProviderIpcClient", "getSwitchConfigSync: pkg=%s", str);
        Bundle bundleA = a("getSwitchConfig", str, null);
        if (bundleA == null) {
            com.oplus.drs.rom.sdk.comm.log.c.g("DRS_SDK_COMM_ProviderIpcClient", "getSwitchConfigSync: null response, pkg=%s", null, str);
            return null;
        }
        String string = bundleA.getString(DrsTrackProvider.BUNDLE_KEY_RESPONSE);
        if (string == null || string.isEmpty()) {
            com.oplus.drs.rom.sdk.comm.log.c.g("DRS_SDK_COMM_ProviderIpcClient", "getSwitchConfigSync: empty response string, pkg=%s", null, str);
            return null;
        }
        boolean z10 = Boolean.parseBoolean(string.trim());
        com.oplus.drs.rom.sdk.comm.log.c.e("DRS_SDK_COMM_ProviderIpcClient", "getSwitchConfigSync: pkg=%s, useDrs=%s", str, Boolean.valueOf(z10));
        return Boolean.valueOf(z10);
    }

    public int h() {
        int[] iArr = R$styleable.ActionBar;
        int i9 = R$attr.actionBarStyle;
        Context context = this.f13185a;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, iArr, i9, 0);
        int layoutDimension = typedArrayObtainStyledAttributes.getLayoutDimension(R$styleable.ActionBar_height, 0);
        Resources resources = context.getResources();
        if (!this.f13185a.getResources().getBoolean(R$bool.abc_action_bar_embed_tabs)) {
            layoutDimension = Math.min(layoutDimension, resources.getDimensionPixelSize(R$dimen.abc_action_bar_stacked_max_height));
        }
        typedArrayObtainStyledAttributes.recycle();
        return layoutDimension;
    }

    public boolean j(byte[] bArr) {
        if (bArr.length == 0) {
            return false;
        }
        Context context = this.f13185a;
        ContentProviderClient contentProviderClientC = b.d(context).c();
        if (contentProviderClientC == null) {
            return false;
        }
        Bundle bundle = new Bundle();
        bundle.putByteArray(Constants.BODY, bArr);
        try {
            Bundle bundleCall = contentProviderClientC.call("reportException", null, bundle);
            if (bundleCall != null) {
                return bundleCall.getBoolean(BaseAppError.CODE_SUCCESS_INFO, false);
            }
            com.oplus.drs.rom.sdk.comm.log.c.g("DRS_SDK_COMM_ProviderIpcClient", "reportException: provider returned null, fallback to legacy", null, new Object[0]);
            return false;
        } catch (Throwable th) {
            if (i(th)) {
                b.d(context).b();
            }
            com.oplus.drs.rom.sdk.comm.log.c.c("DRS_SDK_COMM_ProviderIpcClient", "reportException failed", th, new Object[0]);
            return false;
        }
    }
}
