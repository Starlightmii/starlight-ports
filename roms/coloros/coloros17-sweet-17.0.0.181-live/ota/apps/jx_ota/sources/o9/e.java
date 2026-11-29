package o9;

import android.content.ContentValues;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Looper;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.KeyEvent;
import android.view.View;
import androidx.core.view.d0;
import androidx.core.view.e0;
import androidx.core.view.h;
import androidx.core.view.t0;
import com.allawn.cryptography.noiseprotocol.entity.HandshakePattern;
import com.allawn.cryptography.util.cbor.CborTagType;
import com.customer.feedback.sdk.util.LogUtil;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import com.google.gson.JsonIOException;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.f;
import com.google.gson.g;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.MalformedJsonException;
import com.heytap.usercenter.accountsdk.utils.StatusCodeUtil;
import com.oplus.drs.core.model.OTrackEvent;
import com.oplus.drs.core.provider.DcsCompatEventConverter;
import com.oplus.drs.core.reconciliation.UploadFailReason;
import com.oplus.os.OplusBuild;
import com.oppo.obus.common.configmetadata.core.entity.AreaConfig;
import com.oppo.obus.common.configmetadata.core.exception.ProtobufDeserializationException;
import com.oppo.obus.common.configmetadata.core.exception.ProtobufSerializationException;
import com.oppo.obus.common.report.core.entity.v32.Message;
import com.platform.usercenter.network.header.HeaderConstant;
import com.platform.usercenter.network.header.UCHeaderHelperV2;
import com.support.appcompat.R$attr;
import com.support.appcompat.R$dimen;
import fa.i;
import hg.k;
import io.protostuff.ProtobufException;
import io.protostuff.q;
import io.protostuff.runtime.f3;
import io.protostuff.runtime.n1;
import io.protostuff.s;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.StringReader;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.InvocationTargetException;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ThreadPoolExecutor;
import javax.net.ssl.HttpsURLConnection;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.j;
import kotlin.time.DurationUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile b f12024a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f12025b = 0;
    public static String c = null;
    public static String d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f12026e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f12027f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static Context f12028g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static Integer f12029h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static Integer f12030i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static Float f12031j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static Boolean f12032k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static Integer f12033l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static SparseIntArray f12034m;

    public static boolean A() {
        int i9;
        if (f12033l == null) {
            f12033l = Integer.valueOf(s4.a.t());
        }
        if (f12033l.intValue() > 34) {
            return true;
        }
        if (f12033l.intValue() == 34) {
            try {
                i9 = OplusBuild.VERSION.SDK_SUB_VERSION;
            } catch (Throwable unused) {
                i9 = 0;
            }
            if (i9 >= 12) {
                return true;
            }
        }
        return false;
    }

    public static boolean B() {
        Boolean bool = f12032k;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (D()) {
            if (f12029h == null) {
                f12029h = Integer.valueOf(u(3, "persist.sys.oplus.anim_level"));
            }
            if (f12030i == null) {
                f12030i = Integer.valueOf(u(3, "persist.sys.oplus.upgrade_anim_level"));
            }
            if (f12031j == null) {
                f12031j = Float.valueOf(u(170, "persist.sys.oplus.default_smooth_weight") / 100.0f);
            }
            f12032k = Boolean.valueOf((f12029h.intValue() < 3 || f12030i.intValue() < 3) && f12031j.floatValue() != 2.0f);
        } else {
            f12032k = Boolean.FALSE;
        }
        return f12032k.booleanValue();
    }

    public static boolean C() {
        int i9;
        if (f12033l == null) {
            f12033l = Integer.valueOf(s4.a.t());
        }
        if (f12033l.intValue() > 34) {
            return true;
        }
        if (f12033l.intValue() == 34) {
            try {
                i9 = OplusBuild.VERSION.SDK_SUB_VERSION;
            } catch (Throwable unused) {
                i9 = 0;
            }
            if (i9 >= 10) {
                return true;
            }
        }
        return false;
    }

    public static boolean D() {
        if (f12033l == null) {
            f12033l = Integer.valueOf(s4.a.t());
        }
        return f12033l.intValue() >= 34;
    }

    public static List E(Object obj) {
        List listSingletonList = Collections.singletonList(obj);
        j.f(listSingletonList, "singletonList(...)");
        return listSingletonList;
    }

    public static String F(String str, String str2) {
        int length = str.length() - str2.length();
        if (length < 0 || length > 1) {
            throw new IllegalArgumentException("Invalid input received");
        }
        StringBuilder sb2 = new StringBuilder(str2.length() + str.length());
        for (int i9 = 0; i9 < str.length(); i9++) {
            sb2.append(str.charAt(i9));
            if (str2.length() > i9) {
                sb2.append(str2.charAt(i9));
            }
        }
        return sb2.toString();
    }

    public static f L(String str) {
        try {
            s7.b bVar = new s7.b(new StringReader(str));
            f fVarM = M(bVar);
            fVarM.getClass();
            if (!(fVarM instanceof g) && bVar.x() != JsonToken.END_DOCUMENT) {
                throw new JsonSyntaxException("Did not consume the entire document.");
            }
            return fVarM;
        } catch (MalformedJsonException e3) {
            throw new JsonSyntaxException(e3);
        } catch (IOException e10) {
            throw new JsonIOException(e10);
        } catch (NumberFormatException e11) {
            throw new JsonSyntaxException(e11);
        }
    }

    public static f M(s7.b bVar) {
        boolean z10 = bVar.f13013b;
        bVar.f13013b = true;
        try {
            try {
                try {
                    f fVarJ = com.google.gson.internal.a.j(bVar);
                    bVar.f13013b = z10;
                    return fVarJ;
                } catch (StackOverflowError e3) {
                    throw new JsonParseException("Failed parsing JSON source: " + bVar + " to Json", e3);
                }
            } catch (OutOfMemoryError e10) {
                throw new JsonParseException("Failed parsing JSON source: " + bVar + " to Json", e10);
            }
        } catch (Throwable th) {
            bVar.f13013b = z10;
            throw th;
        }
    }

    public static androidx.emoji2.text.flatbuffer.b N(MappedByteBuffer mappedByteBuffer) throws IOException {
        long j2;
        ByteBuffer byteBufferDuplicate = mappedByteBuffer.duplicate();
        byteBufferDuplicate.order(ByteOrder.BIG_ENDIAN);
        byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
        int i9 = byteBufferDuplicate.getShort() & HandshakePattern.NULL;
        if (i9 > 100) {
            throw new IOException("Cannot read metadata.");
        }
        byteBufferDuplicate.position(byteBufferDuplicate.position() + 6);
        int i10 = 0;
        while (true) {
            if (i10 >= i9) {
                j2 = -1;
                break;
            }
            int i11 = byteBufferDuplicate.getInt();
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
            j2 = ((long) byteBufferDuplicate.getInt()) & 4294967295L;
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
            if (1835365473 == i11) {
                break;
            }
            i10++;
        }
        if (j2 != -1) {
            byteBufferDuplicate.position(byteBufferDuplicate.position() + ((int) (j2 - ((long) byteBufferDuplicate.position()))));
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 12);
            long j3 = ((long) byteBufferDuplicate.getInt()) & 4294967295L;
            for (int i12 = 0; i12 < j3; i12++) {
                int i13 = byteBufferDuplicate.getInt();
                long j4 = ((long) byteBufferDuplicate.getInt()) & 4294967295L;
                byteBufferDuplicate.getInt();
                if (1164798569 == i13 || 1701669481 == i13) {
                    byteBufferDuplicate.position((int) (j4 + j2));
                    androidx.emoji2.text.flatbuffer.b bVar = new androidx.emoji2.text.flatbuffer.b();
                    byteBufferDuplicate.order(ByteOrder.LITTLE_ENDIAN);
                    int iPosition = byteBufferDuplicate.position() + byteBufferDuplicate.getInt(byteBufferDuplicate.position());
                    bVar.d = byteBufferDuplicate;
                    bVar.f1381a = iPosition;
                    int i14 = iPosition - byteBufferDuplicate.getInt(iPosition);
                    bVar.f1382b = i14;
                    bVar.c = ((ByteBuffer) bVar.d).getShort(i14);
                    return bVar;
                }
            }
        }
        throw new IOException("Cannot read metadata.");
    }

    public static void O(ArrayList arrayList) {
        fa.f fVarP;
        if (arrayList != null) {
            try {
                if (!arrayList.isEmpty() && (fVarP = s4.a.p()) != null) {
                    for (Map.Entry entry : c(arrayList, fVarP).entrySet()) {
                        fVarP.l((String) entry.getKey(), (Map) entry.getValue());
                    }
                }
            } catch (Throwable th) {
                v8.d.d(5, "ReconciliationRecorder", "recordCachedSuccessSafe error", th);
            }
        }
    }

    public static void P(List list) {
        fa.f fVarP;
        if (list == null || list.isEmpty() || (fVarP = s4.a.p()) == null) {
            return;
        }
        for (Map.Entry entry : c(list, fVarP).entrySet()) {
            fVarP.k((String) entry.getKey(), (Map) entry.getValue());
        }
        v8.d.j("ReconciliationRecorder", "Recorded db write failed for " + list.size() + " records");
    }

    public static void Q(List list) {
        try {
            P(list);
        } catch (Throwable th) {
            v8.d.d(5, "ReconciliationRecorder", "recordDbWriteFailedSafe error", th);
        }
    }

    public static void R(String str, long j2) {
        fa.f fVarP;
        try {
            if (!str.isEmpty() && (fVarP = s4.a.p()) != null && fVarP.o(str)) {
                fVarP.c(str, j2, "QUOTA_APP_EXCEEDED");
            }
        } catch (Throwable th) {
            v8.d.d(5, "ReconciliationRecorder", "recordQuotaAppExceededSafe error", th);
        }
    }

    public static void S(String str, long j2) {
        fa.f fVarP;
        try {
            if (!str.isEmpty() && (fVarP = s4.a.p()) != null && fVarP.o(str)) {
                fVarP.c(str, j2, "QUOTA_GLOBAL_EXCEEDED");
            }
        } catch (Throwable th) {
            v8.d.d(5, "ReconciliationRecorder", "recordQuotaGlobalExceededSafe error", th);
        }
    }

    public static void T(List list) {
        String str;
        fa.f fVarP;
        if (list == null || list.isEmpty() || (str = ((h9.c) list.get(0)).f9582i) == null || str.isEmpty() || (fVarP = s4.a.p()) == null || !fVarP.o(str)) {
            return;
        }
        fVarP.m(str, d(list));
    }

    public static void U(int i9, int i10, String str, List list, boolean z10) {
        fa.f fVarP;
        String strValueOf;
        if (str == null || str.isEmpty() || list == null || list.isEmpty() || (fVarP = s4.a.p()) == null || !fVarP.o(str)) {
            return;
        }
        UploadFailReason uploadFailReasonFromUploadStateCode = UploadFailReason.fromUploadStateCode(i9, z10);
        switch (i.f8909a[uploadFailReasonFromUploadStateCode.ordinal()]) {
            case 1:
                strValueOf = "NETWORK_ERROR";
                break;
            case 2:
                strValueOf = "NO_NETWORK";
                break;
            case 3:
                strValueOf = "MISSING_SECRET";
                break;
            case 4:
                strValueOf = "INPUT_JSON_ERROR";
                break;
            case 5:
                strValueOf = "OUTPUT_JSON_ERROR";
                break;
            case 6:
                strValueOf = "SERVER_GATEWAY_ERROR";
                break;
            case 7:
                strValueOf = "SERVER_BUSINESS_ERROR";
                break;
            case 8:
                strValueOf = "SERVER_APP_ID_NOT_SUPPORTED";
                break;
            case 9:
                strValueOf = "HTTP_4XX";
                break;
            case 10:
                strValueOf = "HTTP_429";
                break;
            case 11:
                strValueOf = "HTTP_5XX";
                break;
            case 12:
                strValueOf = "HTTP_503";
                break;
            case 13:
                strValueOf = "SERVER_TIMEOUT";
                break;
            default:
                strValueOf = String.valueOf(uploadFailReasonFromUploadStateCode.getCode());
                break;
        }
        fVarP.g(str, d(list), strValueOf, i10);
        v8.d.j("ReconciliationRecorder", "Upload failed recorded: appId=" + str + ", code=" + i9 + ", reason=" + uploadFailReasonFromUploadStateCode.getDescription() + ", batchRetryCount=" + i10 + ", batchSize=" + list.size());
    }

    public static void V(List list) {
        String str;
        fa.f fVarP;
        if (list == null || list.isEmpty() || (str = ((h9.c) list.get(0)).f9582i) == null || str.isEmpty() || (fVarP = s4.a.p()) == null || !fVarP.o(str)) {
            return;
        }
        HashMap map = new HashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            h9.c cVar = (h9.c) it.next();
            if (cVar != null) {
                long jE = a.a.e(cVar.f9590q);
                if (!map.containsKey(Long.valueOf(jE))) {
                    map.put(Long.valueOf(jE), 1);
                }
            }
        }
        fVarP.s(str, map);
    }

    public static void W(int i9, String str, ArrayList arrayList) {
        fa.f fVarP;
        if (str == null || str.isEmpty() || arrayList.isEmpty() || (fVarP = s4.a.p()) == null || !fVarP.o(str)) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            h9.c cVar = (h9.c) it.next();
            if (cVar != null) {
                arrayList2.add(Long.valueOf(cVar.f9590q));
            }
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        fVarP.j(i9, str, arrayList2);
    }

    public static void X(TextInputLayout textInputLayout, CheckableImageButton checkableImageButton, ColorStateList colorStateList) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (checkableImageButton.getDrawable() == null || colorStateList == null || !colorStateList.isStateful()) {
            return;
        }
        int[] drawableState = textInputLayout.getDrawableState();
        int[] drawableState2 = checkableImageButton.getDrawableState();
        int length = drawableState.length;
        int[] iArrCopyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
        System.arraycopy(drawableState2, 0, iArrCopyOf, length, drawableState2.length);
        int colorForState = colorStateList.getColorForState(iArrCopyOf, colorStateList.getDefaultColor());
        Drawable drawableMutate = drawable.mutate();
        v.b.h(drawableMutate, ColorStateList.valueOf(colorForState));
        checkableImageButton.setImageDrawable(drawableMutate);
    }

    public static final void Y(com.coui.animatekit.core.engine.c oplusAnimator, com.coui.animatekit.core.manager.c registry) {
        j.g(oplusAnimator, "oplusAnimator");
        j.g(registry, "registry");
        boolean z10 = true;
        if (!(oplusAnimator instanceof com.coui.animatekit.core.engine.f ? true : oplusAnimator instanceof com.coui.animatekit.core.engine.b)) {
            if (oplusAnimator instanceof com.coui.animatekit.core.engine.e) {
                Iterator it = ((com.coui.animatekit.core.engine.e) oplusAnimator).f3143l.iterator();
                while (it.hasNext()) {
                    Y((com.coui.animatekit.core.engine.c) it.next(), registry);
                }
                return;
            }
            return;
        }
        com.coui.animatekit.core.engine.c cVar = null;
        oplusAnimator.f3137h = null;
        z0.g gVarB = oplusAnimator.g().b();
        Lazy lazy = com.coui.animatekit.core.manager.c.f3173f;
        z0.f fVarG = oplusAnimator.g();
        int iHashCode = (fVarG.a().hashCode() * 31) + fVarG.b().getKey();
        z0.f fVarG2 = oplusAnimator.g();
        Integer numA = registry.a(fVarG2.a(), fVarG2.b());
        synchronized (registry.f3174a) {
            try {
                com.coui.animatekit.core.engine.c cVar2 = (com.coui.animatekit.core.engine.c) registry.f3175b.get(Integer.valueOf(iHashCode));
                if (cVar2 != null) {
                    cVar = cVar2;
                } else if (numA != null) {
                    cVar = (com.coui.animatekit.core.engine.c) registry.c.get(Integer.valueOf(numA.intValue()));
                }
                if (cVar != null) {
                    cVar.f3133b = true;
                    oplusAnimator.f3132a = cVar;
                    String str = cVar2 != null ? "SameKey" : "AnimationKeyTag";
                    oplusAnimator.f3137h = str;
                    if (!Log.isLoggable("AnimateKit", 3) && !Log.isLoggable("AnimationRegistry", 3)) {
                        z10 = false;
                    }
                    if (z10) {
                        Log.d("AnimationRegistry", a.a.g("registerReplacedBySameKey", new Pair("animatorClass", oplusAnimator.getClass().getSimpleName()), new Pair("animatorId", Integer.valueOf(oplusAnimator.hashCode())), new Pair("previousAnimatorClass", cVar.getClass().getSimpleName()), new Pair("previousAnimatorId", Integer.valueOf(cVar.hashCode())), new Pair("property", gVarB.a()), new Pair("continuationKind", str)));
                    }
                }
                registry.f3175b.put(Integer.valueOf(iHashCode), oplusAnimator);
                if (numA != null) {
                    registry.c.put(numA, oplusAnimator);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Lazy lazy2 = com.coui.animatekit.core.context.a.c;
        oplusAnimator.a(new com.coui.animatekit.core.manager.b(k.i(), registry));
    }

    public static int Z(double d10) {
        if (Double.isNaN(d10)) {
            throw new IllegalArgumentException("Cannot round NaN value.");
        }
        if (d10 > 2.147483647E9d) {
            return CborTagType.MAX_VALUE;
        }
        if (d10 < -2.147483648E9d) {
            return Integer.MIN_VALUE;
        }
        return (int) Math.round(d10);
    }

    public static float a(float f3) {
        return f3 <= 0.04045f ? f3 / 12.92f : (float) Math.pow((f3 + 0.055f) / 1.055f, 2.4000000953674316d);
    }

    public static HashMap a0(int i9) {
        ThreadPoolExecutor threadPoolExecutor = gh.a.f9339a;
        int i10 = (i9 > gh.f.f9353a || i9 <= 0) ? 10001 : 10000;
        if (i10 != 10000) {
            throw new RuntimeException(i10 + "");
        }
        ArrayList<String> arrayListE = gh.a.e(i9);
        if (!f12026e) {
            Log.e("IDHelper", StatusCodeUtil.ERROR_CODE_NO_ACCOUNT_LOGIN);
        } else if (!f12027f) {
            Log.e("IDHelper", StatusCodeUtil.ERROR_CODE_ACCOUNT_LOGIN_FAIL);
        } else {
            if (Looper.myLooper() != Looper.getMainLooper()) {
                return gh.b.f9341a.l(f12028g, arrayListE);
            }
            Log.e("IDHelper", StatusCodeUtil.ERROR_CODE_OTHER);
        }
        HashMap map = new HashMap();
        for (String str : arrayListE) {
            map.put(str, str == "OUID_STATUS" ? "FALSE" : "");
        }
        return map;
    }

    public static float b(float f3) {
        return f3 <= 0.0031308f ? f3 * 12.92f : (float) ((Math.pow(f3, 0.4166666567325592d) * 1.0549999475479126d) - 0.054999999701976776d);
    }

    public static HashMap c(List list, fa.f fVar) {
        String str;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            h9.c cVar = (h9.c) it.next();
            if (cVar != null && (str = cVar.f9582i) != null && !str.isEmpty()) {
                Boolean boolValueOf = (Boolean) map2.get(str);
                if (boolValueOf == null) {
                    boolValueOf = Boolean.valueOf(fVar.o(str));
                    map2.put(str, boolValueOf);
                }
                if (boolValueOf.booleanValue()) {
                    long jE = a.a.e(cVar.f9590q);
                    Map map3 = (Map) map.get(str);
                    if (map3 == null) {
                        map3 = new HashMap();
                        map.put(str, map3);
                    }
                    Integer num = (Integer) map3.get(Long.valueOf(jE));
                    map3.put(Long.valueOf(jE), Integer.valueOf(num != null ? 1 + num.intValue() : 1));
                }
            }
        }
        return map;
    }

    public static HashMap d(List list) {
        HashMap map = new HashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            h9.c cVar = (h9.c) it.next();
            if (cVar != null) {
                long jE = a.a.e(cVar.f9590q);
                Integer num = (Integer) map.get(Long.valueOf(jE));
                map.put(Long.valueOf(jE), Integer.valueOf(num != null ? 1 + num.intValue() : 1));
            }
        }
        return map;
    }

    public static void e(TextInputLayout textInputLayout, CheckableImageButton checkableImageButton, ColorStateList colorStateList, PorterDuff.Mode mode) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (drawable != null) {
            drawable = drawable.mutate();
            if (colorStateList == null || !colorStateList.isStateful()) {
                v.b.h(drawable, colorStateList);
            } else {
                int[] drawableState = textInputLayout.getDrawableState();
                int[] drawableState2 = checkableImageButton.getDrawableState();
                int length = drawableState.length;
                int[] iArrCopyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
                System.arraycopy(drawableState2, 0, iArrCopyOf, length, drawableState2.length);
                v.b.h(drawable, ColorStateList.valueOf(colorStateList.getColorForState(iArrCopyOf, colorStateList.getDefaultColor())));
            }
            if (mode != null) {
                v.b.i(drawable, mode);
            }
        }
        if (checkableImageButton.getDrawable() != drawable) {
            checkableImageButton.setImageDrawable(drawable);
        }
    }

    public static void e0(CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener) {
        WeakHashMap weakHashMap = t0.f1408a;
        boolean zA = d0.a(checkableImageButton);
        boolean z10 = onLongClickListener != null;
        boolean z11 = zA || z10;
        checkableImageButton.setFocusable(z11);
        checkableImageButton.setClickable(zA);
        checkableImageButton.setPressable(zA);
        checkableImageButton.setLongClickable(z10);
        e0.s(checkableImageButton, z11 ? 1 : 2);
    }

    public static final Object f(a5.b bVar, ContinuationImpl continuationImpl) throws Exception {
        boolean z10;
        a5.i iVar = (a5.i) bVar;
        synchronized (iVar.f152a) {
            z10 = iVar.c;
        }
        if (z10) {
            Exception excA = bVar.a();
            if (excA == null) {
                return bVar.b();
            }
            throw excA;
        }
        kotlinx.coroutines.i iVar2 = new kotlinx.coroutines.i(1, v6.a.A(continuationImpl));
        iVar2.v();
        a5.i iVar3 = (a5.i) bVar;
        iVar3.f153b.f(new a5.f(bg.a.f2687a, new h(iVar2)));
        synchronized (iVar3.f152a) {
            try {
                if (iVar3.c) {
                    iVar3.f153b.g(iVar3);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Object objU = iVar2.u();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objU;
    }

    public static HashMap g(Context context, me.a aVar) {
        String string;
        HashMap map = new HashMap();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("ucVersion", aVar.getUcVersion());
            jSONObject.put("ucPackage", aVar.getUcPackage());
            jSONObject.put("acVersion", aVar.getAcVersion());
            jSONObject.put("acPackage", aVar.getAcPackage());
            jSONObject.put("payVersion", aVar.getPayVersion());
            jSONObject.put("appPackage", aVar.fromPkg(context));
            jSONObject.put("deviceId", aVar.userDeviceID());
            jSONObject.put(DcsCompatEventConverter.KEY_APP_VERSION, aVar.fromPkgVersion(context, context.getPackageName()));
            jSONObject.put("registerId", aVar.pushId());
            jSONObject.put("instantVersion", aVar.instantVerson());
            jSONObject.put("hostPackage", context.getPackageName());
            int i9 = com.platform.account.net.utils.a.f8410a;
            jSONObject.put("hostVersion", com.platform.account.net.utils.a.a(context, context.getPackageName()));
            jSONObject.put("fromHT", "true");
            jSONObject.put("overseaClient", String.valueOf(com.platform.account.net.utils.d.c));
            try {
                string = Settings.Global.getString(context.getContentResolver(), "oplus_system_folding_mode");
            } catch (Exception e3) {
                ne.a.a("UCDeviceInfoUtil", e3.toString());
                string = null;
            }
            if (string == null) {
                string = "";
            }
            jSONObject.put("foldMode", string);
            Map appMap = aVar.getAppMap();
            if (appMap != null) {
                for (Map.Entry entry : appMap.entrySet()) {
                    if (!TextUtils.isEmpty((String) entry.getKey()) && !TextUtils.isEmpty((String) entry.getValue())) {
                        jSONObject.put((String) entry.getKey(), entry.getValue());
                    }
                }
            }
            map.put(UCHeaderHelperV2.HeaderXApp.X_APP, URLEncoder.encode(jSONObject.toString(), UCHeaderHelperV2.UTF_8));
        } catch (UnsupportedEncodingException | JSONException e10) {
            ne.a.a("UCHeaderHelperV2", e10.toString());
        }
        return map;
    }

    public static float h(float f3, float f10, float f11) {
        if (f3 < f10) {
            return f10;
        }
        return f3 > f11 ? f11 : f3;
    }

    public static int i(int i9, int i10, int i11) {
        if (i9 < i10) {
            return i10;
        }
        return i9 > i11 ? i11 : i9;
    }

    public static boolean k0(boolean z10) {
        return D() && (!z10 || C());
    }

    public static void l0(int i9, Object[] array) {
        j.g(array, "array");
        if (i9 < array.length) {
            array[i9] = null;
        }
    }

    public static final long m(long j2) {
        long j3 = (j2 << 1) + 1;
        int i9 = kotlin.time.b.c;
        int i10 = kotlin.time.c.f10981a;
        return j3;
    }

    public static final long m0(int i9, DurationUnit unit) {
        j.g(unit, "unit");
        if (unit.compareTo(DurationUnit.SECONDS) > 0) {
            return n0(i9, unit);
        }
        long jM = re.c.m(i9, unit, DurationUnit.NANOSECONDS) << 1;
        int i10 = kotlin.time.b.c;
        int i11 = kotlin.time.c.f10981a;
        return jM;
    }

    public static int n(int i9, int i10, float f3) {
        if (i9 == i10) {
            return i9;
        }
        float f10 = ((i9 >> 24) & 255) / 255.0f;
        float f11 = ((i10 >> 24) & 255) / 255.0f;
        float fA = a(((i9 >> 16) & 255) / 255.0f);
        float fA2 = a(((i9 >> 8) & 255) / 255.0f);
        float fA3 = a((i9 & 255) / 255.0f);
        float fA4 = a(((i10 >> 16) & 255) / 255.0f);
        float fA5 = a(((i10 >> 8) & 255) / 255.0f);
        float fA6 = a((i10 & 255) / 255.0f);
        float fA7 = androidx.view.e.a(f11, f10, f3, f10);
        float fA8 = androidx.view.e.a(fA4, fA, f3, fA);
        float fA9 = androidx.view.e.a(fA5, fA2, f3, fA2);
        float fA10 = androidx.view.e.a(fA6, fA3, f3, fA3);
        float fB = b(fA8) * 255.0f;
        float fB2 = b(fA9) * 255.0f;
        return Math.round(b(fA10) * 255.0f) | (Math.round(fB) << 16) | (Math.round(fA7 * 255.0f) << 24) | (Math.round(fB2) << 8);
    }

    public static final long n0(long j2, DurationUnit unit) {
        j.g(unit, "unit");
        DurationUnit durationUnit = DurationUnit.NANOSECONDS;
        long jM = re.c.m(4611686018426999999L, durationUnit, unit);
        if ((-jM) > j2 || j2 > jM) {
            DurationUnit targetUnit = DurationUnit.MILLISECONDS;
            j.g(targetUnit, "targetUnit");
            return m(hg.c.j(targetUnit.getTimeUnit().convert(j2, unit.getTimeUnit())));
        }
        long jM2 = re.c.m(j2, unit, durationUnit) << 1;
        int i9 = kotlin.time.b.c;
        int i10 = kotlin.time.c.f10981a;
        return jM2;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00ef A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x00f1 A[Catch: Exception -> 0x00ed, TRY_LEAVE, TryCatch #4 {Exception -> 0x00ed, blocks: (B:41:0x00e9, B:45:0x00f1), top: B:65:0x00e9 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0110 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x0112 A[Catch: Exception -> 0x010e, TRY_LEAVE, TryCatch #3 {Exception -> 0x010e, blocks: (B:53:0x010a, B:57:0x0112), top: B:63:0x010a }] */
    /* JADX WARN: Code duplicated, block: B:63:0x010a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x00e9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static byte[] o(String str, String str2) throws Throwable {
        InputStream inputStream;
        ByteArrayOutputStream byteArrayOutputStream;
        ByteArrayOutputStream byteArrayOutputStream2 = null;
        try {
            HttpsURLConnection httpsURLConnection = (HttpsURLConnection) new URL(str).openConnection();
            httpsURLConnection.setRequestMethod("POST");
            httpsURLConnection.setDoOutput(true);
            httpsURLConnection.setDoInput(true);
            httpsURLConnection.setUseCaches(false);
            httpsURLConnection.setReadTimeout(60000);
            httpsURLConnection.setConnectTimeout(60000);
            httpsURLConnection.setChunkedStreamingMode(0);
            httpsURLConnection.setRequestProperty("Connection", "Keep-Alive");
            httpsURLConnection.setRequestProperty("Charset", "UTF-8");
            httpsURLConnection.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
            httpsURLConnection.setRequestProperty("accept", HeaderConstant.HEAD_V_APPLICATION_JSON);
            if (str2 != null && !TextUtils.isEmpty(str2)) {
                byte[] bytes = str2.getBytes();
                httpsURLConnection.setRequestProperty("Content-Length", String.valueOf(bytes.length));
                OutputStream outputStream = httpsURLConnection.getOutputStream();
                outputStream.write(bytes);
                outputStream.flush();
                outputStream.close();
            }
            int responseCode = httpsURLConnection.getResponseCode();
            LogUtil.d("HttpMultipartRequest", "responseCode=" + responseCode);
            inputStream = (responseCode == 202 || responseCode == 201 || responseCode == 200) ? httpsURLConnection.getInputStream() : httpsURLConnection.getErrorStream();
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                while (true) {
                    try {
                        int i9 = inputStream.read();
                        if (i9 == -1) {
                            break;
                        }
                        byteArrayOutputStream.write(i9);
                    } catch (Exception e3) {
                        e = e3;
                        try {
                            LogUtil.e("HttpMultipartRequest", "exceptionInfo：" + e);
                            if (byteArrayOutputStream != null) {
                                try {
                                    byteArrayOutputStream.close();
                                    if (inputStream != null) {
                                        inputStream.close();
                                    }
                                } catch (Exception e10) {
                                    LogUtil.e("HttpMultipartRequest", "exceptionInfo：" + e10);
                                    return null;
                                }
                            } else if (inputStream != null) {
                                inputStream.close();
                            }
                            return null;
                        } catch (Throwable th) {
                            th = th;
                            byteArrayOutputStream2 = byteArrayOutputStream;
                            byteArrayOutputStream = byteArrayOutputStream2;
                            if (byteArrayOutputStream != null) {
                                try {
                                    byteArrayOutputStream.close();
                                    if (inputStream != null) {
                                        inputStream.close();
                                    }
                                } catch (Exception e11) {
                                    LogUtil.e("HttpMultipartRequest", "exceptionInfo：" + e11);
                                    throw th;
                                }
                            } else if (inputStream != null) {
                                inputStream.close();
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (byteArrayOutputStream != null) {
                            byteArrayOutputStream.close();
                            if (inputStream != null) {
                                inputStream.close();
                            }
                        } else if (inputStream != null) {
                            inputStream.close();
                        }
                        throw th;
                    }
                }
                httpsURLConnection.disconnect();
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                try {
                    byteArrayOutputStream.close();
                    inputStream.close();
                } catch (Exception e12) {
                    LogUtil.e("HttpMultipartRequest", "exceptionInfo：" + e12);
                }
                return byteArray;
            } catch (Exception e13) {
                e = e13;
                byteArrayOutputStream = null;
                LogUtil.e("HttpMultipartRequest", "exceptionInfo：" + e);
                if (byteArrayOutputStream != null) {
                    byteArrayOutputStream.close();
                    if (inputStream != null) {
                        inputStream.close();
                    }
                } else if (inputStream != null) {
                    inputStream.close();
                }
                return null;
            } catch (Throwable th3) {
                th = th3;
                byteArrayOutputStream = byteArrayOutputStream2;
                if (byteArrayOutputStream != null) {
                    byteArrayOutputStream.close();
                    if (inputStream != null) {
                        inputStream.close();
                    }
                } else if (inputStream != null) {
                    inputStream.close();
                }
                throw th;
            }
        } catch (Exception e14) {
            e = e14;
            inputStream = null;
        } catch (Throwable th4) {
            th = th4;
            inputStream = null;
        }
    }

    public static Object o0(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        try {
            Set set = f3.d;
            q qVarA = n1.f10138o.d(AreaConfig.class, true).a();
            Object objNewMessage = qVarA.newMessage();
            try {
                try {
                    io.protostuff.b bVar = new io.protostuff.b(bArr, bArr.length);
                    qVarA.d(bVar, objNewMessage);
                    if (bVar.d == 0) {
                        return objNewMessage;
                    }
                    throw ProtobufException.invalidEndTag();
                } catch (IOException e3) {
                    throw new RuntimeException("Reading from a byte array threw an IOException (should never happen).", e3);
                }
            } catch (ArrayIndexOutOfBoundsException e10) {
                throw new RuntimeException("Truncated.", ProtobufException.truncatedMessage(e10));
            }
        } catch (Exception e11) {
            throw new ProtobufDeserializationException("Protobuf deserialization failed: " + e11.getMessage(), e11);
        }
    }

    public static List p(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        Iterator it = arrayList.iterator();
        ArrayList<OTrackEvent> arrayList3 = null;
        while (it.hasNext()) {
            OTrackEvent oTrackEvent = (OTrackEvent) it.next();
            Uri uri = ba.a.f2644a;
            if (oTrackEvent == null || !"20200".equals(oTrackEvent.app_id)) {
                arrayList2.add(oTrackEvent);
            } else {
                if (arrayList3 == null) {
                    arrayList3 = new ArrayList();
                }
                arrayList3.add(oTrackEvent);
            }
        }
        if (arrayList3 != null && !arrayList3.isEmpty()) {
            v8.d.j("TrackHandlerDcsForwardHelper", "forwardAndRetainDrsEvents: forwardToDcs=" + arrayList3.size() + ", retainDrs=" + arrayList2.size() + ", total=" + arrayList.size());
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                v8.d.e("TrackHandlerDcsForwardHelper", "forwardToDcs: " + ((OTrackEvent) it2.next()).toSimpleString());
            }
            Uri uri2 = ba.a.f2644a;
            if (!arrayList3.isEmpty()) {
                v8.d.j("DcsEventForwarder", "forward: batch count=" + arrayList3.size());
                Context context = q8.a.f12647a;
                if (context == null) {
                    v8.d.k("DcsEventForwarder", "forward: context null, skip count=" + arrayList3.size());
                } else {
                    for (OTrackEvent oTrackEvent2 : arrayList3) {
                        try {
                            ContentValues contentValuesB = ba.a.b(oTrackEvent2);
                            if (contentValuesB.size() == 0) {
                                v8.d.k("DcsEventForwarder", "forwardOne: empty ContentValues, skip event=" + oTrackEvent2.toSimpleString());
                            } else if (ba.a.a(context, contentValuesB)) {
                                v8.d.j("DcsEventForwarder", "forwardOne: ok, " + oTrackEvent2.toSimpleString());
                            } else {
                                v8.d.k("DcsEventForwarder", "forwardOne: failed, " + oTrackEvent2.toSimpleString());
                            }
                        } catch (Throwable th) {
                            v8.d.d(5, "DcsEventForwarder", "forwardOne: error, " + oTrackEvent2.toSimpleString(), th);
                        }
                    }
                }
            }
        }
        return arrayList2;
    }

    public static byte[] p0(Message message) {
        if (message == null) {
            return null;
        }
        try {
            Class<?> cls = message.getClass();
            Set set = f3.d;
            return s.j(message, n1.f10138o.d(cls, true).a(), new io.protostuff.h(new byte[512], 0, 0));
        } catch (Exception e3) {
            throw new ProtobufSerializationException("Protobuf serialization failed: " + e3.getMessage(), e3);
        }
    }

    public static a9.b q(String str) {
        b9.e eVar;
        a9.b bVar;
        if (TextUtils.isEmpty(str) || (eVar = x8.b.c) == null || (bVar = (a9.b) eVar.f2641u.get(str)) == null) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j2 = bVar.f177e;
        boolean z10 = j2 <= 0 || jCurrentTimeMillis >= j2;
        long j3 = bVar.f178f;
        boolean z11 = j3 <= 0 || jCurrentTimeMillis < j3;
        if (z10 && z11) {
            return bVar;
        }
        return null;
    }

    public static int s(Context context, float f3) {
        int iRound = Math.round(f3);
        if (f12034m == null) {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f12034m = sparseIntArray;
            sparseIntArray.put(a8.e.x(R$attr.couiRoundCornerXS, context), context.getResources().getDimensionPixelSize(R$dimen.coui_round_corner_xs_radius_large_16_1));
            f12034m.put(a8.e.x(R$attr.couiRoundCornerS, context), context.getResources().getDimensionPixelSize(R$dimen.coui_round_corner_s_radius_large_16_1));
            f12034m.put(a8.e.x(R$attr.couiRoundCornerM, context), context.getResources().getDimensionPixelSize(R$dimen.coui_round_corner_m_radius_large_16_1));
            f12034m.put(a8.e.x(R$attr.couiRoundCornerL, context), context.getResources().getDimensionPixelSize(R$dimen.coui_round_corner_l_radius_large_16_1));
            f12034m.put(a8.e.x(R$attr.couiRoundCornerXL, context), context.getResources().getDimensionPixelSize(R$dimen.coui_round_corner_xl_radius_large_16_1));
            f12034m.put(a8.e.x(R$attr.couiRoundCornerXXL, context), context.getResources().getDimensionPixelSize(R$dimen.coui_round_corner_xxl_radius_large_16_1));
            f12034m.put(a8.e.x(R$attr.couiRoundCornerXXXL, context), context.getResources().getDimensionPixelSize(R$dimen.coui_round_corner_xxxl_radius_large_16_1));
            f12034m.put(a8.e.x(R$attr.couiRoundCornerXXXXL, context), context.getResources().getDimensionPixelSize(R$dimen.coui_round_corner_xxxxl_radius_large_16_1));
        }
        return f12034m.get(iRound, iRound);
    }

    public static int t() {
        if (f12033l == null) {
            f12033l = Integer.valueOf(s4.a.t());
        }
        if (s4.a.g(37, 1) && B()) {
            return 1;
        }
        return (s4.a.g(33, 34) && B()) ? 0 : -1;
    }

    public static int u(int i9, String str) {
        try {
            String str2 = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, str);
            if (str2 == null) {
                return i9;
            }
            String strTrim = str2.trim();
            return !strTrim.isEmpty() ? Integer.parseInt(strTrim) : i9;
        } catch (ClassNotFoundException e3) {
            e2.a.c("RoundCornerUtil", "Class not found:" + e3);
            return i9;
        } catch (IllegalAccessException e10) {
            e2.a.c("RoundCornerUtil", "Illegal access:" + e10);
            return i9;
        } catch (NoSuchMethodException e11) {
            e2.a.c("RoundCornerUtil", "Method not found:" + e11);
            return i9;
        } catch (NumberFormatException e12) {
            e2.a.c("RoundCornerUtil", "Illegal access:" + e12);
            return i9;
        } catch (InvocationTargetException e13) {
            e2.a.c("RoundCornerUtil", "Invocation target exception:" + e13);
            return i9;
        }
    }

    public static void w(String str, ArrayList arrayList) {
        String str2;
        if ("149700".equals(str) && !arrayList.isEmpty()) {
            try {
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                int i9 = 0;
                while (it.hasNext()) {
                    h9.c cVar = (h9.c) it.next();
                    if (cVar != null && (str2 = cVar.f9581h) != null && !str2.isEmpty()) {
                        if (cVar.f9577b != 865432) {
                            i9++;
                        } else {
                            arrayList2.add(str2);
                        }
                    }
                }
                if (arrayList2.isEmpty()) {
                    if (i9 > 0) {
                        v8.d.e("ReconciliationRecorder", "Reconciliation deletion skipped: all records belong to non-reconciliation eventCode under appId=" + str + ", batchSize=" + arrayList.size());
                        return;
                    }
                    return;
                }
                int size = arrayList2.size();
                String string = "";
                try {
                    string = arrayList2.subList(0, Math.min(3, size)).toString();
                } catch (Exception unused) {
                }
                v8.d.j("ReconciliationRecorder", "Reconciliation deletion requested after upload success, appId=" + str + ", batchSize=" + arrayList.size() + ", sequenceIdCount=" + size + ", skippedNonReconciliation=" + i9 + ", sample=" + string);
                fa.f fVarP = s4.a.p();
                if (fVarP != null) {
                    fVarP.p(arrayList2);
                    v8.d.j("ReconciliationRecorder", "Reconciliation deletion dispatched: count=" + arrayList2.size());
                }
            } catch (Exception e3) {
                v8.d.d(5, "ReconciliationRecorder", "Failed to remove uploaded reconciliation data", e3);
            }
        }
    }

    public static boolean z(String str) {
        return q(str) != null;
    }

    public abstract void G();

    public void H() {
    }

    public abstract boolean I(int i9, KeyEvent keyEvent);

    public boolean J(KeyEvent keyEvent) {
        return false;
    }

    public boolean K() {
        return false;
    }

    public abstract void b0(boolean z10);

    public abstract void c0(boolean z10);

    public abstract void d0();

    public abstract void f0(boolean z10);

    public abstract void g0(String str);

    public abstract void h0(CharSequence charSequence);

    public abstract void i0();

    public boolean j() {
        return false;
    }

    public g.a j0(aa.g gVar) {
        return null;
    }

    public abstract boolean k();

    public abstract void l(boolean z10);

    public abstract int r();

    public abstract Context v();

    public abstract void x();

    public boolean y() {
        return false;
    }
}
