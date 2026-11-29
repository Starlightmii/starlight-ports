package n8;

import a2.a0;
import android.app.Activity;
import android.app.AlarmManager;
import android.app.KeyguardManager;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.OplusActivityManager;
import android.app.PendingIntent;
import android.app.WindowConfiguration;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.OplusPackageManager;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.database.Cursor;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.RecoverySystem;
import android.os.RemoteException;
import android.os.StatFs;
import android.os.SystemProperties;
import android.os.UserHandle;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.WindowMetrics;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.FileProvider;
import androidx.core.view.k0;
import androidx.core.view.l0;
import androidx.core.view.n1;
import androidx.core.view.t0;
import androidx.fragment.app.FragmentActivity;
import com.allawn.cryptography.keymanager.KeyRegisterManager;
import com.coloros.operationmanual.sdk.OperationManualHelper;
import com.coui.appcompat.cardview.COUICardView;
import com.coui.appcompat.progressbar.COUIInstallLoadProgress;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.msp.okipc.Constants;
import com.heytap.nearx.tangramconfig.strategy.Fields;
import com.oplus.common.ScreenUtil$ScreenType;
import com.oplus.content.OplusFeatureConfigManager;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import com.oplus.ota.OTAApplication;
import com.oplus.ota.R;
import com.oplus.ota.db.OTAExportUiProvider;
import com.oplus.ota.service.OTAService;
import com.oplus.otaui.activity.AppointmentActivity;
import com.oplus.otaui.activity.EntryActivity;
import com.platform.usercenter.account.ams.trace.AcTraceConstant;
import com.platform.usercenter.network.header.UCHeaderHelperV2;
import hd.p;
import hd.q;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.nio.channels.FileChannel;
import java.nio.file.FileSystem;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.attribute.PosixFileAttributeView;
import java.nio.file.attribute.PosixFilePermission;
import java.nio.file.attribute.UserPrincipalLookupService;
import java.nio.file.attribute.UserPrincipalNotFoundException;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Formatter;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.WeakHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import jd.r;
import kotlin.reflect.w;
import okio.Segment;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f11863a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final SparseArray f11864b;
    public static final Pattern c;
    public static final Pattern d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Pattern f11865e;

    static {
        StringBuilder sb2 = new StringBuilder();
        String str = File.separator;
        dc.a.s(sb2, str, ClientDataEntity.COL_DATA, str, "system");
        f11863a = androidx.view.e.p(sb2, str, "sprc");
        f11864b = new SparseArray();
        c = Pattern.compile("^([A-Za-z0-9]+_\\d+(?:\\.\\d+){3})");
        d = Pattern.compile("\\d+");
        f11865e = Pattern.compile("\\d+(\\.\\d+)+");
    }

    public static void A(Context context, boolean z10) {
        l.g("CommonUtil", "deleteData...");
        ic.i.f9941f.m("newTasteSotaVersion");
        ic.i.f9941f.m("newTasteOtaVersion");
        ic.b bVar = ic.b.f9933g;
        bVar.getClass();
        l.i("DbHelper", "cleanDataBase!");
        bVar.f9934a.getContentResolver().delete(ic.c.f9935a, "type=0 or type=1 or type=11 or type=20 or type=30 or type=31 or type=40 or type=41 or type=50 or type=60", null);
        l.c("CommonUtil", "removeSharePreData");
        ic.h hVar = new ic.h(context, 1);
        new ic.h(context, 0);
        hVar.m("ota_update_type");
        ic.i.f9941f.m("push_clear_data");
        ic.f.f9938f.a();
        ic.g.f9939f.a();
        g2(Boolean.FALSE, context);
        p2(context, false);
        ec.g.f(context, z10);
    }

    public static String A0() {
        String strI;
        boolean z10 = false;
        String strI2 = "";
        if (ic.f.v().c("is_local_update", false)) {
            strI = ic.f.v().j("local_pkg_target_ota_version_show", "ZIP");
        } else if (ic.f.v().f("update_state") >= 1) {
            if (com.oplus.ota.shelf.g.q()) {
                strI = SystemProperties.get("persist.sys.oplus.ota_ver_display", t0());
                strI2 = ic.f.v().i("new_shelf_version");
            } else {
                strI = ic.f.v().i("new_romVer");
                strI2 = SystemProperties.get("persist.sys.oplus.sota_ver_curr", "");
            }
            z10 = true;
        } else {
            strI = SystemProperties.get("persist.sys.oplus.ota_ver_display", t0());
            strI2 = SystemProperties.get("persist.sys.oplus.sota_ver_curr", "");
        }
        return u(strI, strI2, z10);
    }

    public static boolean A1(Context context) {
        String[] strArrSplit = p0(context).split("_");
        if (strArrSplit.length < 3) {
            return false;
        }
        try {
            return Integer.parseInt(strArrSplit[2]) % 10 != 0;
        } catch (Exception e3) {
            l.d("CommonUtil", e3.getMessage());
            return false;
        }
    }

    public static void A2() {
        try {
            Thread.sleep(200L);
        } catch (Exception e3) {
            dc.a.o(e3, new StringBuilder("Exception: "), "CommonUtil");
        }
    }

    public static void B(OTAApplication oTAApplication) {
        l.g("CommonUtil", "deleteDataAndRenamePkg...");
        if (com.oplus.ota.shelf.g.q()) {
            ic.i.f9941f.m("pre_new_sota_version");
            ic.i.f9941f.m("check_New_Sota_Version_Time");
        } else {
            ic.i.f9941f.m("pre_new_ota_version_id");
            ic.i.f9941f.m("pre_new_ota_version");
            ic.i.f9941f.m("check_new_ota_version_time");
        }
        hd.e.a(oTAApplication, ".otaPackage");
        hd.e.a(oTAApplication, ".localUpdatePackage");
        hd.e.a(oTAApplication, ".app");
        hd.e.a(oTAApplication, ".rus");
        A(oTAApplication, false);
    }

    public static int B0(Activity activity) {
        int identifier = activity.getResources().getIdentifier("status_bar_height", "dimen", "android");
        return T1(identifier > 0 ? activity.getResources().getDimensionPixelSize(identifier) : (int) activity.getResources().getDimension(R.dimen.status_bar_height), activity);
    }

    public static boolean B1() {
        return OplusFeatureConfigManager.getInstance().hasFeature("oplus.software.pms_sellmode");
    }

    public static void B2(InputStream inputStream, File file) {
        if (inputStream == null) {
            l.d("CommonUtil", "InputStream is null.");
            return;
        }
        byte[] bArr = new byte[Segment.SHARE_MINIMUM];
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            while (true) {
                try {
                    int i9 = inputStream.read(bArr);
                    if (i9 == -1) {
                        fileOutputStream.close();
                        return;
                    }
                    fileOutputStream.write(bArr, 0, i9);
                } catch (Throwable th) {
                    try {
                        fileOutputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
                l.d("CommonUtil", "streamToFile IOException" + e);
            }
        } catch (IOException e3) {
            l.d("CommonUtil", "streamToFile IOException" + e3);
        }
    }

    public static void C(Context context) {
        D(context);
        hd.g.j(context).b();
        hd.g.j(context).e();
    }

    public static ImageView C0(Context context) {
        int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
        int dimensionPixelSize = identifier > 0 ? context.getResources().getDimensionPixelSize(identifier) : (int) context.getResources().getDimension(R.dimen.status_bar_height);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView.setLayoutParams(new ViewGroup.LayoutParams(-1, dimensionPixelSize));
        return imageView;
    }

    public static boolean C1(Context context) {
        if (context == null) {
            return false;
        }
        return (!Q0(context) || TextUtils.isEmpty(ic.f.f9938f.i("upgrade_invite_h5_url")) || TextUtils.isEmpty(ic.f.f9938f.i("upgrade_invite_h5_message"))) ? false : true;
    }

    public static boolean C2(Context context, String str) {
        OplusPackageManager oplusPackageManager = OplusPackageManager.getOplusPackageManager(context);
        try {
            int oplusFreezePackageState = oplusPackageManager.getOplusFreezePackageState(str, 0);
            if (oplusFreezePackageState == 0) {
                return true;
            }
            int iOplusUnFreezePackage = oplusPackageManager.oplusUnFreezePackage(str, 0, 1, 0, "com.oplus.ota");
            l.d("CommonUtil", "Unfreeze package results - freeze: " + oplusFreezePackageState + ", unfreeze: " + iOplusUnFreezePackage);
            return iOplusUnFreezePackage == 0;
        } catch (RemoteException e3) {
            l.e("CommonUtil", "Failed to unfreeze package: " + str, e3);
            return false;
        }
    }

    public static void D(Context context) {
        e2(0, context);
        j2(0, context);
        if (context != null) {
            try {
                Uri uri = u0.b.f13223a;
                context.getContentResolver().delete(u0.b.f13223a, "message_id = ? AND package_name = ?", new String[]{"20210430", "com.oplus.ota"});
                l.c("CommonUtil", "deleteSettingCard success");
            } catch (Exception e3) {
                l.c("CommonUtil", "deleteMessage Exception " + e3.toString());
            }
        }
        u2(context, false);
    }

    public static int D0() {
        String str = SystemProperties.get("sys.ota.checkmode", "0");
        return (str == null || str.equals("") || !str.equals("1")) ? 0 : 1;
    }

    public static void D1() {
        l.c("CommonUtil", "isSupportLiveAlert: LiveAlert disabled");
    }

    public static void D2(Context context, String str) {
        l.c("CommonUtil", "updateAlphaVersionInfo " + hg.c.D() + " " + ic.i.f9941f.c("key_disable_feedback", true));
        if (!hg.c.D() || !ic.i.f9941f.c("key_disable_feedback", true)) {
            SystemProperties.set("persist.sys.feedback.alphaVersion", "unknow");
        } else if (h.x().equals(SystemProperties.get("persist.sys.feedback.alphaVersion", "unknow"))) {
            l.c("CommonUtil", "alphaVersion is the same as OtaVersion and does not need to be modified");
        } else {
            SystemProperties.set("persist.sys.feedback.alphaVersion", str);
            v2(context);
        }
    }

    public static int E(Context context, int i9) {
        return (int) ((i9 * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static int E0(Activity activity) {
        int iT1;
        if (activity == null) {
            return 0;
        }
        View viewFindViewById = activity.findViewById(R.id.toolbar);
        if (viewFindViewById == null || viewFindViewById.getHeight() <= 0) {
            TypedValue typedValue = new TypedValue();
            iT1 = activity.getTheme().resolveAttribute(android.R.attr.actionBarSize, typedValue, true) ? T1(TypedValue.complexToDimensionPixelSize(typedValue.data, activity.getResources().getDisplayMetrics()), activity) : 56;
            dc.a.m(iT1, "getToolBarHeightDp fallback: ", "CommonUtil");
        } else {
            iT1 = T1(viewFindViewById.getHeight(), activity);
            dc.a.m(iT1, "getToolBarHeightDp measured: ", "CommonUtil");
        }
        return B0(activity) + iT1;
    }

    public static boolean E1(Activity activity) {
        if (activity == null || !activity.isInMultiWindowMode() || !h.O()) {
            return false;
        }
        WindowManager windowManager = activity.getWindowManager();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (windowManager != null) {
            windowManager.getDefaultDisplay().getRealMetrics(displayMetrics);
        } else {
            displayMetrics = activity.getResources().getDisplayMetrics();
        }
        if (displayMetrics.heightPixels < displayMetrics.widthPixels || !activity.isInMultiWindowMode()) {
            return false;
        }
        int windowingMode = activity.getResources().getConfiguration().windowConfiguration.getWindowingMode();
        if (!WindowConfiguration.isFloating(windowingMode)) {
            if (windowingMode != 6) {
                return false;
            }
            WindowManager windowManager2 = activity.getWindowManager();
            if (windowManager2 != null) {
                Rect bounds = windowManager2.getCurrentWindowMetrics().getBounds();
                Rect bounds2 = windowManager2.getMaximumWindowMetrics().getBounds();
                int iWidth = bounds.width();
                int iWidth2 = bounds2.width();
                if (iWidth2 > 0) {
                    float f3 = iWidth / iWidth2;
                    if (f3 >= 0.42f && f3 <= 0.58f) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public static String E2(long j2) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j2);
        String strI = I('/', calendar);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HH:mm:ss", Locale.ENGLISH);
        StringBuilder sbU = androidx.view.e.u(strI, " ");
        sbU.append(simpleDateFormat.format(calendar.getTime()));
        return sbU.toString();
    }

    public static void F(Context context, String str) {
        if (context != null && context.checkCallingOrSelfPermission("oplus.permission.OPLUS_COMPONENT_SAFE") != 0) {
            throw new SecurityException(androidx.view.e.D("Permission denial: romupdate provider requires:oplus.permission.OPLUS_COMPONENT_SAFE from package: ", str));
        }
    }

    public static long F0(int i9, long j2) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j2);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, i9);
        calendar.set(14, 0);
        long timeInMillis = calendar.getTimeInMillis();
        if (timeInMillis >= j2) {
            return timeInMillis;
        }
        calendar.add(5, 1);
        return calendar.getTimeInMillis();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002c  */
    public static boolean F1(String str) {
        String str2;
        if (!G1(true)) {
            return false;
        }
        if (!str.isEmpty()) {
            String str3 = "";
            if (!str.equals("")) {
                if (str.contains("_")) {
                    String[] strArrSplit = str.split("_");
                    if (strArrSplit.length == 4) {
                        str2 = strArrSplit[2];
                    } else {
                        str2 = "";
                    }
                } else {
                    str2 = "";
                }
                String strI = ic.i.f9941f.i("newTasteOtaVersion");
                if (strI.contains("_")) {
                    String[] strArrSplit2 = strI.split("_");
                    if (strArrSplit2.length == 4) {
                        str3 = strArrSplit2[2];
                    }
                }
                if (str2.compareTo(str3) >= 0) {
                    return false;
                }
                l.d("CommonUtil", "number version not match deviceNumberVersion = " + str3 + " ,packageNumberVersion = " + str2);
                return true;
            }
        }
        l.i("CommonUtil", "number version not match,taste ver is latest, newRealOtaVersion is null!");
        return true;
    }

    public static void F2(View view, int i9, boolean z10) {
        if (view == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (marginLayoutParams.topMargin != i9) {
                marginLayoutParams.topMargin = i9;
                view.setLayoutParams(marginLayoutParams);
            }
            if (z10) {
                if (marginLayoutParams instanceof LinearLayout.LayoutParams) {
                    ((LinearLayout.LayoutParams) marginLayoutParams).gravity = 1;
                    view.setLayoutParams(marginLayoutParams);
                } else if (marginLayoutParams instanceof RelativeLayout.LayoutParams) {
                    ((RelativeLayout.LayoutParams) marginLayoutParams).addRule(14);
                    view.setLayoutParams(marginLayoutParams);
                }
            }
        }
    }

    public static String G(long j2) {
        StringBuilder sb2 = new StringBuilder(32);
        Formatter formatter = new Formatter(sb2);
        sb2.setLength(0);
        if (j2 < 1024) {
            return j2 + "B";
        }
        if (j2 < 1048576) {
            formatter.format("%.2fKB", Double.valueOf(j2 / 1024.0d));
            return sb2.toString();
        }
        if (j2 < 1073741824) {
            formatter.format("%.2fMB", Double.valueOf(j2 / 1048576.0d));
            return sb2.toString();
        }
        formatter.format("%.2fGB", Double.valueOf(j2 / 1.073741824E9d));
        return sb2.toString();
    }

    public static String G0(Context context) {
        if (!TextUtils.isEmpty(Settings.Global.getString(context.getContentResolver(), "recordOtaRecruitAid"))) {
            l.c("CommonUtil", "getUpgType: recruit");
            return "recruit";
        }
        if (!TextUtils.isEmpty(ic.i.f9941f.i("newTasteOtaVersion"))) {
            l.c("CommonUtil", "getUpgType: taste");
            return "taste";
        }
        if (ic.f.f9938f.c("is_local_update", false)) {
            l.c("CommonUtil", "getUpgType: local");
            return "local";
        }
        l.c("CommonUtil", "getUpgType: ota");
        return "ota";
    }

    public static boolean G1(boolean z10) {
        if (!z10) {
            return h.x().equalsIgnoreCase(ic.i.f9941f.i("curTasteOtaVersion"));
        }
        boolean zQ = com.oplus.ota.shelf.g.q();
        String strI = ic.i.f9941f.i(zQ ? "newTasteSotaVersion" : "newTasteOtaVersion");
        String strI2 = ic.f.f9938f.i(zQ ? "new_shelf_version" : "realOtaVersion");
        if (strI.isEmpty() || strI2.isEmpty()) {
            return false;
        }
        return strI2.equalsIgnoreCase(strI);
    }

    public static void G2(Context context, String str) {
        String string = Settings.Global.getString(context.getContentResolver(), "recordOtaRecruitAid");
        l.c("CommonUtil", "recordRecruitId: " + string + " recruitAid: " + str);
        if (string == null) {
            string = "";
        }
        if (string.equals(str)) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            ArrayMap arrayMap = new ArrayMap();
            arrayMap.put("ota_status", String.valueOf(ic.f.f9938f.e(-1, "update_state")));
            arrayMap.put("recruitId", string);
            ed.a.g(arrayMap);
            dc.a.d(arrayMap, new StringBuilder("report cancel recruit: "), "DcsUtil", "2002").onCommon(context, "ota_report", "cancel_recruit", arrayMap);
        } else {
            ArrayMap arrayMap2 = new ArrayMap();
            arrayMap2.put("ota_status", String.valueOf(ic.f.f9938f.e(-1, "update_state")));
            arrayMap2.put("recruitId", str);
            ed.a.g(arrayMap2);
            dc.a.d(arrayMap2, new StringBuilder("report recruit success: "), "DcsUtil", "2002").onCommon(context, "ota_report", "recruit_success", arrayMap2);
        }
        Intent intent = new Intent("oplus.intent.action.ACTION_OTA_RECRUIT_SUCCESS");
        intent.putExtra(Fields.VERSION_CODE, str);
        intent.addFlags(268435456);
        intent.setPackage("com.oplus.ota");
        context.getApplicationContext().sendBroadcast(intent, "oplus.permission.OPLUS_COMPONENT_SAFE");
    }

    public static String H(String str) {
        if (str.startsWith("coloros") && str.contains(".") && str.indexOf(".") == str.lastIndexOf(".")) {
            if (str.endsWith("alpha")) {
                return str.replace("alpha", ".0alpha");
            }
            return str.endsWith("beta") ? str.replace("beta", ".0beta") : str.concat(".0");
        }
        if (!str.startsWith("coloros") || str.contains(".")) {
            return str;
        }
        if (str.endsWith("alpha")) {
            return str.replace("alpha", ".0.0alpha");
        }
        return str.endsWith("beta") ? str.replace("beta", ".0.0beta") : str.concat(".0.0");
    }

    public static String H0(int i9, String str) {
        JSONObject jSONObject;
        try {
            JSONArray jSONArray = new JSONArray(ic.f.f9938f.i("upgrade_invite_h5_message"));
            return (jSONArray.length() == 0 || (jSONObject = jSONArray.getJSONObject(i9 % jSONArray.length())) == null) ? "" : jSONObject.getString(str);
        } catch (Exception e3) {
            dc.a.o(e3, new StringBuilder("Exception: "), "CommonUtil");
            return "";
        }
    }

    public static boolean H1(Context context) {
        if (context == null) {
            return false;
        }
        try {
            String stringForUser = Settings.Secure.getStringForUser(context.getContentResolver(), "timepower_config", UserHandle.myUserId());
            if (stringForUser == null) {
                stringForUser = "090011127220001127";
            }
            return stringForUser.length() == 18 && 1 == Integer.parseInt(stringForUser.substring(14, 15));
        } catch (NumberFormatException e3) {
            l.e("CommonUtil", "isTurnOnTimerPowerShutDownSwitch: exception occurred", e3);
            return false;
        }
    }

    public static JSONObject H2(String str) {
        JSONObject jSONObject = new JSONObject();
        if (str == null || str.isEmpty()) {
            l.d("CommonUtil", "updateRecruitState recruitInfo is null!");
            return jSONObject;
        }
        try {
            JSONObject jSONObject2 = new JSONObject(str);
            jSONObject.put("recruitActivityID", jSONObject2.optString("recruitActivityID"));
            jSONObject.put("recruitTitle", jSONObject2.optString("recruitTitle"));
            jSONObject.put("recruitState", 5);
        } catch (NullPointerException e3) {
            l.d("CommonUtil", "updateRecruitState NullPointerException : " + e3.getMessage());
        } catch (JSONException e10) {
            dc.a.t(e10, new StringBuilder("updateRecruitState JSONException : "), "CommonUtil");
        }
        return jSONObject;
    }

    public static String I(char c4, Calendar calendar) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("", Locale.ENGLISH);
        if (c4 == '.') {
            simpleDateFormat.applyPattern("yyyy.MM.dd");
        } else if (c4 == '/') {
            simpleDateFormat.applyPattern("yyyy/MM/dd");
        } else {
            simpleDateFormat.applyPattern("yyyy-MM-dd");
        }
        return simpleDateFormat.format(calendar.getTime());
    }

    public static int I0(Activity activity, View view, boolean z10) {
        int i9;
        int i10 = 0;
        if (activity == null || view == null) {
            return 0;
        }
        try {
            WindowManager windowManager = activity.getWindowManager();
            WindowMetrics currentWindowMetrics = windowManager.getCurrentWindowMetrics();
            WindowMetrics maximumWindowMetrics = windowManager.getMaximumWindowMetrics();
            currentWindowMetrics.getBounds();
            Rect bounds = maximumWindowMetrics.getBounds();
            int iE = E(activity, B0(activity));
            int iE2 = E(activity, e0(activity));
            int iWidth = bounds.width();
            int iHeight = bounds.height();
            boolean z11 = (h.L(activity) && !h.J()) || h.O();
            int iMax = Math.max(iWidth, iHeight);
            if (z11 || !(z10 || activity.isInMultiWindowMode())) {
                int iHeight2 = ((WindowManager) activity.getSystemService("window")).getCurrentWindowMetrics().getBounds().height();
                int[] iArr = new int[2];
                view.getLocationInWindow(iArr);
                int i11 = iHeight2 - iArr[1];
                if (N0(activity)) {
                    WeakHashMap weakHashMap = t0.f1408a;
                    n1 n1VarA = l0.a(view);
                    if (n1VarA != null) {
                        i11 -= n1VarA.f1401a.f(7).d;
                    }
                }
                i9 = i11;
            } else {
                i9 = (iMax - iE) - iE2;
            }
            if (i9 >= 0) {
                i10 = i9;
            }
            l.c("CommonUtil", "getUsableHeightDp result heightPx=" + i10 + " heightDp=" + T1(i10, activity));
            return T1(i10, activity);
        } catch (Exception e3) {
            l.c("CommonUtil", "getUsableHeightDp error: " + e3.getMessage());
            return T1(activity.getResources().getDisplayMetrics().heightPixels, activity);
        }
    }

    public static boolean I1(PackageInfo packageInfo, String str) {
        if (TextUtils.isEmpty(str)) {
            l.d("CommonUtil", "Version check expectedVersionCode: null");
            return true;
        }
        String strValueOf = String.valueOf(packageInfo.getLongVersionCode());
        l.d("CommonUtil", "Version check - current: " + strValueOf + ", expected: " + str);
        return strValueOf.compareTo(str) >= 0;
    }

    public static void I2(int i9, Context context, String str, String str2, String str3) {
        if (context == null) {
            l.d("CommonUtil", "updateRecruitStateInfo context is null");
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("recruitActivityID", str);
            jSONObject.put("recruitTitle", str2);
            jSONObject.put("recruitState", i9);
        } catch (JSONException e3) {
            dc.a.t(e3, new StringBuilder("updateRecruitStateInfo JSONException : "), "CommonUtil");
        }
        l.c("CommonUtil", "updateRecruitStateInfo : " + jSONObject + " type " + str3);
        Settings.Secure.putString(context.getContentResolver(), str3, jSONObject.toString());
    }

    public static String J(String str, Object... objArr) {
        return objArr.length > 0 ? String.format(str, objArr) : str;
    }

    public static int J0(String str) {
        if (!str.isEmpty() && !"".equals(str)) {
            if (k.f11870f.contains(str)) {
                return 2;
            }
            if (k.f11871g.contains(str)) {
                return 3;
            }
        }
        return 0;
    }

    public static void J1(Context context, String str) {
        if (TextUtils.isEmpty(str) || context == null) {
            return;
        }
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
        if ("realme".equalsIgnoreCase(Build.BRAND) && h.I() && !T0(context, "com.realmecomm.app")) {
            intent.setPackage("com.android.vending");
        }
        intent.setFlags(268468224);
        try {
            context.startActivity(intent);
        } catch (ActivityNotFoundException unused) {
            l.d("CommonUtil", "Activity Not Found");
        }
    }

    public static void J2(Context context, String str, String str2, String str3, String str4) {
        int i9 = 5;
        str3.getClass();
        switch (str3) {
            case "cancel":
            case "not_appointment":
                i9 = 1;
                break;
            case "reject":
                i9 = 4;
                break;
            case "in_trial":
                break;
            case "pass":
                i9 = 3;
                break;
            case "reviewing":
                i9 = 2;
                break;
            default:
                i9 = 0;
                break;
        }
        I2(i9, context, str, str2, str4);
    }

    public static Intent K(Context context, Intent intent) {
        List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 0);
        if (listQueryIntentActivities == null || listQueryIntentActivities.size() != 1) {
            l.i("CommonUtil", "getExplicitIntent, resolveInfo == null or more than one service have same intent action, return null");
            return null;
        }
        ActivityInfo activityInfo = listQueryIntentActivities.get(0).activityInfo;
        ComponentName componentName = new ComponentName(activityInfo.packageName, activityInfo.name);
        Intent intent2 = new Intent(intent);
        intent2.setComponent(componentName);
        return intent2;
    }

    public static int K0(Context context) {
        int iE = ic.f.f9938f.e(-1, "support_mobile");
        int iG0 = g0(context);
        if (iG0 == 1 || iG0 == 6) {
            return 0;
        }
        if (iG0 == 2) {
            return iE == 0 ? 0 : 1;
        }
        return iE == 0 ? 2 : 1;
    }

    public static boolean K1(String str) {
        try {
            return str.split("_")[0].equalsIgnoreCase(h.x().split("_")[0]);
        } catch (Exception e3) {
            dc.a.o(e3, new StringBuilder("matchPrefix Exception: "), "CommonUtil");
            return false;
        }
    }

    public static void K2(Context context) {
        if (G1(true)) {
            I2(1, context, ic.i.f9941f.i("newTasteOtaVersion"), "", "newVersionTaste");
        } else if (G1(false)) {
            I2(5, context, ic.i.f9941f.i("curTasteOtaVersion"), "", "newVersionTaste");
        } else {
            I2(0, context, "", "", "newVersionTaste");
        }
    }

    public static int L() {
        if (!ic.f.f9938f.c("is_local_update", false)) {
            return (ic.f.f9938f.e(-1, "param_flag") & 1) == 1 ? 1 : 0;
        }
        l.c("CommonUtil", "Local update do not allow auto install");
        return 0;
    }

    public static void L0(Context context, int i9, int i10) {
        if (c0()) {
            l.c("CommonUtil", "The user downloads manually, no need to judge the change of the switch");
            return;
        }
        if (i9 == 0 && i10 == 1) {
            m2(context);
        } else if (i9 == 1 && i10 == 0) {
            dd.a.h(context);
        } else {
            l.c("CommonUtil", "There is no change in the switch state and no processing is required");
        }
    }

    public static boolean L1(Context context) {
        boolean z10;
        if (context == null) {
            return false;
        }
        boolean zQ0 = Q0(context);
        KeyguardManager keyguardManager = (KeyguardManager) context.getSystemService("keyguard");
        if (keyguardManager == null || !keyguardManager.isKeyguardSecure()) {
            z10 = false;
        } else {
            l.c("LockScreenUtil", "keyguard secure");
            z10 = true;
        }
        int iE = new ic.h(context, 0).e(0, "key_disable_ota_install_check");
        dc.a.m(iE, "disableOtaInstallCheck=", "CommonUtil");
        boolean z11 = iE == 0;
        boolean z12 = hd.b.B;
        boolean zG1 = G1(true);
        l.c("CommonUtil", "needJumpToOtaCheckPage-->isBigVersionUpdate:" + zQ0 + "  isKeyguardSecure:" + z10 + "  isAllowedByRUS:" + z11 + "  isFeatureSupport:" + z12 + "   isTasteVersion：" + zG1);
        return zQ0 && z10 && z11 && z12 && !zG1;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00cc A[Catch: Exception -> 0x00bc, TRY_LEAVE, TryCatch #1 {Exception -> 0x00bc, blocks: (B:26:0x0071, B:28:0x0077, B:30:0x007f, B:32:0x008a, B:35:0x00be, B:36:0x00cc), top: B:44:0x0071 }] */
    public static void L2(Context context) {
        if (context == null) {
            return;
        }
        String strP0 = p0(context);
        String string = context.getString(R.string.local_update_version_type_other);
        if (strP0 != null) {
            try {
                if (!strP0.contains("ROM_")) {
                    string = strP0.contains("PRE_") ? context.getString(R.string.local_update_version_type_pre_a) : context.getString(R.string.local_update_version_type_other);
                } else if (strP0.contains(".Y.")) {
                    string = context.getString(R.string.local_update_version_type_rom_y);
                } else {
                    string = strP0.contains(".W.") ? context.getString(R.string.local_update_version_type_rom_w) : context.getString(R.string.local_update_version_type_rom_w);
                }
            } catch (Exception e3) {
                e3.printStackTrace();
                l.d("CommonUtil", e3.getMessage());
            }
        }
        ic.f.f9938f.u(string, "new_version_type");
        if (strP0 != null) {
            try {
                if (strP0.contains("_")) {
                    String[] strArrSplit = strP0.split("_");
                    if (strArrSplit.length != 4) {
                        ic.f.f9938f.u(I('.', Calendar.getInstance()), "new_timestamp_h5");
                    } else if (strArrSplit[3].length() >= 8) {
                        String strSubstring = strArrSplit[3].substring(0, 8);
                        ic.f.f9938f.u(strSubstring.substring(0, 4) + "." + strSubstring.substring(4, 6) + "." + strSubstring.substring(6), "new_timestamp_h5");
                    }
                } else {
                    ic.f.f9938f.u(I('.', Calendar.getInstance()), "new_timestamp_h5");
                }
            } catch (Exception e10) {
                e10.printStackTrace();
                l.d("CommonUtil", e10.getMessage());
            }
        } else {
            ic.f.f9938f.u(I('.', Calendar.getInstance()), "new_timestamp_h5");
        }
    }

    public static int[] M(Context context) {
        String[] strArrSplit = dd.a.y(context).split("#");
        int[] iArr = new int[2];
        try {
            iArr[0] = Integer.parseInt(strArrSplit[0]);
            int i9 = Integer.parseInt(strArrSplit[1]);
            iArr[1] = i9;
            int i10 = iArr[0];
            if (i10 < 0 || i9 < 0 || i10 >= 1440 || i9 >= 1440) {
                throw new Exception("number error!!");
            }
            if (i10 >= i9) {
                iArr[1] = i9 + 1440;
            }
            l.g("CommonUtil", "auto install range BeginTime = " + iArr[0] + " EndTime = " + iArr[1]);
            return iArr;
        } catch (Exception e3) {
            l.c("CommonUtil", "Exception " + e3.toString());
            iArr[0] = 120;
            iArr[1] = 300;
        }
    }

    public static int M0() {
        return a1() ? 101 : 100;
    }

    public static void M1(Context context) {
        if (c0()) {
            hd.g gVarJ = hd.g.j(context);
            gVarJ.getClass();
            if (B1()) {
                l.c("NotificationHelper", "sellMode has disable notifyForAutoInstall");
            } else if (dd.a.K((Context) gVarJ.f9668h)) {
                l.c("NotificationHelper", "notifyForAutoInstall false, big version upgrade and not has enough space");
            } else {
                Intent intentK = K((Context) gVarJ.f9668h, new Intent("com.oplus.ota.MAIN"));
                if (intentK == null) {
                    l.c("NotificationHelper", "build notifyForAutoInstallNotification entry ui is not exist!!");
                } else {
                    Intent intent = new Intent(intentK);
                    intent.setFlags(268435456);
                    intent.setPackage("com.oplus.ota");
                    PendingIntent pendingIntentG = gVarJ.g(intent, 268435456, true);
                    ((Context) gVarJ.f9668h).getString(R.string.notify_install_finish_content);
                    Context context2 = (Context) gVarJ.f9668h;
                    String strV = V(context2, context2.getString(R.string.dialog_and_notify_reboot_message));
                    Notification.Builder builderH = gVarJ.h((Context) gVarJ.f9668h);
                    builderH.setContentTitle(((Context) gVarJ.f9668h).getString(R.string.dialog_and_notify_reboot_title));
                    builderH.setContentText(strV).setPriority(1).setContentIntent(pendingIntentG);
                    Intent intent2 = new Intent(intentK);
                    intent2.setFlags(268435456);
                    intent2.putExtra("button_click", "install_from_notification");
                    intent2.setPackage("com.oplus.ota");
                    builderH.addAction(new Notification.Action.Builder((Icon) null, ((Context) gVarJ.f9668h).getString(R.string.reboot_now_button), PendingIntent.getActivity((Context) gVarJ.f9668h, 2, intent2, 335544320)).build());
                    D1();
                    Notification notificationBuild = builderH.build();
                    notificationBuild.flags |= 16;
                    ((NotificationManager) gVarJ.f9669i).notify(88766, notificationBuild);
                    l.c("CommonUtil", "setNightInstallNotifyFlag = true");
                    ic.f.f9938f.p("isNotifyWillInstallAtNight", true);
                }
            }
        } else {
            hd.g gVarJ2 = hd.g.j(context);
            gVarJ2.getClass();
            if (B1()) {
                l.c("NotificationHelper", "sellMode has disable notifyInstall");
            } else {
                Context context3 = (Context) gVarJ2.f9668h;
                if (dd.a.K(context3)) {
                    l.c("NotificationHelper", "notifyInstallNewVersion false, big version upgrade and not has enough space");
                } else {
                    Intent intentK2 = K(context3, new Intent("com.oplus.ota.MAIN"));
                    if (intentK2 == null) {
                        l.c("NotificationHelper", "buildInstallNewVersionNotification entry ui is not exist!!");
                    } else {
                        Intent intent3 = new Intent(intentK2);
                        intent3.setFlags(268435456);
                        intent3.setPackage("com.oplus.ota");
                        PendingIntent pendingIntentG2 = gVarJ2.g(intent3, 268435456, true);
                        context3.getString(R.string.notify_install_finish_content);
                        String strV2 = V(context3, context3.getString(R.string.dialog_and_notify_reboot_message));
                        Notification.Builder builderH2 = gVarJ2.h(context3);
                        builderH2.setContentTitle(context3.getString(R.string.dialog_and_notify_reboot_title));
                        builderH2.setContentText(strV2).setPriority(1).setContentIntent(pendingIntentG2);
                        Intent intent4 = new Intent(intentK2);
                        intent4.setFlags(268435456);
                        intent4.putExtra("button_click", "install_from_notification");
                        intent4.putExtra("cancel_notify", true);
                        intent4.setPackage("com.oplus.ota");
                        builderH2.addAction(new Notification.Action.Builder((Icon) null, context3.getString(R.string.reboot_now_button), PendingIntent.getActivity(context3, 2, intent4, 335544320)).build());
                        Intent intent5 = new Intent("oplus.intent.action.ACTION_INSTALL_TONIGHT");
                        intent5.setPackage("com.oplus.ota");
                        builderH2.addAction(new Notification.Action.Builder((Icon) null, context3.getString(R.string.reboot_at_night_button), PendingIntent.getBroadcast(context3, 3, intent5, 335544320)).build());
                        D1();
                        Notification notificationBuild2 = builderH2.build();
                        if (!Q0(context3)) {
                            notificationBuild2.flags |= 16;
                        }
                        ((NotificationManager) gVarJ2.f9669i).notify(88766, notificationBuild2);
                    }
                }
            }
        }
        z2(context);
    }

    public static void M2(Context context, String str, boolean z10) {
        ic.h hVar = new ic.h(context, 1);
        Intent intent = new Intent("oplus.intent.action.DEEP_SLEEP_ESPECIAL_TRAFFIC_REQ");
        intent.setPackage("com.oplus.battery");
        if (z10) {
            intent.putExtra("req", AcTraceConstant.EVENT_START);
            hVar.p("ota_deep_sleep_mode_open", true);
        } else {
            intent.putExtra("req", "stop");
            hVar.p("ota_deep_sleep_mode_open", false);
        }
        intent.putExtra("job", str);
        intent.putExtra("pkg", "com.oplus.ota");
        context.sendBroadcast(intent, "oplus.permission.OPLUS_COMPONENT_SAFE");
    }

    public static long N(String str) {
        StatFs statFs = new StatFs(str);
        return statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong();
    }

    public static boolean N0(Context context) {
        int i9 = Settings.System.getInt(context.getContentResolver(), "enable_launcher_taskbar", -1);
        int i10 = Settings.Secure.getInt(context.getContentResolver(), "navigation_mode", -1);
        int i11 = Settings.System.getInt(context.getContentResolver(), "enable_launcher_tools_transient_entry", -1);
        int i12 = Settings.Global.getInt(context.getContentResolver(), "oplus_system_folding_mode", -1);
        StringBuilder sbT = androidx.view.e.t("navMode = ", i10, "  taskBar = ", i9, "  folderState= ");
        sbT.append(i12);
        sbT.append("  taskBarHide");
        sbT.append(i11);
        l.c("CommonUtil", sbT.toString());
        if (i10 == 2) {
            return i12 == 1 && i9 == 1 && i11 == 0;
        }
        return true;
    }

    public static void N1(Activity activity) {
        l.c("CommonUtil", "openFeedback");
        Intent intent = new Intent("com.oplus.operationManual.CUSTOM_LAUNCH");
        intent.setClassName("com.coloros.operationManual", "com.coloros.operationManual.feedbackandtips.view.activity.MainActivity");
        intent.addFlags(268435456);
        intent.putExtra("upgradeType", ic.i.f9941f.e(0, "ota_update_type"));
        intent.putExtra("OperationType", 1002);
        activity.startActivity(intent);
    }

    public static int N2(File file) {
        l.c("CommonUtil", "verifyLocalPackageCert!");
        if (!file.exists()) {
            l.i("CommonUtil", "verifyLocalPackageCert fail for non-exist file " + file);
            return -38;
        }
        File file2 = new File("/system/etc/security/otacerts.zip");
        if (file2.exists()) {
            return O2(file, file2);
        }
        l.c("CommonUtil", "cert verify file not exist!");
        return 1;
    }

    public static Drawable O(Context context, boolean z10) {
        int i9;
        if (context == null) {
            return null;
        }
        ScreenUtil$ScreenType screenUtil$ScreenTypeC = e9.a.C(context);
        l.g("CommonUtil", "getBgDrawable isLocalUpdate = " + z10);
        if (z10) {
            boolean zW0 = W0(context);
            l.g("CommonUtil", "getBgDrawable: isDarkMode=" + zW0);
            i9 = zW0 ? R.drawable.bg_local_black : R.drawable.local_update_bg;
        } else {
            boolean z11 = o0(m0()) == 17;
            int i10 = f.f11862a[screenUtil$ScreenTypeC.ordinal()];
            if (i10 == 1 || i10 == 2) {
                i9 = z11 ? R.drawable.kv_bg_17_card : R.drawable.kv_bg_16_card;
            } else {
                i9 = z11 ? R.drawable.kv_bg_17 : R.drawable.kv_bg_16_immersive;
            }
        }
        SparseArray sparseArray = f11864b;
        synchronized (sparseArray) {
            try {
                Drawable.ConstantState constantState = (Drawable.ConstantState) sparseArray.get(i9);
                if (constantState != null) {
                    return constantState.newDrawable(context.getResources()).mutate();
                }
                Drawable drawableB = r.c.b(context, i9);
                if (drawableB == null || drawableB.getConstantState() == null) {
                    return drawableB;
                }
                sparseArray.put(i9, drawableB.getConstantState());
                return drawableB.getConstantState().newDrawable(context.getResources()).mutate();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void O0(Context context, View view, boolean z10) {
        Integer numValueOf;
        int i9;
        ImageView imageView = (ImageView) view.findViewById(R.id.card_bg);
        if (imageView != null) {
            imageView.setForceDarkAllowed(false);
        }
        ImageView imageView2 = (ImageView) view.findViewById(R.id.card_logo);
        if (imageView2 != null) {
            imageView2.setForceDarkAllowed(false);
            l.g("CommonUtil", "getLogoDrawable: isLocalUpdate= " + z10);
            int iO0 = o0(m0());
            if (z10) {
                boolean zW0 = W0(context);
                l.g("CommonUtil", "getLogoDrawable: isDarkMode=" + zW0);
                i9 = zW0 ? R.drawable.logo_coloros_dark : R.drawable.logo_coloros;
            } else {
                i9 = iO0 == 17 ? R.drawable.logo_coloros_17 : R.drawable.logo_coloros_dark_16_1;
            }
            imageView2.setImageDrawable(r.c.b(context, i9));
        }
        ImageView imageView3 = (ImageView) view.findViewById(R.id.iv_version_logo);
        if (imageView3 != null) {
            imageView3.setForceDarkAllowed(false);
            int iO1 = o0(m0());
            dc.a.v(iO1, "getVersionLogoId brand = , version = ", "CommonUtil");
            if (iO1 == 17) {
                numValueOf = Integer.valueOf(R.drawable.kv_17);
            } else {
                numValueOf = iO1 == 16 ? Integer.valueOf(R.drawable.kv_16_1) : null;
            }
            Drawable drawableB = numValueOf != null ? r.c.b(context, numValueOf.intValue()) : null;
            if (drawableB != null) {
                imageView3.setImageDrawable(drawableB);
            }
        }
    }

    public static void O1(Activity activity) {
        l.c("CommonUtil", "openWSN");
        Intent intent = new Intent("com.oplus.upgrade.ACTION.FROM.OTA");
        intent.setPackage("com.oplus.upgradeguide");
        intent.putExtra("enterFrom", "ota");
        intent.addFlags(268435456);
        intent.putExtra("upgradeType", ic.i.f9941f.e(0, "ota_update_type"));
        intent.putExtra("OperationType", 1002);
        intent.putExtra("canShowFeedback", hg.c.c(activity));
        activity.startActivity(intent);
    }

    public static int O2(File file, File file2) {
        try {
            RecoverySystem.verifyPackage(file, null, file2);
            l.i("CommonUtil", "verifyPackage true");
            return 1;
        } catch (IOException e3) {
            l.i("CommonUtil", "verifyPackage IOException :" + e3.toString());
            e3.printStackTrace();
            return -39;
        } catch (GeneralSecurityException e10) {
            l.c("CommonUtil", "otaPackage MD5:" + u4.d.S(file));
            l.i("CommonUtil", "verifyPackage GeneralSecurityException " + e10.toString());
            e10.printStackTrace();
            return -40;
        }
    }

    public static String P(String str) {
        String headerField = "";
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            if (httpURLConnection.getResponseCode() != 200) {
                return "";
            }
            headerField = httpURLConnection.getHeaderField("X-IP-Source");
            ic.f.f9938f.u(headerField, "cdn_header_field");
            l.c("CommonUtil", "getCDNVender_headerField:" + headerField);
            return headerField;
        } catch (Exception e3) {
            dc.a.o(e3, new StringBuilder("getCDNVender"), "CommonUtil");
            return headerField;
        }
    }

    public static void P0(FragmentActivity fragmentActivity, View view, String str) {
        AppCompatActivity appCompatActivity;
        COUIToolbar cOUIToolbar;
        if ((fragmentActivity instanceof AppCompatActivity) && (appCompatActivity = (AppCompatActivity) fragmentActivity) != null && view != null && ((COUIToolbar) view.findViewById(R.id.toolbar)) != null && (cOUIToolbar = (COUIToolbar) view.findViewById(R.id.toolbar)) != null) {
            appCompatActivity.m0(cOUIToolbar);
            cOUIToolbar.setNavigationOnClickListener(new a0(appCompatActivity, 18));
            o9.e eVarK0 = appCompatActivity.k0();
            if (eVarK0 != null) {
                eVarK0.c0(false);
                eVarK0.g0(str);
            }
        }
        ((COUIToolbar) view.findViewById(R.id.toolbar)).setIsTitleCenterStyle(true);
    }

    public static ContextThemeWrapper P1(int i9, Context context) {
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i9);
        if (contextThemeWrapper.getResources().getBoolean(R.bool.support_theme_overlay)) {
            String str = y2.b.f13646b;
            y2.a.f13645a.a(contextThemeWrapper);
        }
        return contextThemeWrapper;
    }

    public static int P2(File file) {
        l.c("CommonUtil", "verifyZipPackageCert!");
        if (!file.exists()) {
            l.i("CommonUtil", "verifyZipPackageCert fail for non-exist file " + file);
            return -38;
        }
        File file2 = new File("/system_ext/etc/security/specialcerts.zip");
        if (ec.g.m()) {
            file2 = new File("/system/etc/security/otacerts.zip");
        }
        if (file2.exists()) {
            return O2(file, file2);
        }
        l.c("CommonUtil", "cert verify file not exist!");
        return 1;
    }

    public static int Q(Context context, ScreenUtil$ScreenType screenUtil$ScreenType, boolean z10) {
        int i9;
        if (z10) {
            int i10 = f.f11862a[screenUtil$ScreenType.ordinal()];
            i9 = Constants.STATUS_ERROR_KIT_UNCAUGHT;
            if (i10 != 1) {
                i9 = i10 != 2 ? 343 : 343;
            } else if (e9.a.J(context)) {
                i9 = 342;
            }
        } else {
            i9 = 240;
        }
        dc.a.m(i9, "getCardViewHeight ", "CommonUtil");
        return i9;
    }

    public static boolean Q0(Context context) {
        if (context == null) {
            return false;
        }
        String strI = ic.f.f9938f.i("realAndroidVersion");
        String strA = h.a();
        if (TextUtils.isEmpty(strI) || TextUtils.isEmpty(strA)) {
            return false;
        }
        return !strI.replace(" ", "").equalsIgnoreCase(strA.replace(" ", ""));
    }

    public static void Q1(Context context) {
        if (context == null) {
            return;
        }
        int iE = ic.f.f9938f.e(-1, "update_state");
        if (OTAService.N.contains(Integer.valueOf(iE))) {
            l.c("CommonUtil", "Running local update , do not allow change ota state");
        } else if (iE >= 1) {
            l.c("CommonUtil", "black limit no update, but has data in local, so clear the data!!!");
            j(context);
            z(context, true);
            C(context);
        }
    }

    public static void Q2(OTAApplication oTAApplication) {
        try {
            Settings.System.putString(oTAApplication.getContentResolver(), "com.oplus.ota.last_ota_version", p0(oTAApplication));
        } catch (Exception e3) {
            dc.a.o(e3, new StringBuilder("can not get SETTINGS_LAST_OTA_VERSION "), "CommonUtil");
        }
    }

    public static int R(Context context, ScreenUtil$ScreenType screenUtil$ScreenType, int i9) {
        int iT1 = T1(((WindowManager) context.getSystemService("window")).getCurrentWindowMetrics().getBounds().width(), context);
        int i10 = f.f11862a[screenUtil$ScreenType.ordinal()];
        int iCeil = (i10 == 1 || i10 == 2) ? (int) Math.ceil(((double) (iT1 - i9)) / 2.0d) : 24;
        dc.a.m(iCeil, "getCardViewMarginLeft ", "CommonUtil");
        return iCeil;
    }

    public static boolean R0(Context context, String str) {
        if (context == null) {
            return false;
        }
        String strA = h.a();
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(strA)) {
            return false;
        }
        return !str.replace(" ", "").equalsIgnoreCase(strA.replace(" ", ""));
    }

    public static void R1(Context context, String str) {
        if (context == null) {
            l.c("CommonUtil", "context null");
        } else {
            dd.a.l0(context, str);
            Toast.makeText(context, R.string.will_update_at_night_msg_os16, 0).show();
        }
    }

    public static int S(Context context, ScreenUtil$ScreenType screenUtil$ScreenType) {
        int iA;
        int iT1 = T1(((WindowManager) context.getSystemService("window")).getCurrentWindowMetrics().getBounds().width(), context);
        int i9 = f.f11862a[screenUtil$ScreenType.ordinal()];
        if (i9 != 1) {
            iA = i9 != 2 ? iT1 - 48 : e9.a.A(context);
        } else {
            iA = e9.a.J(context) ? 660 : e9.a.A(context);
        }
        StringBuilder sb2 = new StringBuilder("getCardViewWidth screenType:");
        sb2.append(screenUtil$ScreenType);
        sb2.append(" cardViewWidth:");
        sb2.append(iA);
        sb2.append(" widthDp:");
        dc.a.r(sb2, iT1, "CommonUtil");
        return iA;
    }

    public static boolean S0(String str) {
        Matcher matcher = Pattern.compile("\\d+").matcher(str);
        return !TextUtils.equals(Build.VERSION.RELEASE, matcher.find() ? matcher.group() : "");
    }

    public static void S1(Context context, String str) {
        ic.f.f9938f.u(str, "install_entry");
        Intent intent = new Intent("com.oplus.ota.MAIN");
        intent.setFlags(268435456);
        intent.setPackage("com.oplus.ota");
        intent.putExtra("button_click", "install_from_dialog");
        context.startActivity(intent);
    }

    public static String T() {
        String[] strArrSplit = h.e().split(",");
        int length = strArrSplit.length;
        l.c("CommonUtil", "components num: " + length);
        JSONArray jSONArray = new JSONArray();
        for (int i9 = 0; i9 < length; i9++) {
            JSONObject jSONObject = new JSONObject();
            String str = strArrSplit[i9];
            if (!TextUtils.isEmpty(str)) {
                l.c("CommonUtil", "componentName: " + str);
                String str2 = SystemProperties.get("ro.oplus.image." + str + ".version");
                if (hd.b.f9641s) {
                    dc.a.p("componentVersion: ", str2, "CommonUtil");
                }
                if (TextUtils.isEmpty(str2)) {
                    str2 = SystemProperties.get("ro.oplus.version." + str);
                    dc.a.p("have no image version, manifest componentVersion: ", str2, "CommonUtil");
                }
                if (str.equalsIgnoreCase("base")) {
                    str = "system_vendor";
                }
                try {
                    jSONObject.put("componentName", str);
                    jSONObject.put("componentVersion", str2);
                } catch (JSONException e3) {
                    e3.printStackTrace();
                }
                jSONArray.put(jSONObject);
            }
        }
        return jSONArray.length() > 0 ? jSONArray.toString() : "";
    }

    public static boolean T0(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(str, 128);
            if (applicationInfo != null && applicationInfo.enabled) {
                l.c("CommonUtil", str + " is installed, versionCode:" + applicationInfo.versionCode);
                return true;
            }
        } catch (Exception e3) {
            l.g("CommonUtil", "isAppEnabled exception: " + e3.getMessage());
        }
        l.c("CommonUtil", str + " is not enabled or installed");
        return false;
    }

    public static int T1(int i9, Context context) {
        return (int) ((i9 / context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static void U(Context context, View view) {
        int i9 = Settings.System.getInt(context.getContentResolver(), "enable_launcher_taskbar", -1);
        int i10 = Settings.Secure.getInt(context.getContentResolver(), "navigation_mode", -1);
        int i11 = Settings.Secure.getInt(context.getContentResolver(), "gesture_side_hide_bar_prevention_enable", -1);
        int i12 = ((i9 != 1 || h.K(context)) && i10 != 0) ? 40 : 80;
        if (i10 == 2 && i11 != 1) {
            i12 = 56;
        }
        androidx.constraintlayout.widget.e eVar = (androidx.constraintlayout.widget.e) view.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) eVar).bottomMargin = E(context, i12);
        view.setLayoutParams(eVar);
    }

    public static boolean U0(Context context) {
        return (context == null || 3 == Settings.Global.getInt(context.getContentResolver(), "auto_download_network_type", 1)) ? false : true;
    }

    public static void U1(Context context, View view, boolean z10) {
        ViewGroup.LayoutParams layoutParams;
        if (context == null || view == null) {
            l.c("CommonUtil", "relayoutLogo: context or mRootView is null.");
            return;
        }
        ScreenUtil$ScreenType screenUtil$ScreenTypeC = e9.a.C(context);
        int iQ = Q(context, screenUtil$ScreenTypeC, z10);
        int iS = S(context, screenUtil$ScreenTypeC);
        ImageView imageView = (ImageView) view.findViewById(R.id.card_bg);
        if (imageView != null) {
            imageView.setForceDarkAllowed(false);
            imageView.setImageDrawable(O(context, z10));
        }
        COUICardView cOUICardView = (COUICardView) view.findViewById(R.id.layout_card);
        if (cOUICardView == null || (layoutParams = cOUICardView.getLayoutParams()) == null || !(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        int iR = R(context, screenUtil$ScreenTypeC, iS);
        marginLayoutParams.topMargin = E(context, 12);
        marginLayoutParams.height = E(context, iQ);
        marginLayoutParams.width = E(context, iS);
        if (w1(context)) {
            marginLayoutParams.rightMargin = E(context, iR);
        } else {
            marginLayoutParams.leftMargin = E(context, iR);
        }
        cOUICardView.setLayoutParams(marginLayoutParams);
        StringBuilder sb2 = new StringBuilder("relayoutCardView screenType:");
        sb2.append(screenUtil$ScreenTypeC);
        sb2.append(" cardViewWidth:");
        androidx.view.e.A(sb2, iS, " cardViewHeight:", iQ, " cardViewMarginLeft:");
        dc.a.r(sb2, iR, "CommonUtil");
    }

    public static String V(Context context, String str) {
        String string = context.getString(R.string.questionnaire_os);
        return p1(context) ? String.format(str, String.format(string, a0(W()))) : String.format(str, String.format(string, W()));
    }

    public static boolean V0() {
        return SystemProperties.getBoolean("ro.oplus.dailyota", false);
    }

    public static void V1(Context context, View view, boolean z10) {
        ScrollView scrollView = (ScrollView) view.findViewById(R.id.details_layout);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.details_layout_1);
        LinearLayout linearLayout2 = (LinearLayout) view.findViewById(R.id.download_button_layout);
        LinearLayout linearLayout3 = (LinearLayout) view.findViewById(R.id.overlay_layout);
        COUIInstallLoadProgress cOUIInstallLoadProgress = (COUIInstallLoadProgress) view.findViewById(R.id.download_button);
        ScreenUtil$ScreenType screenUtil$ScreenTypeC = e9.a.C(context);
        Q(context, screenUtil$ScreenTypeC, true);
        int iS = S(context, screenUtil$ScreenTypeC);
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        windowManager.getCurrentWindowMetrics().getBounds().width();
        int i9 = context.getResources().getDisplayMetrics().widthPixels;
        int iR = R(context, screenUtil$ScreenTypeC, iS);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) scrollView.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) linearLayout.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) linearLayout2.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) linearLayout3.getLayoutParams();
        LinearLayout.LayoutParams layoutParams5 = (LinearLayout.LayoutParams) cOUIInstallLoadProgress.getLayoutParams();
        ScreenUtil$ScreenType screenUtil$ScreenType = ScreenUtil$ScreenType.SMALL;
        if (screenUtil$ScreenType == screenUtil$ScreenTypeC || ScreenUtil$ScreenType.MEDIUM == screenUtil$ScreenTypeC) {
            layoutParams3.removeRule(3);
            layoutParams3.addRule(12);
            if (screenUtil$ScreenType == screenUtil$ScreenTypeC) {
                cOUIInstallLoadProgress.setTouchModeWidth(E(context, 296));
            } else {
                cOUIInstallLoadProgress.setTouchModeWidth(E(context, 280));
            }
            layoutParams3.rightMargin = 0;
            layoutParams3.leftMargin = 0;
            layoutParams3.width = -1;
            layoutParams5.bottomMargin = E(context, d0(context) + 24);
            T1(windowManager.getCurrentWindowMetrics().getBounds().height(), context);
            layoutParams2.width = i9;
            layoutParams2.topMargin = E(context, z10 ? 251 : 24);
            layoutParams2.bottomMargin = E(context, !z10 ? 1 : 0);
            layoutParams2.rightMargin = E(context, 0);
            layoutParams2.leftMargin = E(context, 0);
            layoutParams4.leftMargin = 0;
            layoutParams4.rightMargin = 0;
            layoutParams4.width = -1;
        } else {
            layoutParams3.width = E(context, 296);
            cOUIInstallLoadProgress.setTouchModeWidth(E(context, 296));
            layoutParams3.removeRule(3);
            layoutParams3.removeRule(20);
            layoutParams3.removeRule(9);
            layoutParams3.removeRule(21);
            layoutParams3.removeRule(11);
            layoutParams3.addRule(12);
            layoutParams3.addRule(14);
            layoutParams3.leftMargin = 0;
            layoutParams3.rightMargin = 0;
            layoutParams2.topMargin = E(context, 12);
            if (w1(context)) {
                layoutParams2.leftMargin = E(context, iR);
                layoutParams2.rightMargin = E(context, iR);
            } else {
                layoutParams2.rightMargin = E(context, iR);
                layoutParams2.leftMargin = E(context, iR);
            }
            layoutParams2.width = E(context, iS);
        }
        if (z10) {
            layoutParams2.leftMargin = E(context, 40);
            layoutParams2.rightMargin = E(context, 40);
        } else {
            layoutParams2.rightMargin = E(context, iR);
            layoutParams2.leftMargin = E(context, iR);
        }
        layoutParams3.bottomMargin = 0;
        layoutParams5.gravity = 17;
        linearLayout2.setGravity(1);
        cOUIInstallLoadProgress.setLayoutParams(layoutParams5);
        linearLayout2.setLayoutParams(layoutParams3);
        linearLayout.setLayoutParams(layoutParams2);
        scrollView.setLayoutParams(layoutParams);
        linearLayout3.setLayoutParams(layoutParams4);
    }

    public static String W() {
        int i9;
        String strA0 = A0();
        if (TextUtils.isEmpty(strA0)) {
            return m(t0());
        }
        int iIndexOf = strA0.indexOf(95);
        return (iIndexOf < 0 || (i9 = iIndexOf + 1) >= strA0.length()) ? strA0 : strA0.substring(i9);
    }

    public static boolean W0(Context context) {
        return context != null && 32 == (context.getResources().getConfiguration().uiMode & 48);
    }

    public static void W1(Activity activity, View view, boolean z10, boolean z11) {
        int iHeight;
        if (activity == null || view == null) {
            l.c("CommonUtil", "relayoutLogoArea: context or mRootView is null.");
            return;
        }
        View viewFindViewById = view.findViewById(R.id.layout_logo_area);
        View viewFindViewById2 = view.findViewById(R.id.ll_logo_area);
        if (viewFindViewById == null && viewFindViewById2 == null) {
            return;
        }
        if (z11 && z10) {
            if (viewFindViewById == null) {
                viewFindViewById = viewFindViewById2;
            }
            if (viewFindViewById != null) {
                try {
                    WindowManager windowManager = (WindowManager) activity.getSystemService("window");
                    iHeight = windowManager != null ? windowManager.getCurrentWindowMetrics().getBounds().height() : 0;
                } catch (Exception e3) {
                    l.c("CommonUtil", "getCurrentWindowHeight error: " + e3.getMessage());
                }
                if (iHeight <= 0) {
                    iHeight = view.getHeight();
                }
                if (iHeight > 0) {
                    F2(viewFindViewById, Math.max(0, (iHeight - E(activity, KeyRegisterManager.DEFAULT_VALID_DAYS)) / 2), true);
                }
            }
            F2(viewFindViewById2, 0, false);
            return;
        }
        F2(viewFindViewById, 0, false);
        if (viewFindViewById2 == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = viewFindViewById2.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (z10) {
                marginLayoutParams.topMargin = E(activity, E0(activity) + 163);
            } else {
                marginLayoutParams.topMargin = E(activity, 20);
            }
            viewFindViewById2.setLayoutParams(marginLayoutParams);
            if (z10) {
                return;
            }
            ImageView imageView = (ImageView) viewFindViewById2.findViewById(R.id.iv_version_logo);
            if (imageView != null) {
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) imageView.getLayoutParams();
                layoutParams2.height = E(activity, 90);
                layoutParams2.topMargin = E(activity, 35);
                imageView.setLayoutParams(layoutParams2);
            }
            ImageView imageView2 = (ImageView) viewFindViewById2.findViewById(R.id.card_logo);
            if (imageView2 != null) {
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) imageView2.getLayoutParams();
                layoutParams3.height = E(activity, 28);
                layoutParams3.topMargin = E(activity, -13);
                imageView2.setLayoutParams(layoutParams3);
            }
            TextView textView = (TextView) viewFindViewById2.findViewById(R.id.card_market);
            if (textView != null) {
                textView.setTextSize(12.0f);
                LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) textView.getLayoutParams();
                layoutParams4.topMargin = E(activity, -2);
                textView.setLayoutParams(layoutParams4);
            }
        }
    }

    public static String X(Context context) {
        String str;
        context.getString(R.string.notify_download_summery);
        String strV = V(context, context.getString(R.string.dialog_and_notify_default_update_message));
        if (com.oplus.ota.shelf.g.q()) {
            String strI = ic.f.f9938f.i("night_update_content");
            return !TextUtils.isEmpty(strI) ? strI : strV;
        }
        String strW = W();
        String strI2 = ic.f.f9938f.i("upgrade_tips");
        String strGroup = "";
        if (!TextUtils.isEmpty(strW) && !TextUtils.isEmpty(strI2)) {
            String string = context.getString(R.string.questionnaire_os);
            if (p1(context)) {
                str = String.format(string, a0(strW));
            } else {
                if (!TextUtils.isEmpty(strW)) {
                    Matcher matcher = f11865e.matcher(strW);
                    if (matcher.find()) {
                        strGroup = matcher.group();
                    }
                }
                str = String.format(string, strGroup);
            }
            strGroup = String.format(strI2, str);
        }
        return !TextUtils.isEmpty(strGroup) ? strGroup : strV;
    }

    public static boolean X0() {
        return SystemProperties.get("ro.boot.vbmeta.device_state", "locked").equals("locked");
    }

    public static void X1(Activity activity, View view, boolean z10, boolean z11) {
        View viewFindViewById;
        W1(activity, view, z10, z11);
        if (activity == null || view == null || (viewFindViewById = activity.findViewById(R.id.colorAppBarLayout)) == null || viewFindViewById.getHeight() > 0) {
            return;
        }
        viewFindViewById.post(new com.coui.appcompat.toolbar.g(activity, view, z10, z11));
    }

    public static String Y(Context context, long j2) {
        boolean zW1 = w1(context);
        try {
            new DecimalFormat("0.00");
            if (j2 >= 1073741824) {
                if (j2 >= 1073741824000L && j2 < 1099511627776L) {
                    StringBuilder sb2 = new StringBuilder("0.98");
                    sb2.append(zW1 ? "" : " ");
                    sb2.append("TB");
                    return sb2.toString();
                }
                DecimalFormat decimalFormat = new DecimalFormat("0.00");
                StringBuilder sb3 = new StringBuilder();
                sb3.append(decimalFormat.format(j2 / 1.07374182E9f));
                sb3.append(zW1 ? "" : " ");
                sb3.append("GB");
                return sb3.toString();
            }
            if (j2 >= 1048576) {
                if (j2 >= 1048576000 && j2 < 1073741824) {
                    StringBuilder sb4 = new StringBuilder("0.98");
                    sb4.append(zW1 ? "" : " ");
                    sb4.append("GB");
                    return sb4.toString();
                }
                DecimalFormat decimalFormat2 = new DecimalFormat("0.00");
                StringBuilder sb5 = new StringBuilder();
                sb5.append(decimalFormat2.format(j2 / 1048576.0f));
                sb5.append(zW1 ? "" : " ");
                sb5.append("MB");
                return sb5.toString();
            }
            if (j2 < 1024) {
                if (j2 >= 1000 && j2 < 1024) {
                    StringBuilder sb6 = new StringBuilder("1");
                    sb6.append(zW1 ? "" : " ");
                    sb6.append("KB");
                    return sb6.toString();
                }
                StringBuilder sb7 = new StringBuilder();
                sb7.append(j2);
                sb7.append(zW1 ? "" : " ");
                sb7.append("B");
                return sb7.toString();
            }
            if (j2 >= 1024000 && j2 < 1048576) {
                StringBuilder sb8 = new StringBuilder("1");
                sb8.append(zW1 ? "" : " ");
                sb8.append("MB");
                return sb8.toString();
            }
            DecimalFormat decimalFormat3 = new DecimalFormat("0");
            StringBuilder sb9 = new StringBuilder();
            sb9.append(decimalFormat3.format(j2 / 1024.0f));
            sb9.append(zW1 ? "" : " ");
            sb9.append("KB");
            return sb9.toString();
        } catch (Exception unused) {
            return androidx.view.e.p(new StringBuilder("0"), zW1 ? "" : " ", "B");
        }
    }

    public static boolean Y0(Context context) {
        String str = SystemProperties.get("ro.debuggable", "");
        String str2 = SystemProperties.get("ro.secure", "");
        String str3 = SystemProperties.get("ro.adb.secure", "");
        if (str.equals("1") || (str2.equals("0") && str3.equals("0"))) {
            l.c("CommonUtil", "device is root from system property");
            return true;
        }
        String[] strArr = {"/system/xbin/su", "/sbin/su", "/system/su", "/system/bin/su"};
        for (int i9 = 0; i9 < 4; i9++) {
            String str4 = strArr[i9];
            if (new File(str4).exists()) {
                dc.a.p("device is root from su binary file:", str4, "CommonUtil");
                return true;
            }
        }
        try {
            StringBuilder sb2 = new StringBuilder();
            Process processExec = Runtime.getRuntime().exec(new String[]{"which", "su"});
            androidx.view.j jVar = new androidx.view.j(sb2, 1);
            jVar.accept(processExec.getInputStream());
            jVar.accept(processExec.getErrorStream());
            processExec.waitFor();
            if (!sb2.toString().isEmpty()) {
                l.c("CommonUtil", "device is root from witch su work");
                return true;
            }
        } catch (Exception e3) {
            l.d("CommonUtil", e3.getMessage());
        }
        String[] strArr2 = {"com.kingroot.kinguser", "com.kingo.root", "com.topjohnwu.magisk", "io.github.vvb2060.magisk"};
        PackageManager packageManager = context.getPackageManager();
        for (int i10 = 0; i10 < 4; i10++) {
            String str5 = strArr2[i10];
            try {
                packageManager.getPackageInfo(str5, 1);
                l.c("CommonUtil", "device is root from root app installed:" + str5);
                return true;
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        return false;
    }

    public static void Y1(Context context, View view) {
        RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(R.id.layout_text_area);
        if (relativeLayout == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = relativeLayout.getLayoutParams();
        if (layoutParams instanceof RelativeLayout.LayoutParams) {
            ScreenUtil$ScreenType screenUtil$ScreenTypeC = e9.a.C(context);
            int iS = S(context, screenUtil$ScreenTypeC);
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            layoutParams2.removeRule(21);
            layoutParams2.removeRule(11);
            layoutParams2.removeRule(20);
            layoutParams2.removeRule(9);
            layoutParams2.addRule(3, R.id.layout_logo_area);
            layoutParams2.addRule(14);
            layoutParams2.width = E(context, iS);
            layoutParams2.height = -2;
            layoutParams2.topMargin = E(context, 26);
            layoutParams2.leftMargin = 0;
            layoutParams2.rightMargin = 0;
            relativeLayout.setLayoutParams(layoutParams2);
            StringBuilder sb2 = new StringBuilder("relayoutNowifi screenType:");
            sb2.append(screenUtil$ScreenTypeC);
            sb2.append(" cardViewWidth:");
            dc.a.r(sb2, iS, "CommonUtil");
        }
    }

    public static String Z(Context context, Uri uri) {
        String string = "";
        if (context == null || uri == null) {
            return "";
        }
        ContentResolver contentResolver = context.getContentResolver();
        Cursor cursorQuery = null;
        try {
            cursorQuery = contentResolver.query(uri, null, null, null, null);
            if (cursorQuery != null && cursorQuery.moveToFirst()) {
                int columnIndex = cursorQuery.getColumnIndex("_display_name");
                string = columnIndex >= 0 ? cursorQuery.getString(columnIndex) : "";
                l.c("CommonUtil", "realFileName = " + string);
            }
        } catch (Exception e3) {
            l.c("CommonUtil", "get file name from uri failed!" + e3.getMessage());
        } finally {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        }
        return string;
    }

    public static boolean Z0() {
        return SystemProperties.getBoolean("ro.oplus.disable_majorvu", false);
    }

    public static void Z1(Context context, long j2) {
        l.c("CommonUtil", "resetStartingLineTime ,time = " + j2);
        Settings.Secure.putLong(context.getContentResolver(), "com.oplus.ota.starting_line", j2);
    }

    public static String a() {
        return b(m(t0()));
    }

    public static String a0(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            int iIndexOf = str.indexOf(46);
            if (iIndexOf > 0) {
                return str.substring(0, iIndexOf);
            }
            if (iIndexOf < 0) {
                return str;
            }
        } catch (Exception e3) {
            dc.a.o(e3, new StringBuilder("getFirstDecimalDigit error: "), "CommonUtil");
        }
        return "";
    }

    /* JADX WARN: Unreachable blocks removed: 9, instructions: 26 */
    public static boolean a1() {
        return false;
    }

    public static Uri a2(AppointmentActivity appointmentActivity, byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            l.d("CommonUtil", "Received empty image data.");
            return null;
        }
        try {
            String str = appointmentActivity.getString(R.string.poster_file_name) + "_" + System.currentTimeMillis() + ".png";
            File file = new File(appointmentActivity.getCacheDir(), "shared_images");
            if (!file.exists() && !file.mkdirs()) {
                l.d("CommonUtil", "Failed to create shared image cache directory.");
                return null;
            }
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                for (File file2 : fileArrListFiles) {
                    if (file2.isFile() && !file2.delete()) {
                        l.i("CommonUtil", "Failed to delete cached shared image: " + file2.getAbsolutePath());
                    }
                }
            }
            File file3 = new File(file, str);
            FileOutputStream fileOutputStream = new FileOutputStream(file3);
            try {
                fileOutputStream.write(bArr);
                fileOutputStream.close();
                return FileProvider.b(appointmentActivity, "com.oplus.ota.fileprovider", file3);
            } catch (Throwable th) {
                try {
                    fileOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Exception e3) {
            l.c("CommonUtil", "saveScreenshotAndGetUri error: " + e3.getMessage());
            return null;
        }
    }

    public static String b(String str) {
        if (!h.t()) {
            return str;
        }
        int iU = h.u();
        if (iU != 0) {
            if (iU != 5) {
                return str;
            }
            l.c("CommonUtil", "persist prop match add Log Suffix For local rom Version");
            return str + "_LOG";
        }
        if (h.v() != 5) {
            return str;
        }
        l.c("CommonUtil", "ro prop match add Log Suffix For local rom Version");
        return str + "_LOG";
    }

    public static String b0(Context context) {
        String strH0 = h0();
        if (context == null) {
            dc.a.p("context is null, get language tag: ", strH0, "CommonUtil");
            return strH0;
        }
        try {
            int identifier = context.getResources().getIdentifier("language_values_exam", "string", "oplus");
            if (identifier == -1 || identifier == 0) {
                l.d("CommonUtil", "Do not support mapping-language interface");
            } else {
                strH0 = context.getResources().getString(identifier);
            }
        } catch (Exception e3) {
            l.d("CommonUtil", "get language tag: exception: " + e3.toString());
        }
        dc.a.p("get language tag: ", strH0, "CommonUtil");
        return strH0;
    }

    public static boolean b1() {
        boolean z10 = SystemProperties.getBoolean("ro.oplus.gota.switch", false);
        dc.a.q("the gota switch value is : ", "CommonUtil", z10);
        return z10 || hd.b.f9644v;
    }

    public static void b2(OTAApplication oTAApplication, int i9) {
        if (B1()) {
            Intent intent = new Intent("com.oplus.ota.NOTIFY_UPDATE_SUCCESS");
            intent.setPackage("com.oppo.daydreamvideo");
            intent.putExtra("updateType ", i9);
            oTAApplication.sendBroadcast(intent, "oplus.permission.OPLUS_COMPONENT_SAFE");
            l.c("CommonUtil", "sendUpdateBroadcastToSellApp");
        }
    }

    public static void c(View view, int i9) {
        if (view == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            int iE = E(view.getContext(), i9);
            if (marginLayoutParams.bottomMargin != iE) {
                marginLayoutParams.bottomMargin = iE;
                view.setLayoutParams(marginLayoutParams);
            }
        }
    }

    public static boolean c0() {
        boolean zC = ic.f.f9938f.c("isManualDownload", false);
        dc.a.q("getManualDownloadFlag = ", "CommonUtil", zC);
        return zC;
    }

    public static boolean c1() {
        return h.x().equals(SystemProperties.get("persist.sys.feedback.alphaVersion", "unknow")) || V0() || B1();
    }

    public static void c2(int i9, Context context) {
        try {
            OperationManualHelper.INSTANCE.sendEvent(context, Integer.valueOf(i9));
        } catch (Exception e3) {
            l.d("CommonUtil", "sendUpgradeCardEvent Exception: " + e3);
        }
    }

    public static void d(Bundle bundle, String str, Object obj) {
        if (obj == null) {
            bundle.putString(str, null);
            return;
        }
        if (obj instanceof Boolean) {
            bundle.putBoolean(str, ((Boolean) obj).booleanValue());
            return;
        }
        if (obj instanceof Integer) {
            bundle.putInt(str, ((Integer) obj).intValue());
            return;
        }
        if (obj instanceof Float) {
            bundle.putFloat(str, ((Float) obj).floatValue());
            return;
        }
        if (obj instanceof Long) {
            bundle.putLong(str, ((Long) obj).longValue());
            return;
        }
        if (obj instanceof Double) {
            bundle.putDouble(str, ((Double) obj).doubleValue());
        } else if (obj instanceof String) {
            bundle.putString(str, (String) obj);
        } else {
            throw new IllegalArgumentException("Unsupported type " + obj.getClass());
        }
    }

    public static int d0(Context context) {
        int i9 = Settings.System.getInt(context.getContentResolver(), "enable_launcher_taskbar", -1);
        int identifier = context.getResources().getIdentifier("navigation_bar_height", "dimen", "android");
        int iT1 = T1(identifier > 0 ? context.getResources().getDimensionPixelSize(identifier) : 0, context);
        l.c("CommonUtil", "isFoldingModeClose = " + h.K(context) + " ,taskbar=" + i9);
        if (i9 != 1 || h.K(context)) {
            return iT1;
        }
        return 44;
    }

    public static boolean d1() {
        return OplusFeatureConfigManager.getInstance().hasFeature("oplus.software.game.pel_support") || OplusFeatureConfigManager.getInstance().hasFeature("oplus.software.game.lol_support") || OplusFeatureConfigManager.getInstance().hasFeature("oplus.software.game.mlbb_support") || OplusFeatureConfigManager.getInstance().hasFeature("oplus.software.game.esports_tournament_support");
    }

    public static void d2(int i9, Context context) {
        int iE = ic.f.f9938f.e(-1, "update_state");
        l.c("CommonUtil", "Download States :" + i9 + " status = " + iE);
        if (OTAExportUiProvider.f7940b.contains(Integer.valueOf(iE))) {
            l.c("CommonUtil", "OTA_AUTO_DOWNLOAD_STATUS should check the alarm now");
            int iB = i.b(context);
            if (i9 == 0) {
                if (iB == 2 || iB == 1) {
                    l.c("CommonUtil", "User change switch to Wlan&Data, so set alarm");
                    dd.a.h0(context, System.currentTimeMillis());
                    return;
                }
                return;
            }
            if (i9 == 1) {
                if (iB == 2) {
                    l.c("CommonUtil", "User change switch to Wlan, so set alarm");
                    dd.a.h0(context, System.currentTimeMillis());
                }
                if (iB == 1) {
                    l.c("CommonUtil", "User change switch to Wlan, so cancel alarm");
                    dd.a.f(context);
                    return;
                }
                return;
            }
            if (i9 != 2) {
                if (i9 != 3) {
                    return;
                }
                l.c("CommonUtil", "User change switch to No_auto_download, so cancel alarm");
                dd.a.f(context);
                return;
            }
            if (iB == 1) {
                l.c("CommonUtil", "User change switch to Data, so set alarm");
                dd.a.h0(context, System.currentTimeMillis());
            }
            if (iB == 2) {
                l.c("CommonUtil", "User change switch to Data, so cancel alarm");
                dd.a.f(context);
            }
        }
    }

    public static String e(String str) {
        if (str == null) {
            return null;
        }
        try {
            return id.a.d(str.getBytes(UCHeaderHelperV2.UTF_8));
        } catch (UnsupportedEncodingException e3) {
            l.d("CommonUtil", "encoding wong in calBufMd5");
            e3.printStackTrace();
            return null;
        }
    }

    public static int e0(Activity activity) {
        if (Settings.System.getInt(activity.getContentResolver(), "enable_launcher_taskbar", -1) == 1 && !h.K(activity)) {
            return 44;
        }
        int i9 = Settings.Secure.getInt(activity.getContentResolver(), "navigation_mode", -1);
        int i10 = Settings.Secure.getInt(activity.getContentResolver(), "gesture_side_hide_bar_prevention_enable", -1);
        if (i9 == 2 && i10 == 1) {
            return 0;
        }
        int identifier = activity.getResources().getIdentifier("navigation_bar_height", "dimen", "android");
        return T1(identifier > 0 ? activity.getResources().getDimensionPixelSize(identifier) : 0, activity);
    }

    public static boolean e1() {
        return V0() || B1();
    }

    public static void e2(int i9, Context context) {
        if (context == null) {
            return;
        }
        if (i9 == 1 && dd.a.K(context)) {
            l.c("CommonUtil", "setCornerMark not show, big version upgrade and not has enough space");
            int iE = ic.f.f9938f.e(-1, "update_state");
            if (iE >= 1 && iE < 6) {
                ed.a.p(1, context);
            } else if (iE >= 6) {
                ed.a.p(6, context);
            }
            i9 = 0;
        }
        dc.a.m(i9, "cornermark: ", "CommonUtil");
        try {
            Settings.System.putInt(context.getContentResolver(), "oplus_customize_ota_patch", i9);
        } catch (Exception e3) {
            dc.a.o(e3, new StringBuilder("can not get oplus_customize_ota_patch "), "CommonUtil");
        }
    }

    public static void f(int i9, Context context) {
        if (context == null) {
            return;
        }
        dc.a.m(i9, "call OtaCard Update, otaCardStates :", "CommonUtil");
        String strI = ic.f.f9938f.i("new_colorosVersion");
        String string = Settings.Global.getString(context.getContentResolver(), "recordOtaRecruitAid");
        boolean zC = ic.f.f9938f.c("is_recruit", false);
        if (TextUtils.isEmpty(string) && !k.f11876l.contains(Integer.valueOf(i9))) {
            l.c("CommonUtil", "Ota is not in recruit , can't call OtaCard Update");
        } else {
            ic.g.f9939f.r(i9, "last_otacard_states");
            new Thread(new d(context, string, strI, zC, i9)).start();
        }
    }

    public static long f0(String str) {
        try {
            URLConnection uRLConnectionOpenConnection = new URL(str).openConnection();
            uRLConnectionOpenConnection.setConnectTimeout(2000);
            uRLConnectionOpenConnection.connect();
            long date = uRLConnectionOpenConnection.getDate();
            l.c("CommonUtil", "netTime :" + date);
            return date;
        } catch (Exception e3) {
            l.c("CommonUtil", "getNetTime exception:" + e3.getMessage());
            l.c("CommonUtil", "netTime==0");
            return 0L;
        }
    }

    public static boolean f1(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || str.compareTo(str2) >= 0) {
            return true;
        }
        l.c("CommonUtil", "A version with a lower Security patch is detected. detectedSecurityVersion = " + str + ", currentSecurityPatchVersion =" + str2);
        return false;
    }

    public static void f2(Context context) {
        if (3 == Settings.Global.getInt(context.getContentResolver(), "auto_download_network_type", 1)) {
            Settings.Global.putInt(context.getContentResolver(), "auto_download_network_type", 1);
            h2(1, context);
            d2(1, context);
        }
        if (Settings.Global.getInt(context.getContentResolver(), "can_update_at_night", 0) == 0) {
            Settings.Global.putInt(context.getContentResolver(), "can_update_at_night", 1);
            td.c.b(context.getContentResolver(), "can_update_at_night", 1);
            int iE = ic.f.f9938f.e(-1, "update_state");
            dc.a.m(iE, "status =  ", "CommonUtil");
            if (iE == 6 || iE == 12) {
                if (dd.a.e(context)) {
                    dd.a.l0(context, "at_night_install_entry");
                } else {
                    dd.a.h(context);
                }
            }
        }
    }

    public static void g(Context context) {
        if (context == null) {
            return;
        }
        if (!g1(context)) {
            l.c("CommonUtil", "It is not ColorOS Version Cross Update, don't need to call What'S New Update");
            return;
        }
        l.c("CommonUtil", "It is ColorOS Version Cross Update, need to call What'S New Update");
        try {
            ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(Uri.parse("content://com.oplus.upgradeguide/"));
            try {
                if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                    contentProviderClientAcquireUnstableContentProviderClient.call("callWhatSNewUpdate", "", new Bundle());
                }
            } catch (Exception e3) {
                l.d("CommonUtil", e3.getMessage());
            } finally {
                if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                    contentProviderClientAcquireUnstableContentProviderClient.close();
                }
            }
        } catch (Exception e10) {
            l.d("CommonUtil", e10.getMessage());
        }
    }

    public static int g0(Context context) {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo == null || !activeNetworkInfo.isAvailable()) {
            return 0;
        }
        switch (activeNetworkInfo.getType()) {
            case 0:
            case 2:
            case 3:
            case 4:
            case 5:
                return 2;
            case 1:
                return 1;
            case 6:
                return 4;
            case 7:
                return 6;
            default:
                return 5;
        }
    }

    public static boolean g1(Context context) {
        if (context == null) {
            return false;
        }
        String strI = ic.f.f9938f.i("realOsVersion");
        String str = (String) ic.f.f9938f.l(k0(), "old_colorosVersion");
        l.c("CommonUtil", "dbNewOS = " + strI + " localOS = " + str);
        if (TextUtils.isEmpty(strI) || TextUtils.isEmpty(str)) {
            return false;
        }
        String strReplace = strI.replace(" ", "");
        if (strReplace.contains(".") && strReplace.indexOf(46) + 2 < strReplace.length() + 1) {
            strReplace = strReplace.substring(0, strReplace.indexOf(46) + 2);
        }
        String strReplace2 = str.replace(" ", "");
        if (strReplace2.contains(".") && strReplace2.indexOf(46) + 2 < strReplace2.length() + 1) {
            strReplace2 = strReplace2.substring(0, strReplace2.indexOf(46) + 2);
        }
        return !strReplace.equalsIgnoreCase(strReplace2);
    }

    public static void g2(Boolean bool, Context context) {
        l.c("CommonUtil", "set Download flag : " + bool);
        boolean zC = new ic.h(context, 0).c("upgrade_testing_notify_flag", false);
        ic.f.f9938f.u(bool, "download_flag");
        if (bool.booleanValue() || !zC) {
            r2(bool.booleanValue() ? 1 : 0, context);
        }
    }

    public static boolean h(Activity activity, boolean z10) {
        int iE = ic.f.f9938f.e(-1, "update_state");
        if (z10) {
            return false;
        }
        if (k.f11872h.contains(Integer.valueOf(iE))) {
            return C1(activity);
        }
        if (i(activity)) {
            return true;
        }
        return hg.c.c(activity);
    }

    public static String h0() {
        return Locale.getDefault().toLanguageTag();
    }

    /* JADX WARN: Unreachable blocks removed: 6, instructions: 8 */
    public static boolean h1() {
        return false;
    }

    public static void h2(int i9, Context context) {
        if (3 != i9) {
            td.c.b(context.getContentResolver(), "enhanced_auto_download_switch", 1);
        } else {
            td.c.b(context.getContentResolver(), "enhanced_auto_download_switch", 0);
        }
    }

    public static boolean i(Activity activity) {
        if (activity == null) {
            return false;
        }
        String string = Settings.System.getString(activity.getContentResolver(), "oplus_wsn_show");
        if (TextUtils.isEmpty(string)) {
            return false;
        }
        String[] strArrSplit = string.split("#");
        if (strArrSplit.length < 2) {
            return false;
        }
        String str = strArrSplit[0];
        String strK0 = k0();
        String strH = H(str.replace(" ", "").toLowerCase());
        String strH2 = H(strK0.replace(" ", "").toLowerCase());
        String str2 = strArrSplit[1];
        String lowerCase = h.a().replace(" ", "").toLowerCase();
        String lowerCase2 = str2.replace(" ", "").toLowerCase();
        StringBuilder sbL = dc.a.l("targetAndroidVersion is ", lowerCase2, ", targetColorOSVersion is ", strH, " localAndroid is ");
        sbL.append(lowerCase);
        sbL.append(" localOsVersion is ");
        sbL.append(strH2);
        l.c("CommonUtil", sbL.toString());
        return lowerCase.equalsIgnoreCase(lowerCase2) && strH2.equalsIgnoreCase(strH);
    }

    public static int i0() {
        String strI;
        if (com.oplus.ota.shelf.g.q()) {
            l.g("CommonUtil", "getNewOplusOsVersion: isNewShelfOtaUpdate");
            strI = m0();
        } else {
            strI = ic.f.f9938f.i("new_colorosVersion");
            l.g("CommonUtil", "getNewOplusOsVersion: colorOsVersion is " + strI);
        }
        return o0(strI);
    }

    public static boolean i1(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        boolean zContains = k.c.contains(str);
        dc.a.q("isManualDownloadType = ", "CommonUtil", zContains);
        return zContains;
    }

    public static void i2(Context context, View view) {
        String string = Settings.System.getString(context.getContentResolver(), "current_typeface_name");
        l.g("CommonUtil", "mTypefaceName" + string);
        TextView textView = (TextView) view.findViewById(R.id.card_market);
        TextView textView2 = (TextView) view.findViewById(R.id.tv_version_message);
        TextView textView3 = (TextView) view.findViewById(R.id.tv_version_title);
        TextView textView4 = (TextView) view.findViewById(R.id.tv_check_update_message);
        if (k0().contains("15")) {
            if (k.f11868b.contains(string) || string == null) {
                Typeface typeface = k.f11867a;
                textView.setTypeface(typeface);
                textView2.setTypeface(typeface);
                if (!b0(context).contains("zh-")) {
                    textView3.setTypeface(typeface);
                    textView4.setTypeface(typeface);
                }
            } else {
                Typeface typeface2 = Typeface.DEFAULT;
                textView.setTypeface(typeface2);
                textView2.setTypeface(typeface2);
                textView3.setTypeface(typeface2);
                textView4.setTypeface(typeface2);
            }
        }
        textView.setFontVariationSettings("'wght' 500");
        textView2.setFontVariationSettings("'wght' 500");
        textView3.setFontVariationSettings("'wght' 500");
        if (textView4 != null) {
            textView4.setFontVariationSettings("'wght' 500");
        }
    }

    public static void j(Context context) {
        dd.a.f(context);
        dd.a.h(context);
        dd.a.g(context);
        Intent intent = new Intent("oplus.intent.action.OTA_DELAY_NOTIFY_REBOOT");
        intent.setPackage(context.getPackageName());
        ((AlarmManager) context.getSystemService("alarm")).cancel(PendingIntent.getBroadcast(context, 0, intent, 335544320));
        l.c("OTAStrategy", "cancelDelayNotifyRebootAlarm");
        dd.a.i(context);
        ic.f.f9938f.m("key_sell_mode_sota_upgrade_alarm_time");
    }

    public static String j0(String str) {
        String[] strArrSplit;
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String strReplace = str.toLowerCase().replace("coloros", "").replace(" ", "");
        return (!strReplace.contains(".") || (strArrSplit = strReplace.split("\\.")) == null || strArrSplit.length < 2 || !hd.b.f9643u) ? strReplace : strArrSplit[0];
    }

    public static boolean j1(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        boolean zContains = k.d.contains(str);
        dc.a.q("isManualInstallType = ", "CommonUtil", zContains);
        return zContains;
    }

    public static void j2(int i9, Context context) {
        if (context == null) {
            return;
        }
        if (i9 == 1 && dd.a.K(context)) {
            l.c("CommonUtil", "setCornerMark not show, big version upgrade and not has enough space");
            int iE = ic.f.f9938f.e(-1, "update_state");
            if (iE >= 1 && iE < 6) {
                ed.a.p(1, context);
            } else if (iE >= 6) {
                ed.a.p(6, context);
            }
            i9 = 0;
        }
        l.c("CommonUtil", "LauncherCornerMark: " + i9);
        Intent intent = new Intent("oplus.intent.action.settings.OTA_CORNER_MARK_CHANGED");
        intent.setPackage("com.android.settings");
        l.c("CommonUtil", "send broadcast to settings to change launcher cornermark");
        try {
            Settings.System.putInt(context.getContentResolver(), "oplus_custom_ota_dot_on_launcher", i9);
        } catch (Exception e3) {
            dc.a.o(e3, new StringBuilder("can not get oplus_custom_ota_dot_on_launcher"), "CommonUtil");
        }
        context.sendBroadcast(intent, "oplus.permission.OPLUS_COMPONENT_SAFE");
    }

    public static boolean k(String str) {
        StringBuilder sb2;
        if (TextUtils.isEmpty(str)) {
            l.c("CommonUtil", "pathStr is empty!");
            return false;
        }
        if (!new File(str).exists()) {
            l.c("CommonUtil", "file " + str + " not exists");
            return false;
        }
        FileSystem fileSystem = null;
        try {
            try {
                Path path = Paths.get(str, new String[0]);
                fileSystem = FileSystems.getDefault();
                if (fileSystem == null) {
                    if (fileSystem != null) {
                        try {
                            fileSystem.close();
                        } catch (Exception e3) {
                            e = e3;
                            sb2 = new StringBuilder("FileSystem close Exception: ");
                            sb2.append(e.getMessage());
                            l.i("CommonUtil", sb2.toString());
                        }
                    }
                    return false;
                }
                UserPrincipalLookupService userPrincipalLookupService = fileSystem.getUserPrincipalLookupService();
                PosixFileAttributeView posixFileAttributeView = (PosixFileAttributeView) Files.getFileAttributeView(path, PosixFileAttributeView.class, new LinkOption[0]);
                if (!TextUtils.isEmpty("cache")) {
                    posixFileAttributeView.setGroup(userPrincipalLookupService.lookupPrincipalByGroupName("cache"));
                }
                if (!TextUtils.isEmpty("")) {
                    posixFileAttributeView.setOwner(userPrincipalLookupService.lookupPrincipalByName(""));
                }
                try {
                    fileSystem.close();
                    return true;
                } catch (Exception e10) {
                    l.i("CommonUtil", "FileSystem close Exception: " + e10.getMessage());
                    return true;
                }
            } catch (Throwable th) {
                if (fileSystem != null) {
                    try {
                        fileSystem.close();
                    } catch (Exception e11) {
                        l.i("CommonUtil", "FileSystem close Exception: " + e11.getMessage());
                    }
                }
                throw th;
            }
        } catch (Exception e12) {
            if (e12 instanceof UserPrincipalNotFoundException) {
                l.c("CommonUtil", "group cacheor owner not exists!");
            } else {
                l.c("CommonUtil", "change owner and group failed ,exception is " + e12.getMessage());
            }
            if (fileSystem != null) {
                try {
                    fileSystem.close();
                } catch (Exception e13) {
                    e = e13;
                    sb2 = new StringBuilder("FileSystem close Exception: ");
                    sb2.append(e.getMessage());
                    l.i("CommonUtil", sb2.toString());
                }
            }
        }
    }

    public static String k0() {
        String strQ = h.q();
        if (strQ == null || strQ.length() == 0) {
            strQ = "V1.0.0";
        }
        String lowerCase = strQ.toLowerCase(Locale.getDefault());
        String str = "alpha";
        if (!lowerCase.endsWith("alpha")) {
            str = "beta";
            if (!lowerCase.endsWith("beta")) {
                str = "";
            }
        }
        int iIndexOf = strQ.indexOf("V") + 1;
        if (-1 == iIndexOf) {
            iIndexOf = 0;
        }
        int iIndexOf2 = strQ.indexOf("_");
        if (-1 == iIndexOf2) {
            iIndexOf2 = strQ.length();
        }
        String strU = dc.a.u("ColorOS", strQ.substring(iIndexOf, iIndexOf2).replaceAll("\n", " "), str);
        dc.a.p("ROMVERSION = ", strU, "CommonUtil");
        return strU;
    }

    public static boolean k1(Activity activity) {
        return Settings.System.getInt(activity.getContentResolver(), "system_material_blur_enable", 0) == 1;
    }

    public static void k2(EntryActivity entryActivity, boolean z10) {
        if (entryActivity != null) {
            entryActivity.runOnUiThread(new r(entryActivity, 1, 1 == true ? 1 : 0));
        }
    }

    public static boolean l(String str, PosixFilePermission[] posixFilePermissionArr) {
        if (TextUtils.isEmpty(str)) {
            l.c("CommonUtil", "dir is empty!");
            return false;
        }
        if (!new File(str).exists()) {
            l.c("CommonUtil", "file " + str + " not exists");
            return false;
        }
        try {
            HashSet hashSet = new HashSet();
            Path path = Paths.get(str, new String[0]);
            Collections.addAll(hashSet, posixFilePermissionArr);
            Files.setPosixFilePermissions(path, hashSet);
            l.c("CommonUtil", "change permission success :" + str);
            return true;
        } catch (IOException e3) {
            l.c("CommonUtil", "change permission failed !" + e3);
            return false;
        }
    }

    public static String l0(String str) {
        if (str == null || str.length() == 0) {
            str = "V12";
        }
        String str2 = "ColorOS" + str.toUpperCase().replaceAll("V", "");
        dc.a.p("osVersion = ", str2, "CommonUtil");
        return str2;
    }

    public static boolean l1(Activity activity) {
        if (activity == null) {
            return false;
        }
        try {
            if (activity.isInMultiWindowMode()) {
                return E1(activity) || e9.a.C(activity) == ScreenUtil$ScreenType.SMALL;
            }
            return false;
        } catch (Exception e3) {
            l.c("CommonUtil", "isNarrowInMultiWindow error: " + e3.getMessage());
            return false;
        }
    }

    public static void l2(View view) {
        if (h.M()) {
            return;
        }
        TextView textView = (TextView) view.findViewById(R.id.card_market);
        textView.setTextColor(Color.parseColor("#000000"));
        textView.setForceDarkAllowed(true);
    }

    public static String m(String str) {
        String strSubstring = "";
        if (str.indexOf(95) >= 0) {
            StringBuilder sb2 = new StringBuilder();
            String strSubstring2 = str.indexOf(95) >= 0 ? str.substring(0, str.indexOf(95)) : "";
            if (hd.b.f9636n != 2) {
                strSubstring = strSubstring2;
            } else {
                String str2 = SystemProperties.get("ro.vendor.oplus.exp.version", "");
                if (!TextUtils.isEmpty(str2) && str2.indexOf(95) >= 0) {
                    strSubstring = str2.substring(0, str2.indexOf(95));
                }
            }
            if (strSubstring.isEmpty()) {
                l.c("CommonUtil", "prefix is empty ,set  prefix = defaultPrefix");
            } else {
                strSubstring2 = strSubstring;
            }
            l.c("CommonUtil", "getPrefix: " + strSubstring2);
            sb2.append(strSubstring2);
            sb2.append(str.substring(str.indexOf(95)));
            strSubstring = sb2.toString();
        }
        if (!strSubstring.isEmpty()) {
            str = strSubstring;
        }
        l.c("CommonUtil", "getShowVersion: ".concat(str));
        return str;
    }

    public static String m0() {
        String[] strArrSplit;
        String strK = h.k();
        if (strK == null || strK.length() == 0) {
            strK = "";
        }
        int iIndexOf = strK.indexOf("V") + 1;
        if (-1 == iIndexOf) {
            iIndexOf = 0;
        }
        int iIndexOf2 = strK.indexOf("_");
        if (-1 == iIndexOf2) {
            iIndexOf2 = strK.length();
        }
        String strSubstring = strK.substring(iIndexOf, iIndexOf2);
        l.c("CommonUtil", strSubstring);
        return (!strSubstring.contains(".") || (strArrSplit = strSubstring.split("\\.")) == null || strArrSplit.length < 2 || !hd.b.f9643u) ? strSubstring : strArrSplit[0];
    }

    public static boolean m1(String str) {
        if (str == null) {
            return false;
        }
        return str.equals("global_dialog_install_delay") || str.equals("notification_install_tonight");
    }

    public static void m2(Context context) {
        int iE = ic.f.f9938f.e(-1, "update_state");
        dc.a.m(iE, "current state = ", "CommonUtil");
        if (!k.f11873i.contains(Integer.valueOf(iE))) {
            l.b("The new version has not been downloaded successfully, no need to set night install alarm!");
            return;
        }
        ArrayList arrayList = dd.a.f8590a;
        if (h1()) {
            if (!dd.a.T(context).booleanValue() || (dd.a.T(context).booleanValue() && dd.a.c0())) {
                ic.f.f9938f.u("silence_update", "install_entry");
                l.c("CommonUtil", "silence update, set alarm");
                dd.a.l0(context, "data_network_auto_install_entry");
                return;
            }
            l.c("CommonUtil", "silence update ,can not update under pinLock!");
        }
        if (dd.a.e(context)) {
            dd.a.l0(context, "at_night_install_entry");
        }
    }

    public static boolean n() {
        String strI = ic.f.f9938f.i("old_otaVersion");
        if (TextUtils.isEmpty(strI)) {
            return false;
        }
        String strX = h.x();
        HashMap map = new HashMap();
        map.put(strI, v0(strI));
        l.h("CommonUtil", "fromVersionStr is: " + strI + " curVersionStr is: " + strX, map);
        int iB = dd.a.B(strI);
        int iB2 = dd.a.B(strX);
        l.c("CommonUtil", "show check version diff, fromVersionID: " + iB + " and curVersionID is: " + iB2);
        if (iB == iB2) {
            return false;
        }
        l.c("CommonUtil", "from version is different from current version, the system has updated!");
        return true;
    }

    public static int n0() {
        int iE = ic.f.f9938f.e(-1, "update_state");
        if (k.f11873i.contains(Integer.valueOf(iE))) {
            return 3;
        }
        if (iE == 1) {
            return 1;
        }
        return k.f11872h.contains(Integer.valueOf(iE)) ? 2 : 0;
    }

    public static boolean n1(Context context) {
        if (context != null) {
            return Settings.Global.getInt(context.getContentResolver(), "can_update_at_night", 0) == 1 && L() == 1;
        }
        l.c("CommonUtil", "isNightUpdateEnabledByUserAndServer context null");
        return false;
    }

    public static void n2(OTAApplication oTAApplication) {
        if ("oppo".equalsIgnoreCase(h.c()) && "CN".equals(h.C())) {
            String str = (String) ic.f.f9938f.l(k0(), "old_colorosVersion");
            String str2 = (String) ic.f.f9938f.l(str, "new_colorosVersion");
            String str3 = (String) ic.f.f9938f.l(str, "realOsVersion");
            StringBuilder sbL = dc.a.l("lastOSVersion: ", str, " currentOSVersion: ", str2, "currentRealOSVersion :");
            sbL.append(str3);
            l.c("CommonUtil", sbL.toString());
            if (!q1(str3, str)) {
                l.c("CommonUtil", "It's not os version cross update, no need to set record.");
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            ArrayList arrayList = new ArrayList();
            arrayList.add(str);
            arrayList.add(str2);
            arrayList.add(str3);
            arrayList.add(String.valueOf(jCurrentTimeMillis));
            String strReplace = String.join("__", arrayList).replace(" ", "");
            l.c("CommonUtil", "setOSUpgradeInfoToOperationManual osUpgradeRecord: " + strReplace);
            Settings.Global.putString(oTAApplication.getContentResolver(), "os_upgrade_record", strReplace);
        }
    }

    public static void o(Context context) {
        l.c("CommonUtil", "start checkRecruitPromote");
        ic.g.f9939f.s("last_check_recruit_promote_time", System.currentTimeMillis());
        Intent intent = new Intent("oplus.intent.action.START_CHECK_RECRUIT_PROMOTE");
        intent.setPackage(context.getPackageName());
        intent.setComponent(new ComponentName("com.oplus.ota", "com.oplus.ota.service.OTAService"));
        context.startService(intent);
    }

    public static int o0(String str) {
        int i9 = -1;
        if (TextUtils.isEmpty(str)) {
            l.i("CommonUtil", "getMajorVersionFromString: version is empty");
        } else {
            Matcher matcher = d.matcher(str);
            if (matcher.find()) {
                try {
                    i9 = Integer.parseInt(matcher.group());
                } catch (NumberFormatException e3) {
                    l.e("CommonUtil", "getMajorVersionFromString: parse version error = " + str, e3);
                }
            } else {
                l.i("CommonUtil", "getMajorVersionFromString: no major version found, version = " + str);
            }
        }
        dc.a.p("getOtaUiResourceVersion: displayVersion = ", str, "CommonUtil");
        if (i9 == 17) {
            return 17;
        }
        return i9 == 16 ? 16 : 0;
    }

    public static boolean o1(Context context) {
        return (context == null || hd.b.C || !((TelephonyManager) context.getSystemService("phone")).isNetworkRoaming()) ? false : true;
    }

    public static void o2(OTAApplication oTAApplication) {
        int i9 = Settings.Global.getInt(oTAApplication.getContentResolver(), "persist.sys.ota.checkmode", 0);
        dc.a.m(i9, "getOtaCheckMode checkMode: ", "CommonUtil");
        if (i9 == 2 || i9 == 1) {
            l.c("CommonUtil", "set checkMode from " + i9 + " to 0");
            Settings.Global.putInt(oTAApplication.getContentResolver(), "persist.sys.ota.checkmode", 0);
        }
    }

    public static boolean p(File file) {
        PosixFilePermission[] posixFilePermissionArr = {PosixFilePermission.OWNER_READ, PosixFilePermission.OWNER_WRITE, PosixFilePermission.OWNER_EXECUTE, PosixFilePermission.GROUP_READ, PosixFilePermission.GROUP_WRITE, PosixFilePermission.GROUP_EXECUTE};
        if (file.exists()) {
            return l(file.getAbsolutePath(), posixFilePermissionArr);
        }
        l.c("CommonUtil", "install record file " + file.getName() + " not exist");
        return false;
    }

    public static String p0(Context context) {
        String strX = h.x();
        if (SystemProperties.getInt("oplus.ota.debug.root", 0) == 1 && strX.contains("PDTTest")) {
            l.c("CommonUtil", "debug for root test!");
            strX = strX.replace("PDTTest", "");
        }
        if (TextUtils.isEmpty(strX)) {
            l.c("CommonUtil", "oh, the ota version is error!");
            return "";
        }
        String[] strArrSplit = strX.split("_");
        if (hd.b.f9639q) {
            int i9 = Settings.Global.getInt(context.getContentResolver(), "persist.sys.ota.checkmode", 0);
            dc.a.m(i9, "getOtaCheckMode checkMode: ", "CommonUtil");
            if (i9 == 1) {
                String str = strArrSplit[0];
                if (!str.contains("DEV")) {
                    strArrSplit[0] = str.concat("DEV");
                }
                strArrSplit[2] = "0001";
            } else if (i9 == 2) {
                String str2 = strArrSplit[0];
                if (str2.contains("DEV")) {
                    strArrSplit[0] = str2.replace("DEV", "");
                }
                strArrSplit[2] = "0001";
            }
        }
        return strArrSplit[0] + "_" + strArrSplit[1] + "_" + strArrSplit[2] + "_" + strArrSplit[3];
    }

    public static boolean p1(Context context) {
        if (context == null) {
            return false;
        }
        return q1(ic.f.f9938f.i("realOsVersion"), k0());
    }

    public static void p2(Context context, boolean z10) {
        l.c("CommonUtil", "setOtaDetectedStatus = " + z10);
        Settings.Secure.putInt(context.getContentResolver(), "com.oplus.ota.detected_status", z10 ? 1 : 0);
        if (z10) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            dc.a.p("setOtaDetectedStatus ,startTime = ", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(Long.valueOf(jCurrentTimeMillis)), "CommonUtil");
            ic.f.f9938f.s("key_last_show_download_notify_time", jCurrentTimeMillis);
            Z1(context, jCurrentTimeMillis);
        }
    }

    public static void q(View view) {
        if (view != null) {
            WeakHashMap weakHashMap = t0.f1408a;
            k0.u(view, null);
        }
    }

    public static String q0(Context context) {
        String string;
        try {
            string = Settings.System.getString(context.getContentResolver(), "com.oplus.ota.last_ota_version");
        } catch (Exception e3) {
            dc.a.o(e3, new StringBuilder("can not get SETTINGS_LAST_OTA_VERSION "), "CommonUtil");
            string = "";
        }
        if (!TextUtils.isEmpty(string)) {
            return string;
        }
        String strX = h.x();
        if (strX == null) {
            return "";
        }
        String[] strArrSplit = strX.replace("_INT", "").split("_");
        int[] iArr = {4, 12, 14};
        char[] charArray = strX.toCharArray();
        if (strArrSplit.length != iArr[0] || strArrSplit[3].length() != iArr[1] || strArrSplit[2].length() != iArr[0]) {
            return strX;
        }
        charArray[strX.length() - iArr[2]] = '0';
        return String.valueOf(charArray);
    }

    public static boolean q1(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return false;
        }
        String strReplace = str.replace(" ", "");
        if (strReplace.contains(".")) {
            strReplace = strReplace.substring(0, strReplace.indexOf(46));
        }
        String strReplace2 = str2.replace(" ", "");
        if (strReplace2.contains(".")) {
            strReplace2 = strReplace2.substring(0, strReplace2.indexOf(46));
        }
        return !strReplace.equalsIgnoreCase(strReplace2);
    }

    public static void q2() {
        l.c("CommonUtil", "setOtaDisplayVersion");
        try {
            SystemProperties.set("persist.sys.oplus.ota_ver_display", com.oplus.ota.shelf.g.b(a(), SystemProperties.get("persist.sys.oplus.sota_ver_curr", "")));
        } catch (Exception e3) {
            l.e("CommonUtil", "set prop failed: " + e3.getMessage(), e3);
        }
    }

    public static void r() {
        ic.i.f9941f.m("taste_record_reported_event_ids");
    }

    public static String r0(String str) {
        if (TextUtils.isEmpty(str)) {
            l.c("CommonUtil", "Empty version string");
            return "";
        }
        int length = str.length();
        int iIndexOf = str.indexOf(86);
        int i9 = (iIndexOf == -1 || iIndexOf >= str.length() + (-1)) ? 0 : iIndexOf + 1;
        int iIndexOf2 = str.indexOf(95, i9);
        if (iIndexOf2 > i9) {
            length = iIndexOf2;
        }
        if (i9 < 0 || i9 >= str.length()) {
            l.d("CommonUtil", "Invalid startIndex: " + i9 + " for version: " + str);
            return "";
        }
        if (length < i9 || length > str.length()) {
            l.d("CommonUtil", "Invalid endIndex: " + length + " for version: " + str);
            return "";
        }
        String strTrim = str.substring(i9, length).trim();
        l.c("CommonUtil", "getParseDisplayOsVersion: " + str + " -> " + strTrim);
        return strTrim;
    }

    public static int r1(String str, String str2) {
        String[] strArr = new String[3];
        strArr[0] = "0";
        strArr[1] = "0";
        strArr[2] = "0";
        String[] strArr2 = new String[3];
        strArr2[0] = "0";
        strArr2[1] = "0";
        strArr2[2] = "0";
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return -1;
        }
        String strReplace = str.replace(" ", "");
        String[] strArrSplit = strReplace.split("\\.");
        String strReplace2 = str2.replace(" ", "");
        String[] strArrSplit2 = strReplace2.split("\\.");
        if (strReplace.equalsIgnoreCase(strReplace2)) {
            return 1;
        }
        for (int i9 = 0; i9 < strArrSplit.length; i9++) {
            strArr[i9] = strArrSplit[i9];
        }
        for (int i10 = 0; i10 < strArrSplit2.length; i10++) {
            strArr2[i10] = strArrSplit2[i10];
        }
        if (!strArr[0].equals(strArr2[0])) {
            return 4;
        }
        if (strArr[1].equals(strArr2[1])) {
            return !strArr[2].equals(strArr2[2]) ? 2 : 1;
        }
        return 3;
    }

    public static void r2(int i9, Context context) {
        l.c("CommonUtil", "setOtaDownloadedStatus = " + i9);
        try {
            Settings.System.putInt(context.getContentResolver(), "com.oplus.ota.downloaded_status", i9);
        } catch (Exception e3) {
            dc.a.o(e3, new StringBuilder("can not get SETTINGS_OTA_DOWNLOADED_STATUS "), "CommonUtil");
        }
        if (i9 == 1) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            dc.a.p("setOtaDownloadedStatus ,startTime = ", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(Long.valueOf(jCurrentTimeMillis)), "CommonUtil");
            ic.f.f9938f.s("key_last_show_install_dialog_time", jCurrentTimeMillis);
            Z1(context, jCurrentTimeMillis);
        }
    }

    public static boolean s(float f3) {
        return f3 > 99.9f;
    }

    public static String s0(Context context) {
        String strB0;
        if (context == null || (strB0 = b0(context)) == null) {
            return "%";
        }
        if (strB0.contains("-")) {
            if (strB0.split("-")[0].equals("ar")) {
                return "٪";
            }
        } else if (strB0.equals("ar")) {
            return "٪";
        }
        return "%";
    }

    public static boolean s1() {
        ComponentName topActivityComponentName;
        try {
            topActivityComponentName = new OplusActivityManager().getTopActivityComponentName();
        } catch (Exception e3) {
            e3.printStackTrace();
            topActivityComponentName = null;
        }
        String packageName = topActivityComponentName != null ? topActivityComponentName.getPackageName() : "";
        return "com.oplus.ota".equals(packageName != null ? packageName : "");
    }

    public static void s2(String str, String str2) {
        l.c("CommonUtil", "setRecruitVersionType recruitType = " + str2);
        if (str2.isEmpty() || str.isEmpty()) {
            l.c("CommonUtil", "setRecruitVersionType param is null, so do nothing");
            return;
        }
        try {
            int i9 = Integer.parseInt(str2);
            if (i9 <= 0 || i9 >= 20) {
                l.i("CommonUtil", "recruitType is illegal!!!");
            } else {
                h.P(str + ":" + str2);
            }
        } catch (RuntimeException e3) {
            l.d("CommonUtil", "setRecruitVersionType RuntimeException error = " + e3);
        }
    }

    public static JSONArray t(JSONArray jSONArray, JSONArray jSONArray2) {
        if (jSONArray == null) {
            return jSONArray2;
        }
        if (jSONArray2 != null && jSONArray2.length() != 0) {
            for (int i9 = 0; i9 < jSONArray2.length(); i9++) {
                jSONArray.put(jSONArray2.optJSONObject(i9));
            }
        }
        return jSONArray;
    }

    public static String t0() {
        String strE = h.E();
        if (strE == null || strE.length() == 0) {
            strE = "V1.0.0";
        }
        return strE.replace("\n", " ");
    }

    public static boolean t1(Context context) {
        if (context == null) {
            return false;
        }
        Intent intent = new Intent();
        intent.setPackage(context.getString("oneplus-exp".equals(h.c()) ? R.string.app_phone_manager_exp_oneplus : R.string.app_phone_manager));
        intent.setAction("oplus.intent.action.CLEAR_MAIN_ACTIVITY");
        return context.getPackageManager().resolveActivity(intent, 0) != null;
    }

    public static void t2(Context context) {
        String str;
        if (context == null) {
            return;
        }
        int iI0 = i0();
        if (iI0 == 17) {
            str = "coloros_17_domestic";
        } else {
            str = iI0 == 16 ? "coloros_16_1_domestic" : "ota_settings";
        }
        int i9 = "realme".equalsIgnoreCase(Build.BRAND) ? 100 : 1500;
        String string = context.getResources().getString(R.string.card_title_coloros_latest);
        String string2 = context.getResources().getString(R.string.app_name);
        try {
            u0.a aVar = new u0.a();
            aVar.f13215a = "20210430";
            aVar.d = string;
            aVar.f13217e = "card_title_coloros_latest";
            aVar.f13216b = string2;
            aVar.c = "app_name";
            aVar.f13218f = i9;
            aVar.f13219g = "com.oplus.ota";
            aVar.f13221i = "com.oplus.ota.MAIN";
            aVar.f13220h = "com.oplus.ota";
            aVar.f13222j = str;
            u0.b.a(context, aVar);
            l.c("CommonUtil", "setSettingCard success");
        } catch (Exception e3) {
            l.c("CommonUtil", "sendMessage Exception " + e3.toString());
        }
    }

    public static String u(String str, String str2, boolean z10) {
        String strM;
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        Matcher matcher = c.matcher(str);
        if (matcher.find()) {
            strM = matcher.group();
        } else {
            l.d("CommonUtil", "getShowVersion is not match " + str);
            strM = m(t0());
        }
        String strB = com.oplus.ota.shelf.g.b(strM, str2);
        return z10 ? strB : b(strB);
    }

    public static Intent u0(Context context, Intent intent) {
        List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(intent, 0);
        if (listQueryIntentServices == null || listQueryIntentServices.size() != 1) {
            l.i("CommonUtil", "getExplicitIntent, resolveInfo == null or more than one service have same intent action, return null");
            return null;
        }
        ServiceInfo serviceInfo = listQueryIntentServices.get(0).serviceInfo;
        ComponentName componentName = new ComponentName(serviceInfo.packageName, serviceInfo.name);
        Intent intent2 = new Intent(intent);
        intent2.setComponent(componentName);
        return intent2;
    }

    public static boolean u1(Activity activity, String str) {
        if (!TextUtils.isEmpty(str) && activity != null) {
            PackageManager packageManager = activity.getPackageManager();
            try {
                packageManager.getPackageInfo(str, 0);
                ApplicationInfo applicationInfo = packageManager.getApplicationInfo(str, 0);
                if (applicationInfo.enabled) {
                    return true;
                }
                l.d("CommonUtil", "App enabled: " + applicationInfo.enabled);
                return false;
            } catch (PackageManager.NameNotFoundException e3) {
                l.e("CommonUtil", "App not installed: ".concat(str), e3);
            }
        }
        return false;
    }

    public static void u2(Context context, boolean z10) {
        if (context == null) {
            return;
        }
        String strI = ic.f.f9938f.i("new_version_type");
        if (strI.isEmpty()) {
            L2(context);
            strI = ic.f.f9938f.i("new_version_type");
        }
        if (z10) {
            strI = dc.a.e(strI, " | ", Y(context, ic.b.f9933g.n()));
        }
        dc.a.p("versionInfo： ", strI, "CommonUtil");
        try {
            Settings.System.putString(context.getContentResolver(), "oplus_custom_ota_version_info", strI);
        } catch (Exception e3) {
            dc.a.o(e3, new StringBuilder("can not get oplus_custom_ota_version_info"), "CommonUtil");
        }
    }

    public static boolean v(Context context, String str) {
        boolean z10;
        boolean z11;
        boolean z12 = true;
        if (i1(str) || j1(str)) {
            if (c0() && j1(str)) {
                dc.a.p("confirmToInstallOrDownloadImmediately :true type :", str, "CommonUtil");
                return true;
            }
            if (context != null) {
                if (Settings.canDrawOverlays(context)) {
                    z10 = new ic.h(context, 0).e(0, "key_disable_compability_dialog") == 0;
                    if (z10) {
                        ArrayList arrayListT = w.t();
                        List list = gc.d.f9219a;
                        int iIndexOf = list.indexOf("packageName");
                        int iIndexOf2 = list.indexOf(Fields.VERSION_CODE);
                        Iterator it = arrayListT.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                z11 = false;
                                break;
                            }
                            try {
                                String[] strArrSplit = ((String) it.next()).split("%compabilitySharedprefSeparator%");
                                if (strArrSplit.length == gc.d.f9219a.size()) {
                                    gc.g gVarS = w.s(context, strArrSplit[iIndexOf]);
                                    if (gVarS != null && strArrSplit[iIndexOf2].equals(gVarS.f9222a)) {
                                        z11 = true;
                                        break;
                                    }
                                } else {
                                    l.i("CompatibilityUtil", "compability_result_sharedpref_order size error");
                                }
                            } catch (Exception e3) {
                                l.i("CompatibilityUtil", "hasCompabilityList error" + e3.getMessage());
                            }
                        }
                        boolean zQ0 = Q0(context);
                        boolean z13 = hd.b.f9646y;
                        l.c("CommonUtil", "needShowCompatibilityDialog-->hasCompabilityList:" + z11 + "  isBigVersionUpdate:" + zQ0 + "  isFeatureSupport:" + z13);
                        if (z11 && zQ0 && z13) {
                            z10 = true;
                        }
                    } else {
                        dc.a.q("needShowCompatibilityDialog isAllowedByRus:", "CommonUtil", z10);
                    }
                } else {
                    l.c("CommonUtil", "There are no overlays right to showCompatibilityDialog, so return false");
                }
                z10 = false;
            } else {
                z10 = false;
            }
            if (z10) {
                l.c("CommonUtil", "show compatibility dialog!");
                q qVarL = q.l();
                qVarL.f9684a = str;
                ed.a.I(context, "39", "compatibility_button");
                new p(qVarL, context, str).execute(new Void[0]);
            } else if (L1(context)) {
                dd.a.a0(context, str);
            }
            z12 = false;
        }
        l.c("CommonUtil", "confirmToInstallOrDownloadImmediately :" + z12 + " type :" + str);
        return z12;
    }

    public static String v0(String str) {
        if (!TextUtils.isEmpty(str)) {
            return w0(str.getBytes());
        }
        l.c("CommonUtil", "sha256 content is empty ,return null");
        return null;
    }

    public static boolean v1(Context context, String str, String str2) {
        if (!TextUtils.isEmpty(str) && context != null) {
            PackageManager packageManager = context.getPackageManager();
            try {
                PackageInfo packageInfo = packageManager.getPackageInfo(str, 0);
                if (packageInfo == null) {
                    l.d("CommonUtil", "App not installed:packageInfo == null");
                    return false;
                }
                if (!C2(context, str)) {
                    return false;
                }
                ApplicationInfo applicationInfo = packageManager.getApplicationInfo(str, 0);
                if (applicationInfo.enabled) {
                    return I1(packageInfo, str2);
                }
                l.d("CommonUtil", "App enabled: " + applicationInfo.enabled);
                return false;
            } catch (PackageManager.NameNotFoundException e3) {
                l.e("CommonUtil", "App not installed: " + str, e3);
            }
        }
        return false;
    }

    public static void v2(Context context) {
        if (h.x().equals(SystemProperties.get("persist.sys.feedback.alphaVersion", "unknow")) || V0()) {
            Settings.System.putInt(context.getContentResolver(), "oplus_customize_cta_user_experience", 1);
            f2(context);
        }
    }

    public static long w(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        try {
            return new SimpleDateFormat("yyyyMMddHHmmss").parse(str).getTime();
        } catch (ParseException e3) {
            l.c("CommonUtil", "fail to convert str to time, exception:" + e3.getMessage());
            return 0L;
        }
    }

    public static String w0(byte[] bArr) {
        try {
            byte[] bArrDigest = MessageDigest.getInstance("SHA256").digest(bArr);
            StringBuilder sb2 = new StringBuilder();
            for (byte b4 : bArrDigest) {
                String upperCase = Integer.toHexString(b4 & 255).toUpperCase(Locale.US);
                if (upperCase.length() == 1) {
                    sb2.append("0");
                }
                sb2.append(upperCase);
            }
            return sb2.toString();
        } catch (Exception e3) {
            e3.printStackTrace();
            return null;
        }
    }

    public static boolean w1(Context context) {
        if (context == null) {
            return false;
        }
        boolean z10 = context.getResources().getConfiguration().getLayoutDirection() == 1;
        dc.a.q("isRTL: ", "CommonUtil", z10);
        return z10;
    }

    public static void w2(Context context, int i9, String str, int i10) {
        if (!hg.c.F()) {
            l.c("CommonUtil", "The conditions for triggering Upgrade Card are not met.");
            return;
        }
        StringBuilder sbT = androidx.view.e.t("setUpgradeCardData cardID = ", i10, " ,cardType = ", i9, " ,cardTag = ");
        sbT.append(str);
        l.c("CommonUtil", sbT.toString());
        if (i9 == 0) {
            c2(i10, context);
        } else if (1 == i9) {
            try {
                OperationManualHelper.INSTANCE.sendTag(context, str);
            } catch (Exception e3) {
                l.d("CommonUtil", "sendUpgradeCardEvent Exception: " + e3);
            }
        }
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put("card_id", String.valueOf(i10));
        arrayMap.put("card_type", String.valueOf(i9));
        dc.a.d(arrayMap, new StringBuilder("report sendUpgradeCardInfoFeedback: "), "DcsUtil", "2002").onCommon(context, "ota_report", "upgrade_card_msg", arrayMap);
    }

    public static boolean x(File file, File file2) {
        if (!file.exists()) {
            l.d("CommonUtil", "sourceFile path is not exists.");
            return false;
        }
        if (!file.isDirectory()) {
            try {
                FileInputStream fileInputStream = new FileInputStream(file);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                    try {
                        FileChannel channel = fileInputStream.getChannel();
                        try {
                            FileChannel channel2 = fileOutputStream.getChannel();
                            try {
                                channel2.transferFrom(channel, 0L, channel.size());
                                channel2.close();
                                channel.close();
                                fileOutputStream.close();
                                fileInputStream.close();
                            } catch (Throwable th) {
                                if (channel2 != null) {
                                    try {
                                        channel2.close();
                                    } catch (Throwable th2) {
                                        th.addSuppressed(th2);
                                    }
                                }
                                throw th;
                            }
                        } catch (Throwable th3) {
                            if (channel != null) {
                                try {
                                    channel.close();
                                } catch (Throwable th4) {
                                    th3.addSuppressed(th4);
                                }
                            }
                            throw th3;
                        }
                    } catch (Throwable th5) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th6) {
                            th5.addSuppressed(th6);
                        }
                        throw th5;
                    }
                } catch (Throwable th7) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable th8) {
                        th7.addSuppressed(th8);
                    }
                    throw th7;
                }
            } catch (IOException e3) {
                l.d("CommonUtil", "copyFolder IOException" + e3);
                return false;
            }
        } else {
            if (!file2.exists() && !file2.mkdirs()) {
                l.d("CommonUtil", "copyFolder mkdirs failed!");
                return false;
            }
            String[] list = file.list();
            if (list == null) {
                return false;
            }
            for (String str : list) {
                x(new File(file, str), new File(file2, str));
            }
        }
        return true;
    }

    public static JSONArray x0(JSONArray jSONArray) {
        l.c("CommonUtil", "getSha256ForJsonArray");
        JSONArray jSONArray2 = new JSONArray();
        if (jSONArray == null) {
            return jSONArray2;
        }
        if (!h.I()) {
            return jSONArray;
        }
        for (int i9 = 0; i9 < jSONArray.length(); i9++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i9);
            try {
                jSONObjectOptJSONObject.put("moduleName", v0(jSONObjectOptJSONObject.optString("moduleName")));
                jSONArray2.put(jSONObjectOptJSONObject);
            } catch (JSONException e3) {
                e3.printStackTrace();
            }
        }
        return jSONArray2;
    }

    public static boolean x1() {
        long jG = ic.g.f9939f.g("recruit_promote_recruitendtime", 0L);
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sbK = dc.a.k("curTime = ", jCurrentTimeMillis, " recruitEndTime = ");
        sbK.append(jG);
        l.c("CommonUtil", sbK.toString());
        return jCurrentTimeMillis <= jG;
    }

    public static void x2(View view, View view2, float f3) {
        com.coui.appcompat.anim.ability.i iVar = new com.coui.appcompat.anim.ability.i(view2, f3, 2);
        if (view.isAttachedToWindow()) {
            iVar.run();
        } else {
            view.addOnAttachStateChangeListener(new w1.c(iVar, 2));
        }
    }

    public static Message y(Handler handler, int i9, String str) {
        Bundle bundle = new Bundle();
        bundle.putString("query_update_mode", str);
        Message messageObtainMessage = handler.obtainMessage(i9);
        messageObtainMessage.setData(bundle);
        return messageObtainMessage;
    }

    public static String y0(String str) {
        if (TextUtils.isEmpty(str)) {
            l.c("CommonUtil", "version is empty ,return null");
            return null;
        }
        try {
            byte[] bArrDigest = MessageDigest.getInstance("SHA256").digest(str.getBytes());
            StringBuilder sb2 = new StringBuilder();
            for (byte b4 : bArrDigest) {
                String lowerCase = Integer.toHexString(b4 & 255).toLowerCase(Locale.US);
                if (lowerCase.length() == 1) {
                    sb2.append("0");
                }
                sb2.append(lowerCase);
            }
            return sb2.toString();
        } catch (Exception e3) {
            dc.a.o(e3, new StringBuilder("Exception: "), "CommonUtil");
            return null;
        }
    }

    public static boolean y1(Context context) {
        return !TextUtils.isEmpty(Settings.Global.getString(context.getContentResolver(), "recordOtaRecruitAid"));
    }

    public static boolean y2(Context context) {
        return e9.a.C(context) == ScreenUtil$ScreenType.SMALL;
    }

    public static void z(Context context, boolean z10) {
        l.g("CommonUtil", "deleteAllData...");
        jc.d.d(context).a();
        String str = hd.e.f9659a;
        l.i("FileManager", "deleteOTAFile!");
        hd.e.c(hd.e.g());
        l.i("FileManager", "deleteOTAFile!");
        hd.e.c(hd.e.k());
        hd.e.c(hd.e.l(context));
        hd.e.d();
        A(context, z10);
    }

    public static String z0() {
        return androidx.view.e.D("Android ", hd.b.f9639q ? SystemProperties.get("ro.product.androidver", "") : Build.VERSION.RELEASE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.io.BufferedReader] */
    public static boolean z1() throws Throwable {
        BufferedReader bufferedReader;
        File file = new File(f11863a);
        ?? Exists = file.exists();
        String line = null;
        line = null;
        line = null;
        line = null;
        line = null;
        line = null;
        line = null;
        ?? r6 = 0;
        line = null;
        try {
            try {
                if (Exists != 0) {
                    try {
                        bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), UCHeaderHelperV2.UTF_8));
                        try {
                            line = bufferedReader.readLine();
                            bufferedReader.close();
                            Exists = bufferedReader;
                        } catch (FileNotFoundException e3) {
                            e = e3;
                            l.c("CommonUtil", e.getMessage());
                            Exists = bufferedReader;
                            if (bufferedReader != null) {
                                bufferedReader.close();
                                Exists = bufferedReader;
                            }
                        } catch (UnsupportedEncodingException e10) {
                            e = e10;
                            l.c("CommonUtil", e.getMessage());
                            Exists = bufferedReader;
                            if (bufferedReader != null) {
                                bufferedReader.close();
                                Exists = bufferedReader;
                            }
                        } catch (Exception e11) {
                            e = e11;
                            l.c("CommonUtil", e.getMessage());
                            Exists = bufferedReader;
                            if (bufferedReader != null) {
                                bufferedReader.close();
                                Exists = bufferedReader;
                            }
                        }
                    } catch (FileNotFoundException e12) {
                        e = e12;
                        bufferedReader = null;
                    } catch (UnsupportedEncodingException e13) {
                        e = e13;
                        bufferedReader = null;
                    } catch (Exception e14) {
                        e = e14;
                        bufferedReader = null;
                    } catch (Throwable th) {
                        th = th;
                        if (r6 != 0) {
                            try {
                                r6.close();
                            } catch (IOException e15) {
                                l.c("CommonUtil", e15.getMessage());
                            }
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                r6 = Exists;
            }
        } catch (IOException e16) {
            l.c("CommonUtil", e16.getMessage());
        }
        if (line != null) {
            return line.trim().equals("-1");
        }
        return false;
    }

    public static void z2(Context context) {
        l.d("CommonUtil", "showUpgradeInviteNotification");
        hd.g gVarJ = hd.g.j(context);
        if (dd.a.K((Context) gVarJ.f9668h)) {
            l.c("NotificationHelper", "notifyInstallForUpgradeInvite false, big version upgrade and not has enough space");
        } else if (C1((Context) gVarJ.f9668h)) {
            Intent intentK = K((Context) gVarJ.f9668h, new Intent("oplus.intent.action.ota_upgradeinvite"));
            if (intentK == null) {
                l.c("NotificationHelper", "buildNotifyInstallForUpgradeInvite entry ui is not exist!!");
            } else {
                Intent intent = new Intent(intentK);
                intent.setFlags(268435456);
                intent.setPackage("com.oplus.ota");
                intent.putExtra("button_click", "enter_upgrade_invite_from_notification");
                int iE = ic.f.f9938f.e(0, "upgrade_invite_count");
                String strH0 = H0(iE, com.heytap.mcssdk.mode.Message.TITLE);
                String strH1 = H0(iE, "content");
                if (TextUtils.isEmpty(strH0) || TextUtils.isEmpty(strH1)) {
                    l.c("NotificationHelper", "notifyInstallForUpgradeInvite false, title or content is empty");
                } else {
                    Notification.Builder builderH = gVarJ.h((Context) gVarJ.f9668h);
                    builderH.setContentTitle(strH0).setContentText(strH1).setPriority(1).setContentIntent(PendingIntent.getActivity((Context) gVarJ.f9668h, 1, intent, 335544320));
                    ic.f.f9938f.r(iE + 1, "upgrade_invite_count");
                    Notification notificationBuild = builderH.build();
                    notificationBuild.flags |= 16;
                    ((NotificationManager) gVarJ.f9669i).notify(20020401, notificationBuild);
                }
            }
        }
        String strC = h.C();
        if (TextUtils.isEmpty(strC) || "CN".equals(strC)) {
            return;
        }
        if (!Q0(context)) {
            l.d("CommonUtil", "It is not android version cross update, no need to sendBroadcast");
            return;
        }
        String strI = ic.f.f9938f.i("realAndroidVersion");
        if (TextUtils.isEmpty(strI)) {
            return;
        }
        Matcher matcher = Pattern.compile("\\d+").matcher(strI);
        if (!matcher.find()) {
            l.d("CommonUtil", "targetAndroidVersionValue matcher error, no need to sendBroadcast. matcher: " + matcher);
            return;
        }
        String strGroup = matcher.group();
        if (TextUtils.isEmpty(strGroup)) {
            return;
        }
        try {
            int i9 = Integer.parseInt(strGroup);
            l.d("CommonUtil", "sendBroadcastToGoogleUpgradeInvite, targetAndroidVersion" + i9);
            Intent intent2 = new Intent("com.google.android.gms.growth.upgradeparty.upgradeinvite.ACTION_SYSTEM_UPDATE");
            intent2.setPackage("com.google.android.gms");
            intent2.putExtra("com.google.android.gms.growth.upgradeparty.upgradeinvite.EXTRA_PENDING_ANDROID_OS_VERSION_NUMBER", i9);
            context.sendBroadcast(intent2, "android.permission.RECOVERY");
        } catch (NumberFormatException e3) {
            l.d("CommonUtil", "targetAndroidVersionValue parse error" + e3.toString());
        }
    }
}
