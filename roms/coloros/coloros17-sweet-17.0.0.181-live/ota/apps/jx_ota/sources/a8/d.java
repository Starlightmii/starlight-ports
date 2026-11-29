package a8;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.graphics.Rect;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.text.Editable;
import android.text.Selection;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import androidx.cardview.widget.CardView;
import androidx.core.view.e1;
import androidx.core.view.n1;
import androidx.core.view.t0;
import androidx.core.view.w;
import androidx.emoji2.text.o;
import androidx.emoji2.text.v;
import androidx.lifecycle.w0;
import androidx.lifecycle.x0;
import androidx.lifecycle.y;
import androidx.lifecycle.y0;
import androidx.viewpager.widget.ViewPager;
import com.allawn.cryptography.util.cbor.CborTagType;
import com.customer.feedback.sdk.model.RequestData;
import com.google.android.datatransport.cct.CctBackendFactory;
import com.google.android.datatransport.runtime.backends.TransportBackendDiscovery;
import com.google.android.managementapi.environment.model.Environment$AndroidDevicePolicyEnvironment$State;
import com.google.android.managementapi.environment.model.Environment$AndroidDevicePolicyEnvironment$Version;
import com.google.gson.JsonIOException;
import com.google.gson.stream.JsonToken;
import com.heytap.mcssdk.callback.PushCallback;
import com.oplus.drs.core.model.OTrackEvent;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import com.oplus.drs.statistics.comm.sender.SendResult$Code;
import com.oplus.drs.track.ITrackEventCallBack;
import com.oplus.ota.push.OtaPushService;
import ic.i;
import java.io.CharConversionException;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import k.k;
import n8.g;
import n8.h;
import n8.l;
import okhttp3.MediaType;
import okhttp3.l0;
import okhttp3.m0;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;
import okio.Options;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import retrofit2.f;
import retrofit2.j;
import retrofit2.k0;

/* JADX INFO: loaded from: classes.dex */
public final class d implements PushCallback, j, com.oplus.drs.rom.sdk.comm.c, a5.a, w, f, z1.c {
    public static volatile d d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f166a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f167b;
    public Object c;

    public /* synthetic */ d(int i9) {
        this.f166a = i9;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static void A(Context context, int i9, String str) {
        Intent intent;
        l.c("OtaPushHelper", "set Ota Push Action Alarm, actionType:" + str + " triggerInHour:" + i9);
        switch (str) {
            case "queryEnterpriseOtaUpdate":
                intent = new Intent("oplus.intent.ota.enterprise.CHECK_UPDATE_DI");
                intent.setComponent(new ComponentName("com.oplus.ota", "com.oplus.ota.enterprise.EnterpriseOTAService"));
                break;
            case "downloadOta":
                intent = new Intent("oplus.intent.action.OTA_PUSH_AUTO_DOWNLOAD");
                break;
            case "queryOtaUpdate":
                intent = new Intent("oplus.intent.ota.CHECK_NEW_VERSION_UPDATE");
                intent.putExtra("query_update_mode", "push");
                break;
            case "clearOta":
                l.c("OtaPushHelper", "clear data don`t need random alarm!");
                intent = null;
                break;
            case "queryOtaUpdateBeforeDownload":
                intent = new Intent("oplus.intent.ota.PUSH_CHECK_NEW_VERSION_UPDATE");
                break;
            default:
                intent = null;
                break;
        }
        if (intent != null) {
            intent.setPackage("com.oplus.ota");
            PendingIntent service = PendingIntent.getService(context, 0, intent, 335544320);
            AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
            alarmManager.cancel(service);
            long jCurrentTimeMillis = System.currentTimeMillis() + ((long) (Math.random() * ((double) i9) * 3600000.0d));
            l.g("OtaPushHelper", "setOtaPushActionAlarm in triggerInMills: " + jCurrentTimeMillis + " with type: " + str);
            alarmManager.setExact(1, jCurrentTimeMillis, service);
        }
    }

    public static String h(Context context, String str, String str2, int i9) {
        JSONObject jSONObject = new JSONObject();
        try {
            String strI = i.f9941f.i("ota_register_trigger_id");
            jSONObject.put("optCode", str);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("messageId", str2);
            jSONObject2.put("deviceId", hd.f.a(context));
            jSONObject2.put(RequestData.TYPE_BRAND, h.c());
            jSONObject2.put("time", System.currentTimeMillis());
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("msgCode", i9);
            jSONObject3.put("msg", ad.a.f232a.get(Integer.valueOf(i9)));
            jSONObject3.put("regId", strI);
            jSONObject2.putOpt("extra", jSONObject3);
            jSONObject.putOpt(ClientDataEntity.COL_DATA, jSONObject2);
            l.h("OtaPushHelper", "buildJson json string = " + jSONObject.toString(), null);
            return jSONObject.toString();
        } catch (Exception e3) {
            l.d("OtaPushHelper", "OtaPushHelperbuildJson exception " + e3.toString());
            return null;
        }
    }

    public static void i(Context context, String str) {
        Intent intent;
        if (str.equals("queryOtaUpdateBeforeDownload")) {
            intent = new Intent("oplus.intent.ota.PUSH_CHECK_NEW_VERSION_UPDATE");
        } else {
            intent = str.equals("downloadOta") ? new Intent("oplus.intent.action.OTA_PUSH_AUTO_DOWNLOAD") : null;
        }
        if (intent != null) {
            intent.setPackage("com.oplus.ota");
            PendingIntent service = PendingIntent.getService(context, 0, intent, 335544320);
            AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
            l.c("OtaPushHelper", "cancelAutoDownload alarm!");
            alarmManager.cancel(service);
        }
    }

    public static boolean k(Editable editable, KeyEvent keyEvent, boolean z10) {
        v[] vVarArr;
        if (!KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            return false;
        }
        int selectionStart = Selection.getSelectionStart(editable);
        int selectionEnd = Selection.getSelectionEnd(editable);
        if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd && (vVarArr = (v[]) editable.getSpans(selectionStart, selectionEnd, v.class)) != null && vVarArr.length > 0) {
            for (v vVar : vVarArr) {
                int spanStart = editable.getSpanStart(vVar);
                int spanEnd = editable.getSpanEnd(vVar);
                if ((z10 && spanStart == selectionStart) || ((!z10 && spanEnd == selectionStart) || (selectionStart > spanStart && selectionStart < spanEnd))) {
                    editable.delete(spanStart, spanEnd);
                    return true;
                }
            }
        }
        return false;
    }

