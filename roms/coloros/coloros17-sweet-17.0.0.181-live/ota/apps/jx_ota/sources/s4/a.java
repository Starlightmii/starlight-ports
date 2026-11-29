package s4;

import android.R;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.os.Trace;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.z;
import androidx.preference.c0;
import com.coui.appcompat.imageview.COUIRoundImageView;
import com.coui.appcompat.poplist.RoundFrameLayout;
import com.coui.appcompat.poplist.c1;
import com.heytap.usercenter.accountsdk.utils.StatusCodeUtil;
import com.oplus.animation.OplusAsyncAnimatorUtils;
import com.oplus.drs.core.model.OTrackEvent;
import com.oplus.drs.core.model.TrackType;
import com.oplus.drs.core.reconciliation.ValidationReason;
import com.oplus.os.OplusBuild;
import com.oplus.view.OplusView;
import com.platform.account.net.app.AppConfig;
import com.platform.account.net.app.AppEnv;
import com.platform.account.net.netrequest.converter.CloudGsonConverterFactory;
import com.platform.account.net.netrequest.interceptor.CloudLoggingInterceptor$Level;
import com.platform.account.net.netrequest.service.CloudInnerService;
import com.platform.usercenter.network.header.UCHeaderHelperV2;
import com.platform.usercenter.tools.device.OpenIDHelper;
import com.support.preference.R$dimen;
import com.support.preference.R$id;
import fa.j;
import fa.k;
import gh.f;
import gh.h;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.ProtocolException;
import java.net.URLEncoder;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.collections.EmptySet;
import kotlin.collections.x;
import kotlin.text.v;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import org.json.JSONArray;
import org.json.JSONObject;
import re.c;
import retrofit2.m0;
import tg.e;
import u4.d;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Context f12968a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Boolean f12969b;
    public static String c;
    public static boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile j f12970e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static long f12971f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static Method f12972g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static ac.a f12973h;

    public static com.oplus.ota.enterprise.download.b A(int i9) {
        HashMap mapA0;
        if (!d.f13269e) {
            Log.e("IDHelper", StatusCodeUtil.ERROR_CODE_NO_ACCOUNT_LOGIN);
            return new com.oplus.ota.enterprise.download.b("", "", "", "", "");
        }
        if (d.f13271g) {
            if (!d.f13270f) {
                Log.e("IDHelper", StatusCodeUtil.ERROR_CODE_ACCOUNT_LOGIN_FAIL);
            } else if (Looper.myLooper() == Looper.getMainLooper()) {
                Log.e("IDHelper", StatusCodeUtil.ERROR_CODE_OTHER);
            } else {
                ThreadPoolExecutor threadPoolExecutor = gh.a.f9339a;
                int i10 = (i9 > f.f9353a || i9 <= 0) ? 10001 : 10000;
                if (i10 != 10000) {
                    throw new RuntimeException(i10 + "");
                }
                mapA0 = xd.a.f13615a.l(d.f13272h, gh.a.e(i9));
            }
            return new com.oplus.ota.enterprise.download.b("", "", "", "", "");
        }
        mapA0 = o9.e.a0(i9);
        String str = mapA0.get(OpenIDHelper.GUID) == null ? "" : (String) mapA0.get(OpenIDHelper.GUID);
        String str2 = mapA0.get(OpenIDHelper.OUID) == null ? "" : (String) mapA0.get(OpenIDHelper.OUID);
        "TRUE".equalsIgnoreCase(mapA0.get("OUID_STATUS") == null ? "FALSE" : (String) mapA0.get("OUID_STATUS"));
        return new com.oplus.ota.enterprise.download.b(str, str2, mapA0.get(OpenIDHelper.DUID) != null ? (String) mapA0.get(OpenIDHelper.DUID) : "", mapA0.get(OpenIDHelper.APID) == null ? "" : (String) mapA0.get(OpenIDHelper.APID), mapA0.get(OpenIDHelper.AUID) == null ? "" : (String) mapA0.get(OpenIDHelper.AUID));
    }

    public static void C(String str, int i9, String str2) {
        if (1 == i9) {
            Log.i("OTAApplication", str + ": " + str2);
            return;
        }
        if (d && 2 == i9) {
            Log.i("OTAApplication", str + ": " + str2);
        }
    }

    public static void D(Context context) {
        boolean z10;
        boolean z11;
        if (context != null && context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        d.f13272h = context;
        ThreadPoolExecutor threadPoolExecutor = gh.a.f9339a;
        PackageManager packageManager = context.getPackageManager();
        if (packageManager.hasSystemFeature("android.hardware.type.watch")) {
            gh.a.f9340b = "watch";
        } else if (packageManager.hasSystemFeature("android.software.leanback")) {
            gh.a.f9340b = "tv";
        }
        gh.e eVar = xd.b.f13616a;
        Context context2 = d.f13272h;
        eVar.f9349h = context2;
        try {
            PackageInfo packageInfo = context2.getPackageManager().getPackageInfo("com.oplus.stdid", 8);
            z10 = packageInfo != null && packageInfo.versionCode >= 1;
        } catch (PackageManager.NameNotFoundException e3) {
            N("1078", e3);
        } catch (Exception e10) {
            N("1079", e10);
        }
        d.f13270f = z10;
        if (z10) {
            d.f13271g = true;
        } else {
            d.f13271g = false;
            o9.e.f12028g = d.f13272h;
            gh.e eVar2 = gh.d.f9343a;
            eVar2.f9349h = o9.e.f12028g;
            try {
                PackageInfo packageInfo2 = eVar2.f9349h.getPackageManager().getPackageInfo(gh.a.d("Y29tLmhleXRhcC5vcGVuaWQ="), 8);
                z11 = packageInfo2 != null && packageInfo2.versionCode >= 1;
                if (z11 && gh.e.e(packageInfo2.providers)) {
                    eVar2.f9350i = true;
                }
            } catch (PackageManager.NameNotFoundException e11) {
                N("1068", e11);
                z11 = false;
            } catch (Exception e12) {
                N("1069", e12);
                z11 = false;
            }
            o9.e.f12027f = z11;
            if (z11) {
                gh.b.f9341a.f377b = "OP_APP";
            } else {
                gh.e eVar3 = h.f9356a;
                eVar3.f9349h = o9.e.f12028g;
                try {
                    eVar3.f9349h.getPackageManager().getPackageInfo(gh.a.d("Y29tLmNvbG9yb3MubWNz"), 0);
                } catch (PackageManager.NameNotFoundException e13) {
                    N("1072", e13);
                } catch (Exception e14) {
                    N("1073", e14);
                }
                gh.b.f9341a.f377b = "MCS_APP";
            }
            o9.e.f12026e = true;
        }
        d.f13269e = true;
    }

    public static boolean E() {
        try {
            if (f12972g == null) {
                return Trace.isEnabled();
            }
        } catch (NoClassDefFoundError | NoSuchMethodError unused) {
        }
        try {
            if (f12972g == null) {
                f12971f = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                f12972g = Trace.class.getMethod("isTagEnabled", Long.TYPE);
            }
            return ((Boolean) f12972g.invoke(null, Long.valueOf(f12971f))).booleanValue();
        } catch (Exception e3) {
            if (!(e3 instanceof InvocationTargetException)) {
                Log.v("Trace", "Unable to call isTagEnabled via reflection", e3);
                return false;
            }
            Throwable cause = e3.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            throw new RuntimeException(cause);
        }
    }

    public static boolean F() {
        if (!d.f13269e) {
            Log.e("IDHelper", StatusCodeUtil.ERROR_CODE_NO_ACCOUNT_LOGIN);
        } else {
            if (d.f13271g) {
                return d.f13270f;
            }
            if (!o9.e.f12026e) {
                Log.e("IDHelper", StatusCodeUtil.ERROR_CODE_NO_ACCOUNT_LOGIN);
            }
            if (o9.e.f12027f) {
                return true;
            }
        }
        return false;
    }

    public static MappedByteBuffer G(Context context, Uri uri) {
        try {
            ParcelFileDescriptor parcelFileDescriptorA = u.h.a(context.getContentResolver(), uri, "r", null);
            if (parcelFileDescriptorA == null) {
                if (parcelFileDescriptorA != null) {
                    parcelFileDescriptorA.close();
                }
                return null;
            }
            try {
                FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorA.getFileDescriptor());
                try {
                    FileChannel channel = fileInputStream.getChannel();
                    MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                    fileInputStream.close();
                    parcelFileDescriptorA.close();
                    return map;
                } catch (Throwable th) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                try {
                    parcelFileDescriptorA.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
                throw th3;
            }
        } catch (IOException unused) {
            return null;
        }
    }

    public static boolean H(String str) {
        return (str == null || str.isEmpty()) ? false : true;
    }

    public static void I(View view) {
        try {
            new OplusView(view).damageInParent();
        } catch (Throwable unused) {
            view.postInvalidateOnAnimation();
        }
    }

    public static c2.e L(String statusLine) throws ProtocolException {
        Protocol protocol;
        int i9;
        String strSubstring;
        kotlin.jvm.internal.j.g(statusLine, "statusLine");
        if (v.U(statusLine, "HTTP/1.", false)) {
            i9 = 9;
            if (statusLine.length() < 9 || statusLine.charAt(8) != ' ') {
                throw new ProtocolException("Unexpected status line: ".concat(statusLine));
            }
            int iCharAt = statusLine.charAt(7) - '0';
            if (iCharAt == 0) {
                protocol = Protocol.HTTP_1_0;
            } else {
                if (iCharAt != 1) {
                    throw new ProtocolException("Unexpected status line: ".concat(statusLine));
                }
                protocol = Protocol.HTTP_1_1;
            }
        } else {
            if (!v.U(statusLine, "ICY ", false)) {
                throw new ProtocolException("Unexpected status line: ".concat(statusLine));
            }
            protocol = Protocol.HTTP_1_0;
            i9 = 4;
        }
        int i10 = i9 + 3;
        if (statusLine.length() < i10) {
            throw new ProtocolException("Unexpected status line: ".concat(statusLine));
        }
        try {
            String strSubstring2 = statusLine.substring(i9, i10);
            kotlin.jvm.internal.j.f(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
            int i11 = Integer.parseInt(strSubstring2);
            if (statusLine.length() <= i10) {
                strSubstring = "";
            } else {
                if (statusLine.charAt(i10) != ' ') {
                    throw new ProtocolException("Unexpected status line: ".concat(statusLine));
                }
                strSubstring = statusLine.substring(i9 + 4);
                kotlin.jvm.internal.j.f(strSubstring, "this as java.lang.String).substring(startIndex)");
            }
            return new c2.e(protocol, i11, strSubstring);
        } catch (NumberFormatException unused) {
            throw new ProtocolException("Unexpected status line: ".concat(statusLine));
        }
    }

    public static ArrayList M(String str, byte[] bArr) {
        OTrackEvent oTrackEventFromJson;
        ArrayList arrayList = new ArrayList();
        try {
            try {
                JSONArray jSONArray = new JSONArray(new String(bArr, StandardCharsets.UTF_8));
                int length = jSONArray.length();
                for (int i9 = 0; i9 < length; i9++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i9);
                    if (jSONObjectOptJSONObject != null && (oTrackEventFromJson = OTrackEvent.fromJson(jSONObjectOptJSONObject.toString())) != null) {
                        String str2 = oTrackEventFromJson.pkgName;
                        if (str2 == null || str2.isEmpty()) {
                            oTrackEventFromJson.pkgName = str;
                        }
                        arrayList.add(oTrackEventFromJson);
                    }
                }
                return arrayList;
            } catch (Throwable th) {
                throw new RuntimeException("body not a JSON array", th);
            }
        } catch (Throwable th2) {
            throw new RuntimeException("decode body failed", th2);
        }
    }

    public static void N(String str, Exception exc) {
        StringBuilder sbU = androidx.view.e.u(str, ":");
        sbU.append(exc.getMessage() != null ? exc.getMessage() : exc.getLocalizedMessage());
        Log.e("IDHelper", sbU.toString());
    }

    public static String O(String str) {
        return (str == null || str.isEmpty()) ? "unknown" : str.replace(':', '_').replace('\n', ' ');
    }

    public static void P(c0 c0Var, Context context, int i9, boolean z10, int i10, boolean z11) {
        View viewC = c0Var.c(R.id.icon);
        if (viewC == null || !(viewC instanceof COUIRoundImageView)) {
            return;
        }
        if (z11) {
            COUIRoundImageView cOUIRoundImageView = (COUIRoundImageView) viewC;
            cOUIRoundImageView.setHasBorder(z10);
            cOUIRoundImageView.setBorderRectRadius(0);
            cOUIRoundImageView.setType(i10);
            return;
        }
        COUIRoundImageView cOUIRoundImageView2 = (COUIRoundImageView) viewC;
        Drawable drawable = cOUIRoundImageView2.getDrawable();
        if (drawable != null && i9 == 14) {
            i9 = drawable.getIntrinsicHeight() / 6;
            Resources resources = context.getResources();
            int i11 = R$dimen.coui_preference_icon_min_radius;
            if (i9 < resources.getDimensionPixelOffset(i11)) {
                i9 = context.getResources().getDimensionPixelOffset(i11);
            } else {
                Resources resources2 = context.getResources();
                int i12 = R$dimen.coui_preference_icon_max_radius;
                if (i9 > resources2.getDimensionPixelOffset(i12)) {
                    i9 = context.getResources().getDimensionPixelOffset(i12);
                }
            }
        }
        cOUIRoundImageView2.setHasBorder(z10);
        cOUIRoundImageView2.setBorderRectRadius(i9);
        cOUIRoundImageView2.setType(i10);
    }

    public static Set R(Object obj) {
        Set setSingleton = Collections.singleton(obj);
        kotlin.jvm.internal.j.f(setSingleton, "singleton(...)");
        return setSingleton;
    }

    public static Set S(Object... objArr) {
        int length = objArr.length;
        if (length == 0) {
            return EmptySet.INSTANCE;
        }
        if (length == 1) {
            return R(objArr[0]);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(x.o0(objArr.length));
        for (Object obj : objArr) {
            linkedHashSet.add(obj);
        }
        return linkedHashSet;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void T(final View view, final float f3, final float f10, boolean z10) {
        if (view == 0) {
            return;
        }
        if (W(view, z10)) {
            OplusAsyncAnimatorUtils.setScaleX(view, f3);
            OplusAsyncAnimatorUtils.setScaleY(view, f10);
            I(view);
        } else {
            view.setScaleX(f3);
            view.setScaleY(f10);
        }
        if (view.isAttachedToWindow()) {
            final i1.a aVar = view instanceof i1.a ? (i1.a) view : null;
            if (aVar == null) {
                return;
            }
            Runnable runnable = new Runnable() { // from class: i1.b
                @Override // java.lang.Runnable
                public final void run() {
                    View view2 = view;
                    kotlin.jvm.internal.j.g(view2, "$view");
                    a syncTarget = aVar;
                    kotlin.jvm.internal.j.g(syncTarget, "$syncTarget");
                    if (view2.isAttachedToWindow()) {
                        ((RoundFrameLayout) syncTarget).c(f3, f10, true);
                    }
                }
            };
            Handler handler = view.getHandler();
            if (handler != null) {
                handler.post(runnable);
            } else {
                runnable.run();
            }
        }
    }

    public static void U(Context context, c0 c0Var) {
        TextView textView = (TextView) c0Var.c(R.id.summary);
        if (textView != null) {
            textView.setHighlightColor(context.getResources().getColor(R.color.transparent));
            textView.setMovementMethod(LinkMovementMethod.getInstance());
            textView.setOnTouchListener(new c1(textView, 4));
        }
    }

    public static final void V(View view, float f3, float f10, boolean z10) {
        if (view == null) {
            return;
        }
        if (!W(view, z10)) {
            view.setTranslationX(f3);
            view.setTranslationY(f10);
        } else {
            OplusAsyncAnimatorUtils.setTranslationX(view, f3);
            OplusAsyncAnimatorUtils.setTranslationY(view, f10);
            I(view);
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x003f  */
    public static boolean W(View view, boolean z10) {
        int i9;
        if (z10) {
            int i10 = d.d;
            boolean z11 = false;
            if (i10 == -1) {
                try {
                    i10 = OplusBuild.VERSION.SDK_VERSION;
                } catch (Throwable th) {
                    String message = th.getMessage();
                    if (message != null) {
                        Log.e("COUIAnimationVersionUtil", "getOSVersionCode error: ".concat(message));
                    }
                    i10 = 0;
                }
                d.d = i10;
            }
            if (i10 > 37) {
                z11 = true;
            } else if (i10 == 37) {
                try {
                    i9 = OplusBuild.VERSION.SDK_SUB_VERSION;
                } catch (Throwable th2) {
                    String message2 = th2.getMessage();
                    if (message2 != null) {
                        Log.e("COUIAnimationVersionUtil", "getSDKSubVersion error: ".concat(message2));
                    }
                    i9 = 0;
                }
                if (i9 >= 15) {
                    z11 = true;
                }
            }
            if (z11 && view.isAttachedToWindow()) {
                return true;
            }
        }
        return false;
    }

    public static void X(ArrayList arrayList) {
        TrackType trackType;
        if (arrayList.isEmpty() || t8.a.a()) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            OTrackEvent oTrackEvent = (OTrackEvent) it.next();
            if (oTrackEvent != null && (trackType = oTrackEvent.source_sdk) != null) {
                if (trackType == TrackType.OBUS) {
                    t8.a.f(oTrackEvent.app_id);
                    return;
                } else if (trackType == TrackType.DCS) {
                    t8.a.e(null, oTrackEvent.app_id);
                    if (t8.a.a()) {
                        return;
                    }
                } else {
                    continue;
                }
            }
        }
    }

    public static void Y(Parcel parcel, int i9, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        int iI0 = i0(i9, parcel);
        parcel.writeBundle(bundle);
        j0(parcel, iI0);
    }

    public static void Z(Parcel parcel, int i9, byte[] bArr, boolean z10) {
        if (bArr == null) {
            if (z10) {
                h0(parcel, i9, 0);
            }
        } else {
            int iI0 = i0(i9, parcel);
            parcel.writeByteArray(bArr);
            j0(parcel, iI0);
        }
    }

    public static void a0(Parcel parcel, int i9, IBinder iBinder) {
        if (iBinder == null) {
            return;
        }
        int iI0 = i0(i9, parcel);
        parcel.writeStrongBinder(iBinder);
        j0(parcel, iI0);
    }

    public static void b0(Parcel parcel, int i9, Long l4) {
        if (l4 == null) {
            return;
        }
        h0(parcel, i9, 8);
        parcel.writeLong(l4.longValue());
    }

    public static HashMap c(Context context) {
        HashMap map = new HashMap();
        try {
            JSONObject jSONObject = new JSONObject(context.getSharedPreferences("net_request", 0).getString("last_location_info", ""));
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("latitude", jSONObject.optString("latitude"));
            jSONObject2.put("longitude", jSONObject.optString("longitude"));
            map.put(UCHeaderHelperV2.HeaderXLocation.X_LOCATION, URLEncoder.encode(jSONObject2.toString(), UCHeaderHelperV2.UTF_8));
        } catch (Exception e3) {
            ne.a.a("UCHeaderHelperV2", e3.toString());
        }
        return map;
    }

    public static void c0(Parcel parcel, int i9, Parcelable parcelable, int i10, boolean z10) {
        if (parcelable == null) {
            if (z10) {
                h0(parcel, i9, 0);
            }
        } else {
            int iI0 = i0(i9, parcel);
            parcelable.writeToParcel(parcel, i10);
            j0(parcel, iI0);
        }
    }

    public static void d(int i9, String str, int i10, String str2) {
        c.h(str, str2.concat(" cannot be null."));
        int length = str.length();
        c.g("Length of " + str2 + " should be in the range [" + i9 + "-" + i10 + "]", length <= i10 && length >= i9);
    }

    public static void d0(Parcel parcel, int i9, String str, boolean z10) {
        if (str == null) {
            if (z10) {
                h0(parcel, i9, 0);
            }
        } else {
            int iI0 = i0(i9, parcel);
            parcel.writeString(str);
            j0(parcel, iI0);
        }
    }

    public static void e(c0 c0Var, CharSequence charSequence, int i9) {
        TextView textView = (TextView) c0Var.c(R$id.assignment);
        if (textView != null) {
            if (TextUtils.isEmpty(charSequence)) {
                textView.setVisibility(8);
                return;
            }
            textView.setText(charSequence);
            textView.setVisibility(0);
            if (i9 != 0) {
                textView.setTextColor(i9);
            }
        }
    }

    public static void e0(Parcel parcel, int i9, ArrayList arrayList) {
        if (arrayList == null) {
            return;
        }
        int iI0 = i0(i9, parcel);
        parcel.writeStringList(arrayList);
        j0(parcel, iI0);
    }

    public static void f(c0 c0Var, Drawable drawable, CharSequence charSequence, CharSequence charSequence2, int i9) {
        ImageView imageView = (ImageView) c0Var.c(R$id.coui_preference_widget_jump);
        if (imageView != null) {
            if (drawable != null) {
                imageView.setImageDrawable(drawable);
                imageView.setVisibility(0);
            } else {
                imageView.setVisibility(8);
            }
        }
        View viewC = c0Var.c(R.id.icon);
        View viewC2 = c0Var.c(R$id.img_layout);
        if (viewC2 != null) {
            if (viewC != null) {
                viewC2.setVisibility(viewC.getVisibility());
            } else {
                viewC2.setVisibility(8);
            }
        }
        TextView textView = (TextView) c0Var.c(R$id.coui_statusText1);
        if (textView != null) {
            if (TextUtils.isEmpty(charSequence)) {
                textView.setVisibility(8);
            } else {
                textView.setText(charSequence);
                textView.setVisibility(0);
            }
        }
        e(c0Var, charSequence2, i9);
    }

    public static void f0(Parcel parcel, int i9, Parcelable[] parcelableArr, int i10) {
        if (parcelableArr == null) {
            return;
        }
        int iI0 = i0(i9, parcel);
        parcel.writeInt(parcelableArr.length);
        for (Parcelable parcelable : parcelableArr) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                int iDataPosition = parcel.dataPosition();
                parcel.writeInt(1);
                int iDataPosition2 = parcel.dataPosition();
                parcelable.writeToParcel(parcel, i10);
                int iDataPosition3 = parcel.dataPosition();
                parcel.setDataPosition(iDataPosition);
                parcel.writeInt(iDataPosition3 - iDataPosition2);
                parcel.setDataPosition(iDataPosition3);
            }
        }
        j0(parcel, iI0);
    }

    public static boolean g(int i9, int i10) {
        int i11;
        if (t() > i9) {
            return true;
        }
        if (t() == i9) {
            try {
                i11 = OplusBuild.VERSION.SDK_SUB_VERSION;
            } catch (Throwable unused) {
                i11 = 0;
            }
            if (i11 >= i10) {
                return true;
            }
        }
        return false;
    }

    public static void g0(Parcel parcel, int i9, List list, boolean z10) {
        if (list == null) {
            if (z10) {
                h0(parcel, i9, 0);
                return;
            }
            return;
        }
        int iI0 = i0(i9, parcel);
        int size = list.size();
        parcel.writeInt(size);
        for (int i10 = 0; i10 < size; i10++) {
            Parcelable parcelable = (Parcelable) list.get(i10);
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                int iDataPosition = parcel.dataPosition();
                parcel.writeInt(1);
                int iDataPosition2 = parcel.dataPosition();
                parcelable.writeToParcel(parcel, 0);
                int iDataPosition3 = parcel.dataPosition();
                parcel.setDataPosition(iDataPosition);
                parcel.writeInt(iDataPosition3 - iDataPosition2);
                parcel.setDataPosition(iDataPosition3);
            }
        }
        j0(parcel, iI0);
    }

    public static void h(String str, String str2) {
        if (d) {
            Log.d("OTAApplication", str + ": " + str2);
        }
    }

    public static void h0(Parcel parcel, int i9, int i10) {
        parcel.writeInt(i9 | (i10 << 16));
    }

    public static void i(String str, String str2, byte[] bArr) {
        if (bArr.length == 0) {
            return;
        }
        String strH = k9.a.h();
        if (strH != null) {
            StringBuilder sbV = androidx.view.e.v("dispatchTrack: system BUSY, reason=", strH, ", bodyLen=");
            sbV.append(bArr.length);
            sbV.append(", pkg=");
            sbV.append(str2);
            v8.d.k("ProviderTrackDispatcher", sbV.toString());
            try {
                c.X(new String(bArr, StandardCharsets.UTF_8), strH);
            } catch (Throwable unused) {
            }
            throw new IllegalStateException("DRS:BUSY:" + O(strH));
        }
        ArrayList arrayListM = M(str2, bArr);
        if (arrayListM.isEmpty()) {
            v8.d.k("ProviderTrackDispatcher", "dispatchTrack: parsed empty events, bodyLen=" + bArr.length + ", pkg=" + str2 + ", reqId=" + str);
            throw new RuntimeException("dispatchTrack: parsed empty events, bodyLen=" + bArr.length);
        }
        v8.d.e("ProviderTrackDispatcher", "dispatchTrack: parsed=" + arrayListM.size() + ", bodyLen=" + bArr.length + ", pkg=" + str2 + ", reqId=" + str);
        X(arrayListM);
        aa.c cVarB = aa.a.b(arrayListM, str, false, null);
        String str3 = cVarB.f184a;
        int i9 = cVarB.f185b;
        if (i9 == 1) {
            StringBuilder sbV2 = androidx.view.e.v("dispatchTrack: preprocess BUSY, reason=", str3, ", events=");
            sbV2.append(arrayListM.size());
            sbV2.append(", reqId=");
            sbV2.append(str);
            v8.d.k("ProviderTrackDispatcher", sbV2.toString());
            throw new IllegalStateException("DRS:BUSY:" + O(str3));
        }
        if (i9 != 2) {
            v8.d.e("ProviderTrackDispatcher", "dispatchTrack: preprocess ok, events=" + arrayListM.size() + ", reqId=" + str);
            return;
        }
        StringBuilder sbV3 = androidx.view.e.v("dispatchTrack: preprocess QUOTA, reason=", str3, ", events=");
        sbV3.append(arrayListM.size());
        sbV3.append(", reqId=");
        sbV3.append(str);
        v8.d.k("ProviderTrackDispatcher", sbV3.toString());
        throw new IllegalStateException("DRS:QUOTA:" + O(str3));
    }

    public static int i0(int i9, Parcel parcel) {
        parcel.writeInt(i9 | (-65536));
        parcel.writeInt(0);
        return parcel.dataPosition();
    }

    public static void j(String str, String str2, byte[] bArr) {
        String str3;
        ea.b bVar;
        ea.a aVarB;
        String str4;
        if (bArr.length == 0) {
            return;
        }
        String strH = k9.a.h();
        if (strH != null) {
            StringBuilder sbV = androidx.view.e.v("dispatchTrackRt: system BUSY, reason=", strH, ", bodyLen=");
            sbV.append(bArr.length);
            sbV.append(", pkg=");
            sbV.append(str2);
            v8.d.k("ProviderTrackDispatcher", sbV.toString());
            try {
                c.X(new String(bArr, StandardCharsets.UTF_8), strH);
            } catch (Throwable unused) {
            }
            throw new IllegalStateException("DRS:BUSY:" + O(strH));
        }
        ArrayList<OTrackEvent> arrayListM = M(str2, bArr);
        if (arrayListM.isEmpty()) {
            v8.d.k("ProviderTrackDispatcher", "dispatchTrackRt: parsed empty events, bodyLen=" + bArr.length + ", pkg=" + str2 + ", reqId=" + str);
            throw new RuntimeException("dispatchTrackRt: parsed empty events, bodyLen=" + bArr.length);
        }
        v8.d.e("ProviderTrackDispatcher", "dispatchTrackRt: parsed=" + arrayListM.size() + ", bodyLen=" + bArr.length + ", pkg=" + str2 + ", reqId=" + str);
        X(arrayListM);
        if (arrayListM.isEmpty()) {
            str3 = null;
            break;
        }
        HashMap map = new HashMap();
        for (OTrackEvent oTrackEvent : arrayListM) {
            if (oTrackEvent != null && (str4 = oTrackEvent.app_id) != null && !str4.isEmpty()) {
                Integer num = (Integer) map.get(oTrackEvent.app_id);
                map.put(oTrackEvent.app_id, Integer.valueOf(num != null ? 1 + num.intValue() : 1));
            }
        }
        Iterator it = map.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                str3 = null;
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            String str5 = (String) entry.getKey();
            int iIntValue = ((Integer) entry.getValue()).intValue();
            str3 = (TextUtils.isEmpty(str5) || iIntValue <= 0 || (bVar = x8.b.f13588h) == null || (aVarB = bVar.b(iIntValue, str5)) == null || aVarB.c()) ? null : "quota_app_exceeded";
            if (str3 != null) {
                v8.d.k("ProviderTrackDispatcher", "dispatchTrackRt quota rejected, appId=" + ((String) entry.getKey()) + ", size=" + entry.getValue() + ", reason=" + str3);
                break;
            }
        }
        if (str3 != null) {
            try {
                c.W(str3, arrayListM);
            } catch (Throwable th) {
                try {
                    v8.d.d(5, "ReconciliationRecorderExt", "recordBackpressureBlockedSafe error", th);
                } catch (Throwable unused2) {
                }
            }
            StringBuilder sbV2 = androidx.view.e.v("dispatchTrackRt: QUOTA, reason=", str3, ", events=");
            sbV2.append(arrayListM.size());
            sbV2.append(", reqId=");
            sbV2.append(str);
            v8.d.k("ProviderTrackDispatcher", sbV2.toString());
            throw new IllegalStateException("DRS:QUOTA:" + O(str3));
        }
        ArrayList arrayList = new ArrayList(arrayListM.size());
        int i9 = 0;
        for (OTrackEvent oTrackEvent2 : arrayListM) {
            if (oTrackEvent2 != null && H(oTrackEvent2.app_id) && H(oTrackEvent2.app_key) && H(oTrackEvent2.app_secret) && H(oTrackEvent2.event_group) && H(oTrackEvent2.event_id) && H(oTrackEvent2.pkgName)) {
                arrayList.add(oTrackEvent2);
            } else {
                i9++;
            }
        }
        if (i9 > 0) {
            OTrackEvent oTrackEvent3 = (OTrackEvent) arrayListM.get(0);
            try {
                a8.d dVar = new a8.d();
                dVar.e(i9, ValidationReason.MISSING_REQUIRED_FIELD.getCode(), oTrackEvent3 != null ? oTrackEvent3.event_time : System.currentTimeMillis(), oTrackEvent3 != null ? oTrackEvent3.app_id : null);
                dVar.n();
            } catch (Throwable unused3) {
            }
            v8.d.k("ProviderTrackDispatcher", "dispatchTrackRt: drop invalid count=" + i9 + ", reqId=" + str);
        }
        if (arrayList.isEmpty()) {
            v8.d.k("ProviderTrackDispatcher", "dispatchTrackRt: all invalid, return ok to SDK, reqId=" + str);
            return;
        }
        com.oplus.drs.core.rt.b bVar2 = com.oplus.drs.core.rt.b.c;
        if (bVar2 == null) {
            v8.d.k("ProviderTrackDispatcher", "dispatchTrackRt: RtIngestWorker not ready, return null to caller");
            throw new RuntimeException("rt_worker_not_ready");
        }
        bVar2.a(arrayList);
        v8.d.e("ProviderTrackDispatcher", "dispatchTrackRt: enqueued to RT pipeline, count=" + arrayList.size() + ", reqId=" + str);
    }

    public static void j0(Parcel parcel, int i9) {
        int iDataPosition = parcel.dataPosition();
        parcel.setDataPosition(i9 - 4);
        parcel.writeInt(iDataPosition - i9);
        parcel.setDataPosition(iDataPosition);
    }

    public static void k(String str, String str2) {
        Log.e("OTAApplication", str + ": " + str2);
    }

    public static void l(ProtocolException protocolException) {
        if (d) {
            protocolException.printStackTrace();
        }
    }

    public static j8.c m(Context context, String str, String str2, String str3) {
        StringBuilder sbU = androidx.view.e.u(str, "track_sqlite");
        if (str3 != null && !str3.isEmpty()) {
            sbU.append("_");
            sbU.append(str3);
        }
        sbU.append("_");
        sbU.append(str2);
        return new j8.c(new sc.c(new com.oplus.nearx.track.internal.db.c(context.getApplicationContext(), sbU.toString(), null, 5, 1)));
    }

    public static a n(int i9, double[] dArr, double[][] dArr2) {
        int i10 = dArr.length == 1 ? 2 : i9;
        double d10 = 0.0d;
        if (i10 != 0) {
            if (i10 == 2) {
                double d11 = dArr[0];
                double[] dArr3 = dArr2[0];
                l.c cVar = new l.c();
                cVar.f11287i = d11;
                cVar.f11288j = dArr3;
                return cVar;
            }
            l.b bVar = new l.b();
            int length = dArr2[0].length;
            bVar.f11285j = dArr;
            bVar.f11286p = dArr2;
            if (length > 2) {
                double d12 = 0.0d;
                int i11 = 0;
                while (i11 < dArr.length) {
                    double d13 = dArr2[i11][0];
                    if (i11 > 0) {
                        Math.hypot(d13 - d10, d13 - d12);
                    }
                    i11++;
                    d12 = d13;
                    d10 = d12;
                }
            }
            return bVar;
        }
        l.f fVar = new l.f();
        int length2 = dArr.length;
        int length3 = dArr2[0].length;
        int i12 = length2 - 1;
        Class cls = Double.TYPE;
        double[][] dArr4 = (double[][]) Array.newInstance((Class<?>) cls, i12, length3);
        double[][] dArr5 = (double[][]) Array.newInstance((Class<?>) cls, length2, length3);
        for (int i13 = 0; i13 < length3; i13++) {
            int i14 = 0;
            while (i14 < i12) {
                int i15 = i14 + 1;
                double d14 = dArr[i15] - dArr[i14];
                double[] dArr6 = dArr4[i14];
                double d15 = (dArr2[i15][i13] - dArr2[i14][i13]) / d14;
                dArr6[i13] = d15;
                if (i14 == 0) {
                    dArr5[i14][i13] = d15;
                } else {
                    dArr5[i14][i13] = (dArr4[i14 - 1][i13] + d15) * 0.5d;
                }
                i14 = i15;
            }
            dArr5[i12][i13] = dArr4[length2 - 2][i13];
        }
        for (int i16 = 0; i16 < i12; i16++) {
            for (int i17 = 0; i17 < length3; i17++) {
                double d16 = dArr4[i16][i17];
                if (d16 == 0.0d) {
                    dArr5[i16][i17] = 0.0d;
                    dArr5[i16 + 1][i17] = 0.0d;
                } else {
                    double d17 = dArr5[i16][i17] / d16;
                    int i18 = i16 + 1;
                    double d18 = dArr5[i18][i17] / d16;
                    double dHypot = Math.hypot(d17, d18);
                    if (dHypot > 9.0d) {
                        double d19 = 3.0d / dHypot;
                        double[] dArr7 = dArr5[i16];
                        double[] dArr8 = dArr4[i16];
                        dArr7[i17] = d17 * d19 * dArr8[i17];
                        dArr5[i18][i17] = d19 * d18 * dArr8[i17];
                    }
                }
            }
        }
        fVar.f11294i = dArr;
        fVar.f11295j = dArr2;
        fVar.f11296p = dArr5;
        return fVar;
    }

    public static String o() {
        HashMap mapA0;
        if (!d.f13269e) {
            Log.e("IDHelper", StatusCodeUtil.ERROR_CODE_NO_ACCOUNT_LOGIN);
            return "";
        }
        if (!d.f13271g) {
            mapA0 = o9.e.a0(4);
        } else {
            if (!d.f13270f) {
                Log.e("IDHelper", StatusCodeUtil.ERROR_CODE_ACCOUNT_LOGIN_FAIL);
                return "";
            }
            if (Looper.myLooper() == Looper.getMainLooper()) {
                Log.e("IDHelper", StatusCodeUtil.ERROR_CODE_OTHER);
                return "";
            }
            ThreadPoolExecutor threadPoolExecutor = gh.a.f9339a;
            int i9 = 4 <= f.f9353a ? 10000 : 10001;
            if (i9 != 10000) {
                throw new RuntimeException(i9 + "");
            }
            mapA0 = xd.a.f13615a.l(d.f13272h, gh.a.e(4));
        }
        return mapA0.get(OpenIDHelper.DUID) == null ? "" : (String) mapA0.get(OpenIDHelper.DUID);
    }

    public static fa.f p() {
        return f12970e == null ? k.f8912a : f12970e;
    }

    public static String q() {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[1];
        return ".(" + stackTraceElement.getFileName() + ":" + stackTraceElement.getLineNumber() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.String] */
    public static String r(int i9, Context context) {
        if (i9 == -1) {
            return "UNKNOWN";
        }
        try {
            i9 = context.getResources().getResourceEntryName(i9);
            return i9;
        } catch (Exception unused) {
            return androidx.view.e.f(i9, "?");
        }
    }

    public static String s(View view) {
        try {
            return view.getContext().getResources().getResourceEntryName(view.getId());
        } catch (Exception unused) {
            return "UNKNOWN";
        }
    }

    public static int t() {
        boolean z10;
        String strValueOf;
        try {
            Class.forName("com.oplus.os.OplusBuild");
            z10 = true;
        } catch (Exception unused) {
            z10 = false;
        }
        char[] cArr = c3.a.f2730b;
        if (z10) {
            strValueOf = "com.oplus.os.OplusBuild";
        } else {
            c3.a.a().getClass();
            char[] cArr2 = new char[23];
            for (int i9 = 0; i9 < 23; i9++) {
                cArr2[i9] = cArr[c3.a.d[i9]];
            }
            strValueOf = String.valueOf(cArr2);
        }
        c = strValueOf;
        try {
            Class.forName("com.oplus.os.OplusBuild");
        } catch (Exception unused2) {
            c3.a.a().getClass();
            char[] cArr3 = new char[17];
            for (int i10 = 0; i10 < 17; i10++) {
                cArr3[i10] = cArr[c3.a.f2731e[i10]];
            }
            String.valueOf(cArr3);
        }
        try {
            Class.forName(c);
            return OplusBuild.VERSION.SDK_VERSION;
        } catch (Throwable th) {
            Log.e("COUIVersionUtil", "getOSVersionCode failed. error = " + th.getMessage());
            return 0;
        }
    }

    public static Object z(String str) {
        if (te.a.f13202b == null) {
            synchronized (te.a.class) {
                try {
                    if (te.a.f13202b == null) {
                        te.a.f13202b = new te.a(0);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        te.a.f13202b.getClass();
        ArrayList arrayList = new ArrayList();
        AppConfig appConfig = ke.a.f10836b;
        me.a bizHeaderManager = appConfig != null ? appConfig.getBizHeaderManager() : null;
        if (bizHeaderManager == null) {
            bizHeaderManager = new te.a(25);
        }
        se.d dVar = new se.d(ke.a.f10835a, bizHeaderManager, 0);
        se.b bVar = new se.b(0);
        se.b bVar2 = new se.b(1);
        se.c cVar = new se.c(new z(12));
        AppConfig appConfig2 = ke.a.f10836b;
        if (appConfig2 == null || appConfig2.getAppEnv() == AppEnv.RELEASE) {
            CloudLoggingInterceptor$Level cloudLoggingInterceptor$Level = CloudLoggingInterceptor$Level.BASIC;
            if (cloudLoggingInterceptor$Level == null) {
                throw new NullPointerException("level == null. Use Level.NONE instead.");
            }
            cVar.f13081b = cloudLoggingInterceptor$Level;
        } else {
            CloudLoggingInterceptor$Level cloudLoggingInterceptor$Level2 = CloudLoggingInterceptor$Level.BODY;
            if (cloudLoggingInterceptor$Level2 == null) {
                throw new NullPointerException("level == null. Use Level.NONE instead.");
            }
            cVar.f13081b = cloudLoggingInterceptor$Level2;
        }
        arrayList.add(dVar);
        arrayList.add(bVar);
        arrayList.add(bVar2);
        arrayList.add(cVar);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll(arrayList);
        AppConfig appConfig3 = ke.a.f10836b;
        if (appConfig3 != null) {
            appConfig3.getOkHttpClientConfig();
        }
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        long j2 = 30;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        builder.connectTimeout(j2, timeUnit);
        builder.readTimeout(j2, timeUnit);
        builder.writeTimeout(j2, timeUnit);
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            builder.addInterceptor((okhttp3.z) it.next());
        }
        OkHttpClient okHttpClientBuild = builder.build();
        m0 m0Var = new m0();
        m0Var.b(str);
        Objects.requireNonNull(okHttpClientBuild, "client == null");
        m0Var.f12883b = okHttpClientBuild;
        AppConfig appConfig4 = ke.a.f10836b;
        if (appConfig4 != null) {
            appConfig4.getRetrofitConfig();
        }
        m0Var.a(CloudGsonConverterFactory.create());
        return m0Var.c().b(CloudInnerService.class);
    }

    public abstract double[] B();

    public abstract View J(int i9);

    public abstract boolean K();

    public abstract double u(double d10);

    public abstract void v(double d10, double[] dArr);

    public abstract void w(double d10, float[] fArr);

    public abstract double x(double d10);

    public abstract void y(double d10, double[] dArr);
}
