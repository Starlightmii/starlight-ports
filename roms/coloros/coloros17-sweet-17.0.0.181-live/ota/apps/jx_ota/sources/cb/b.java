package cb;

import a8.d;
import aa.g;
import android.content.ContentProviderClient;
import android.content.ContentValues;
import android.content.Context;
import android.content.res.XmlResourceParser;
import android.net.Uri;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Xml;
import android.view.InflateException;
import androidx.appcompat.widget.c0;
import com.coui.appcompat.progressbar.o;
import com.google.common.reflect.w;
import com.heytap.msp.okipc.Constants;
import com.heytap.msp.v2.result.BaseAppError;
import com.oplus.drs.core.provider.DrsTrackProvider;
import com.oplus.drs.statistics.comm.sender.SendResult$Code;
import com.oplus.ota.shelf.s;
import hg.k;
import java.io.IOException;
import java.util.UUID;
import org.xmlpull.v1.XmlPullParserException;
import q3.c;
import q3.e;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile b f2888b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f2889a;

    public b(Context context, int i9) {
        switch (i9) {
            case 2:
                this.f2889a = context;
                break;
            default:
                this.f2889a = k.q(context);
                break;
        }
    }

    public static b d(Context context) {
        b bVar = f2888b;
        if (bVar == null) {
            synchronized (b.class) {
                try {
                    bVar = f2888b;
                    if (bVar == null) {
                        bVar = new b(context, 0);
                        f2888b = bVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bVar;
    }

    public static boolean j(Throwable th) {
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

    public c a() {
        Context context = this.f2889a;
        if (context == null) {
            throw new IllegalStateException(Context.class.getCanonicalName() + " must be set");
        }
        c cVar = new c();
        cVar.f12631a = com.google.android.datatransport.runtime.dagger.internal.a.a(e.f12636a);
        com.google.android.datatransport.runtime.dagger.internal.c cVar2 = new com.google.android.datatransport.runtime.dagger.internal.c(context);
        cVar.f12632b = cVar2;
        cVar.c = com.google.android.datatransport.runtime.dagger.internal.a.a(new g(cVar2, 15, new o(cVar2, 10), false));
        lf.a aVarA = com.google.android.datatransport.runtime.dagger.internal.a.a(new o(new s(cVar.f12632b), 12));
        cVar.d = aVarA;
        k9.a aVar = new k9.a(28);
        com.google.android.datatransport.runtime.dagger.internal.c cVar3 = cVar.f12632b;
        sd.a aVar2 = new sd.a(cVar3, aVarA, aVar);
        lf.a aVar3 = cVar.f12631a;
        lf.a aVar4 = cVar.c;
        sc.b bVar = new sc.b(aVar3, aVar4, aVar2, aVarA, aVarA);
        c0 c0Var = new c0();
        c0Var.f716a = cVar3;
        c0Var.f717b = aVar4;
        c0Var.c = aVarA;
        c0Var.d = aVar2;
        c0Var.f718e = aVar3;
        c0Var.f719f = aVarA;
        cVar.f12633e = com.google.android.datatransport.runtime.dagger.internal.a.a(new w(bVar, 8, c0Var, new ta.b(aVar3, aVarA, aVar2, aVarA)));
        return cVar;
    }

    public Bundle b(String str, String str2, Bundle bundle) {
        Context context = this.f2889a;
        ContentProviderClient contentProviderClientC = a.e(context).c();
        if (contentProviderClientC == null) {
            a.a.T("DRS_SDK_COMM_ProviderIpcClient", "call: acquire client null, method=".concat(str));
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            Bundle bundleCall = contentProviderClientC.call(str, str2, bundle);
            StringBuilder sb2 = new StringBuilder("call ok: method=");
            sb2.append(str);
            sb2.append(", hasResult=");
            sb2.append(bundleCall != null);
            sb2.append(", costMs=");
            sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
            a.a.o("DRS_SDK_COMM_ProviderIpcClient", sb2.toString());
            return bundleCall;
        } catch (Throwable th) {
            if (j(th)) {
                a.e(context).b();
            }
            StringBuilder sbV = androidx.view.e.v("call ", str, " failed, costMs=");
            sbV.append(System.currentTimeMillis() - jCurrentTimeMillis);
            a.a.r("DRS_SDK_COMM_ProviderIpcClient", sbV.toString());
            return null;
        }
    }

    public String c(String str, int i9, int i10, String str2, boolean z10, String str3, String str4) {
        Bundle bundle = new Bundle();
        bundle.putString("appId", str);
        bundle.putInt(DrsTrackProvider.ARG_EVENT_VERSION, i9);
        bundle.putInt(DrsTrackProvider.ARG_SAMPLE_VERSION, i10);
        if (str2 != null) {
            bundle.putString("duid", str2);
        }
        bundle.putBoolean(DrsTrackProvider.ARG_FORCE_FULL, z10);
        if (str3 != null && !str3.isEmpty()) {
            bundle.putString("filterDigest", str3);
        }
        if (str4 != null && !str4.isEmpty()) {
            bundle.putString("rtDigest", str4);
        }
        StringBuilder sb2 = new StringBuilder("getEventRulesSync: appId=");
        sb2.append(str);
        sb2.append(", evVer=");
        sb2.append(i9);
        sb2.append(", sampleVer=");
        sb2.append(i10);
        sb2.append(", forceFull=");
        sb2.append(z10);
        sb2.append(", hasDigest=");
        sb2.append((str3 == null || str4 == null) ? false : true);
        a.a.o("DRS_SDK_COMM_ProviderIpcClient", sb2.toString());
        Bundle bundleB = b(DrsTrackProvider.METHOD_GET_EVENT_RULES, str, bundle);
        if (bundleB == null) {
            a.a.T("DRS_SDK_COMM_ProviderIpcClient", "getEventRulesSync: null response, appId=" + str);
            return null;
        }
        String string = bundleB.getString(DrsTrackProvider.BUNDLE_KEY_RESPONSE);
        StringBuilder sbV = androidx.view.e.v("getEventRulesSync: appId=", str, ", rulesLen=");
        sbV.append(string != null ? string.length() : -1);
        a.a.C("DRS_SDK_COMM_ProviderIpcClient", sbV.toString());
        return string;
    }

    public Long e() {
        Bundle bundleB = b("getServerTime", null, null);
        if (bundleB == null) {
            a.a.T("DRS_SDK_COMM_ProviderIpcClient", "getServerTimeSync: null response");
            return null;
        }
        String string = bundleB.getString(DrsTrackProvider.BUNDLE_KEY_RESPONSE);
        if (string == null || string.isEmpty()) {
            a.a.T("DRS_SDK_COMM_ProviderIpcClient", "getServerTimeSync: empty response");
            return null;
        }
        try {
            long j2 = Long.parseLong(string.trim());
            if (j2 <= 0) {
                return null;
            }
            return Long.valueOf(j2);
        } catch (Throwable unused) {
            a.a.T("DRS_SDK_COMM_ProviderIpcClient", "getServerTimeSync: parse failed, value=".concat(string));
            return null;
        }
    }

    public Boolean f(String str) {
        a.a.o("DRS_SDK_COMM_ProviderIpcClient", "getSwitchConfigDcsSync: pkg=" + str);
        Bundle bundleB = b("getSwitchConfigDcs", str, null);
        if (bundleB == null) {
            a.a.T("DRS_SDK_COMM_ProviderIpcClient", "getSwitchConfigDcsSync: null response, pkg=" + str);
            return null;
        }
        String string = bundleB.getString(DrsTrackProvider.BUNDLE_KEY_RESPONSE);
        if (string == null || string.isEmpty()) {
            a.a.T("DRS_SDK_COMM_ProviderIpcClient", "getSwitchConfigDcsSync: empty response string, pkg=" + str);
            return null;
        }
        boolean z10 = Boolean.parseBoolean(string.trim());
        a.a.C("DRS_SDK_COMM_ProviderIpcClient", "getSwitchConfigDcsSync: pkg=" + str + ", useDrs=" + z10);
        return Boolean.valueOf(z10);
    }

    public Boolean g(String str) {
        a.a.o("DRS_SDK_COMM_ProviderIpcClient", "getSwitchConfigSync: pkg=" + str);
        Bundle bundleB = b("getSwitchConfig", str, null);
        if (bundleB == null) {
            a.a.T("DRS_SDK_COMM_ProviderIpcClient", "getSwitchConfigSync: null response, pkg=" + str);
            return null;
        }
        String string = bundleB.getString(DrsTrackProvider.BUNDLE_KEY_RESPONSE);
        if (string == null || string.isEmpty()) {
            a.a.T("DRS_SDK_COMM_ProviderIpcClient", "getSwitchConfigSync: empty response string, pkg=" + str);
            return null;
        }
        boolean z10 = Boolean.parseBoolean(string.trim());
        a.a.C("DRS_SDK_COMM_ProviderIpcClient", "getSwitchConfigSync: pkg=" + str + ", useDrs=" + z10);
        return Boolean.valueOf(z10);
    }

    public s6.b h(XmlResourceParser xmlResourceParser) {
        int next;
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlResourceParser);
        do {
            try {
                next = xmlResourceParser.next();
                if (next == 2) {
                    break;
                }
            } catch (IOException e3) {
                throw new InflateException(xmlResourceParser.getPositionDescription() + ": " + e3.getMessage(), e3);
            } catch (XmlPullParserException e10) {
                throw new InflateException(e10.getMessage(), e10);
            }
        } while (next != 1);
        if (next != 2) {
            throw new InflateException(xmlResourceParser.getPositionDescription() + ": No start tag found!");
        }
        if (xmlResourceParser.getName().equals("FooterButton")) {
            return new s6.b(this.f2889a, attributeSetAsAttributeSet);
        }
        throw new InflateException(xmlResourceParser.getPositionDescription() + ": not a FooterButton");
    }

    public d i(String str, byte[] bArr) {
        d dVar;
        if (bArr.length == 0) {
            a.a.T("DRS_SDK_COMM_ProviderIpcClient", "doInsert: empty body, path=track");
            return new d(7, SendResult$Code.INTERNAL_ERROR, "empty_body");
        }
        Context context = this.f2889a;
        ContentProviderClient contentProviderClientC = a.e(context).c();
        if (contentProviderClientC == null) {
            a.a.r("DRS_SDK_COMM_ProviderIpcClient", "doInsert: acquire client null, path=track, bodyLen=" + bArr.length);
            return new d(7, SendResult$Code.TRANSPORT_ERROR, "acquire_client_null");
        }
        Uri uri = Uri.parse("content://com.oplus.framework.network.drs.sdk.track/track");
        ContentValues contentValues = new ContentValues(2);
        contentValues.put(Constants.BODY, bArr);
        if (TextUtils.isEmpty(str)) {
            str = UUID.randomUUID().toString();
        }
        contentValues.put("requestId", str);
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            Uri uriInsert = contentProviderClientC.insert(uri, contentValues);
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            if (uriInsert == null) {
                a.a.r("DRS_SDK_COMM_ProviderIpcClient", "doInsert: insert returned null, path=track, bodyLen=" + bArr.length + ", costMs=" + jCurrentTimeMillis2);
                return new d(7, SendResult$Code.TRANSPORT_ERROR, "insert_returned_null");
            }
            a.a.o("DRS_SDK_COMM_ProviderIpcClient", "doInsert ok: path=track, bodyLen=" + bArr.length + ", reqId=" + str + ", costMs=" + jCurrentTimeMillis2);
            dVar = new d(7, SendResult$Code.OK, (Object) null);
            return dVar;
        } catch (IllegalStateException e3) {
            String message = e3.getMessage();
            if (message != null && (message.startsWith("DRS:BUSY:") || message.startsWith("DRS:QUOTA:"))) {
                StringBuilder sbV = androidx.view.e.v("flow controlled, path=track, msg=", message, ", costMs=");
                sbV.append(System.currentTimeMillis() - jCurrentTimeMillis);
                a.a.T("DRS_SDK_COMM_ProviderIpcClient", sbV.toString());
                return new d(7, SendResult$Code.FLOW_CONTROLLED, message);
            }
            StringBuilder sbV2 = androidx.view.e.v("insert ISE, path=track, msg=", message, ": ");
            sbV2.append(e3.getMessage());
            a.a.r("DRS_SDK_COMM_ProviderIpcClient", sbV2.toString());
            dVar = new d(7, SendResult$Code.TRANSPORT_ERROR, "ise: " + message);
        } catch (Throwable th) {
            if (j(th)) {
                a.a.r("DRS_SDK_COMM_ProviderIpcClient", "DeadObjectException, evict & failover, path=track, costMs=" + (System.currentTimeMillis() - jCurrentTimeMillis));
                a.e(context).b();
                return new d(7, SendResult$Code.TRANSPORT_ERROR, "dead_object");
            }
            a.a.r("DRS_SDK_COMM_ProviderIpcClient", "insert exception, path=track, costMs=" + (System.currentTimeMillis() - jCurrentTimeMillis));
            dVar = new d(7, SendResult$Code.TRANSPORT_ERROR, "insert_exception: ".concat(th.getClass().getSimpleName()));
        }
    }

    public void k(byte[] bArr) {
        if (bArr.length == 0) {
            return;
        }
        Context context = this.f2889a;
        ContentProviderClient contentProviderClientC = a.e(context).c();
        if (contentProviderClientC == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putByteArray(Constants.BODY, bArr);
        try {
            Bundle bundleCall = contentProviderClientC.call("reportException", null, bundle);
            if (bundleCall == null) {
                a.a.T("DRS_SDK_COMM_ProviderIpcClient", "reportException: provider returned null, fallback to legacy");
            } else {
                bundleCall.getBoolean(BaseAppError.CODE_SUCCESS_INFO, false);
            }
        } catch (Throwable th) {
            if (j(th)) {
                a.e(context).b();
            }
            a.a.r("DRS_SDK_COMM_ProviderIpcClient", "reportException failed: " + th.getMessage());
        }
    }
}
