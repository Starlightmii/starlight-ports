package a;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import b9.e;
import c2.f;
import com.google.android.material.internal.ViewUtils;
import com.google.common.math.c;
import com.oplus.drs.core.provider.DrsTrackProvider;
import com.oplus.otaui.enterprise.ui.EnterpriseBaseActivity;
import com.oplus.otaui.enterprise.ui.EnterpriseEntryActivity;
import com.oppo.obus.common.configmetadata.core.entity.common.MinCommonConfig;
import com.platform.account.net.netrequest.bean.DynamicHostRequest;
import com.platform.account.net.netrequest.bean.DynamicHostResponse;
import com.platform.account.net.netrequest.service.CloudInnerService;
import com.platform.account.net.netrequest.uc.CoreResponse;
import i6.g;
import i6.h;
import i6.k;
import java.io.IOException;
import java.math.RoundingMode;
import java.nio.file.DirectoryStream;
import java.nio.file.FileSystemLoopException;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.SecureDirectoryStream;
import java.nio.file.attribute.BasicFileAttributeView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.stream.Stream;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.io.path.CopyActionResult;
import kotlin.io.path.IllegalFileNameException;
import kotlin.io.path.OnErrorResult;
import kotlin.io.path.i;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.n;
import kotlin.text.o;
import kotlin.text.v;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.internal.p;
import kotlinx.coroutines.q;
import org.json.JSONException;
import org.json.JSONObject;
import retrofit2.k0;
import v8.d;
import x8.b;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f3a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f4b = 0;
    public static String c = null;
    public static String d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static String f5e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static String f6f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static int f7g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static String f8h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static String f9i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static String f10j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static String f11k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static String f12l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static String f13m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static volatile String f14n = "";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static boolean f15o;

    /* JADX WARN: Code duplicated, block: B:16:0x0042 A[Catch: Exception -> 0x001b, TRY_ENTER, TryCatch #1 {Exception -> 0x001b, blocks: (B:8:0x0011, B:11:0x001d, B:12:0x0023, B:16:0x0042, B:19:0x004a, B:21:0x0053, B:22:0x0057), top: B:42:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:17:0x0047  */
    /* JADX WARN: Code duplicated, block: B:19:0x004a A[Catch: Exception -> 0x001b, TRY_LEAVE, TryCatch #1 {Exception -> 0x001b, blocks: (B:8:0x0011, B:11:0x001d, B:12:0x0023, B:16:0x0042, B:19:0x004a, B:21:0x0053, B:22:0x0057), top: B:42:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:21:0x0053 A[Catch: Exception -> 0x001b, NoSuchFileException -> 0x005e, TRY_ENTER, TryCatch #0 {NoSuchFileException -> 0x005e, blocks: (B:21:0x0053, B:22:0x0057), top: B:40:0x0048 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x0057 A[Catch: Exception -> 0x001b, NoSuchFileException -> 0x005e, TRY_LEAVE, TryCatch #0 {NoSuchFileException -> 0x005e, blocks: (B:21:0x0053, B:22:0x0057), top: B:40:0x0048 }] */
    public static final void A(SecureDirectoryStream secureDirectoryStream, Path path, Path path2, f fVar) {
        Boolean boolValueOf;
        boolean zBooleanValue;
        int i9;
        Path path3 = (Path) fVar.d;
        Path pathResolve = path3 != null ? path3.resolve(path) : null;
        fVar.d = pathResolve;
        if (path2 != null) {
            try {
                j.d(pathResolve);
                i(pathResolve);
                j(pathResolve, path2);
                try {
                    boolValueOf = Boolean.valueOf(((BasicFileAttributeView) secureDirectoryStream.getFileAttributeView(path, BasicFileAttributeView.class, (LinkOption[]) Arrays.copyOf(new LinkOption[]{LinkOption.NOFOLLOW_LINKS}, 1))).readAttributes().isDirectory());
                } catch (NoSuchFileException unused) {
                    boolValueOf = null;
                }
                if (boolValueOf != null) {
                    zBooleanValue = boolValueOf.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                try {
                    if (zBooleanValue) {
                        i9 = fVar.f2716b;
                        s(secureDirectoryStream, path, fVar);
                        if (i9 == fVar.f2716b) {
                            secureDirectoryStream.deleteDirectory(path);
                        }
                    } else {
                        secureDirectoryStream.deleteFile(path);
                    }
                } catch (NoSuchFileException unused2) {
                }
            } catch (Exception e3) {
                fVar.b(e3);
            }
        } else {
            boolValueOf = Boolean.valueOf(((BasicFileAttributeView) secureDirectoryStream.getFileAttributeView(path, BasicFileAttributeView.class, (LinkOption[]) Arrays.copyOf(new LinkOption[]{LinkOption.NOFOLLOW_LINKS}, 1))).readAttributes().isDirectory());
            if (boolValueOf != null) {
                zBooleanValue = boolValueOf.booleanValue();
            } else {
                zBooleanValue = false;
            }
            if (zBooleanValue) {
                i9 = fVar.f2716b;
                s(secureDirectoryStream, path, fVar);
                if (i9 == fVar.f2716b) {
                    secureDirectoryStream.deleteDirectory(path);
                }
            } else {
                secureDirectoryStream.deleteFile(path);
            }
        }
        Path path4 = (Path) fVar.d;
        if (!path.equals(path4 != null ? path4.getFileName() : null)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        Path path5 = (Path) fVar.d;
        fVar.d = path5 != null ? path5.getParent() : null;
    }

    public static Bundle B(String str, Bundle bundle) {
        e eVar;
        MinCommonConfig minCommonConfig;
        if (TextUtils.isEmpty(str) && bundle != null) {
            str = bundle.getString("packageName");
        }
        boolean z10 = false;
        try {
            if (!TextUtils.isEmpty(str) && (eVar = b.c) != null && (minCommonConfig = eVar.f2627g) != null && minCommonConfig.getGrayPkgs() != null) {
                List<String> grayPkgs = b.c.f2627g.getGrayPkgs();
                if (grayPkgs.contains(str) || grayPkgs.contains("ALL")) {
                    z10 = true;
                }
            }
        } catch (Throwable th) {
            d.d(5, "MetaConfigProviderDelegate", "handleGetSwitchConfig failed, pkg=" + str, th);
        }
        Bundle bundle2 = new Bundle();
        bundle2.putString(DrsTrackProvider.BUNDLE_KEY_RESPONSE, String.valueOf(z10));
        return bundle2;
    }

    public static void C(String str, String str2) {
        if (f15o) {
            Log.i("OplusTrack-".concat(str), str2);
        }
    }

    public static final void D(Path path, Path path2, f fVar) {
        DirectoryStream<Path> directoryStreamNewDirectoryStream;
        if (path2 != null) {
            try {
                i(path);
                j(path, path2);
            } catch (Exception e3) {
                fVar.b(e3);
                return;
            }
        }
        if (!Files.isDirectory(path, (LinkOption[]) Arrays.copyOf(new LinkOption[]{LinkOption.NOFOLLOW_LINKS}, 1))) {
            Files.deleteIfExists(path);
            return;
        }
        int i9 = fVar.f2716b;
        try {
            try {
                directoryStreamNewDirectoryStream = Files.newDirectoryStream(path);
            } catch (Exception e10) {
                fVar.b(e10);
            }
        } catch (NoSuchFileException unused) {
            directoryStreamNewDirectoryStream = null;
        }
        if (directoryStreamNewDirectoryStream != null) {
            try {
                for (Path path3 : directoryStreamNewDirectoryStream) {
                    j.d(path3);
                    D(path3, path, fVar);
                }
                kotlin.io.b.a(directoryStreamNewDirectoryStream, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    kotlin.io.b.a(directoryStreamNewDirectoryStream, th);
                    throw th2;
                }
            }
        }
        if (i9 == fVar.f2716b) {
            Files.deleteIfExists(path);
        }
    }

    public static boolean E(MotionEvent motionEvent, int i9) {
        return (motionEvent.getSource() & i9) == i9;
    }

    public static int F(int i9, RoundingMode roundingMode) {
        if (i9 <= 0) {
            throw new IllegalArgumentException(androidx.view.e.h(i9, "x (", ") must be > 0"));
        }
        switch (c.f6643a[roundingMode.ordinal()]) {
            case 1:
                if (!((i9 > 0) & (((i9 + (-1)) & i9) == 0))) {
                    throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
                }
                break;
            case 2:
            case 3:
                break;
            case 4:
            case 5:
                return 32 - Integer.numberOfLeadingZeros(i9 - 1);
            case 6:
            case 7:
            case 8:
                int iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(i9);
                return (31 - iNumberOfLeadingZeros) + ((~(~(((-1257966797) >>> iNumberOfLeadingZeros) - i9))) >>> 31);
            default:
                throw new AssertionError();
        }
        return 31 - Integer.numberOfLeadingZeros(i9);
    }

    public static void G(AnimatorSet animatorSet, ArrayList arrayList) {
        int size = arrayList.size();
        long jMax = 0;
        for (int i9 = 0; i9 < size; i9++) {
            Animator animator = (Animator) arrayList.get(i9);
            jMax = Math.max(jMax, animator.getDuration() + animator.getStartDelay());
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 0);
        valueAnimatorOfInt.setDuration(jMax);
        arrayList.add(0, valueAnimatorOfInt);
        animatorSet.playTogether(arrayList);
    }

    public static void H(Context context, ExecutorService executorService, int i9) {
        ArrayMap arrayMap = new ArrayMap();
        d(false, arrayMap);
        if (i9 != -3) {
            arrayMap.put("ota_status_download_fail_reason", "reason_network_error");
        } else {
            arrayMap.put("ota_status_download_fail_reason", "reason_memory_not_enough");
        }
        dc.a.d(arrayMap, new StringBuilder("report enterprise ota status download fail : "), "EnterpriseOplusUpdateUtil", "2002").onCommon(context, "ota_enterprise_report", "ota_status_download_fail", arrayMap);
        executorService.execute(new fd.b(context, i9));
    }

    public static void I(EnterpriseBaseActivity enterpriseBaseActivity, boolean z10, String str) {
        ArrayMap arrayMap = new ArrayMap();
        d(z10, arrayMap);
        dc.a.d(arrayMap, androidx.view.e.v("report enterprise ota activity:", str, " in onResume state: "), "EnterpriseOplusUpdateUtil", "2002").onCommon(enterpriseBaseActivity, "ota_enterprise_report", str, arrayMap);
    }

    public static void J(Context context) {
        ArrayMap arrayMap = new ArrayMap();
        d(false, arrayMap);
        dc.a.d(arrayMap, new StringBuilder("report enterprise ota status download start : "), "EnterpriseOplusUpdateUtil", "2002").onCommon(context, "ota_enterprise_report", "ota_status_download_start", arrayMap);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0073  */
    public static void K(int i9, Context context) {
        ArrayMap arrayMap = new ArrayMap();
        d(false, arrayMap);
        if (i9 == 1008) {
            arrayMap.put("ota_status_install_fail_reason", "reason_file_broken");
        } else if (i9 == 1009) {
            arrayMap.put("ota_status_install_fail_reason", "reason_in_call");
        } else if (i9 == 1011) {
            arrayMap.put("ota_status_install_fail_reason", "reason_file_lost");
        } else if (i9 == 1012) {
            arrayMap.put("ota_status_install_fail_reason", "reason_file_broken");
        } else if (i9 == 1015) {
            arrayMap.put("ota_status_install_fail_reason", "reason_install_fail_recovery");
        } else if (i9 == 1017) {
            arrayMap.put("ota_status_install_fail_reason", "reason_ab_install_fail");
            arrayMap.put("ota_status_ab_install_fail_reason", String.valueOf(new ic.f(context).e(0, "ab_update_error_code")));
            arrayMap.put("ota_status_ab_install_retry_times", String.valueOf(new ic.f(context).e(0, "ab_update_retry_times")));
        } else if (i9 != 10010) {
            arrayMap.put("ota_status_install_fail_reason", "reason_file_broken");
        } else {
            arrayMap.put("ota_status_install_fail_reason", "reason_low_battery");
        }
        dc.a.d(arrayMap, new StringBuilder("report enterprise ota status install fail : "), "EnterpriseOplusUpdateUtil", "2002").onCommon(context, "ota_enterprise_report", "ota_status_install_fail", arrayMap);
    }

    public static void L(EnterpriseEntryActivity enterpriseEntryActivity) {
        ArrayMap arrayMap = new ArrayMap();
        d(true, arrayMap);
        dc.a.d(arrayMap, new StringBuilder("report enterprise ota update check: "), "EnterpriseOplusUpdateUtil", "2002").onCommon(enterpriseEntryActivity, "ota_enterprise_report", "times_click_check_update", arrayMap);
    }

    public static void M(ViewGroup viewGroup, float f3) {
        Drawable background = viewGroup.getBackground();
        if (background instanceof h) {
            ((h) background).l(f3);
        }
    }

    public static void N(View view, h hVar) {
        x5.a aVar = hVar.f9808a.f9793b;
        if (aVar == null || !aVar.f13563a) {
            return;
        }
        float parentAbsoluteElevation = ViewUtils.getParentAbsoluteElevation(view);
        g gVar = hVar.f9808a;
        if (gVar.f9801l != parentAbsoluteElevation) {
            gVar.f9801l = parentAbsoluteElevation;
            hVar.u();
        }
    }

    public static void O(ViewGroup viewGroup) {
        Drawable background = viewGroup.getBackground();
        if (background instanceof h) {
            N(viewGroup, (h) background);
        }
    }

    public static final Object P(p pVar, p pVar2, sf.c cVar) throws Throwable {
        Object qVar;
        Object objR;
        try {
            if (cVar instanceof BaseContinuationImpl) {
                n.a(2, cVar);
                qVar = cVar.invoke(pVar2, pVar);
            } else {
                qVar = v6.a.g0(cVar, pVar2, pVar);
            }
        } catch (Throwable th) {
            qVar = new q(th, false);
        }
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (qVar == coroutineSingletons || (objR = pVar.R(qVar)) == a0.f10988e) {
            return coroutineSingletons;
        }
        if (objR instanceof q) {
            throw ((q) objR).f11206a;
        }
        return a0.v(objR);
    }

    public static final String Q(Object obj) {
        if (obj == null) {
            return "unknown";
        }
        String simpleName = obj.getClass().getSimpleName();
        if (o.h0(simpleName)) {
            simpleName = "Object";
        }
        String hexString = Integer.toHexString(System.identityHashCode(obj));
        String string = obj.toString();
        if (string.length() > 80) {
            string = string.substring(0, 80);
            j.f(string, "this as java.lang.String…ing(startIndex, endIndex)");
        }
        return simpleName + "@" + hexString + ":" + string;
    }

    public static final List R(a1.b bVar) {
        if (bVar instanceof a1.a) {
            a1.a aVar = (a1.a) bVar;
            return kotlin.collections.o.s0(new Pair("curveType", "Spring"), new Pair(DrsTrackProvider.BUNDLE_KEY_RESPONSE, Float.valueOf(aVar.f36a)), new Pair("bounce", Float.valueOf(aVar.f37b)), new Pair("minimumVisibleChange", Float.valueOf(aVar.c)), new Pair("blendDurationMs", Long.valueOf(aVar.d)));
        }
        if (bVar == null) {
            return o9.e.E(new Pair("curveType", "unknown"));
        }
        throw new NoWhenBranchMatchedException();
    }

    public static String S(String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        JSONObject jSONObject = new JSONObject(str);
        JSONObject jSONObject2 = new JSONObject();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objOpt = jSONObject.opt(next);
            if (next != null) {
                jSONObject2.put("$".concat(next), objOpt);
            }
        }
        return jSONObject2.toString();
    }

    public static void T(String str, String str2) {
        Log.w("OplusTrack-".concat(str), str2);
    }

    public static int U(int i9) {
        int[] iArr = {1, 2, 3};
        for (int i10 = 0; i10 < 3; i10++) {
            int i11 = iArr[i10];
            int i12 = i11 - 1;
            if (i11 == 0) {
                throw null;
            }
            if (i12 == i9) {
                return i11;
            }
        }
        return 1;
    }

    public static final FileVisitResult a(ArrayList arrayList, sf.d dVar, Path path, Path path2, Path path3, sf.d dVar2, Path path4) {
        try {
            if (!arrayList.isEmpty()) {
                i(path4);
                j(path4, (Path) kotlin.collections.n.E0(arrayList));
            }
            int i9 = i.$EnumSwitchMapping$0[((CopyActionResult) dVar.invoke(kotlin.io.path.b.f10909a, path4, l(path, path2, path3, path4))).ordinal()];
            if (i9 == 1) {
                return FileVisitResult.CONTINUE;
            }
            if (i9 == 2) {
                return FileVisitResult.TERMINATE;
            }
            if (i9 == 3) {
                return FileVisitResult.SKIP_SUBTREE;
            }
            throw new NoWhenBranchMatchedException();
        } catch (Exception e3) {
            return m(dVar2, path, path2, path3, path4, e3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001e A[Catch: JSONException -> 0x001c, TRY_LEAVE, TryCatch #1 {JSONException -> 0x001c, blocks: (B:4:0x0007, B:6:0x000d, B:9:0x0016, B:12:0x001e), top: B:25:0x0007 }] */
    public static String b(int i9, long j2, String str) {
        JSONObject jSONObject;
        if (str != null) {
            try {
                if (str.isEmpty() || str.equals("{}")) {
                    jSONObject = new JSONObject();
                } else {
                    jSONObject = new JSONObject(str);
                }
            } catch (JSONException e3) {
                d.d(5, "ReconciliationUtil", "json parse failed.", e3);
                jSONObject = new JSONObject();
            }
        } else {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("count", jSONObject.optLong("count", 0L) + j2);
            String string = Integer.toString(i9);
            jSONObject.put(string, jSONObject.optLong(string, 0L) + j2);
        } catch (JSONException e10) {
            d.d(5, "ReconciliationUtil", "json put failed.", e10);
        }
        return jSONObject.toString();
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001e A[Catch: JSONException -> 0x001c, TRY_LEAVE, TryCatch #1 {JSONException -> 0x001c, blocks: (B:4:0x0007, B:6:0x000d, B:9:0x0016, B:12:0x001e), top: B:25:0x0007 }] */
    public static String c(String str) {
        JSONObject jSONObject;
        if (str != null) {
            try {
                if (str.isEmpty() || str.equals("{}")) {
                    jSONObject = new JSONObject();
                } else {
                    jSONObject = new JSONObject(str);
                }
            } catch (JSONException e3) {
                d.d(5, "ReconciliationUtil", "json parse failed.", e3);
                jSONObject = new JSONObject();
            }
        } else {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("retry_total", jSONObject.optLong("retry_total", 0L) + 1);
        } catch (JSONException e10) {
            d.d(5, "ReconciliationUtil", "json put failed.", e10);
        }
        return jSONObject.toString();
    }

    public static void d(boolean z10, ArrayMap arrayMap) {
        arrayMap.put("timestamp", System.currentTimeMillis() + "");
        if (z10) {
            return;
        }
        arrayMap.put("order_id", ub.a.b());
    }

    public static long e(long j2) {
        return (j2 / 3600000) * 3600000;
    }

    public static IBinder f(Context context, Intent intent, ServiceConnection serviceConnection) {
        com.oplus.ota.service.a aVar;
        IBinder iBinder;
        IBinder iBinder2 = null;
        if (Stream.of(context, intent, serviceConnection).anyMatch(new com.oplus.account.netrequest.intercepter.g(1))) {
            return null;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean z10 = false;
        int i9 = 0;
        while (true) {
            i9++;
            long jElapsedRealtime2 = 3000 - (SystemClock.elapsedRealtime() - jElapsedRealtime);
            if (jElapsedRealtime2 <= 0) {
                return iBinder2;
            }
            if (jElapsedRealtime2 < 500) {
                jElapsedRealtime2 = 500;
            }
            HashMap map = com.oplus.ota.service.a.d;
            synchronized (map) {
                try {
                    if (map.containsKey(serviceConnection)) {
                        aVar = (com.oplus.ota.service.a) map.get(serviceConnection);
                    } else {
                        aVar = new com.oplus.ota.service.a();
                        aVar.f8108b = iBinder2;
                        aVar.c = z10;
                        aVar.f8107a = serviceConnection;
                        map.put(serviceConnection, aVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (context.bindService(intent, aVar, 1)) {
                aVar.getClass();
                long jElapsedRealtime3 = SystemClock.elapsedRealtime();
                while (true) {
                    synchronized (aVar) {
                        if (aVar.c) {
                            iBinder = aVar.f8108b;
                            break;
                        }
                        try {
                            aVar.wait(jElapsedRealtime2 - (SystemClock.elapsedRealtime() - jElapsedRealtime3));
                        } catch (InterruptedException unused) {
                        }
                        if (jElapsedRealtime2 - (SystemClock.elapsedRealtime() - jElapsedRealtime3) <= 0) {
                            iBinder = null;
                            break;
                        }
                    }
                }
                if (iBinder != null) {
                    return iBinder;
                }
                ServiceConnection serviceConnectionA = com.oplus.ota.service.a.a(serviceConnection);
                if (serviceConnectionA != null) {
                    context.unbindService(serviceConnectionA);
                }
            } else {
                com.oplus.ota.service.a.a(serviceConnection);
            }
            if (i9 > 3) {
                return null;
            }
            z10 = false;
            iBinder2 = null;
        }
    }

    public static final String g(String str, Pair... fields) {
        j.g(fields, "fields");
        StringBuilder sb2 = new StringBuilder("AK_EVENT event=");
        sb2.append(str);
        for (Pair pair : fields) {
            String str2 = (String) pair.component1();
            Object objComponent2 = pair.component2();
            if (objComponent2 != null) {
                sb2.append(' ');
                sb2.append(str2);
                sb2.append('=');
                sb2.append(v.R(v.R(v.R(objComponent2.toString(), ' ', '_'), '\n', '_'), '\r', '_'));
            }
        }
        String string = sb2.toString();
        j.f(string, "sb.toString()");
        return string;
    }

    public static final String h(int i9) {
        if (i9 == 0) {
            return "OK";
        }
        if (i9 == 1) {
            return "USER_REQUEST";
        }
        if (i9 == 2) {
            return "REPLACED_BY_NEW_ANIMATION";
        }
        if (i9 != 3) {
            return i9 != 4 ? "UNKNOWN" : "START_FAILED";
        }
        return "PARENT_ANIMATOR_CANCELED";
    }

    public static final void i(Path path) throws IllegalFileNameException {
        j.g(path, "<this>");
        Path fileName = path.getFileName();
        String string = fileName != null ? fileName.toString() : null;
        if (string == null) {
            string = "";
        }
        int iHashCode = string.hashCode();
        if (iHashCode != 46) {
            if (iHashCode != 1518) {
                if (iHashCode != 45679) {
                    if (iHashCode != 45724) {
                        if (iHashCode != 1472) {
                            if (iHashCode != 1473 || !string.equals("./")) {
                                return;
                            }
                        } else if (!string.equals("..")) {
                            return;
                        }
                    } else if (!string.equals("..\\")) {
                        return;
                    }
                } else if (!string.equals("../")) {
                    return;
                }
            } else if (!string.equals(".\\")) {
                return;
            }
        } else if (!string.equals(".")) {
            return;
        }
        throw new IllegalFileNameException(path);
    }

    public static final void j(Path path, Path path2) throws FileSystemLoopException {
        if (!Files.isSymbolicLink(path) && Files.isSameFile(path, path2)) {
            throw new FileSystemLoopException(path.toString());
        }
    }

    public static void k(Throwable th) {
        boolean z10 = (th == null || (th instanceof Error) || (th instanceof RuntimeException)) ? false : true;
        Object[] objArr = {th};
        if (z10) {
        } else {
            throw new IllegalArgumentException(org.apache.commons.lang3.e.c(objArr) ? "Not a checked exception: %s" : String.format("Not a checked exception: %s", objArr));
        }
    }

    public static final Path l(Path base, Path path, Path path2, Path path3) throws IllegalFileNameException {
        j.g(path3, "<this>");
        j.g(base, "base");
        try {
            Path pathResolve = path.resolve(kotlin.io.path.g.a(path3, base).toString());
            if (pathResolve.normalize().startsWith(path2)) {
                return pathResolve;
            }
            throw new IllegalFileNameException(path3, pathResolve, "Copying files to outside the specified target directory is prohibited. The directory being recursively copied might contain an entry with an illegal name.");
        } catch (IllegalArgumentException e3) {
            throw new IllegalArgumentException(e3.getMessage() + "\nthis path: " + path3 + "\nbase path: " + base, e3);
        }
    }

    public static final FileVisitResult m(sf.d dVar, Path path, Path path2, Path path3, Path path4, Exception exc) {
        int i9 = i.$EnumSwitchMapping$1[((OnErrorResult) dVar.invoke(path4, l(path, path2, path3, path4), exc)).ordinal()];
        if (i9 == 1) {
            return FileVisitResult.TERMINATE;
        }
        if (i9 == 2) {
            return FileVisitResult.SKIP_SUBTREE;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static v6.a n(int i9) {
        if (i9 != 0 && i9 == 1) {
            return new i6.d();
        }
        return new k();
    }

    public static void o(String str, String str2) {
        if (f15o) {
            Log.d("OplusTrack-".concat(str), str2);
        }
    }

    public static int p(int i9, int i10, RoundingMode roundingMode) {
        roundingMode.getClass();
        if (i10 == 0) {
            throw new ArithmeticException("/ by zero");
        }
        int i11 = i9 / i10;
        int i12 = i9 - (i10 * i11);
        if (i12 == 0) {
            return i11;
        }
        int i13 = ((i9 ^ i10) >> 31) | 1;
        switch (c.f6643a[roundingMode.ordinal()]) {
            case 1:
                if (i12 == 0) {
                    return i11;
                }
                throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
            case 2:
                return i11;
            case 3:
                if (i13 >= 0) {
                    return i11;
                }
                break;
            case 4:
                break;
            case 5:
                if (i13 <= 0) {
                    return i11;
                }
                break;
            case 6:
            case 7:
            case 8:
                int iAbs = Math.abs(i12);
                int iAbs2 = iAbs - (Math.abs(i10) - iAbs);
                if (iAbs2 == 0) {
                    if (roundingMode != RoundingMode.HALF_UP) {
                        if (!((roundingMode == RoundingMode.HALF_EVEN) & ((i11 & 1) != 0))) {
                            return i11;
                        }
                    }
                } else if (iAbs2 <= 0) {
                    return i11;
                }
            default:
                throw new AssertionError();
        }
        return i11 + i13;
    }

    public static void q(String str) {
        String str2;
        StackTraceElement stackTraceElement = Thread.currentThread().getStackTrace()[4];
        if (stackTraceElement == null) {
            str2 = "EnvCheck";
        } else {
            String className = stackTraceElement.getClassName();
            str2 = String.format("%s.%s(Line:%d)", className.substring(className.lastIndexOf(".") + 1), stackTraceElement.getMethodName(), Integer.valueOf(stackTraceElement.getLineNumber()));
        }
        Log.e("EnvCheck_".concat(str2), str);
    }

    public static void r(String str, String str2) {
        Log.e("OplusTrack-".concat(str), str2);
    }

    public static final void s(SecureDirectoryStream secureDirectoryStream, Path path, f fVar) {
        SecureDirectoryStream secureDirectoryStreamNewDirectoryStream;
        try {
            try {
                secureDirectoryStreamNewDirectoryStream = secureDirectoryStream.newDirectoryStream(path, LinkOption.NOFOLLOW_LINKS);
            } catch (Exception e3) {
                fVar.b(e3);
                return;
            }
        } catch (NoSuchFileException unused) {
            secureDirectoryStreamNewDirectoryStream = null;
        }
        if (secureDirectoryStreamNewDirectoryStream != null) {
            try {
                Iterator it = secureDirectoryStreamNewDirectoryStream.iterator();
                while (it.hasNext()) {
                    Path fileName = ((Path) it.next()).getFileName();
                    j.f(fileName, "getFileName(...)");
                    A(secureDirectoryStreamNewDirectoryStream, fileName, (Path) fVar.d, fVar);
                }
                kotlin.io.b.a(secureDirectoryStreamNewDirectoryStream, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    kotlin.io.b.a(secureDirectoryStreamNewDirectoryStream, th);
                    throw th2;
                }
            }
        }
    }

    public static final String t(com.coui.animatekit.core.context.b bVar) {
        if (bVar == null) {
            return "Sync";
        }
        if (bVar instanceof com.coui.animatekit.rt.engine.a) {
            return "RT";
        }
        if (bVar instanceof com.coui.animatekit.core.context.a) {
            return j.b(((com.coui.animatekit.core.context.a) bVar).f3101a, Looper.getMainLooper()) ? "Main" : "Worker";
        }
        return "Other";
    }

    public static DynamicHostResponse u(String str) {
        k0 k0VarExecute;
        try {
            k0VarExecute = ((CloudInnerService) s4.a.z(str)).getDynamicHostConfig(new DynamicHostRequest()).execute();
        } catch (IOException e3) {
            e3.printStackTrace();
            k0VarExecute = null;
        }
        if (k0VarExecute == null) {
            ne.a.e("CloudRepository", "getDynamicHostConfig, response is null");
            return null;
        }
        ne.a.e("CloudRepository", "getDynamicHostConfig, response = " + k0VarExecute);
        okhttp3.k0 k0Var = k0VarExecute.f12874a;
        if (!k0Var.d()) {
            return null;
        }
        CoreResponse coreResponse = (CoreResponse) k0VarExecute.f12875b;
        if (coreResponse == null) {
            ne.a.e("CloudRepository", "getDynamicHostConfig, responseBody is null");
            return null;
        }
        ne.a.e("CloudRepository", "getDynamicHostConfig, responseBody = " + k0Var);
        return (DynamicHostResponse) coreResponse.getData();
    }

    public static final Class v(kotlin.reflect.c cVar) {
        j.g(cVar, "<this>");
        Class clsA = ((kotlin.jvm.internal.d) cVar).a();
        if (!clsA.isPrimitive()) {
            return clsA;
        }
        String name = clsA.getName();
        switch (name.hashCode()) {
            case -1325958191:
                return !name.equals("double") ? clsA : Double.class;
            case 104431:
                return !name.equals("int") ? clsA : Integer.class;
            case 3039496:
                return !name.equals("byte") ? clsA : Byte.class;
            case 3052374:
                return !name.equals("char") ? clsA : Character.class;
            case 3327612:
                return !name.equals("long") ? clsA : Long.class;
            case 3625364:
                return !name.equals("void") ? clsA : Void.class;
            case 64711720:
                return !name.equals("boolean") ? clsA : Boolean.class;
            case 97526364:
                return !name.equals("float") ? clsA : Float.class;
            case 109413500:
                return !name.equals("short") ? clsA : Short.class;
            default:
                return clsA;
        }
    }

    public static String w() {
        String languageTag = Locale.getDefault().toLanguageTag();
        if ("id-ID".equalsIgnoreCase(languageTag)) {
            return "in-ID";
        }
        Locale localeForLanguageTag = Locale.forLanguageTag(languageTag);
        return localeForLanguageTag.getLanguage() + "-" + localeForLanguageTag.getCountry();
    }

    public static boolean x(String str) {
        try {
            return ((Boolean) hg.c.z(hg.c.A("com.oplus.content.OplusFeatureConfigManager", "getInstance", null, null), new Class[]{String.class}, new Object[]{str})).booleanValue();
        } catch (Exception e3) {
            e9.a.k("AcDeviceInfoUtil", "getOplusFeature error:" + e3.getMessage());
            return false;
        }
    }

    public static int y() {
        int iIntValue;
        int i9 = f7g;
        if (i9 > 0) {
            return i9;
        }
        try {
            iIntValue = ((Integer) hg.c.A("com.oplus.os.OplusBuild", "getOplusOSVERSION", new Class[0], null)).intValue();
        } catch (Exception e3) {
            e9.a.k("AcDeviceInfoUtil", "getOplusOsRomVersionCode error1:" + e3.getMessage());
            iIntValue = 0;
        }
        if (iIntValue <= 0) {
            try {
                iIntValue = ((Integer) hg.c.A(hg.k.j("kge&kgdgz&g{&KgdgzJ}adl"), hg.k.j("om|KgdgzG[^MZ[AGF"), new Class[0], null)).intValue();
            } catch (Exception e10) {
                e9.a.k("AcDeviceInfoUtil", "getOplusOsRomVersionCode error2:" + e10.getMessage());
            }
        }
        f7g = iIntValue;
        return iIntValue;
    }

    public static long z(String str) {
        if (str == null || str.isEmpty() || str.equals("{}")) {
            return 0L;
        }
        try {
            return new JSONObject(str).optLong("count", 0L);
        } catch (Exception unused) {
            return 0L;
        }
    }
}
