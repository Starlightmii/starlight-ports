package v6;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.Process;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.widget.ImageView;
import androidx.appcompat.widget.c0;
import com.allawn.cryptography.digitalenvelope.EciesDigitalEnvelopeUtil;
import com.heytap.backup.sdk.common.plugin.BRPluginConfig;
import com.heytap.mcssdk.mode.CommandMessage;
import com.heytap.mcssdk.mode.Message;
import com.heytap.msp.okipc.Constants;
import com.heytap.msp.v2.result.BaseAppError;
import com.heytap.nearx.tangramconfig.strategy.Fields;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import com.oplus.os.OplusBuild;
import com.oplus.ota.R;
import com.oplus.ota.db.PackageListInfo;
import com.oplus.ota.opex.OpexPackageHelper$OpexIdCompareResult;
import com.oplus.ota.service.OTAService;
import com.platform.usercenter.network.header.UCHeaderHelperV2;
import i6.v;
import ic.i;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.function.Supplier;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Result;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.RestrictedContinuationImpl;
import kotlin.d;
import kotlin.jvm.internal.j;
import kotlin.n;
import kotlin.reflect.w;
import n8.h;
import n8.k;
import n8.l;
import okhttp3.m0;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import sf.c;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f13365a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static NetworkInfo f13366b;
    public static JSONObject c;
    public static HashMap d;

    public a(Class... clsArr) {
    }

    public static kotlin.coroutines.c A(kotlin.coroutines.c cVar) {
        kotlin.coroutines.c<Object> cVarIntercepted;
        j.g(cVar, "<this>");
        ContinuationImpl continuationImpl = cVar instanceof ContinuationImpl ? (ContinuationImpl) cVar : null;
        return (continuationImpl == null || (cVarIntercepted = continuationImpl.intercepted()) == null) ? cVar : cVarIntercepted;
    }

    public static boolean B(double d10) {
        return Math.getExponent(d10) <= 1023;
    }

    public static boolean C() {
        long jN = n8.g.N(hd.e.m());
        long jG = (long) (ic.f.f9938f.g("local_pkg_size", -1L) * 1.2d);
        StringBuilder sbK = dc.a.k("needDataSpace: ", jG, " dataFreeSpace: ");
        sbK.append(jN);
        l.c("LocalPcakgeInfoUtil", sbK.toString());
        if (jN >= jG) {
            return true;
        }
        ic.f.f9938f.s("ab_update_free_memory_size", jG - jN);
        return false;
    }

    public static boolean E(PackageListInfo packageListInfo, String str, String str2, Boolean bool, OpexPackageHelper$OpexIdCompareResult opexPackageHelper$OpexIdCompareResult) {
        PackageListInfo packageListInfoH;
        int iE = ic.f.f9938f.e(-1, "update_state");
        if (iE == -1 || iE == 0 || TextUtils.isEmpty(str) || !str.equals(str2) || bool.booleanValue() || OpexPackageHelper$OpexIdCompareResult.HAS_NEW_OPEX_ID.equals(opexPackageHelper$OpexIdCompareResult)) {
            return false;
        }
        if (OpexPackageHelper$OpexIdCompareResult.HAS_OPEX_ID_DOWN.equals(opexPackageHelper$OpexIdCompareResult) || ((packageListInfoH = ic.b.f9933g.h()) != null && packageListInfoH.f7943a.size() > 0 && OpexPackageHelper$OpexIdCompareResult.ERROR.equals(opexPackageHelper$OpexIdCompareResult))) {
            packageListInfo.M = 2;
        } else {
            packageListInfo.M = 1;
        }
        return true;
    }

    public static String F(JSONArray jSONArray) {
        StringBuffer stringBuffer = new StringBuffer();
        if (jSONArray != null) {
            for (int i9 = 0; i9 < jSONArray.length(); i9++) {
                try {
                    if (!TextUtils.isEmpty(stringBuffer)) {
                        stringBuffer.append(",");
                    }
                    if (((Integer) jSONArray.get(i9)).intValue() <= 0) {
                        l.d("ResponseParser", "jsonArrayToIntervals fail, has illegal elements!");
                        return "";
                    }
                    stringBuffer.append(((Integer) jSONArray.get(i9)).intValue());
                } catch (Exception e3) {
                    l.e("ResponseParser", "jsonArrayToIntervals fail: ", e3);
                    return "";
                }
            }
        }
        return stringBuffer.toString();
    }

    public static JSONObject G(Map map) {
        JSONObject jSONObject = new JSONObject();
        if (map != null && !map.isEmpty()) {
            try {
                for (String str : map.keySet()) {
                    jSONObject.put(str, map.get(str));
                }
            } catch (Exception e3) {
                a.a.r("CastUtil", e3.toString());
            }
        }
        return jSONObject;
    }

    public static void H(m0 m0Var) {
        if (m0Var == null) {
            l.d("ResponseParser", "parseDescriptionErrResponse, HttpResponse is null.");
            return;
        }
        try {
            String strE = m0Var.e();
            JSONObject jSONObject = new JSONObject(strE);
            l.c("ResponseParser", "parseDescriptionErrResponse strResult=" + strE);
            p(jSONObject);
        } catch (Exception e3) {
            l.c("ResponseParser", "parseDescriptionErrResponse Exception:" + e3);
        }
    }

    public static boolean I(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        if (!ec.g.m() || (jSONObjectOptJSONObject = jSONObject.optJSONObject("vabInfo")) == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(ClientDataEntity.COL_DATA)) == null) {
            return false;
        }
        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("header");
        if (jSONArrayOptJSONArray == null) {
            l.c("ResponseParser", "header is null.");
            return false;
        }
        String string = jSONArrayOptJSONArray.toString();
        return !string.isEmpty() && string.contains("oplus_disable_predetect=yes");
    }

    public static void J(m0 m0Var) {
        if (m0Var == null) {
            l.d("ResponseParser", "parseFeedbackResultContent, HttpResponse is null.");
            return;
        }
        try {
            String strE = m0Var.e();
            l.c("ResponseParser", "parseFeedbackResultContent strResult=" + strE);
            p(new JSONObject(strE));
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x009d  */
    /* JADX WARN: Code duplicated, block: B:19:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f3 A[Catch: Exception -> 0x0106, TRY_ENTER, TryCatch #5 {Exception -> 0x0106, blocks: (B:45:0x00f3, B:48:0x010d, B:56:0x0142, B:26:0x00c1, B:28:0x00c9, B:31:0x00d0, B:33:0x00d6, B:35:0x00dc, B:37:0x00e2), top: B:90:0x00c1 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0181 A[Catch: Exception -> 0x01c8, TryCatch #3 {Exception -> 0x01c8, blocks: (B:59:0x0157, B:61:0x0181, B:62:0x0184, B:64:0x0199, B:58:0x0154), top: B:85:0x0154 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0199 A[Catch: Exception -> 0x01c8, TRY_LEAVE, TryCatch #3 {Exception -> 0x01c8, blocks: (B:59:0x0157, B:61:0x0181, B:62:0x0184, B:64:0x0199, B:58:0x0154), top: B:85:0x0154 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x01cc A[Catch: Exception -> 0x01c6, TRY_LEAVE, TryCatch #4 {Exception -> 0x01c6, blocks: (B:66:0x019f, B:71:0x01cc), top: B:88:0x0197 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [ta.b] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v9 */
    public static ta.b K(m0 m0Var, Context context) {
        String str;
        ?? r6;
        String str2;
        boolean z10;
        String strOptString;
        int iE;
        if (m0Var == null) {
            l.d("ResponseParser", "parseOTADescriptionResponse, HttpResponse is null.");
            return null;
        }
        ta.b bVar = new ta.b(2);
        try {
            String strE = m0Var.e();
            l.g("ResponseParser", "parseOTADescriptionResponse strResult=" + strE);
            JSONObject jSONObject = new JSONObject(p(new JSONObject(strE)));
            bVar.f13182b = jSONObject.optString("url");
            bVar.c = jSONObject.optString("timestampH5");
            bVar.d = jSONObject.optString("versionTypeH5");
            bVar.f13183e = jSONObject.optString("firstTitle");
            String strOptString2 = jSONObject.optString("timestampH5");
            String strOptString3 = jSONObject.optString("versionTypeH5");
            String strOptString4 = jSONObject.optString("versionTypeId");
            try {
                n8.g.s2(h.x(), jSONObject.optString("recruitType"));
                String strOptString5 = jSONObject.optString("panelUrl");
                String strOptString6 = jSONObject.optString("url");
                String strI = i.f9941f.i("curVersionTypeId");
                if (TextUtils.isEmpty(strI) && TextUtils.isEmpty(strOptString4)) {
                    str2 = "ResponseParser";
                    z10 = true;
                    String strOptString7 = "";
                    if (!z10) {
                        Settings.Secure.putString(context.getContentResolver(), "closedBeta", "");
                        Settings.Secure.putString(context.getContentResolver(), "publicBeta", "");
                    }
                    ic.f.f9938f.u(strOptString5, "panel_description");
                    ic.f.f9938f.u(strOptString6, "new_description");
                    ic.f.f9938f.u(strOptString2, "new_timestamp_h5");
                    ic.f.f9938f.u(strOptString3, "new_version_type");
                    i.f9941f.u(strOptString4, "curVersionTypeId");
                    JSONObject jSONObject2 = new JSONObject(jSONObject.getString("movie"));
                    strOptString = jSONObject2.optString("video");
                    strOptString7 = jSONObject2.optString("poster");
                    str = str2;
                    ic.f.f9938f.u(strOptString7, "poster");
                    ic.f.f9938f.u(strOptString, "video");
                    V(3);
                    l.g(str, "current has remove description gkareq");
                    n8.g.D2(context, h.x());
                    l.c("CommonUtil", "setSwitchSettings for daily ota version");
                    if (n8.g.V0()) {
                        n8.g.v2(context);
                    }
                    iE = ic.f.f9938f.e(-1, "update_state");
                    r6 = OTAService.M;
                    if (r6.contains(Integer.valueOf(iE))) {
                        ta.b bVar2 = bVar;
                        ic.f.f9938f.u((String) bVar2.f13183e, "new_firstTitle");
                        ic.f.f9938f.u((String) bVar2.f13182b, "new_description");
                        ic.f.f9938f.u((String) bVar2.c, "new_timestamp_h5");
                        ic.f.f9938f.u((String) bVar2.d, "new_version_type");
                        n8.g.u2(context, true);
                        r6 = bVar2;
                    } else {
                        r6 = bVar;
                        n8.g.u2(context, false);
                    }
                } else if (TextUtils.isEmpty(strI)) {
                    str2 = "ResponseParser";
                    z10 = false;
                    String strOptString8 = "";
                    if (!z10) {
                        Settings.Secure.putString(context.getContentResolver(), "closedBeta", "");
                        Settings.Secure.putString(context.getContentResolver(), "publicBeta", "");
                    }
                    ic.f.f9938f.u(strOptString5, "panel_description");
                    ic.f.f9938f.u(strOptString6, "new_description");
                    ic.f.f9938f.u(strOptString2, "new_timestamp_h5");
                    ic.f.f9938f.u(strOptString3, "new_version_type");
                    i.f9941f.u(strOptString4, "curVersionTypeId");
                    JSONObject jSONObject3 = new JSONObject(jSONObject.getString("movie"));
                    strOptString = jSONObject3.optString("video");
                    strOptString8 = jSONObject3.optString("poster");
                    str = str2;
                    ic.f.f9938f.u(strOptString8, "poster");
                    ic.f.f9938f.u(strOptString, "video");
                    V(3);
                    l.g(str, "current has remove description gkareq");
                    n8.g.D2(context, h.x());
                    l.c("CommonUtil", "setSwitchSettings for daily ota version");
                    if (n8.g.V0()) {
                        n8.g.v2(context);
                    }
                    iE = ic.f.f9938f.e(-1, "update_state");
                    r6 = OTAService.M;
                    if (r6.contains(Integer.valueOf(iE))) {
                        ta.b bVar3 = bVar;
                        ic.f.f9938f.u((String) bVar3.f13183e, "new_firstTitle");
                        ic.f.f9938f.u((String) bVar3.f13182b, "new_description");
                        ic.f.f9938f.u((String) bVar3.c, "new_timestamp_h5");
                        ic.f.f9938f.u((String) bVar3.d, "new_version_type");
                        n8.g.u2(context, true);
                        r6 = bVar3;
                    } else {
                        r6 = bVar;
                        n8.g.u2(context, false);
                    }
                } else {
                    try {
                        try {
                            try {
                                try {
                                    if (TextUtils.isEmpty(strOptString4)) {
                                        str2 = "ResponseParser";
                                    } else {
                                        ArrayList arrayList = k.f11870f;
                                        if (arrayList.contains(strI) && arrayList.contains(strOptString4)) {
                                            str2 = "ResponseParser";
                                        } else {
                                            str2 = "ResponseParser";
                                            try {
                                                ArrayList arrayList2 = k.f11871g;
                                                if ((!arrayList2.contains(strI) || !arrayList2.contains(strOptString4)) && (arrayList2.contains(strI) || arrayList.contains(strI) || arrayList2.contains(strOptString4) || arrayList.contains(strOptString4))) {
                                                }
                                                String strOptString9 = "";
                                                if (!z10) {
                                                    Settings.Secure.putString(context.getContentResolver(), "closedBeta", "");
                                                    Settings.Secure.putString(context.getContentResolver(), "publicBeta", "");
                                                }
                                                ic.f.f9938f.u(strOptString5, "panel_description");
                                                ic.f.f9938f.u(strOptString6, "new_description");
                                                ic.f.f9938f.u(strOptString2, "new_timestamp_h5");
                                                ic.f.f9938f.u(strOptString3, "new_version_type");
                                                i.f9941f.u(strOptString4, "curVersionTypeId");
                                                JSONObject jSONObject4 = new JSONObject(jSONObject.getString("movie"));
                                                strOptString = jSONObject4.optString("video");
                                                strOptString9 = jSONObject4.optString("poster");
                                                str = str2;
                                                ic.f.f9938f.u(strOptString9, "poster");
                                                ic.f.f9938f.u(strOptString, "video");
                                                V(3);
                                                l.g(str, "current has remove description gkareq");
                                                n8.g.D2(context, h.x());
                                                l.c("CommonUtil", "setSwitchSettings for daily ota version");
                                                if (n8.g.V0()) {
                                                    n8.g.v2(context);
                                                }
                                                iE = ic.f.f9938f.e(-1, "update_state");
                                                r6 = OTAService.M;
                                                if (r6.contains(Integer.valueOf(iE))) {
                                                    ta.b bVar4 = bVar;
                                                    ic.f.f9938f.u((String) bVar4.f13183e, "new_firstTitle");
                                                    ic.f.f9938f.u((String) bVar4.f13182b, "new_description");
                                                    ic.f.f9938f.u((String) bVar4.c, "new_timestamp_h5");
                                                    ic.f.f9938f.u((String) bVar4.d, "new_version_type");
                                                    n8.g.u2(context, true);
                                                    r6 = bVar4;
                                                } else {
                                                    r6 = bVar;
                                                    n8.g.u2(context, false);
                                                }
                                            } catch (Exception e3) {
                                                e = e3;
                                                r6 = bVar;
                                                str = str2;
                                                l.d(str, "error occur while parsing description response");
                                                e.printStackTrace();
                                                return r6;
                                            }
                                        }
                                        z10 = true;
                                        String strOptString10 = "";
                                        if (!z10) {
                                            Settings.Secure.putString(context.getContentResolver(), "closedBeta", "");
                                            Settings.Secure.putString(context.getContentResolver(), "publicBeta", "");
                                        }
                                        ic.f.f9938f.u(strOptString5, "panel_description");
                                        ic.f.f9938f.u(strOptString6, "new_description");
                                        ic.f.f9938f.u(strOptString2, "new_timestamp_h5");
                                        ic.f.f9938f.u(strOptString3, "new_version_type");
                                        i.f9941f.u(strOptString4, "curVersionTypeId");
                                        JSONObject jSONObject5 = new JSONObject(jSONObject.getString("movie"));
                                        strOptString = jSONObject5.optString("video");
                                        strOptString10 = jSONObject5.optString("poster");
                                        str = str2;
                                        ic.f.f9938f.u(strOptString10, "poster");
                                        ic.f.f9938f.u(strOptString, "video");
                                        V(3);
                                        l.g(str, "current has remove description gkareq");
                                        n8.g.D2(context, h.x());
                                        l.c("CommonUtil", "setSwitchSettings for daily ota version");
                                        if (n8.g.V0()) {
                                            n8.g.v2(context);
                                        }
                                        iE = ic.f.f9938f.e(-1, "update_state");
                                        r6 = OTAService.M;
                                        if (r6.contains(Integer.valueOf(iE))) {
                                            ta.b bVar5 = bVar;
                                            ic.f.f9938f.u((String) bVar5.f13183e, "new_firstTitle");
                                            ic.f.f9938f.u((String) bVar5.f13182b, "new_description");
                                            ic.f.f9938f.u((String) bVar5.c, "new_timestamp_h5");
                                            ic.f.f9938f.u((String) bVar5.d, "new_version_type");
                                            n8.g.u2(context, true);
                                            r6 = bVar5;
                                        } else {
                                            r6 = bVar;
                                            n8.g.u2(context, false);
                                        }
                                    }
                                    if (r6.contains(Integer.valueOf(iE))) {
                                        ta.b bVar6 = bVar;
                                        ic.f.f9938f.u((String) bVar6.f13183e, "new_firstTitle");
                                        ic.f.f9938f.u((String) bVar6.f13182b, "new_description");
                                        ic.f.f9938f.u((String) bVar6.c, "new_timestamp_h5");
                                        ic.f.f9938f.u((String) bVar6.d, "new_version_type");
                                        n8.g.u2(context, true);
                                        r6 = bVar6;
                                    } else {
                                        r6 = bVar;
                                        n8.g.u2(context, false);
                                    }
                                } catch (Exception e10) {
                                    e = e10;
                                    r6 = r6;
                                    l.d(str, "error occur while parsing description response");
                                    e.printStackTrace();
                                }
                                strOptString10 = jSONObject5.optString("poster");
                                str = str2;
                            } catch (Exception e11) {
                                e = e11;
                                str = str2;
                                try {
                                    l.c(str, "create json object movie error : " + e.getMessage());
                                } catch (Exception e12) {
                                    e = e12;
                                    r6 = bVar;
                                    l.d(str, "error occur while parsing description response");
                                    e.printStackTrace();
                                    return r6;
                                }
                            }
                            JSONObject jSONObject6 = new JSONObject(jSONObject.getString("movie"));
                            strOptString = jSONObject6.optString("video");
                        } catch (Exception e13) {
                            e = e13;
                            strOptString = "";
                        }
                        z10 = false;
                        String strOptString11 = "";
                        if (!z10) {
                            Settings.Secure.putString(context.getContentResolver(), "closedBeta", "");
                            Settings.Secure.putString(context.getContentResolver(), "publicBeta", "");
                        }
                        ic.f.f9938f.u(strOptString5, "panel_description");
                        ic.f.f9938f.u(strOptString6, "new_description");
                        ic.f.f9938f.u(strOptString2, "new_timestamp_h5");
                        ic.f.f9938f.u(strOptString3, "new_version_type");
                        i.f9941f.u(strOptString4, "curVersionTypeId");
                        ic.f.f9938f.u(strOptString11, "poster");
                        ic.f.f9938f.u(strOptString, "video");
                        V(3);
                        l.g(str, "current has remove description gkareq");
                        n8.g.D2(context, h.x());
                        l.c("CommonUtil", "setSwitchSettings for daily ota version");
                        if (n8.g.V0()) {
                            n8.g.v2(context);
                        }
                        iE = ic.f.f9938f.e(-1, "update_state");
                        r6 = OTAService.M;
                    } catch (Exception e14) {
                        e = e14;
                        str2 = "ResponseParser";
                        r6 = bVar;
                        str = str2;
                        l.d(str, "error occur while parsing description response");
                        e.printStackTrace();
                        return r6;
                    }
                }
            } catch (Exception e15) {
                e = e15;
                str = "ResponseParser";
            }
        } catch (Exception e16) {
            e = e16;
            str = "ResponseParser";
            r6 = bVar;
        }
        return r6;
    }

    public static void L(m0 m0Var) {
        if (m0Var == null) {
            l.d("ResponseParser", "parseOTADownloadFeedbackResponse, HttpResponse is null.");
            return;
        }
        try {
            String strE = m0Var.e();
            JSONObject jSONObject = new JSONObject(strE);
            l.c("ResponseParser", "parseOTADownloadFeedbackResponse strResult=" + strE);
            p(jSONObject);
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x049e  */
    /* JADX WARN: Code duplicated, block: B:102:0x04a3  */
    /* JADX WARN: Code duplicated, block: B:105:0x04db  */
    /* JADX WARN: Code duplicated, block: B:106:0x04de A[Catch: Exception -> 0x05a8, TryCatch #11 {Exception -> 0x05a8, blocks: (B:103:0x04a7, B:107:0x04e2, B:111:0x0517, B:113:0x0583, B:106:0x04de), top: B:301:0x04a7 }] */
    /* JADX WARN: Code duplicated, block: B:109:0x0512  */
    /* JADX WARN: Code duplicated, block: B:110:0x0515  */
    /* JADX WARN: Code duplicated, block: B:113:0x0583 A[Catch: Exception -> 0x05a8, TRY_LEAVE, TryCatch #11 {Exception -> 0x05a8, blocks: (B:103:0x04a7, B:107:0x04e2, B:111:0x0517, B:113:0x0583, B:106:0x04de), top: B:301:0x04a7 }] */
    /* JADX WARN: Code duplicated, block: B:123:0x05c9 A[Catch: Exception -> 0x05ae, TryCatch #2 {Exception -> 0x05ae, blocks: (B:116:0x05a8, B:123:0x05c9, B:125:0x05d3, B:139:0x0626, B:143:0x063f, B:163:0x06a4, B:167:0x06af, B:169:0x06bb, B:184:0x076f, B:170:0x06c6, B:171:0x06ce, B:126:0x05d9, B:131:0x05e8, B:180:0x06f0), top: B:284:0x043b, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:125:0x05d3 A[Catch: Exception -> 0x05ae, TryCatch #2 {Exception -> 0x05ae, blocks: (B:116:0x05a8, B:123:0x05c9, B:125:0x05d3, B:139:0x0626, B:143:0x063f, B:163:0x06a4, B:167:0x06af, B:169:0x06bb, B:184:0x076f, B:170:0x06c6, B:171:0x06ce, B:126:0x05d9, B:131:0x05e8, B:180:0x06f0), top: B:284:0x043b, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:126:0x05d9 A[Catch: Exception -> 0x05ae, TryCatch #2 {Exception -> 0x05ae, blocks: (B:116:0x05a8, B:123:0x05c9, B:125:0x05d3, B:139:0x0626, B:143:0x063f, B:163:0x06a4, B:167:0x06af, B:169:0x06bb, B:184:0x076f, B:170:0x06c6, B:171:0x06ce, B:126:0x05d9, B:131:0x05e8, B:180:0x06f0), top: B:284:0x043b, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:128:0x05e3  */
    /* JADX WARN: Code duplicated, block: B:129:0x05e5  */
    /* JADX WARN: Code duplicated, block: B:131:0x05e8 A[Catch: Exception -> 0x05ae, TRY_LEAVE, TryCatch #2 {Exception -> 0x05ae, blocks: (B:116:0x05a8, B:123:0x05c9, B:125:0x05d3, B:139:0x0626, B:143:0x063f, B:163:0x06a4, B:167:0x06af, B:169:0x06bb, B:184:0x076f, B:170:0x06c6, B:171:0x06ce, B:126:0x05d9, B:131:0x05e8, B:180:0x06f0), top: B:284:0x043b, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:136:0x0619 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:137:0x061a A[Catch: Exception -> 0x0c70, TRY_LEAVE, TryCatch #1 {Exception -> 0x0c70, blocks: (B:134:0x0613, B:137:0x061a, B:141:0x0633, B:159:0x0690, B:187:0x0795, B:202:0x0810, B:201:0x07f3, B:176:0x06e6, B:158:0x0676, B:133:0x060e), top: B:282:0x060e }] */
    /* JADX WARN: Code duplicated, block: B:139:0x0626 A[Catch: Exception -> 0x05ae, TRY_ENTER, TRY_LEAVE, TryCatch #2 {Exception -> 0x05ae, blocks: (B:116:0x05a8, B:123:0x05c9, B:125:0x05d3, B:139:0x0626, B:143:0x063f, B:163:0x06a4, B:167:0x06af, B:169:0x06bb, B:184:0x076f, B:170:0x06c6, B:171:0x06ce, B:126:0x05d9, B:131:0x05e8, B:180:0x06f0), top: B:284:0x043b, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:141:0x0633 A[Catch: Exception -> 0x0c70, TRY_ENTER, TRY_LEAVE, TryCatch #1 {Exception -> 0x0c70, blocks: (B:134:0x0613, B:137:0x061a, B:141:0x0633, B:159:0x0690, B:187:0x0795, B:202:0x0810, B:201:0x07f3, B:176:0x06e6, B:158:0x0676, B:133:0x060e), top: B:282:0x060e }] */
    /* JADX WARN: Code duplicated, block: B:143:0x063f A[Catch: Exception -> 0x05ae, TRY_ENTER, TRY_LEAVE, TryCatch #2 {Exception -> 0x05ae, blocks: (B:116:0x05a8, B:123:0x05c9, B:125:0x05d3, B:139:0x0626, B:143:0x063f, B:163:0x06a4, B:167:0x06af, B:169:0x06bb, B:184:0x076f, B:170:0x06c6, B:171:0x06ce, B:126:0x05d9, B:131:0x05e8, B:180:0x06f0), top: B:284:0x043b, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:162:0x06a2  */
    /* JADX WARN: Code duplicated, block: B:165:0x06aa  */
    /* JADX WARN: Code duplicated, block: B:167:0x06af A[Catch: Exception -> 0x05ae, TryCatch #2 {Exception -> 0x05ae, blocks: (B:116:0x05a8, B:123:0x05c9, B:125:0x05d3, B:139:0x0626, B:143:0x063f, B:163:0x06a4, B:167:0x06af, B:169:0x06bb, B:184:0x076f, B:170:0x06c6, B:171:0x06ce, B:126:0x05d9, B:131:0x05e8, B:180:0x06f0), top: B:284:0x043b, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:169:0x06bb A[Catch: Exception -> 0x05ae, TryCatch #2 {Exception -> 0x05ae, blocks: (B:116:0x05a8, B:123:0x05c9, B:125:0x05d3, B:139:0x0626, B:143:0x063f, B:163:0x06a4, B:167:0x06af, B:169:0x06bb, B:184:0x076f, B:170:0x06c6, B:171:0x06ce, B:126:0x05d9, B:131:0x05e8, B:180:0x06f0), top: B:284:0x043b, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:170:0x06c6 A[Catch: Exception -> 0x05ae, TryCatch #2 {Exception -> 0x05ae, blocks: (B:116:0x05a8, B:123:0x05c9, B:125:0x05d3, B:139:0x0626, B:143:0x063f, B:163:0x06a4, B:167:0x06af, B:169:0x06bb, B:184:0x076f, B:170:0x06c6, B:171:0x06ce, B:126:0x05d9, B:131:0x05e8, B:180:0x06f0), top: B:284:0x043b, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:171:0x06ce A[Catch: Exception -> 0x05ae, TRY_LEAVE, TryCatch #2 {Exception -> 0x05ae, blocks: (B:116:0x05a8, B:123:0x05c9, B:125:0x05d3, B:139:0x0626, B:143:0x063f, B:163:0x06a4, B:167:0x06af, B:169:0x06bb, B:184:0x076f, B:170:0x06c6, B:171:0x06ce, B:126:0x05d9, B:131:0x05e8, B:180:0x06f0), top: B:284:0x043b, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:173:0x06d8  */
    /* JADX WARN: Code duplicated, block: B:175:0x06df  */
    /* JADX WARN: Code duplicated, block: B:179:0x06ee  */
    /* JADX WARN: Code duplicated, block: B:186:0x0788  */
    /* JADX WARN: Code duplicated, block: B:191:0x07b9 A[Catch: Exception -> 0x07ec, TryCatch #4 {Exception -> 0x07ec, blocks: (B:189:0x07b3, B:191:0x07b9, B:193:0x07bf), top: B:287:0x07b3 }] */
    /* JADX WARN: Code duplicated, block: B:200:0x07f0  */
    /* JADX WARN: Code duplicated, block: B:211:0x0968  */
    /* JADX WARN: Code duplicated, block: B:216:0x09db  */
    /* JADX WARN: Code duplicated, block: B:221:0x09ed  */
    /* JADX WARN: Code duplicated, block: B:226:0x0b91 A[Catch: Exception -> 0x0b9b, TryCatch #10 {Exception -> 0x0b9b, blocks: (B:224:0x0a08, B:226:0x0b91, B:230:0x0ba3, B:231:0x0baf, B:233:0x0bdb, B:235:0x0bee, B:237:0x0bfe, B:239:0x0c04, B:240:0x0c23, B:234:0x0be5), top: B:299:0x0a08 }] */
    /* JADX WARN: Code duplicated, block: B:230:0x0ba3 A[Catch: Exception -> 0x0b9b, TryCatch #10 {Exception -> 0x0b9b, blocks: (B:224:0x0a08, B:226:0x0b91, B:230:0x0ba3, B:231:0x0baf, B:233:0x0bdb, B:235:0x0bee, B:237:0x0bfe, B:239:0x0c04, B:240:0x0c23, B:234:0x0be5), top: B:299:0x0a08 }] */
    /* JADX WARN: Code duplicated, block: B:233:0x0bdb A[Catch: Exception -> 0x0b9b, TryCatch #10 {Exception -> 0x0b9b, blocks: (B:224:0x0a08, B:226:0x0b91, B:230:0x0ba3, B:231:0x0baf, B:233:0x0bdb, B:235:0x0bee, B:237:0x0bfe, B:239:0x0c04, B:240:0x0c23, B:234:0x0be5), top: B:299:0x0a08 }] */
    /* JADX WARN: Code duplicated, block: B:234:0x0be5 A[Catch: Exception -> 0x0b9b, TryCatch #10 {Exception -> 0x0b9b, blocks: (B:224:0x0a08, B:226:0x0b91, B:230:0x0ba3, B:231:0x0baf, B:233:0x0bdb, B:235:0x0bee, B:237:0x0bfe, B:239:0x0c04, B:240:0x0c23, B:234:0x0be5), top: B:299:0x0a08 }] */
    /* JADX WARN: Code duplicated, block: B:237:0x0bfe A[Catch: Exception -> 0x0b9b, TryCatch #10 {Exception -> 0x0b9b, blocks: (B:224:0x0a08, B:226:0x0b91, B:230:0x0ba3, B:231:0x0baf, B:233:0x0bdb, B:235:0x0bee, B:237:0x0bfe, B:239:0x0c04, B:240:0x0c23, B:234:0x0be5), top: B:299:0x0a08 }] */
    /* JADX WARN: Code duplicated, block: B:250:0x0c7a  */
    /* JADX WARN: Code duplicated, block: B:273:0x0cd0  */
    /* JADX WARN: Code duplicated, block: B:280:0x064c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:282:0x060e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:309:0x0932 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:315:0x043d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:330:0x0589 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x0295  */
    /* JADX WARN: Code duplicated, block: B:47:0x0300  */
    /* JADX WARN: Code duplicated, block: B:48:0x0304  */
    /* JADX WARN: Code duplicated, block: B:51:0x030e  */
    /* JADX WARN: Code duplicated, block: B:52:0x0313  */
    /* JADX WARN: Code duplicated, block: B:55:0x0323  */
    /* JADX WARN: Code duplicated, block: B:56:0x0326  */
    /* JADX WARN: Code duplicated, block: B:61:0x0397  */
    /* JADX WARN: Code duplicated, block: B:66:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:70:0x03be A[Catch: Exception -> 0x03a4, TRY_ENTER, TRY_LEAVE, TryCatch #14 {Exception -> 0x03a4, blocks: (B:62:0x0399, B:70:0x03be, B:76:0x040d, B:78:0x0413, B:80:0x0419), top: B:307:0x0399 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:84:0x042a  */
    /* JADX WARN: Code duplicated, block: B:91:0x047b  */
    /* JADX WARN: Code duplicated, block: B:94:0x0484 A[Catch: Exception -> 0x048d, TryCatch #18 {Exception -> 0x048d, blocks: (B:87:0x043d, B:92:0x047e, B:94:0x0484, B:97:0x0491), top: B:315:0x043d }] */
    /* JADX WARN: Code duplicated, block: B:97:0x0491 A[Catch: Exception -> 0x048d, TRY_LEAVE, TryCatch #18 {Exception -> 0x048d, blocks: (B:87:0x043d, B:92:0x047e, B:94:0x0484, B:97:0x0491), top: B:315:0x043d }] */
    /* JADX WARN: Instruction removed from duplicated block: B:131:0x05e8, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v25, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v21, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v55 */
    /* JADX WARN: Type inference failed for: r1v86, types: [ic.a, ic.i] */
    /* JADX WARN: Type inference failed for: r30v10 */
    /* JADX WARN: Type inference failed for: r30v11 */
    /* JADX WARN: Type inference failed for: r30v12 */
    /* JADX WARN: Type inference failed for: r30v3 */
    /* JADX WARN: Type inference failed for: r30v4 */
    /* JADX WARN: Type inference failed for: r30v8 */
    /* JADX WARN: Type inference failed for: r30v9 */
    /* JADX WARN: Type inference failed for: r3v32, types: [ic.a, ic.f] */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v32 */
    /* JADX WARN: Type inference failed for: r4v33 */
    /* JADX WARN: Type inference failed for: r4v37 */
    /* JADX WARN: Type inference failed for: r4v4, types: [com.oplus.ota.db.PackageListInfo] */
    /* JADX WARN: Type inference failed for: r4v42 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v52, types: [com.oplus.ota.db.PackageListInfo] */
    /* JADX WARN: Type inference failed for: r4v70 */
    /* JADX WARN: Type inference failed for: r4v71 */
    /* JADX WARN: Type inference failed for: r4v72 */
    /* JADX WARN: Type inference failed for: r4v73 */
    /* JADX WARN: Type inference failed for: r4v74 */
    /* JADX WARN: Type inference failed for: r4v75 */
    /* JADX WARN: Type inference failed for: r4v76 */
    /* JADX WARN: Type inference failed for: r4v77 */
    /* JADX WARN: Type inference failed for: r8v25, types: [ic.a, ic.f] */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14, types: [com.oplus.ota.db.PackageListInfo] */
    /* JADX WARN: Type inference failed for: r9v40 */
    /* JADX WARN: Type inference failed for: r9v44 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    public static PackageListInfo M(m0 m0Var, Context context, boolean z10, String str) {
        Exception exc;
        ?? r6;
        ArrayList arrayList;
        ?? r10;
        PackageListInfo packageListInfo;
        PackageListInfo packageListInfo2;
        String str2;
        String strOptString;
        JSONArray jSONArray;
        JSONObject jSONObject;
        String strX;
        String strA;
        String strK0;
        String strOptString2;
        String strOptString3;
        int iOptInt;
        String strOptString4;
        boolean zOptBoolean;
        String strOptString5;
        String strOptString6;
        String strX2;
        String str3;
        String str4;
        String strOptString7;
        String str5;
        String strOptString8;
        String strOptString9;
        String strOptString10;
        JSONObject jSONObject2;
        String strOptString11;
        String strOptString12;
        String strOptString13;
        String strOptString14;
        String str6;
        int iOptInt2;
        String str7;
        String strOptString15;
        String strOptString16;
        int iOptInt3;
        String str8;
        String strOptString17;
        String strOptString18;
        String str9;
        int iOptInt4;
        boolean zOptBoolean2;
        String strOptString19;
        String strOptString20;
        JSONArray jSONArray2;
        long j2;
        int i9;
        boolean zI;
        int i10;
        ?? r11;
        String str10;
        ?? r12;
        ?? r13;
        String str11;
        JSONObject jSONObject3;
        String str12;
        String str13;
        String str14;
        JSONObject jSONObject4;
        ?? r14;
        String str15;
        String str16;
        Exception exc2;
        String strOptString21;
        String strOptString22;
        int iF;
        String str17;
        JSONObject jSONObject5;
        ?? r30;
        boolean z11;
        ?? r31;
        String str18;
        OpexPackageHelper$OpexIdCompareResult opexPackageHelper$OpexIdCompareResultN;
        Exception exc3;
        String strOptString23;
        String strOptString24;
        boolean zOptBoolean3;
        JSONObject jSONObject6;
        String strI;
        int iL;
        String str19;
        String str20;
        String str21;
        String str22;
        String str23;
        String str24;
        ?? r15;
        Set setK;
        String strJ;
        String strJ2;
        String strJ3;
        long j3;
        int i11;
        int i12;
        int i13;
        long j4;
        ?? r32;
        String strOptString25;
        int iG;
        boolean z12;
        String strOptString26;
        JSONObject jSONObject7;
        long jOptLong;
        long j10;
        int i14;
        long j11;
        int iOptInt5;
        String strOptString27;
        String strTrim;
        String str25;
        Object obj = "isSecret";
        String str26 = "shelf_panel_url";
        String str27 = "video";
        String str28 = "componentName";
        String str29 = "componentVersion";
        if (m0Var == null) {
            l.d("ResponseParser", "parseOTAUpdateResponse, ResponseBody is null.");
            return null;
        }
        PackageListInfo packageListInfo3 = new PackageListInfo();
        try {
            String strE = m0Var.e();
            l.c("ResponseParser", "parseOTAUpdateResponse strResult=" + strE);
            JSONObject jSONObject8 = new JSONObject(strE);
            try {
                if (jSONObject8.optInt("responseCode") == 200) {
                    JSONObject jSONObject9 = new JSONObject(p(jSONObject8));
                    Y(context, jSONObject9, false);
                    String strOptString28 = jSONObject9.optString("otaVersion");
                    String strOptString29 = jSONObject9.optString("versionTypeH5");
                    String strOptString30 = jSONObject9.optString("versionTypeId");
                    String strOptString31 = jSONObject9.optString("sota");
                    String str30 = "update_state";
                    String str31 = "url";
                    if (TextUtils.isEmpty(strOptString31)) {
                        packageListInfo2 = packageListInfo3;
                        jSONObject = jSONObject9;
                        jSONArray = new JSONArray(jSONObject.optString("components"));
                        strX = h.x();
                        strA = h.a();
                        strK0 = n8.g.k0();
                        strOptString2 = jSONObject.optString(Fields.VERSION_NAME_FIELD);
                        strOptString3 = jSONObject.optString("androidVersion");
                        iOptInt = jSONObject.optInt("androidApiLevel", -1);
                        strOptString4 = jSONObject.optString("colorOSVersion");
                        zOptBoolean = jSONObject.optBoolean("isSecret", false);
                        strOptString5 = jSONObject.optString("realAndroidVersion");
                        strOptString6 = jSONObject.optString("realOsVersion");
                        strX2 = x(strOptString28, jSONObject);
                        if (TextUtils.isEmpty(strOptString5)) {
                            str3 = strOptString3;
                        } else {
                            str3 = strOptString5;
                        }
                        if (TextUtils.isEmpty(strOptString6)) {
                            str4 = strOptString4;
                        } else {
                            str4 = strOptString6;
                        }
                        strOptString7 = jSONObject.optString("realVersionName");
                        if (TextUtils.isEmpty(strOptString7)) {
                            str5 = strOptString2;
                        } else {
                            str5 = strOptString7;
                        }
                        strOptString8 = jSONObject.optString(Constants.ID);
                        strOptString9 = jSONObject.optString("timestampH5");
                        strOptString10 = jSONObject.optString("recruitType");
                        l.c("ResponseParser", "newtimestampH5_Upd : " + strOptString9);
                        l.c("ResponseParser", "recruitType : " + strOptString10);
                        jSONObject2 = new JSONObject(jSONObject.optString(Message.DESCRIPTION));
                        strOptString11 = jSONObject2.optString("url");
                        strOptString12 = jSONObject2.optString("panelUrl");
                        strOptString13 = jSONObject2.optString("share");
                        strOptString14 = jSONObject2.optString("firstTitle");
                        if (TextUtils.isEmpty(strOptString14)) {
                            str6 = "";
                        } else {
                            str6 = "";
                            strOptString14 = strOptString14.replaceAll("\n", str6);
                        }
                        iOptInt2 = jSONObject.optInt("paramFlag");
                        str7 = strOptString14;
                        if ((iOptInt2 & 1) != 1) {
                            strOptString15 = jSONObject.optString("nightUpdateContent");
                        } else {
                            strOptString15 = str6;
                        }
                        strOptString16 = jSONObject.optString("upgradeTips");
                        iOptInt3 = jSONObject.optInt("noticeType");
                        str8 = strOptString15;
                        strOptString17 = jSONObject.optString("securityPatch");
                        strOptString18 = jSONObject.optString("securityPatchVendor");
                        str9 = str6;
                        iOptInt4 = jSONObject.optInt("gkaReq", 0);
                        zOptBoolean2 = jSONObject.optBoolean("isBandwidthControl", false);
                        strOptString19 = jSONObject.optString(Fields.VERSION_CODE);
                        strOptString20 = jSONObject.optString("aid");
                        if (n8.g.S0(strOptString3)) {
                        }
                        jSONArray2 = new JSONArray();
                        if (jSONArray.length() != 0) {
                            l.d("ResponseParser", "No components update!");
                            return null;
                        }
                        j2 = 0;
                        i9 = 0;
                        zI = false;
                        i10 = 0;
                        r11 = strX2;
                        while (i9 < jSONArray.length()) {
                            JSONObject jSONObject10 = jSONArray.getJSONObject(i9);
                            JSONArray jSONArray3 = jSONArray;
                            String str32 = str29;
                            String str33 = strOptString28;
                            String strOptString32 = jSONObject10.optString(str32);
                            JSONObject jSONObject11 = jSONObject;
                            String str34 = str28;
                            String str35 = str3;
                            strOptString26 = jSONObject10.optString(str34);
                            String str36 = str30;
                            JSONObject jSONObject12 = jSONObject2;
                            jSONObject7 = new JSONObject(jSONObject10.optString("componentPackets"));
                            jOptLong = jSONObject7.optLong("shardsSize");
                            j10 = jSONObject7.getLong("size");
                            if (jOptLong >= 104857600) {
                                jOptLong = 1073741824;
                            } else {
                                jOptLong = 1073741824;
                            }
                            if (j10 % jOptLong == 0) {
                                i14 = (int) (j10 / jOptLong);
                            } else {
                                i14 = ((int) (j10 / jOptLong)) + 1;
                            }
                            i10 = i14;
                            if (j10 < jOptLong) {
                                j11 = j10;
                            } else {
                                j11 = jOptLong;
                            }
                            packageListInfo2.f7944b.add(strOptString32);
                            ArrayList arrayList2 = packageListInfo2.f7952r;
                            String str37 = strOptString17;
                            arrayList2.add(jSONObject10.optString("componentId"));
                            iOptInt5 = jSONObject7.optInt(Message.TYPE);
                            packageListInfo2.c.add(Integer.valueOf(iOptInt5));
                            packageListInfo2.d.add(Long.valueOf(j10));
                            strOptString27 = jSONObject7.optString("md5");
                            ArrayList arrayList3 = packageListInfo2.f7945e;
                            if (strOptString27 == null) {
                                strTrim = str9;
                            } else {
                                strTrim = strOptString27.trim();
                            }
                            arrayList3.add(strTrim);
                            packageListInfo2.f7947g.add(jSONObject7.optString(str31));
                            packageListInfo2.f7948h.add(jSONObject7.optString("manualUrl"));
                            b0(jSONObject7, packageListInfo2);
                            ArrayList arrayList4 = packageListInfo2.f7943a;
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(strOptString26);
                            String str38 = str31;
                            sb2.append("_");
                            sb2.append(strOptString32);
                            if (iOptInt5 == 0) {
                                str25 = "_patch";
                            } else {
                                str25 = "_all";
                            }
                            sb2.append(str25);
                            arrayList4.add(sb2.toString());
                            packageListInfo2.I.add(jSONObject7.optString("pcdnAutoUrl"));
                            packageListInfo2.H.add(Long.valueOf(jOptLong));
                            l.c("ResponseParser", "flowcontrol shardsSize is " + packageListInfo2.H.get(i9) + " size is " + packageListInfo2.d.get(i9) + " packageName is " + ((String) packageListInfo2.f7943a.get(i9)));
                            JSONObject jSONObject13 = new JSONObject();
                            jSONObject13.put(str34, strOptString26);
                            jSONObject13.put(str32, strOptString32);
                            jSONArray2.put(jSONObject13);
                            if ("my_manifest".equals(strOptString26)) {
                                zI = I(jSONObject7);
                            }
                            i9++;
                            str3 = str35;
                            strOptString28 = str33;
                            strOptString17 = str37;
                            str30 = str36;
                            str31 = str38;
                            strOptString18 = strOptString18;
                            j2 = j11;
                            str29 = str32;
                            str28 = str34;
                            packageListInfo2 = packageListInfo2;
                            r11 = r11;
                            jSONArray = jSONArray3;
                            jSONObject = jSONObject11;
                            jSONObject2 = jSONObject12;
                        }
                        str11 = str3;
                        String str39 = str31;
                        jSONObject3 = jSONObject;
                        str12 = str30;
                        str13 = strOptString18;
                        str14 = strOptString28;
                        jSONObject4 = jSONObject2;
                        r14 = r11;
                        r11 = packageListInfo2;
                        str15 = strOptString17;
                        if (!zI) {
                            l.c("ResponseParser", "jump the payload premise");
                        } else if (TextUtils.equals(str, "manual")) {
                            l.c("ResponseParser", "manual query jump the payload premise");
                        } else {
                            iG = ec.f.i().g();
                            if (iG != 0) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            if (z12) {
                                l.c("ResponseParser", "check payload premise failed return, reason:" + iG);
                                ed.a.E(context, -44, 10, iG);
                                n8.g.j(context);
                                n8.g.z(context, true);
                                n8.g.C(context);
                                return null;
                            }
                        }
                        if (n8.g.F1(r14)) {
                            return null;
                        }
                        if (!n8.g.f1(str15, h.n())) {
                            l.b("The current version of Google Patch is higher than the detected version, return null!");
                            ed.a.D(context, -23, 10);
                            return null;
                        }
                        if (!n8.g.f1(str13, h.F())) {
                            l.b("The current version of Vendor Patch is higher than the detected version, return null!");
                            ed.a.D(context, -24, 10);
                            return null;
                        }
                        JSONObject jSONObject14 = new JSONObject(jSONObject4.getString("movie"));
                        str16 = "poster";
                        strOptString21 = jSONObject14.optString(str16);
                        str27 = str27;
                        strOptString22 = jSONObject14.optString(str27);
                        iF = ic.f.v().f(str12);
                        if (ec.g.r()) {
                            str17 = str11;
                        } else {
                            str17 = str11;
                            if (n8.g.R0(context, str17)) {
                                r32 = r14;
                                if (iF < 2) {
                                    jSONObject5 = jSONObject3;
                                    strOptString25 = jSONObject5.optString("cota");
                                    if (TextUtils.isEmpty(strOptString25)) {
                                        jSONArray2 = jSONArray2;
                                        l.c("ResponseParser", "not include cota info.");
                                        r30 = r32;
                                    } else {
                                        boolean zD = hc.b.d(strOptString25);
                                        jSONArray2 = jSONArray2;
                                        z11 = zD;
                                    }
                                } else {
                                    jSONArray2 = jSONArray2;
                                    jSONObject5 = jSONObject3;
                                    l.c("ResponseParser", "ota is downloading, not to update cota.");
                                    r30 = r32;
                                }
                                z11 = false;
                                r31 = r30;
                            }
                            if (z11) {
                                r31 = r32;
                                JSONObject jSONObject15 = new JSONObject(jSONObject5.optString("cota"));
                                r11.f7944b.add(jSONObject15.optString("cotaVersionName"));
                                r11.f7952r.add(jSONObject15.optString("patchMd5"));
                                r11.c.add(11);
                                r11.d.add(Long.valueOf(jSONObject15.optLong("patchSize")));
                                r11.f7947g.add(jSONObject15.optString("downUrl"));
                                r11.f7948h.add(jSONObject15.optString("downUrl"));
                                r11.f7945e.add(jSONObject15.optString("patchMd5"));
                                r11.f7943a.add(jSONObject15.optString("cotaPackageName"));
                                str18 = str9;
                                r11.f7953s.add(str18);
                                r11.f7954t.add(str18);
                                r11.f7955u.add(str18);
                            } else {
                                r31 = r32;
                                str18 = str9;
                            }
                            String strOptString33 = jSONObject5.optString("opex", str18);
                            l.c("ResponseParser", "opexInfo: " + strOptString33);
                            opexPackageHelper$OpexIdCompareResultN = N(r11, strOptString33);
                            if (jSONObject5.has("features")) {
                                strOptString23 = str18;
                                strOptString24 = strOptString23;
                            } else {
                                strOptString23 = str18;
                                strOptString24 = strOptString23;
                            }
                            zOptBoolean3 = jSONObject5.optBoolean("isRecruit", false);
                            ?? V = ic.f.v();
                            jSONObject6 = jSONObject5;
                            strI = V.i("new_otaVersion");
                            iL = n8.g.L();
                            V.o("pre_new_version_name", strI);
                            V.o("new_description", strOptString11);
                            V.o("panel_description", strOptString12);
                            V.o("new_version_type", strOptString29);
                            V.o("versionTypeId", strOptString30);
                            V.o("new_timestamp_h5", strOptString9);
                            V.o(str16, strOptString21);
                            V.o(str27, strOptString22);
                            str19 = strOptString22;
                            str20 = str27;
                            V.o("new_firstTitle", str7);
                            V.r(iOptInt3, "noticeType");
                            str21 = str16;
                            str22 = strOptString21;
                            V.o("night_update_content", str8);
                            V.o("upgrade_tips", strOptString16);
                            V.o("upgrade_invite_h5_url", strOptString23);
                            V.o("upgrade_invite_h5_message", strOptString24);
                            str23 = strOptString24;
                            V.o("recruitType", strOptString10);
                            str24 = strOptString23;
                            V.p("is_recruit", zOptBoolean3);
                            V.r(iOptInt2, "param_flag");
                            r15 = r31;
                            V.o("realOtaVersion", r15);
                            V.r(iOptInt4, "gka_req_download");
                            V(4);
                            setK = ic.f.v().k(new HashSet());
                            strJ = ic.f.v().j("opexTitle", str18);
                            strJ2 = ic.f.v().j("opexContent", str18);
                            strJ3 = ic.f.v().j("opexVersionName", str18);
                            HashMap map = new HashMap();
                            map.put(str14, n8.g.v0(str14));
                            map.put(strI, n8.g.v0(strI));
                            if (ic.b.e().m() == 0) {
                                l.c("ResponseParser", "flowcontrol current has not begin download, so update the shards data");
                                ic.f.v().r(0, "flow_control_shards_number");
                                j3 = j2;
                                ic.f.v().s("flow_control_current_download_shards_size", j3);
                                i11 = iOptInt3;
                                i12 = i10;
                                ic.f.v().r(i12, "flow_control_shards_count");
                            } else {
                                i11 = iOptInt3;
                                j3 = j2;
                                i12 = i10;
                            }
                            i13 = i12;
                            ic.f.v().p("is_band_width_control", zOptBoolean2);
                            j4 = j3;
                            ic.f.v().o("flow_control_version_code", strOptString19);
                            ic.f.v().o("flow_control_aid", strOptString20);
                            l.h("ResponseParser", "newOtaVer: " + str14 + " and lastRecordNewVer: " + strI + " ,state=" + iF + " hasCotaPackageUpdate :" + z11 + " opexIdCompareResult " + opexPackageHelper$OpexIdCompareResultN, map);
                            r12 = r11;
                            if (!E(r12, str14, strI, Boolean.valueOf(z11), opexPackageHelper$OpexIdCompareResultN)) {
                                f0(context, jSONObject6, false);
                                n8.g.L0(context, iL, iOptInt2);
                                return r12;
                            }
                            n8.g.j(context);
                            n8.g.z(context, true);
                            n8.g.C(context);
                            f0(context, jSONObject6, true);
                            str10 = "ResponseParser";
                            ic.f.v().o("old_otaVersion", strX);
                            ic.f.v().o("old_androidVersion", strA);
                            ic.f.v().o("old_colorosVersion", strK0);
                            ic.f.v().o("new_romVer", n8.g.m(strOptString2));
                            ic.f.v().o("new_androidVersion", strOptString3);
                            ic.f.v().r(iOptInt, "new_androidApiLevel");
                            ic.f.v().o("new_colorosVersion", strOptString4);
                            ic.f.v().p("isSecret", zOptBoolean);
                            ic.f.v().o("realAndroidVersion", str17);
                            ic.f.v().o("realOsVersion", str4);
                            ic.f.v().o("realOtaVersion", r15);
                            ic.f.v().o("realRomVersion", str5);
                            ic.f.v().o("new_otaVersion_id", strOptString8);
                            ic.f.v().o("share_content", strOptString13);
                            ic.f.v().o("new_description", strOptString11);
                            ic.f.v().o("panel_description", strOptString12);
                            ic.f.v().r(iOptInt2, "param_flag");
                            ic.f.v().r(i11, "noticeType");
                            ic.f.v().o("night_update_content", str8);
                            ic.f.v().o("upgrade_tips", strOptString16);
                            ic.f.v().o("google_patch_version", str15);
                            ic.f.v().o("vendor_patch_version", str13);
                            ic.f.v().o("new_otaVersion", str14);
                            ic.f.v().r(1, str12);
                            ic.f.v().o("new_timestamp_h5", strOptString9);
                            ic.f.v().o("new_version_type", strOptString29);
                            ic.f.v().o("versionTypeId", strOptString30);
                            ic.f.v().o("recruitType", strOptString10);
                            ic.f.v().o(str21, str22);
                            ic.f.v().o(str20, str19);
                            ic.f.v().o("new_firstTitle", str7);
                            ic.f.v().o("upgrade_invite_h5_url", str24);
                            ic.f.v().o("upgrade_invite_h5_message", str23);
                            ic.f.v().o("key_target_component_info", jSONArray2.toString());
                            ic.f.v().p("is_recruit", zOptBoolean3);
                            ic.f.v().r(iOptInt4, "gka_req_download");
                            V(1);
                            if (ec.g.r()) {
                                new jc.i(context, r12).b(false);
                            }
                            if (z11) {
                                hc.b.h();
                                hc.b.g(jSONObject6.optString("cota"));
                            }
                            ic.f.v().q(setK);
                            ic.f.v().o("opexTitle", strJ);
                            ic.f.v().o("opexContent", strJ2);
                            ic.f.v().o("opexVersionName", strJ3);
                            if (z10) {
                                i.v().o("newTasteOtaVersion", r15);
                            } else {
                                i.v().m("newTasteOtaVersion");
                            }
                            String strI2 = i.v().i("pre_new_ota_version");
                            if (!TextUtils.isEmpty(str14)) {
                                i.v().o("pre_new_ota_version_id", strOptString8);
                                i.v().o("pre_new_ota_version", str14);
                                i.v().s("check_new_ota_version_time", System.currentTimeMillis());
                            }
                            ic.f.v().p("is_band_width_control", zOptBoolean2);
                            ic.f.v().o("flow_control_version_code", strOptString19);
                            ic.f.v().o("flow_control_aid", strOptString20);
                            ic.f.v().r(0, "flow_control_shards_number");
                            ic.f.v().s("flow_control_current_download_shards_size", j4);
                            ic.f.v().r(i13, "flow_control_shards_count");
                            str26 = str10;
                            r6 = r12;
                            exc = e;
                            str26 = str10;
                            r10 = r12;
                            l.d(str26, "error occur when parsing json");
                            exc.printStackTrace();
                            r6 = r10;
                        }
                        jSONObject5 = jSONObject3;
                        l.c("ResponseParser", "this is streaming update project or is not cross Android version, not support cota.");
                        r30 = r14;
                        z11 = false;
                        r31 = r30;
                        if (z11) {
                            r31 = r32;
                            JSONObject jSONObject16 = new JSONObject(jSONObject5.optString("cota"));
                            r11.f7944b.add(jSONObject16.optString("cotaVersionName"));
                            r11.f7952r.add(jSONObject16.optString("patchMd5"));
                            r11.c.add(11);
                            r11.d.add(Long.valueOf(jSONObject16.optLong("patchSize")));
                            r11.f7947g.add(jSONObject16.optString("downUrl"));
                            r11.f7948h.add(jSONObject16.optString("downUrl"));
                            r11.f7945e.add(jSONObject16.optString("patchMd5"));
                            r11.f7943a.add(jSONObject16.optString("cotaPackageName"));
                            str18 = str9;
                            r11.f7953s.add(str18);
                            r11.f7954t.add(str18);
                            r11.f7955u.add(str18);
                        } else {
                            r31 = r32;
                            str18 = str9;
                        }
                        String strOptString34 = jSONObject5.optString("opex", str18);
                        l.c("ResponseParser", "opexInfo: " + strOptString34);
                        opexPackageHelper$OpexIdCompareResultN = N(r11, strOptString34);
                        if (jSONObject5.has("features")) {
                            strOptString23 = str18;
                            strOptString24 = strOptString23;
                        } else {
                            strOptString23 = str18;
                            strOptString24 = strOptString23;
                        }
                        zOptBoolean3 = jSONObject5.optBoolean("isRecruit", false);
                        ?? V2 = ic.f.v();
                        jSONObject6 = jSONObject5;
                        strI = V2.i("new_otaVersion");
                        iL = n8.g.L();
                        V2.o("pre_new_version_name", strI);
                        V2.o("new_description", strOptString11);
                        V2.o("panel_description", strOptString12);
                        V2.o("new_version_type", strOptString29);
                        V2.o("versionTypeId", strOptString30);
                        V2.o("new_timestamp_h5", strOptString9);
                        V2.o(str16, strOptString21);
                        V2.o(str27, strOptString22);
                        str19 = strOptString22;
                        str20 = str27;
                        V2.o("new_firstTitle", str7);
                        V2.r(iOptInt3, "noticeType");
                        str21 = str16;
                        str22 = strOptString21;
                        V2.o("night_update_content", str8);
                        V2.o("upgrade_tips", strOptString16);
                        V2.o("upgrade_invite_h5_url", strOptString23);
                        V2.o("upgrade_invite_h5_message", strOptString24);
                        str23 = strOptString24;
                        V2.o("recruitType", strOptString10);
                        str24 = strOptString23;
                        V2.p("is_recruit", zOptBoolean3);
                        V2.r(iOptInt2, "param_flag");
                        r15 = r31;
                        V2.o("realOtaVersion", r15);
                        V2.r(iOptInt4, "gka_req_download");
                        V(4);
                        setK = ic.f.v().k(new HashSet());
                        strJ = ic.f.v().j("opexTitle", str18);
                        strJ2 = ic.f.v().j("opexContent", str18);
                        strJ3 = ic.f.v().j("opexVersionName", str18);
                        HashMap map2 = new HashMap();
                        map2.put(str14, n8.g.v0(str14));
                        map2.put(strI, n8.g.v0(strI));
                        if (ic.b.e().m() == 0) {
                            l.c("ResponseParser", "flowcontrol current has not begin download, so update the shards data");
                            ic.f.v().r(0, "flow_control_shards_number");
                            j3 = j2;
                            ic.f.v().s("flow_control_current_download_shards_size", j3);
                            i11 = iOptInt3;
                            i12 = i10;
                            ic.f.v().r(i12, "flow_control_shards_count");
                        } else {
                            i11 = iOptInt3;
                            j3 = j2;
                            i12 = i10;
                        }
                        i13 = i12;
                        ic.f.v().p("is_band_width_control", zOptBoolean2);
                        j4 = j3;
                        ic.f.v().o("flow_control_version_code", strOptString19);
                        ic.f.v().o("flow_control_aid", strOptString20);
                        l.h("ResponseParser", "newOtaVer: " + str14 + " and lastRecordNewVer: " + strI + " ,state=" + iF + " hasCotaPackageUpdate :" + z11 + " opexIdCompareResult " + opexPackageHelper$OpexIdCompareResultN, map2);
                        r12 = r11;
                        if (!E(r12, str14, strI, Boolean.valueOf(z11), opexPackageHelper$OpexIdCompareResultN)) {
                            f0(context, jSONObject6, false);
                            n8.g.L0(context, iL, iOptInt2);
                            return r12;
                        }
                        n8.g.j(context);
                        n8.g.z(context, true);
                        n8.g.C(context);
                        f0(context, jSONObject6, true);
                        str10 = "ResponseParser";
                        ic.f.v().o("old_otaVersion", strX);
                        ic.f.v().o("old_androidVersion", strA);
                        ic.f.v().o("old_colorosVersion", strK0);
                        ic.f.v().o("new_romVer", n8.g.m(strOptString2));
                        ic.f.v().o("new_androidVersion", strOptString3);
                        ic.f.v().r(iOptInt, "new_androidApiLevel");
                        ic.f.v().o("new_colorosVersion", strOptString4);
                        ic.f.v().p("isSecret", zOptBoolean);
                        ic.f.v().o("realAndroidVersion", str17);
                        ic.f.v().o("realOsVersion", str4);
                        ic.f.v().o("realOtaVersion", r15);
                        ic.f.v().o("realRomVersion", str5);
                        ic.f.v().o("new_otaVersion_id", strOptString8);
                        ic.f.v().o("share_content", strOptString13);
                        ic.f.v().o("new_description", strOptString11);
                        ic.f.v().o("panel_description", strOptString12);
                        ic.f.v().r(iOptInt2, "param_flag");
                        ic.f.v().r(i11, "noticeType");
                        ic.f.v().o("night_update_content", str8);
                        ic.f.v().o("upgrade_tips", strOptString16);
                        ic.f.v().o("google_patch_version", str15);
                        ic.f.v().o("vendor_patch_version", str13);
                        ic.f.v().o("new_otaVersion", str14);
                        ic.f.v().r(1, str12);
                        ic.f.v().o("new_timestamp_h5", strOptString9);
                        ic.f.v().o("new_version_type", strOptString29);
                        ic.f.v().o("versionTypeId", strOptString30);
                        ic.f.v().o("recruitType", strOptString10);
                        ic.f.v().o(str21, str22);
                        ic.f.v().o(str20, str19);
                        ic.f.v().o("new_firstTitle", str7);
                        ic.f.v().o("upgrade_invite_h5_url", str24);
                        ic.f.v().o("upgrade_invite_h5_message", str23);
                        ic.f.v().o("key_target_component_info", jSONArray2.toString());
                        ic.f.v().p("is_recruit", zOptBoolean3);
                        ic.f.v().r(iOptInt4, "gka_req_download");
                        V(1);
                        if (ec.g.r()) {
                            new jc.i(context, r12).b(false);
                        }
                        if (z11) {
                            hc.b.h();
                            hc.b.g(jSONObject6.optString("cota"));
                        }
                        ic.f.v().q(setK);
                        ic.f.v().o("opexTitle", strJ);
                        ic.f.v().o("opexContent", strJ2);
                        ic.f.v().o("opexVersionName", strJ3);
                        if (z10) {
                            i.v().o("newTasteOtaVersion", r15);
                        } else {
                            i.v().m("newTasteOtaVersion");
                        }
                        String strI3 = i.v().i("pre_new_ota_version");
                        if (!TextUtils.isEmpty(str14)) {
                            i.v().o("pre_new_ota_version_id", strOptString8);
                            i.v().o("pre_new_ota_version", str14);
                            i.v().s("check_new_ota_version_time", System.currentTimeMillis());
                        }
                        ic.f.v().p("is_band_width_control", zOptBoolean2);
                        ic.f.v().o("flow_control_version_code", strOptString19);
                        ic.f.v().o("flow_control_aid", strOptString20);
                        ic.f.v().r(0, "flow_control_shards_number");
                        ic.f.v().s("flow_control_current_download_shards_size", j4);
                        ic.f.v().r(i13, "flow_control_shards_count");
                        str26 = str10;
                        r6 = r12;
                        exc = e;
                        str26 = str10;
                        r10 = r12;
                        l.d(str26, "error occur when parsing json");
                        exc.printStackTrace();
                        r6 = r10;
                        str26 = "ResponseParser";
                        r10 = r13;
                        l.d(str26, "error occur when parsing json");
                        exc.printStackTrace();
                        r6 = r10;
                    } else {
                        try {
                            if (TextUtils.isEmpty(strOptString28)) {
                                JSONObject jSONObject17 = new JSONObject(strOptString31);
                                String strOptString35 = jSONObject17.optString("sotaName");
                                String strOptString36 = jSONObject17.optString("sotaVersion");
                                String strOptString37 = jSONObject17.optString("sotaVersionPath");
                                JSONObject jSONObject18 = new JSONObject(jSONObject17.optString("moduleMap"));
                                String strOptString38 = jSONObject18.optString("apk");
                                String strOptString39 = jSONObject18.optString("opex");
                                String strOptString40 = jSONObject18.optString("rus");
                                String strOptString41 = jSONObject18.optString("apex");
                                int iOptInt6 = jSONObject17.optInt("isNightUpdate");
                                if ((iOptInt6 & 1) != 1) {
                                    try {
                                        strOptString = jSONObject17.optString("nightUpdateContent");
                                    } catch (Exception e3) {
                                        exc = e3;
                                        r10 = packageListInfo3;
                                        str26 = "ResponseParser";
                                    }
                                } else {
                                    strOptString = "";
                                }
                                String strOptString42 = jSONObject17.optString("url");
                                String strOptString43 = jSONObject17.optString("panel");
                                l.c("ResponseParser", "h5Link : " + strOptString42);
                                l.c("ResponseParser", "panelLink : " + strOptString43);
                                HashMap map3 = new HashMap();
                                map3.put(strOptString37, n8.g.v0(strOptString37));
                                map3.put(strOptString36, n8.g.v0(strOptString36));
                                l.h("ResponseParser", "sota: " + strOptString31, map3);
                                packageListInfo3.N = true;
                                if (k.f11872h.contains(Integer.valueOf(ic.f.v().f("update_state"))) && 1 == com.oplus.ota.shelf.g.c(ic.f.v().i("new_shelf_version_path_array"), strOptString37)) {
                                    l.c("ResponseParser", "same shelf version, skip second stage");
                                    packageListInfo3.M = 1;
                                }
                                ic.f.v().o("pre_new_version_name", ic.f.v().i("new_shelf_version"));
                                ic.f.v().o("night_update_content", strOptString);
                                ic.f.v().r(iOptInt6, "param_flag");
                                ic.f.v().o("shelf_main_ui_url", strOptString42);
                                ic.f.v().o("shelf_panel_url", strOptString43);
                                if (packageListInfo3.M == 1) {
                                    return packageListInfo3;
                                }
                                n8.g.j(context);
                                str2 = "ResponseParser";
                                try {
                                    n8.g.z(context, true);
                                    n8.g.C(context);
                                    packageListInfo2 = packageListInfo3;
                                    try {
                                        ic.f.v().o("new_shelf_name", strOptString35);
                                        ic.f.v().o("new_shelf_version", strOptString36);
                                        ic.f.v().o("night_update_content", strOptString);
                                        ic.f.v().r(iOptInt6, "param_flag");
                                        ic.f.v().o("new_shelf_version_path_array", strOptString37);
                                        ic.f.v().o("new_shelf_apk_list_array", strOptString38);
                                        ic.f.v().o("new_shelf_opex_list_array", strOptString39);
                                        ic.f.v().o("new_shelf_rus_list_array", strOptString40);
                                        ic.f.v().o("new_shelf_apex_list_array", strOptString41);
                                        ic.f.v().o("shelf_main_ui_url", strOptString42);
                                        ic.f.v().o("shelf_panel_url", strOptString43);
                                        return packageListInfo2;
                                    } catch (Exception e10) {
                                        e = e10;
                                    }
                                } catch (Exception e11) {
                                    e = e11;
                                    packageListInfo2 = packageListInfo3;
                                }
                                exc = e;
                                str26 = str2;
                                r10 = packageListInfo2;
                            } else {
                                packageListInfo2 = packageListInfo3;
                                try {
                                    jSONObject = jSONObject9;
                                    jSONArray = new JSONArray(jSONObject.optString("components"));
                                    strX = h.x();
                                    strA = h.a();
                                    strK0 = n8.g.k0();
                                    strOptString2 = jSONObject.optString(Fields.VERSION_NAME_FIELD);
                                    strOptString3 = jSONObject.optString("androidVersion");
                                    iOptInt = jSONObject.optInt("androidApiLevel", -1);
                                    strOptString4 = jSONObject.optString("colorOSVersion");
                                    zOptBoolean = jSONObject.optBoolean("isSecret", false);
                                    strOptString5 = jSONObject.optString("realAndroidVersion");
                                    strOptString6 = jSONObject.optString("realOsVersion");
                                    strX2 = x(strOptString28, jSONObject);
                                    if (TextUtils.isEmpty(strOptString5)) {
                                        str3 = strOptString3;
                                    } else {
                                        str3 = strOptString5;
                                    }
                                    if (TextUtils.isEmpty(strOptString6)) {
                                        str4 = strOptString4;
                                    } else {
                                        str4 = strOptString6;
                                    }
                                    strOptString7 = jSONObject.optString("realVersionName");
                                    if (TextUtils.isEmpty(strOptString7)) {
                                        str5 = strOptString2;
                                    } else {
                                        str5 = strOptString7;
                                    }
                                    strOptString8 = jSONObject.optString(Constants.ID);
                                    strOptString9 = jSONObject.optString("timestampH5");
                                    strOptString10 = jSONObject.optString("recruitType");
                                    try {
                                        l.c("ResponseParser", "newtimestampH5_Upd : " + strOptString9);
                                        l.c("ResponseParser", "recruitType : " + strOptString10);
                                        jSONObject2 = new JSONObject(jSONObject.optString(Message.DESCRIPTION));
                                        strOptString11 = jSONObject2.optString("url");
                                        strOptString12 = jSONObject2.optString("panelUrl");
                                        strOptString13 = jSONObject2.optString("share");
                                        strOptString14 = jSONObject2.optString("firstTitle");
                                        if (TextUtils.isEmpty(strOptString14)) {
                                            try {
                                                str6 = "";
                                                strOptString14 = strOptString14.replaceAll("\n", str6);
                                            } catch (Exception e12) {
                                                exc = e12;
                                                str26 = "ResponseParser";
                                                r10 = packageListInfo2;
                                            }
                                        } else {
                                            str6 = "";
                                        }
                                        iOptInt2 = jSONObject.optInt("paramFlag");
                                        str7 = strOptString14;
                                        if ((iOptInt2 & 1) != 1) {
                                            strOptString15 = jSONObject.optString("nightUpdateContent");
                                        } else {
                                            strOptString15 = str6;
                                        }
                                        strOptString16 = jSONObject.optString("upgradeTips");
                                        iOptInt3 = jSONObject.optInt("noticeType");
                                        str8 = strOptString15;
                                        strOptString17 = jSONObject.optString("securityPatch");
                                        strOptString18 = jSONObject.optString("securityPatchVendor");
                                        str9 = str6;
                                        iOptInt4 = jSONObject.optInt("gkaReq", 0);
                                        zOptBoolean2 = jSONObject.optBoolean("isBandwidthControl", false);
                                        strOptString19 = jSONObject.optString(Fields.VERSION_CODE);
                                        strOptString20 = jSONObject.optString("aid");
                                        if (n8.g.S0(strOptString3) && !n8.g.y1(context) && !n8.g.K1(strOptString28)) {
                                            ed.a.D(context, -13, 10);
                                            return null;
                                        }
                                        jSONArray2 = new JSONArray();
                                        if (jSONArray.length() != 0) {
                                            l.d("ResponseParser", "No components update!");
                                            return null;
                                        }
                                        j2 = 0;
                                        i9 = 0;
                                        zI = false;
                                        i10 = 0;
                                        r11 = strX2;
                                        while (i9 < jSONArray.length()) {
                                            try {
                                                try {
                                                    try {
                                                        JSONObject jSONObject19 = jSONArray.getJSONObject(i9);
                                                        JSONArray jSONArray4 = jSONArray;
                                                        String str310 = str29;
                                                        String str311 = strOptString28;
                                                        String strOptString310 = jSONObject19.optString(str310);
                                                        JSONObject jSONObject110 = jSONObject;
                                                        String str312 = str28;
                                                        String str313 = str3;
                                                        strOptString26 = jSONObject19.optString(str312);
                                                        String str314 = str30;
                                                        JSONObject jSONObject111 = jSONObject2;
                                                        jSONObject7 = new JSONObject(jSONObject19.optString("componentPackets"));
                                                        jOptLong = jSONObject7.optLong("shardsSize");
                                                        j10 = jSONObject7.getLong("size");
                                                        if (jOptLong >= 104857600 || jOptLong > j10) {
                                                            jOptLong = 1073741824;
                                                        }
                                                        if (j10 % jOptLong == 0) {
                                                            i14 = (int) (j10 / jOptLong);
                                                        } else {
                                                            i14 = ((int) (j10 / jOptLong)) + 1;
                                                        }
                                                        i10 = i14;
                                                        if (j10 < jOptLong) {
                                                            j11 = j10;
                                                        } else {
                                                            j11 = jOptLong;
                                                        }
                                                        try {
                                                            packageListInfo2.f7944b.add(strOptString310);
                                                            ArrayList arrayList5 = packageListInfo2.f7952r;
                                                            String str315 = strOptString17;
                                                            arrayList5.add(jSONObject19.optString("componentId"));
                                                            iOptInt5 = jSONObject7.optInt(Message.TYPE);
                                                            packageListInfo2.c.add(Integer.valueOf(iOptInt5));
                                                            packageListInfo2.d.add(Long.valueOf(j10));
                                                            strOptString27 = jSONObject7.optString("md5");
                                                            ArrayList arrayList6 = packageListInfo2.f7945e;
                                                            if (strOptString27 == null) {
                                                                strTrim = str9;
                                                            } else {
                                                                strTrim = strOptString27.trim();
                                                            }
                                                            arrayList6.add(strTrim);
                                                            packageListInfo2.f7947g.add(jSONObject7.optString(str31));
                                                            packageListInfo2.f7948h.add(jSONObject7.optString("manualUrl"));
                                                            b0(jSONObject7, packageListInfo2);
                                                            ArrayList arrayList7 = packageListInfo2.f7943a;
                                                            StringBuilder sb3 = new StringBuilder();
                                                            sb3.append(strOptString26);
                                                            String str316 = str31;
                                                            sb3.append("_");
                                                            sb3.append(strOptString310);
                                                            if (iOptInt5 == 0) {
                                                                str25 = "_patch";
                                                            } else {
                                                                str25 = "_all";
                                                            }
                                                            sb3.append(str25);
                                                            arrayList7.add(sb3.toString());
                                                            packageListInfo2.I.add(jSONObject7.optString("pcdnAutoUrl"));
                                                            packageListInfo2.H.add(Long.valueOf(jOptLong));
                                                            l.c("ResponseParser", "flowcontrol shardsSize is " + packageListInfo2.H.get(i9) + " size is " + packageListInfo2.d.get(i9) + " packageName is " + ((String) packageListInfo2.f7943a.get(i9)));
                                                            JSONObject jSONObject112 = new JSONObject();
                                                            jSONObject112.put(str312, strOptString26);
                                                            jSONObject112.put(str310, strOptString310);
                                                            jSONArray2.put(jSONObject112);
                                                            if ("my_manifest".equals(strOptString26)) {
                                                                zI = I(jSONObject7);
                                                            }
                                                            i9++;
                                                            str3 = str313;
                                                            strOptString28 = str311;
                                                            strOptString17 = str315;
                                                            str30 = str314;
                                                            str31 = str316;
                                                            strOptString18 = strOptString18;
                                                            j2 = j11;
                                                            str29 = str310;
                                                            str28 = str312;
                                                            packageListInfo2 = packageListInfo2;
                                                            r11 = r11;
                                                            jSONArray = jSONArray4;
                                                            jSONObject = jSONObject110;
                                                            jSONObject2 = jSONObject111;
                                                        } catch (Exception unused) {
                                                            l.c("ResponseParser", "json modules error");
                                                            return null;
                                                        }
                                                    } catch (Exception unused2) {
                                                    }
                                                } catch (Exception e13) {
                                                    exc = e13;
                                                    r13 = r11;
                                                }
                                            } catch (Exception e14) {
                                                e = e14;
                                                str10 = "ResponseParser";
                                                r12 = packageListInfo2;
                                            }
                                        }
                                        str11 = str3;
                                        String str317 = str31;
                                        jSONObject3 = jSONObject;
                                        str12 = str30;
                                        str13 = strOptString18;
                                        str14 = strOptString28;
                                        jSONObject4 = jSONObject2;
                                        r14 = r11;
                                        r11 = packageListInfo2;
                                        str15 = strOptString17;
                                        if (!zI) {
                                            try {
                                                l.c("ResponseParser", "jump the payload premise");
                                            } catch (Exception e15) {
                                                e = e15;
                                                r12 = r11;
                                                str10 = "ResponseParser";
                                                exc = e;
                                                str26 = str10;
                                                r10 = r12;
                                                l.d(str26, "error occur when parsing json");
                                                exc.printStackTrace();
                                                r6 = r10;
                                                r6 = packageListInfo;
                                                arrayList = r6.f7943a;
                                                if (arrayList == null) {
                                                }
                                                l.c(str26, "check update error, parseOTAUpdateResponse return null");
                                                return null;
                                            }
                                        } else if (TextUtils.equals(str, "manual")) {
                                            l.c("ResponseParser", "manual query jump the payload premise");
                                        } else {
                                            iG = ec.f.i().g();
                                            if (iG != 0) {
                                                z12 = true;
                                            } else {
                                                z12 = false;
                                            }
                                            if (z12) {
                                                l.c("ResponseParser", "check payload premise failed return, reason:" + iG);
                                                ed.a.E(context, -44, 10, iG);
                                                n8.g.j(context);
                                                n8.g.z(context, true);
                                                n8.g.C(context);
                                                return null;
                                            }
                                        }
                                        if (n8.g.F1(r14)) {
                                            return null;
                                        }
                                        if (!n8.g.f1(str15, h.n())) {
                                            l.b("The current version of Google Patch is higher than the detected version, return null!");
                                            ed.a.D(context, -23, 10);
                                            return null;
                                        }
                                        if (!n8.g.f1(str13, h.F())) {
                                            l.b("The current version of Vendor Patch is higher than the detected version, return null!");
                                            ed.a.D(context, -24, 10);
                                            return null;
                                        }
                                        try {
                                            JSONObject jSONObject113 = new JSONObject(jSONObject4.getString("movie"));
                                            str16 = "poster";
                                            try {
                                                try {
                                                    try {
                                                        strOptString21 = jSONObject113.optString(str16);
                                                        str27 = str27;
                                                        try {
                                                            strOptString22 = jSONObject113.optString(str27);
                                                        } catch (Exception e16) {
                                                            exc2 = e16;
                                                            l.c("ResponseParser", "create json object movie error : " + exc2.getMessage());
                                                            strOptString22 = str9;
                                                        }
                                                    } catch (Exception e17) {
                                                        e = e17;
                                                        exc2 = e;
                                                        strOptString21 = str9;
                                                        l.c("ResponseParser", "create json object movie error : " + exc2.getMessage());
                                                        strOptString22 = str9;
                                                        iF = ic.f.v().f(str12);
                                                        if (ec.g.r()) {
                                                            str17 = str11;
                                                            if (n8.g.R0(context, str17)) {
                                                                r32 = r14;
                                                                if (iF < 2) {
                                                                    jSONObject5 = jSONObject3;
                                                                    strOptString25 = jSONObject5.optString("cota");
                                                                    if (TextUtils.isEmpty(strOptString25)) {
                                                                        boolean zD2 = hc.b.d(strOptString25);
                                                                        jSONArray2 = jSONArray2;
                                                                        z11 = zD2;
                                                                    } else {
                                                                        jSONArray2 = jSONArray2;
                                                                        l.c("ResponseParser", "not include cota info.");
                                                                        r30 = r32;
                                                                    }
                                                                } else {
                                                                    jSONArray2 = jSONArray2;
                                                                    jSONObject5 = jSONObject3;
                                                                    l.c("ResponseParser", "ota is downloading, not to update cota.");
                                                                    r30 = r32;
                                                                }
                                                                z11 = false;
                                                                r31 = r30;
                                                            }
                                                            if (z11) {
                                                                r31 = r32;
                                                                try {
                                                                    JSONObject jSONObject114 = new JSONObject(jSONObject5.optString("cota"));
                                                                    r11.f7944b.add(jSONObject114.optString("cotaVersionName"));
                                                                    r11.f7952r.add(jSONObject114.optString("patchMd5"));
                                                                    r11.c.add(11);
                                                                    r11.d.add(Long.valueOf(jSONObject114.optLong("patchSize")));
                                                                    r11.f7947g.add(jSONObject114.optString("downUrl"));
                                                                    r11.f7948h.add(jSONObject114.optString("downUrl"));
                                                                    r11.f7945e.add(jSONObject114.optString("patchMd5"));
                                                                    r11.f7943a.add(jSONObject114.optString("cotaPackageName"));
                                                                    str18 = str9;
                                                                    r11.f7953s.add(str18);
                                                                    r11.f7954t.add(str18);
                                                                    r11.f7955u.add(str18);
                                                                } catch (Exception e18) {
                                                                    l.d("ResponseParser", "parse cota failed:" + e18.toString());
                                                                    return null;
                                                                }
                                                            } else {
                                                                r31 = r32;
                                                                str18 = str9;
                                                            }
                                                            String strOptString311 = jSONObject5.optString("opex", str18);
                                                            l.c("ResponseParser", "opexInfo: " + strOptString311);
                                                            opexPackageHelper$OpexIdCompareResultN = N(r11, strOptString311);
                                                            if (jSONObject5.has("features")) {
                                                                strOptString23 = str18;
                                                                strOptString24 = strOptString23;
                                                            } else {
                                                                strOptString23 = str18;
                                                                strOptString24 = strOptString23;
                                                            }
                                                            zOptBoolean3 = jSONObject5.optBoolean("isRecruit", false);
                                                            ?? V3 = ic.f.v();
                                                            jSONObject6 = jSONObject5;
                                                            strI = V3.i("new_otaVersion");
                                                            iL = n8.g.L();
                                                            V3.o("pre_new_version_name", strI);
                                                            V3.o("new_description", strOptString11);
                                                            V3.o("panel_description", strOptString12);
                                                            V3.o("new_version_type", strOptString29);
                                                            V3.o("versionTypeId", strOptString30);
                                                            V3.o("new_timestamp_h5", strOptString9);
                                                            V3.o(str16, strOptString21);
                                                            V3.o(str27, strOptString22);
                                                            str19 = strOptString22;
                                                            str20 = str27;
                                                            V3.o("new_firstTitle", str7);
                                                            V3.r(iOptInt3, "noticeType");
                                                            str21 = str16;
                                                            str22 = strOptString21;
                                                            V3.o("night_update_content", str8);
                                                            V3.o("upgrade_tips", strOptString16);
                                                            V3.o("upgrade_invite_h5_url", strOptString23);
                                                            V3.o("upgrade_invite_h5_message", strOptString24);
                                                            str23 = strOptString24;
                                                            V3.o("recruitType", strOptString10);
                                                            str24 = strOptString23;
                                                            V3.p("is_recruit", zOptBoolean3);
                                                            V3.r(iOptInt2, "param_flag");
                                                            r15 = r31;
                                                            V3.o("realOtaVersion", r15);
                                                            V3.r(iOptInt4, "gka_req_download");
                                                            V(4);
                                                            setK = ic.f.v().k(new HashSet());
                                                            strJ = ic.f.v().j("opexTitle", str18);
                                                            strJ2 = ic.f.v().j("opexContent", str18);
                                                            strJ3 = ic.f.v().j("opexVersionName", str18);
                                                            HashMap map4 = new HashMap();
                                                            map4.put(str14, n8.g.v0(str14));
                                                            map4.put(strI, n8.g.v0(strI));
                                                            if (ic.b.e().m() == 0) {
                                                                try {
                                                                    l.c("ResponseParser", "flowcontrol current has not begin download, so update the shards data");
                                                                    ic.f.v().r(0, "flow_control_shards_number");
                                                                    j3 = j2;
                                                                    ic.f.v().s("flow_control_current_download_shards_size", j3);
                                                                    i11 = iOptInt3;
                                                                    i12 = i10;
                                                                    ic.f.v().r(i12, "flow_control_shards_count");
                                                                } catch (Exception e19) {
                                                                    exc = e19;
                                                                    str26 = "ResponseParser";
                                                                    r10 = r11;
                                                                    l.d(str26, "error occur when parsing json");
                                                                    exc.printStackTrace();
                                                                    r6 = r10;
                                                                }
                                                            } else {
                                                                i11 = iOptInt3;
                                                                j3 = j2;
                                                                i12 = i10;
                                                            }
                                                            i13 = i12;
                                                            ic.f.v().p("is_band_width_control", zOptBoolean2);
                                                            j4 = j3;
                                                            ic.f.v().o("flow_control_version_code", strOptString19);
                                                            ic.f.v().o("flow_control_aid", strOptString20);
                                                            l.h("ResponseParser", "newOtaVer: " + str14 + " and lastRecordNewVer: " + strI + " ,state=" + iF + " hasCotaPackageUpdate :" + z11 + " opexIdCompareResult " + opexPackageHelper$OpexIdCompareResultN, map4);
                                                            r12 = r11;
                                                            if (!E(r12, str14, strI, Boolean.valueOf(z11), opexPackageHelper$OpexIdCompareResultN)) {
                                                                n8.g.j(context);
                                                                n8.g.z(context, true);
                                                                n8.g.C(context);
                                                                f0(context, jSONObject6, true);
                                                                str10 = "ResponseParser";
                                                                try {
                                                                    ic.f.v().o("old_otaVersion", strX);
                                                                    ic.f.v().o("old_androidVersion", strA);
                                                                    ic.f.v().o("old_colorosVersion", strK0);
                                                                    ic.f.v().o("new_romVer", n8.g.m(strOptString2));
                                                                    ic.f.v().o("new_androidVersion", strOptString3);
                                                                    ic.f.v().r(iOptInt, "new_androidApiLevel");
                                                                    ic.f.v().o("new_colorosVersion", strOptString4);
                                                                    ic.f.v().p("isSecret", zOptBoolean);
                                                                    ic.f.v().o("realAndroidVersion", str17);
                                                                    ic.f.v().o("realOsVersion", str4);
                                                                    ic.f.v().o("realOtaVersion", r15);
                                                                    ic.f.v().o("realRomVersion", str5);
                                                                    ic.f.v().o("new_otaVersion_id", strOptString8);
                                                                    ic.f.v().o("share_content", strOptString13);
                                                                    ic.f.v().o("new_description", strOptString11);
                                                                    ic.f.v().o("panel_description", strOptString12);
                                                                    ic.f.v().r(iOptInt2, "param_flag");
                                                                    ic.f.v().r(i11, "noticeType");
                                                                    ic.f.v().o("night_update_content", str8);
                                                                    ic.f.v().o("upgrade_tips", strOptString16);
                                                                    ic.f.v().o("google_patch_version", str15);
                                                                    ic.f.v().o("vendor_patch_version", str13);
                                                                    ic.f.v().o("new_otaVersion", str14);
                                                                    ic.f.v().r(1, str12);
                                                                    ic.f.v().o("new_timestamp_h5", strOptString9);
                                                                    ic.f.v().o("new_version_type", strOptString29);
                                                                    ic.f.v().o("versionTypeId", strOptString30);
                                                                    ic.f.v().o("recruitType", strOptString10);
                                                                    ic.f.v().o(str21, str22);
                                                                    ic.f.v().o(str20, str19);
                                                                    ic.f.v().o("new_firstTitle", str7);
                                                                    ic.f.v().o("upgrade_invite_h5_url", str24);
                                                                    ic.f.v().o("upgrade_invite_h5_message", str23);
                                                                    ic.f.v().o("key_target_component_info", jSONArray2.toString());
                                                                    ic.f.v().p("is_recruit", zOptBoolean3);
                                                                    ic.f.v().r(iOptInt4, "gka_req_download");
                                                                    V(1);
                                                                    if (ec.g.r()) {
                                                                        new jc.i(context, r12).b(false);
                                                                    }
                                                                    if (z11) {
                                                                        hc.b.h();
                                                                        hc.b.g(jSONObject6.optString("cota"));
                                                                    }
                                                                    ic.f.v().q(setK);
                                                                    ic.f.v().o("opexTitle", strJ);
                                                                    ic.f.v().o("opexContent", strJ2);
                                                                    ic.f.v().o("opexVersionName", strJ3);
                                                                    if (z10) {
                                                                        i.v().o("newTasteOtaVersion", r15);
                                                                    } else {
                                                                        i.v().m("newTasteOtaVersion");
                                                                    }
                                                                    String strI4 = i.v().i("pre_new_ota_version");
                                                                    if (!TextUtils.isEmpty(str14)) {
                                                                        i.v().o("pre_new_ota_version_id", strOptString8);
                                                                        i.v().o("pre_new_ota_version", str14);
                                                                        i.v().s("check_new_ota_version_time", System.currentTimeMillis());
                                                                    }
                                                                    ic.f.v().p("is_band_width_control", zOptBoolean2);
                                                                    ic.f.v().o("flow_control_version_code", strOptString19);
                                                                    ic.f.v().o("flow_control_aid", strOptString20);
                                                                    ic.f.v().r(0, "flow_control_shards_number");
                                                                    ic.f.v().s("flow_control_current_download_shards_size", j4);
                                                                    ic.f.v().r(i13, "flow_control_shards_count");
                                                                    str26 = str10;
                                                                    r6 = r12;
                                                                } catch (Exception e20) {
                                                                    e = e20;
                                                                    exc = e;
                                                                    str26 = str10;
                                                                    r10 = r12;
                                                                    l.d(str26, "error occur when parsing json");
                                                                    exc.printStackTrace();
                                                                    r6 = r10;
                                                                }
                                                                r6 = packageListInfo;
                                                                arrayList = r6.f7943a;
                                                                if (arrayList == null) {
                                                                }
                                                                l.c(str26, "check update error, parseOTAUpdateResponse return null");
                                                                return null;
                                                            }
                                                            try {
                                                                f0(context, jSONObject6, false);
                                                                n8.g.L0(context, iL, iOptInt2);
                                                                return r12;
                                                            } catch (Exception e21) {
                                                                exc = e21;
                                                                r13 = r12;
                                                            }
                                                            exc = e;
                                                            str26 = str10;
                                                            r10 = r12;
                                                            l.d(str26, "error occur when parsing json");
                                                            exc.printStackTrace();
                                                            r6 = r10;
                                                            r6 = packageListInfo;
                                                            arrayList = r6.f7943a;
                                                            if (arrayList == null) {
                                                            }
                                                            l.c(str26, "check update error, parseOTAUpdateResponse return null");
                                                            return null;
                                                        }
                                                        str17 = str11;
                                                        jSONObject5 = jSONObject3;
                                                        l.c("ResponseParser", "this is streaming update project or is not cross Android version, not support cota.");
                                                        r30 = r14;
                                                        z11 = false;
                                                        r31 = r30;
                                                        if (z11) {
                                                            r31 = r32;
                                                            JSONObject jSONObject115 = new JSONObject(jSONObject5.optString("cota"));
                                                            r11.f7944b.add(jSONObject115.optString("cotaVersionName"));
                                                            r11.f7952r.add(jSONObject115.optString("patchMd5"));
                                                            r11.c.add(11);
                                                            r11.d.add(Long.valueOf(jSONObject115.optLong("patchSize")));
                                                            r11.f7947g.add(jSONObject115.optString("downUrl"));
                                                            r11.f7948h.add(jSONObject115.optString("downUrl"));
                                                            r11.f7945e.add(jSONObject115.optString("patchMd5"));
                                                            r11.f7943a.add(jSONObject115.optString("cotaPackageName"));
                                                            str18 = str9;
                                                            r11.f7953s.add(str18);
                                                            r11.f7954t.add(str18);
                                                            r11.f7955u.add(str18);
                                                        } else {
                                                            r31 = r32;
                                                            str18 = str9;
                                                        }
                                                        String strOptString312 = jSONObject5.optString("opex", str18);
                                                        l.c("ResponseParser", "opexInfo: " + strOptString312);
                                                        opexPackageHelper$OpexIdCompareResultN = N(r11, strOptString312);
                                                        if (jSONObject5.has("features")) {
                                                            strOptString23 = str18;
                                                            strOptString24 = strOptString23;
                                                        } else {
                                                            strOptString23 = str18;
                                                            strOptString24 = strOptString23;
                                                        }
                                                        zOptBoolean3 = jSONObject5.optBoolean("isRecruit", false);
                                                        ?? V4 = ic.f.v();
                                                        jSONObject6 = jSONObject5;
                                                        strI = V4.i("new_otaVersion");
                                                        iL = n8.g.L();
                                                        V4.o("pre_new_version_name", strI);
                                                        V4.o("new_description", strOptString11);
                                                        V4.o("panel_description", strOptString12);
                                                        V4.o("new_version_type", strOptString29);
                                                        V4.o("versionTypeId", strOptString30);
                                                        V4.o("new_timestamp_h5", strOptString9);
                                                        V4.o(str16, strOptString21);
                                                        V4.o(str27, strOptString22);
                                                        str19 = strOptString22;
                                                        str20 = str27;
                                                        V4.o("new_firstTitle", str7);
                                                        V4.r(iOptInt3, "noticeType");
                                                        str21 = str16;
                                                        str22 = strOptString21;
                                                        V4.o("night_update_content", str8);
                                                        V4.o("upgrade_tips", strOptString16);
                                                        V4.o("upgrade_invite_h5_url", strOptString23);
                                                        V4.o("upgrade_invite_h5_message", strOptString24);
                                                        str23 = strOptString24;
                                                        V4.o("recruitType", strOptString10);
                                                        str24 = strOptString23;
                                                        V4.p("is_recruit", zOptBoolean3);
                                                        V4.r(iOptInt2, "param_flag");
                                                        r15 = r31;
                                                        V4.o("realOtaVersion", r15);
                                                        V4.r(iOptInt4, "gka_req_download");
                                                        V(4);
                                                        setK = ic.f.v().k(new HashSet());
                                                        strJ = ic.f.v().j("opexTitle", str18);
                                                        strJ2 = ic.f.v().j("opexContent", str18);
                                                        strJ3 = ic.f.v().j("opexVersionName", str18);
                                                        HashMap map5 = new HashMap();
                                                        map5.put(str14, n8.g.v0(str14));
                                                        map5.put(strI, n8.g.v0(strI));
                                                        if (ic.b.e().m() == 0) {
                                                            l.c("ResponseParser", "flowcontrol current has not begin download, so update the shards data");
                                                            ic.f.v().r(0, "flow_control_shards_number");
                                                            j3 = j2;
                                                            ic.f.v().s("flow_control_current_download_shards_size", j3);
                                                            i11 = iOptInt3;
                                                            i12 = i10;
                                                            ic.f.v().r(i12, "flow_control_shards_count");
                                                        } else {
                                                            i11 = iOptInt3;
                                                            j3 = j2;
                                                            i12 = i10;
                                                        }
                                                        i13 = i12;
                                                        ic.f.v().p("is_band_width_control", zOptBoolean2);
                                                        j4 = j3;
                                                        ic.f.v().o("flow_control_version_code", strOptString19);
                                                        ic.f.v().o("flow_control_aid", strOptString20);
                                                        l.h("ResponseParser", "newOtaVer: " + str14 + " and lastRecordNewVer: " + strI + " ,state=" + iF + " hasCotaPackageUpdate :" + z11 + " opexIdCompareResult " + opexPackageHelper$OpexIdCompareResultN, map5);
                                                        r12 = r11;
                                                        if (!E(r12, str14, strI, Boolean.valueOf(z11), opexPackageHelper$OpexIdCompareResultN)) {
                                                            f0(context, jSONObject6, false);
                                                            n8.g.L0(context, iL, iOptInt2);
                                                            return r12;
                                                        }
                                                        n8.g.j(context);
                                                        n8.g.z(context, true);
                                                        n8.g.C(context);
                                                        f0(context, jSONObject6, true);
                                                        str10 = "ResponseParser";
                                                        ic.f.v().o("old_otaVersion", strX);
                                                        ic.f.v().o("old_androidVersion", strA);
                                                        ic.f.v().o("old_colorosVersion", strK0);
                                                        ic.f.v().o("new_romVer", n8.g.m(strOptString2));
                                                        ic.f.v().o("new_androidVersion", strOptString3);
                                                        ic.f.v().r(iOptInt, "new_androidApiLevel");
                                                        ic.f.v().o("new_colorosVersion", strOptString4);
                                                        ic.f.v().p("isSecret", zOptBoolean);
                                                        ic.f.v().o("realAndroidVersion", str17);
                                                        ic.f.v().o("realOsVersion", str4);
                                                        ic.f.v().o("realOtaVersion", r15);
                                                        ic.f.v().o("realRomVersion", str5);
                                                        ic.f.v().o("new_otaVersion_id", strOptString8);
                                                        ic.f.v().o("share_content", strOptString13);
                                                        ic.f.v().o("new_description", strOptString11);
                                                        ic.f.v().o("panel_description", strOptString12);
                                                        ic.f.v().r(iOptInt2, "param_flag");
                                                        ic.f.v().r(i11, "noticeType");
                                                        ic.f.v().o("night_update_content", str8);
                                                        ic.f.v().o("upgrade_tips", strOptString16);
                                                        ic.f.v().o("google_patch_version", str15);
                                                        ic.f.v().o("vendor_patch_version", str13);
                                                        ic.f.v().o("new_otaVersion", str14);
                                                        ic.f.v().r(1, str12);
                                                        ic.f.v().o("new_timestamp_h5", strOptString9);
                                                        ic.f.v().o("new_version_type", strOptString29);
                                                        ic.f.v().o("versionTypeId", strOptString30);
                                                        ic.f.v().o("recruitType", strOptString10);
                                                        ic.f.v().o(str21, str22);
                                                        ic.f.v().o(str20, str19);
                                                        ic.f.v().o("new_firstTitle", str7);
                                                        ic.f.v().o("upgrade_invite_h5_url", str24);
                                                        ic.f.v().o("upgrade_invite_h5_message", str23);
                                                        ic.f.v().o("key_target_component_info", jSONArray2.toString());
                                                        ic.f.v().p("is_recruit", zOptBoolean3);
                                                        ic.f.v().r(iOptInt4, "gka_req_download");
                                                        V(1);
                                                        if (ec.g.r()) {
                                                            new jc.i(context, r12).b(false);
                                                        }
                                                        if (z11) {
                                                            hc.b.h();
                                                            hc.b.g(jSONObject6.optString("cota"));
                                                        }
                                                        ic.f.v().q(setK);
                                                        ic.f.v().o("opexTitle", strJ);
                                                        ic.f.v().o("opexContent", strJ2);
                                                        ic.f.v().o("opexVersionName", strJ3);
                                                        if (z10) {
                                                            i.v().o("newTasteOtaVersion", r15);
                                                        } else {
                                                            i.v().m("newTasteOtaVersion");
                                                        }
                                                        String strI5 = i.v().i("pre_new_ota_version");
                                                        if (!TextUtils.isEmpty(str14)) {
                                                            i.v().o("pre_new_ota_version_id", strOptString8);
                                                            i.v().o("pre_new_ota_version", str14);
                                                            i.v().s("check_new_ota_version_time", System.currentTimeMillis());
                                                        }
                                                        ic.f.v().p("is_band_width_control", zOptBoolean2);
                                                        ic.f.v().o("flow_control_version_code", strOptString19);
                                                        ic.f.v().o("flow_control_aid", strOptString20);
                                                        ic.f.v().r(0, "flow_control_shards_number");
                                                        ic.f.v().s("flow_control_current_download_shards_size", j4);
                                                        ic.f.v().r(i13, "flow_control_shards_count");
                                                        str26 = str10;
                                                        r6 = r12;
                                                        r6 = packageListInfo;
                                                        arrayList = r6.f7943a;
                                                        if (arrayList == null) {
                                                        }
                                                        l.c(str26, "check update error, parseOTAUpdateResponse return null");
                                                        return null;
                                                        exc = e;
                                                        str26 = str10;
                                                        r10 = r12;
                                                        l.d(str26, "error occur when parsing json");
                                                        exc.printStackTrace();
                                                        r6 = r10;
                                                        r6 = packageListInfo;
                                                        arrayList = r6.f7943a;
                                                        if (arrayList == null) {
                                                        }
                                                        l.c(str26, "check update error, parseOTAUpdateResponse return null");
                                                        return null;
                                                    }
                                                    try {
                                                        if (ec.g.r()) {
                                                            str17 = str11;
                                                            if (n8.g.R0(context, str17)) {
                                                                r32 = r14;
                                                                if (iF < 2) {
                                                                    jSONObject5 = jSONObject3;
                                                                    strOptString25 = jSONObject5.optString("cota");
                                                                    if (TextUtils.isEmpty(strOptString25)) {
                                                                        boolean zD3 = hc.b.d(strOptString25);
                                                                        jSONArray2 = jSONArray2;
                                                                        z11 = zD3;
                                                                    } else {
                                                                        jSONArray2 = jSONArray2;
                                                                        l.c("ResponseParser", "not include cota info.");
                                                                        r30 = r32;
                                                                    }
                                                                } else {
                                                                    jSONArray2 = jSONArray2;
                                                                    jSONObject5 = jSONObject3;
                                                                    l.c("ResponseParser", "ota is downloading, not to update cota.");
                                                                    r30 = r32;
                                                                }
                                                                z11 = false;
                                                                r31 = r30;
                                                            }
                                                            if (z11) {
                                                                r31 = r32;
                                                                JSONObject jSONObject116 = new JSONObject(jSONObject5.optString("cota"));
                                                                r11.f7944b.add(jSONObject116.optString("cotaVersionName"));
                                                                r11.f7952r.add(jSONObject116.optString("patchMd5"));
                                                                r11.c.add(11);
                                                                r11.d.add(Long.valueOf(jSONObject116.optLong("patchSize")));
                                                                r11.f7947g.add(jSONObject116.optString("downUrl"));
                                                                r11.f7948h.add(jSONObject116.optString("downUrl"));
                                                                r11.f7945e.add(jSONObject116.optString("patchMd5"));
                                                                r11.f7943a.add(jSONObject116.optString("cotaPackageName"));
                                                                str18 = str9;
                                                                r11.f7953s.add(str18);
                                                                r11.f7954t.add(str18);
                                                                r11.f7955u.add(str18);
                                                            } else {
                                                                r31 = r32;
                                                                str18 = str9;
                                                            }
                                                            String strOptString313 = jSONObject5.optString("opex", str18);
                                                            l.c("ResponseParser", "opexInfo: " + strOptString313);
                                                            opexPackageHelper$OpexIdCompareResultN = N(r11, strOptString313);
                                                            if (jSONObject5.has("features") || jSONObject5.isNull("features")) {
                                                                strOptString23 = str18;
                                                                strOptString24 = strOptString23;
                                                            } else {
                                                                JSONObject jSONObject20 = new JSONObject(jSONObject5.getString("features"));
                                                                l.g("ResponseParser", "newUpgradeInviteH5Info=" + jSONObject20);
                                                                strOptString23 = jSONObject20.optString(str317);
                                                                try {
                                                                    strOptString24 = jSONObject20.optString(Message.MESSAGE);
                                                                } catch (Exception e22) {
                                                                    exc3 = e22;
                                                                    l.c("ResponseParser", "create jsonObject UpgradeInviteH5Info error : " + exc3.getMessage());
                                                                    strOptString24 = str18;
                                                                    strOptString23 = strOptString23;
                                                                }
                                                            }
                                                            zOptBoolean3 = jSONObject5.optBoolean("isRecruit", false);
                                                            ?? V5 = ic.f.v();
                                                            jSONObject6 = jSONObject5;
                                                            strI = V5.i("new_otaVersion");
                                                            iL = n8.g.L();
                                                            V5.o("pre_new_version_name", strI);
                                                            V5.o("new_description", strOptString11);
                                                            V5.o("panel_description", strOptString12);
                                                            V5.o("new_version_type", strOptString29);
                                                            V5.o("versionTypeId", strOptString30);
                                                            V5.o("new_timestamp_h5", strOptString9);
                                                            V5.o(str16, strOptString21);
                                                            V5.o(str27, strOptString22);
                                                            str19 = strOptString22;
                                                            str20 = str27;
                                                            V5.o("new_firstTitle", str7);
                                                            V5.r(iOptInt3, "noticeType");
                                                            str21 = str16;
                                                            str22 = strOptString21;
                                                            V5.o("night_update_content", str8);
                                                            V5.o("upgrade_tips", strOptString16);
                                                            V5.o("upgrade_invite_h5_url", strOptString23);
                                                            V5.o("upgrade_invite_h5_message", strOptString24);
                                                            str23 = strOptString24;
                                                            V5.o("recruitType", strOptString10);
                                                            str24 = strOptString23;
                                                            V5.p("is_recruit", zOptBoolean3);
                                                            V5.r(iOptInt2, "param_flag");
                                                            r15 = r31;
                                                            V5.o("realOtaVersion", r15);
                                                            V5.r(iOptInt4, "gka_req_download");
                                                            V(4);
                                                            setK = ic.f.v().k(new HashSet());
                                                            strJ = ic.f.v().j("opexTitle", str18);
                                                            strJ2 = ic.f.v().j("opexContent", str18);
                                                            strJ3 = ic.f.v().j("opexVersionName", str18);
                                                            HashMap map6 = new HashMap();
                                                            map6.put(str14, n8.g.v0(str14));
                                                            map6.put(strI, n8.g.v0(strI));
                                                            if (ic.b.e().m() == 0) {
                                                                l.c("ResponseParser", "flowcontrol current has not begin download, so update the shards data");
                                                                ic.f.v().r(0, "flow_control_shards_number");
                                                                j3 = j2;
                                                                ic.f.v().s("flow_control_current_download_shards_size", j3);
                                                                i11 = iOptInt3;
                                                                i12 = i10;
                                                                ic.f.v().r(i12, "flow_control_shards_count");
                                                            } else {
                                                                i11 = iOptInt3;
                                                                j3 = j2;
                                                                i12 = i10;
                                                            }
                                                            i13 = i12;
                                                            ic.f.v().p("is_band_width_control", zOptBoolean2);
                                                            j4 = j3;
                                                            ic.f.v().o("flow_control_version_code", strOptString19);
                                                            ic.f.v().o("flow_control_aid", strOptString20);
                                                            l.h("ResponseParser", "newOtaVer: " + str14 + " and lastRecordNewVer: " + strI + " ,state=" + iF + " hasCotaPackageUpdate :" + z11 + " opexIdCompareResult " + opexPackageHelper$OpexIdCompareResultN, map6);
                                                            r12 = r11;
                                                            if (!E(r12, str14, strI, Boolean.valueOf(z11), opexPackageHelper$OpexIdCompareResultN)) {
                                                                f0(context, jSONObject6, false);
                                                                n8.g.L0(context, iL, iOptInt2);
                                                                return r12;
                                                            }
                                                            n8.g.j(context);
                                                            n8.g.z(context, true);
                                                            n8.g.C(context);
                                                            f0(context, jSONObject6, true);
                                                            str10 = "ResponseParser";
                                                            ic.f.v().o("old_otaVersion", strX);
                                                            ic.f.v().o("old_androidVersion", strA);
                                                            ic.f.v().o("old_colorosVersion", strK0);
                                                            ic.f.v().o("new_romVer", n8.g.m(strOptString2));
                                                            ic.f.v().o("new_androidVersion", strOptString3);
                                                            ic.f.v().r(iOptInt, "new_androidApiLevel");
                                                            ic.f.v().o("new_colorosVersion", strOptString4);
                                                            ic.f.v().p("isSecret", zOptBoolean);
                                                            ic.f.v().o("realAndroidVersion", str17);
                                                            ic.f.v().o("realOsVersion", str4);
                                                            ic.f.v().o("realOtaVersion", r15);
                                                            ic.f.v().o("realRomVersion", str5);
                                                            ic.f.v().o("new_otaVersion_id", strOptString8);
                                                            ic.f.v().o("share_content", strOptString13);
                                                            ic.f.v().o("new_description", strOptString11);
                                                            ic.f.v().o("panel_description", strOptString12);
                                                            ic.f.v().r(iOptInt2, "param_flag");
                                                            ic.f.v().r(i11, "noticeType");
                                                            ic.f.v().o("night_update_content", str8);
                                                            ic.f.v().o("upgrade_tips", strOptString16);
                                                            ic.f.v().o("google_patch_version", str15);
                                                            ic.f.v().o("vendor_patch_version", str13);
                                                            ic.f.v().o("new_otaVersion", str14);
                                                            ic.f.v().r(1, str12);
                                                            ic.f.v().o("new_timestamp_h5", strOptString9);
                                                            ic.f.v().o("new_version_type", strOptString29);
                                                            ic.f.v().o("versionTypeId", strOptString30);
                                                            ic.f.v().o("recruitType", strOptString10);
                                                            ic.f.v().o(str21, str22);
                                                            ic.f.v().o(str20, str19);
                                                            ic.f.v().o("new_firstTitle", str7);
                                                            ic.f.v().o("upgrade_invite_h5_url", str24);
                                                            ic.f.v().o("upgrade_invite_h5_message", str23);
                                                            ic.f.v().o("key_target_component_info", jSONArray2.toString());
                                                            ic.f.v().p("is_recruit", zOptBoolean3);
                                                            ic.f.v().r(iOptInt4, "gka_req_download");
                                                            V(1);
                                                            if (ec.g.r()) {
                                                                new jc.i(context, r12).b(false);
                                                            }
                                                            if (z11) {
                                                                hc.b.h();
                                                                hc.b.g(jSONObject6.optString("cota"));
                                                            }
                                                            ic.f.v().q(setK);
                                                            ic.f.v().o("opexTitle", strJ);
                                                            ic.f.v().o("opexContent", strJ2);
                                                            ic.f.v().o("opexVersionName", strJ3);
                                                            if (z10) {
                                                                i.v().o("newTasteOtaVersion", r15);
                                                            } else {
                                                                i.v().m("newTasteOtaVersion");
                                                            }
                                                            String strI6 = i.v().i("pre_new_ota_version");
                                                            if (!TextUtils.isEmpty(str14) && !str14.equals(strI6)) {
                                                                i.v().o("pre_new_ota_version_id", strOptString8);
                                                                i.v().o("pre_new_ota_version", str14);
                                                                i.v().s("check_new_ota_version_time", System.currentTimeMillis());
                                                            }
                                                            ic.f.v().p("is_band_width_control", zOptBoolean2);
                                                            ic.f.v().o("flow_control_version_code", strOptString19);
                                                            ic.f.v().o("flow_control_aid", strOptString20);
                                                            ic.f.v().r(0, "flow_control_shards_number");
                                                            ic.f.v().s("flow_control_current_download_shards_size", j4);
                                                            ic.f.v().r(i13, "flow_control_shards_count");
                                                            str26 = str10;
                                                            r6 = r12;
                                                            exc = e;
                                                            str26 = str10;
                                                            r10 = r12;
                                                        } else {
                                                            str17 = str11;
                                                        }
                                                        if (!E(r12, str14, strI, Boolean.valueOf(z11), opexPackageHelper$OpexIdCompareResultN)) {
                                                            f0(context, jSONObject6, false);
                                                            n8.g.L0(context, iL, iOptInt2);
                                                            return r12;
                                                        }
                                                        n8.g.j(context);
                                                        n8.g.z(context, true);
                                                        n8.g.C(context);
                                                        f0(context, jSONObject6, true);
                                                        str10 = "ResponseParser";
                                                        ic.f.v().o("old_otaVersion", strX);
                                                        ic.f.v().o("old_androidVersion", strA);
                                                        ic.f.v().o("old_colorosVersion", strK0);
                                                        ic.f.v().o("new_romVer", n8.g.m(strOptString2));
                                                        ic.f.v().o("new_androidVersion", strOptString3);
                                                        ic.f.v().r(iOptInt, "new_androidApiLevel");
                                                        ic.f.v().o("new_colorosVersion", strOptString4);
                                                        ic.f.v().p("isSecret", zOptBoolean);
                                                        ic.f.v().o("realAndroidVersion", str17);
                                                        ic.f.v().o("realOsVersion", str4);
                                                        ic.f.v().o("realOtaVersion", r15);
                                                        ic.f.v().o("realRomVersion", str5);
                                                        ic.f.v().o("new_otaVersion_id", strOptString8);
                                                        ic.f.v().o("share_content", strOptString13);
                                                        ic.f.v().o("new_description", strOptString11);
                                                        ic.f.v().o("panel_description", strOptString12);
                                                        ic.f.v().r(iOptInt2, "param_flag");
                                                        ic.f.v().r(i11, "noticeType");
                                                        ic.f.v().o("night_update_content", str8);
                                                        ic.f.v().o("upgrade_tips", strOptString16);
                                                        ic.f.v().o("google_patch_version", str15);
                                                        ic.f.v().o("vendor_patch_version", str13);
                                                        ic.f.v().o("new_otaVersion", str14);
                                                        ic.f.v().r(1, str12);
                                                        ic.f.v().o("new_timestamp_h5", strOptString9);
                                                        ic.f.v().o("new_version_type", strOptString29);
                                                        ic.f.v().o("versionTypeId", strOptString30);
                                                        ic.f.v().o("recruitType", strOptString10);
                                                        ic.f.v().o(str21, str22);
                                                        ic.f.v().o(str20, str19);
                                                        ic.f.v().o("new_firstTitle", str7);
                                                        ic.f.v().o("upgrade_invite_h5_url", str24);
                                                        ic.f.v().o("upgrade_invite_h5_message", str23);
                                                        ic.f.v().o("key_target_component_info", jSONArray2.toString());
                                                        ic.f.v().p("is_recruit", zOptBoolean3);
                                                        ic.f.v().r(iOptInt4, "gka_req_download");
                                                        V(1);
                                                        if (ec.g.r()) {
                                                            new jc.i(context, r12).b(false);
                                                        }
                                                        if (z11) {
                                                            hc.b.h();
                                                            hc.b.g(jSONObject6.optString("cota"));
                                                        }
                                                        ic.f.v().q(setK);
                                                        ic.f.v().o("opexTitle", strJ);
                                                        ic.f.v().o("opexContent", strJ2);
                                                        ic.f.v().o("opexVersionName", strJ3);
                                                        if (z10) {
                                                            i.v().o("newTasteOtaVersion", r15);
                                                        } else {
                                                            i.v().m("newTasteOtaVersion");
                                                        }
                                                        String strI7 = i.v().i("pre_new_ota_version");
                                                        if (!TextUtils.isEmpty(str14)) {
                                                            i.v().o("pre_new_ota_version_id", strOptString8);
                                                            i.v().o("pre_new_ota_version", str14);
                                                            i.v().s("check_new_ota_version_time", System.currentTimeMillis());
                                                        }
                                                        ic.f.v().p("is_band_width_control", zOptBoolean2);
                                                        ic.f.v().o("flow_control_version_code", strOptString19);
                                                        ic.f.v().o("flow_control_aid", strOptString20);
                                                        ic.f.v().r(0, "flow_control_shards_number");
                                                        ic.f.v().s("flow_control_current_download_shards_size", j4);
                                                        ic.f.v().r(i13, "flow_control_shards_count");
                                                        str26 = str10;
                                                        r6 = r12;
                                                    } catch (Exception e23) {
                                                        e = e23;
                                                        str10 = "ResponseParser";
                                                    }
                                                    strI = V5.i("new_otaVersion");
                                                    iL = n8.g.L();
                                                    V5.o("pre_new_version_name", strI);
                                                    V5.o("new_description", strOptString11);
                                                    V5.o("panel_description", strOptString12);
                                                    V5.o("new_version_type", strOptString29);
                                                    V5.o("versionTypeId", strOptString30);
                                                    V5.o("new_timestamp_h5", strOptString9);
                                                    V5.o(str16, strOptString21);
                                                    V5.o(str27, strOptString22);
                                                    str19 = strOptString22;
                                                    str20 = str27;
                                                    V5.o("new_firstTitle", str7);
                                                    V5.r(iOptInt3, "noticeType");
                                                    str21 = str16;
                                                    str22 = strOptString21;
                                                    V5.o("night_update_content", str8);
                                                    V5.o("upgrade_tips", strOptString16);
                                                    V5.o("upgrade_invite_h5_url", strOptString23);
                                                    V5.o("upgrade_invite_h5_message", strOptString24);
                                                    str23 = strOptString24;
                                                    V5.o("recruitType", strOptString10);
                                                    str24 = strOptString23;
                                                    V5.p("is_recruit", zOptBoolean3);
                                                    V5.r(iOptInt2, "param_flag");
                                                    r15 = r31;
                                                    V5.o("realOtaVersion", r15);
                                                    V5.r(iOptInt4, "gka_req_download");
                                                    V(4);
                                                    setK = ic.f.v().k(new HashSet());
                                                    strJ = ic.f.v().j("opexTitle", str18);
                                                    strJ2 = ic.f.v().j("opexContent", str18);
                                                    strJ3 = ic.f.v().j("opexVersionName", str18);
                                                    HashMap map7 = new HashMap();
                                                    map7.put(str14, n8.g.v0(str14));
                                                    map7.put(strI, n8.g.v0(strI));
                                                    if (ic.b.e().m() == 0) {
                                                        l.c("ResponseParser", "flowcontrol current has not begin download, so update the shards data");
                                                        ic.f.v().r(0, "flow_control_shards_number");
                                                        j3 = j2;
                                                        ic.f.v().s("flow_control_current_download_shards_size", j3);
                                                        i11 = iOptInt3;
                                                        i12 = i10;
                                                        ic.f.v().r(i12, "flow_control_shards_count");
                                                    } else {
                                                        i11 = iOptInt3;
                                                        j3 = j2;
                                                        i12 = i10;
                                                    }
                                                    i13 = i12;
                                                    ic.f.v().p("is_band_width_control", zOptBoolean2);
                                                    j4 = j3;
                                                    ic.f.v().o("flow_control_version_code", strOptString19);
                                                    ic.f.v().o("flow_control_aid", strOptString20);
                                                    l.h("ResponseParser", "newOtaVer: " + str14 + " and lastRecordNewVer: " + strI + " ,state=" + iF + " hasCotaPackageUpdate :" + z11 + " opexIdCompareResult " + opexPackageHelper$OpexIdCompareResultN, map7);
                                                    r12 = r11;
                                                } catch (Exception e24) {
                                                    e = e24;
                                                    str10 = "ResponseParser";
                                                    r12 = r11;
                                                }
                                                if (jSONObject5.has("features")) {
                                                    strOptString23 = str18;
                                                    strOptString24 = strOptString23;
                                                } else {
                                                    strOptString23 = str18;
                                                    strOptString24 = strOptString23;
                                                }
                                            } catch (Exception e25) {
                                                exc3 = e25;
                                                strOptString23 = str18;
                                            }
                                        } catch (Exception e26) {
                                            e = e26;
                                            str16 = "poster";
                                        }
                                        iF = ic.f.v().f(str12);
                                        jSONObject5 = jSONObject3;
                                        l.c("ResponseParser", "this is streaming update project or is not cross Android version, not support cota.");
                                        r30 = r14;
                                        z11 = false;
                                        r31 = r30;
                                        if (z11) {
                                            r31 = r32;
                                            JSONObject jSONObject117 = new JSONObject(jSONObject5.optString("cota"));
                                            r11.f7944b.add(jSONObject117.optString("cotaVersionName"));
                                            r11.f7952r.add(jSONObject117.optString("patchMd5"));
                                            r11.c.add(11);
                                            r11.d.add(Long.valueOf(jSONObject117.optLong("patchSize")));
                                            r11.f7947g.add(jSONObject117.optString("downUrl"));
                                            r11.f7948h.add(jSONObject117.optString("downUrl"));
                                            r11.f7945e.add(jSONObject117.optString("patchMd5"));
                                            r11.f7943a.add(jSONObject117.optString("cotaPackageName"));
                                            str18 = str9;
                                            r11.f7953s.add(str18);
                                            r11.f7954t.add(str18);
                                            r11.f7955u.add(str18);
                                        } else {
                                            r31 = r32;
                                            str18 = str9;
                                        }
                                        String strOptString314 = jSONObject5.optString("opex", str18);
                                        l.c("ResponseParser", "opexInfo: " + strOptString314);
                                        opexPackageHelper$OpexIdCompareResultN = N(r11, strOptString314);
                                        zOptBoolean3 = jSONObject5.optBoolean("isRecruit", false);
                                        ?? V6 = ic.f.v();
                                        jSONObject6 = jSONObject5;
                                        exc = e;
                                        str26 = str10;
                                        r10 = r12;
                                        str26 = "ResponseParser";
                                        r10 = r13;
                                    } catch (Exception e27) {
                                        e = e27;
                                        str26 = "ResponseParser";
                                        obj = packageListInfo2;
                                        exc = e;
                                        r10 = obj;
                                    }
                                } catch (Exception e28) {
                                    e = e28;
                                    str26 = "ResponseParser";
                                }
                            }
                        } catch (Exception e29) {
                            e = e29;
                            packageListInfo2 = packageListInfo3;
                            str2 = "ResponseParser";
                        }
                        l.d(str26, "error occur when parsing json");
                        exc.printStackTrace();
                        r6 = r10;
                    }
                } else {
                    packageListInfo = packageListInfo3;
                    str26 = "ResponseParser";
                    String string = jSONObject8.getString("errMsg");
                    l.c(str26, "parseOTAUpdateResponse errorStr = " + string);
                    Y(context, jSONObject8, true);
                    if ("black limit".equals(string)) {
                        r6 = packageListInfo;
                        n8.g.Q1(context);
                        r6 = packageListInfo;
                    }
                }
            } catch (Exception e30) {
                e = e30;
            }
        } catch (Exception e31) {
            e = e31;
            obj = packageListInfo3;
            str26 = "ResponseParser";
        }
        r6 = packageListInfo;
        arrayList = r6.f7943a;
        if (arrayList == null && arrayList.size() > 0) {
            return r6;
        }
        l.c(str26, "check update error, parseOTAUpdateResponse return null");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003e  */
    public static OpexPackageHelper$OpexIdCompareResult N(PackageListInfo packageListInfo, String str) {
        OpexPackageHelper$OpexIdCompareResult opexPackageHelper$OpexIdCompareResult;
        HashSet hashSet = new HashSet();
        OpexPackageHelper$OpexIdCompareResult opexPackageHelper$OpexIdCompareResult2 = OpexPackageHelper$OpexIdCompareResult.ERROR;
        if (!TextUtils.isEmpty(str)) {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString(Message.TITLE);
            String strOptString2 = jSONObject.optString("content");
            String strOptString3 = jSONObject.optString("opexVersionName");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("opexPackage");
            if (jSONArrayOptJSONArray == null) {
                return opexPackageHelper$OpexIdCompareResult2;
            }
            int i9 = 0;
            while (i9 < jSONArrayOptJSONArray.length()) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i9);
                if (jSONObjectOptJSONObject != null) {
                    String strOptString4 = jSONObjectOptJSONObject.optString("businessCode", "");
                    JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(EciesDigitalEnvelopeUtil.INFO_TAG);
                    if (jSONObjectOptJSONObject2 != null) {
                        String strOptString5 = jSONObjectOptJSONObject2.optString(Fields.VERSION_CODE, "");
                        String strE = dc.a.e(strOptString4, "_", strOptString5);
                        Long lValueOf = Long.valueOf(jSONObjectOptJSONObject2.optLong("imgSize", 0L));
                        String strOptString6 = jSONObjectOptJSONObject2.optString("imgHash", "");
                        String strOptString7 = jSONObjectOptJSONObject2.optString("autoUrl", "");
                        String strOptString8 = jSONObjectOptJSONObject2.optString("manualUrl", "");
                        hashSet.add(strE);
                        packageListInfo.f7943a.add(strOptString4);
                        packageListInfo.f7944b.add(strOptString5);
                        packageListInfo.c.add(20);
                        packageListInfo.d.add(lValueOf);
                        packageListInfo.f7945e.add(strOptString6 == null ? "" : strOptString6.trim());
                        packageListInfo.f7947g.add(strOptString7);
                        packageListInfo.f7948h.add(strOptString8);
                        packageListInfo.f7952r.add(strE);
                        packageListInfo.f7953s.add("");
                        packageListInfo.f7954t.add("");
                        packageListInfo.f7955u.add("");
                    }
                }
                i9++;
                jSONArrayOptJSONArray = jSONArrayOptJSONArray;
            }
            Set set = (Set) ic.f.f9938f.h(new HashSet(), "opexIdSet");
            int size = hashSet.size();
            int size2 = set.size();
            l.c("OpexPackageHelper", "lastRecordOpexIdSet " + set + ", newOpexIdSet " + hashSet);
            if (!set.containsAll(hashSet)) {
                opexPackageHelper$OpexIdCompareResult = OpexPackageHelper$OpexIdCompareResult.HAS_NEW_OPEX_ID;
            } else if (size2 == size) {
                opexPackageHelper$OpexIdCompareResult = OpexPackageHelper$OpexIdCompareResult.IS_SAME_LIST;
            } else {
                opexPackageHelper$OpexIdCompareResult = size2 > size ? OpexPackageHelper$OpexIdCompareResult.HAS_OPEX_ID_DOWN : OpexPackageHelper$OpexIdCompareResult.HAS_NEW_OPEX_ID;
            }
            opexPackageHelper$OpexIdCompareResult2 = opexPackageHelper$OpexIdCompareResult;
            l.c("ResponseParser", "OpexIdCompareResult " + opexPackageHelper$OpexIdCompareResult2);
            ic.f.f9938f.t(hashSet, "opexIdSetTemp");
            ic.f.f9938f.u(strOptString, "opexTitle");
            ic.f.f9938f.u(strOptString2, "opexContent");
            ic.f.f9938f.u(strOptString3, "opexVersionName");
        }
        return opexPackageHelper$OpexIdCompareResult2;
    }

    public static int O(JSONObject jSONObject) {
        if (!jSONObject.has("delayDays")) {
            l.c("ResponseParser", "parseQuestionnaireDelayDays no delayDays field, use default 7");
            return 7;
        }
        try {
            int i9 = Integer.parseInt(jSONObject.optString("delayDays", ""));
            if (i9 > 0) {
                l.c("ResponseParser", "parseQuestionnaireDelayDays delayDays = " + i9);
                return i9;
            }
            l.d("ResponseParser", "parseQuestionnaireDelayDays delayDays illegal: " + i9 + ", use default 7");
            return 7;
        } catch (Exception e3) {
            dc.a.o(e3, new StringBuilder("parseQuestionnaireDelayDays parse failed, use default 7, e = "), "ResponseParser");
            return 7;
        }
    }

    public static void P(JSONObject jSONObject, com.oplus.ota.query.d dVar) {
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("reminderValue");
            if (jSONObjectOptJSONObject == null) {
                return;
            }
            l.g("ResponseParser", "reminderValue =" + jSONObjectOptJSONObject);
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("download");
            if (jSONObjectOptJSONObject2 != null) {
                dVar.c = jSONObjectOptJSONObject2.optJSONArray("notice");
                dVar.d = jSONObjectOptJSONObject2.optJSONArray("pop");
                dVar.f8073b = jSONObjectOptJSONObject2.optString(BRPluginConfig.VERSION);
                dVar.f8074e = jSONObjectOptJSONObject2.optString("cycleReminderType");
                dVar.f8075f = jSONObjectOptJSONObject2.optInt("cycleReminderInterval");
            }
            JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("upgrade");
            if (jSONObjectOptJSONObject3 != null) {
                dVar.f8077h = jSONObjectOptJSONObject3.optJSONArray("notice");
                dVar.f8078i = jSONObjectOptJSONObject3.optJSONArray("pop");
                dVar.f8076g = jSONObjectOptJSONObject3.optString(BRPluginConfig.VERSION);
                dVar.f8079j = jSONObjectOptJSONObject3.optString("cycleReminderType");
                dVar.f8080k = jSONObjectOptJSONObject3.optInt("cycleReminderInterval");
            }
        } catch (Exception e3) {
            l.c("ResponseParser", "Failed to parse reminder Strategy, throwing exception");
            e3.printStackTrace();
        }
    }

    /* JADX WARN: Code duplicated, block: B:171:0x07f2  */
    public static PackageListInfo Q(m0 m0Var, boolean z10) {
        ArrayList arrayList;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        JSONArray jSONArray;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        String str15;
        JSONArray jSONArray2;
        String str16;
        String str17;
        String str18 = "check update error, parseShelfOtaResponse return null";
        String str19 = "sota_no_update_list";
        String str20 = "size";
        if (m0Var == null) {
            l.d("ResponseParser", "parseShelfOtaResponse, HttpResponse is null.");
            return null;
        }
        PackageListInfo packageListInfo = new PackageListInfo();
        try {
            String strE = m0Var.e();
            if (TextUtils.isEmpty(strE)) {
                l.d("ResponseParser", "parseShelfOtaResponse, entity is null.");
                return null;
            }
            l.c("ResponseParser", "parseShelfOtaResponse entity = " + strE);
            JSONObject jSONObject = new JSONObject(strE);
            try {
                if (jSONObject.optInt("responseCode") == 200) {
                    JSONObject jSONObject2 = new JSONObject(p(jSONObject));
                    long jOptLong = jSONObject2.optLong("size");
                    String strOptString = jSONObject2.optString("multiInstall");
                    String strOptString2 = jSONObject2.optString("originMultiInstall");
                    String strOptString3 = jSONObject2.optString("versionTypeH5");
                    try {
                        l.c("ResponseParser", "totalSize : " + jOptLong);
                        l.c("ResponseParser", "multiInstall : " + strOptString);
                        l.c("ResponseParser", "originMultiInstall : " + strOptString2);
                        l.c("ResponseParser", "newVersionType : " + strOptString3);
                        JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("moduleMap");
                        if (jSONObjectOptJSONObject == null) {
                            return null;
                        }
                        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("apk");
                        JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("opex");
                        JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject.optJSONArray("rus");
                        JSONArray jSONArrayOptJSONArray4 = jSONObjectOptJSONObject.optJSONArray("apex");
                        if (jSONArrayOptJSONArray == null && jSONArrayOptJSONArray2 == null && jSONArrayOptJSONArray3 == null && jSONArrayOptJSONArray4 == null) {
                            return null;
                        }
                        JSONArray jSONArray3 = new JSONArray();
                        String str21 = "manualUrl";
                        String str22 = "url";
                        String str23 = "md5All";
                        String str24 = "sizeAll";
                        String str25 = "md5";
                        String str26 = Message.TYPE;
                        String str27 = "moduleRequestVersion";
                        JSONArray jSONArray4 = jSONArrayOptJSONArray4;
                        String str28 = "sotaName";
                        JSONArray jSONArray5 = jSONArrayOptJSONArray3;
                        String str29 = "moduleName";
                        String str30 = "ResponseParser";
                        JSONArray jSONArray6 = jSONArray3;
                        if (jSONArrayOptJSONArray != null) {
                            String str31 = "";
                            try {
                                HashMap map = new HashMap();
                                str4 = "_";
                                int i9 = 0;
                                while (i9 < jSONArrayOptJSONArray.length()) {
                                    try {
                                        JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i9);
                                        JSONArray jSONArray7 = jSONArrayOptJSONArray;
                                        String strOptString4 = jSONObjectOptJSONObject2.optString(str28);
                                        String str32 = str28;
                                        String strOptString5 = jSONObjectOptJSONObject2.optString("sotaVersion");
                                        int i10 = i9;
                                        String strOptString6 = jSONObjectOptJSONObject2.optString(str29);
                                        String str33 = str29;
                                        long jOptLong2 = jSONObjectOptJSONObject2.optLong("moduleVersion");
                                        long jOptLong3 = jSONObjectOptJSONObject2.optLong("moduleRequestVersion");
                                        int iOptInt = jSONObjectOptJSONObject2.optInt(Message.TYPE);
                                        long jOptLong4 = jSONObjectOptJSONObject2.optLong("size");
                                        String strOptString7 = jSONObjectOptJSONObject2.optString("md5");
                                        long jOptLong5 = jSONObjectOptJSONObject2.optLong("sizeAll");
                                        String strOptString8 = jSONObjectOptJSONObject2.optString(str23);
                                        String str34 = str23;
                                        String strOptString9 = jSONObjectOptJSONObject2.optString(str22);
                                        String strOptString10 = jSONObjectOptJSONObject2.optString(str21);
                                        String str35 = str21;
                                        String str36 = str22;
                                        packageListInfo.f7957w.add(strOptString4);
                                        packageListInfo.x.add(strOptString5);
                                        packageListInfo.f7958y.add(String.valueOf(jOptLong3));
                                        packageListInfo.f7943a.add(strOptString6);
                                        packageListInfo.f7944b.add(String.valueOf(jOptLong2));
                                        packageListInfo.c.add(Integer.valueOf(iOptInt == 0 ? 31 : 30));
                                        packageListInfo.d.add(Long.valueOf(jOptLong4));
                                        packageListInfo.f7945e.add(strOptString7 == null ? str31 : strOptString7.trim());
                                        packageListInfo.f7959z.add(Long.valueOf(jOptLong5));
                                        packageListInfo.A.add(strOptString8 == null ? str31 : strOptString8.trim());
                                        packageListInfo.f7947g.add(strOptString9);
                                        packageListInfo.f7948h.add(strOptString10);
                                        ArrayList arrayList2 = packageListInfo.f7952r;
                                        StringBuilder sb2 = new StringBuilder();
                                        sb2.append(strOptString6);
                                        String str37 = str4;
                                        sb2.append(str37);
                                        sb2.append(jOptLong2);
                                        arrayList2.add(sb2.toString());
                                        String str38 = str31;
                                        packageListInfo.f7953s.add(str38);
                                        packageListInfo.f7954t.add(str38);
                                        packageListInfo.f7955u.add(str38);
                                        str4 = str37;
                                        packageListInfo.B.add(-1);
                                        packageListInfo.C.add(str38);
                                        packageListInfo.D.add(str38);
                                        packageListInfo.E.add(str38);
                                        packageListInfo.F.add(0);
                                        packageListInfo.G.add(str38);
                                        HashMap map2 = map;
                                        map2.put(strOptString5, n8.g.v0(strOptString5));
                                        JSONObject jSONObject3 = new JSONObject();
                                        jSONObject3.put("sotaVersion", strOptString5);
                                        jSONObject3.put(str33, strOptString6);
                                        jSONObject3.put("moduleVersion", jOptLong2);
                                        JSONArray jSONArray8 = jSONArray6;
                                        jSONArray8.put(jSONObject3);
                                        i9 = i10 + 1;
                                        str29 = str33;
                                        jSONArray6 = jSONArray8;
                                        str31 = str38;
                                        map = map2;
                                        jSONArrayOptJSONArray = jSONArray7;
                                        str28 = str32;
                                        str23 = str34;
                                        str21 = str35;
                                        str22 = str36;
                                    } catch (Exception e3) {
                                        e = e3;
                                        str18 = "check update error, parseShelfOtaResponse return null";
                                        str19 = str30;
                                        l.c(str19, "parseShelfOtaResponse error occur when parsing json");
                                        e.printStackTrace();
                                        arrayList = packageListInfo.f7943a;
                                        if (arrayList == null) {
                                        }
                                        l.c(str19, str18);
                                        return null;
                                    }
                                }
                                str = str21;
                                str2 = str28;
                                JSONArray jSONArray9 = jSONArrayOptJSONArray;
                                str3 = str29;
                                str5 = str23;
                                str6 = str22;
                                jSONArray = jSONArray6;
                                str8 = str31;
                                str7 = str30;
                                try {
                                    l.h(str7, "apkArray: " + jSONArray9, map);
                                } catch (Exception e10) {
                                    e = e10;
                                    str19 = str7;
                                    str18 = "check update error, parseShelfOtaResponse return null";
                                    l.c(str19, "parseShelfOtaResponse error occur when parsing json");
                                    e.printStackTrace();
                                    arrayList = packageListInfo.f7943a;
                                    if (arrayList == null) {
                                    }
                                    l.c(str19, str18);
                                    return null;
                                }
                            } catch (Exception e11) {
                                e = e11;
                                str7 = str30;
                                str19 = str7;
                                str18 = "check update error, parseShelfOtaResponse return null";
                                l.c(str19, "parseShelfOtaResponse error occur when parsing json");
                                e.printStackTrace();
                                arrayList = packageListInfo.f7943a;
                                if (arrayList == null) {
                                }
                                l.c(str19, str18);
                                return null;
                            }
                        } else {
                            str = "manualUrl";
                            str2 = "sotaName";
                            str3 = "moduleName";
                            str4 = "_";
                            str5 = "md5All";
                            str6 = "url";
                            str7 = str30;
                            jSONArray = jSONArray6;
                            str8 = "";
                        }
                        if (jSONArrayOptJSONArray2 != null) {
                            try {
                                HashMap map3 = new HashMap();
                                int i11 = 0;
                                while (i11 < jSONArrayOptJSONArray2.length()) {
                                    try {
                                        JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray2.optJSONObject(i11);
                                        String str39 = str7;
                                        String str40 = str2;
                                        String strOptString11 = jSONObjectOptJSONObject3.optString(str40);
                                        str2 = str40;
                                        String strOptString12 = jSONObjectOptJSONObject3.optString("sotaVersion");
                                        int i12 = i11;
                                        String strOptString13 = jSONObjectOptJSONObject3.optString(str3);
                                        HashMap map4 = map3;
                                        String str41 = str3;
                                        long jOptLong6 = jSONObjectOptJSONObject3.optLong("moduleVersion");
                                        long jOptLong7 = jSONObjectOptJSONObject3.optLong("moduleRequestVersion");
                                        int iOptInt2 = jSONObjectOptJSONObject3.optInt(Message.TYPE);
                                        long jOptLong8 = jSONObjectOptJSONObject3.optLong("size");
                                        String strOptString14 = jSONObjectOptJSONObject3.optString(str25);
                                        long jOptLong9 = jSONObjectOptJSONObject3.optLong(str24);
                                        String str42 = str24;
                                        String str43 = str5;
                                        String strOptString15 = jSONObjectOptJSONObject3.optString(str43);
                                        str5 = str43;
                                        String str44 = str25;
                                        String str45 = str6;
                                        String strOptString16 = jSONObjectOptJSONObject3.optString(str45);
                                        str6 = str45;
                                        String str46 = str;
                                        String strOptString17 = jSONObjectOptJSONObject3.optString(str46);
                                        str = str46;
                                        packageListInfo.f7957w.add(strOptString11);
                                        packageListInfo.x.add(strOptString12);
                                        packageListInfo.f7958y.add(String.valueOf(jOptLong7));
                                        packageListInfo.f7943a.add(strOptString13);
                                        packageListInfo.f7944b.add(String.valueOf(jOptLong6));
                                        packageListInfo.c.add(Integer.valueOf(iOptInt2 == 0 ? 41 : 40));
                                        packageListInfo.d.add(Long.valueOf(jOptLong8));
                                        packageListInfo.f7945e.add(strOptString14 == null ? str8 : strOptString14.trim());
                                        packageListInfo.f7959z.add(Long.valueOf(jOptLong9));
                                        packageListInfo.A.add(strOptString15 == null ? str8 : strOptString15.trim());
                                        packageListInfo.f7947g.add(strOptString16);
                                        packageListInfo.f7948h.add(strOptString17);
                                        ArrayList arrayList3 = packageListInfo.f7952r;
                                        StringBuilder sb3 = new StringBuilder();
                                        sb3.append(strOptString13);
                                        String str47 = str4;
                                        sb3.append(str47);
                                        sb3.append(jOptLong6);
                                        arrayList3.add(sb3.toString());
                                        packageListInfo.f7953s.add(str8);
                                        packageListInfo.f7954t.add(str8);
                                        packageListInfo.f7955u.add(str8);
                                        packageListInfo.B.add(-1);
                                        packageListInfo.C.add(str8);
                                        packageListInfo.D.add(str8);
                                        packageListInfo.E.add(str8);
                                        packageListInfo.F.add(0);
                                        packageListInfo.G.add(str8);
                                        map4.put(strOptString12, n8.g.v0(strOptString12));
                                        JSONObject jSONObject4 = new JSONObject();
                                        jSONObject4.put("sotaVersion", strOptString12);
                                        jSONObject4.put(str41, strOptString13);
                                        jSONObject4.put("moduleVersion", jOptLong6);
                                        jSONArray.put(jSONObject4);
                                        i11 = i12 + 1;
                                        str3 = str41;
                                        map3 = map4;
                                        str4 = str47;
                                        str7 = str39;
                                        str24 = str42;
                                        str25 = str44;
                                    } catch (Exception e12) {
                                        e = e12;
                                        str30 = str7;
                                        str18 = "check update error, parseShelfOtaResponse return null";
                                        str19 = str30;
                                        l.c(str19, "parseShelfOtaResponse error occur when parsing json");
                                        e.printStackTrace();
                                        arrayList = packageListInfo.f7943a;
                                        if (arrayList == null) {
                                        }
                                        l.c(str19, str18);
                                        return null;
                                    }
                                }
                                String str48 = str7;
                                str10 = str24;
                                str11 = str25;
                                str12 = str4;
                                str13 = str3;
                                try {
                                    str9 = str48;
                                    try {
                                        l.h(str9, "opexArray: " + jSONArrayOptJSONArray2, map3);
                                    } catch (Exception e13) {
                                        e = e13;
                                        str19 = str9;
                                    }
                                } catch (Exception e14) {
                                    e = e14;
                                    str9 = str48;
                                }
                            } catch (Exception e15) {
                                e = e15;
                                str9 = str7;
                            }
                        } else {
                            str10 = "sizeAll";
                            str11 = "md5";
                            str12 = str4;
                            String str49 = str7;
                            str13 = str3;
                            str9 = str49;
                        }
                        if (jSONArray5 != null) {
                            try {
                                HashMap map5 = new HashMap();
                                int i13 = 0;
                                while (i13 < jSONArray5.length()) {
                                    JSONArray jSONArray10 = jSONArray5;
                                    try {
                                        JSONObject jSONObjectOptJSONObject4 = jSONArray10.optJSONObject(i13);
                                        String str50 = str9;
                                        String str51 = str2;
                                        String strOptString18 = jSONObjectOptJSONObject4.optString(str51);
                                        str2 = str51;
                                        String strOptString19 = jSONObjectOptJSONObject4.optString("sotaVersion");
                                        jSONArray5 = jSONArray10;
                                        String strOptString20 = jSONObjectOptJSONObject4.optString(str13);
                                        JSONArray jSONArray11 = jSONArray;
                                        String str52 = str13;
                                        long jOptLong10 = jSONObjectOptJSONObject4.optLong("moduleVersion");
                                        long jOptLong11 = jSONObjectOptJSONObject4.optLong(str27);
                                        jSONObjectOptJSONObject4.optInt(str26);
                                        long jOptLong12 = jSONObjectOptJSONObject4.optLong(str20);
                                        String str53 = str20;
                                        String str54 = str11;
                                        String strOptString21 = jSONObjectOptJSONObject4.optString(str54);
                                        str11 = str54;
                                        String str55 = str10;
                                        long jOptLong13 = jSONObjectOptJSONObject4.optLong(str55);
                                        str10 = str55;
                                        String str56 = str5;
                                        String strOptString22 = jSONObjectOptJSONObject4.optString(str56);
                                        str5 = str56;
                                        String str57 = str26;
                                        String str58 = str6;
                                        String strOptString23 = jSONObjectOptJSONObject4.optString(str58);
                                        String str59 = str27;
                                        str6 = str58;
                                        String str60 = str;
                                        String strOptString24 = jSONObjectOptJSONObject4.optString(str60);
                                        str = str60;
                                        packageListInfo.f7957w.add(strOptString18);
                                        packageListInfo.x.add(strOptString19);
                                        packageListInfo.f7958y.add(String.valueOf(jOptLong11));
                                        packageListInfo.f7943a.add(strOptString20);
                                        packageListInfo.f7944b.add(String.valueOf(jOptLong10));
                                        packageListInfo.c.add(50);
                                        packageListInfo.d.add(Long.valueOf(jOptLong12));
                                        packageListInfo.f7945e.add(strOptString21 == null ? str8 : strOptString21.trim());
                                        packageListInfo.f7959z.add(Long.valueOf(jOptLong13));
                                        packageListInfo.A.add(strOptString22 == null ? str8 : strOptString22.trim());
                                        packageListInfo.f7947g.add(strOptString23);
                                        packageListInfo.f7948h.add(strOptString24);
                                        packageListInfo.f7952r.add(strOptString20 + str12 + jOptLong10);
                                        packageListInfo.f7953s.add(str8);
                                        packageListInfo.f7954t.add(str8);
                                        packageListInfo.f7955u.add(str8);
                                        packageListInfo.B.add(-1);
                                        packageListInfo.C.add(str8);
                                        packageListInfo.D.add(jSONObjectOptJSONObject4.optString(CommandMessage.CODE));
                                        packageListInfo.E.add(jSONObjectOptJSONObject4.optString("pkgNames"));
                                        packageListInfo.F.add(Integer.valueOf(jSONObjectOptJSONObject4.optInt("isTxt")));
                                        packageListInfo.G.add(jSONObjectOptJSONObject4.optString("sourceMd5"));
                                        map5.put(strOptString19, n8.g.v0(strOptString19));
                                        JSONObject jSONObject5 = new JSONObject();
                                        jSONObject5.put("sotaVersion", strOptString19);
                                        jSONObject5.put(str52, strOptString20);
                                        jSONObject5.put("moduleVersion", jOptLong10);
                                        jSONArray11.put(jSONObject5);
                                        i13++;
                                        str13 = str52;
                                        jSONArray = jSONArray11;
                                        str20 = str53;
                                        str9 = str50;
                                        str26 = str57;
                                        str27 = str59;
                                    } catch (Exception e16) {
                                        e = e16;
                                        str30 = str9;
                                        str18 = "check update error, parseShelfOtaResponse return null";
                                        str19 = str30;
                                        l.c(str19, "parseShelfOtaResponse error occur when parsing json");
                                        e.printStackTrace();
                                        arrayList = packageListInfo.f7943a;
                                        if (arrayList == null) {
                                        }
                                        l.c(str19, str18);
                                        return null;
                                    }
                                }
                                str30 = str9;
                                str14 = str27;
                                str15 = str20;
                                jSONArray2 = jSONArray;
                                str16 = str13;
                                str17 = str26;
                                str7 = str30;
                                l.h(str7, "rusArray: " + jSONArray5, map5);
                            } catch (Exception e17) {
                                e = e17;
                                str7 = str9;
                                str19 = str7;
                            }
                        } else {
                            str14 = "moduleRequestVersion";
                            str15 = "size";
                            jSONArray2 = jSONArray;
                            str16 = str13;
                            str17 = Message.TYPE;
                            str7 = str9;
                        }
                        if (jSONArray4 != null) {
                            HashMap map6 = new HashMap();
                            int i14 = 0;
                            while (i14 < jSONArray4.length()) {
                                JSONArray jSONArray12 = jSONArray4;
                                JSONObject jSONObjectOptJSONObject5 = jSONArray12.optJSONObject(i14);
                                String str61 = str2;
                                String strOptString25 = jSONObjectOptJSONObject5.optString(str61);
                                String strOptString26 = jSONObjectOptJSONObject5.optString("sotaVersion");
                                String strOptString27 = jSONObjectOptJSONObject5.optString(str16);
                                jSONArray4 = jSONArray12;
                                str30 = str7;
                                long jOptLong14 = jSONObjectOptJSONObject5.optLong("moduleVersion");
                                str2 = str61;
                                String str62 = str14;
                                long jOptLong15 = jSONObjectOptJSONObject5.optLong(str62);
                                str14 = str62;
                                String str63 = str17;
                                jSONObjectOptJSONObject5.optInt(str63);
                                str17 = str63;
                                String str64 = str15;
                                long jOptLong16 = jSONObjectOptJSONObject5.optLong(str64);
                                String str65 = str11;
                                String strOptString28 = jSONObjectOptJSONObject5.optString(str65);
                                str11 = str65;
                                String str66 = str10;
                                long jOptLong17 = jSONObjectOptJSONObject5.optLong(str66);
                                String str67 = str5;
                                String strOptString29 = jSONObjectOptJSONObject5.optString(str67);
                                int i15 = i14;
                                str5 = str67;
                                String str68 = str6;
                                String strOptString30 = jSONObjectOptJSONObject5.optString(str68);
                                str6 = str68;
                                String str69 = str;
                                String strOptString31 = jSONObjectOptJSONObject5.optString(str69);
                                str = str69;
                                packageListInfo.f7957w.add(strOptString25);
                                packageListInfo.x.add(strOptString26);
                                packageListInfo.f7958y.add(String.valueOf(jOptLong15));
                                packageListInfo.f7943a.add(strOptString27);
                                packageListInfo.f7944b.add(String.valueOf(jOptLong14));
                                packageListInfo.c.add(60);
                                packageListInfo.d.add(Long.valueOf(jOptLong16));
                                packageListInfo.f7945e.add(strOptString28 == null ? str8 : strOptString28.trim());
                                packageListInfo.f7959z.add(Long.valueOf(jOptLong17));
                                packageListInfo.A.add(strOptString29 == null ? str8 : strOptString29.trim());
                                packageListInfo.f7947g.add(strOptString30);
                                packageListInfo.f7948h.add(strOptString31);
                                packageListInfo.f7952r.add(strOptString27 + str12 + jOptLong14);
                                packageListInfo.f7953s.add(str8);
                                packageListInfo.f7954t.add(str8);
                                packageListInfo.f7955u.add(str8);
                                packageListInfo.B.add(-1);
                                packageListInfo.C.add(str8);
                                packageListInfo.D.add(str8);
                                packageListInfo.E.add(str8);
                                packageListInfo.F.add(0);
                                packageListInfo.G.add(str8);
                                map6.put(strOptString26, n8.g.v0(strOptString26));
                                JSONObject jSONObject6 = new JSONObject();
                                jSONObject6.put("sotaVersion", strOptString26);
                                jSONObject6.put(str16, strOptString27);
                                jSONObject6.put("moduleVersion", jOptLong14);
                                jSONArray2.put(jSONObject6);
                                i14 = i15 + 1;
                                str7 = str30;
                                str15 = str64;
                                str10 = str66;
                            }
                            String str70 = str7;
                            try {
                                str19 = str70;
                                try {
                                    l.h(str19, "apexArray: " + jSONArray4, map6);
                                } catch (Exception e18) {
                                    e = e18;
                                    str18 = "check update error, parseShelfOtaResponse return null";
                                    l.c(str19, "parseShelfOtaResponse error occur when parsing json");
                                    e.printStackTrace();
                                }
                            } catch (Exception e19) {
                                e = e19;
                                str19 = str70;
                                str18 = "check update error, parseShelfOtaResponse return null";
                                l.c(str19, "parseShelfOtaResponse error occur when parsing json");
                                e.printStackTrace();
                            }
                        } else {
                            str19 = str7;
                        }
                        ArrayList arrayList4 = packageListInfo.f7943a;
                        if (arrayList4 == null || arrayList4.isEmpty()) {
                            l.c(str19, "check update error, parseShelfOtaResponse return null");
                            return null;
                        }
                        i.v().o("sota_no_update_list", ic.f.v().i("sota_no_update_list"));
                        i.v().o("sota_update_list", jSONArray2.toString());
                        ic.f.v().p("shelf_has_update", true);
                        ic.f.v().o("new_version_type", strOptString3);
                        ic.f.v().s("shelf_pkg_total_size", jOptLong);
                        ic.f.v().o("shelf_multi_install_list", strOptString);
                        ic.f.v().o("shelf_origin_multi_install_list", strOptString2);
                        ic.f.v().r(1, "update_state");
                        String strI = i.v().i("pre_new_sota_version");
                        String strI2 = ic.f.v().i("new_shelf_version");
                        if (!strI2.equals(strI)) {
                            i.v().o("pre_new_sota_version", strI2);
                            i.v().s("check_New_Sota_Version_Time", System.currentTimeMillis());
                        }
                        if (z10) {
                            i.v().o("newTasteSotaVersion", strI2);
                        }
                        str18 = "check update error, parseShelfOtaResponse return null";
                    } catch (Exception e20) {
                        e = e20;
                        str19 = "ResponseParser";
                    }
                    str18 = "check update error, parseShelfOtaResponse return null";
                    l.c(str19, "parseShelfOtaResponse error occur when parsing json");
                    e.printStackTrace();
                } else {
                    str19 = "ResponseParser";
                    l.c(str19, "parseShelfOtaResponse errorStr = " + jSONObject.optString("errMsg"));
                }
            } catch (Exception e21) {
                e = e21;
            }
            arrayList = packageListInfo.f7943a;
            if (arrayList == null && !arrayList.isEmpty()) {
                return packageListInfo;
            }
            l.c(str19, str18);
            return null;
        } catch (Exception e22) {
            e = e22;
            str19 = "ResponseParser";
        }
    }

    /* JADX WARN: Code duplicated, block: B:110:0x037d  */
    /* JADX WARN: Code duplicated, block: B:111:0x0386  */
    /* JADX WARN: Code duplicated, block: B:115:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:134:0x02fc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v13 */
    /* JADX WARN: Type inference failed for: r15v14 */
    /* JADX WARN: Type inference failed for: r15v15 */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r20v0, types: [okhttp3.m0] */
    /* JADX WARN: Type inference failed for: r20v2 */
    /* JADX WARN: Type inference failed for: r20v3 */
    /* JADX WARN: Type inference failed for: r20v5 */
    /* JADX WARN: Type inference failed for: r20v6 */
    /* JADX WARN: Type inference failed for: r20v7 */
    public static PackageListInfo R(m0 m0Var, Context context) {
        char c4;
        ?? r15;
        ArrayList arrayList;
        ?? r16;
        boolean zD;
        String str = "taste_version_limit";
        if (m0Var == 0) {
            l.d("ResponseParser", "parseTasteOTAUpdateResponse, ResponseBody is null.");
            return null;
        }
        PackageListInfo packageListInfo = new PackageListInfo();
        try {
            String strE = m0Var.e();
            l.c("ResponseParser", "parseTasteOTAUpdateResponse strResult=" + strE);
            JSONObject jSONObject = new JSONObject(strE);
            int iOptInt = jSONObject.optInt("responseCode");
            try {
                l.c("ResponseParser", "parseTasteOTAUpdateResponse resultCode = " + iOptInt);
                if (2423 == iOptInt) {
                    try {
                        ic.f.f9938f.p("taste_version_limit", true);
                    } catch (Exception e3) {
                        e = e3;
                        str = "taste_version_limit";
                        c4 = 2423;
                        r15 = iOptInt;
                        if (c4 == r15) {
                            ic.f.f9938f.p(str, true);
                        } else {
                            ic.f.f9938f.p(str, false);
                        }
                        l.d("ResponseParser", "error occur when parsing json " + e);
                    }
                } else {
                    try {
                        ic.f.f9938f.p("taste_version_limit", false);
                    } catch (Exception e10) {
                        e = e10;
                        m0Var = iOptInt;
                        r16 = m0Var;
                        c4 = 2423;
                        r15 = r16;
                        if (c4 == r15) {
                            ic.f.f9938f.p(str, true);
                        } else {
                            ic.f.f9938f.p(str, false);
                        }
                        l.d("ResponseParser", "error occur when parsing json " + e);
                        arrayList = packageListInfo.f7943a;
                        if (arrayList == null) {
                        }
                        l.c("ResponseParser", "check update error, parseOTAUpdateResponse return null");
                        return null;
                    }
                }
                try {
                    if (iOptInt == 200) {
                        JSONObject jSONObject2 = new JSONObject(p(jSONObject));
                        Y(context, jSONObject2, false);
                        String strOptString = jSONObject2.optString("otaVersion");
                        String strOptString2 = jSONObject2.optString("sota");
                        if (!TextUtils.isEmpty(strOptString2) && TextUtils.isEmpty(strOptString)) {
                            JSONObject jSONObject3 = new JSONObject(strOptString2);
                            String strOptString3 = jSONObject3.optString("sotaName");
                            String strOptString4 = jSONObject3.optString("sotaVersion");
                            String strOptString5 = jSONObject3.optString("sotaVersionPath");
                            JSONObject jSONObject4 = new JSONObject(jSONObject3.optString("moduleMap"));
                            String strOptString6 = jSONObject4.optString("apk");
                            String strOptString7 = jSONObject4.optString("opex");
                            m0Var = iOptInt;
                            try {
                                String strOptString8 = jSONObject4.optString("rus");
                                String strOptString9 = jSONObject4.optString("apex");
                                int iOptInt2 = jSONObject3.optInt("isNightUpdate");
                                String strOptString10 = (iOptInt2 & 1) != 1 ? jSONObject3.optString("nightUpdateContent") : "";
                                String strOptString11 = jSONObject3.optString("url");
                                String strOptString12 = jSONObject3.optString("panel");
                                l.c("ResponseParser", "h5Link : " + strOptString11);
                                l.c("ResponseParser", "panelLink : " + strOptString12);
                                HashMap map = new HashMap();
                                map.put(strOptString5, n8.g.v0(strOptString5));
                                map.put(strOptString4, n8.g.v0(strOptString4));
                                l.h("ResponseParser", "sota: " + strOptString2, map);
                                packageListInfo.N = true;
                                n8.g.j(context);
                                n8.g.z(context, true);
                                n8.g.C(context);
                                ic.f.f9938f.u(strOptString3, "new_shelf_name");
                                ic.f.f9938f.u(strOptString4, "new_shelf_version");
                                ic.f.f9938f.u(strOptString10, "night_update_content");
                                ic.f.f9938f.r(iOptInt2, "param_flag");
                                ic.f.f9938f.u(strOptString5, "new_shelf_version_path_array");
                                ic.f.f9938f.u(strOptString6, "new_shelf_apk_list_array");
                                ic.f.f9938f.u(strOptString7, "new_shelf_opex_list_array");
                                ic.f.f9938f.u(strOptString8, "new_shelf_rus_list_array");
                                ic.f.f9938f.u(strOptString9, "new_shelf_apex_list_array");
                                ic.f.f9938f.u(strOptString11, "shelf_main_ui_url");
                                ic.f.f9938f.u(strOptString12, "shelf_panel_url");
                                return packageListInfo;
                            } catch (Exception e11) {
                                e = e11;
                                r16 = m0Var;
                                c4 = 2423;
                                r15 = r16;
                                if (c4 == r15) {
                                    ic.f.f9938f.p(str, true);
                                } else {
                                    ic.f.f9938f.p(str, false);
                                }
                                l.d("ResponseParser", "error occur when parsing json " + e);
                                arrayList = packageListInfo.f7943a;
                                if (arrayList == null) {
                                }
                                l.c("ResponseParser", "check update error, parseOTAUpdateResponse return null");
                                return null;
                            }
                        }
                        m0Var = iOptInt;
                        if (!n8.g.S0(jSONObject2.optString("androidVersion")) && !n8.g.y1(context) && !n8.g.K1(strOptString)) {
                            ed.a.E(context, -13, 10, 0);
                            return null;
                        }
                        JSONArray jSONArray = new JSONArray(jSONObject2.optString("components"));
                        if (jSONArray.length() == 0) {
                            l.d("ResponseParser", "No components update!");
                            return null;
                        }
                        boolean zI = false;
                        for (int i9 = 0; i9 < jSONArray.length(); i9++) {
                            try {
                                JSONObject jSONObject5 = jSONArray.getJSONObject(i9);
                                String strOptString13 = jSONObject5.optString("componentVersion");
                                JSONObject jSONObject6 = new JSONObject(jSONObject5.optString("componentPackets"));
                                int iOptInt3 = jSONObject6.optInt(Message.TYPE);
                                String strOptString14 = jSONObject5.optString("componentName");
                                ArrayList arrayList2 = packageListInfo.f7943a;
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(strOptString14);
                                sb2.append("_");
                                sb2.append(strOptString13);
                                sb2.append(iOptInt3 == 0 ? "_patch" : "_all");
                                arrayList2.add(sb2.toString());
                                if ("my_manifest".equals(strOptString14)) {
                                    zI = I(jSONObject6);
                                }
                            } catch (Exception unused) {
                                l.c("ResponseParser", "json modules error");
                                return null;
                            }
                        }
                        if (zI) {
                            l.c("ResponseParser", "jump the payload premise");
                        } else {
                            int iG = ec.f.i().g();
                            if (iG != 0) {
                                l.c("ResponseParser", "check payload premise failed return, reason:" + iG);
                                ed.a.E(context, -44, 10, iG);
                                n8.g.j(context);
                                n8.g.z(context, true);
                                n8.g.C(context);
                                return null;
                            }
                        }
                        String strN = h.n();
                        String strOptString15 = jSONObject2.optString("securityPatch");
                        String strOptString16 = jSONObject2.optString("securityPatchVendor");
                        int iOptInt4 = jSONObject2.optInt("gkaReq", 0);
                        if (!n8.g.f1(strOptString15, strN)) {
                            l.b("The current version of Google Patch is higher than the detected version, return null!");
                            ed.a.E(context, -23, 10, 0);
                            return null;
                        }
                        if (!n8.g.f1(strOptString16, h.F())) {
                            l.b("The current version of Vendor Patch is higher than the detected version, return null!");
                            ed.a.E(context, -24, 10, 0);
                            return null;
                        }
                        int iE = ic.f.f9938f.e(-1, "update_state");
                        String strOptString17 = jSONObject2.optString("realAndroidVersion");
                        if (ec.g.r() || !n8.g.R0(context, strOptString17)) {
                            l.c("ResponseParser", "this is streaming update project or is not cross Android version, not support cota.");
                        } else if (iE < 2) {
                            String strOptString18 = jSONObject2.optString("cota");
                            if (TextUtils.isEmpty(strOptString18)) {
                                l.c("ResponseParser", "not include cota info.");
                            } else {
                                zD = hc.b.d(strOptString18);
                            }
                            if (zD) {
                                try {
                                    packageListInfo.f7943a.add(new JSONObject(jSONObject2.optString("cota")).optString("cotaPackageName"));
                                } catch (Exception e12) {
                                    l.d("ResponseParser", "parse cota failed:" + e12.toString());
                                    return null;
                                }
                            }
                            ic.f.f9938f.u(strE, "taste_version_data");
                            ic.f.f9938f.r(iOptInt4, "gka_req_download");
                            V(2);
                        } else {
                            l.c("ResponseParser", "ota is downloading, not to update cota.");
                        }
                        zD = false;
                        if (zD) {
                            packageListInfo.f7943a.add(new JSONObject(jSONObject2.optString("cota")).optString("cotaPackageName"));
                        }
                        ic.f.f9938f.u(strE, "taste_version_data");
                        ic.f.f9938f.r(iOptInt4, "gka_req_download");
                        V(2);
                        c4 = 2423;
                        r15 = r16;
                        if (c4 == r15) {
                            ic.f.f9938f.p(str, true);
                        } else {
                            ic.f.f9938f.p(str, false);
                        }
                        l.d("ResponseParser", "error occur when parsing json " + e);
                    } else {
                        String string = jSONObject.getString("errMsg");
                        l.c("ResponseParser", "parseTasteOTAUpdateResponse errorStr = " + string);
                        Y(context, jSONObject, true);
                        if ("black limit".equals(string)) {
                            n8.g.Q1(context);
                        }
                    }
                } catch (Exception e13) {
                    e = e13;
                    r16 = m0Var;
                    c4 = 2423;
                    r15 = r16;
                    if (c4 == r15) {
                        ic.f.f9938f.p(str, true);
                    } else {
                        ic.f.f9938f.p(str, false);
                    }
                    l.d("ResponseParser", "error occur when parsing json " + e);
                    arrayList = packageListInfo.f7943a;
                    if (arrayList == null) {
                    }
                    l.c("ResponseParser", "check update error, parseOTAUpdateResponse return null");
                    return null;
                }
            } catch (Exception e14) {
                e = e14;
                str = "taste_version_limit";
                r16 = iOptInt;
            }
        } catch (Exception e15) {
            e = e15;
            str = "taste_version_limit";
            c4 = 2423;
            r15 = 0;
        }
        arrayList = packageListInfo.f7943a;
        if (arrayList == null && arrayList.size() > 0) {
            return packageListInfo;
        }
        l.c("ResponseParser", "check update error, parseOTAUpdateResponse return null");
        return null;
    }

    public static void S(m0 m0Var) {
        if (m0Var == null) {
            l.d("ResponseParser", "parseTasteRecordResponse, HttpResponse is null.");
            return;
        }
        try {
            String strE = m0Var.e();
            JSONObject jSONObject = new JSONObject(strE);
            l.c("ResponseParser", "parseTasteRecordResponse strResult=" + strE);
            p(jSONObject);
        } catch (Exception e3) {
            l.c("ResponseParser", "parseTasteRecordResponse Exception:" + e3);
        }
    }

    public static void T(m0 m0Var) {
        if (m0Var == null) {
            l.d("ResponseParser", "parseUserTagDataFeedbackResponse, HttpResponse is null.");
            return;
        }
        try {
            String strE = m0Var.e();
            JSONObject jSONObject = new JSONObject(strE);
            l.c("ResponseParser", "parseUserTagDataFeedbackResponse strResult=" + strE);
            p(jSONObject);
        } catch (Exception e3) {
            l.c("ResponseParser", "parseUserTagDataFeedbackResponse Exception:" + e3);
        }
    }

    public static final void U(float f3, f1.a g9, PointF dst) {
        j.g(g9, "g");
        j.g(dst, "dst");
        float f10 = 1.0f - f3;
        float f11 = f10 * f10;
        float f12 = f3 * f3;
        float f13 = f11 * f10;
        float f14 = f12 * f3;
        float f15 = f11 * 3.0f * f3;
        float f16 = f10 * 3.0f * f12;
        float f17 = f14 * 0.0f;
        dst.x = (g9.f8789e * f16) + (g9.c * f15) + (g9.f8787a * f13) + f17;
        dst.y = (f16 * g9.f8790f) + (f15 * g9.d) + (f13 * g9.f8788b) + f17;
    }

    public static void V(int i9) {
        Log.e("OTAApplication", "ResponseParser current gakReqSpValue is: " + ic.f.f9938f.e(0, "gka_req_download") + " and number is: " + i9);
    }

    public static HashMap W(FileInputStream fileInputStream) throws Throwable {
        HashMap map = new HashMap();
        BufferedReader bufferedReader = null;
        try {
            try {
                try {
                    BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(fileInputStream, StandardCharsets.UTF_8));
                    while (true) {
                        try {
                            String line = bufferedReader2.readLine();
                            if (line == null) {
                                break;
                            }
                            Pair pairW = dc.a.w(line);
                            if (pairW != null) {
                                map.put((String) pairW.first, (String) pairW.second);
                            }
                        } catch (Exception e3) {
                            e = e3;
                            bufferedReader = bufferedReader2;
                            a.a.q(e.toString());
                            if (bufferedReader != null) {
                                bufferedReader.close();
                            }
                            return map;
                        } catch (Throwable th) {
                            th = th;
                            bufferedReader = bufferedReader2;
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (Exception e10) {
                                    a.a.q(e10.toString());
                                }
                            }
                            throw th;
                        }
                    }
                    bufferedReader2.close();
                } catch (Exception e11) {
                    e = e11;
                }
                return map;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e12) {
            a.a.q(e12.toString());
        }
    }

    public static ArrayList X(Object obj, ArrayList arrayList) {
        if (arrayList == null) {
            return arrayList;
        }
        arrayList.remove(obj);
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    public static void Y(Context context, JSONObject jSONObject, boolean z10) {
        try {
            if (z10) {
                try {
                    jSONObject = new JSONObject(p(jSONObject));
                } catch (Exception e3) {
                    l.c("ResponseParser", "no cycle date : " + e3.getMessage());
                    return;
                }
            }
            JSONObject jSONObject2 = new JSONObject(jSONObject.getString("decentralize"));
            int i9 = jSONObject2.getInt("round");
            int i10 = jSONObject2.getInt("offset");
            String string = jSONObject2.getString("strategyVersion");
            if (i10 >= 86400 || i10 < 0 || i9 <= 0) {
                throw new IllegalArgumentException("server checkCycle date abnormal, offset : " + i10 + ", round : " + i9);
            }
            i.f9941f.r(i9, "check_cycle_round");
            i.f9941f.r(i10, "check_cycle_offset");
            i.f9941f.u(string, "check_cycle_stregy_version");
            dd.a.g0(context);
        } catch (Exception e10) {
            l.c("ResponseParser", "check cycle date exception : " + e10.getMessage());
        }
    }

    public static void Z(com.oplus.ota.query.d dVar) {
        JSONArray jSONArray;
        JSONArray jSONArray2;
        if (TextUtils.isEmpty(dVar.f8073b)) {
            return;
        }
        String strF = F(dVar.c);
        ic.f.f9938f.u(strF, "upgrade_download_notify_time_interval");
        ic.f.f9938f.r((TextUtils.isEmpty(strF) || (jSONArray = dVar.c) == null) ? 0 : jSONArray.length(), "upgrade_download_notify_max_count");
        String strF2 = F(dVar.d);
        ic.f.f9938f.u(strF2, "upgrade_show_download_dialog_time_interval");
        ic.f.f9938f.r((TextUtils.isEmpty(strF2) || (jSONArray2 = dVar.d) == null) ? 0 : jSONArray2.length(), "upgrade_show_download_dialog_max_count");
        String strL = l(strF2, strF);
        ic.f.f9938f.u(strL, "upgrade_show_download_remind_time_interval");
        ic.f.f9938f.r(ic.f.f9938f.e(-1, "upgrade_show_download_dialog_max_count") + ic.f.f9938f.e(-1, "upgrade_download_notify_max_count"), "upgrade_download_remind_max_count");
        ic.f.f9938f.u(dVar.f8073b, "key_download_remind_version");
        ic.f.f9938f.u(dVar.f8074e, "download_cycle_reminder_type");
        ic.f.f9938f.r(dVar.f8075f, "download_cycle_reminder_interval");
        l.c("ResponseParser", "saveDownloadRemindStrategy downloadNoticeIntervals = " + strF + ", downloadDialogIntervals = " + strF2 + ", downloadReminderVersion =" + dVar.f8073b + ", downloadCycleReminderType = " + dVar.f8074e + ", downloadCycleReminderInterval = " + dVar.f8075f + ", downloadRemindIntervals = " + strL);
        String str = (String) ic.f.f9938f.l("", "upgrade_show_download_remind_time_interval");
        boolean zN = dd.a.N();
        if (!TextUtils.isEmpty(str) || zN) {
            ic.f.f9938f.r(0, "download_reminder_strategy_parse_result");
            return;
        }
        l.c("ResponseParser", "download reminder strategy all parse failed! reset");
        j();
        ic.f.f9938f.r(-1, "download_reminder_strategy_parse_result");
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0060  */
    /* JADX WARN: Code duplicated, block: B:22:0x0069  */
    /* JADX WARN: Code duplicated, block: B:29:0x008d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:0x008e A[RETURN] */
    public static String a(JSONObject jSONObject) {
        String strF;
        String string;
        String strOptString;
        String strOptString2;
        HashMap map;
        l.c("ResponseParser", "accountInfoDecryptJsonObject start");
        String strOptString3 = jSONObject.optString(Constants.BODY);
        if (strOptString3.equals("null")) {
            l.d("ResponseParser", "body is null.");
            return "";
        }
        try {
            strF = id.a.f(strOptString3);
            try {
                JSONObject jSONObject2 = new JSONObject(strF);
                strOptString = jSONObject2.optString("userId");
                try {
                    strOptString2 = jSONObject2.optString("userName");
                    try {
                        string = jSONObject2.getString("phone");
                        try {
                            e9.a.f0(strOptString);
                            i.f9941f.u(strOptString2, "recruit_account_user_name");
                        } catch (Exception unused) {
                            l.d("ResponseParser", "error occur when parsing json");
                        }
                    } catch (Exception unused2) {
                        string = "";
                    }
                } catch (Exception unused3) {
                    string = "";
                    strOptString2 = string;
                }
            } catch (Exception unused4) {
                string = "";
                strOptString = string;
                strOptString2 = strOptString;
                l.d("ResponseParser", "error occur when parsing json");
                map = new HashMap();
                if (!TextUtils.isEmpty(strOptString)) {
                    map.put(strOptString, "******");
                }
                if (!TextUtils.isEmpty(strOptString2)) {
                    map.put(strOptString2, "******");
                }
                if (string != null) {
                    map.put(string, "********");
                }
                l.h("ResponseParser", "accountInfoDecryptJsonObject: " + strF, map);
                if (strF == null) {
                    return "";
                }
                return strF;
            }
        } catch (Exception unused5) {
            strF = null;
        }
        map = new HashMap();
        if (!TextUtils.isEmpty(strOptString)) {
            map.put(strOptString, "******");
        }
        if (!TextUtils.isEmpty(strOptString2)) {
            map.put(strOptString2, "******");
        }
        if (string != null && string.length() >= 3) {
            map.put(string, "********");
        }
        l.h("ResponseParser", "accountInfoDecryptJsonObject: " + strF, map);
        if (strF == null) {
            return "";
        }
        return strF;
    }

    public static void a0(com.oplus.ota.query.d dVar) {
        JSONArray jSONArray;
        JSONArray jSONArray2;
        if (TextUtils.isEmpty(dVar.f8076g)) {
            return;
        }
        String strF = F(dVar.f8077h);
        ic.f.f9938f.u(strF, "upgrade_install_notify_time_interval");
        ic.f.f9938f.r((TextUtils.isEmpty(strF) || (jSONArray = dVar.f8077h) == null) ? 0 : jSONArray.length(), "upgrade_install_notify_max_count");
        String strF2 = F(dVar.f8078i);
        ic.f.f9938f.u(strF2, "upgrade_show_install_dialog_time_interval");
        ic.f.f9938f.r((TextUtils.isEmpty(strF2) || (jSONArray2 = dVar.f8078i) == null) ? 0 : jSONArray2.length(), "upgrade_show_install_dialog_max_count");
        String strL = l(strF2, strF);
        ic.f.f9938f.u(strL, "upgrade_show_install_remind_time_interval");
        ic.f.f9938f.r(ic.f.f9938f.e(-1, "upgrade_show_install_dialog_max_count") + ic.f.f9938f.e(-1, "upgrade_install_notify_max_count"), "upgrade_install_remind_max_count");
        ic.f.f9938f.u(dVar.f8076g, "key_install_remind_version");
        ic.f.f9938f.u(dVar.f8079j, "install_cycle_reminder_type");
        ic.f.f9938f.r(dVar.f8080k, "install_cycle_reminder_interval");
        l.c("ResponseParser", "saveInstallRemindStrategy installNoticeIntervals = " + strF + ", installDialogIntervals = " + strF2 + ", installReminderVersion =" + dVar.f8076g + ", installCycleReminderType = " + dVar.f8079j + ", installCycleReminderInterval = " + dVar.f8080k + ", installRemindIntervals = " + strL);
        String str = (String) ic.f.f9938f.l("", "upgrade_show_install_remind_time_interval");
        boolean zO = dd.a.O();
        if (!TextUtils.isEmpty(str) || zO) {
            ic.f.f9938f.r(0, "install_reminder_strategy_parse_result");
            return;
        }
        l.c("ResponseParser", "install reminder strategy all parse failed! reset");
        ic.f.f9938f.r(-1, "install_reminder_strategy_parse_result");
        k();
    }

    public static ArrayList b(Object obj, ArrayList arrayList) {
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        if (!arrayList.contains(obj)) {
            arrayList.add(obj);
        }
        return arrayList;
    }

    public static void b0(JSONObject jSONObject, PackageListInfo packageListInfo) {
        try {
            if (packageListInfo.f7943a == null) {
                l.d("ResponseParser", "saveStreamingInfoData, packageListInfo == null");
                return;
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("vabInfo");
            if (jSONObjectOptJSONObject == null) {
                throw new IllegalArgumentException("vabInfo is null");
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(ClientDataEntity.COL_DATA);
            if (jSONObjectOptJSONObject2 == null) {
                throw new IllegalArgumentException("vabInfo is null");
            }
            String strOptString = jSONObjectOptJSONObject2.optString("otaStreamingProperty");
            String strOptString2 = jSONObjectOptJSONObject2.optString("extra_params");
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("header");
            packageListInfo.f7953s.add(strOptString);
            packageListInfo.f7954t.add(strOptString2);
            StringBuilder sb2 = new StringBuilder();
            if (jSONArrayOptJSONArray != null) {
                for (int i9 = 0; i9 < jSONArrayOptJSONArray.length(); i9++) {
                    if (i9 == 0) {
                        sb2.append(jSONArrayOptJSONArray.optString(i9));
                    } else {
                        sb2.append("%strProSep%" + jSONArrayOptJSONArray.optString(i9));
                    }
                }
            }
            packageListInfo.f7955u.add(sb2.toString());
        } catch (Exception e3) {
            l.c("ResponseParser", "update vabInfoData exception : " + e3.getMessage());
            packageListInfo.f7953s.add("");
            packageListInfo.f7954t.add("");
            packageListInfo.f7955u.add("");
        }
    }

    public static void c0(ImageView imageView, int i9) {
        s2.b bVar = new s2.b(imageView.getContext());
        bVar.j(i9);
        imageView.setBackground(new s2.c(new Drawable[]{bVar}));
        imageView.setForceDarkAllowed(false);
    }

    public static final void d0(sf.c cVar, Object obj, kotlin.coroutines.c cVar2) {
        try {
            kotlinx.coroutines.internal.a.j(Result.m48constructorimpl(n.f10928a), A(n(cVar, obj, cVar2)));
        } catch (Throwable th) {
            cVar2.resumeWith(Result.m48constructorimpl(kotlin.d.a(th)));
            throw th;
        }
    }

    public static HashMap e(Context context, me.a aVar) {
        if (d == null) {
            d = new HashMap();
        }
        if (c == null) {
            JSONObject jSONObject = new JSONObject();
            c = jSONObject;
            try {
                jSONObject.put("romVersion", com.platform.account.net.utils.b.i());
                c.put("osVersion", Build.VERSION.RELEASE);
                c.put("androidVersion", String.valueOf(Build.VERSION.SDK_INT));
                c.put("osVersionCode", com.platform.account.net.utils.b.g());
                c.put("osBuildTime", Build.TIME);
                c.put("uid", String.valueOf(Process.myUid() / 100000));
                c.put("usn", aVar.getSerialNumberForUser());
                c.put("utype", com.platform.account.net.utils.b.m(context));
                c.put("betaEnv", context == null ? false : context.getPackageManager().hasSystemFeature(com.platform.account.net.utils.b.c("gxxg&kgeegfWkmf|mz&ei{|mz")));
                JSONObject jSONObject2 = c;
                String str = com.platform.account.net.utils.e.f8420a;
                jSONObject2.put("rpname", com.platform.account.net.utils.d.b(com.platform.account.net.utils.b.c("zg&xzgl}k|&fiem"), ""));
                c.put("rotaver", com.platform.account.net.utils.d.b(com.platform.account.net.utils.b.c("zg&j}adl&~mz{agf&g|i"), ""));
                d.put(UCHeaderHelperV2.HeaderXSystem.X_SYSTEM, URLEncoder.encode(c.toString(), UCHeaderHelperV2.UTF_8));
            } catch (UnsupportedEncodingException | JSONException e3) {
                ne.a.a("UCHeaderHelperV2", e3.toString());
            }
        }
        try {
            if (!c.has(Fields.GUID_FIELD)) {
                c.put("auid", aVar.getAuid());
                c.put(Fields.OUID_FIELD, aVar.getOuid());
                c.put("duid", aVar.getDuid());
                c.put(Fields.GUID_FIELD, aVar.getGuid());
                c.put("apid", aVar.getApid());
                d.put(UCHeaderHelperV2.HeaderXSystem.X_SYSTEM, URLEncoder.encode(c.toString(), UCHeaderHelperV2.UTF_8));
            }
        } catch (UnsupportedEncodingException | JSONException e10) {
            ne.a.a("UCHeaderHelperV2", e10.toString());
        }
        return d;
    }

    public static void e0(Context context, String str, String str2, String str3) {
        String str4;
        if (str3 == null) {
            str3 = "";
        }
        StringBuilder sbL = dc.a.l("tryReportTasteRecordOnRecruitStatus enter status=", str, " oldRecruitId=", str2, " newRecruitId=");
        sbL.append(str3);
        l.c("ResponseParser", sbL.toString());
        if (TextUtils.isEmpty(str)) {
            l.c("ResponseParser", "tryReportTasteRecordOnRecruitStatus skip: empty appointmentStatus");
            return;
        }
        if (!str2.equals(str3)) {
            n8.g.r();
        }
        if ("pass".equals(str)) {
            str4 = "3";
        } else if ("reject".equals(str)) {
            str4 = "4";
        } else {
            str4 = "cancel".equals(str) ? com.oplus.thirdkit.sdk.util.Constants.SWITCH_DIAG_RESULT : "2";
        }
        i iVar = i.f9941f;
        Set set = (Set) iVar.h(new HashSet(), "taste_record_reported_event_ids");
        HashSet hashSet = set == null ? new HashSet() : new HashSet(set);
        if (hashSet.contains(str4)) {
            StringBuilder sbL2 = dc.a.l("tryReportTasteRecordOnRecruitStatus skip duplicated eventId=", str4, " newRecruitId=", str3, " status=");
            sbL2.append(str);
            l.c("ResponseParser", sbL2.toString());
            return;
        }
        if (!TextUtils.isEmpty(str3)) {
            str2 = str3;
        }
        StringBuilder sbL3 = dc.a.l("tryReportTasteRecordOnRecruitStatus send eventId=", str4, " recruitId=", str2, " status=");
        sbL3.append(str);
        l.c("ResponseParser", sbL3.toString());
        OTAService.P(context, str4, str2);
        hashSet.add(str4);
        iVar.t(hashSet, "taste_record_reported_event_ids");
    }

    public static void f(String str, boolean z10) {
        if (!z10) {
            throw new IllegalArgumentException(str);
        }
    }

    public static void f0(Context context, JSONObject jSONObject, boolean z10) {
        if (context != null) {
            com.oplus.ota.query.d dVar = new com.oplus.ota.query.d();
            dVar.f8072a = jSONObject.optInt("reminderType", 0);
            StringBuilder sb2 = new StringBuilder("updateRemoteRemindStrategy isDetectNewVersion = ");
            sb2.append(z10);
            sb2.append(", remindInfo.remindType = ");
            dc.a.r(sb2, dVar.f8072a, "ResponseParser");
            if (z10) {
                j();
                k();
                ArrayList arrayList = dd.a.f8590a;
                l.c("OTAStrategy", "clearDcsRemindCountCache!");
                ic.f.f9938f.m("show_install_dialog_count_dcs");
                ic.f.f9938f.m("show_install_notify_count_dcs");
                ic.f.f9938f.m("show_download_dialog_count_dcs");
                ic.f.f9938f.m("show_download_notify_count_dcs");
                int i9 = dVar.f8072a;
                if (i9 == -1) {
                    l.c("OTAStrategy", "setDisableDownloadAndInstallRemind");
                    ic.f.f9938f.r(1, "key_disable_download_install_remind");
                    return;
                } else if (i9 == 0) {
                    dd.a.n();
                    return;
                } else {
                    if (i9 != 1) {
                        return;
                    }
                    dd.a.n();
                    P(jSONObject, dVar);
                    Z(dVar);
                    a0(dVar);
                    return;
                }
            }
            int i10 = dVar.f8072a;
            if (i10 == -1) {
                j();
                k();
                ArrayList arrayList2 = dd.a.f8590a;
                l.c("OTAStrategy", "setDisableDownloadAndInstallRemind");
                ic.f.f9938f.r(1, "key_disable_download_install_remind");
                return;
            }
            if (i10 == 0) {
                dd.a.n();
                if (!TextUtils.isEmpty(ic.f.f9938f.i("key_download_remind_version"))) {
                    j();
                }
                if (TextUtils.isEmpty(ic.f.f9938f.i("key_install_remind_version"))) {
                    return;
                }
                k();
                return;
            }
            if (i10 != 1) {
                return;
            }
            dd.a.n();
            P(jSONObject, dVar);
            String strI = ic.f.f9938f.i("key_download_remind_version");
            StringBuilder sbV = androidx.view.e.v("updateRemoteRemindStrategy localDownloadVersion = ", strI, ", remindInfo.remindDownloadVersion = ");
            sbV.append(dVar.f8073b);
            l.c("ResponseParser", sbV.toString());
            if (!TextUtils.isEmpty(dVar.f8073b) && !dVar.f8073b.equals(strI)) {
                j();
                Z(dVar);
            }
            String strI2 = ic.f.f9938f.i("key_install_remind_version");
            StringBuilder sbV2 = androidx.view.e.v("updateRemoteRemindStrategy localInstallVersion = ", strI2, ", responseInfo.remindInstallVersion = ");
            sbV2.append(dVar.f8076g);
            l.c("ResponseParser", sbV2.toString());
            if (TextUtils.isEmpty(dVar.f8076g) || dVar.f8076g.equals(strI2)) {
                return;
            }
            k();
            a0(dVar);
        }
    }

    public static void g(int i9) {
        if (i9 < 0) {
            throw new IllegalArgumentException();
        }
    }

    public static Object g0(sf.c cVar, Object obj, final kotlin.coroutines.c completion) {
        j.g(cVar, "<this>");
        j.g(completion, "completion");
        final kotlin.coroutines.i context = completion.getContext();
        Object obj2 = context == EmptyCoroutineContext.INSTANCE ? new RestrictedContinuationImpl(completion) { // from class: kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt$createSimpleCoroutineForSuspendFunction$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(completion);
                j.e(completion, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public Object invokeSuspend(Object result) {
                d.b(result);
                return result;
            }
        } : new ContinuationImpl(completion, context) { // from class: kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt$createSimpleCoroutineForSuspendFunction$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(completion, context);
                j.e(completion, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public Object invokeSuspend(Object result) {
                d.b(result);
                return result;
            }
        };
        kotlin.jvm.internal.n.a(2, cVar);
        return cVar.invoke(obj, obj2);
    }

    public static void h(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0053  */
    public static int h0(ArrayList arrayList, long j2, int i9, Context context) {
        HashMap mapT = ec.g.t(arrayList);
        if (mapT == null) {
            return -35;
        }
        mapT.containsKey("ota-type");
        if (TextUtils.equals("my_company", (CharSequence) mapT.get("component_name"))) {
        }
        String str = "";
        if (n8.g.Z0()) {
            String strD = androidx.view.e.D("Android", (String) mapT.get(Fields.ANDROID_VERSION_FIELD));
            String str2 = (String) mapT.get(Fields.OS_VERSION_FIELD);
            if (!n8.g.R0(context, strD)) {
                if (context != null) {
                    String str3 = OplusBuild.VERSION.RELEASE;
                    if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
                        String strReplace = str2.replace(" ", "");
                        if (strReplace.contains(".")) {
                            strReplace = strReplace.substring(0, strReplace.indexOf(46));
                        }
                        String strReplace2 = str3.replace(" ", "");
                        if (strReplace2.contains(".")) {
                            strReplace2 = strReplace2.substring(0, strReplace2.indexOf(46));
                        }
                        boolean z10 = !strReplace.equalsIgnoreCase(strReplace2);
                    }
                }
            }
        }
        ic.f.f9938f.u((String) mapT.get("ota-type"), "local_pkg_ota_type");
        ic.f.f9938f.u((String) mapT.get(Fields.ANDROID_VERSION_FIELD), "local_pkg_android_version");
        ic.f.f9938f.u((String) mapT.get("from_version"), "local_pkg_base_ota_version");
        ic.f.f9938f.u((String) mapT.get("version_name"), "local_pkg_target_ota_version");
        ic.f.f9938f.u((String) mapT.get("version_name_show"), "local_pkg_target_ota_version_show");
        ic.f.f9938f.u((String) mapT.get("google_patch"), "local_pkg_security_patch");
        ic.f.f9938f.u((String) mapT.get("patch_type"), "local_pkg_ota_patch_type");
        if (mapT.containsKey("wipe")) {
            ic.f.f9938f.u((String) mapT.get("wipe"), "local_pkg_wipe");
        }
        ic.f.f9938f.u(w((String) mapT.get(Fields.OS_VERSION_FIELD)), "local_pkg_oplus_version");
        ic.f.f9938f.u(w((String) mapT.get("display_os_version")), "local_pkg_dispaly_oplus_version");
        String str4 = (String) mapT.get("ota_version");
        ic.f fVar = ic.f.f9938f;
        String string = context.getString(R.string.local_update_version_type_other);
        if (str4 != null) {
            try {
                if (!str4.contains("ROM_")) {
                    string = str4.contains("PRE_") ? context.getString(R.string.local_update_version_type_pre_a) : context.getString(R.string.local_update_version_type_other);
                } else if (str4.contains(".Y.")) {
                    string = context.getString(R.string.local_update_version_type_rom_y);
                } else {
                    string = str4.contains(".W.") ? context.getString(R.string.local_update_version_type_rom_w) : context.getString(R.string.local_update_version_type_rom_w);
                }
            } catch (Exception e3) {
                e3.printStackTrace();
                l.d("LocalPcakgeInfoUtil", e3.getMessage());
            }
        }
        fVar.u(string, "local_update_version_type");
        ic.f fVar2 = ic.f.f9938f;
        if (str4 != null) {
            try {
                if (str4.contains("_")) {
                    String[] strArrSplit = str4.split("_");
                    if (strArrSplit.length == 4 && strArrSplit[3].length() >= 8) {
                        String strSubstring = strArrSplit[3].substring(0, 8);
                        str = strSubstring.substring(0, 4) + "." + strSubstring.substring(4, 6) + "." + strSubstring.substring(6);
                    }
                }
            } catch (Exception e10) {
                e10.printStackTrace();
                l.d("LocalPcakgeInfoUtil", e10.getMessage());
            }
        }
        fVar2.u(str, "local_update_compile_time");
        ic.f.f9938f.s("local_pkg_size", j2);
        l.c("LocalPcakgeInfoUtil", "write file length : " + j2);
        ic.f.f9938f.u(h.x(), "old_otaVersion");
        ic.f.f9938f.u(str4, "new_otaVersion");
        return 0;
    }

    public static void i(File file) {
        l.d("LocalPcakgeInfoUtil", "chmodResult = " + (ec.g.d(new File(hd.e.m())) && ec.g.d(hd.e.i()) && ec.g.d(file)) + ", targetFile = " + file.getAbsolutePath());
    }

    public static void j() {
        l.c("ResponseParser", "clearDownloadReminderStrategy!");
        ic.f.f9938f.m("key_download_remind_count");
        ic.f.f9938f.m("upgrade_show_download_remind_time_interval");
        ic.f.f9938f.m("upgrade_download_notify_max_count");
        ic.f.f9938f.m("upgrade_show_download_dialog_max_count");
        ic.f.f9938f.m("key_download_remind_version");
        ic.f.f9938f.m("download_cycle_reminder_type");
        ic.f.f9938f.m("download_cycle_reminder_interval");
    }

    public static void k() {
        l.c("ResponseParser", "clearInstallReminderStrategy!");
        ic.f.f9938f.m("key_install_remind_count");
        ic.f.f9938f.m("upgrade_show_install_remind_time_interval");
        ic.f.f9938f.m("upgrade_show_install_dialog_max_count");
        ic.f.f9938f.m("upgrade_install_notify_max_count");
        ic.f.f9938f.m("key_install_remind_version");
        ic.f.f9938f.m("install_cycle_reminder_type");
        ic.f.f9938f.m("install_cycle_reminder_interval");
    }

    public static String l(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return str2;
        }
        return !TextUtils.isEmpty(str2) ? dc.a.e(str, ",", str2) : str;
    }

    public static int m(Comparable comparable, Comparable comparable2) {
        if (comparable == comparable2) {
            return 0;
        }
        if (comparable == null) {
            return -1;
        }
        if (comparable2 == null) {
            return 1;
        }
        return comparable.compareTo(comparable2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static kotlin.coroutines.c n(final sf.c cVar, final Object obj, final kotlin.coroutines.c completion) {
        j.g(cVar, "<this>");
        j.g(completion, "completion");
        if (cVar instanceof BaseContinuationImpl) {
            return ((BaseContinuationImpl) cVar).create(obj, completion);
        }
        final kotlin.coroutines.i context = completion.getContext();
        return context == EmptyCoroutineContext.INSTANCE ? new RestrictedContinuationImpl(completion, cVar, obj) { // from class: kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt$createCoroutineUnintercepted$$inlined$createCoroutineFromSuspendFunction$IntrinsicsKt__IntrinsicsJvmKt$3
            final /* synthetic */ Object $receiver$inlined;
            final /* synthetic */ c $this_createCoroutineUnintercepted$inlined;
            private int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(completion);
                this.$this_createCoroutineUnintercepted$inlined = cVar;
                this.$receiver$inlined = obj;
                j.e(completion, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public Object invokeSuspend(Object result) {
                int i9 = this.label;
                if (i9 != 0) {
                    if (i9 != 1) {
                        throw new IllegalStateException("This coroutine had already completed");
                    }
                    this.label = 2;
                    d.b(result);
                    return result;
                }
                this.label = 1;
                d.b(result);
                j.e(this.$this_createCoroutineUnintercepted$inlined, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1>, kotlin.Any?>");
                c cVar2 = this.$this_createCoroutineUnintercepted$inlined;
                kotlin.jvm.internal.n.a(2, cVar2);
                return cVar2.invoke(this.$receiver$inlined, this);
            }
        } : new ContinuationImpl(completion, context, cVar, obj) { // from class: kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt$createCoroutineUnintercepted$$inlined$createCoroutineFromSuspendFunction$IntrinsicsKt__IntrinsicsJvmKt$4
            final /* synthetic */ Object $receiver$inlined;
            final /* synthetic */ c $this_createCoroutineUnintercepted$inlined;
            private int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(completion, context);
                this.$this_createCoroutineUnintercepted$inlined = cVar;
                this.$receiver$inlined = obj;
                j.e(completion, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public Object invokeSuspend(Object result) {
                int i9 = this.label;
                if (i9 != 0) {
                    if (i9 != 1) {
                        throw new IllegalStateException("This coroutine had already completed");
                    }
                    this.label = 2;
                    d.b(result);
                    return result;
                }
                this.label = 1;
                d.b(result);
                j.e(this.$this_createCoroutineUnintercepted$inlined, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1>, kotlin.Any?>");
                c cVar2 = this.$this_createCoroutineUnintercepted$inlined;
                kotlin.jvm.internal.n.a(2, cVar2);
                return cVar2.invoke(this.$receiver$inlined, this);
            }
        };
    }

    public static byte[] o(byte[] bArr) {
        if (bArr.length != 16) {
            throw new IllegalArgumentException("value must be a block.");
        }
        byte[] bArr2 = new byte[16];
        for (int i9 = 0; i9 < 16; i9++) {
            byte b4 = (byte) ((bArr[i9] << 1) & 254);
            bArr2[i9] = b4;
            if (i9 < 15) {
                bArr2[i9] = (byte) (((byte) ((bArr[i9 + 1] >> 7) & 1)) | b4);
            }
        }
        bArr2[15] = (byte) (((byte) ((bArr[0] >> 7) & 135)) ^ bArr2[15]);
        return bArr2;
    }

    /* JADX WARN: Unreachable blocks removed: 5, instructions: 13 */
    public static String p(JSONObject jSONObject) {
        String strOptString = jSONObject.optString(Constants.BODY);
        strOptString.equals("null");
        return strOptString;
    }

    public static Object q(Supplier supplier) {
        if (supplier == null) {
            return null;
        }
        return supplier.get();
    }

    public static void s() {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
    }

    public static ArrayList v(Context context, String str) {
        File file = new File(str);
        ArrayList arrayList = new ArrayList();
        try {
            return ec.g.l(file.exists() ? new FileInputStream(file) : context.getContentResolver().openInputStream(Uri.parse(str)));
        } catch (FileNotFoundException e3) {
            e3.printStackTrace();
            return arrayList;
        }
    }

    public static String w(String str) {
        String strM0 = n8.g.m0();
        if (str == null) {
            return strM0;
        }
        try {
            if (str.length() <= 0) {
                return strM0;
            }
            if (str.contains("V")) {
                str = str.substring(str.indexOf("V") + 1);
            }
            try {
                if (hd.b.f9643u) {
                    Matcher matcher = Pattern.compile("\\d+").matcher(str);
                    if (matcher.find()) {
                        str = matcher.group();
                    }
                }
                return str;
            } catch (Exception e3) {
                strM0 = str;
                e = e3;
            }
        } catch (Exception e10) {
            e = e10;
        }
        e.printStackTrace();
        return strM0;
    }

    public static String x(String str, JSONObject jSONObject) {
        String strOptString = jSONObject.optString("realOtaVersion");
        return TextUtils.isEmpty(strOptString) ? str : strOptString;
    }

    public static Bundle z(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        boolean z10 = false;
        if (bundle == null) {
            v8.d.k("ExceptionProviderDelegate", "handleReportException: null extras");
            bundle2.putBoolean(BaseAppError.CODE_SUCCESS_INFO, false);
            return bundle2;
        }
        byte[] byteArray = bundle.getByteArray(Constants.BODY);
        if (byteArray == null || byteArray.length == 0) {
            v8.d.k("ExceptionProviderDelegate", "handleReportException: empty body");
            bundle2.putBoolean(BaseAppError.CODE_SUCCESS_INFO, false);
            return bundle2;
        }
        try {
            w.y(byteArray);
            z10 = true;
        } catch (Throwable th) {
            v8.d.d(5, "ExceptionProviderDelegate", "handleReportException: ingest failed", th);
        }
        bundle2.putBoolean(BaseAppError.CODE_SUCCESS_INFO, z10);
        return bundle2;
    }

    public abstract boolean D(Class cls);

    public com.google.android.gms.common.api.c c(Context context, Looper looper, c0 c0Var, Object obj, com.google.android.gms.common.api.g gVar, com.google.android.gms.common.api.h hVar) {
        return d(context, looper, c0Var, obj, (g4.n) gVar, (g4.n) hVar);
    }

    public com.google.android.gms.common.api.c d(Context context, Looper looper, c0 c0Var, Object obj, g4.n nVar, g4.n nVar2) {
        throw new UnsupportedOperationException("buildClient must be implemented");
    }

    public abstract Method r(Class cls, Field field);

    public abstract Constructor t(Class cls);

    public abstract void u(v vVar, float f3, float f10);

    public abstract String[] y(Class cls);
}
