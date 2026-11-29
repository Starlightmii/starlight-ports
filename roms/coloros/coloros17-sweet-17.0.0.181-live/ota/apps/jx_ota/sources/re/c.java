package re;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Environment;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.security.keystore.KeyGenParameterSpec;
import android.util.Base64;
import android.util.Log;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import androidx.core.view.t0;
import com.allawn.cryptography.security.cert.Constant;
import com.allawn.cryptography.util.KeyUtil;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader$ParseException;
import com.heytap.msp.okipc.server.IPCServer;
import com.heytap.msp.okipc.server.routing.Route;
import com.oplus.drs.base.ChannelMode;
import com.oplus.drs.base.concurrent.DeviceTier;
import com.oplus.drs.core.model.OTrackEvent;
import com.oplus.drs.core.model.TrackType;
import com.oplus.drs.core.net.util.SerializationMode$Mode;
import com.oplus.drs.core.upload.executor.FailureScenarioClassifier$FailureScenario;
import com.oplus.drs.rom.sdk.comm.strategy.IpcFailoverManager;
import com.oplus.nearx.protobuff.wire.h;
import com.oplus.ota.db.OtaConnectHelper;
import com.oppo.obus.common.configmetadata.core.exception.ProtobufDeserializationException;
import com.oppo.obus.common.configmetadata.core.exception.ProtobufSerializationException;
import com.platform.usercenter.network.header.UCHeaderHelperV2;
import com.support.appcompat.R$dimen;
import ec.g;
import ic.f;
import java.io.EOFException;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.ProtocolException;
import java.net.SocketTimeoutException;
import java.net.URLEncoder;
import java.net.UnknownHostException;
import java.nio.charset.StandardCharsets;
import java.security.KeyStore;
import java.security.cert.CertificateException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.zip.ZipException;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.collections.p;
import kotlin.jvm.internal.j;
import kotlin.reflect.w;
import kotlin.time.DurationUnit;
import n8.l;
import o9.e;
import okhttp3.Protocol;
import okio.Buffer;
import okio.ByteString;
import org.json.JSONException;
import org.json.JSONObject;
import v8.d;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static HashMap f12808a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f12809b;
    public static volatile j8.c c;
    public static volatile j8.b d;

    public static final ByteString A(h forEachTag, sf.b bVar) {
        j.h(forEachTag, "$this$forEachTag");
        long jC = forEachTag.c();
        while (true) {
            int iF = forEachTag.f();
            if (iF == -1) {
                forEachTag.d(jC);
                return ByteString.EMPTY;
            }
            bVar.invoke(Integer.valueOf(iF));
        }
    }

    public static SerializationMode$Mode B() {
        boolean z10;
        boolean z11;
        boolean z12 = x8.b.f13591k;
        boolean z13 = true;
        try {
            ChannelMode channelMode = q8.a.c;
            z10 = channelMode == ChannelMode.STANDALONE;
            d.e("SerializationMode", "checkStaticStandaloneMode: " + z10 + " (channelMode=" + channelMode + ")");
        } catch (Exception e3) {
            d.k("SerializationMode", "Failed to check static standalone mode: " + e3.getMessage());
            z10 = false;
        }
        try {
            Context context = q8.a.f12647a;
            if (context == null) {
                d.e("SerializationMode", "DrsRuntime.context() is null, skip runtime failover check");
                z11 = false;
            } else {
                TrackType trackType = TrackType.DCS;
                Object obj = TrackType.class.getField("OBUS").get(null);
                AtomicInteger atomicInteger = IpcFailoverManager.f7721a;
                Object objInvoke = IpcFailoverManager.class.getMethod("isForceStandaloneActive", Context.class, TrackType.class).invoke(null, context, obj);
                z11 = objInvoke != null && ((Boolean) objInvoke).booleanValue();
                d.e("SerializationMode", "checkRuntimeFailoverMode: " + z11);
            }
        } catch (Exception e10) {
            d.e("SerializationMode", "Failed to check runtime failover mode: " + e10.getMessage());
        }
        if (!z10 && !z11) {
            z13 = false;
        }
        d.e("SerializationMode", "isStandaloneMode: " + z13 + " (static=" + z10 + ", runtimeFailover=" + z11 + ")");
        SerializationMode$Mode serializationMode$Mode = (z12 && z13) ? SerializationMode$Mode.JSON : SerializationMode$Mode.PROTOBUF;
        d.e("SerializationMode", "getCurrentMode: " + serializationMode$Mode + " (forceJson=" + z12 + ", isStandalone=" + z13 + ")");
        return serializationMode$Mode;
    }

    public static void D(Context context) {
        int i9;
        Route routePath = new Route().path("/track", new p9.a(5)).path("/getSwitchConfig", new p9.a(2)).path("/getIpcFreq", new p9.a(3)).path("/getEventRules", new p9.a(0)).path("/reportException", new p9.a(1)).path("/getServerTime", new p9.a(4)).path("/trackRt", new p9.b());
        IPCServer eventListener = IPCServer.getInstance().setEventListener(new o9.a());
        if (e.f12024a == null) {
            synchronized (e.class) {
                try {
                    if (e.f12024a == null) {
                        DeviceTier deviceTier = r8.e.f12779a;
                        int i10 = o9.c.f12023a[deviceTier.ordinal()];
                        if (i10 != 1) {
                            i9 = i10 == 2 ? 3 : 2;
                        } else {
                            i9 = 1;
                        }
                        e.f12025b = i9;
                        d.j("IPC_EXECUTOR", "IPCExecutor created: deviceTier=" + deviceTier + ", corePoolSize=" + i9 + ", maxPoolSize=" + i9 + ", queue=unbounded, keepAliveTime=30s");
                        e.f12024a = new o9.b(i9, i9, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new com.oplus.drs.rom.sdk.comm.util.d(2), new o9.d());
                        e.f12024a.allowCoreThreadTimeOut(true);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        eventListener.start(context, routePath, e.f12024a);
    }

    public static int E(Context context) {
        ArrayList arrayList = dd.a.f8590a;
        String str = hd.e.f9659a;
        if (!"mounted".equals(Environment.getExternalStorageState())) {
            l.c("OTAStrategy", "install condition:mounted failure");
            return 2;
        }
        if (!f.f9938f.c("is_local_update", false)) {
            String strM = hd.e.m();
            long jF = (strM == null || strM.equals("")) ? hd.e.f(hd.e.m()) : hd.e.f(strM);
            l.c("OTAStrategy", "needDataSpace: 0 dataFreeSpace: " + jF);
            if (jF <= 0) {
                return 3;
            }
            if (dd.a.V(context) && !g.m()) {
                l.g("OTAStrategy", "ota low power, skip install");
                return 1;
            }
        }
        return 4;
    }

    public static boolean F() {
        return "Dalvik".equals(System.getProperty("java.vm.name"));
    }

    public static boolean G(FailureScenarioClassifier$FailureScenario failureScenarioClassifier$FailureScenario) {
        if (failureScenarioClassifier$FailureScenario == null) {
            return false;
        }
        int i9 = la.a.f11415a[failureScenarioClassifier$FailureScenario.ordinal()];
        return i9 == 1 || i9 == 2 || i9 == 3 || i9 == 4 || i9 == 5;
    }

    public static boolean H(Throwable th) {
        if ((th instanceof SSLPeerUnverifiedException) || (th instanceof CertificateException)) {
            return true;
        }
        String strL = L(th);
        if (strL != null) {
            return strL.contains(Constant.SP_CERT) || strL.contains("certificate") || strL.contains("trust") || strL.contains("certpathvalidator") || strL.contains("expired") || strL.contains("hostname") || strL.contains("verify") || strL.contains("pinning");
        }
        Throwable cause = th.getCause();
        return (cause == null || cause == th || !H(cause)) ? false : true;
    }

    public static boolean I(Context context) {
        boolean zM = g.m();
        if (!zM) {
            int iE = f.f9938f.e(-1, "update_state");
            ArrayList arrayList = new ArrayList();
            arrayList.add(-1);
            arrayList.add(0);
            arrayList.add(15);
            arrayList.add(16);
            arrayList.add(35);
            arrayList.add(10);
            int iE2 = oc.a.e(context);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(-1);
            arrayList2.add(0);
            l.c("OTAStrategy", "isNoneLocalUpdateDisabled otaState = " + iE + " ,enterpriseState = " + iE2);
            return (arrayList.contains(Integer.valueOf(iE)) && arrayList2.contains(Integer.valueOf(iE2))) ? false : true;
        }
        int iE3 = f.f9938f.e(-1, "update_state");
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(-1);
        arrayList3.add(0);
        arrayList3.add(15);
        arrayList3.add(16);
        arrayList3.add(35);
        arrayList3.add(10);
        int iE4 = oc.a.e(context);
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(-1);
        arrayList4.add(0);
        int iU = g.u(context);
        int iCallGetUpdateEngineState = OtaConnectHelper.callGetUpdateEngineState(context);
        boolean z10 = iCallGetUpdateEngineState != 0;
        boolean zS = g.s();
        StringBuilder sbT = androidx.view.e.t("isLocalUpdateDisabled otaState = ", iE3, " ,lastInstallFlag = ", iU, " ,isSupportABUpdate = ");
        sbT.append(zM);
        sbT.append(" ,isUpdateEngineRunning = ");
        sbT.append(z10);
        sbT.append(" ,isMerging = ");
        sbT.append(zS);
        sbT.append(" ,enterpriseState = ");
        sbT.append(iE4);
        sbT.append(" ,updateEngineState = ");
        sbT.append(iCallGetUpdateEngineState);
        l.c("OTAStrategy", sbT.toString());
        if (arrayList3.contains(Integer.valueOf(iE3)) && arrayList4.contains(Integer.valueOf(iE4)) && !zS) {
            return !(iU == 20 || iU == 0) || z10;
        }
        return true;
    }

    public static boolean J(Throwable th) {
        String strL = L(th);
        if (strL == null) {
            return false;
        }
        return strL.contains("temporary failure in name resolution") || strL.contains("try again") || strL.contains("eai_again");
    }

    public static boolean K(Throwable th) {
        String strL = L(th);
        if (strL == null) {
            return false;
        }
        return strL.contains("connection reset") || strL.contains("broken pipe") || strL.contains("unexpected end of stream") || strL.contains("unexpected eof") || strL.contains("software caused connection abort") || strL.contains("read error") || strL.contains("write error");
    }

    public static String L(Throwable th) {
        String message = th.getMessage();
        if (message != null && !message.isEmpty()) {
            return message.toLowerCase();
        }
        Throwable cause = th.getCause();
        if (cause == null || cause == th) {
            return null;
        }
        return L(cause);
    }

    public static void M(InputConnection inputConnection, EditorInfo editorInfo, TextView textView) {
        if (inputConnection == null || editorInfo.hintText != null) {
            return;
        }
        for (ViewParent parent = textView.getParent(); parent instanceof View; parent = parent.getParent()) {
        }
    }

    public static final boolean O(String method) {
        j.g(method, "method");
        return (method.equals("GET") || method.equals("HEAD")) ? false : true;
    }

    public static boolean P(int i9, Parcel parcel) {
        l0(parcel, i9, 4);
        return parcel.readInt() != 0;
    }

    public static IBinder Q(int i9, Parcel parcel) {
        int iU = U(i9, parcel);
        int iDataPosition = parcel.dataPosition();
        if (iU == 0) {
            return null;
        }
        IBinder strongBinder = parcel.readStrongBinder();
        parcel.setDataPosition(iDataPosition + iU);
        return strongBinder;
    }

    public static int R(int i9, Parcel parcel) {
        l0(parcel, i9, 4);
        return parcel.readInt();
    }

    public static long S(int i9, Parcel parcel) {
        l0(parcel, i9, 8);
        return parcel.readLong();
    }

    public static Long T(int i9, Parcel parcel) {
        int iU = U(i9, parcel);
        if (iU == 0) {
            return null;
        }
        m0(parcel, iU, 8);
        return Long.valueOf(parcel.readLong());
    }

    public static int U(int i9, Parcel parcel) {
        return (i9 & (-65536)) != -65536 ? (char) (i9 >> 16) : parcel.readInt();
    }

    public static final void V(h readUnknownField) {
        j.h(readUnknownField, "$this$readUnknownField");
    }

    public static void W(String str, List list) {
        String str2;
        if (list.isEmpty()) {
            return;
        }
        fa.f fVarP = s4.a.p();
        if (fVarP == null) {
            StringBuilder sbV = androidx.view.e.v("Backpressure blocked: reason=", str, ", count=");
            sbV.append(list.size());
            d.k("ReconciliationRecorderExt", sbV.toString());
            return;
        }
        HashMap map = new HashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            OTrackEvent oTrackEvent = (OTrackEvent) it.next();
            if (oTrackEvent != null && (str2 = oTrackEvent.app_id) != null && !str2.isEmpty() && fVarP.o(str2) && !map.containsKey(str2)) {
                map.put(str2, Long.valueOf(oTrackEvent.event_time));
            }
        }
        String str3 = "quota_app_exceeded".equals(str) ? "QUOTA_APP_EXCEEDED" : ("quota_global_exceeded".equals(str) || "quota_exceeded".equals(str)) ? "QUOTA_GLOBAL_EXCEEDED" : "QUEUE_FULL";
        for (Map.Entry entry : map.entrySet()) {
            fVarP.c((String) entry.getKey(), ((Long) entry.getValue()).longValue(), str3);
        }
        StringBuilder sbV2 = androidx.view.e.v("Backpressure blocked recorded: reason=", str, ", count=");
        sbV2.append(list.size());
        d.j("ReconciliationRecorderExt", sbV2.toString());
    }

    public static void X(String str, String str2) {
        try {
            String strZ = z(str);
            if (strZ != null && !strZ.isEmpty()) {
                fa.f fVarP = s4.a.p();
                if (fVarP != null && fVarP.o(strZ)) {
                    String str3 = "quota_global_exceeded".equals(str2) ? "QUOTA_GLOBAL_EXCEEDED" : "QUEUE_FULL";
                    fVarP.c(strZ, System.currentTimeMillis(), str3);
                    d.j("ReconciliationRecorderExt", "Fast backpressure blocked recorded: appId=" + strZ + ", reason=" + str3);
                    return;
                }
                return;
            }
            d.k("ReconciliationRecorderExt", "Fast backpressure blocked, cannot extract appId, reason=".concat(str2));
        } catch (Throwable th) {
            d.d(5, "ReconciliationRecorderExt", "recordFastBackpressureBlockedSafe error", th);
        }
    }

    public static void Y(n9.a aVar) {
        HashMap map;
        StringBuilder sb2 = new StringBuilder("[");
        sb2.append(aVar.f11880a);
        sb2.append("] FilterResult: dropByRule=");
        sb2.append(aVar.f11889l);
        sb2.append(", dropBySample=");
        sb2.append(aVar.f11890m);
        sb2.append(", dropByInvalid=0, passed=");
        sb2.append(aVar.c() ? aVar.d.size() : aVar.f11881b.size());
        d.j("ReconciliationRecorderExt", sb2.toString());
        fa.f fVarP = s4.a.p();
        if (fVarP == null || (map = aVar.f11891n) == null || map.isEmpty()) {
            return;
        }
        long jCurrentTimeMillis = aVar.f11892o;
        if (jCurrentTimeMillis <= 0) {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        long j2 = jCurrentTimeMillis;
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            if (fVarP.o(str)) {
                for (Map.Entry entry2 : ((Map) entry.getValue()).entrySet()) {
                    String str2 = (String) entry2.getKey();
                    int iIntValue = ((Integer) entry2.getValue()).intValue();
                    if (iIntValue > 0) {
                        fVarP.h(iIntValue, j2, str, str2);
                    }
                }
            }
        }
    }

    public static void Z(String str) {
        try {
            String strZ = z(str);
            if (strZ != null && !strZ.isEmpty()) {
                fa.f fVarP = s4.a.p();
                if (fVarP != null && fVarP.o(strZ)) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    fVarP.e(1, jCurrentTimeMillis, strZ);
                    fVarP.q(1, jCurrentTimeMillis, strZ, "JSON_PARSE_ERROR");
                    d.j("ReconciliationRecorderExt", "JSON parse failed recorded: appId=".concat(strZ));
                    return;
                }
                return;
            }
            d.k("ReconciliationRecorderExt", "JSON parse failed, cannot extract appId");
        } catch (Throwable th) {
            d.d(5, "ReconciliationRecorderExt", "recordJsonParseFailedSafe error", th);
        }
    }

    public static boolean a() {
        ArrayList arrayList = dd.a.f8590a;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(7);
        arrayList2.add(30);
        arrayList2.add(32);
        arrayList2.add(33);
        arrayList2.add(6);
        boolean zC = f.f9938f.c("is_local_update", false);
        int iE = f.f9938f.e(-1, "update_state");
        l.c("OTAStrategy", "allowLocalUpdateReChoice isLocalUpdate = " + zC + " ,otaState = " + iE);
        return zC && arrayList2.contains(Integer.valueOf(iE));
    }

    public static void a0(n9.a aVar, String str, long j2, com.oplus.drs.core.ingest.step.g gVar) {
        if (str == null) {
            return;
        }
        String strName = gVar != null ? gVar.f7486a.name() : "null";
        String str2 = gVar != null ? gVar.f7487b : null;
        StringBuilder sb2 = new StringBuilder("[");
        dc.a.s(sb2, aVar.f11880a, "] Step=", str, ", duration=");
        sb2.append(j2);
        sb2.append("ms, action=");
        sb2.append(strName);
        sb2.append(", reason=");
        if (str2 == null) {
            str2 = "-";
        }
        sb2.append(str2);
        sb2.append(", remaining=");
        sb2.append(aVar.f11881b.size());
        sb2.append(", dropByRule=");
        sb2.append(aVar.f11889l);
        sb2.append(", dropBySample=");
        sb2.append(aVar.f11890m);
        sb2.append(", dropByInvalid=0");
        d.j("ReconciliationRecorderExt", sb2.toString());
    }

    public static ArrayList b(List protocols) {
        j.g(protocols, "protocols");
        ArrayList arrayList = new ArrayList();
        for (Object obj : protocols) {
            if (((Protocol) obj) != Protocol.HTTP_1_0) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(p.u0(arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((Protocol) it.next()).getProtocol());
        }
        return arrayList2;
    }

    public static void b0(n9.a aVar, String str, Exception exc) {
        if (str == null) {
            return;
        }
        String message = exc.getMessage();
        StringBuilder sb2 = new StringBuilder("[");
        dc.a.s(sb2, aVar.f11880a, "] Step=", str, " ERROR: ");
        sb2.append(message);
        sb2.append(", remaining=");
        sb2.append(aVar.f11881b.size());
        d.d(5, "ReconciliationRecorderExt", sb2.toString(), exc);
    }

    public static HashMap c() {
        HashMap map = new HashMap();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("country", com.platform.account.net.utils.b.d());
            jSONObject.put("maskRegion", com.platform.account.net.utils.b.l());
            jSONObject.put("timeZone", Calendar.getInstance().getTimeZone().getID());
            jSONObject.put("locale", Locale.getDefault().toString());
            map.put(UCHeaderHelperV2.HeaderXContext.X_CONTEXT, URLEncoder.encode(jSONObject.toString(), UCHeaderHelperV2.UTF_8));
        } catch (UnsupportedEncodingException | JSONException e3) {
            ne.a.a("UCHeaderHelperV2", e3.toString());
        }
        return map;
    }

    public static void c0(r9.b bVar, String str) {
        fa.f fVarP;
        try {
            String strA = bVar.a();
            if (strA != null && !strA.isEmpty() && (fVarP = s4.a.p()) != null && fVarP.o(strA)) {
                fVarP.q(1, bVar.c(), strA, str);
            }
        } catch (Throwable th) {
            d.d(5, "ReconciliationRecorderExt", "recordValidationFailedSafe error", th);
        }
    }

    public static synchronized HashMap d(Context context, me.a aVar) {
        if (aVar == null) {
            try {
                aVar = new te.a(25);
            } catch (Throwable th) {
                throw th;
            }
        }
        HashMap map = f12808a;
        if (map == null || map.size() == 0) {
            HashMap map2 = new HashMap();
            f12808a = map2;
            map2.putAll(b.a(context));
            f12808a.putAll(c());
            f12808a.putAll(u4.d.k());
            f12808a.putAll(s4.a.c(context));
        }
        f12808a.putAll(v6.a.e(context, aVar));
        f12808a.put("accept-language", com.platform.account.net.utils.b.f());
        f12808a.put(UCHeaderHelperV2.X_SAFETY, w.q(context, aVar));
        f12808a.putAll(e.g(context, aVar));
        f12808a.put(UCHeaderHelperV2.X_OP_UPGRADE, "true");
        return f12808a;
    }

    public static Pair d0(String str, byte[] bArr) {
        try {
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            SecretKey secretKeyG0 = g0(str);
            if (secretKeyG0 == null) {
                return null;
            }
            cipher.init(1, secretKeyG0);
            return new Pair(Base64.encodeToString(cipher.doFinal(bArr), 2), Base64.encodeToString(cipher.getIV(), 2));
        } catch (Exception e3) {
            s4.a.N("1018", e3);
            return null;
        } catch (InstantiationError unused) {
            Log.e("IDHelper", "1092");
            return null;
        }
    }

    public static int e(int i9, int i10, int i11) {
        float f3 = i11 * 0.3731f;
        return i9 + ((int) (((double) (i10 * f3)) / Math.sqrt((f3 * f3) + (i10 * i10))));
    }

    public static SecretKey e0(String str) {
        try {
            Log.e("IDHelper", "generateSecretKey, alias:" + str);
            KeyGenerator keyGenerator = KeyGenerator.getInstance(KeyUtil.AES, "AndroidKeyStore");
            keyGenerator.init(new KeyGenParameterSpec.Builder(str, 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").build());
            return keyGenerator.generateKey();
        } catch (Exception e3) {
            s4.a.N("1017", e3);
            return null;
        }
    }

    public static int f(int i9, int i10, int i11) {
        return (int) ((((1.0f - Math.min((Math.abs(i10) * 1.0f) / i11, 1.0f)) * i9) / 5.0f) * 2.0f);
    }

    public static byte[] f0(String str, String str2, String str3) {
        try {
            byte[] bArrDecode = Base64.decode(str2, 2);
            byte[] bArrDecode2 = Base64.decode(str3, 2);
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            GCMParameterSpec gCMParameterSpec = new GCMParameterSpec(128, bArrDecode2);
            SecretKey secretKeyG0 = g0(str);
            if (secretKeyG0 == null) {
                return null;
            }
            cipher.init(2, secretKeyG0, gCMParameterSpec);
            return cipher.doFinal(bArrDecode);
        } catch (Exception e3) {
            s4.a.N("1015", e3);
            return null;
        } catch (InstantiationError unused) {
            Log.e("IDHelper", "1093");
            return null;
        }
    }

    public static void g(String str, boolean z10) {
        if (!z10) {
            throw new IllegalArgumentException(str);
        }
    }

    public static SecretKey g0(String str) {
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            KeyStore.Entry entry = keyStore.getEntry(str, null);
            SecretKey secretKey = entry != null ? ((KeyStore.SecretKeyEntry) entry).getSecretKey() : null;
            return secretKey == null ? e0(str) : secretKey;
        } catch (Exception e3) {
            s4.a.N("1016", e3);
            return null;
        }
    }

    public static void h(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static void h0(View view) {
        if (view == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-2, -2);
        } else {
            layoutParams.width = -2;
            layoutParams.height = -2;
        }
        view.setLayoutParams(layoutParams);
        int dimensionPixelOffset = view.getContext().getResources().getDimensionPixelOffset(R$dimen.text_ripple_bg_padding_vertical);
        int dimensionPixelOffset2 = view.getContext().getResources().getDimensionPixelOffset(R$dimen.text_ripple_bg_padding_horizontal);
        view.setPadding(dimensionPixelOffset2, dimensionPixelOffset, dimensionPixelOffset2, dimensionPixelOffset);
        s2.b bVar = new s2.b(view.getContext());
        bVar.f12942h = 1;
        bVar.setRadius(-1);
        view.setBackground(bVar);
        view.setForceDarkAllowed(false);
        if (t0.c(view) == null) {
            t0.j(view, new com.google.android.material.datepicker.l(3));
        }
    }

    public static FailureScenarioClassifier$FailureScenario i(int i9, int i10, Exception exc, boolean z10) {
        FailureScenarioClassifier$FailureScenario failureScenarioClassifier$FailureScenarioJ;
        FailureScenarioClassifier$FailureScenario failureScenarioClassifier$FailureScenario;
        if (z10 && i9 > 0) {
            return k(i9);
        }
        if (i10 > 0) {
            return k(i10);
        }
        if (i9 > 0) {
            if (i9 == 1 || i9 == 2) {
                d.e("FailureScenarioClassifier", "Local result code " + i9 + " → REQUEST_BUILD_FAILED");
                failureScenarioClassifier$FailureScenario = FailureScenarioClassifier$FailureScenario.REQUEST_BUILD_FAILED;
            } else if (i9 == 3) {
                d.e("FailureScenarioClassifier", "Local result code OUTPUT_JSON_ERROR → APP_DATA_INVALID");
                failureScenarioClassifier$FailureScenario = FailureScenarioClassifier$FailureScenario.APP_DATA_INVALID;
            } else if (i9 != 5) {
                failureScenarioClassifier$FailureScenario = FailureScenarioClassifier$FailureScenario.UNKNOWN;
            } else {
                d.e("FailureScenarioClassifier", "Local result code NO_NETWORK → NO_NETWORK");
                failureScenarioClassifier$FailureScenario = FailureScenarioClassifier$FailureScenario.NO_NETWORK;
            }
            if (failureScenarioClassifier$FailureScenario != FailureScenarioClassifier$FailureScenario.UNKNOWN && (i9 != 4 || exc == null)) {
                return failureScenarioClassifier$FailureScenario;
            }
        }
        if (exc != null && (failureScenarioClassifier$FailureScenarioJ = j(exc)) != FailureScenarioClassifier$FailureScenario.UNKNOWN) {
            return failureScenarioClassifier$FailureScenarioJ;
        }
        if (i9 != 4) {
            return FailureScenarioClassifier$FailureScenario.UNKNOWN;
        }
        d.e("FailureScenarioClassifier", "Local result code NETWORK_ERROR without classified exception → TRANSIENT_CONNECTION_FAILURE");
        return FailureScenarioClassifier$FailureScenario.TRANSIENT_CONNECTION_FAILURE;
    }

    public static void i0(int i9, Parcel parcel) {
        parcel.setDataPosition(parcel.dataPosition() + U(i9, parcel));
    }

    public static FailureScenarioClassifier$FailureScenario j(Throwable th) {
        FailureScenarioClassifier$FailureScenario failureScenarioClassifier$FailureScenarioJ;
        if (th == null) {
            return FailureScenarioClassifier$FailureScenario.UNKNOWN;
        }
        if (th instanceof UnknownHostException) {
            if (J(th)) {
                d.e("FailureScenarioClassifier", "UnknownHostException (temporary DNS failure) → DNS_TEMPORARY_FAILURE");
                return FailureScenarioClassifier$FailureScenario.DNS_TEMPORARY_FAILURE;
            }
            d.e("FailureScenarioClassifier", "UnknownHostException (host unresolved) → HOST_UNRESOLVABLE");
            return FailureScenarioClassifier$FailureScenario.HOST_UNRESOLVABLE;
        }
        if ((th instanceof SSLPeerUnverifiedException) || (th instanceof CertificateException)) {
            d.e("FailureScenarioClassifier", "SSL peer/certificate error → CERTIFICATE_INVALID: ".concat(th.getClass().getSimpleName()));
            return FailureScenarioClassifier$FailureScenario.CERTIFICATE_INVALID;
        }
        if (th instanceof SSLHandshakeException) {
            if (H(th)) {
                d.e("FailureScenarioClassifier", "SSLHandshakeException with certificate/trust issue → CERTIFICATE_INVALID");
                return FailureScenarioClassifier$FailureScenario.CERTIFICATE_INVALID;
            }
            if (K(th)) {
                d.e("FailureScenarioClassifier", "SSLHandshakeException with transient transport issue → TRANSIENT_CONNECTION_FAILURE");
                return FailureScenarioClassifier$FailureScenario.TRANSIENT_CONNECTION_FAILURE;
            }
            d.e("FailureScenarioClassifier", "SSLHandshakeException without certificate evidence → TRANSIENT_CONNECTION_FAILURE");
            return FailureScenarioClassifier$FailureScenario.TRANSIENT_CONNECTION_FAILURE;
        }
        if (th instanceof SSLException) {
            if (H(th)) {
                d.e("FailureScenarioClassifier", "SSLException with certificate/trust issue → CERTIFICATE_INVALID");
                return FailureScenarioClassifier$FailureScenario.CERTIFICATE_INVALID;
            }
            if (K(th)) {
                d.e("FailureScenarioClassifier", "SSLException with transient transport issue → TRANSIENT_CONNECTION_FAILURE");
                return FailureScenarioClassifier$FailureScenario.TRANSIENT_CONNECTION_FAILURE;
            }
        }
        if (th instanceof SocketTimeoutException) {
            d.e("FailureScenarioClassifier", "SocketTimeoutException → TRANSIENT_CONNECTION_FAILURE");
            return FailureScenarioClassifier$FailureScenario.TRANSIENT_CONNECTION_FAILURE;
        }
        if ((th instanceof ProtocolException) || (th instanceof EOFException) || (th instanceof ZipException)) {
            d.e("FailureScenarioClassifier", th.getClass().getSimpleName().concat(" → TRANSIENT_CONNECTION_FAILURE"));
            return FailureScenarioClassifier$FailureScenario.TRANSIENT_CONNECTION_FAILURE;
        }
        if ((th instanceof ProtobufSerializationException) || (th instanceof IllegalArgumentException)) {
            d.e("FailureScenarioClassifier", th.getClass().getSimpleName().concat(" → REQUEST_BUILD_FAILED"));
            return FailureScenarioClassifier$FailureScenario.REQUEST_BUILD_FAILED;
        }
        if ((th instanceof ProtobufDeserializationException) || (th instanceof JSONException)) {
            d.e("FailureScenarioClassifier", th.getClass().getSimpleName().concat(" → APP_DATA_INVALID"));
            return FailureScenarioClassifier$FailureScenario.APP_DATA_INVALID;
        }
        if (!(th instanceof IOException)) {
            Throwable cause = th.getCause();
            if (cause != null && cause != th) {
                return j(cause);
            }
            d.e("FailureScenarioClassifier", "Unknown exception: " + th.getClass().getName() + " → UNKNOWN");
            return FailureScenarioClassifier$FailureScenario.UNKNOWN;
        }
        Throwable cause2 = th.getCause();
        if (cause2 != null && (failureScenarioClassifier$FailureScenarioJ = j(cause2)) != FailureScenarioClassifier$FailureScenario.UNKNOWN) {
            return failureScenarioClassifier$FailureScenarioJ;
        }
        String strL = L(th);
        if (strL != null) {
            if (strL.contains("connection refused") || strL.contains("connect failed") || strL.contains("econnrefused")) {
                d.e("FailureScenarioClassifier", "Connection refused → CONNECTION_REFUSED");
                return FailureScenarioClassifier$FailureScenario.CONNECTION_REFUSED;
            }
            if (strL.contains("connection reset") || strL.contains("econnreset") || strL.contains("broken pipe") || strL.contains("epipe")) {
                d.e("FailureScenarioClassifier", "Connection reset → TRANSIENT_CONNECTION_FAILURE");
                return FailureScenarioClassifier$FailureScenario.TRANSIENT_CONNECTION_FAILURE;
            }
            if (strL.contains("network is unreachable") || strL.contains("enetunreach") || strL.contains("no route to host") || strL.contains("ehostunreach")) {
                d.e("FailureScenarioClassifier", "Network unreachable / no route to host → NO_NETWORK");
                return FailureScenarioClassifier$FailureScenario.NO_NETWORK;
            }
        }
        return FailureScenarioClassifier$FailureScenario.TRANSIENT_CONNECTION_FAILURE;
    }

    public static int j0(Parcel parcel) {
        int i9 = parcel.readInt();
        int iU = U(i9, parcel);
        char c4 = (char) i9;
        int iDataPosition = parcel.dataPosition();
        if (c4 != 20293) {
            throw new SafeParcelReader$ParseException("Expected object header. Got 0x".concat(String.valueOf(Integer.toHexString(i9))), parcel);
        }
        int i10 = iU + iDataPosition;
        if (i10 >= iDataPosition && i10 <= parcel.dataSize()) {
            return i10;
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(iDataPosition).length() + 32 + String.valueOf(i10).length());
        sb2.append("Size read is invalid start=");
        sb2.append(iDataPosition);
        sb2.append(" end=");
        sb2.append(i10);
        throw new SafeParcelReader$ParseException(sb2.toString(), parcel);
    }

    public static FailureScenarioClassifier$FailureScenario k(int i9) {
        if (i9 == 200) {
            return FailureScenarioClassifier$FailureScenario.UNKNOWN;
        }
        if (i9 == 404 || i9 == 432 || i9 == 536) {
            d.e("FailureScenarioClassifier", "HTTP " + i9 + " → APP_ID_REJECTED");
            return FailureScenarioClassifier$FailureScenario.APP_ID_REJECTED;
        }
        if (i9 == 400 || i9 == 401 || i9 == 403 || i9 == 405 || i9 == 502 || i9 == 408 || i9 == 409) {
            d.e("FailureScenarioClassifier", "HTTP " + i9 + " → GATEWAY_FAILURE");
            return FailureScenarioClassifier$FailureScenario.GATEWAY_FAILURE;
        }
        if (i9 != 413 && i9 != 999 && i9 != 430 && i9 != 431) {
            switch (i9) {
                case 433:
                case 434:
                case 435:
                    break;
                default:
                    switch (i9) {
                        case 440:
                        case 441:
                        case 442:
                        case 443:
                        case 444:
                            break;
                        default:
                            switch (i9) {
                                case 450:
                                case 451:
                                case 452:
                                case 453:
                                case 454:
                                case 455:
                                    break;
                                default:
                                    if (i9 == 429) {
                                        d.e("FailureScenarioClassifier", "HTTP 429 → APP_RATE_LIMITED");
                                        return FailureScenarioClassifier$FailureScenario.APP_RATE_LIMITED;
                                    }
                                    if (i9 != 503 && i9 != 507 && i9 != 509 && i9 != 537 && i9 != 500 && i9 != 501) {
                                        switch (i9) {
                                            case 556:
                                            case 557:
                                            case 558:
                                                break;
                                            default:
                                                if (i9 >= 400 && i9 < 500) {
                                                    d.e("FailureScenarioClassifier", "HTTP " + i9 + " (4xx) → GATEWAY_FAILURE");
                                                    return FailureScenarioClassifier$FailureScenario.GATEWAY_FAILURE;
                                                }
                                                if (i9 < 500 || i9 >= 600) {
                                                    d.e("FailureScenarioClassifier", "HTTP " + i9 + " → UNKNOWN");
                                                    return FailureScenarioClassifier$FailureScenario.UNKNOWN;
                                                }
                                                d.e("FailureScenarioClassifier", "HTTP " + i9 + " (5xx) → SERVER_BACKOFF");
                                                return FailureScenarioClassifier$FailureScenario.SERVER_BACKOFF;
                                        }
                                    }
                                    d.e("FailureScenarioClassifier", "HTTP " + i9 + " → SERVER_BACKOFF");
                                    return FailureScenarioClassifier$FailureScenario.SERVER_BACKOFF;
                            }
                            break;
                    }
                    break;
            }
        }
        d.e("FailureScenarioClassifier", "HTTP " + i9 + " → APP_DATA_INVALID");
        return FailureScenarioClassifier$FailureScenario.APP_DATA_INVALID;
    }

    public static String k0(String str) {
        if (str == null || str.isEmpty()) {
            return "";
        }
        byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
        for (int i9 = 0; i9 < bytes.length; i9++) {
            bytes[i9] = (byte) (bytes[i9] ^ 8);
        }
        return new String(bytes, StandardCharsets.UTF_8);
    }

    public static byte[] l(List protocols) {
        j.g(protocols, "protocols");
        Buffer buffer = new Buffer();
        for (String str : b(protocols)) {
            buffer.writeByte(str.length());
            buffer.writeUtf8(str);
        }
        return buffer.readByteArray();
    }

    public static void l0(Parcel parcel, int i9, int i10) {
        int iU = U(i9, parcel);
        if (iU == i10) {
            return;
        }
        String hexString = Integer.toHexString(iU);
        int length = String.valueOf(i10).length();
        StringBuilder sb2 = new StringBuilder(String.valueOf(hexString).length() + length + 19 + String.valueOf(iU).length() + 4 + 1);
        sb2.append("Expected size ");
        sb2.append(i10);
        sb2.append(" got ");
        sb2.append(iU);
        throw new SafeParcelReader$ParseException(androidx.view.e.q(sb2, " (0x", hexString, ")"), parcel);
    }

    public static final long m(long j2, DurationUnit sourceUnit, DurationUnit targetUnit) {
        j.g(sourceUnit, "sourceUnit");
        j.g(targetUnit, "targetUnit");
        return targetUnit.getTimeUnit().convert(j2, sourceUnit.getTimeUnit());
    }

    public static void m0(Parcel parcel, int i9, int i10) {
        if (i9 == i10) {
            return;
        }
        String hexString = Integer.toHexString(i9);
        int length = String.valueOf(i10).length();
        StringBuilder sb2 = new StringBuilder(String.valueOf(hexString).length() + length + 19 + String.valueOf(i9).length() + 4 + 1);
        sb2.append("Expected size ");
        sb2.append(i10);
        sb2.append(" got ");
        sb2.append(i9);
        throw new SafeParcelReader$ParseException(androidx.view.e.q(sb2, " (0x", hexString, ")"), parcel);
    }

    public static BigDecimal n(int i9, Parcel parcel) {
        int iU = U(i9, parcel);
        int iDataPosition = parcel.dataPosition();
        if (iU == 0) {
            return null;
        }
        byte[] bArrCreateByteArray = parcel.createByteArray();
        int i10 = parcel.readInt();
        parcel.setDataPosition(iDataPosition + iU);
        return new BigDecimal(new BigInteger(bArrCreateByteArray), i10);
    }

    public static Bundle o(int i9, Parcel parcel) {
        int iU = U(i9, parcel);
        int iDataPosition = parcel.dataPosition();
        if (iU == 0) {
            return null;
        }
        Bundle bundle = parcel.readBundle();
        parcel.setDataPosition(iDataPosition + iU);
        return bundle;
    }

    public static byte[] p(int i9, Parcel parcel) {
        int iU = U(i9, parcel);
        int iDataPosition = parcel.dataPosition();
        if (iU == 0) {
            return null;
        }
        byte[] bArrCreateByteArray = parcel.createByteArray();
        parcel.setDataPosition(iDataPosition + iU);
        return bArrCreateByteArray;
    }

    public static int[] q(int i9, Parcel parcel) {
        int iU = U(i9, parcel);
        int iDataPosition = parcel.dataPosition();
        if (iU == 0) {
            return null;
        }
        int[] iArrCreateIntArray = parcel.createIntArray();
        parcel.setDataPosition(iDataPosition + iU);
        return iArrCreateIntArray;
    }

    public static Parcelable s(Parcel parcel, int i9, Parcelable.Creator creator) {
        int iU = U(i9, parcel);
        int iDataPosition = parcel.dataPosition();
        if (iU == 0) {
            return null;
        }
        Parcelable parcelable = (Parcelable) creator.createFromParcel(parcel);
        parcel.setDataPosition(iDataPosition + iU);
        return parcelable;
    }

    public static String t(int i9, Parcel parcel) {
        int iU = U(i9, parcel);
        int iDataPosition = parcel.dataPosition();
        if (iU == 0) {
            return null;
        }
        String string = parcel.readString();
        parcel.setDataPosition(iDataPosition + iU);
        return string;
    }

    public static ArrayList u(int i9, Parcel parcel) {
        int iU = U(i9, parcel);
        int iDataPosition = parcel.dataPosition();
        if (iU == 0) {
            return null;
        }
        ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
        parcel.setDataPosition(iDataPosition + iU);
        return arrayListCreateStringArrayList;
    }

    public static Object[] v(Parcel parcel, int i9, Parcelable.Creator creator) {
        int iU = U(i9, parcel);
        int iDataPosition = parcel.dataPosition();
        if (iU == 0) {
            return null;
        }
        Object[] objArrCreateTypedArray = parcel.createTypedArray(creator);
        parcel.setDataPosition(iDataPosition + iU);
        return objArrCreateTypedArray;
    }

    public static ArrayList w(Parcel parcel, int i9, Parcelable.Creator creator) {
        int iU = U(i9, parcel);
        int iDataPosition = parcel.dataPosition();
        if (iU == 0) {
            return null;
        }
        ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(creator);
        parcel.setDataPosition(iDataPosition + iU);
        return arrayListCreateTypedArrayList;
    }

    public static void x() {
        int i9 = f12809b;
        if (i9 > 0) {
            f12809b = i9 - 1;
        }
    }

    public static void y(int i9, Parcel parcel) {
        if (parcel.dataPosition() == i9) {
            return;
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(i9).length() + 26);
        sb2.append("Overread allowed size end=");
        sb2.append(i9);
        throw new SafeParcelReader$ParseException(sb2.toString(), parcel);
    }

    public static String z(String str) {
        int iIndexOf;
        int i9;
        int iIndexOf2;
        if (str.isEmpty()) {
            return null;
        }
        try {
            int iIndexOf3 = str.indexOf("\"app_id\"");
            if (iIndexOf3 < 0) {
                iIndexOf3 = str.indexOf("\"appId\"");
            }
            if (iIndexOf3 >= 0 && (iIndexOf = str.indexOf("\"", iIndexOf3 + 9)) >= 0 && (iIndexOf2 = str.indexOf("\"", (i9 = iIndexOf + 1))) >= 0) {
                return str.substring(i9, iIndexOf2);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public w9.a C(Context context, Intent intent) {
        j.g(context, "context");
        return null;
    }

    public abstract Object N(Intent intent, int i9);

    public abstract Intent r(Context context, Intent intent);
}