    public static d p(Context context) {
        if (d == null) {
            synchronized (d.class) {
                try {
                    if (d == null) {
                        d dVar = new d(0);
                        SharedPreferences sharedPreferences = context.getSharedPreferences("ac_net_request", 0);
                        dVar.f167b = sharedPreferences;
                        dVar.c = sharedPreferences.edit();
                        d = dVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return d;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003a A[Catch: IOException -> 0x0059, TryCatch #0 {IOException -> 0x0059, blocks: (B:2:0x0000, B:3:0x000a, B:5:0x000d, B:7:0x001e, B:9:0x0026, B:21:0x0042, B:19:0x003a, B:20:0x003d, B:23:0x0047, B:24:0x004a, B:27:0x005b), top: B:31:0x0000 }] */
    public static d v(String... strArr) {
        String str;
        try {
            ByteString[] byteStringArr = new ByteString[strArr.length];
            Buffer buffer = new Buffer();
            for (int i9 = 0; i9 < strArr.length; i9++) {
                String str2 = strArr[i9];
                String[] strArr2 = com.oplus.anim.parser.moshi.a.f7328e;
                buffer.writeByte(34);
                int length = str2.length();
                int i10 = 0;
                for (int i11 = 0; i11 < length; i11++) {
                    char cCharAt = str2.charAt(i11);
                    if (cCharAt < 128) {
                        str = strArr2[cCharAt];
                        if (str != null) {
                            if (i10 < i11) {
                                buffer.writeUtf8(str2, i10, i11);
                            }
                            buffer.writeUtf8(str);
                            i10 = i11 + 1;
                        }
                    } else {
                        if (cCharAt == 8232) {
                            str = "\\u2028";
                        } else if (cCharAt == 8233) {
                            str = "\\u2029";
                        }
                        if (i10 < i11) {
                            buffer.writeUtf8(str2, i10, i11);
                        }
                        buffer.writeUtf8(str);
                        i10 = i11 + 1;
                    }
                }
                if (i10 < length) {
                    buffer.writeUtf8(str2, i10, length);
                }
                buffer.writeByte(34);
                buffer.readByte();
                byteStringArr[i9] = buffer.readByteString();
            }
            return new d(4, (String[]) strArr.clone(), Options.of(byteStringArr));
        } catch (IOException e3) {
            throw new AssertionError(e3);
        }
    }

    public static int y(String str) {
        if (TextUtils.isEmpty(str)) {
            return CborTagType.MAX_VALUE;
        }
        String[] strArrSplit = str.split("_");
        return strArrSplit.length < 4 ? CborTagType.MAX_VALUE : Integer.parseInt(strArrSplit[2]);
    }

    public static void z(Context context, String str) {
        Intent intentU0 = g.u0(context, new Intent("oplus.intent.action.OTA_REPORT_PUSH_RESULT"));
        if (intentU0 != null) {
            Bundle bundle = new Bundle();
            bundle.putString(ClientDataEntity.COL_DATA, str);
            intentU0.putExtras(bundle);
            intentU0.setPackage("com.oplus.ota");
            context.startService(intentU0);
        }
    }

    public void B(int i9, int i10, int i11, int i12) {
        CardView cardView = (CardView) this.c;
        cardView.d.set(i9, i10, i11, i12);
        Rect rect = cardView.c;
        super/*android.view.View*/.setPadding(i9 + rect.left, i10 + rect.top, i11 + rect.right, i12 + rect.bottom);
    }

    public void C(Environment$AndroidDevicePolicyEnvironment$State environment$AndroidDevicePolicyEnvironment$State) {
        if (environment$AndroidDevicePolicyEnvironment$State == null) {
            throw new NullPointerException("Null state");
        }
        this.f167b = environment$AndroidDevicePolicyEnvironment$State;
    }

    public void D(Environment$AndroidDevicePolicyEnvironment$Version environment$AndroidDevicePolicyEnvironment$Version) {
        if (environment$AndroidDevicePolicyEnvironment$Version == null) {
            throw new NullPointerException("Null version");
        }
        this.c = environment$AndroidDevicePolicyEnvironment$Version;
    }

    public void a(int i9, long j2, String str) {
        if (str == null) {
            return;
        }
        HashMap map = q(str, j2).f8906e;
        Integer num = (Integer) map.get(Integer.valueOf(i9));
        map.put(Integer.valueOf(i9), Integer.valueOf((num != null ? num.intValue() : 0) + 1));
    }

    public void b(String str, long j2) {
        if (str == null) {
            return;
        }
        q(str, j2).f8904a++;
    }

    @Override // a5.a
    public void c(a5.b bVar) {
        ((Map) ((aa.g) this.c).c).remove((a5.c) this.f167b);
    }

    @Override // retrofit2.j
    public Object convert(Object obj) {
        Charset charset;
        m0 m0Var = (m0) obj;
        l0 l0Var = m0Var.f12233a;
        if (l0Var == null) {
            BufferedSource bufferedSourceD = m0Var.d();
            MediaType mediaTypeB = m0Var.b();
            if (mediaTypeB == null || (charset = mediaTypeB.charset(kotlin.text.c.f10965a)) == null) {
                charset = kotlin.text.c.f10965a;
            }
            l0Var = new l0(bufferedSourceD, charset);
            m0Var.f12233a = l0Var;
        }
        ((com.google.gson.b) this.f167b).getClass();
        s7.b bVar = new s7.b(l0Var);
        bVar.f13013b = false;
        try {
            Object objB = ((com.google.gson.l) this.c).b(bVar);
            if (bVar.x() != JsonToken.END_DOCUMENT) {
                throw new JsonIOException("JSON document was not fully consumed.");
            }
            m0Var.close();
            return objB;
        } catch (Throwable th) {
            m0Var.close();
            throw th;
        }
    }

    @Override // com.oplus.drs.rom.sdk.comm.c
    public void d(String str) {
        ITrackEventCallBack iTrackEventCallBack = (ITrackEventCallBack) this.f167b;
        if (iTrackEventCallBack != null) {
            OTrackEvent oTrackEvent = (OTrackEvent) this.c;
            String eventGroup = oTrackEvent.getEventGroup();
            kotlin.jvm.internal.j.f(eventGroup, "oTrackEvent.eventGroup");
            String eventId = oTrackEvent.getEventId();
            kotlin.jvm.internal.j.f(eventId, "oTrackEvent.eventId");
            iTrackEventCallBack.onTrackEvent(eventGroup, eventId, false);
        }
    }

    public void e(int i9, int i10, long j2, String str) {
        if (i9 <= 0 || str == null) {
            return;
        }
        HashMap map = q(str, j2).c;
        Integer num = (Integer) map.get(Integer.valueOf(i10));
        map.put(Integer.valueOf(i10), Integer.valueOf((num != null ? num.intValue() : 0) + i9));
    }

    @Override // com.oplus.drs.rom.sdk.comm.c
    public void f(long j2) {
        ITrackEventCallBack iTrackEventCallBack = (ITrackEventCallBack) this.f167b;
        if (iTrackEventCallBack != null) {
            OTrackEvent oTrackEvent = (OTrackEvent) this.c;
            String eventGroup = oTrackEvent.getEventGroup();
            kotlin.jvm.internal.j.f(eventGroup, "oTrackEvent.eventGroup");
            String eventId = oTrackEvent.getEventId();
            kotlin.jvm.internal.j.f(eventId, "oTrackEvent.eventId");
            iTrackEventCallBack.onTrackEvent(eventGroup, eventId, true);
        }
    }

    public l5.f g() {
        Environment$AndroidDevicePolicyEnvironment$Version environment$AndroidDevicePolicyEnvironment$Version;
        Environment$AndroidDevicePolicyEnvironment$State environment$AndroidDevicePolicyEnvironment$State = (Environment$AndroidDevicePolicyEnvironment$State) this.f167b;
        if (environment$AndroidDevicePolicyEnvironment$State != null && (environment$AndroidDevicePolicyEnvironment$Version = (Environment$AndroidDevicePolicyEnvironment$Version) this.c) != null) {
            return new l5.f(environment$AndroidDevicePolicyEnvironment$State, environment$AndroidDevicePolicyEnvironment$Version);
        }
        StringBuilder sb2 = new StringBuilder();
        if (((Environment$AndroidDevicePolicyEnvironment$State) this.f167b) == null) {
            sb2.append(" state");
        }
        if (((Environment$AndroidDevicePolicyEnvironment$Version) this.c) == null) {
            sb2.append(" version");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
    }

    public void j(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            w8.b.a((Context) this.c, "drs_sdk_storage").g("fc_date_" + str);
            ((ConcurrentHashMap) this.f167b).remove(str);
            com.oplus.drs.rom.sdk.comm.log.c.e("FlowControlManager", "Flow control cleared for appId=%s", str);
        } catch (Throwable th) {
            com.oplus.drs.rom.sdk.comm.log.c.c("FlowControlManager", androidx.view.e.D("clearFlowControl failed for appId=", str), th, new Object[0]);
        }
    }

    public void l(PrintWriter printWriter, String str) {
        k kVar = ((i0.a) this.c).c;
        if (kVar.c > 0) {
            printWriter.print(str);
            printWriter.println("Loaders:");
            if (kVar.c <= 0) {
                return;
            }
            if (kVar.f10578b[0] != null) {
                throw new ClassCastException();
            }
            printWriter.print(str);
            printWriter.print("  #");
            printWriter.print(kVar.f10577a[0]);
            printWriter.print(": ");
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x00ac A[PHI: r23
      0x00ac: PHI (r23v9 java.lang.String) = 
      (r23v1 java.lang.String)
      (r23v2 java.lang.String)
      (r23v3 java.lang.String)
      (r23v4 java.lang.String)
      (r23v6 java.lang.String)
      (r23v7 java.lang.String)
      (r23v10 java.lang.String)
     binds: [B:36:0x00f9, B:32:0x00eb, B:27:0x00dc, B:23:0x00d0, B:19:0x00c5, B:15:0x00b7, B:12:0x00aa] A[DONT_GENERATE, DONT_INLINE]] */
    public void m(hd.g gVar, String str) {
        String str2;
        byte b4;
        byte b6;
        l.c("OtaPushHelper", "execute action Of ota push json.");
        String str3 = (String) gVar.c;
        int i9 = gVar.f9664b;
        if ("queryEnterpriseOtaUpdate".equals(str3)) {
            A((Context) this.f167b, i9, "queryEnterpriseOtaUpdate");
        }
        String str4 = (String) gVar.f9666f;
        int iY = y(g.p0((Context) this.f167b));
        int iY2 = y(str4);
        ed.a.v((Context) this.f167b, 1, str3, 0);
        int iE = ic.f.f9938f.e(-1, "update_state");
        String strI = ic.f.f9938f.i("new_otaVersion");
        int iY3 = iE >= 1 ? y(strI) : CborTagType.MAX_VALUE;
        HashMap map = new HashMap();
        map.put(strI, g.v0(strI));
        map.put(str4, g.v0(str4));
        StringBuilder sbL = dc.a.l("downloadInfo.newVer: ", strI, " expectVersion: ", str4, " downloadInfo.state:");
        sbL.append(iE);
        l.h("OtaPushHelper", sbL.toString(), map);
        str3.getClass();
        switch (str3.hashCode()) {
            case -1811537462:
                str2 = "CLIENT_SUCCESS";
                if (!str3.equals("checkRecruitPromote")) {
                    b4 = -1;
                } else {
                    b4 = 0;
                }
                break;
            case -1270926922:
                str2 = "CLIENT_SUCCESS";
                if (!str3.equals("clearSota")) {
                    b4 = -1;
                } else {
                    b4 = 1;
                }
                break;
            case -1211154060:
                str2 = "CLIENT_SUCCESS";
                if (!str3.equals("downloadOta")) {
                    b4 = -1;
                } else {
                    b6 = 2;
                    b4 = b6;
                }
                break;
            case -130779363:
                str2 = "CLIENT_SUCCESS";
                if (!str3.equals("queryOtaUpdate")) {
                    b4 = -1;
                } else {
                    b4 = 3;
                }
                break;
            case 790282639:
                str2 = "CLIENT_SUCCESS";
                if (!str3.equals("clearOta")) {
                    b4 = -1;
                } else {
                    b6 = 4;
                    b4 = b6;
                }
                break;
            case 2130060327:
                str2 = "CLIENT_SUCCESS";
                if (!str3.equals("recruitNotify")) {
                    b4 = -1;
                } else {
                    b4 = 5;
                }
                break;
            default:
                str2 = "CLIENT_SUCCESS";
                b4 = -1;
                break;
        }
        switch (b4) {
            case 0:
                if (hd.b.f9630h) {
                    g.o((Context) this.f167b);
                }
                break;
            case 1:
                String strI2 = ic.f.f9938f.i("new_shelf_version_path_array");
                String str5 = (String) gVar.f9669i;
                if (!TextUtils.isEmpty(strI2) && !TextUtils.isEmpty(str5)) {
                    HashMap map2 = new HashMap();
                    map2.put(strI2, g.v0(strI2));
                    map2.put(str5, g.v0(str5));
                    l.h("OtaPushHelper", dc.a.f("sotaVersionPath: ", strI2, " expectSota: ", str5), map2);
                    try {
                        if (com.oplus.ota.shelf.g.v(strI2).contains(str5)) {
                            g.j((Context) this.f167b);
                            g.z((Context) this.f167b, true);
                            g.C((Context) this.f167b);
                            i.f9941f.p("push_clear_data", true);
                            Intent intent = new Intent("oplus.intent.ota.CHECK_NEW_VERSION_UPDATE");
                            intent.putExtra("query_update_mode", "push");
                            Intent intentU0 = g.u0((Context) this.f167b, intent);
                            if (intentU0 != null) {
                                intentU0.setPackage("com.oplus.ota");
                                ((Context) this.f167b).startService(intentU0);
                            }
                            break;
                        }
                    } catch (JSONException e3) {
                        l.c("OtaPushHelper", "parse sotaVersionPathList error " + e3);
                        return;
                    }
                }
                break;
            case 2:
                String str6 = str2;
                if (!TextUtils.isEmpty(strI)) {
                    int i10 = 1;
                    if (iE <= 1) {
                        if (iY3 < iY2) {
                            A((Context) this.f167b, i9, "queryOtaUpdateBeforeDownload");
                            i.f9941f.r(iY2, "ota_push_expect_version_code");
                            Context context = (Context) this.f167b;
                            z(context, h(context, str6, str, 0));
                        } else {
                            i10 = 1;
                        }
                    }
                    if ((iE == i10 || iE == 5 || iE == 3) && iY3 == iY2) {
                        A((Context) this.f167b, i9, "downloadOta");
                        Context context2 = (Context) this.f167b;
                        z(context2, h(context2, str6, str, 0));
                    } else {
                        Context context3 = (Context) this.f167b;
                        z(context3, h(context3, "CLIENT_FAIL", str, -70));
                    }
                    break;
                } else if (iY >= iY2) {
                    Context context4 = (Context) this.f167b;
                    z(context4, h(context4, "CLIENT_FAIL", str, -70));
                } else {
                    A((Context) this.f167b, i9, "queryOtaUpdateBeforeDownload");
                    i.f9941f.r(iY2, "ota_push_expect_version_code");
                    Context context5 = (Context) this.f167b;
                    z(context5, h(context5, str6, str, 0));
                }
                break;
            case 3:
                String str7 = str2;
                if (!TextUtils.isEmpty(strI)) {
                    if (iE <= 1 && iY3 < iY2) {
                        A((Context) this.f167b, i9, "queryOtaUpdate");
                        Context context6 = (Context) this.f167b;
                        z(context6, h(context6, str7, str, 0));
                    } else {
                        Context context7 = (Context) this.f167b;
                        z(context7, h(context7, "CLIENT_FAIL", str, -70));
                    }
                } else if (iY >= iY2) {
                    Context context8 = (Context) this.f167b;
                    z(context8, h(context8, "CLIENT_FAIL", str, -70));
                } else {
                    A((Context) this.f167b, i9, "queryOtaUpdate");
                    Context context9 = (Context) this.f167b;
                    z(context9, h(context9, str7, str, 0));
                }
                break;
            case 4:
                if (iY3 == iY2) {
                    g.j((Context) this.f167b);
                    g.z((Context) this.f167b, true);
                    g.C((Context) this.f167b);
                    l.c("OtaPushHelper", "downloadInfo.newVer: " + strI + " expectVersion: " + str4);
                    i.f9941f.p("push_clear_data", true);
                    Context context10 = (Context) this.f167b;
                    z(context10, h(context10, str2, str, 0));
                    Intent intent2 = new Intent("oplus.intent.ota.CHECK_NEW_VERSION_UPDATE");
                    intent2.putExtra("query_update_mode", "push");
                    Intent intentU1 = g.u0((Context) this.f167b, intent2);
                    if (intentU1 != null) {
                        intentU1.setPackage("com.oplus.ota");
                        ((Context) this.f167b).startService(intentU1);
                    }
                } else {
                    Context context11 = (Context) this.f167b;
                    z(context11, h(context11, "CLIENT_FAIL", str, -70));
                }
                break;
            case 5:
                if (hd.b.f9630h) {
                    Intent intent3 = new Intent("oplus.intent.action.QUERY_RECRUIT_INFO");
                    intent3.setPackage(((Context) this.f167b).getPackageName());
                    intent3.setComponent(new ComponentName("com.oplus.ota", "com.oplus.ota.service.OTAService"));
                    ((Context) this.f167b).startService(intent3);
                }
                break;
        }
    }

    public void n() {
        if (((AtomicBoolean) this.c).compareAndSet(false, true)) {
            HashMap map = (HashMap) this.f167b;
            if (map.isEmpty()) {
                return;
            }
            HashMap map2 = new HashMap(map);
            map.clear();
            try {
                r8.e.g(new db.d(map2, 5));
            } catch (Throwable th) {
                v8.d.d(5, "ReconciliationAccumulator", "flushAsync submit error", th);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003e  */
    /* JADX WARN: Code duplicated, block: B:17:0x0048  */
    /* JADX WARN: Code duplicated, block: B:20:0x005b  */
    public CctBackendFactory o(String str) {
        Bundle bundle;
        Map mapEmptyMap;
        Object obj;
        if (((Map) this.c) == null) {
            Context context = (Context) this.f167b;
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager == null) {
                    Log.w("BackendRegistry", "Context has no PackageManager.");
                } else {
                    ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) TransportBackendDiscovery.class), 128);
                    if (serviceInfo == null) {
                        Log.w("BackendRegistry", "TransportBackendDiscovery has no service info.");
                    } else {
                        bundle = serviceInfo.metaData;
                    }
                    if (bundle == null) {
                        Log.w("BackendRegistry", "Could not retrieve metadata, returning empty list of transport backends.");
                        mapEmptyMap = Collections.emptyMap();
                    } else {
                        HashMap map = new HashMap();
                        for (String str2 : bundle.keySet()) {
                            obj = bundle.get(str2);
                            if (!(obj instanceof String) && str2.startsWith("backend:")) {
                                for (String str3 : ((String) obj).split(",", -1)) {
                                    String strTrim = str3.trim();
                                    if (!strTrim.isEmpty()) {
                                        map.put(strTrim, str2.substring(8));
                                    }
                                }
                            }
                        }
                        mapEmptyMap = map;
                    }
                    this.c = mapEmptyMap;
                }
            } catch (PackageManager.NameNotFoundException unused) {
                Log.w("BackendRegistry", "Application info not found.");
            }
            bundle = null;
            if (bundle == null) {
                Log.w("BackendRegistry", "Could not retrieve metadata, returning empty list of transport backends.");
                mapEmptyMap = Collections.emptyMap();
            } else {
                HashMap map2 = new HashMap();
                while (r6.hasNext()) {
                    obj = bundle.get(str2);
                    if (!(obj instanceof String)) {
                    }
                }
                mapEmptyMap = map2;
            }
            this.c = mapEmptyMap;
        }
        String str4 = (String) ((Map) this.c).get(str);
        if (str4 == null) {
            return null;
        }
        try {
            return (CctBackendFactory) Class.forName(str4).asSubclass(CctBackendFactory.class).getDeclaredConstructor(null).newInstance(null);
        } catch (ClassNotFoundException e3) {
            Log.w("BackendRegistry", "Class " + str4 + " is not found.", e3);
            return null;
        } catch (IllegalAccessException e10) {
            Log.w("BackendRegistry", "Could not instantiate " + str4 + ".", e10);
            return null;
        } catch (InstantiationException e11) {
            Log.w("BackendRegistry", "Could not instantiate " + str4 + ".", e11);
            return null;
        } catch (NoSuchMethodException e12) {
            Log.w("BackendRegistry", "Could not instantiate ".concat(str4), e12);
            return null;
        } catch (InvocationTargetException e13) {
            Log.w("BackendRegistry", "Could not instantiate ".concat(str4), e13);
            return null;
        }
    }

    @Override // androidx.core.view.w
    public n1 onApplyWindowInsets(View view, n1 n1Var) {
        n1 n1VarF = t0.f(view, n1Var);
        if (n1VarF.f1401a.k()) {
            return n1VarF;
        }
        int iB = n1VarF.b();
        Rect rect = (Rect) this.f167b;
        rect.left = iB;
        rect.top = n1VarF.d();
        rect.right = n1VarF.c();
        rect.bottom = n1VarF.a();
        ViewPager viewPager = (ViewPager) this.c;
        int childCount = viewPager.getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            n1 n1VarB = t0.b(viewPager.getChildAt(i9), n1VarF);
            rect.left = Math.min(n1VarB.b(), rect.left);
            rect.top = Math.min(n1VarB.d(), rect.top);
            rect.right = Math.min(n1VarB.c(), rect.right);
            rect.bottom = Math.min(n1VarB.a(), rect.bottom);
        }
        int i10 = rect.left;
        int i11 = rect.top;
        int i12 = rect.right;
        int i13 = rect.bottom;
        e1 e1Var = new e1(n1VarF);
        e1Var.d(u.c.a(i10, i11, i12, i13));
        return e1Var.b();
    }

    @Override // retrofit2.f
    public void onFailure(retrofit2.c cVar, Throwable th) {
        ((retrofit2.k) this.c).f12872a.execute(new androidx.emoji2.text.k(this, 19, (f) this.f167b, th));
    }

    @Override // com.heytap.mcssdk.callback.PushCallback
    public void onGetAliases(int i9, List list) {
    }

    @Override // com.heytap.mcssdk.callback.PushCallback
    public void onGetNotificationStatus(int i9, int i10) {
    }

    @Override // com.heytap.mcssdk.callback.PushCallback
    public void onGetPushStatus(int i9, int i10) {
        l.c("OtaPushHelper", "we get the resultCode: " + i9 + " and pushStatus: " + i10);
    }

    @Override // com.heytap.mcssdk.callback.PushCallback
    public void onGetTags(int i9, List list) {
    }

    @Override // com.heytap.mcssdk.callback.PushCallback
    public void onGetUserAccounts(int i9, List list) {
    }

    @Override // com.heytap.mcssdk.callback.PushCallback
    public void onRegister(int i9, String str) {
        l.c("OtaPushHelper", "we get the resultCode: " + i9 + " and registerID: " + str);
        if (i9 == 0) {
            String str2 = (String) i.f9941f.l("", "ota_register_trigger_id");
            i.f9941f.u(str, "ota_register_trigger_id");
            ed.a.v((Context) this.f167b, 1, "registerId", 0);
            if (str != null && str.equals(str2)) {
                l.c("OtaPushHelper", "has the same registerID not to report.");
            } else if (TextUtils.isEmpty(str)) {
                l.c("OtaPushHelper", "id is null or empty");
            } else {
                new Thread(new ad.c((Context) this.f167b, 0), "report_register_id").start();
            }
        }
        ((Context) this.f167b).stopService(new Intent((Context) this.f167b, (Class<?>) OtaPushService.class));
    }

    @Override // retrofit2.f
    public void onResponse(retrofit2.c cVar, k0 k0Var) {
        ((retrofit2.k) this.c).f12872a.execute(new androidx.emoji2.text.k(this, 18, (f) this.f167b, k0Var));
    }

    @Override // com.heytap.mcssdk.callback.PushCallback
    public void onSetAliases(int i9, List list) {
    }

    @Override // com.heytap.mcssdk.callback.PushCallback
    public void onSetPushTime(int i9, String str) {
        l.c("OtaPushHelper", "we get the resultCode: " + i9 + " and content: " + str);
    }

    @Override // com.heytap.mcssdk.callback.PushCallback
    public void onSetTags(int i9, List list) {
    }

    @Override // com.heytap.mcssdk.callback.PushCallback
    public void onSetUserAccounts(int i9, List list) {
    }

    @Override // com.heytap.mcssdk.callback.PushCallback
    public void onUnRegister(int i9) {
    }

    @Override // com.heytap.mcssdk.callback.PushCallback
    public void onUnsetAliases(int i9, List list) {
    }

    @Override // com.heytap.mcssdk.callback.PushCallback
    public void onUnsetTags(int i9, List list) {
    }

    @Override // com.heytap.mcssdk.callback.PushCallback
    public void onUnsetUserAccounts(int i9, List list) {
    }

    public fa.g q(String str, long j2) {
        HashMap map = (HashMap) this.f167b;
        Map map2 = (Map) map.get(str);
        if (map2 == null) {
            map2 = new HashMap();
            map.put(str, map2);
        }
        long jE = a.a.e(j2);
        fa.g gVar = (fa.g) map2.get(Long.valueOf(jE));
        if (gVar != null) {
            return gVar;
        }
        fa.g gVar2 = new fa.g();
        map2.put(Long.valueOf(jE), gVar2);
        return gVar2;
    }

    public boolean r(CharSequence charSequence, int i9, int i10, o oVar) {
        if (oVar.c == 0) {
            androidx.emoji2.text.c cVar = (androidx.emoji2.text.c) this.c;
            androidx.emoji2.text.flatbuffer.a aVarC = oVar.c();
            int iA = aVarC.a(8);
            if (iA != 0) {
                ((ByteBuffer) aVarC.d).getShort(iA + aVarC.f1381a);
            }
            cVar.getClass();
            ThreadLocal threadLocal = androidx.emoji2.text.c.f1549b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb2 = (StringBuilder) threadLocal.get();
            sb2.setLength(0);
            while (i9 < i10) {
                sb2.append(charSequence.charAt(i9));
                i9++;
            }
            TextPaint textPaint = cVar.f1550a;
            String string = sb2.toString();
            int i11 = u.e.f13210a;
            oVar.c = u.d.a(textPaint, string) ? 2 : 1;
        }
        return oVar.c == 2;
    }

    public boolean s(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String str2 = new SimpleDateFormat("yyyyMMdd", Locale.US).format(new Date());
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f167b;
        String str3 = (String) concurrentHashMap.get(str);
        if (str3 != null) {
            if (str3.equals(str2)) {
                return true;
            }
            j(str);
            return false;
        }
        try {
            String strC = w8.b.a((Context) this.c, "drs_sdk_storage").c("fc_date_" + str, null);
            if (TextUtils.isEmpty(strC)) {
                return false;
            }
            if (strC.equals(str2)) {
                concurrentHashMap.put(str, strC);
                com.oplus.drs.rom.sdk.comm.log.c.b("FlowControlManager", "appId=%s is under flow control until end of day=%s", str, str2);
                return true;
            }
            com.oplus.drs.rom.sdk.comm.log.c.e("FlowControlManager", "Flow control for appId=%s expired (triggered on %s, today is %s), clearing...", str, strC, str2);
            j(str);
            return false;
        } catch (Throwable th) {
            com.oplus.drs.rom.sdk.comm.log.c.c("FlowControlManager", androidx.view.e.D("isFlowControlActive failed for appId=", str), th, new Object[0]);
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x011c  */
    /* JADX WARN: Code duplicated, block: B:33:0x011e  */
    public hd.g t(String str, JSONObject jSONObject) {
        hd.g gVar;
        boolean zContains;
        boolean z10;
        boolean z11;
        boolean zContains2;
        boolean z12 = true;
        try {
            gVar = new hd.g(jSONObject);
        } catch (Exception e3) {
            e3.printStackTrace();
            gVar = new hd.g();
            gVar.c = "";
            gVar.d = "";
            gVar.f9665e = "";
            gVar.f9666f = "";
            gVar.f9667g = null;
            gVar.f9668h = null;
            gVar.f9664b = 2;
            gVar.f9669i = "";
        }
        hd.g gVar2 = gVar;
        l.c("OtaPushHelper", gVar2.toString());
        if ("queryEnterpriseOtaUpdate".equals((String) gVar2.c)) {
            return gVar2;
        }
        HashMap map = new HashMap();
        String str2 = (String) gVar2.f9666f;
        map.put(str2, g.v0(str2));
        l.h("OtaPushHelper", "pushVer is " + ((String) gVar2.f9666f), map);
        String str3 = (String) gVar2.c;
        String strP0 = g.p0((Context) this.f167b);
        HashMap map2 = new HashMap();
        map2.put(strP0, g.v0(strP0));
        l.h("OtaPushHelper", "expectVersionLocal: " + strP0, map2);
        String str4 = (String) gVar2.f9666f;
        if (TextUtils.isEmpty(strP0) || TextUtils.isEmpty(str4)) {
            l.c("OtaPushHelper", "the local or expectVersion is empty!!");
            zContains = false;
        } else {
            zContains = str4.contains(strP0.substring(0, strP0.lastIndexOf(".")));
        }
        if (zContains) {
            z10 = true;
        } else {
            String strI = ic.f.f9938f.i("new_shelf_version_path_array");
            HashMap map3 = new HashMap();
            map3.put(strI, g.v0(strI));
            l.h("OtaPushHelper", " sotaVersionPathLocal: " + strI, map3);
            String str5 = (String) gVar2.f9669i;
            if (TextUtils.isEmpty(strI) || TextUtils.isEmpty(str5)) {
                l.c("OtaPushHelper", "the local or expectSotaVersion is empty!!");
            } else {
                new ArrayList();
                try {
                    zContains2 = com.oplus.ota.shelf.g.v(strI).contains(str5);
                } catch (JSONException e10) {
                    l.c("OtaPushHelper", "parse sotaVersionPathList error " + e10);
                    zContains2 = false;
                }
                if (zContains2) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            }
            zContains2 = false;
            if (zContains2) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        if (!z10) {
            l.c("OtaPushHelper", "the expect version is not suit");
            ed.a.v((Context) this.f167b, 0, str3, 1);
            Context context = (Context) this.f167b;
            z(context, h(context, "CLIENT_FAIL", str, -40));
            return null;
        }
        Context context2 = (Context) this.f167b;
        String str6 = (String) gVar2.d;
        String str7 = hd.f.f9661a;
        ic.h hVar = new ic.h(context2, 0);
        String str8 = (String) hVar.l("", "openid_guid");
        if (TextUtils.isEmpty(str8)) {
            hd.f.a(context2);
            str8 = (String) hVar.l("", "openid_guid");
        }
        l.c("OtaPushHelper", "imeiLimit is " + str6 + " ,imeiLocal is " + str8);
        if (str6 != null) {
            if (!str6.isEmpty()) {
                if (!TextUtils.isEmpty(str8) && str8.length() >= 2) {
                    try {
                        String[] strArrSplit = str6.trim().split("-");
                        int i9 = Integer.parseInt(strArrSplit[0], 16);
                        int i10 = Integer.parseInt(strArrSplit[1], 16);
                        int i11 = Integer.parseInt(str8, 16);
                        if ((-1 != Integer.compare(i9, i10) || i9 > i11 || i11 > i10) && (i10 > i11 || i11 > i9)) {
                        }
                    } catch (NumberFormatException e11) {
                        e11.printStackTrace();
                    }
                }
                z11 = false;
            }
            z11 = true;
        } else {
            z11 = false;
        }
        if (!z11) {
            l.c("OtaPushHelper", "the imei code is not suit");
            ed.a.v((Context) this.f167b, 0, str3, 2);
            Context context3 = (Context) this.f167b;
            z(context3, h(context3, "CLIENT_FAIL", str, -50));
            return null;
        }
        String strZ = h.z();
        JSONArray jSONArray = (JSONArray) gVar2.f9667g;
        if (!jSONArray.toString().equals("[]")) {
            if (jSONArray.length() != 0) {
                int i12 = 0;
                while (true) {
                    if (i12 >= jSONArray.length()) {
                        z12 = false;
                        break;
                    }
                    if (((String) jSONArray.get(i12)).equalsIgnoreCase(strZ)) {
                        l.c("OtaPushHelper", "JSONArray: " + jSONArray.toString() + " oneIn: " + strZ);
                        break;
                    }
                    i12++;
                }
            } else {
                z12 = false;
                break;
            }
        }
        if (z12) {
            return gVar2;
        }
        l.c("OtaPushHelper", "the product name is not suit");
        ed.a.v((Context) this.f167b, 0, str3, 3);
        Context context4 = (Context) this.f167b;
        z(context4, h(context4, "CLIENT_FAIL", str, -60));
        return null;
    }

    public String toString() {
        int iLastIndexOf;
        switch (this.f166a) {
            case 7:
                StringBuilder sb2 = new StringBuilder("SendResult{code=");
                sb2.append((SendResult$Code) this.f167b);
                sb2.append(", msg=");
                return androidx.view.e.o(sb2, (String) this.c, '}');
            case 11:
                StringBuilder sb3 = new StringBuilder(128);
                sb3.append("LoaderManager{");
                sb3.append(Integer.toHexString(System.identityHashCode(this)));
                sb3.append(" in ");
                Object obj = this.f167b;
                String simpleName = obj.getClass().getSimpleName();
                if (simpleName.length() <= 0 && (iLastIndexOf = (simpleName = obj.getClass().getName()).lastIndexOf(46)) > 0) {
                    simpleName = simpleName.substring(iLastIndexOf + 1);
                }
                sb3.append(simpleName);
                sb3.append('{');
                sb3.append(Integer.toHexString(System.identityHashCode(obj)));
                sb3.append("}}");
                return sb3.toString();
            case 20:
                StringBuilder sb4 = new StringBuilder("SendResult{code=");
                sb4.append((com.oplus.drs.rom.sdk.comm.sender.SendResult$Code) this.f167b);
                sb4.append(", msg=");
                return androidx.view.e.o(sb4, (String) this.c, '}');
            default:
                return super.toString();
        }
    }

    public void u(String str) {
        if (TextUtils.isEmpty(str)) {
            com.oplus.drs.rom.sdk.comm.log.c.g("FlowControlManager", "markFlowControlTriggered: appId is empty", null, new Object[0]);
            return;
        }
        String str2 = new SimpleDateFormat("yyyyMMdd", Locale.US).format(new Date());
        try {
            w8.b.a((Context) this.c, "drs_sdk_storage").f("fc_date_" + str, str2);
            ((ConcurrentHashMap) this.f167b).put(str, str2);
            com.oplus.drs.rom.sdk.comm.log.c.g("FlowControlManager", "Flow control triggered for appId=%s, date=%s. IPC will be blocked until next day.", null, str, str2);
        } catch (Throwable th) {
            com.oplus.drs.rom.sdk.comm.log.c.c("FlowControlManager", androidx.view.e.D("markFlowControlTriggered failed for appId=", str), th, new Object[0]);
        }
    }

    public void w(String str) {
        com.oplus.otaui.web.js.h hVar = (com.oplus.otaui.web.js.h) this.c;
        hVar.f8348f.post(new com.oplus.otaui.web.js.f(this, str));
        ArrayMap arrayMap = (ArrayMap) this.f167b;
        arrayMap.put("isSuccess", "false");
        ed.a.H(hVar.f8345a, arrayMap);
    }

    public byte[] x() throws CharConversionException {
        String str = (String) this.c;
        try {
            String string = ((SharedPreferences) this.f167b).getString(str, null);
            if (string != null) {
                return hg.c.k(string);
            }
            throw new FileNotFoundException("can't read keyset; the pref value " + str + " does not exist");
        } catch (ClassCastException | IllegalArgumentException unused) {
            throw new CharConversionException(dc.a.u("can't read keyset; the pref value ", str, " is not a valid hex string"));
        }
    }

    public /* synthetic */ d(int i9, Object obj, Object obj2) {
        this.f166a = i9;
        this.f167b = obj;
        this.c = obj2;
    }

    public /* synthetic */ d(Context context, int i9) {
        this.f166a = i9;
        this.c = null;
        this.f167b = context;
    }

    public /* synthetic */ d(Object obj, int i9, Object obj2, boolean z10) {
        this.f166a = i9;
        this.c = obj;
        this.f167b = obj2;
    }

    public d() {
        this.f166a = 8;
        this.f167b = new HashMap();
        this.c = new AtomicBoolean(false);
    }

    public d(y yVar, y0 store) {
        i0.a aVar;
        this.f166a = 11;
        this.f167b = yVar;
        kotlin.jvm.internal.j.g(store, "store");
        h0.a defaultCreationExtras = h0.a.f9362b;
        kotlin.jvm.internal.j.g(defaultCreationExtras, "defaultCreationExtras");
        String canonicalName = i0.a.class.getCanonicalName();
        if (canonicalName != null) {
            String key = "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(canonicalName);
            kotlin.jvm.internal.j.g(key, "key");
            HashMap map = store.f1862a;
            w0 w0Var = (w0) map.get(key);
            if (!i0.a.class.isInstance(w0Var)) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.putAll(defaultCreationExtras.f9363a);
                linkedHashMap.put(x0.f1861b, key);
                try {
                    aVar = new i0.a();
                } catch (AbstractMethodError unused) {
                    aVar = new i0.a();
                }
                w0Var = aVar;
                w0 w0Var2 = (w0) map.put(key, w0Var);
                if (w0Var2 != null) {
                    w0Var2.a();
                }
            } else if (w0Var == null) {
                throw new NullPointerException("null cannot be cast to non-null type T of androidx.lifecycle.ViewModelProvider.get");
            }
            this.c = (i0.a) w0Var;
            return;
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    public d(Context context) {
        this.f166a = 21;
        this.f167b = new ConcurrentHashMap();
        Context applicationContext = context.getApplicationContext();
        this.c = applicationContext != null ? applicationContext : context;
    }

    public d(Context context, String str, String str2) {
        this.f166a = 10;
        this.c = str;
        Context applicationContext = context.getApplicationContext();
        if (str2 == null) {
            this.f167b = PreferenceManager.getDefaultSharedPreferences(applicationContext);
        } else {
            this.f167b = applicationContext.getSharedPreferences(str2, 0);
        }
    }

    public d(cb.a aVar, i6.e eVar, androidx.emoji2.text.c cVar) {
        this.f166a = 2;
        this.f167b = aVar;
        this.c = cVar;
    }

    public d(ViewPager viewPager) {
        this.f166a = 15;
        this.c = viewPager;
        this.f167b = new Rect();
    }

    public d(CardView cardView) {
        this.f166a = 12;
        this.c = cardView;
    }
}
