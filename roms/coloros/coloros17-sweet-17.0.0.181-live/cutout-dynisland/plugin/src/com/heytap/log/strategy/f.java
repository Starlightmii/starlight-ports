package com.heytap.log.strategy;

import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.app.WallpaperColors;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.os.Bundle;
import android.text.NoCopySpan;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.text.style.ForegroundColorSpan;
import android.text.style.TextAppearanceSpan;
import android.util.ArrayMap;
import android.util.Log;
import android.view.SurfaceControl;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.animation.PathInterpolator;
import com.heytap.log.dto.TraceConfigDto;
import com.oplus.materialsdk.uxcolor.color.MaterialStyle;
import com.oplus.systemui.livealert.classic.origin.m;
import com.oplus.systemui.livealert.seedling.source.g;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.baseservice.keyguard.LockNtfMode;
import com.oplus.systemui.plugins.common.util.n;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.AbstractC0691xp;
import com.oplus.systemui.plugins.r8.C0161ep;
import com.oplus.systemui.plugins.r8.C0222h2;
import com.oplus.systemui.plugins.r8.C0574tk;
import com.oplus.systemui.plugins.r8.C0607up;
import com.oplus.systemui.plugins.r8.C0635vp;
import com.oplus.systemui.plugins.r8.C0663wp;
import com.oplus.systemui.plugins.r8.H6;
import com.oplus.systemui.plugins.r8.Hc;
import com.oplus.systemui.plugins.r8.Vg;
import com.oplus.systemui.plugins.r8.Ye;
import com.oplus.systemui.plugins.seedling.animatorscenes.AbstractC0751b;
import com.oplus.systemui.plugins.seedling.animatorscenes.AnimatorSceneType;
import com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.A;
import com.oplus.systemui.plugins.seedling.card.ui.view.CardBackgroundView;
import com.oplus.systemui.plugins.seedling.card.ui.view.CardView;
import com.oplus.systemui.plugins.seedling.card.ui.viewmodel.q;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.C0822a;
import com.oplus.systemui.plugins.seedling.engine.taskengine.h;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.B;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0828b;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0829c;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0830d;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0832f;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0833g;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0834h;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0835i;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0836j;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0837k;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0838l;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0840n;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0841o;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0842p;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0843q;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.D;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.E;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.G;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.H;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.I;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.InterfaceC0831e;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.InterfaceC0839m;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.J;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.K;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.L;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.M;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.N;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.O;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.P;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.Q;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.s;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.v;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.w;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.x;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.y;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.z;
import com.oplus.systemui.plugins.seedling.statemachine.i;
import com.oplus.systemui.plugins.seedling.util.l;
import com.oplus.systemui.plugins.shared.data.media.model.k;
import com.oplus.systemui.plugins.shared.data.media.model.r;
import com.oplus.systemui.plugins.shared.data.media.model.t;
import com.oplus.systemui.plugins.shared.data.media.model.u;
import com.oplus.systemui.plugins.shared.template.component.model.F;
import com.oplus.systemui.plugins.shared.template.component.model.PositionEnum;
import com.oplus.utrace.db.UTraceSQLiteHelperKt;
import com.oplus.utrace.lib.HLogConst;
import com.oplus.wrapper.app.ActivityTaskManager;
import com.oplus.wrapper.app.WindowConfiguration;
import com.oplus.wrapper.view.RemoteAnimationTarget;
import com.oplus.wrapper.view.ViewRootImpl;
import com.oplus.wrapper.view.WindowManager;
import com.oplus.wrapper.window.TransitionInfo;
import com.oplus.wrapper.window.WindowContainerToken;
import java.lang.reflect.Method;
import java.security.KeyStore;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {
    public static com.oplus.systemui.plugins.baseservice.e a;
    public static float b;
    public static Object c;
    public static Method d;
    public static Method e;
    public static int f;

    /* JADX WARN: Type inference failed for: r0v0, types: [com.oplus.systemui.plugins.r8.ge, java.lang.Object] */
    public static com.oplus.systemui.plugins.seedling.notification.rule.b A() {
        return (com.oplus.systemui.plugins.seedling.notification.rule.b) com.oplus.systemui.plugins.seedling.notification.rule.b.h.getValue();
    }

    public static final String B(k kVar) {
        String str;
        t tVar;
        String str2;
        t tVar2;
        Intrinsics.checkNotNullParameter(kVar, "<this>");
        String str3 = kVar.a;
        String str4 = "";
        u uVar = kVar.c;
        if (uVar == null || (tVar2 = uVar.a) == null || (str = tVar2.m) == null) {
            str = "";
        }
        if (uVar != null && (tVar = uVar.a) != null && (str2 = tVar.a) != null) {
            str4 = str2;
        }
        return str3 + "_" + str + "_" + str4;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0028  */
    /* JADX WARN: Code duplicated, block: B:18:0x0042  */
    public static final Pair C(long j, List list) {
        if (list == null || list.isEmpty()) {
            return new Pair(0L, -1);
        }
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (((r) it.next()).a > j) {
                return i == -1 ? new Pair(Long.valueOf(((r) list.get(H6.R(list))).a), Integer.valueOf(i)) : new Pair(Long.valueOf(((r) list.get(i)).a), Integer.valueOf(i));
            }
            i++;
        }
        i = -1;
        if (i == -1) {
        }
    }

    public static final ViewRootImpl D(View view) {
        if (view != null) {
            return new com.oplus.wrapper.view.View(view).getViewRootImpl();
        }
        return null;
    }

    public static float F(int i, int i2) {
        if (i2 > 0) {
            return i / i2;
        }
        return 0.0f;
    }

    public static final Bitmap G(Bitmap bitmap, float f2, int i, int i2) {
        Rect rect;
        if (bitmap.getWidth() <= 0 || bitmap.getHeight() <= 0 || i <= 0 || i2 <= 0) {
            o.j("Template", "BitmapUtil", AbstractC0517rj.k(com.heytap.log.a.n("Invalid data: source.width=", bitmap.getWidth(), bitmap.getHeight(), " source.height=", " width="), i, i2, ", height="), 8);
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        RectF rectF = new RectF(new Rect(0, 0, i, i2));
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawARGB(0, 0, 0, 0);
        canvas.drawRoundRect(rectF, f2, f2, paint);
        float f3 = i / i2;
        if (bitmap.getWidth() / bitmap.getHeight() > f3) {
            int height = (int) (bitmap.getHeight() * f3);
            int width = (bitmap.getWidth() - height) / 2;
            rect = new Rect(width, 0, height + width, bitmap.getHeight());
        } else {
            int width2 = (int) (bitmap.getWidth() / f3);
            int height2 = (bitmap.getHeight() - width2) / 2;
            rect = new Rect(0, height2, bitmap.getWidth(), width2 + height2);
        }
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, rect, rectF, paint);
        return bitmapCreateBitmap;
    }

    public static final Triple H(Context context, int i, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        int i2 = R.dimen.round_corner_radius_fluid_cloud;
        if (i == 1) {
            if (z) {
                i2 = R.dimen.round_corner_radius_notification_card;
            }
            return new Triple(Integer.valueOf(i), Float.valueOf(context.getResources().getDimension(i2)), Float.valueOf(1.1f));
        }
        if (i == 2) {
            return new Triple(Integer.valueOf(i), Float.valueOf(context.getResources().getDimension(z ? R.dimen.new_round_corner_radius_notif : R.dimen.new_round_corner_radius_statusbar)), Float.valueOf(3.0f));
        }
        if (!z) {
            i2 = R.dimen.round_corner_radius_fluid_cloud_lite;
        }
        return new Triple(Integer.valueOf(i), Float.valueOf(context.getResources().getDimension(i2)), Float.valueOf(0.0f));
    }

    public static final Object I(View view) {
        Intrinsics.checkNotNullParameter(CardView.class, "cls");
        Object parent = view.getParent();
        if (parent == null) {
            return null;
        }
        return CardView.class.isInstance(parent) ? parent : I((View) parent);
    }

    public static void J() {
        if (c == null) {
            try {
                Object objZ = o.z(new Object[0]);
                c = objZ;
                if (objZ != null) {
                    Class<?> cls = objZ.getClass();
                    Class cls2 = Integer.TYPE;
                    d = cls.getDeclaredMethod("SupressionGC", cls2, cls2);
                    e = c.getClass().getDeclaredMethod("DesupressionGC", cls2);
                }
            } catch (NoSuchMethodException unused) {
                o.i("getsOplusGcSupressionObj noSuchMethod ");
            } catch (Exception e2) {
                o.i("getsOplusGcSupressionObj error, " + e2.getMessage());
            }
        }
    }

    public static final boolean L(List list, List list2) {
        if (list == list2) {
            return true;
        }
        return Intrinsics.areEqual(list != null ? Integer.valueOf(list.size()) : null, list2 != null ? Integer.valueOf(list2.size()) : null) && Intrinsics.areEqual(list, list2);
    }

    public static F M(JSONObject jSONObject) {
        PositionEnum positionEnum;
        Object obj = null;
        o.d("Template", "MultiLightModelJsonParser", "parseFromJsonObject, str=" + jSONObject, null, 8);
        int iOptInt = jSONObject.optInt(UTraceSQLiteHelperKt.COL_TYPE);
        int i = 1;
        int i2 = (iOptInt == 0 || iOptInt == 1 || iOptInt == 3 || iOptInt == 2 || iOptInt == 4) ? iOptInt : -1;
        if (i2 == -1) {
            o.d("Template", "MultiLightModelJsonParser", "parseFromJsonObject, type is illegal", null, 8);
            return null;
        }
        int iOptInt2 = jSONObject.optInt("color", -1);
        Integer numValueOf = (!jSONObject.has("subColor") || jSONObject.isNull("subColor")) ? null : Integer.valueOf(jSONObject.optInt("subColor"));
        if (!jSONObject.has("pos") || jSONObject.isNull("pos")) {
            positionEnum = PositionEnum.DEFAULT;
        } else {
            int iOptInt3 = jSONObject.optInt("pos");
            PositionEnum.b.getClass();
            if (iOptInt3 == PositionEnum.LEFT.a() || iOptInt3 == PositionEnum.TOP.a() || iOptInt3 == PositionEnum.RIGHT.a() || iOptInt3 == PositionEnum.BOTTOM.a()) {
                for (Object obj2 : PositionEnum.k) {
                    if (((PositionEnum) obj2).a() == iOptInt3) {
                        obj = obj2;
                        break;
                    }
                }
                positionEnum = (PositionEnum) obj;
                if (positionEnum == null) {
                    positionEnum = PositionEnum.DEFAULT;
                }
            } else {
                positionEnum = PositionEnum.DEFAULT;
            }
        }
        PositionEnum positionEnum2 = positionEnum;
        boolean zOptBoolean = jSONObject.optBoolean("started", false);
        if (i2 != 0 && i2 != 3) {
            i = 0;
        }
        int iOptInt4 = jSONObject.optInt("repeat", i);
        String strOptString = jSONObject.optString("desc", "");
        String strOptString2 = jSONObject.optString("coeConfig", "");
        String strOptString3 = jSONObject.optString("bindBtn", "");
        Intrinsics.checkNotNull(strOptString);
        Intrinsics.checkNotNull(strOptString2);
        Intrinsics.checkNotNull(strOptString3);
        return new F(strOptString, i2, iOptInt2, numValueOf, positionEnum2, zOptBoolean, iOptInt4, strOptString2, strOptString3, 0.0f, 0.0f, 1536);
    }

    public static ArrayList N(String lightStr) {
        F fM;
        Intrinsics.checkNotNullParameter(lightStr, "lightStr");
        String string = StringsKt__StringsKt.trim((CharSequence) lightStr).toString();
        ArrayList arrayList = new ArrayList();
        if (string.length() == 0) {
            o.d("Template", "MultiLightModelJsonParser", "lightStr is empty", null, 8);
            return arrayList;
        }
        try {
            JSONArray jSONArray = new JSONArray(string);
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                Object objOpt = jSONArray.opt(i);
                if (objOpt != null && objOpt != JSONObject.NULL && (objOpt instanceof JSONObject) && (fM = M((JSONObject) objOpt)) != null) {
                    arrayList.add(fM);
                }
            }
            o.d("Template", "MultiLightModelJsonParser", "parse success modelList=" + arrayList, null, 8);
            return arrayList;
        } catch (JSONException e2) {
            o.h("Template", "MultiLightModelJsonParser", "parse failed: " + e2.getMessage(), e2);
            return arrayList;
        }
    }

    public static TraceConfigDto O(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!"enable_log_upload".equalsIgnoreCase(jSONObject.optString("action"))) {
                return null;
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("content");
            TraceConfigDto traceConfigDto = new TraceConfigDto();
            traceConfigDto.L(jSONObjectOptJSONObject.optInt("traceId"));
            traceConfigDto.G(jSONObjectOptJSONObject.optString("imei"));
            traceConfigDto.y(jSONObjectOptJSONObject.optString("openId"));
            traceConfigDto.u(jSONObjectOptJSONObject.optLong("beginTime"));
            traceConfigDto.z(jSONObjectOptJSONObject.optLong("endTime"));
            traceConfigDto.B(jSONObjectOptJSONObject.optInt("force"));
            traceConfigDto.M(jSONObjectOptJSONObject.optString(HLogConst.KEY_TRACE_PKG));
            traceConfigDto.E(jSONObjectOptJSONObject.optInt("level"));
            traceConfigDto.x(jSONObjectOptJSONObject.optInt("console"));
            traceConfigDto.F(jSONObjectOptJSONObject.optInt("maxLogSize"));
            traceConfigDto.K(jSONObjectOptJSONObject.optInt("configurationChecks"));
            traceConfigDto.H(jSONObjectOptJSONObject.optInt("configurationChecks"));
            traceConfigDto.I(jSONObjectOptJSONObject.optInt("nearxTraceSimpleRate"));
            traceConfigDto.D(jSONObjectOptJSONObject.optString("keyWords"));
            traceConfigDto.v(jSONObjectOptJSONObject.optString(HLogConst.KEY_BUSINESS));
            traceConfigDto.C(jSONObjectOptJSONObject.optInt("isUpload", 0));
            traceConfigDto.J(jSONObjectOptJSONObject.optInt("source"));
            return traceConfigDto;
        } catch (JSONException unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:168:0x058d A[PHI: r10 r17 r20 r21 r22 r23 r24 r25 r26 r27 r28 r29 r30 r31 r32 r33 r34 r35 r36 r37
      0x058d: PHI (r10v65 java.lang.String) = 
      (r10v3 java.lang.String)
      (r10v4 java.lang.String)
      (r10v5 java.lang.String)
      (r10v6 java.lang.String)
      (r10v7 java.lang.String)
      (r10v8 java.lang.String)
      (r10v9 java.lang.String)
      (r10v10 java.lang.String)
      (r10v11 java.lang.String)
      (r10v12 java.lang.String)
      (r10v13 java.lang.String)
      (r10v14 java.lang.String)
      (r10v15 java.lang.String)
      (r10v16 java.lang.String)
      (r10v17 java.lang.String)
      (r10v18 java.lang.String)
      (r10v19 java.lang.String)
      (r10v20 java.lang.String)
      (r10v21 java.lang.String)
      (r10v28 java.lang.String)
      (r10v31 java.lang.String)
      (r10v32 java.lang.String)
      (r10v33 java.lang.String)
      (r10v34 java.lang.String)
      (r10v35 java.lang.String)
      (r10v37 java.lang.String)
      (r10v66 java.lang.String)
     binds: [B:167:0x058b, B:163:0x056a, B:159:0x0549, B:155:0x0524, B:151:0x0501, B:147:0x04de, B:143:0x04bb, B:139:0x0498, B:136:0x0473, B:131:0x044c, B:128:0x0427, B:124:0x0400, B:120:0x03d9, B:116:0x03b2, B:112:0x038b, B:108:0x0364, B:104:0x033d, B:100:0x0316, B:96:0x02ef, B:83:0x027b, B:78:0x0252, B:74:0x022b, B:70:0x0204, B:66:0x01dd, B:34:0x0116, B:25:0x00cf, B:22:0x00b7] A[DONT_GENERATE, DONT_INLINE]
      0x058d: PHI (r17v64 java.lang.Object) = 
      (r17v2 java.lang.Object)
      (r17v4 java.lang.Object)
      (r17v6 java.lang.Object)
      (r17v8 java.lang.Object)
      (r17v10 java.lang.Object)
      (r17v12 java.lang.Object)
      (r17v14 java.lang.Object)
      (r17v16 java.lang.Object)
      (r17v18 java.lang.Object)
      (r17v20 java.lang.Object)
      (r17v22 java.lang.Object)
      (r17v24 java.lang.Object)
      (r17v26 java.lang.Object)
      (r17v28 java.lang.Object)
      (r17v30 java.lang.Object)
      (r17v32 java.lang.Object)
      (r17v34 java.lang.Object)
      (r17v36 java.lang.Object)
      (r17v38 java.lang.Object)
      (r17v42 java.lang.Object)
      (r17v44 java.lang.Object)
      (r17v45 java.lang.Object)
      (r17v46 java.lang.Object)
      (r17v49 java.lang.Object)
      (r17v57 java.lang.Object)
      (r17v61 java.lang.Object)
      (r17v66 java.lang.Object)
     binds: [B:167:0x058b, B:163:0x056a, B:159:0x0549, B:155:0x0524, B:151:0x0501, B:147:0x04de, B:143:0x04bb, B:139:0x0498, B:136:0x0473, B:131:0x044c, B:128:0x0427, B:124:0x0400, B:120:0x03d9, B:116:0x03b2, B:112:0x038b, B:108:0x0364, B:104:0x033d, B:100:0x0316, B:96:0x02ef, B:83:0x027b, B:78:0x0252, B:74:0x022b, B:70:0x0204, B:66:0x01dd, B:34:0x0116, B:25:0x00cf, B:22:0x00b7] A[DONT_GENERATE, DONT_INLINE]
      0x058d: PHI (r20v4 java.lang.Object) = 
      (r20v0 java.lang.Object)
      (r20v0 java.lang.Object)
      (r20v0 java.lang.Object)
      (r20v0 java.lang.Object)
      (r20v0 java.lang.Object)
      (r20v0 java.lang.Object)
      (r20v0 java.lang.Object)
      (r20v0 java.lang.Object)
      (r20v2 java.lang.Object)
      (r20v0 java.lang.Object)
      (r20v0 java.lang.Object)
      (r20v0 java.lang.Object)
      (r20v0 java.lang.Object)
      (r20v0 java.lang.Object)
      (r20v0 java.lang.Object)
      (r20v0 java.lang.Object)
      (r20v0 java.lang.Object)
      (r20v0 java.lang.Object)
      (r20v0 java.lang.Object)
      (r20v0 java.lang.Object)
      (r20v0 java.lang.Object)
      (r20v0 java.lang.Object)
      (r20v0 java.lang.Object)
      (r20v0 java.lang.Object)
      (r20v0 java.lang.Object)
      (r20v0 java.lang.Object)
      (r20v0 java.lang.Object)
     binds: [B:167:0x058b, B:163:0x056a, B:159:0x0549, B:155:0x0524, B:151:0x0501, B:147:0x04de, B:143:0x04bb, B:139:0x0498, B:136:0x0473, B:131:0x044c, B:128:0x0427, B:124:0x0400, B:120:0x03d9, B:116:0x03b2, B:112:0x038b, B:108:0x0364, B:104:0x033d, B:100:0x0316, B:96:0x02ef, B:83:0x027b, B:78:0x0252, B:74:0x022b, B:70:0x0204, B:66:0x01dd, B:34:0x0116, B:25:0x00cf, B:22:0x00b7] A[DONT_GENERATE, DONT_INLINE]
      0x058d: PHI (r21v4 java.lang.Object) = 
      (r21v0 java.lang.Object)
      (r21v0 java.lang.Object)
      (r21v0 java.lang.Object)
      (r21v0 java.lang.Object)
      (r21v0 java.lang.Object)
      (r21v0 java.lang.Object)
      (r21v0 java.lang.Object)
      (r21v0 java.lang.Object)
      (r21v0 java.lang.Object)
      (r21v0 java.lang.Object)
      (r21v2 java.lang.Object)
      (r21v0 java.lang.Object)
      (r21v0 java.lang.Object)
      (r21v0 java.lang.Object)
      (r21v0 java.lang.Object)
      (r21v0 java.lang.Object)
      (r21v0 java.lang.Object)
      (r21v0 java.lang.Object)
      (r21v0 java.lang.Object)
      (r21v0 java.lang.Object)
      (r21v0 java.lang.Object)
      (r21v0 java.lang.Object)
      (r21v0 java.lang.Object)
      (r21v0 java.lang.Object)
      (r21v0 java.lang.Object)
      (r21v0 java.lang.Object)
      (r21v0 java.lang.Object)
     binds: [B:167:0x058b, B:163:0x056a, B:159:0x0549, B:155:0x0524, B:151:0x0501, B:147:0x04de, B:143:0x04bb, B:139:0x0498, B:136:0x0473, B:131:0x044c, B:128:0x0427, B:124:0x0400, B:120:0x03d9, B:116:0x03b2, B:112:0x038b, B:108:0x0364, B:104:0x033d, B:100:0x0316, B:96:0x02ef, B:83:0x027b, B:78:0x0252, B:74:0x022b, B:70:0x0204, B:66:0x01dd, B:34:0x0116, B:25:0x00cf, B:22:0x00b7] A[DONT_GENERATE, DONT_INLINE]
      0x058d: PHI (r22v4 java.lang.Object) = 
      (r22v0 java.lang.Object)
      (r22v0 java.lang.Object)
      (r22v0 java.lang.Object)
      (r22v0 java.lang.Object)
      (r22v0 java.lang.Object)
      (r22v0 java.lang.Object)
      (r22v0 java.lang.Object)
      (r22v0 java.lang.Object)
      (r22v0 java.lang.Object)
      (r22v0 java.lang.Object)
      (r22v0 java.lang.Object)
      (r22v2 java.lang.Object)
      (r22v0 java.lang.Object)
      (r22v0 java.lang.Object)
      (r22v0 java.lang.Object)
      (r22v0 java.lang.Object)
      (r22v0 java.lang.Object)
      (r22v0 java.lang.Object)
      (r22v0 java.lang.Object)
      (r22v0 java.lang.Object)
      (r22v0 java.lang.Object)
      (r22v0 java.lang.Object)
      (r22v0 java.lang.Object)
      (r22v0 java.lang.Object)
      (r22v0 java.lang.Object)
      (r22v0 java.lang.Object)
      (r22v0 java.lang.Object)
     binds: [B:167:0x058b, B:163:0x056a, B:159:0x0549, B:155:0x0524, B:151:0x0501, B:147:0x04de, B:143:0x04bb, B:139:0x0498, B:136:0x0473, B:131:0x044c, B:128:0x0427, B:124:0x0400, B:120:0x03d9, B:116:0x03b2, B:112:0x038b, B:108:0x0364, B:104:0x033d, B:100:0x0316, B:96:0x02ef, B:83:0x027b, B:78:0x0252, B:74:0x022b, B:70:0x0204, B:66:0x01dd, B:34:0x0116, B:25:0x00cf, B:22:0x00b7] A[DONT_GENERATE, DONT_INLINE]
      0x058d: PHI (r23v4 java.lang.Object) = 
      (r23v0 java.lang.Object)
      (r23v0 java.lang.Object)
      (r23v0 java.lang.Object)
      (r23v0 java.lang.Object)
      (r23v0 java.lang.Object)
      (r23v0 java.lang.Object)
      (r23v0 java.lang.Object)
      (r23v0 java.lang.Object)
      (r23v0 java.lang.Object)
      (r23v0 java.lang.Object)
      (r23v0 java.lang.Object)
      (r23v0 java.lang.Object)
      (r23v2 java.lang.Object)
      (r23v0 java.lang.Object)
      (r23v0 java.lang.Object)
      (r23v0 java.lang.Object)
      (r23v0 java.lang.Object)
      (r23v0 java.lang.Object)
      (r23v0 java.lang.Object)
      (r23v0 java.lang.Object)
      (r23v0 java.lang.Object)
      (r23v0 java.lang.Object)
      (r23v0 java.lang.Object)
      (r23v0 java.lang.Object)
      (r23v0 java.lang.Object)
      (r23v0 java.lang.Object)
      (r23v0 java.lang.Object)
     binds: [B:167:0x058b, B:163:0x056a, B:159:0x0549, B:155:0x0524, B:151:0x0501, B:147:0x04de, B:143:0x04bb, B:139:0x0498, B:136:0x0473, B:131:0x044c, B:128:0x0427, B:124:0x0400, B:120:0x03d9, B:116:0x03b2, B:112:0x038b, B:108:0x0364, B:104:0x033d, B:100:0x0316, B:96:0x02ef, B:83:0x027b, B:78:0x0252, B:74:0x022b, B:70:0x0204, B:66:0x01dd, B:34:0x0116, B:25:0x00cf, B:22:0x00b7] A[DONT_GENERATE, DONT_INLINE]
      0x058d: PHI (r24v4 java.lang.Object) = 
      (r24v0 java.lang.Object)
      (r24v0 java.lang.Object)
      (r24v0 java.lang.Object)
      (r24v0 java.lang.Object)
      (r24v0 java.lang.Object)
      (r24v0 java.lang.Object)
      (r24v0 java.lang.Object)
      (r24v0 java.lang.Object)
      (r24v0 java.lang.Object)
      (r24v0 java.lang.Object)
      (r24v0 java.lang.Object)
      (r24v0 java.lang.Object)
      (r24v0 java.lang.Object)
      (r24v2 java.lang.Object)
      (r24v0 java.lang.Object)
      (r24v0 java.lang.Object)
      (r24v0 java.lang.Object)
      (r24v0 java.lang.Object)
      (r24v0 java.lang.Object)
      (r24v0 java.lang.Object)
      (r24v0 java.lang.Object)
      (r24v0 java.lang.Object)
      (r24v0 java.lang.Object)
      (r24v0 java.lang.Object)
      (r24v0 java.lang.Object)
      (r24v0 java.lang.Object)
      (r24v0 java.lang.Object)
     binds: [B:167:0x058b, B:163:0x056a, B:159:0x0549, B:155:0x0524, B:151:0x0501, B:147:0x04de, B:143:0x04bb, B:139:0x0498, B:136:0x0473, B:131:0x044c, B:128:0x0427, B:124:0x0400, B:120:0x03d9, B:116:0x03b2, B:112:0x038b, B:108:0x0364, B:104:0x033d, B:100:0x0316, B:96:0x02ef, B:83:0x027b, B:78:0x0252, B:74:0x022b, B:70:0x0204, B:66:0x01dd, B:34:0x0116, B:25:0x00cf, B:22:0x00b7] A[DONT_GENERATE, DONT_INLINE]
      0x058d: PHI (r25v4 java.lang.Object) = 
      (r25v0 java.lang.Object)
      (r25v0 java.lang.Object)
      (r25v0 java.lang.Object)
      (r25v0 java.lang.Object)
      (r25v0 java.lang.Object)
      (r25v0 java.lang.Object)
      (r25v0 java.lang.Object)
      (r25v0 java.lang.Object)
      (r25v0 java.lang.Object)
      (r25v0 java.lang.Object)
      (r25v0 java.lang.Object)
      (r25v0 java.lang.Object)
      (r25v0 java.lang.Object)
      (r25v0 java.lang.Object)
      (r25v2 java.lang.Object)
      (r25v0 java.lang.Object)
      (r25v0 java.lang.Object)
      (r25v0 java.lang.Object)
      (r25v0 java.lang.Object)
      (r25v0 java.lang.Object)
      (r25v0 java.lang.Object)
      (r25v0 java.lang.Object)
      (r25v0 java.lang.Object)
      (r25v0 java.lang.Object)
      (r25v0 java.lang.Object)
      (r25v0 java.lang.Object)
      (r25v0 java.lang.Object)
     binds: [B:167:0x058b, B:163:0x056a, B:159:0x0549, B:155:0x0524, B:151:0x0501, B:147:0x04de, B:143:0x04bb, B:139:0x0498, B:136:0x0473, B:131:0x044c, B:128:0x0427, B:124:0x0400, B:120:0x03d9, B:116:0x03b2, B:112:0x038b, B:108:0x0364, B:104:0x033d, B:100:0x0316, B:96:0x02ef, B:83:0x027b, B:78:0x0252, B:74:0x022b, B:70:0x0204, B:66:0x01dd, B:34:0x0116, B:25:0x00cf, B:22:0x00b7] A[DONT_GENERATE, DONT_INLINE]
      0x058d: PHI (r26v4 java.lang.Object) = 
      (r26v0 java.lang.Object)
      (r26v0 java.lang.Object)
      (r26v0 java.lang.Object)
      (r26v0 java.lang.Object)
      (r26v0 java.lang.Object)
      (r26v0 java.lang.Object)
      (r26v0 java.lang.Object)
      (r26v0 java.lang.Object)
      (r26v0 java.lang.Object)
      (r26v0 java.lang.Object)
      (r26v0 java.lang.Object)
      (r26v0 java.lang.Object)
      (r26v0 java.lang.Object)
      (r26v0 java.lang.Object)
      (r26v0 java.lang.Object)
      (r26v2 java.lang.Object)
      (r26v0 java.lang.Object)
      (r26v0 java.lang.Object)
      (r26v0 java.lang.Object)
      (r26v0 java.lang.Object)
      (r26v0 java.lang.Object)
      (r26v0 java.lang.Object)
      (r26v0 java.lang.Object)
      (r26v0 java.lang.Object)
      (r26v0 java.lang.Object)
      (r26v0 java.lang.Object)
      (r26v0 java.lang.Object)
     binds: [B:167:0x058b, B:163:0x056a, B:159:0x0549, B:155:0x0524, B:151:0x0501, B:147:0x04de, B:143:0x04bb, B:139:0x0498, B:136:0x0473, B:131:0x044c, B:128:0x0427, B:124:0x0400, B:120:0x03d9, B:116:0x03b2, B:112:0x038b, B:108:0x0364, B:104:0x033d, B:100:0x0316, B:96:0x02ef, B:83:0x027b, B:78:0x0252, B:74:0x022b, B:70:0x0204, B:66:0x01dd, B:34:0x0116, B:25:0x00cf, B:22:0x00b7] A[DONT_GENERATE, DONT_INLINE]
      0x058d: PHI (r27v4 java.lang.Object) = 
      (r27v0 java.lang.Object)
      (r27v0 java.lang.Object)
      (r27v0 java.lang.Object)
      (r27v0 java.lang.Object)
      (r27v0 java.lang.Object)
      (r27v0 java.lang.Object)
      (r27v0 java.lang.Object)
      (r27v0 java.lang.Object)
      (r27v0 java.lang.Object)
      (r27v0 java.lang.Object)
      (r27v0 java.lang.Object)
      (r27v0 java.lang.Object)
      (r27v0 java.lang.Object)
      (r27v0 java.lang.Object)
      (r27v0 java.lang.Object)
      (r27v0 java.lang.Object)
      (r27v2 java.lang.Object)
      (r27v0 java.lang.Object)
      (r27v0 java.lang.Object)
      (r27v0 java.lang.Object)
      (r27v0 java.lang.Object)
      (r27v0 java.lang.Object)
      (r27v0 java.lang.Object)
      (r27v0 java.lang.Object)
      (r27v0 java.lang.Object)
      (r27v0 java.lang.Object)
      (r27v0 java.lang.Object)
     binds: [B:167:0x058b, B:163:0x056a, B:159:0x0549, B:155:0x0524, B:151:0x0501, B:147:0x04de, B:143:0x04bb, B:139:0x0498, B:136:0x0473, B:131:0x044c, B:128:0x0427, B:124:0x0400, B:120:0x03d9, B:116:0x03b2, B:112:0x038b, B:108:0x0364, B:104:0x033d, B:100:0x0316, B:96:0x02ef, B:83:0x027b, B:78:0x0252, B:74:0x022b, B:70:0x0204, B:66:0x01dd, B:34:0x0116, B:25:0x00cf, B:22:0x00b7] A[DONT_GENERATE, DONT_INLINE]
      0x058d: PHI (r28v4 java.lang.Object) = 
      (r28v0 java.lang.Object)
      (r28v0 java.lang.Object)
      (r28v0 java.lang.Object)
      (r28v0 java.lang.Object)
      (r28v0 java.lang.Object)
      (r28v0 java.lang.Object)
      (r28v0 java.lang.Object)
      (r28v0 java.lang.Object)
      (r28v0 java.lang.Object)
      (r28v0 java.lang.Object)
      (r28v0 java.lang.Object)
      (r28v0 java.lang.Object)
      (r28v0 java.lang.Object)
      (r28v0 java.lang.Object)
      (r28v0 java.lang.Object)
      (r28v0 java.lang.Object)
      (r28v0 java.lang.Object)
      (r28v2 java.lang.Object)
      (r28v0 java.lang.Object)
      (r28v0 java.lang.Object)
      (r28v0 java.lang.Object)
      (r28v0 java.lang.Object)
      (r28v0 java.lang.Object)
      (r28v0 java.lang.Object)
      (r28v0 java.lang.Object)
      (r28v0 java.lang.Object)
      (r28v0 java.lang.Object)
     binds: [B:167:0x058b, B:163:0x056a, B:159:0x0549, B:155:0x0524, B:151:0x0501, B:147:0x04de, B:143:0x04bb, B:139:0x0498, B:136:0x0473, B:131:0x044c, B:128:0x0427, B:124:0x0400, B:120:0x03d9, B:116:0x03b2, B:112:0x038b, B:108:0x0364, B:104:0x033d, B:100:0x0316, B:96:0x02ef, B:83:0x027b, B:78:0x0252, B:74:0x022b, B:70:0x0204, B:66:0x01dd, B:34:0x0116, B:25:0x00cf, B:22:0x00b7] A[DONT_GENERATE, DONT_INLINE]
      0x058d: PHI (r29v4 java.lang.Object) = 
      (r29v0 java.lang.Object)
      (r29v0 java.lang.Object)
      (r29v0 java.lang.Object)
      (r29v0 java.lang.Object)
      (r29v0 java.lang.Object)
      (r29v0 java.lang.Object)
      (r29v0 java.lang.Object)
      (r29v0 java.lang.Object)
      (r29v0 java.lang.Object)
      (r29v0 java.lang.Object)
      (r29v0 java.lang.Object)
      (r29v0 java.lang.Object)
      (r29v0 java.lang.Object)
      (r29v0 java.lang.Object)
      (r29v0 java.lang.Object)
      (r29v0 java.lang.Object)
      (r29v0 java.lang.Object)
      (r29v0 java.lang.Object)
      (r29v2 java.lang.Object)
      (r29v0 java.lang.Object)
      (r29v0 java.lang.Object)
      (r29v0 java.lang.Object)
      (r29v0 java.lang.Object)
      (r29v0 java.lang.Object)
      (r29v0 java.lang.Object)
      (r29v0 java.lang.Object)
      (r29v0 java.lang.Object)
     binds: [B:167:0x058b, B:163:0x056a, B:159:0x0549, B:155:0x0524, B:151:0x0501, B:147:0x04de, B:143:0x04bb, B:139:0x0498, B:136:0x0473, B:131:0x044c, B:128:0x0427, B:124:0x0400, B:120:0x03d9, B:116:0x03b2, B:112:0x038b, B:108:0x0364, B:104:0x033d, B:100:0x0316, B:96:0x02ef, B:83:0x027b, B:78:0x0252, B:74:0x022b, B:70:0x0204, B:66:0x01dd, B:34:0x0116, B:25:0x00cf, B:22:0x00b7] A[DONT_GENERATE, DONT_INLINE]
      0x058d: PHI (r30v5 java.lang.Object) = 
      (r30v0 java.lang.Object)
      (r30v0 java.lang.Object)
      (r30v0 java.lang.Object)
      (r30v0 java.lang.Object)
      (r30v0 java.lang.Object)
      (r30v0 java.lang.Object)
      (r30v0 java.lang.Object)
      (r30v0 java.lang.Object)
      (r30v0 java.lang.Object)
      (r30v0 java.lang.Object)
      (r30v0 java.lang.Object)
      (r30v0 java.lang.Object)
      (r30v0 java.lang.Object)
      (r30v0 java.lang.Object)
      (r30v0 java.lang.Object)
      (r30v0 java.lang.Object)
      (r30v0 java.lang.Object)
      (r30v0 java.lang.Object)
      (r30v0 java.lang.Object)
      (r30v3 java.lang.Object)
      (r30v0 java.lang.Object)
      (r30v0 java.lang.Object)
      (r30v0 java.lang.Object)
      (r30v0 java.lang.Object)
      (r30v0 java.lang.Object)
      (r30v0 java.lang.Object)
      (r30v0 java.lang.Object)
     binds: [B:167:0x058b, B:163:0x056a, B:159:0x0549, B:155:0x0524, B:151:0x0501, B:147:0x04de, B:143:0x04bb, B:139:0x0498, B:136:0x0473, B:131:0x044c, B:128:0x0427, B:124:0x0400, B:120:0x03d9, B:116:0x03b2, B:112:0x038b, B:108:0x0364, B:104:0x033d, B:100:0x0316, B:96:0x02ef, B:83:0x027b, B:78:0x0252, B:74:0x022b, B:70:0x0204, B:66:0x01dd, B:34:0x0116, B:25:0x00cf, B:22:0x00b7] A[DONT_GENERATE, DONT_INLINE]
      0x058d: PHI (r31v6 java.lang.Object) = 
      (r31v0 java.lang.Object)
      (r31v0 java.lang.Object)
      (r31v0 java.lang.Object)
      (r31v0 java.lang.Object)
      (r31v0 java.lang.Object)
      (r31v0 java.lang.Object)
      (r31v0 java.lang.Object)
      (r31v0 java.lang.Object)
      (r31v0 java.lang.Object)
      (r31v0 java.lang.Object)
      (r31v0 java.lang.Object)
      (r31v0 java.lang.Object)
      (r31v0 java.lang.Object)
      (r31v0 java.lang.Object)
      (r31v0 java.lang.Object)
      (r31v0 java.lang.Object)
      (r31v0 java.lang.Object)
      (r31v0 java.lang.Object)
      (r31v0 java.lang.Object)
      (r31v4 java.lang.Object)
      (r31v0 java.lang.Object)
      (r31v0 java.lang.Object)
      (r31v0 java.lang.Object)
      (r31v0 java.lang.Object)
      (r31v0 java.lang.Object)
      (r31v0 java.lang.Object)
      (r31v0 java.lang.Object)
     binds: [B:167:0x058b, B:163:0x056a, B:159:0x0549, B:155:0x0524, B:151:0x0501, B:147:0x04de, B:143:0x04bb, B:139:0x0498, B:136:0x0473, B:131:0x044c, B:128:0x0427, B:124:0x0400, B:120:0x03d9, B:116:0x03b2, B:112:0x038b, B:108:0x0364, B:104:0x033d, B:100:0x0316, B:96:0x02ef, B:83:0x027b, B:78:0x0252, B:74:0x022b, B:70:0x0204, B:66:0x01dd, B:34:0x0116, B:25:0x00cf, B:22:0x00b7] A[DONT_GENERATE, DONT_INLINE]
      0x058d: PHI (r32v35 java.lang.String) = 
      (r32v1 java.lang.String)
      (r32v2 java.lang.String)
      (r32v3 java.lang.String)
      (r32v4 java.lang.String)
      (r32v5 java.lang.String)
      (r32v6 java.lang.String)
      (r32v7 java.lang.String)
      (r32v8 java.lang.String)
      (r32v9 java.lang.String)
      (r32v10 java.lang.String)
      (r32v11 java.lang.String)
      (r32v12 java.lang.String)
      (r32v13 java.lang.String)
      (r32v14 java.lang.String)
      (r32v15 java.lang.String)
      (r32v16 java.lang.String)
      (r32v17 java.lang.String)
      (r32v18 java.lang.String)
      (r32v19 java.lang.String)
      (r32v23 java.lang.String)
      (r32v26 java.lang.String)
      (r32v27 java.lang.String)
      (r32v28 java.lang.String)
      (r32v29 java.lang.String)
      (r32v30 java.lang.String)
      (r32v32 java.lang.String)
      (r32v36 java.lang.String)
     binds: [B:167:0x058b, B:163:0x056a, B:159:0x0549, B:155:0x0524, B:151:0x0501, B:147:0x04de, B:143:0x04bb, B:139:0x0498, B:136:0x0473, B:131:0x044c, B:128:0x0427, B:124:0x0400, B:120:0x03d9, B:116:0x03b2, B:112:0x038b, B:108:0x0364, B:104:0x033d, B:100:0x0316, B:96:0x02ef, B:83:0x027b, B:78:0x0252, B:74:0x022b, B:70:0x0204, B:66:0x01dd, B:34:0x0116, B:25:0x00cf, B:22:0x00b7] A[DONT_GENERATE, DONT_INLINE]
      0x058d: PHI (r33v6 java.lang.Object) = 
      (r33v0 java.lang.Object)
      (r33v0 java.lang.Object)
      (r33v0 java.lang.Object)
      (r33v0 java.lang.Object)
      (r33v0 java.lang.Object)
      (r33v0 java.lang.Object)
      (r33v0 java.lang.Object)
      (r33v0 java.lang.Object)
      (r33v0 java.lang.Object)
      (r33v0 java.lang.Object)
      (r33v0 java.lang.Object)
      (r33v0 java.lang.Object)
      (r33v0 java.lang.Object)
      (r33v0 java.lang.Object)
      (r33v0 java.lang.Object)
      (r33v0 java.lang.Object)
      (r33v0 java.lang.Object)
      (r33v0 java.lang.Object)
      (r33v0 java.lang.Object)
      (r33v0 java.lang.Object)
      (r33v3 java.lang.Object)
      (r33v0 java.lang.Object)
      (r33v0 java.lang.Object)
      (r33v0 java.lang.Object)
      (r33v0 java.lang.Object)
      (r33v0 java.lang.Object)
      (r33v0 java.lang.Object)
     binds: [B:167:0x058b, B:163:0x056a, B:159:0x0549, B:155:0x0524, B:151:0x0501, B:147:0x04de, B:143:0x04bb, B:139:0x0498, B:136:0x0473, B:131:0x044c, B:128:0x0427, B:124:0x0400, B:120:0x03d9, B:116:0x03b2, B:112:0x038b, B:108:0x0364, B:104:0x033d, B:100:0x0316, B:96:0x02ef, B:83:0x027b, B:78:0x0252, B:74:0x022b, B:70:0x0204, B:66:0x01dd, B:34:0x0116, B:25:0x00cf, B:22:0x00b7] A[DONT_GENERATE, DONT_INLINE]
      0x058d: PHI (r34v6 java.lang.Object) = 
      (r34v0 java.lang.Object)
      (r34v0 java.lang.Object)
      (r34v0 java.lang.Object)
      (r34v0 java.lang.Object)
      (r34v0 java.lang.Object)
      (r34v0 java.lang.Object)
      (r34v0 java.lang.Object)
      (r34v0 java.lang.Object)
      (r34v0 java.lang.Object)
      (r34v0 java.lang.Object)
      (r34v0 java.lang.Object)
      (r34v0 java.lang.Object)
      (r34v0 java.lang.Object)
      (r34v0 java.lang.Object)
      (r34v0 java.lang.Object)
      (r34v0 java.lang.Object)
      (r34v0 java.lang.Object)
      (r34v0 java.lang.Object)
      (r34v0 java.lang.Object)
      (r34v0 java.lang.Object)
      (r34v0 java.lang.Object)
      (r34v3 java.lang.Object)
      (r34v0 java.lang.Object)
      (r34v0 java.lang.Object)
      (r34v0 java.lang.Object)
      (r34v0 java.lang.Object)
      (r34v0 java.lang.Object)
     binds: [B:167:0x058b, B:163:0x056a, B:159:0x0549, B:155:0x0524, B:151:0x0501, B:147:0x04de, B:143:0x04bb, B:139:0x0498, B:136:0x0473, B:131:0x044c, B:128:0x0427, B:124:0x0400, B:120:0x03d9, B:116:0x03b2, B:112:0x038b, B:108:0x0364, B:104:0x033d, B:100:0x0316, B:96:0x02ef, B:83:0x027b, B:78:0x0252, B:74:0x022b, B:70:0x0204, B:66:0x01dd, B:34:0x0116, B:25:0x00cf, B:22:0x00b7] A[DONT_GENERATE, DONT_INLINE]
      0x058d: PHI (r35v6 java.lang.Object) = 
      (r35v0 java.lang.Object)
      (r35v0 java.lang.Object)
      (r35v0 java.lang.Object)
      (r35v0 java.lang.Object)
      (r35v0 java.lang.Object)
      (r35v0 java.lang.Object)
      (r35v0 java.lang.Object)
      (r35v0 java.lang.Object)
      (r35v0 java.lang.Object)
      (r35v0 java.lang.Object)
      (r35v0 java.lang.Object)
      (r35v0 java.lang.Object)
      (r35v0 java.lang.Object)
      (r35v0 java.lang.Object)
      (r35v0 java.lang.Object)
      (r35v0 java.lang.Object)
      (r35v0 java.lang.Object)
      (r35v0 java.lang.Object)
      (r35v0 java.lang.Object)
      (r35v0 java.lang.Object)
      (r35v0 java.lang.Object)
      (r35v0 java.lang.Object)
      (r35v3 java.lang.Object)
      (r35v0 java.lang.Object)
      (r35v0 java.lang.Object)
      (r35v0 java.lang.Object)
      (r35v0 java.lang.Object)
     binds: [B:167:0x058b, B:163:0x056a, B:159:0x0549, B:155:0x0524, B:151:0x0501, B:147:0x04de, B:143:0x04bb, B:139:0x0498, B:136:0x0473, B:131:0x044c, B:128:0x0427, B:124:0x0400, B:120:0x03d9, B:116:0x03b2, B:112:0x038b, B:108:0x0364, B:104:0x033d, B:100:0x0316, B:96:0x02ef, B:83:0x027b, B:78:0x0252, B:74:0x022b, B:70:0x0204, B:66:0x01dd, B:34:0x0116, B:25:0x00cf, B:22:0x00b7] A[DONT_GENERATE, DONT_INLINE]
      0x058d: PHI (r36v32 java.lang.Object) = 
      (r36v1 java.lang.Object)
      (r36v2 java.lang.Object)
      (r36v3 java.lang.Object)
      (r36v4 java.lang.Object)
      (r36v5 java.lang.Object)
      (r36v6 java.lang.Object)
      (r36v7 java.lang.Object)
      (r36v8 java.lang.Object)
      (r36v9 java.lang.Object)
      (r36v10 java.lang.Object)
      (r36v11 java.lang.Object)
      (r36v12 java.lang.Object)
      (r36v13 java.lang.Object)
      (r36v14 java.lang.Object)
      (r36v15 java.lang.Object)
      (r36v16 java.lang.Object)
      (r36v17 java.lang.Object)
      (r36v18 java.lang.Object)
      (r36v19 java.lang.Object)
      (r36v22 java.lang.Object)
      (r36v23 java.lang.Object)
      (r36v24 java.lang.Object)
      (r36v25 java.lang.Object)
      (r36v26 java.lang.Object)
      (r36v27 java.lang.Object)
      (r36v29 java.lang.Object)
      (r36v33 java.lang.Object)
     binds: [B:167:0x058b, B:163:0x056a, B:159:0x0549, B:155:0x0524, B:151:0x0501, B:147:0x04de, B:143:0x04bb, B:139:0x0498, B:136:0x0473, B:131:0x044c, B:128:0x0427, B:124:0x0400, B:120:0x03d9, B:116:0x03b2, B:112:0x038b, B:108:0x0364, B:104:0x033d, B:100:0x0316, B:96:0x02ef, B:83:0x027b, B:78:0x0252, B:74:0x022b, B:70:0x0204, B:66:0x01dd, B:34:0x0116, B:25:0x00cf, B:22:0x00b7] A[DONT_GENERATE, DONT_INLINE]
      0x058d: PHI (r37v49 java.lang.Object) = 
      (r37v0 java.lang.Object)
      (r37v1 java.lang.Object)
      (r37v2 java.lang.Object)
      (r37v3 java.lang.Object)
      (r37v4 java.lang.Object)
      (r37v5 java.lang.Object)
      (r37v6 java.lang.Object)
      (r37v7 java.lang.Object)
      (r37v8 java.lang.Object)
      (r37v9 java.lang.Object)
      (r37v10 java.lang.Object)
      (r37v11 java.lang.Object)
      (r37v12 java.lang.Object)
      (r37v13 java.lang.Object)
      (r37v14 java.lang.Object)
      (r37v15 java.lang.Object)
      (r37v16 java.lang.Object)
      (r37v17 java.lang.Object)
      (r37v18 java.lang.Object)
      (r37v22 java.lang.Object)
      (r37v24 java.lang.Object)
      (r37v25 java.lang.Object)
      (r37v26 java.lang.Object)
      (r37v27 java.lang.Object)
      (r37v35 java.lang.Object)
      (r37v40 java.lang.Object)
      (r37v50 java.lang.Object)
     binds: [B:167:0x058b, B:163:0x056a, B:159:0x0549, B:155:0x0524, B:151:0x0501, B:147:0x04de, B:143:0x04bb, B:139:0x0498, B:136:0x0473, B:131:0x044c, B:128:0x0427, B:124:0x0400, B:120:0x03d9, B:116:0x03b2, B:112:0x038b, B:108:0x0364, B:104:0x033d, B:100:0x0316, B:96:0x02ef, B:83:0x027b, B:78:0x0252, B:74:0x022b, B:70:0x0204, B:66:0x01dd, B:34:0x0116, B:25:0x00cf, B:22:0x00b7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:16:0x003c  */
    /* JADX WARN: Code duplicated, block: B:226:0x0648  */
    /* JADX WARN: Code duplicated, block: B:227:0x0657  */
    /* JADX WARN: Code duplicated, block: B:229:0x065d  */
    /* JADX WARN: Code duplicated, block: B:234:0x0666  */
    /* JADX WARN: Code duplicated, block: B:249:0x069c  */
    /* JADX WARN: Code duplicated, block: B:275:0x0735  */
    /* JADX WARN: Code duplicated, block: B:279:0x0742  */
    /* JADX WARN: Code duplicated, block: B:284:0x0750  */
    /* JADX WARN: Code duplicated, block: B:287:0x0758  */
    /* JADX WARN: Code duplicated, block: B:290:0x0760  */
    /* JADX WARN: Code duplicated, block: B:295:0x076e  */
    /* JADX WARN: Code duplicated, block: B:298:0x0778  */
    /* JADX WARN: Code duplicated, block: B:300:0x077e  */
    /* JADX WARN: Code duplicated, block: B:303:0x0788  */
    /* JADX WARN: Code duplicated, block: B:308:0x07b3  */
    /* JADX WARN: Code duplicated, block: B:309:0x07bc  */
    /* JADX WARN: Code duplicated, block: B:312:0x0800  */
    /* JADX WARN: Code duplicated, block: B:315:0x080c  */
    /* JADX WARN: Code duplicated, block: B:318:0x0818  */
    /* JADX WARN: Code duplicated, block: B:321:0x0824  */
    /* JADX WARN: Code duplicated, block: B:324:0x0830  */
    /* JADX WARN: Code duplicated, block: B:327:0x083c  */
    /* JADX WARN: Code duplicated, block: B:332:0x0887  */
    /* JADX WARN: Code duplicated, block: B:335:0x0893  */
    /* JADX WARN: Code duplicated, block: B:339:0x08a3  */
    /* JADX WARN: Code duplicated, block: B:342:0x08af  */
    /* JADX WARN: Code duplicated, block: B:345:0x08bb  */
    /* JADX WARN: Code duplicated, block: B:348:0x08c7  */
    /* JADX WARN: Code duplicated, block: B:351:0x08d3  */
    /* JADX WARN: Code duplicated, block: B:354:0x08df  */
    /* JADX WARN: Code duplicated, block: B:357:0x08eb  */
    /* JADX WARN: Code duplicated, block: B:360:0x08f7  */
    /* JADX WARN: Code duplicated, block: B:363:0x0903  */
    /* JADX WARN: Code duplicated, block: B:366:0x090f  */
    /* JADX WARN: Code duplicated, block: B:369:0x091b  */
    /* JADX WARN: Code duplicated, block: B:374:0x0981  */
    /* JADX WARN: Code duplicated, block: B:377:0x098d  */
    /* JADX WARN: Code duplicated, block: B:380:0x0999  */
    /* JADX WARN: Code duplicated, block: B:383:0x09a5  */
    /* JADX WARN: Code duplicated, block: B:386:0x09b0  */
    /* JADX WARN: Code duplicated, block: B:391:0x0a12  */
    public static void P(com.oplus.systemui.plugins.seedling.statemachine.event.c event) {
        boolean z;
        String str;
        String str2;
        Object obj;
        Object obj2;
        Object obj3;
        C0822a event2;
        Object obj4;
        boolean z2;
        String str3;
        Object obj5;
        Object obj6;
        boolean z3;
        boolean z4;
        com.oplus.systemui.plugins.seedling.statemachine.event.a aVar;
        x xVar;
        Object obj7;
        boolean z5;
        q qVarY;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(event, "event");
        String event3 = event.d;
        boolean zAreEqual = Intrinsics.areEqual(event3, "EVENT_DATA_CAPSULE");
        x xVar2 = event.e;
        if (!zAreEqual || Intrinsics.areEqual(i.b(), "START_STATE") || Intrinsics.areEqual(i.b(), "CAPSULE_STATE")) {
            z = true;
        } else {
            com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o oVar = xVar2 instanceof com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o ? (com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o) xVar2 : null;
            if (oVar != null ? oVar.d : false) {
                z = true;
            } else {
                n.a(new com.oplus.systemui.plugins.seedling.data.interactor.a(7, event));
                z = false;
            }
        }
        if (z) {
            Object obj8 = "EVENT_CARD_NAVIGATION_BAR";
            Object obj9 = "EVENT_INSTANT_CARD_BOTTOM_SWIPE";
            Object obj10 = "EVENT_INSTANT_CARD_NOTIFICATION_ON";
            Object obj11 = "EVENT_KEYGUARD_OFF";
            Object obj12 = "EVENT_INSTANT_CARD_TOUCH_OUT";
            Object obj13 = "EVENT_CARD_CLICK";
            Object obj14 = "EVENT_CARD_SLIDE";
            Object obj15 = "EVENT_INSTANT_CARD_CLICK";
            Object obj16 = "EVENT_INSTANT_CARD_SLIDE";
            Object obj17 = "EVENT_CARD_TIME_OUT";
            Object obj18 = "EVENT_DATA_CARDS";
            Object obj19 = "EVENT_INSTANT_CARD_TOP_SWIPE";
            Object obj20 = "EVENT_CARD_NOTIFICATION_ON";
            Object obj21 = "EVENT_CAPSULE_LONG_CLICK";
            Object obj22 = "EVENT_DISPLAY_ON";
            switch (event3.hashCode()) {
                case -2106236205:
                    str = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CapsuleEventData";
                    str2 = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CardEventData";
                    obj = "EVENT_CAPSULE_TIME_OUT";
                    obj2 = "EVENT_SHRINK";
                    obj3 = "EVENT_INSTANT_CARD_LONG_CLICK";
                    if (!event3.equals("EVENT_KEYGUARD_ON")) {
                        event2 = new C0822a("EVENT_UNKNOWN");
                    } else {
                        Intrinsics.checkNotNull(xVar2, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.SystemEventData");
                        event2 = new M((O) xVar2);
                    }
                    break;
                case -2075464700:
                    str = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CapsuleEventData";
                    str2 = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CardEventData";
                    obj = "EVENT_CAPSULE_TIME_OUT";
                    obj2 = "EVENT_SHRINK";
                    obj3 = "EVENT_INSTANT_CARD_LONG_CLICK";
                    if (!event3.equals("EVENT_CARD_TOUCH_OUT")) {
                        event2 = new C0822a("EVENT_UNKNOWN");
                    } else {
                        Intrinsics.checkNotNull(xVar2, str2);
                        event2 = new com.oplus.systemui.plugins.seedling.statemachine.fluid.u((InterfaceC0839m) xVar2);
                    }
                    break;
                case -2064968017:
                    str = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CapsuleEventData";
                    str2 = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CardEventData";
                    obj = "EVENT_CAPSULE_TIME_OUT";
                    obj2 = "EVENT_SHRINK";
                    obj3 = "EVENT_INSTANT_CARD_LONG_CLICK";
                    if (!event3.equals("EVENT_CARD_LONG_CLICK")) {
                        event2 = new C0822a("EVENT_UNKNOWN");
                    } else {
                        Intrinsics.checkNotNull(xVar2, str2);
                        event2 = new C0840n((InterfaceC0839m) xVar2);
                    }
                    break;
                case -1913282048:
                    str = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CapsuleEventData";
                    str2 = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CardEventData";
                    obj = "EVENT_CAPSULE_TIME_OUT";
                    obj2 = "EVENT_SHRINK";
                    obj3 = "EVENT_INSTANT_CARD_LONG_CLICK";
                    if (!event3.equals("EVENT_CAPSULE_WIDTH_CHANGE")) {
                        event2 = new C0822a("EVENT_UNKNOWN");
                    } else {
                        Intrinsics.checkNotNull(xVar2, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CapsuleWidthChangeData");
                        event2 = new C0835i((A) xVar2);
                    }
                    break;
                case -1828661779:
                    str = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CapsuleEventData";
                    str2 = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CardEventData";
                    obj = "EVENT_CAPSULE_TIME_OUT";
                    obj2 = "EVENT_SHRINK";
                    obj3 = "EVENT_INSTANT_CARD_LONG_CLICK";
                    if (!event3.equals("EVENT_DISPLAY_OFF")) {
                        event2 = new C0822a("EVENT_UNKNOWN");
                    } else {
                        Intrinsics.checkNotNull(xVar2, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.SystemEventData");
                        event2 = new v((O) xVar2);
                    }
                    break;
                case -1632659888:
                    str = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CapsuleEventData";
                    str2 = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CardEventData";
                    obj = "EVENT_CAPSULE_TIME_OUT";
                    obj2 = "EVENT_SHRINK";
                    obj3 = "EVENT_INSTANT_CARD_LONG_CLICK";
                    if (!event3.equals("EVENT_CARD_BOTTOM_SWIPE")) {
                        event2 = new C0822a("EVENT_UNKNOWN");
                    } else {
                        Intrinsics.checkNotNull(xVar2, str2);
                        event2 = new C0836j((InterfaceC0839m) xVar2);
                    }
                    break;
                case -1406485114:
                    str = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CapsuleEventData";
                    str2 = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CardEventData";
                    obj = "EVENT_CAPSULE_TIME_OUT";
                    obj2 = "EVENT_SHRINK";
                    obj3 = "EVENT_INSTANT_CARD_LONG_CLICK";
                    if (!event3.equals("EVENT_CARD_TOP_SWIPE")) {
                        event2 = new C0822a("EVENT_UNKNOWN");
                    } else {
                        Intrinsics.checkNotNull(xVar2, str2);
                        event2 = new com.oplus.systemui.plugins.seedling.statemachine.fluid.t((InterfaceC0839m) xVar2);
                    }
                    break;
                case -1279837231:
                    str = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CapsuleEventData";
                    str2 = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CardEventData";
                    obj = "EVENT_CAPSULE_TIME_OUT";
                    obj2 = "EVENT_SHRINK";
                    obj3 = "EVENT_INSTANT_CARD_LONG_CLICK";
                    if (!event3.equals("EVENT_DATA_INSTANT")) {
                        event2 = new C0822a("EVENT_UNKNOWN");
                    } else {
                        Intrinsics.checkNotNull(xVar2, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.InstantCardEventData");
                        event2 = new z((C) xVar2);
                    }
                    break;
                case -1150780654:
                    str = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CapsuleEventData";
                    str2 = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CardEventData";
                    obj = "EVENT_CAPSULE_TIME_OUT";
                    obj2 = "EVENT_SHRINK";
                    obj3 = "EVENT_INSTANT_CARD_LONG_CLICK";
                    if (!event3.equals(obj8)) {
                        obj8 = obj8;
                        event2 = new C0822a("EVENT_UNKNOWN");
                    } else {
                        Intrinsics.checkNotNull(xVar2, str2);
                        obj8 = obj8;
                        event2 = new C0841o((InterfaceC0839m) xVar2);
                    }
                    break;
                case -1023781442:
                    str = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CapsuleEventData";
                    str2 = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CardEventData";
                    obj = "EVENT_CAPSULE_TIME_OUT";
                    obj2 = "EVENT_SHRINK";
                    obj3 = "EVENT_INSTANT_CARD_LONG_CLICK";
                    if (!event3.equals("EVENT_BUBBLE_CHANGE")) {
                        event2 = new C0822a("EVENT_UNKNOWN");
                    } else {
                        Intrinsics.checkNotNull(xVar2, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.BubbleChangedEventData");
                        event2 = new C0828b((com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.n) xVar2);
                    }
                    break;
                case -982648750:
                    str = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CapsuleEventData";
                    str2 = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CardEventData";
                    obj = "EVENT_CAPSULE_TIME_OUT";
                    obj2 = "EVENT_SHRINK";
                    obj3 = "EVENT_INSTANT_CARD_LONG_CLICK";
                    if (!event3.equals(obj9)) {
                        obj9 = obj9;
                        event2 = new C0822a("EVENT_UNKNOWN");
                    } else {
                        Intrinsics.checkNotNull(xVar2, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.InstantCardEventData");
                        obj9 = obj9;
                        event2 = new com.oplus.systemui.plugins.seedling.statemachine.fluid.A((C) xVar2);
                    }
                    break;
                case -927034905:
                    str = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CapsuleEventData";
                    str2 = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CardEventData";
                    obj = "EVENT_CAPSULE_TIME_OUT";
                    obj2 = "EVENT_SHRINK";
                    obj3 = "EVENT_INSTANT_CARD_LONG_CLICK";
                    if (!event3.equals(obj10)) {
                        obj10 = obj10;
                        event2 = new C0822a("EVENT_UNKNOWN");
                    } else {
                        Intrinsics.checkNotNull(xVar2, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.InstantCardEventData");
                        obj10 = obj10;
                        event2 = new G((C) xVar2);
                    }
                    break;
                case -868813093:
                    str = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CapsuleEventData";
                    str2 = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CardEventData";
                    obj = "EVENT_CAPSULE_TIME_OUT";
                    obj2 = "EVENT_SHRINK";
                    obj3 = "EVENT_INSTANT_CARD_LONG_CLICK";
                    if (!event3.equals(obj11)) {
                        obj11 = obj11;
                        event2 = new C0822a("EVENT_UNKNOWN");
                    } else {
                        Intrinsics.checkNotNull(xVar2, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.SystemEventData");
                        obj11 = obj11;
                        event2 = new L((O) xVar2);
                    }
                    break;
                case -586311358:
                    str = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CapsuleEventData";
                    str2 = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CardEventData";
                    obj = "EVENT_CAPSULE_TIME_OUT";
                    obj2 = "EVENT_SHRINK";
                    obj3 = "EVENT_INSTANT_CARD_LONG_CLICK";
                    if (!event3.equals(obj12)) {
                        obj12 = obj12;
                        event2 = new C0822a("EVENT_UNKNOWN");
                    } else {
                        Intrinsics.checkNotNull(xVar2, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.InstantCardEventData");
                        obj12 = obj12;
                        event2 = new K((C) xVar2);
                    }
                    break;
                case -575438242:
                    str = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CapsuleEventData";
                    str2 = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CardEventData";
                    obj = "EVENT_CAPSULE_TIME_OUT";
                    obj2 = "EVENT_SHRINK";
                    obj3 = "EVENT_INSTANT_CARD_LONG_CLICK";
                    if (!event3.equals(obj13)) {
                        obj13 = obj13;
                        event2 = new C0822a("EVENT_UNKNOWN");
                    } else {
                        Intrinsics.checkNotNull(xVar2, str2);
                        obj13 = obj13;
                        event2 = new C0837k((InterfaceC0839m) xVar2);
                    }
                    break;
                case -560661881:
                    str = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CapsuleEventData";
                    str2 = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CardEventData";
                    obj = "EVENT_CAPSULE_TIME_OUT";
                    obj2 = "EVENT_SHRINK";
                    obj3 = "EVENT_INSTANT_CARD_LONG_CLICK";
                    if (!event3.equals(obj14)) {
                        obj14 = obj14;
                        event2 = new C0822a("EVENT_UNKNOWN");
                    } else {
                        Intrinsics.checkNotNull(xVar2, str2);
                        obj14 = obj14;
                        event2 = new com.oplus.systemui.plugins.seedling.statemachine.fluid.r((InterfaceC0839m) xVar2);
                    }
                    break;
                case -555057508:
                    str = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CapsuleEventData";
                    str2 = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CardEventData";
                    obj = "EVENT_CAPSULE_TIME_OUT";
                    obj2 = "EVENT_SHRINK";
                    obj3 = "EVENT_INSTANT_CARD_LONG_CLICK";
                    if (!event3.equals(obj15)) {
                        obj15 = obj15;
                        event2 = new C0822a("EVENT_UNKNOWN");
                    } else {
                        Intrinsics.checkNotNull(xVar2, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.InstantCardEventData");
                        obj15 = obj15;
                        event2 = new B((C) xVar2);
                    }
                    break;
                case -540281147:
                    str = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CapsuleEventData";
                    str2 = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CardEventData";
                    obj = "EVENT_CAPSULE_TIME_OUT";
                    obj2 = "EVENT_SHRINK";
                    obj3 = "EVENT_INSTANT_CARD_LONG_CLICK";
                    if (!event3.equals(obj16)) {
                        obj16 = obj16;
                        event2 = new C0822a("EVENT_UNKNOWN");
                    } else {
                        Intrinsics.checkNotNull(xVar2, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.InstantCardEventData");
                        obj16 = obj16;
                        event2 = new H((C) xVar2);
                    }
                    break;
                case -353690106:
                    str = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CapsuleEventData";
                    str2 = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CardEventData";
                    obj = "EVENT_CAPSULE_TIME_OUT";
                    obj2 = "EVENT_SHRINK";
                    obj3 = "EVENT_INSTANT_CARD_LONG_CLICK";
                    if (!event3.equals(obj17)) {
                        obj17 = obj17;
                        event2 = new C0822a("EVENT_UNKNOWN");
                    } else {
                        Intrinsics.checkNotNull(xVar2, str2);
                        obj17 = obj17;
                        event2 = new s((InterfaceC0839m) xVar2);
                    }
                    break;
                case 50838867:
                    obj2 = "EVENT_SHRINK";
                    obj3 = "EVENT_INSTANT_CARD_LONG_CLICK";
                    obj4 = "EVENT_CAPSULE_TIME_OUT";
                    str = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CapsuleEventData";
                    if (!event3.equals(obj18)) {
                        obj18 = obj18;
                        str2 = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CardEventData";
                        obj = obj4;
                        event2 = new C0822a("EVENT_UNKNOWN");
                    } else {
                        obj18 = obj18;
                        str2 = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CardEventData";
                        Intrinsics.checkNotNull(xVar2, str2);
                        obj = obj4;
                        event2 = new C0838l((InterfaceC0839m) xVar2);
                    }
                    break;
                case 82668228:
                    obj2 = "EVENT_SHRINK";
                    obj3 = "EVENT_INSTANT_CARD_LONG_CLICK";
                    obj4 = "EVENT_CAPSULE_TIME_OUT";
                    str = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CapsuleEventData";
                    if (!event3.equals(obj19)) {
                        obj19 = obj19;
                        str2 = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CardEventData";
                        obj = obj4;
                        event2 = new C0822a("EVENT_UNKNOWN");
                    } else {
                        Intrinsics.checkNotNull(xVar2, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.InstantCardEventData");
                        obj19 = obj19;
                        event2 = new J((C) xVar2);
                        str2 = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CardEventData";
                        obj = obj4;
                    }
                    break;
                case 444873683:
                    obj2 = "EVENT_SHRINK";
                    obj3 = "EVENT_INSTANT_CARD_LONG_CLICK";
                    obj4 = "EVENT_CAPSULE_TIME_OUT";
                    if (!event3.equals(obj4)) {
                        str = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CapsuleEventData";
                        str2 = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CardEventData";
                        obj = obj4;
                        event2 = new C0822a("EVENT_UNKNOWN");
                    } else {
                        Intrinsics.checkNotNull(xVar2, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CapsuleEventData");
                        str = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CapsuleEventData";
                        event2 = new C0834h((InterfaceC0831e) xVar2);
                        str2 = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CardEventData";
                        obj = obj4;
                    }
                    break;
                case 598690601:
                    obj2 = "EVENT_SHRINK";
                    obj3 = "EVENT_INSTANT_CARD_LONG_CLICK";
                    if (!event3.equals(obj20)) {
                        str = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CapsuleEventData";
                        str2 = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CardEventData";
                        obj = "EVENT_CAPSULE_TIME_OUT";
                        obj20 = obj20;
                        event2 = new C0822a("EVENT_UNKNOWN");
                    } else {
                        Intrinsics.checkNotNull(xVar2, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.SystemEventData");
                        obj20 = obj20;
                        event2 = new C0843q((O) xVar2);
                        str = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CapsuleEventData";
                        str2 = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CardEventData";
                        obj = "EVENT_CAPSULE_TIME_OUT";
                    }
                    break;
                case 850654524:
                    obj2 = "EVENT_SHRINK";
                    obj3 = "EVENT_INSTANT_CARD_LONG_CLICK";
                    if (!event3.equals(obj21)) {
                        str = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CapsuleEventData";
                        str2 = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CardEventData";
                        obj = "EVENT_CAPSULE_TIME_OUT";
                        obj21 = obj21;
                        event2 = new C0822a("EVENT_UNKNOWN");
                    } else {
                        Intrinsics.checkNotNull(xVar2, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CapsuleEventData");
                        obj21 = obj21;
                        event2 = new C0832f((InterfaceC0831e) xVar2);
                        str = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CapsuleEventData";
                        str2 = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CardEventData";
                        obj = "EVENT_CAPSULE_TIME_OUT";
                    }
                    break;
                case 910842241:
                    obj2 = "EVENT_SHRINK";
                    obj3 = "EVENT_INSTANT_CARD_LONG_CLICK";
                    if (!event3.equals(obj22)) {
                        str = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CapsuleEventData";
                        str2 = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CardEventData";
                        obj = "EVENT_CAPSULE_TIME_OUT";
                        obj22 = obj22;
                        event2 = new C0822a("EVENT_UNKNOWN");
                    } else {
                        Intrinsics.checkNotNull(xVar2, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.SystemEventData");
                        obj22 = obj22;
                        event2 = new w((O) xVar2);
                        str = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CapsuleEventData";
                        str2 = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CardEventData";
                        obj = "EVENT_CAPSULE_TIME_OUT";
                    }
                    break;
                case 1149112625:
                    obj2 = "EVENT_SHRINK";
                    if (!event3.equals("EVENT_INSTANT_CARD_LONG_CLICK")) {
                        str = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CapsuleEventData";
                        str2 = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CardEventData";
                        obj = "EVENT_CAPSULE_TIME_OUT";
                        obj3 = "EVENT_INSTANT_CARD_LONG_CLICK";
                        event2 = new C0822a("EVENT_UNKNOWN");
                    } else {
                        Intrinsics.checkNotNull(xVar2, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.InstantCardEventData");
                        obj3 = "EVENT_INSTANT_CARD_LONG_CLICK";
                        event2 = new D((C) xVar2);
                        str = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CapsuleEventData";
                        str2 = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CardEventData";
                        obj = "EVENT_CAPSULE_TIME_OUT";
                    }
                    break;
                case 1218367752:
                    obj2 = "EVENT_SHRINK";
                    obj3 = "EVENT_INSTANT_CARD_LONG_CLICK";
                    if (event3.equals("EVENT_INSTANT_CARD_TIME_OUT")) {
                        Intrinsics.checkNotNull(xVar2, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.InstantCardEventData");
                        event2 = new I((C) xVar2);
                        str = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CapsuleEventData";
                        str2 = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CardEventData";
                        obj = "EVENT_CAPSULE_TIME_OUT";
                    }
                    str = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CapsuleEventData";
                    str2 = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CardEventData";
                    obj = "EVENT_CAPSULE_TIME_OUT";
                    event2 = new C0822a("EVENT_UNKNOWN");
                    break;
                case 1315534847:
                    obj2 = "EVENT_SHRINK";
                    obj3 = "EVENT_INSTANT_CARD_LONG_CLICK";
                    if (event3.equals("EVENT_EXPAND")) {
                        Intrinsics.checkNotNull(xVar2, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.ExpandShrinkEventData");
                        event2 = new y((com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.q) xVar2);
                        str = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CapsuleEventData";
                        str2 = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CardEventData";
                        obj = "EVENT_CAPSULE_TIME_OUT";
                    }
                    str = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CapsuleEventData";
                    str2 = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CardEventData";
                    obj = "EVENT_CAPSULE_TIME_OUT";
                    event2 = new C0822a("EVENT_UNKNOWN");
                    break;
                case 1326688839:
                    obj2 = "EVENT_SHRINK";
                    obj3 = "EVENT_INSTANT_CARD_LONG_CLICK";
                    if (event3.equals("EVENT_INSTANT_CARD_NOTIFICATION_OFF")) {
                        Intrinsics.checkNotNull(xVar2, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.InstantCardEventData");
                        event2 = new com.oplus.systemui.plugins.seedling.statemachine.fluid.F((C) xVar2);
                        str = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CapsuleEventData";
                        str2 = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CardEventData";
                        obj = "EVENT_CAPSULE_TIME_OUT";
                    }
                    str = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CapsuleEventData";
                    str2 = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CardEventData";
                    obj = "EVENT_CAPSULE_TIME_OUT";
                    event2 = new C0822a("EVENT_UNKNOWN");
                    break;
                case 1379539269:
                    obj2 = "EVENT_SHRINK";
                    obj3 = "EVENT_INSTANT_CARD_LONG_CLICK";
                    if (event3.equals("EVENT_CARD_NOTIFICATION_OFF")) {
                        Intrinsics.checkNotNull(xVar2, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.SystemEventData");
                        event2 = new C0842p((O) xVar2);
                        str = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CapsuleEventData";
                        str2 = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CardEventData";
                        obj = "EVENT_CAPSULE_TIME_OUT";
                    }
                    str = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CapsuleEventData";
                    str2 = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CardEventData";
                    obj = "EVENT_CAPSULE_TIME_OUT";
                    event2 = new C0822a("EVENT_UNKNOWN");
                    break;
                case 1380325611:
                    obj2 = "EVENT_SHRINK";
                    obj3 = "EVENT_INSTANT_CARD_LONG_CLICK";
                    if (event3.equals("EVENT_INSTANT_NAVIGATION_BAR")) {
                        Intrinsics.checkNotNull(xVar2, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.InstantCardEventData");
                        event2 = new E((C) xVar2);
                        str = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CapsuleEventData";
                        str2 = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CardEventData";
                        obj = "EVENT_CAPSULE_TIME_OUT";
                    }
                    str = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CapsuleEventData";
                    str2 = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CardEventData";
                    obj = "EVENT_CAPSULE_TIME_OUT";
                    event2 = new C0822a("EVENT_UNKNOWN");
                    break;
                case 1387462577:
                    obj2 = "EVENT_SHRINK";
                    obj3 = "EVENT_INSTANT_CARD_LONG_CLICK";
                    if (event3.equals("EVENT_CAPSULE_CLICK")) {
                        Intrinsics.checkNotNull(xVar2, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CapsuleContainerUiChangeData");
                        event2 = new C0829c((com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o) xVar2);
                        str = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CapsuleEventData";
                        str2 = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CardEventData";
                        obj = "EVENT_CAPSULE_TIME_OUT";
                    }
                    str = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CapsuleEventData";
                    str2 = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CardEventData";
                    obj = "EVENT_CAPSULE_TIME_OUT";
                    event2 = new C0822a("EVENT_UNKNOWN");
                    break;
                case 1402238938:
                    obj2 = "EVENT_SHRINK";
                    obj3 = "EVENT_INSTANT_CARD_LONG_CLICK";
                    if (event3.equals("EVENT_CAPSULE_SLIDE")) {
                        Intrinsics.checkNotNull(xVar2, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CapsuleEventData");
                        event2 = new C0833g((InterfaceC0831e) xVar2);
                        str = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CapsuleEventData";
                        str2 = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CardEventData";
                        obj = "EVENT_CAPSULE_TIME_OUT";
                    }
                    str = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CapsuleEventData";
                    str2 = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CardEventData";
                    obj = "EVENT_CAPSULE_TIME_OUT";
                    event2 = new C0822a("EVENT_UNKNOWN");
                    break;
                case 1610115101:
                    obj2 = "EVENT_SHRINK";
                    obj3 = "EVENT_INSTANT_CARD_LONG_CLICK";
                    if (event3.equals("EVENT_DATA_CAPSULE")) {
                        Intrinsics.checkNotNull(xVar2, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CapsuleEventData");
                        event2 = new C0830d((InterfaceC0831e) xVar2);
                        str = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CapsuleEventData";
                        str2 = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CardEventData";
                        obj = "EVENT_CAPSULE_TIME_OUT";
                    }
                    str = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CapsuleEventData";
                    str2 = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CardEventData";
                    obj = "EVENT_CAPSULE_TIME_OUT";
                    event2 = new C0822a("EVENT_UNKNOWN");
                    break;
                case 1701633902:
                    obj3 = "EVENT_INSTANT_CARD_LONG_CLICK";
                    if (event3.equals("EVENT_SHRINK")) {
                        Intrinsics.checkNotNull(xVar2, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.ExpandShrinkEventData");
                        obj2 = "EVENT_SHRINK";
                        event2 = new N((com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.q) xVar2);
                        str = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CapsuleEventData";
                        str2 = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CardEventData";
                        obj = "EVENT_CAPSULE_TIME_OUT";
                    }
                    str = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CapsuleEventData";
                    str2 = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CardEventData";
                    obj = "EVENT_CAPSULE_TIME_OUT";
                    obj2 = "EVENT_SHRINK";
                    event2 = new C0822a("EVENT_UNKNOWN");
                    break;
                case 1940361479:
                    obj3 = "EVENT_INSTANT_CARD_LONG_CLICK";
                    if (!event3.equals("EVENT_WINDOW_STATE")) {
                        str = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CapsuleEventData";
                        str2 = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CardEventData";
                        obj = "EVENT_CAPSULE_TIME_OUT";
                        obj2 = "EVENT_SHRINK";
                        event2 = new C0822a("EVENT_UNKNOWN");
                    } else {
                        event2 = new P(xVar2);
                        str = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CapsuleEventData";
                        str2 = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CardEventData";
                        obj = "EVENT_CAPSULE_TIME_OUT";
                        obj2 = "EVENT_SHRINK";
                    }
                    break;
                default:
                    str = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CapsuleEventData";
                    str2 = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CardEventData";
                    obj = "EVENT_CAPSULE_TIME_OUT";
                    obj2 = "EVENT_SHRINK";
                    obj3 = "EVENT_INSTANT_CARD_LONG_CLICK";
                    event2 = new C0822a("EVENT_UNKNOWN");
                    break;
            }
            com.oplus.systemui.plugins.seedling.engine.statemachineengine.q qVar = i.a;
            C0822a c0822aA = qVar.a.a();
            String str4 = str2;
            if ((c0822aA == null || !((event2 instanceof C0829c) || (event2 instanceof C0832f) || (event2 instanceof C0833g))) && !(((c0822aA instanceof C0832f) && ((event2 instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.t) || (event2 instanceof C0841o) || (event2 instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.u) || (event2 instanceof y) || ((event2 instanceof C0837k) && ((C0837k) event2).e.b()))) || (((c0822aA instanceof C0842p) || (c0822aA instanceof C0843q)) && (event2 instanceof y)))) {
                if (((c0822aA instanceof C0838l) || (c0822aA instanceof z)) && ((z2 = event2 instanceof y))) {
                    AnimatorSceneType animatorSceneType = qVar.a.j;
                    if (AbstractC0751b.a()) {
                        str3 = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.InstantCardEventData";
                        obj5 = "EVENT_INSTANT_CARD_TIME_OUT";
                        obj6 = "START_STATE";
                        if (!Intrinsics.areEqual(i.b(), obj6) || (animatorSceneType != AnimatorSceneType.SMALL_INSTANT_CARD_DISAPPEAR && animatorSceneType != AnimatorSceneType.SMALL_INSTANT_TO_APP && animatorSceneType != AnimatorSceneType.CARD_DISAPPEAR)) {
                        }
                    } else {
                        str3 = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.InstantCardEventData";
                        obj5 = "EVENT_INSTANT_CARD_TIME_OUT";
                        obj6 = "START_STATE";
                    }
                    if (z2) {
                    }
                    z4 = z3;
                    aVar = event.f;
                    if (z4) {
                        i.f(event2, aVar);
                        xVar = xVar2;
                        obj7 = obj2;
                    } else {
                        xVar = xVar2;
                        if (!(event2 instanceof M) || (((event2 instanceof L) && !(c0822aA instanceof z)) || (event2 instanceof w) || (event2 instanceof v))) {
                            obj7 = obj2;
                            i.f(event2, aVar);
                        } else {
                            Intrinsics.checkNotNullParameter(event3, "event");
                            if (AbstractC0751b.a() && Intrinsics.areEqual(event3, "EVENT_EXPAND") && !Intrinsics.areEqual(i.b(), obj6)) {
                                z5 = qVar.a.m;
                            }
                            if (z5) {
                                obj7 = obj2;
                                i.f(event2, aVar);
                            } else {
                                Intrinsics.checkNotNullParameter(event3, "event");
                                if (AbstractC0751b.a()) {
                                    obj7 = obj2;
                                    if (Intrinsics.areEqual(event3, obj7)) {
                                        com.oplus.systemui.plugins.seedling.statemachine.event.b bVar = qVar.a;
                                    }
                                } else {
                                    obj7 = obj2;
                                }
                                com.oplus.systemui.plugins.seedling.engine.statemachineengine.B b2 = i.b;
                                boolean zB = b2.b();
                                C0822a c0822aA2 = qVar.a.a();
                                o.t("StateMachine", "StateEventManager", "stable: " + zB + ", event: " + (c0822aA2 != null ? c0822aA2.d : null));
                                Intrinsics.checkNotNullParameter(event2, "event");
                                i.n(event2, false);
                                if (aVar != null) {
                                    i.c.put(event2, aVar);
                                }
                                i.d = event2.d;
                                i.a(event2 instanceof Q ? (Q) event2 : null);
                                b2.c(event2, b2.b);
                            }
                        }
                    }
                    o.d("StateMachine", "StateEventManager", "raiseEvent:".concat(event3), null, 8);
                    switch (event3.hashCode()) {
                        case -2106236205:
                            if (!event3.equals("EVENT_KEYGUARD_ON")) {
                            }
                            Intrinsics.checkNotNull(xVar, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.SystemEventData");
                            O o = (O) xVar;
                            o.d("StateMachine", "StateEventManager", "SYSTEM_EVENT_DATA: liveSize=" + o.a() + ", alwaysReminder=" + o.e() + ", transientReminderSize=" + o.d(), null, 8);
                            break;
                        case -2075464700:
                            if (!event3.equals("EVENT_CARD_TOUCH_OUT")) {
                            }
                            Intrinsics.checkNotNull(xVar, str4);
                            InterfaceC0839m interfaceC0839m = (InterfaceC0839m) xVar;
                            boolean zB2 = interfaceC0839m.b();
                            int iC = interfaceC0839m.c();
                            int iU = interfaceC0839m.u();
                            boolean zE = interfaceC0839m.e();
                            int iP = interfaceC0839m.p();
                            int iD = interfaceC0839m.d();
                            boolean zS = interfaceC0839m.s();
                            StringBuilder sb = new StringBuilder("CARD_EVENT_DATA: supApp=");
                            sb.append(zB2);
                            sb.append(", cardLiveSize=");
                            sb.append(iC);
                            sb.append(", capsuleLiveSize=");
                            sb.append(iU);
                            sb.append(", alwaysReminder=");
                            sb.append(zE);
                            sb.append(", cardsLevel=");
                            com.heytap.log.a.x(sb, iP, ", transientReminderSize=", iD, ", popupMenuShow=");
                            sb.append(zS);
                            o.d("StateMachine", "StateEventManager", sb.toString(), null, 8);
                            break;
                        case -2064968017:
                            if (!event3.equals("EVENT_CARD_LONG_CLICK")) {
                            }
                            Intrinsics.checkNotNull(xVar, str4);
                            InterfaceC0839m interfaceC0839m2 = (InterfaceC0839m) xVar;
                            boolean zB3 = interfaceC0839m2.b();
                            int iC2 = interfaceC0839m2.c();
                            int iU2 = interfaceC0839m2.u();
                            boolean zE2 = interfaceC0839m2.e();
                            int iP2 = interfaceC0839m2.p();
                            int iD2 = interfaceC0839m2.d();
                            boolean zS2 = interfaceC0839m2.s();
                            StringBuilder sb2 = new StringBuilder("CARD_EVENT_DATA: supApp=");
                            sb2.append(zB3);
                            sb2.append(", cardLiveSize=");
                            sb2.append(iC2);
                            sb2.append(", capsuleLiveSize=");
                            sb2.append(iU2);
                            sb2.append(", alwaysReminder=");
                            sb2.append(zE2);
                            sb2.append(", cardsLevel=");
                            com.heytap.log.a.x(sb2, iP2, ", transientReminderSize=", iD2, ", popupMenuShow=");
                            sb2.append(zS2);
                            o.d("StateMachine", "StateEventManager", sb2.toString(), null, 8);
                            break;
                        case -1828661779:
                            if (!event3.equals("EVENT_DISPLAY_OFF")) {
                            }
                            Intrinsics.checkNotNull(xVar, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.SystemEventData");
                            O o2 = (O) xVar;
                            o.d("StateMachine", "StateEventManager", "SYSTEM_EVENT_DATA: liveSize=" + o2.a() + ", alwaysReminder=" + o2.e() + ", transientReminderSize=" + o2.d(), null, 8);
                            break;
                        case -1632659888:
                            if (!event3.equals("EVENT_CARD_BOTTOM_SWIPE")) {
                            }
                            Intrinsics.checkNotNull(xVar, str4);
                            InterfaceC0839m interfaceC0839m3 = (InterfaceC0839m) xVar;
                            boolean zB4 = interfaceC0839m3.b();
                            int iC3 = interfaceC0839m3.c();
                            int iU3 = interfaceC0839m3.u();
                            boolean zE3 = interfaceC0839m3.e();
                            int iP3 = interfaceC0839m3.p();
                            int iD3 = interfaceC0839m3.d();
                            boolean zS3 = interfaceC0839m3.s();
                            StringBuilder sb3 = new StringBuilder("CARD_EVENT_DATA: supApp=");
                            sb3.append(zB4);
                            sb3.append(", cardLiveSize=");
                            sb3.append(iC3);
                            sb3.append(", capsuleLiveSize=");
                            sb3.append(iU3);
                            sb3.append(", alwaysReminder=");
                            sb3.append(zE3);
                            sb3.append(", cardsLevel=");
                            com.heytap.log.a.x(sb3, iP3, ", transientReminderSize=", iD3, ", popupMenuShow=");
                            sb3.append(zS3);
                            o.d("StateMachine", "StateEventManager", sb3.toString(), null, 8);
                            break;
                        case -1406485114:
                            if (!event3.equals("EVENT_CARD_TOP_SWIPE")) {
                            }
                            Intrinsics.checkNotNull(xVar, str4);
                            InterfaceC0839m interfaceC0839m4 = (InterfaceC0839m) xVar;
                            boolean zB5 = interfaceC0839m4.b();
                            int iC4 = interfaceC0839m4.c();
                            int iU4 = interfaceC0839m4.u();
                            boolean zE4 = interfaceC0839m4.e();
                            int iP4 = interfaceC0839m4.p();
                            int iD4 = interfaceC0839m4.d();
                            boolean zS4 = interfaceC0839m4.s();
                            StringBuilder sb4 = new StringBuilder("CARD_EVENT_DATA: supApp=");
                            sb4.append(zB5);
                            sb4.append(", cardLiveSize=");
                            sb4.append(iC4);
                            sb4.append(", capsuleLiveSize=");
                            sb4.append(iU4);
                            sb4.append(", alwaysReminder=");
                            sb4.append(zE4);
                            sb4.append(", cardsLevel=");
                            com.heytap.log.a.x(sb4, iP4, ", transientReminderSize=", iD4, ", popupMenuShow=");
                            sb4.append(zS4);
                            o.d("StateMachine", "StateEventManager", sb4.toString(), null, 8);
                            break;
                        case -1279837231:
                            if (!event3.equals("EVENT_DATA_INSTANT")) {
                            }
                            Intrinsics.checkNotNull(xVar, str3);
                            C c2 = (C) xVar;
                            boolean zB6 = c2.b();
                            int iA = c2.a();
                            boolean zR = c2.r();
                            boolean zN = c2.n();
                            Enum enumW = c2.w();
                            int iL = c2.l();
                            int iV = c2.v();
                            StringBuilder sb5 = new StringBuilder("INSTANT_EVENT_DATA: supApp=");
                            sb5.append(zB6);
                            sb5.append(", liveSize=");
                            sb5.append(iA);
                            sb5.append(", hasAlwaysReminder=");
                            com.heytap.log.a.A(sb5, zR, ", expandable=", zN, ", instantCardModel=");
                            sb5.append(enumW);
                            sb5.append(", instantLevel=");
                            sb5.append(iL);
                            sb5.append(", instantCardSize=");
                            sb5.append(iV);
                            o.d("StateMachine", "StateEventManager", sb5.toString(), null, 8);
                            break;
                        case -1150780654:
                            if (!event3.equals(obj8)) {
                            }
                            Intrinsics.checkNotNull(xVar, str4);
                            InterfaceC0839m interfaceC0839m5 = (InterfaceC0839m) xVar;
                            boolean zB7 = interfaceC0839m5.b();
                            int iC5 = interfaceC0839m5.c();
                            int iU5 = interfaceC0839m5.u();
                            boolean zE5 = interfaceC0839m5.e();
                            int iP5 = interfaceC0839m5.p();
                            int iD5 = interfaceC0839m5.d();
                            boolean zS5 = interfaceC0839m5.s();
                            StringBuilder sb6 = new StringBuilder("CARD_EVENT_DATA: supApp=");
                            sb6.append(zB7);
                            sb6.append(", cardLiveSize=");
                            sb6.append(iC5);
                            sb6.append(", capsuleLiveSize=");
                            sb6.append(iU5);
                            sb6.append(", alwaysReminder=");
                            sb6.append(zE5);
                            sb6.append(", cardsLevel=");
                            com.heytap.log.a.x(sb6, iP5, ", transientReminderSize=", iD5, ", popupMenuShow=");
                            sb6.append(zS5);
                            o.d("StateMachine", "StateEventManager", sb6.toString(), null, 8);
                            break;
                        case -982648750:
                            if (!event3.equals(obj9)) {
                            }
                            Intrinsics.checkNotNull(xVar, str3);
                            C c3 = (C) xVar;
                            boolean zB8 = c3.b();
                            int iA2 = c3.a();
                            boolean zR2 = c3.r();
                            boolean zN2 = c3.n();
                            Enum enumW2 = c3.w();
                            int iL2 = c3.l();
                            int iV2 = c3.v();
                            StringBuilder sb7 = new StringBuilder("INSTANT_EVENT_DATA: supApp=");
                            sb7.append(zB8);
                            sb7.append(", liveSize=");
                            sb7.append(iA2);
                            sb7.append(", hasAlwaysReminder=");
                            com.heytap.log.a.A(sb7, zR2, ", expandable=", zN2, ", instantCardModel=");
                            sb7.append(enumW2);
                            sb7.append(", instantLevel=");
                            sb7.append(iL2);
                            sb7.append(", instantCardSize=");
                            sb7.append(iV2);
                            o.d("StateMachine", "StateEventManager", sb7.toString(), null, 8);
                            break;
                        case -927034905:
                            if (!event3.equals(obj10)) {
                            }
                            Intrinsics.checkNotNull(xVar, str3);
                            C c4 = (C) xVar;
                            boolean zB9 = c4.b();
                            int iA3 = c4.a();
                            boolean zR3 = c4.r();
                            boolean zN3 = c4.n();
                            Enum enumW3 = c4.w();
                            int iL3 = c4.l();
                            int iV3 = c4.v();
                            StringBuilder sb8 = new StringBuilder("INSTANT_EVENT_DATA: supApp=");
                            sb8.append(zB9);
                            sb8.append(", liveSize=");
                            sb8.append(iA3);
                            sb8.append(", hasAlwaysReminder=");
                            com.heytap.log.a.A(sb8, zR3, ", expandable=", zN3, ", instantCardModel=");
                            sb8.append(enumW3);
                            sb8.append(", instantLevel=");
                            sb8.append(iL3);
                            sb8.append(", instantCardSize=");
                            sb8.append(iV3);
                            o.d("StateMachine", "StateEventManager", sb8.toString(), null, 8);
                            break;
                        case -868813093:
                            if (!event3.equals(obj11)) {
                            }
                            Intrinsics.checkNotNull(xVar, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.SystemEventData");
                            O o3 = (O) xVar;
                            o.d("StateMachine", "StateEventManager", "SYSTEM_EVENT_DATA: liveSize=" + o3.a() + ", alwaysReminder=" + o3.e() + ", transientReminderSize=" + o3.d(), null, 8);
                            break;
                        case -586311358:
                            if (!event3.equals(obj12)) {
                            }
                            Intrinsics.checkNotNull(xVar, str3);
                            C c5 = (C) xVar;
                            boolean zB10 = c5.b();
                            int iA4 = c5.a();
                            boolean zR4 = c5.r();
                            boolean zN4 = c5.n();
                            Enum enumW4 = c5.w();
                            int iL4 = c5.l();
                            int iV4 = c5.v();
                            StringBuilder sb9 = new StringBuilder("INSTANT_EVENT_DATA: supApp=");
                            sb9.append(zB10);
                            sb9.append(", liveSize=");
                            sb9.append(iA4);
                            sb9.append(", hasAlwaysReminder=");
                            com.heytap.log.a.A(sb9, zR4, ", expandable=", zN4, ", instantCardModel=");
                            sb9.append(enumW4);
                            sb9.append(", instantLevel=");
                            sb9.append(iL4);
                            sb9.append(", instantCardSize=");
                            sb9.append(iV4);
                            o.d("StateMachine", "StateEventManager", sb9.toString(), null, 8);
                            break;
                        case -575438242:
                            if (!event3.equals(obj13)) {
                            }
                            Intrinsics.checkNotNull(xVar, str4);
                            InterfaceC0839m interfaceC0839m6 = (InterfaceC0839m) xVar;
                            boolean zB11 = interfaceC0839m6.b();
                            int iC6 = interfaceC0839m6.c();
                            int iU6 = interfaceC0839m6.u();
                            boolean zE6 = interfaceC0839m6.e();
                            int iP6 = interfaceC0839m6.p();
                            int iD6 = interfaceC0839m6.d();
                            boolean zS6 = interfaceC0839m6.s();
                            StringBuilder sb10 = new StringBuilder("CARD_EVENT_DATA: supApp=");
                            sb10.append(zB11);
                            sb10.append(", cardLiveSize=");
                            sb10.append(iC6);
                            sb10.append(", capsuleLiveSize=");
                            sb10.append(iU6);
                            sb10.append(", alwaysReminder=");
                            sb10.append(zE6);
                            sb10.append(", cardsLevel=");
                            com.heytap.log.a.x(sb10, iP6, ", transientReminderSize=", iD6, ", popupMenuShow=");
                            sb10.append(zS6);
                            o.d("StateMachine", "StateEventManager", sb10.toString(), null, 8);
                            break;
                        case -560661881:
                            if (!event3.equals(obj14)) {
                            }
                            Intrinsics.checkNotNull(xVar, str4);
                            InterfaceC0839m interfaceC0839m7 = (InterfaceC0839m) xVar;
                            boolean zB12 = interfaceC0839m7.b();
                            int iC7 = interfaceC0839m7.c();
                            int iU7 = interfaceC0839m7.u();
                            boolean zE7 = interfaceC0839m7.e();
                            int iP7 = interfaceC0839m7.p();
                            int iD7 = interfaceC0839m7.d();
                            boolean zS7 = interfaceC0839m7.s();
                            StringBuilder sb11 = new StringBuilder("CARD_EVENT_DATA: supApp=");
                            sb11.append(zB12);
                            sb11.append(", cardLiveSize=");
                            sb11.append(iC7);
                            sb11.append(", capsuleLiveSize=");
                            sb11.append(iU7);
                            sb11.append(", alwaysReminder=");
                            sb11.append(zE7);
                            sb11.append(", cardsLevel=");
                            com.heytap.log.a.x(sb11, iP7, ", transientReminderSize=", iD7, ", popupMenuShow=");
                            sb11.append(zS7);
                            o.d("StateMachine", "StateEventManager", sb11.toString(), null, 8);
                            break;
                        case -555057508:
                            if (!event3.equals(obj15)) {
                            }
                            Intrinsics.checkNotNull(xVar, str3);
                            C c6 = (C) xVar;
                            boolean zB13 = c6.b();
                            int iA5 = c6.a();
                            boolean zR5 = c6.r();
                            boolean zN5 = c6.n();
                            Enum enumW5 = c6.w();
                            int iL5 = c6.l();
                            int iV5 = c6.v();
                            StringBuilder sb12 = new StringBuilder("INSTANT_EVENT_DATA: supApp=");
                            sb12.append(zB13);
                            sb12.append(", liveSize=");
                            sb12.append(iA5);
                            sb12.append(", hasAlwaysReminder=");
                            com.heytap.log.a.A(sb12, zR5, ", expandable=", zN5, ", instantCardModel=");
                            sb12.append(enumW5);
                            sb12.append(", instantLevel=");
                            sb12.append(iL5);
                            sb12.append(", instantCardSize=");
                            sb12.append(iV5);
                            o.d("StateMachine", "StateEventManager", sb12.toString(), null, 8);
                            break;
                        case -540281147:
                            if (!event3.equals(obj16)) {
                            }
                            Intrinsics.checkNotNull(xVar, str3);
                            C c7 = (C) xVar;
                            boolean zB14 = c7.b();
                            int iA6 = c7.a();
                            boolean zR6 = c7.r();
                            boolean zN6 = c7.n();
                            Enum enumW6 = c7.w();
                            int iL6 = c7.l();
                            int iV6 = c7.v();
                            StringBuilder sb13 = new StringBuilder("INSTANT_EVENT_DATA: supApp=");
                            sb13.append(zB14);
                            sb13.append(", liveSize=");
                            sb13.append(iA6);
                            sb13.append(", hasAlwaysReminder=");
                            com.heytap.log.a.A(sb13, zR6, ", expandable=", zN6, ", instantCardModel=");
                            sb13.append(enumW6);
                            sb13.append(", instantLevel=");
                            sb13.append(iL6);
                            sb13.append(", instantCardSize=");
                            sb13.append(iV6);
                            o.d("StateMachine", "StateEventManager", sb13.toString(), null, 8);
                            break;
                        case -353690106:
                            if (!event3.equals(obj17)) {
                            }
                            Intrinsics.checkNotNull(xVar, str4);
                            InterfaceC0839m interfaceC0839m8 = (InterfaceC0839m) xVar;
                            boolean zB15 = interfaceC0839m8.b();
                            int iC8 = interfaceC0839m8.c();
                            int iU8 = interfaceC0839m8.u();
                            boolean zE8 = interfaceC0839m8.e();
                            int iP8 = interfaceC0839m8.p();
                            int iD8 = interfaceC0839m8.d();
                            boolean zS8 = interfaceC0839m8.s();
                            StringBuilder sb14 = new StringBuilder("CARD_EVENT_DATA: supApp=");
                            sb14.append(zB15);
                            sb14.append(", cardLiveSize=");
                            sb14.append(iC8);
                            sb14.append(", capsuleLiveSize=");
                            sb14.append(iU8);
                            sb14.append(", alwaysReminder=");
                            sb14.append(zE8);
                            sb14.append(", cardsLevel=");
                            com.heytap.log.a.x(sb14, iP8, ", transientReminderSize=", iD8, ", popupMenuShow=");
                            sb14.append(zS8);
                            o.d("StateMachine", "StateEventManager", sb14.toString(), null, 8);
                            break;
                        case 50838867:
                            if (!event3.equals(obj18)) {
                            }
                            Intrinsics.checkNotNull(xVar, str4);
                            InterfaceC0839m interfaceC0839m9 = (InterfaceC0839m) xVar;
                            boolean zB16 = interfaceC0839m9.b();
                            int iC9 = interfaceC0839m9.c();
                            int iU9 = interfaceC0839m9.u();
                            boolean zE9 = interfaceC0839m9.e();
                            int iP9 = interfaceC0839m9.p();
                            int iD9 = interfaceC0839m9.d();
                            boolean zS9 = interfaceC0839m9.s();
                            StringBuilder sb15 = new StringBuilder("CARD_EVENT_DATA: supApp=");
                            sb15.append(zB16);
                            sb15.append(", cardLiveSize=");
                            sb15.append(iC9);
                            sb15.append(", capsuleLiveSize=");
                            sb15.append(iU9);
                            sb15.append(", alwaysReminder=");
                            sb15.append(zE9);
                            sb15.append(", cardsLevel=");
                            com.heytap.log.a.x(sb15, iP9, ", transientReminderSize=", iD9, ", popupMenuShow=");
                            sb15.append(zS9);
                            o.d("StateMachine", "StateEventManager", sb15.toString(), null, 8);
                            break;
                        case 82668228:
                            if (!event3.equals(obj19)) {
                            }
                            Intrinsics.checkNotNull(xVar, str3);
                            C c8 = (C) xVar;
                            boolean zB17 = c8.b();
                            int iA7 = c8.a();
                            boolean zR7 = c8.r();
                            boolean zN7 = c8.n();
                            Enum enumW7 = c8.w();
                            int iL7 = c8.l();
                            int iV7 = c8.v();
                            StringBuilder sb16 = new StringBuilder("INSTANT_EVENT_DATA: supApp=");
                            sb16.append(zB17);
                            sb16.append(", liveSize=");
                            sb16.append(iA7);
                            sb16.append(", hasAlwaysReminder=");
                            com.heytap.log.a.A(sb16, zR7, ", expandable=", zN7, ", instantCardModel=");
                            sb16.append(enumW7);
                            sb16.append(", instantLevel=");
                            sb16.append(iL7);
                            sb16.append(", instantCardSize=");
                            sb16.append(iV7);
                            o.d("StateMachine", "StateEventManager", sb16.toString(), null, 8);
                            break;
                        case 444873683:
                            if (!event3.equals(obj)) {
                            }
                            Intrinsics.checkNotNull(xVar, str);
                            InterfaceC0831e interfaceC0831e = (InterfaceC0831e) xVar;
                            o.d("StateMachine", "StateEventManager", "CAPSULE_EVENT_DATA: supApp=" + interfaceC0831e.b() + ", liveSize=" + interfaceC0831e.a() + ", supCard=" + interfaceC0831e.f() + ", forceReminder=" + interfaceC0831e.g(), null, 8);
                            break;
                        case 598690601:
                            if (!event3.equals(obj20)) {
                            }
                            Intrinsics.checkNotNull(xVar, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.SystemEventData");
                            O o4 = (O) xVar;
                            o.d("StateMachine", "StateEventManager", "SYSTEM_EVENT_DATA: liveSize=" + o4.a() + ", alwaysReminder=" + o4.e() + ", transientReminderSize=" + o4.d(), null, 8);
                            break;
                        case 850654524:
                            if (!event3.equals(obj21)) {
                            }
                            Intrinsics.checkNotNull(xVar, str);
                            InterfaceC0831e interfaceC0831e2 = (InterfaceC0831e) xVar;
                            o.d("StateMachine", "StateEventManager", "CAPSULE_EVENT_DATA: supApp=" + interfaceC0831e2.b() + ", liveSize=" + interfaceC0831e2.a() + ", supCard=" + interfaceC0831e2.f() + ", forceReminder=" + interfaceC0831e2.g(), null, 8);
                            break;
                        case 910842241:
                            if (!event3.equals(obj22)) {
                            }
                            Intrinsics.checkNotNull(xVar, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.SystemEventData");
                            O o5 = (O) xVar;
                            o.d("StateMachine", "StateEventManager", "SYSTEM_EVENT_DATA: liveSize=" + o5.a() + ", alwaysReminder=" + o5.e() + ", transientReminderSize=" + o5.d(), null, 8);
                            break;
                        case 1149112625:
                            if (!event3.equals(obj3)) {
                            }
                            Intrinsics.checkNotNull(xVar, str3);
                            C c9 = (C) xVar;
                            boolean zB18 = c9.b();
                            int iA8 = c9.a();
                            boolean zR8 = c9.r();
                            boolean zN8 = c9.n();
                            Enum enumW8 = c9.w();
                            int iL8 = c9.l();
                            int iV8 = c9.v();
                            StringBuilder sb17 = new StringBuilder("INSTANT_EVENT_DATA: supApp=");
                            sb17.append(zB18);
                            sb17.append(", liveSize=");
                            sb17.append(iA8);
                            sb17.append(", hasAlwaysReminder=");
                            com.heytap.log.a.A(sb17, zR8, ", expandable=", zN8, ", instantCardModel=");
                            sb17.append(enumW8);
                            sb17.append(", instantLevel=");
                            sb17.append(iL8);
                            sb17.append(", instantCardSize=");
                            sb17.append(iV8);
                            o.d("StateMachine", "StateEventManager", sb17.toString(), null, 8);
                            break;
                        case 1218367752:
                            if (!event3.equals(obj5)) {
                            }
                            Intrinsics.checkNotNull(xVar, str3);
                            C c10 = (C) xVar;
                            boolean zB19 = c10.b();
                            int iA9 = c10.a();
                            boolean zR9 = c10.r();
                            boolean zN9 = c10.n();
                            Enum enumW9 = c10.w();
                            int iL9 = c10.l();
                            int iV9 = c10.v();
                            StringBuilder sb18 = new StringBuilder("INSTANT_EVENT_DATA: supApp=");
                            sb18.append(zB19);
                            sb18.append(", liveSize=");
                            sb18.append(iA9);
                            sb18.append(", hasAlwaysReminder=");
                            com.heytap.log.a.A(sb18, zR9, ", expandable=", zN9, ", instantCardModel=");
                            sb18.append(enumW9);
                            sb18.append(", instantLevel=");
                            sb18.append(iL9);
                            sb18.append(", instantCardSize=");
                            sb18.append(iV9);
                            o.d("StateMachine", "StateEventManager", sb18.toString(), null, 8);
                            break;
                        case 1315534847:
                            if (!event3.equals("EVENT_EXPAND")) {
                            }
                            x xVar3 = xVar;
                            Intrinsics.checkNotNull(xVar3, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.ExpandShrinkEventData");
                            com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.q qVar2 = (com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.q) xVar3;
                            int iA10 = qVar2.a();
                            boolean zE10 = qVar2.e();
                            int iD10 = qVar2.d();
                            Integer numValueOf2 = Integer.valueOf(qVar2.c.c());
                            qVarY = qVar2.y();
                            if (qVarY != null) {
                                numValueOf = Integer.valueOf(qVarY.v());
                            } else {
                                numValueOf = null;
                            }
                            o.d("StateMachine", "StateEventManager", event3 + ": liveSize=" + iA10 + ", alwaysReminder=" + zE10 + ", transientReminderSize=" + iD10 + " cardLiveSize=" + numValueOf2 + " instantCardSize=" + numValueOf + " isStatusBarCapsuleShown=" + qVar2.a.u(), null, 8);
                            break;
                        case 1326688839:
                            if (!event3.equals("EVENT_INSTANT_CARD_NOTIFICATION_OFF")) {
                            }
                            Intrinsics.checkNotNull(xVar, str3);
                            C c11 = (C) xVar;
                            boolean zB110 = c11.b();
                            int iA11 = c11.a();
                            boolean zR10 = c11.r();
                            boolean zN10 = c11.n();
                            Enum enumW10 = c11.w();
                            int iL10 = c11.l();
                            int iV10 = c11.v();
                            StringBuilder sb19 = new StringBuilder("INSTANT_EVENT_DATA: supApp=");
                            sb19.append(zB110);
                            sb19.append(", liveSize=");
                            sb19.append(iA11);
                            sb19.append(", hasAlwaysReminder=");
                            com.heytap.log.a.A(sb19, zR10, ", expandable=", zN10, ", instantCardModel=");
                            sb19.append(enumW10);
                            sb19.append(", instantLevel=");
                            sb19.append(iL10);
                            sb19.append(", instantCardSize=");
                            sb19.append(iV10);
                            o.d("StateMachine", "StateEventManager", sb19.toString(), null, 8);
                            break;
                        case 1379539269:
                            if (event3.equals("EVENT_CARD_NOTIFICATION_OFF")) {
                                Intrinsics.checkNotNull(xVar, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.SystemEventData");
                                O o6 = (O) xVar;
                                o.d("StateMachine", "StateEventManager", "SYSTEM_EVENT_DATA: liveSize=" + o6.a() + ", alwaysReminder=" + o6.e() + ", transientReminderSize=" + o6.d(), null, 8);
                                break;
                            }
                            break;
                        case 1380325611:
                            if (!event3.equals("EVENT_INSTANT_NAVIGATION_BAR")) {
                            }
                            Intrinsics.checkNotNull(xVar, str3);
                            C c12 = (C) xVar;
                            boolean zB111 = c12.b();
                            int iA12 = c12.a();
                            boolean zR11 = c12.r();
                            boolean zN11 = c12.n();
                            Enum enumW11 = c12.w();
                            int iL11 = c12.l();
                            int iV11 = c12.v();
                            StringBuilder sb110 = new StringBuilder("INSTANT_EVENT_DATA: supApp=");
                            sb110.append(zB111);
                            sb110.append(", liveSize=");
                            sb110.append(iA12);
                            sb110.append(", hasAlwaysReminder=");
                            com.heytap.log.a.A(sb110, zR11, ", expandable=", zN11, ", instantCardModel=");
                            sb110.append(enumW11);
                            sb110.append(", instantLevel=");
                            sb110.append(iL11);
                            sb110.append(", instantCardSize=");
                            sb110.append(iV11);
                            o.d("StateMachine", "StateEventManager", sb110.toString(), null, 8);
                            break;
                        case 1387462577:
                            if (!event3.equals("EVENT_CAPSULE_CLICK")) {
                            }
                            Intrinsics.checkNotNull(xVar, str);
                            InterfaceC0831e interfaceC0831e3 = (InterfaceC0831e) xVar;
                            o.d("StateMachine", "StateEventManager", "CAPSULE_EVENT_DATA: supApp=" + interfaceC0831e3.b() + ", liveSize=" + interfaceC0831e3.a() + ", supCard=" + interfaceC0831e3.f() + ", forceReminder=" + interfaceC0831e3.g(), null, 8);
                            break;
                        case 1402238938:
                            if (!event3.equals("EVENT_CAPSULE_SLIDE")) {
                            }
                            Intrinsics.checkNotNull(xVar, str);
                            InterfaceC0831e interfaceC0831e4 = (InterfaceC0831e) xVar;
                            o.d("StateMachine", "StateEventManager", "CAPSULE_EVENT_DATA: supApp=" + interfaceC0831e4.b() + ", liveSize=" + interfaceC0831e4.a() + ", supCard=" + interfaceC0831e4.f() + ", forceReminder=" + interfaceC0831e4.g(), null, 8);
                            break;
                        case 1610115101:
                            if (!event3.equals("EVENT_DATA_CAPSULE")) {
                            }
                            Intrinsics.checkNotNull(xVar, str);
                            InterfaceC0831e interfaceC0831e5 = (InterfaceC0831e) xVar;
                            o.d("StateMachine", "StateEventManager", "CAPSULE_EVENT_DATA: supApp=" + interfaceC0831e5.b() + ", liveSize=" + interfaceC0831e5.a() + ", supCard=" + interfaceC0831e5.f() + ", forceReminder=" + interfaceC0831e5.g(), null, 8);
                            break;
                        case 1701633902:
                            if (!event3.equals(obj7)) {
                            }
                            x xVar4 = xVar;
                            Intrinsics.checkNotNull(xVar4, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.ExpandShrinkEventData");
                            com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.q qVar3 = (com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.q) xVar4;
                            int iA13 = qVar3.a();
                            boolean zE11 = qVar3.e();
                            int iD11 = qVar3.d();
                            Integer numValueOf3 = Integer.valueOf(qVar3.c.c());
                            qVarY = qVar3.y();
                            if (qVarY != null) {
                                numValueOf = Integer.valueOf(qVarY.v());
                            } else {
                                numValueOf = null;
                            }
                            o.d("StateMachine", "StateEventManager", event3 + ": liveSize=" + iA13 + ", alwaysReminder=" + zE11 + ", transientReminderSize=" + iD11 + " cardLiveSize=" + numValueOf3 + " instantCardSize=" + numValueOf + " isStatusBarCapsuleShown=" + qVar3.a.u(), null, 8);
                            break;
                    }
                }
                str3 = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.InstantCardEventData";
                obj5 = "EVENT_INSTANT_CARD_TIME_OUT";
                obj6 = "START_STATE";
                z3 = false;
                z4 = z3;
                aVar = event.f;
                if (z4) {
                    i.f(event2, aVar);
                    xVar = xVar2;
                    obj7 = obj2;
                } else {
                    xVar = xVar2;
                    if (event2 instanceof M) {
                        obj7 = obj2;
                        i.f(event2, aVar);
                    } else {
                        obj7 = obj2;
                        i.f(event2, aVar);
                    }
                }
                o.d("StateMachine", "StateEventManager", "raiseEvent:".concat(event3), null, 8);
                switch (event3.hashCode()) {
                    case -2106236205:
                        if (!event3.equals("EVENT_KEYGUARD_ON")) {
                        }
                        Intrinsics.checkNotNull(xVar, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.SystemEventData");
                        O o7 = (O) xVar;
                        o.d("StateMachine", "StateEventManager", "SYSTEM_EVENT_DATA: liveSize=" + o7.a() + ", alwaysReminder=" + o7.e() + ", transientReminderSize=" + o7.d(), null, 8);
                        break;
                    case -2075464700:
                        if (!event3.equals("EVENT_CARD_TOUCH_OUT")) {
                        }
                        Intrinsics.checkNotNull(xVar, str4);
                        InterfaceC0839m interfaceC0839m10 = (InterfaceC0839m) xVar;
                        boolean zB112 = interfaceC0839m10.b();
                        int iC10 = interfaceC0839m10.c();
                        int iU10 = interfaceC0839m10.u();
                        boolean zE12 = interfaceC0839m10.e();
                        int iP10 = interfaceC0839m10.p();
                        int iD12 = interfaceC0839m10.d();
                        boolean zS10 = interfaceC0839m10.s();
                        StringBuilder sb111 = new StringBuilder("CARD_EVENT_DATA: supApp=");
                        sb111.append(zB112);
                        sb111.append(", cardLiveSize=");
                        sb111.append(iC10);
                        sb111.append(", capsuleLiveSize=");
                        sb111.append(iU10);
                        sb111.append(", alwaysReminder=");
                        sb111.append(zE12);
                        sb111.append(", cardsLevel=");
                        com.heytap.log.a.x(sb111, iP10, ", transientReminderSize=", iD12, ", popupMenuShow=");
                        sb111.append(zS10);
                        o.d("StateMachine", "StateEventManager", sb111.toString(), null, 8);
                        break;
                    case -2064968017:
                        if (!event3.equals("EVENT_CARD_LONG_CLICK")) {
                        }
                        Intrinsics.checkNotNull(xVar, str4);
                        InterfaceC0839m interfaceC0839m11 = (InterfaceC0839m) xVar;
                        boolean zB113 = interfaceC0839m11.b();
                        int iC11 = interfaceC0839m11.c();
                        int iU11 = interfaceC0839m11.u();
                        boolean zE13 = interfaceC0839m11.e();
                        int iP11 = interfaceC0839m11.p();
                        int iD13 = interfaceC0839m11.d();
                        boolean zS11 = interfaceC0839m11.s();
                        StringBuilder sb112 = new StringBuilder("CARD_EVENT_DATA: supApp=");
                        sb112.append(zB113);
                        sb112.append(", cardLiveSize=");
                        sb112.append(iC11);
                        sb112.append(", capsuleLiveSize=");
                        sb112.append(iU11);
                        sb112.append(", alwaysReminder=");
                        sb112.append(zE13);
                        sb112.append(", cardsLevel=");
                        com.heytap.log.a.x(sb112, iP11, ", transientReminderSize=", iD13, ", popupMenuShow=");
                        sb112.append(zS11);
                        o.d("StateMachine", "StateEventManager", sb112.toString(), null, 8);
                        break;
                    case -1828661779:
                        if (!event3.equals("EVENT_DISPLAY_OFF")) {
                        }
                        Intrinsics.checkNotNull(xVar, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.SystemEventData");
                        O o8 = (O) xVar;
                        o.d("StateMachine", "StateEventManager", "SYSTEM_EVENT_DATA: liveSize=" + o8.a() + ", alwaysReminder=" + o8.e() + ", transientReminderSize=" + o8.d(), null, 8);
                        break;
                    case -1632659888:
                        if (!event3.equals("EVENT_CARD_BOTTOM_SWIPE")) {
                        }
                        Intrinsics.checkNotNull(xVar, str4);
                        InterfaceC0839m interfaceC0839m12 = (InterfaceC0839m) xVar;
                        boolean zB114 = interfaceC0839m12.b();
                        int iC12 = interfaceC0839m12.c();
                        int iU12 = interfaceC0839m12.u();
                        boolean zE14 = interfaceC0839m12.e();
                        int iP12 = interfaceC0839m12.p();
                        int iD14 = interfaceC0839m12.d();
                        boolean zS12 = interfaceC0839m12.s();
                        StringBuilder sb113 = new StringBuilder("CARD_EVENT_DATA: supApp=");
                        sb113.append(zB114);
                        sb113.append(", cardLiveSize=");
                        sb113.append(iC12);
                        sb113.append(", capsuleLiveSize=");
                        sb113.append(iU12);
                        sb113.append(", alwaysReminder=");
                        sb113.append(zE14);
                        sb113.append(", cardsLevel=");
                        com.heytap.log.a.x(sb113, iP12, ", transientReminderSize=", iD14, ", popupMenuShow=");
                        sb113.append(zS12);
                        o.d("StateMachine", "StateEventManager", sb113.toString(), null, 8);
                        break;
                    case -1406485114:
                        if (!event3.equals("EVENT_CARD_TOP_SWIPE")) {
                        }
                        Intrinsics.checkNotNull(xVar, str4);
                        InterfaceC0839m interfaceC0839m13 = (InterfaceC0839m) xVar;
                        boolean zB115 = interfaceC0839m13.b();
                        int iC13 = interfaceC0839m13.c();
                        int iU13 = interfaceC0839m13.u();
                        boolean zE15 = interfaceC0839m13.e();
                        int iP13 = interfaceC0839m13.p();
                        int iD15 = interfaceC0839m13.d();
                        boolean zS13 = interfaceC0839m13.s();
                        StringBuilder sb114 = new StringBuilder("CARD_EVENT_DATA: supApp=");
                        sb114.append(zB115);
                        sb114.append(", cardLiveSize=");
                        sb114.append(iC13);
                        sb114.append(", capsuleLiveSize=");
                        sb114.append(iU13);
                        sb114.append(", alwaysReminder=");
                        sb114.append(zE15);
                        sb114.append(", cardsLevel=");
                        com.heytap.log.a.x(sb114, iP13, ", transientReminderSize=", iD15, ", popupMenuShow=");
                        sb114.append(zS13);
                        o.d("StateMachine", "StateEventManager", sb114.toString(), null, 8);
                        break;
                    case -1279837231:
                        if (!event3.equals("EVENT_DATA_INSTANT")) {
                        }
                        Intrinsics.checkNotNull(xVar, str3);
                        C c13 = (C) xVar;
                        boolean zB116 = c13.b();
                        int iA14 = c13.a();
                        boolean zR12 = c13.r();
                        boolean zN12 = c13.n();
                        Enum enumW12 = c13.w();
                        int iL12 = c13.l();
                        int iV12 = c13.v();
                        StringBuilder sb115 = new StringBuilder("INSTANT_EVENT_DATA: supApp=");
                        sb115.append(zB116);
                        sb115.append(", liveSize=");
                        sb115.append(iA14);
                        sb115.append(", hasAlwaysReminder=");
                        com.heytap.log.a.A(sb115, zR12, ", expandable=", zN12, ", instantCardModel=");
                        sb115.append(enumW12);
                        sb115.append(", instantLevel=");
                        sb115.append(iL12);
                        sb115.append(", instantCardSize=");
                        sb115.append(iV12);
                        o.d("StateMachine", "StateEventManager", sb115.toString(), null, 8);
                        break;
                    case -1150780654:
                        if (!event3.equals(obj8)) {
                        }
                        Intrinsics.checkNotNull(xVar, str4);
                        InterfaceC0839m interfaceC0839m14 = (InterfaceC0839m) xVar;
                        boolean zB117 = interfaceC0839m14.b();
                        int iC14 = interfaceC0839m14.c();
                        int iU14 = interfaceC0839m14.u();
                        boolean zE16 = interfaceC0839m14.e();
                        int iP14 = interfaceC0839m14.p();
                        int iD16 = interfaceC0839m14.d();
                        boolean zS14 = interfaceC0839m14.s();
                        StringBuilder sb116 = new StringBuilder("CARD_EVENT_DATA: supApp=");
                        sb116.append(zB117);
                        sb116.append(", cardLiveSize=");
                        sb116.append(iC14);
                        sb116.append(", capsuleLiveSize=");
                        sb116.append(iU14);
                        sb116.append(", alwaysReminder=");
                        sb116.append(zE16);
                        sb116.append(", cardsLevel=");
                        com.heytap.log.a.x(sb116, iP14, ", transientReminderSize=", iD16, ", popupMenuShow=");
                        sb116.append(zS14);
                        o.d("StateMachine", "StateEventManager", sb116.toString(), null, 8);
                        break;
                    case -982648750:
                        if (!event3.equals(obj9)) {
                        }
                        Intrinsics.checkNotNull(xVar, str3);
                        C c14 = (C) xVar;
                        boolean zB118 = c14.b();
                        int iA15 = c14.a();
                        boolean zR13 = c14.r();
                        boolean zN13 = c14.n();
                        Enum enumW13 = c14.w();
                        int iL13 = c14.l();
                        int iV13 = c14.v();
                        StringBuilder sb117 = new StringBuilder("INSTANT_EVENT_DATA: supApp=");
                        sb117.append(zB118);
                        sb117.append(", liveSize=");
                        sb117.append(iA15);
                        sb117.append(", hasAlwaysReminder=");
                        com.heytap.log.a.A(sb117, zR13, ", expandable=", zN13, ", instantCardModel=");
                        sb117.append(enumW13);
                        sb117.append(", instantLevel=");
                        sb117.append(iL13);
                        sb117.append(", instantCardSize=");
                        sb117.append(iV13);
                        o.d("StateMachine", "StateEventManager", sb117.toString(), null, 8);
                        break;
                    case -927034905:
                        if (!event3.equals(obj10)) {
                        }
                        Intrinsics.checkNotNull(xVar, str3);
                        C c15 = (C) xVar;
                        boolean zB119 = c15.b();
                        int iA16 = c15.a();
                        boolean zR14 = c15.r();
                        boolean zN14 = c15.n();
                        Enum enumW14 = c15.w();
                        int iL14 = c15.l();
                        int iV14 = c15.v();
                        StringBuilder sb118 = new StringBuilder("INSTANT_EVENT_DATA: supApp=");
                        sb118.append(zB119);
                        sb118.append(", liveSize=");
                        sb118.append(iA16);
                        sb118.append(", hasAlwaysReminder=");
                        com.heytap.log.a.A(sb118, zR14, ", expandable=", zN14, ", instantCardModel=");
                        sb118.append(enumW14);
                        sb118.append(", instantLevel=");
                        sb118.append(iL14);
                        sb118.append(", instantCardSize=");
                        sb118.append(iV14);
                        o.d("StateMachine", "StateEventManager", sb118.toString(), null, 8);
                        break;
                    case -868813093:
                        if (!event3.equals(obj11)) {
                        }
                        Intrinsics.checkNotNull(xVar, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.SystemEventData");
                        O o9 = (O) xVar;
                        o.d("StateMachine", "StateEventManager", "SYSTEM_EVENT_DATA: liveSize=" + o9.a() + ", alwaysReminder=" + o9.e() + ", transientReminderSize=" + o9.d(), null, 8);
                        break;
                    case -586311358:
                        if (!event3.equals(obj12)) {
                        }
                        Intrinsics.checkNotNull(xVar, str3);
                        C c16 = (C) xVar;
                        boolean zB1110 = c16.b();
                        int iA17 = c16.a();
                        boolean zR15 = c16.r();
                        boolean zN15 = c16.n();
                        Enum enumW15 = c16.w();
                        int iL15 = c16.l();
                        int iV15 = c16.v();
                        StringBuilder sb119 = new StringBuilder("INSTANT_EVENT_DATA: supApp=");
                        sb119.append(zB1110);
                        sb119.append(", liveSize=");
                        sb119.append(iA17);
                        sb119.append(", hasAlwaysReminder=");
                        com.heytap.log.a.A(sb119, zR15, ", expandable=", zN15, ", instantCardModel=");
                        sb119.append(enumW15);
                        sb119.append(", instantLevel=");
                        sb119.append(iL15);
                        sb119.append(", instantCardSize=");
                        sb119.append(iV15);
                        o.d("StateMachine", "StateEventManager", sb119.toString(), null, 8);
                        break;
                    case -575438242:
                        if (!event3.equals(obj13)) {
                        }
                        Intrinsics.checkNotNull(xVar, str4);
                        InterfaceC0839m interfaceC0839m15 = (InterfaceC0839m) xVar;
                        boolean zB1111 = interfaceC0839m15.b();
                        int iC15 = interfaceC0839m15.c();
                        int iU15 = interfaceC0839m15.u();
                        boolean zE17 = interfaceC0839m15.e();
                        int iP15 = interfaceC0839m15.p();
                        int iD17 = interfaceC0839m15.d();
                        boolean zS15 = interfaceC0839m15.s();
                        StringBuilder sb1110 = new StringBuilder("CARD_EVENT_DATA: supApp=");
                        sb1110.append(zB1111);
                        sb1110.append(", cardLiveSize=");
                        sb1110.append(iC15);
                        sb1110.append(", capsuleLiveSize=");
                        sb1110.append(iU15);
                        sb1110.append(", alwaysReminder=");
                        sb1110.append(zE17);
                        sb1110.append(", cardsLevel=");
                        com.heytap.log.a.x(sb1110, iP15, ", transientReminderSize=", iD17, ", popupMenuShow=");
                        sb1110.append(zS15);
                        o.d("StateMachine", "StateEventManager", sb1110.toString(), null, 8);
                        break;
                    case -560661881:
                        if (!event3.equals(obj14)) {
                        }
                        Intrinsics.checkNotNull(xVar, str4);
                        InterfaceC0839m interfaceC0839m16 = (InterfaceC0839m) xVar;
                        boolean zB1112 = interfaceC0839m16.b();
                        int iC16 = interfaceC0839m16.c();
                        int iU16 = interfaceC0839m16.u();
                        boolean zE18 = interfaceC0839m16.e();
                        int iP16 = interfaceC0839m16.p();
                        int iD18 = interfaceC0839m16.d();
                        boolean zS16 = interfaceC0839m16.s();
                        StringBuilder sb1111 = new StringBuilder("CARD_EVENT_DATA: supApp=");
                        sb1111.append(zB1112);
                        sb1111.append(", cardLiveSize=");
                        sb1111.append(iC16);
                        sb1111.append(", capsuleLiveSize=");
                        sb1111.append(iU16);
                        sb1111.append(", alwaysReminder=");
                        sb1111.append(zE18);
                        sb1111.append(", cardsLevel=");
                        com.heytap.log.a.x(sb1111, iP16, ", transientReminderSize=", iD18, ", popupMenuShow=");
                        sb1111.append(zS16);
                        o.d("StateMachine", "StateEventManager", sb1111.toString(), null, 8);
                        break;
                    case -555057508:
                        if (!event3.equals(obj15)) {
                        }
                        Intrinsics.checkNotNull(xVar, str3);
                        C c17 = (C) xVar;
                        boolean zB1113 = c17.b();
                        int iA18 = c17.a();
                        boolean zR16 = c17.r();
                        boolean zN16 = c17.n();
                        Enum enumW16 = c17.w();
                        int iL16 = c17.l();
                        int iV16 = c17.v();
                        StringBuilder sb1112 = new StringBuilder("INSTANT_EVENT_DATA: supApp=");
                        sb1112.append(zB1113);
                        sb1112.append(", liveSize=");
                        sb1112.append(iA18);
                        sb1112.append(", hasAlwaysReminder=");
                        com.heytap.log.a.A(sb1112, zR16, ", expandable=", zN16, ", instantCardModel=");
                        sb1112.append(enumW16);
                        sb1112.append(", instantLevel=");
                        sb1112.append(iL16);
                        sb1112.append(", instantCardSize=");
                        sb1112.append(iV16);
                        o.d("StateMachine", "StateEventManager", sb1112.toString(), null, 8);
                        break;
                    case -540281147:
                        if (!event3.equals(obj16)) {
                        }
                        Intrinsics.checkNotNull(xVar, str3);
                        C c18 = (C) xVar;
                        boolean zB1114 = c18.b();
                        int iA19 = c18.a();
                        boolean zR17 = c18.r();
                        boolean zN17 = c18.n();
                        Enum enumW17 = c18.w();
                        int iL17 = c18.l();
                        int iV17 = c18.v();
                        StringBuilder sb1113 = new StringBuilder("INSTANT_EVENT_DATA: supApp=");
                        sb1113.append(zB1114);
                        sb1113.append(", liveSize=");
                        sb1113.append(iA19);
                        sb1113.append(", hasAlwaysReminder=");
                        com.heytap.log.a.A(sb1113, zR17, ", expandable=", zN17, ", instantCardModel=");
                        sb1113.append(enumW17);
                        sb1113.append(", instantLevel=");
                        sb1113.append(iL17);
                        sb1113.append(", instantCardSize=");
                        sb1113.append(iV17);
                        o.d("StateMachine", "StateEventManager", sb1113.toString(), null, 8);
                        break;
                    case -353690106:
                        if (!event3.equals(obj17)) {
                        }
                        Intrinsics.checkNotNull(xVar, str4);
                        InterfaceC0839m interfaceC0839m17 = (InterfaceC0839m) xVar;
                        boolean zB1115 = interfaceC0839m17.b();
                        int iC17 = interfaceC0839m17.c();
                        int iU17 = interfaceC0839m17.u();
                        boolean zE19 = interfaceC0839m17.e();
                        int iP17 = interfaceC0839m17.p();
                        int iD19 = interfaceC0839m17.d();
                        boolean zS17 = interfaceC0839m17.s();
                        StringBuilder sb1114 = new StringBuilder("CARD_EVENT_DATA: supApp=");
                        sb1114.append(zB1115);
                        sb1114.append(", cardLiveSize=");
                        sb1114.append(iC17);
                        sb1114.append(", capsuleLiveSize=");
                        sb1114.append(iU17);
                        sb1114.append(", alwaysReminder=");
                        sb1114.append(zE19);
                        sb1114.append(", cardsLevel=");
                        com.heytap.log.a.x(sb1114, iP17, ", transientReminderSize=", iD19, ", popupMenuShow=");
                        sb1114.append(zS17);
                        o.d("StateMachine", "StateEventManager", sb1114.toString(), null, 8);
                        break;
                    case 50838867:
                        if (!event3.equals(obj18)) {
                        }
                        Intrinsics.checkNotNull(xVar, str4);
                        InterfaceC0839m interfaceC0839m18 = (InterfaceC0839m) xVar;
                        boolean zB1116 = interfaceC0839m18.b();
                        int iC18 = interfaceC0839m18.c();
                        int iU18 = interfaceC0839m18.u();
                        boolean zE110 = interfaceC0839m18.e();
                        int iP18 = interfaceC0839m18.p();
                        int iD110 = interfaceC0839m18.d();
                        boolean zS18 = interfaceC0839m18.s();
                        StringBuilder sb1115 = new StringBuilder("CARD_EVENT_DATA: supApp=");
                        sb1115.append(zB1116);
                        sb1115.append(", cardLiveSize=");
                        sb1115.append(iC18);
                        sb1115.append(", capsuleLiveSize=");
                        sb1115.append(iU18);
                        sb1115.append(", alwaysReminder=");
                        sb1115.append(zE110);
                        sb1115.append(", cardsLevel=");
                        com.heytap.log.a.x(sb1115, iP18, ", transientReminderSize=", iD110, ", popupMenuShow=");
                        sb1115.append(zS18);
                        o.d("StateMachine", "StateEventManager", sb1115.toString(), null, 8);
                        break;
                    case 82668228:
                        if (!event3.equals(obj19)) {
                        }
                        Intrinsics.checkNotNull(xVar, str3);
                        C c19 = (C) xVar;
                        boolean zB1117 = c19.b();
                        int iA110 = c19.a();
                        boolean zR18 = c19.r();
                        boolean zN18 = c19.n();
                        Enum enumW18 = c19.w();
                        int iL18 = c19.l();
                        int iV18 = c19.v();
                        StringBuilder sb1116 = new StringBuilder("INSTANT_EVENT_DATA: supApp=");
                        sb1116.append(zB1117);
                        sb1116.append(", liveSize=");
                        sb1116.append(iA110);
                        sb1116.append(", hasAlwaysReminder=");
                        com.heytap.log.a.A(sb1116, zR18, ", expandable=", zN18, ", instantCardModel=");
                        sb1116.append(enumW18);
                        sb1116.append(", instantLevel=");
                        sb1116.append(iL18);
                        sb1116.append(", instantCardSize=");
                        sb1116.append(iV18);
                        o.d("StateMachine", "StateEventManager", sb1116.toString(), null, 8);
                        break;
                    case 444873683:
                        if (!event3.equals(obj)) {
                        }
                        Intrinsics.checkNotNull(xVar, str);
                        InterfaceC0831e interfaceC0831e6 = (InterfaceC0831e) xVar;
                        o.d("StateMachine", "StateEventManager", "CAPSULE_EVENT_DATA: supApp=" + interfaceC0831e6.b() + ", liveSize=" + interfaceC0831e6.a() + ", supCard=" + interfaceC0831e6.f() + ", forceReminder=" + interfaceC0831e6.g(), null, 8);
                        break;
                    case 598690601:
                        if (!event3.equals(obj20)) {
                        }
                        Intrinsics.checkNotNull(xVar, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.SystemEventData");
                        O o10 = (O) xVar;
                        o.d("StateMachine", "StateEventManager", "SYSTEM_EVENT_DATA: liveSize=" + o10.a() + ", alwaysReminder=" + o10.e() + ", transientReminderSize=" + o10.d(), null, 8);
                        break;
                    case 850654524:
                        if (!event3.equals(obj21)) {
                        }
                        Intrinsics.checkNotNull(xVar, str);
                        InterfaceC0831e interfaceC0831e7 = (InterfaceC0831e) xVar;
                        o.d("StateMachine", "StateEventManager", "CAPSULE_EVENT_DATA: supApp=" + interfaceC0831e7.b() + ", liveSize=" + interfaceC0831e7.a() + ", supCard=" + interfaceC0831e7.f() + ", forceReminder=" + interfaceC0831e7.g(), null, 8);
                        break;
                    case 910842241:
                        if (!event3.equals(obj22)) {
                        }
                        Intrinsics.checkNotNull(xVar, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.SystemEventData");
                        O o11 = (O) xVar;
                        o.d("StateMachine", "StateEventManager", "SYSTEM_EVENT_DATA: liveSize=" + o11.a() + ", alwaysReminder=" + o11.e() + ", transientReminderSize=" + o11.d(), null, 8);
                        break;
                    case 1149112625:
                        if (!event3.equals(obj3)) {
                        }
                        Intrinsics.checkNotNull(xVar, str3);
                        C c110 = (C) xVar;
                        boolean zB1118 = c110.b();
                        int iA111 = c110.a();
                        boolean zR19 = c110.r();
                        boolean zN19 = c110.n();
                        Enum enumW19 = c110.w();
                        int iL19 = c110.l();
                        int iV19 = c110.v();
                        StringBuilder sb1117 = new StringBuilder("INSTANT_EVENT_DATA: supApp=");
                        sb1117.append(zB1118);
                        sb1117.append(", liveSize=");
                        sb1117.append(iA111);
                        sb1117.append(", hasAlwaysReminder=");
                        com.heytap.log.a.A(sb1117, zR19, ", expandable=", zN19, ", instantCardModel=");
                        sb1117.append(enumW19);
                        sb1117.append(", instantLevel=");
                        sb1117.append(iL19);
                        sb1117.append(", instantCardSize=");
                        sb1117.append(iV19);
                        o.d("StateMachine", "StateEventManager", sb1117.toString(), null, 8);
                        break;
                    case 1218367752:
                        if (!event3.equals(obj5)) {
                        }
                        Intrinsics.checkNotNull(xVar, str3);
                        C c111 = (C) xVar;
                        boolean zB1119 = c111.b();
                        int iA112 = c111.a();
                        boolean zR110 = c111.r();
                        boolean zN110 = c111.n();
                        Enum enumW110 = c111.w();
                        int iL110 = c111.l();
                        int iV110 = c111.v();
                        StringBuilder sb1118 = new StringBuilder("INSTANT_EVENT_DATA: supApp=");
                        sb1118.append(zB1119);
                        sb1118.append(", liveSize=");
                        sb1118.append(iA112);
                        sb1118.append(", hasAlwaysReminder=");
                        com.heytap.log.a.A(sb1118, zR110, ", expandable=", zN110, ", instantCardModel=");
                        sb1118.append(enumW110);
                        sb1118.append(", instantLevel=");
                        sb1118.append(iL110);
                        sb1118.append(", instantCardSize=");
                        sb1118.append(iV110);
                        o.d("StateMachine", "StateEventManager", sb1118.toString(), null, 8);
                        break;
                    case 1315534847:
                        if (!event3.equals("EVENT_EXPAND")) {
                        }
                        x xVar5 = xVar;
                        Intrinsics.checkNotNull(xVar5, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.ExpandShrinkEventData");
                        com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.q qVar4 = (com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.q) xVar5;
                        int iA113 = qVar4.a();
                        boolean zE111 = qVar4.e();
                        int iD111 = qVar4.d();
                        Integer numValueOf4 = Integer.valueOf(qVar4.c.c());
                        qVarY = qVar4.y();
                        if (qVarY != null) {
                            numValueOf = Integer.valueOf(qVarY.v());
                        } else {
                            numValueOf = null;
                        }
                        o.d("StateMachine", "StateEventManager", event3 + ": liveSize=" + iA113 + ", alwaysReminder=" + zE111 + ", transientReminderSize=" + iD111 + " cardLiveSize=" + numValueOf4 + " instantCardSize=" + numValueOf + " isStatusBarCapsuleShown=" + qVar4.a.u(), null, 8);
                        break;
                    case 1326688839:
                        if (!event3.equals("EVENT_INSTANT_CARD_NOTIFICATION_OFF")) {
                        }
                        Intrinsics.checkNotNull(xVar, str3);
                        C c112 = (C) xVar;
                        boolean zB11110 = c112.b();
                        int iA114 = c112.a();
                        boolean zR111 = c112.r();
                        boolean zN111 = c112.n();
                        Enum enumW111 = c112.w();
                        int iL111 = c112.l();
                        int iV111 = c112.v();
                        StringBuilder sb1119 = new StringBuilder("INSTANT_EVENT_DATA: supApp=");
                        sb1119.append(zB11110);
                        sb1119.append(", liveSize=");
                        sb1119.append(iA114);
                        sb1119.append(", hasAlwaysReminder=");
                        com.heytap.log.a.A(sb1119, zR111, ", expandable=", zN111, ", instantCardModel=");
                        sb1119.append(enumW111);
                        sb1119.append(", instantLevel=");
                        sb1119.append(iL111);
                        sb1119.append(", instantCardSize=");
                        sb1119.append(iV111);
                        o.d("StateMachine", "StateEventManager", sb1119.toString(), null, 8);
                        break;
                    case 1379539269:
                        if (event3.equals("EVENT_CARD_NOTIFICATION_OFF")) {
                            Intrinsics.checkNotNull(xVar, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.SystemEventData");
                            O o12 = (O) xVar;
                            o.d("StateMachine", "StateEventManager", "SYSTEM_EVENT_DATA: liveSize=" + o12.a() + ", alwaysReminder=" + o12.e() + ", transientReminderSize=" + o12.d(), null, 8);
                            break;
                        }
                        break;
                    case 1380325611:
                        if (!event3.equals("EVENT_INSTANT_NAVIGATION_BAR")) {
                        }
                        Intrinsics.checkNotNull(xVar, str3);
                        C c113 = (C) xVar;
                        boolean zB11111 = c113.b();
                        int iA115 = c113.a();
                        boolean zR112 = c113.r();
                        boolean zN112 = c113.n();
                        Enum enumW112 = c113.w();
                        int iL112 = c113.l();
                        int iV112 = c113.v();
                        StringBuilder sb11110 = new StringBuilder("INSTANT_EVENT_DATA: supApp=");
                        sb11110.append(zB11111);
                        sb11110.append(", liveSize=");
                        sb11110.append(iA115);
                        sb11110.append(", hasAlwaysReminder=");
                        com.heytap.log.a.A(sb11110, zR112, ", expandable=", zN112, ", instantCardModel=");
                        sb11110.append(enumW112);
                        sb11110.append(", instantLevel=");
                        sb11110.append(iL112);
                        sb11110.append(", instantCardSize=");
                        sb11110.append(iV112);
                        o.d("StateMachine", "StateEventManager", sb11110.toString(), null, 8);
                        break;
                    case 1387462577:
                        if (!event3.equals("EVENT_CAPSULE_CLICK")) {
                        }
                        Intrinsics.checkNotNull(xVar, str);
                        InterfaceC0831e interfaceC0831e8 = (InterfaceC0831e) xVar;
                        o.d("StateMachine", "StateEventManager", "CAPSULE_EVENT_DATA: supApp=" + interfaceC0831e8.b() + ", liveSize=" + interfaceC0831e8.a() + ", supCard=" + interfaceC0831e8.f() + ", forceReminder=" + interfaceC0831e8.g(), null, 8);
                        break;
                    case 1402238938:
                        if (!event3.equals("EVENT_CAPSULE_SLIDE")) {
                        }
                        Intrinsics.checkNotNull(xVar, str);
                        InterfaceC0831e interfaceC0831e9 = (InterfaceC0831e) xVar;
                        o.d("StateMachine", "StateEventManager", "CAPSULE_EVENT_DATA: supApp=" + interfaceC0831e9.b() + ", liveSize=" + interfaceC0831e9.a() + ", supCard=" + interfaceC0831e9.f() + ", forceReminder=" + interfaceC0831e9.g(), null, 8);
                        break;
                    case 1610115101:
                        if (!event3.equals("EVENT_DATA_CAPSULE")) {
                        }
                        Intrinsics.checkNotNull(xVar, str);
                        InterfaceC0831e interfaceC0831e10 = (InterfaceC0831e) xVar;
                        o.d("StateMachine", "StateEventManager", "CAPSULE_EVENT_DATA: supApp=" + interfaceC0831e10.b() + ", liveSize=" + interfaceC0831e10.a() + ", supCard=" + interfaceC0831e10.f() + ", forceReminder=" + interfaceC0831e10.g(), null, 8);
                        break;
                    case 1701633902:
                        if (!event3.equals(obj7)) {
                        }
                        x xVar6 = xVar;
                        Intrinsics.checkNotNull(xVar6, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.ExpandShrinkEventData");
                        com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.q qVar5 = (com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.q) xVar6;
                        int iA116 = qVar5.a();
                        boolean zE112 = qVar5.e();
                        int iD112 = qVar5.d();
                        Integer numValueOf5 = Integer.valueOf(qVar5.c.c());
                        qVarY = qVar5.y();
                        if (qVarY != null) {
                            numValueOf = Integer.valueOf(qVarY.v());
                        } else {
                            numValueOf = null;
                        }
                        o.d("StateMachine", "StateEventManager", event3 + ": liveSize=" + iA116 + ", alwaysReminder=" + zE112 + ", transientReminderSize=" + iD112 + " cardLiveSize=" + numValueOf5 + " instantCardSize=" + numValueOf + " isStatusBarCapsuleShown=" + qVar5.a.u(), null, 8);
                        break;
                }
            }
            str3 = "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.InstantCardEventData";
            obj5 = "EVENT_INSTANT_CARD_TIME_OUT";
            obj6 = "START_STATE";
            z3 = true;
            z4 = z3;
            aVar = event.f;
            if (z4) {
                i.f(event2, aVar);
                xVar = xVar2;
                obj7 = obj2;
            } else {
                xVar = xVar2;
                if (event2 instanceof M) {
                    obj7 = obj2;
                    i.f(event2, aVar);
                } else {
                    obj7 = obj2;
                    i.f(event2, aVar);
                }
            }
            o.d("StateMachine", "StateEventManager", "raiseEvent:".concat(event3), null, 8);
            switch (event3.hashCode()) {
                case -2106236205:
                    if (!event3.equals("EVENT_KEYGUARD_ON")) {
                    }
                    Intrinsics.checkNotNull(xVar, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.SystemEventData");
                    O o13 = (O) xVar;
                    o.d("StateMachine", "StateEventManager", "SYSTEM_EVENT_DATA: liveSize=" + o13.a() + ", alwaysReminder=" + o13.e() + ", transientReminderSize=" + o13.d(), null, 8);
                    break;
                case -2075464700:
                    if (!event3.equals("EVENT_CARD_TOUCH_OUT")) {
                    }
                    Intrinsics.checkNotNull(xVar, str4);
                    InterfaceC0839m interfaceC0839m19 = (InterfaceC0839m) xVar;
                    boolean zB11112 = interfaceC0839m19.b();
                    int iC19 = interfaceC0839m19.c();
                    int iU19 = interfaceC0839m19.u();
                    boolean zE113 = interfaceC0839m19.e();
                    int iP19 = interfaceC0839m19.p();
                    int iD113 = interfaceC0839m19.d();
                    boolean zS19 = interfaceC0839m19.s();
                    StringBuilder sb11111 = new StringBuilder("CARD_EVENT_DATA: supApp=");
                    sb11111.append(zB11112);
                    sb11111.append(", cardLiveSize=");
                    sb11111.append(iC19);
                    sb11111.append(", capsuleLiveSize=");
                    sb11111.append(iU19);
                    sb11111.append(", alwaysReminder=");
                    sb11111.append(zE113);
                    sb11111.append(", cardsLevel=");
                    com.heytap.log.a.x(sb11111, iP19, ", transientReminderSize=", iD113, ", popupMenuShow=");
                    sb11111.append(zS19);
                    o.d("StateMachine", "StateEventManager", sb11111.toString(), null, 8);
                    break;
                case -2064968017:
                    if (!event3.equals("EVENT_CARD_LONG_CLICK")) {
                    }
                    Intrinsics.checkNotNull(xVar, str4);
                    InterfaceC0839m interfaceC0839m110 = (InterfaceC0839m) xVar;
                    boolean zB11113 = interfaceC0839m110.b();
                    int iC110 = interfaceC0839m110.c();
                    int iU110 = interfaceC0839m110.u();
                    boolean zE114 = interfaceC0839m110.e();
                    int iP110 = interfaceC0839m110.p();
                    int iD114 = interfaceC0839m110.d();
                    boolean zS110 = interfaceC0839m110.s();
                    StringBuilder sb11112 = new StringBuilder("CARD_EVENT_DATA: supApp=");
                    sb11112.append(zB11113);
                    sb11112.append(", cardLiveSize=");
                    sb11112.append(iC110);
                    sb11112.append(", capsuleLiveSize=");
                    sb11112.append(iU110);
                    sb11112.append(", alwaysReminder=");
                    sb11112.append(zE114);
                    sb11112.append(", cardsLevel=");
                    com.heytap.log.a.x(sb11112, iP110, ", transientReminderSize=", iD114, ", popupMenuShow=");
                    sb11112.append(zS110);
                    o.d("StateMachine", "StateEventManager", sb11112.toString(), null, 8);
                    break;
                case -1828661779:
                    if (!event3.equals("EVENT_DISPLAY_OFF")) {
                    }
                    Intrinsics.checkNotNull(xVar, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.SystemEventData");
                    O o14 = (O) xVar;
                    o.d("StateMachine", "StateEventManager", "SYSTEM_EVENT_DATA: liveSize=" + o14.a() + ", alwaysReminder=" + o14.e() + ", transientReminderSize=" + o14.d(), null, 8);
                    break;
                case -1632659888:
                    if (!event3.equals("EVENT_CARD_BOTTOM_SWIPE")) {
                    }
                    Intrinsics.checkNotNull(xVar, str4);
                    InterfaceC0839m interfaceC0839m111 = (InterfaceC0839m) xVar;
                    boolean zB11114 = interfaceC0839m111.b();
                    int iC111 = interfaceC0839m111.c();
                    int iU111 = interfaceC0839m111.u();
                    boolean zE115 = interfaceC0839m111.e();
                    int iP111 = interfaceC0839m111.p();
                    int iD115 = interfaceC0839m111.d();
                    boolean zS111 = interfaceC0839m111.s();
                    StringBuilder sb11113 = new StringBuilder("CARD_EVENT_DATA: supApp=");
                    sb11113.append(zB11114);
                    sb11113.append(", cardLiveSize=");
                    sb11113.append(iC111);
                    sb11113.append(", capsuleLiveSize=");
                    sb11113.append(iU111);
                    sb11113.append(", alwaysReminder=");
                    sb11113.append(zE115);
                    sb11113.append(", cardsLevel=");
                    com.heytap.log.a.x(sb11113, iP111, ", transientReminderSize=", iD115, ", popupMenuShow=");
                    sb11113.append(zS111);
                    o.d("StateMachine", "StateEventManager", sb11113.toString(), null, 8);
                    break;
                case -1406485114:
                    if (!event3.equals("EVENT_CARD_TOP_SWIPE")) {
                    }
                    Intrinsics.checkNotNull(xVar, str4);
                    InterfaceC0839m interfaceC0839m112 = (InterfaceC0839m) xVar;
                    boolean zB11115 = interfaceC0839m112.b();
                    int iC112 = interfaceC0839m112.c();
                    int iU112 = interfaceC0839m112.u();
                    boolean zE116 = interfaceC0839m112.e();
                    int iP112 = interfaceC0839m112.p();
                    int iD116 = interfaceC0839m112.d();
                    boolean zS112 = interfaceC0839m112.s();
                    StringBuilder sb11114 = new StringBuilder("CARD_EVENT_DATA: supApp=");
                    sb11114.append(zB11115);
                    sb11114.append(", cardLiveSize=");
                    sb11114.append(iC112);
                    sb11114.append(", capsuleLiveSize=");
                    sb11114.append(iU112);
                    sb11114.append(", alwaysReminder=");
                    sb11114.append(zE116);
                    sb11114.append(", cardsLevel=");
                    com.heytap.log.a.x(sb11114, iP112, ", transientReminderSize=", iD116, ", popupMenuShow=");
                    sb11114.append(zS112);
                    o.d("StateMachine", "StateEventManager", sb11114.toString(), null, 8);
                    break;
                case -1279837231:
                    if (!event3.equals("EVENT_DATA_INSTANT")) {
                    }
                    Intrinsics.checkNotNull(xVar, str3);
                    C c114 = (C) xVar;
                    boolean zB11116 = c114.b();
                    int iA117 = c114.a();
                    boolean zR113 = c114.r();
                    boolean zN113 = c114.n();
                    Enum enumW113 = c114.w();
                    int iL113 = c114.l();
                    int iV113 = c114.v();
                    StringBuilder sb11115 = new StringBuilder("INSTANT_EVENT_DATA: supApp=");
                    sb11115.append(zB11116);
                    sb11115.append(", liveSize=");
                    sb11115.append(iA117);
                    sb11115.append(", hasAlwaysReminder=");
                    com.heytap.log.a.A(sb11115, zR113, ", expandable=", zN113, ", instantCardModel=");
                    sb11115.append(enumW113);
                    sb11115.append(", instantLevel=");
                    sb11115.append(iL113);
                    sb11115.append(", instantCardSize=");
                    sb11115.append(iV113);
                    o.d("StateMachine", "StateEventManager", sb11115.toString(), null, 8);
                    break;
                case -1150780654:
                    if (!event3.equals(obj8)) {
                    }
                    Intrinsics.checkNotNull(xVar, str4);
                    InterfaceC0839m interfaceC0839m113 = (InterfaceC0839m) xVar;
                    boolean zB11117 = interfaceC0839m113.b();
                    int iC113 = interfaceC0839m113.c();
                    int iU113 = interfaceC0839m113.u();
                    boolean zE117 = interfaceC0839m113.e();
                    int iP113 = interfaceC0839m113.p();
                    int iD117 = interfaceC0839m113.d();
                    boolean zS113 = interfaceC0839m113.s();
                    StringBuilder sb11116 = new StringBuilder("CARD_EVENT_DATA: supApp=");
                    sb11116.append(zB11117);
                    sb11116.append(", cardLiveSize=");
                    sb11116.append(iC113);
                    sb11116.append(", capsuleLiveSize=");
                    sb11116.append(iU113);
                    sb11116.append(", alwaysReminder=");
                    sb11116.append(zE117);
                    sb11116.append(", cardsLevel=");
                    com.heytap.log.a.x(sb11116, iP113, ", transientReminderSize=", iD117, ", popupMenuShow=");
                    sb11116.append(zS113);
                    o.d("StateMachine", "StateEventManager", sb11116.toString(), null, 8);
                    break;
                case -982648750:
                    if (!event3.equals(obj9)) {
                    }
                    Intrinsics.checkNotNull(xVar, str3);
                    C c115 = (C) xVar;
                    boolean zB11118 = c115.b();
                    int iA118 = c115.a();
                    boolean zR114 = c115.r();
                    boolean zN114 = c115.n();
                    Enum enumW114 = c115.w();
                    int iL114 = c115.l();
                    int iV114 = c115.v();
                    StringBuilder sb11117 = new StringBuilder("INSTANT_EVENT_DATA: supApp=");
                    sb11117.append(zB11118);
                    sb11117.append(", liveSize=");
                    sb11117.append(iA118);
                    sb11117.append(", hasAlwaysReminder=");
                    com.heytap.log.a.A(sb11117, zR114, ", expandable=", zN114, ", instantCardModel=");
                    sb11117.append(enumW114);
                    sb11117.append(", instantLevel=");
                    sb11117.append(iL114);
                    sb11117.append(", instantCardSize=");
                    sb11117.append(iV114);
                    o.d("StateMachine", "StateEventManager", sb11117.toString(), null, 8);
                    break;
                case -927034905:
                    if (!event3.equals(obj10)) {
                    }
                    Intrinsics.checkNotNull(xVar, str3);
                    C c116 = (C) xVar;
                    boolean zB11119 = c116.b();
                    int iA119 = c116.a();
                    boolean zR115 = c116.r();
                    boolean zN115 = c116.n();
                    Enum enumW115 = c116.w();
                    int iL115 = c116.l();
                    int iV115 = c116.v();
                    StringBuilder sb11118 = new StringBuilder("INSTANT_EVENT_DATA: supApp=");
                    sb11118.append(zB11119);
                    sb11118.append(", liveSize=");
                    sb11118.append(iA119);
                    sb11118.append(", hasAlwaysReminder=");
                    com.heytap.log.a.A(sb11118, zR115, ", expandable=", zN115, ", instantCardModel=");
                    sb11118.append(enumW115);
                    sb11118.append(", instantLevel=");
                    sb11118.append(iL115);
                    sb11118.append(", instantCardSize=");
                    sb11118.append(iV115);
                    o.d("StateMachine", "StateEventManager", sb11118.toString(), null, 8);
                    break;
                case -868813093:
                    if (!event3.equals(obj11)) {
                    }
                    Intrinsics.checkNotNull(xVar, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.SystemEventData");
                    O o15 = (O) xVar;
                    o.d("StateMachine", "StateEventManager", "SYSTEM_EVENT_DATA: liveSize=" + o15.a() + ", alwaysReminder=" + o15.e() + ", transientReminderSize=" + o15.d(), null, 8);
                    break;
                case -586311358:
                    if (!event3.equals(obj12)) {
                    }
                    Intrinsics.checkNotNull(xVar, str3);
                    C c117 = (C) xVar;
                    boolean zB111110 = c117.b();
                    int iA1110 = c117.a();
                    boolean zR116 = c117.r();
                    boolean zN116 = c117.n();
                    Enum enumW116 = c117.w();
                    int iL116 = c117.l();
                    int iV116 = c117.v();
                    StringBuilder sb11119 = new StringBuilder("INSTANT_EVENT_DATA: supApp=");
                    sb11119.append(zB111110);
                    sb11119.append(", liveSize=");
                    sb11119.append(iA1110);
                    sb11119.append(", hasAlwaysReminder=");
                    com.heytap.log.a.A(sb11119, zR116, ", expandable=", zN116, ", instantCardModel=");
                    sb11119.append(enumW116);
                    sb11119.append(", instantLevel=");
                    sb11119.append(iL116);
                    sb11119.append(", instantCardSize=");
                    sb11119.append(iV116);
                    o.d("StateMachine", "StateEventManager", sb11119.toString(), null, 8);
                    break;
                case -575438242:
                    if (!event3.equals(obj13)) {
                    }
                    Intrinsics.checkNotNull(xVar, str4);
                    InterfaceC0839m interfaceC0839m114 = (InterfaceC0839m) xVar;
                    boolean zB111111 = interfaceC0839m114.b();
                    int iC114 = interfaceC0839m114.c();
                    int iU114 = interfaceC0839m114.u();
                    boolean zE118 = interfaceC0839m114.e();
                    int iP114 = interfaceC0839m114.p();
                    int iD118 = interfaceC0839m114.d();
                    boolean zS114 = interfaceC0839m114.s();
                    StringBuilder sb111110 = new StringBuilder("CARD_EVENT_DATA: supApp=");
                    sb111110.append(zB111111);
                    sb111110.append(", cardLiveSize=");
                    sb111110.append(iC114);
                    sb111110.append(", capsuleLiveSize=");
                    sb111110.append(iU114);
                    sb111110.append(", alwaysReminder=");
                    sb111110.append(zE118);
                    sb111110.append(", cardsLevel=");
                    com.heytap.log.a.x(sb111110, iP114, ", transientReminderSize=", iD118, ", popupMenuShow=");
                    sb111110.append(zS114);
                    o.d("StateMachine", "StateEventManager", sb111110.toString(), null, 8);
                    break;
                case -560661881:
                    if (!event3.equals(obj14)) {
                    }
                    Intrinsics.checkNotNull(xVar, str4);
                    InterfaceC0839m interfaceC0839m115 = (InterfaceC0839m) xVar;
                    boolean zB111112 = interfaceC0839m115.b();
                    int iC115 = interfaceC0839m115.c();
                    int iU115 = interfaceC0839m115.u();
                    boolean zE119 = interfaceC0839m115.e();
                    int iP115 = interfaceC0839m115.p();
                    int iD119 = interfaceC0839m115.d();
                    boolean zS115 = interfaceC0839m115.s();
                    StringBuilder sb111111 = new StringBuilder("CARD_EVENT_DATA: supApp=");
                    sb111111.append(zB111112);
                    sb111111.append(", cardLiveSize=");
                    sb111111.append(iC115);
                    sb111111.append(", capsuleLiveSize=");
                    sb111111.append(iU115);
                    sb111111.append(", alwaysReminder=");
                    sb111111.append(zE119);
                    sb111111.append(", cardsLevel=");
                    com.heytap.log.a.x(sb111111, iP115, ", transientReminderSize=", iD119, ", popupMenuShow=");
                    sb111111.append(zS115);
                    o.d("StateMachine", "StateEventManager", sb111111.toString(), null, 8);
                    break;
                case -555057508:
                    if (!event3.equals(obj15)) {
                    }
                    Intrinsics.checkNotNull(xVar, str3);
                    C c118 = (C) xVar;
                    boolean zB111113 = c118.b();
                    int iA1111 = c118.a();
                    boolean zR117 = c118.r();
                    boolean zN117 = c118.n();
                    Enum enumW117 = c118.w();
                    int iL117 = c118.l();
                    int iV117 = c118.v();
                    StringBuilder sb111112 = new StringBuilder("INSTANT_EVENT_DATA: supApp=");
                    sb111112.append(zB111113);
                    sb111112.append(", liveSize=");
                    sb111112.append(iA1111);
                    sb111112.append(", hasAlwaysReminder=");
                    com.heytap.log.a.A(sb111112, zR117, ", expandable=", zN117, ", instantCardModel=");
                    sb111112.append(enumW117);
                    sb111112.append(", instantLevel=");
                    sb111112.append(iL117);
                    sb111112.append(", instantCardSize=");
                    sb111112.append(iV117);
                    o.d("StateMachine", "StateEventManager", sb111112.toString(), null, 8);
                    break;
                case -540281147:
                    if (!event3.equals(obj16)) {
                    }
                    Intrinsics.checkNotNull(xVar, str3);
                    C c119 = (C) xVar;
                    boolean zB111114 = c119.b();
                    int iA1112 = c119.a();
                    boolean zR118 = c119.r();
                    boolean zN118 = c119.n();
                    Enum enumW118 = c119.w();
                    int iL118 = c119.l();
                    int iV118 = c119.v();
                    StringBuilder sb111113 = new StringBuilder("INSTANT_EVENT_DATA: supApp=");
                    sb111113.append(zB111114);
                    sb111113.append(", liveSize=");
                    sb111113.append(iA1112);
                    sb111113.append(", hasAlwaysReminder=");
                    com.heytap.log.a.A(sb111113, zR118, ", expandable=", zN118, ", instantCardModel=");
                    sb111113.append(enumW118);
                    sb111113.append(", instantLevel=");
                    sb111113.append(iL118);
                    sb111113.append(", instantCardSize=");
                    sb111113.append(iV118);
                    o.d("StateMachine", "StateEventManager", sb111113.toString(), null, 8);
                    break;
                case -353690106:
                    if (!event3.equals(obj17)) {
                    }
                    Intrinsics.checkNotNull(xVar, str4);
                    InterfaceC0839m interfaceC0839m116 = (InterfaceC0839m) xVar;
                    boolean zB111115 = interfaceC0839m116.b();
                    int iC116 = interfaceC0839m116.c();
                    int iU116 = interfaceC0839m116.u();
                    boolean zE1110 = interfaceC0839m116.e();
                    int iP116 = interfaceC0839m116.p();
                    int iD1110 = interfaceC0839m116.d();
                    boolean zS116 = interfaceC0839m116.s();
                    StringBuilder sb111114 = new StringBuilder("CARD_EVENT_DATA: supApp=");
                    sb111114.append(zB111115);
                    sb111114.append(", cardLiveSize=");
                    sb111114.append(iC116);
                    sb111114.append(", capsuleLiveSize=");
                    sb111114.append(iU116);
                    sb111114.append(", alwaysReminder=");
                    sb111114.append(zE1110);
                    sb111114.append(", cardsLevel=");
                    com.heytap.log.a.x(sb111114, iP116, ", transientReminderSize=", iD1110, ", popupMenuShow=");
                    sb111114.append(zS116);
                    o.d("StateMachine", "StateEventManager", sb111114.toString(), null, 8);
                    break;
                case 50838867:
                    if (!event3.equals(obj18)) {
                    }
                    Intrinsics.checkNotNull(xVar, str4);
                    InterfaceC0839m interfaceC0839m117 = (InterfaceC0839m) xVar;
                    boolean zB111116 = interfaceC0839m117.b();
                    int iC117 = interfaceC0839m117.c();
                    int iU117 = interfaceC0839m117.u();
                    boolean zE1111 = interfaceC0839m117.e();
                    int iP117 = interfaceC0839m117.p();
                    int iD1111 = interfaceC0839m117.d();
                    boolean zS117 = interfaceC0839m117.s();
                    StringBuilder sb111115 = new StringBuilder("CARD_EVENT_DATA: supApp=");
                    sb111115.append(zB111116);
                    sb111115.append(", cardLiveSize=");
                    sb111115.append(iC117);
                    sb111115.append(", capsuleLiveSize=");
                    sb111115.append(iU117);
                    sb111115.append(", alwaysReminder=");
                    sb111115.append(zE1111);
                    sb111115.append(", cardsLevel=");
                    com.heytap.log.a.x(sb111115, iP117, ", transientReminderSize=", iD1111, ", popupMenuShow=");
                    sb111115.append(zS117);
                    o.d("StateMachine", "StateEventManager", sb111115.toString(), null, 8);
                    break;
                case 82668228:
                    if (!event3.equals(obj19)) {
                    }
                    Intrinsics.checkNotNull(xVar, str3);
                    C c1110 = (C) xVar;
                    boolean zB111117 = c1110.b();
                    int iA1113 = c1110.a();
                    boolean zR119 = c1110.r();
                    boolean zN119 = c1110.n();
                    Enum enumW119 = c1110.w();
                    int iL119 = c1110.l();
                    int iV119 = c1110.v();
                    StringBuilder sb111116 = new StringBuilder("INSTANT_EVENT_DATA: supApp=");
                    sb111116.append(zB111117);
                    sb111116.append(", liveSize=");
                    sb111116.append(iA1113);
                    sb111116.append(", hasAlwaysReminder=");
                    com.heytap.log.a.A(sb111116, zR119, ", expandable=", zN119, ", instantCardModel=");
                    sb111116.append(enumW119);
                    sb111116.append(", instantLevel=");
                    sb111116.append(iL119);
                    sb111116.append(", instantCardSize=");
                    sb111116.append(iV119);
                    o.d("StateMachine", "StateEventManager", sb111116.toString(), null, 8);
                    break;
                case 444873683:
                    if (!event3.equals(obj)) {
                    }
                    Intrinsics.checkNotNull(xVar, str);
                    InterfaceC0831e interfaceC0831e11 = (InterfaceC0831e) xVar;
                    o.d("StateMachine", "StateEventManager", "CAPSULE_EVENT_DATA: supApp=" + interfaceC0831e11.b() + ", liveSize=" + interfaceC0831e11.a() + ", supCard=" + interfaceC0831e11.f() + ", forceReminder=" + interfaceC0831e11.g(), null, 8);
                    break;
                case 598690601:
                    if (!event3.equals(obj20)) {
                    }
                    Intrinsics.checkNotNull(xVar, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.SystemEventData");
                    O o16 = (O) xVar;
                    o.d("StateMachine", "StateEventManager", "SYSTEM_EVENT_DATA: liveSize=" + o16.a() + ", alwaysReminder=" + o16.e() + ", transientReminderSize=" + o16.d(), null, 8);
                    break;
                case 850654524:
                    if (!event3.equals(obj21)) {
                    }
                    Intrinsics.checkNotNull(xVar, str);
                    InterfaceC0831e interfaceC0831e12 = (InterfaceC0831e) xVar;
                    o.d("StateMachine", "StateEventManager", "CAPSULE_EVENT_DATA: supApp=" + interfaceC0831e12.b() + ", liveSize=" + interfaceC0831e12.a() + ", supCard=" + interfaceC0831e12.f() + ", forceReminder=" + interfaceC0831e12.g(), null, 8);
                    break;
                case 910842241:
                    if (!event3.equals(obj22)) {
                    }
                    Intrinsics.checkNotNull(xVar, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.SystemEventData");
                    O o17 = (O) xVar;
                    o.d("StateMachine", "StateEventManager", "SYSTEM_EVENT_DATA: liveSize=" + o17.a() + ", alwaysReminder=" + o17.e() + ", transientReminderSize=" + o17.d(), null, 8);
                    break;
                case 1149112625:
                    if (!event3.equals(obj3)) {
                    }
                    Intrinsics.checkNotNull(xVar, str3);
                    C c1111 = (C) xVar;
                    boolean zB111118 = c1111.b();
                    int iA1114 = c1111.a();
                    boolean zR1110 = c1111.r();
                    boolean zN1110 = c1111.n();
                    Enum enumW1110 = c1111.w();
                    int iL1110 = c1111.l();
                    int iV1110 = c1111.v();
                    StringBuilder sb111117 = new StringBuilder("INSTANT_EVENT_DATA: supApp=");
                    sb111117.append(zB111118);
                    sb111117.append(", liveSize=");
                    sb111117.append(iA1114);
                    sb111117.append(", hasAlwaysReminder=");
                    com.heytap.log.a.A(sb111117, zR1110, ", expandable=", zN1110, ", instantCardModel=");
                    sb111117.append(enumW1110);
                    sb111117.append(", instantLevel=");
                    sb111117.append(iL1110);
                    sb111117.append(", instantCardSize=");
                    sb111117.append(iV1110);
                    o.d("StateMachine", "StateEventManager", sb111117.toString(), null, 8);
                    break;
                case 1218367752:
                    if (!event3.equals(obj5)) {
                    }
                    Intrinsics.checkNotNull(xVar, str3);
                    C c1112 = (C) xVar;
                    boolean zB111119 = c1112.b();
                    int iA1115 = c1112.a();
                    boolean zR1111 = c1112.r();
                    boolean zN1111 = c1112.n();
                    Enum enumW1111 = c1112.w();
                    int iL1111 = c1112.l();
                    int iV1111 = c1112.v();
                    StringBuilder sb111118 = new StringBuilder("INSTANT_EVENT_DATA: supApp=");
                    sb111118.append(zB111119);
                    sb111118.append(", liveSize=");
                    sb111118.append(iA1115);
                    sb111118.append(", hasAlwaysReminder=");
                    com.heytap.log.a.A(sb111118, zR1111, ", expandable=", zN1111, ", instantCardModel=");
                    sb111118.append(enumW1111);
                    sb111118.append(", instantLevel=");
                    sb111118.append(iL1111);
                    sb111118.append(", instantCardSize=");
                    sb111118.append(iV1111);
                    o.d("StateMachine", "StateEventManager", sb111118.toString(), null, 8);
                    break;
                case 1315534847:
                    if (!event3.equals("EVENT_EXPAND")) {
                    }
                    x xVar7 = xVar;
                    Intrinsics.checkNotNull(xVar7, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.ExpandShrinkEventData");
                    com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.q qVar6 = (com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.q) xVar7;
                    int iA1116 = qVar6.a();
                    boolean zE1112 = qVar6.e();
                    int iD1112 = qVar6.d();
                    Integer numValueOf6 = Integer.valueOf(qVar6.c.c());
                    qVarY = qVar6.y();
                    if (qVarY != null) {
                        numValueOf = Integer.valueOf(qVarY.v());
                    } else {
                        numValueOf = null;
                    }
                    o.d("StateMachine", "StateEventManager", event3 + ": liveSize=" + iA1116 + ", alwaysReminder=" + zE1112 + ", transientReminderSize=" + iD1112 + " cardLiveSize=" + numValueOf6 + " instantCardSize=" + numValueOf + " isStatusBarCapsuleShown=" + qVar6.a.u(), null, 8);
                    break;
                case 1326688839:
                    if (!event3.equals("EVENT_INSTANT_CARD_NOTIFICATION_OFF")) {
                    }
                    Intrinsics.checkNotNull(xVar, str3);
                    C c1113 = (C) xVar;
                    boolean zB1111110 = c1113.b();
                    int iA1117 = c1113.a();
                    boolean zR1112 = c1113.r();
                    boolean zN1112 = c1113.n();
                    Enum enumW1112 = c1113.w();
                    int iL1112 = c1113.l();
                    int iV1112 = c1113.v();
                    StringBuilder sb111119 = new StringBuilder("INSTANT_EVENT_DATA: supApp=");
                    sb111119.append(zB1111110);
                    sb111119.append(", liveSize=");
                    sb111119.append(iA1117);
                    sb111119.append(", hasAlwaysReminder=");
                    com.heytap.log.a.A(sb111119, zR1112, ", expandable=", zN1112, ", instantCardModel=");
                    sb111119.append(enumW1112);
                    sb111119.append(", instantLevel=");
                    sb111119.append(iL1112);
                    sb111119.append(", instantCardSize=");
                    sb111119.append(iV1112);
                    o.d("StateMachine", "StateEventManager", sb111119.toString(), null, 8);
                    break;
                case 1379539269:
                    if (event3.equals("EVENT_CARD_NOTIFICATION_OFF")) {
                        Intrinsics.checkNotNull(xVar, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.SystemEventData");
                        O o18 = (O) xVar;
                        o.d("StateMachine", "StateEventManager", "SYSTEM_EVENT_DATA: liveSize=" + o18.a() + ", alwaysReminder=" + o18.e() + ", transientReminderSize=" + o18.d(), null, 8);
                        break;
                    }
                    break;
                case 1380325611:
                    if (!event3.equals("EVENT_INSTANT_NAVIGATION_BAR")) {
                    }
                    Intrinsics.checkNotNull(xVar, str3);
                    C c1114 = (C) xVar;
                    boolean zB1111111 = c1114.b();
                    int iA1118 = c1114.a();
                    boolean zR1113 = c1114.r();
                    boolean zN1113 = c1114.n();
                    Enum enumW1113 = c1114.w();
                    int iL1113 = c1114.l();
                    int iV1113 = c1114.v();
                    StringBuilder sb1111110 = new StringBuilder("INSTANT_EVENT_DATA: supApp=");
                    sb1111110.append(zB1111111);
                    sb1111110.append(", liveSize=");
                    sb1111110.append(iA1118);
                    sb1111110.append(", hasAlwaysReminder=");
                    com.heytap.log.a.A(sb1111110, zR1113, ", expandable=", zN1113, ", instantCardModel=");
                    sb1111110.append(enumW1113);
                    sb1111110.append(", instantLevel=");
                    sb1111110.append(iL1113);
                    sb1111110.append(", instantCardSize=");
                    sb1111110.append(iV1113);
                    o.d("StateMachine", "StateEventManager", sb1111110.toString(), null, 8);
                    break;
                case 1387462577:
                    if (!event3.equals("EVENT_CAPSULE_CLICK")) {
                    }
                    Intrinsics.checkNotNull(xVar, str);
                    InterfaceC0831e interfaceC0831e13 = (InterfaceC0831e) xVar;
                    o.d("StateMachine", "StateEventManager", "CAPSULE_EVENT_DATA: supApp=" + interfaceC0831e13.b() + ", liveSize=" + interfaceC0831e13.a() + ", supCard=" + interfaceC0831e13.f() + ", forceReminder=" + interfaceC0831e13.g(), null, 8);
                    break;
                case 1402238938:
                    if (!event3.equals("EVENT_CAPSULE_SLIDE")) {
                    }
                    Intrinsics.checkNotNull(xVar, str);
                    InterfaceC0831e interfaceC0831e14 = (InterfaceC0831e) xVar;
                    o.d("StateMachine", "StateEventManager", "CAPSULE_EVENT_DATA: supApp=" + interfaceC0831e14.b() + ", liveSize=" + interfaceC0831e14.a() + ", supCard=" + interfaceC0831e14.f() + ", forceReminder=" + interfaceC0831e14.g(), null, 8);
                    break;
                case 1610115101:
                    if (!event3.equals("EVENT_DATA_CAPSULE")) {
                    }
                    Intrinsics.checkNotNull(xVar, str);
                    InterfaceC0831e interfaceC0831e15 = (InterfaceC0831e) xVar;
                    o.d("StateMachine", "StateEventManager", "CAPSULE_EVENT_DATA: supApp=" + interfaceC0831e15.b() + ", liveSize=" + interfaceC0831e15.a() + ", supCard=" + interfaceC0831e15.f() + ", forceReminder=" + interfaceC0831e15.g(), null, 8);
                    break;
                case 1701633902:
                    if (!event3.equals(obj7)) {
                    }
                    x xVar8 = xVar;
                    Intrinsics.checkNotNull(xVar8, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.ExpandShrinkEventData");
                    com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.q qVar7 = (com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.q) xVar8;
                    int iA1119 = qVar7.a();
                    boolean zE1113 = qVar7.e();
                    int iD1113 = qVar7.d();
                    Integer numValueOf7 = Integer.valueOf(qVar7.c.c());
                    qVarY = qVar7.y();
                    if (qVarY != null) {
                        numValueOf = Integer.valueOf(qVarY.v());
                    } else {
                        numValueOf = null;
                    }
                    o.d("StateMachine", "StateEventManager", event3 + ": liveSize=" + iA1119 + ", alwaysReminder=" + zE1113 + ", transientReminderSize=" + iD1113 + " cardLiveSize=" + numValueOf7 + " instantCardSize=" + numValueOf + " isStatusBarCapsuleShown=" + qVar7.a.u(), null, 8);
                    break;
            }
        }
    }

    public static final void Q(ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(CardBackgroundView.class, "cls");
        if (viewGroup != null) {
            int childCount = viewGroup.getChildCount();
            ArrayList arrayList = new ArrayList();
            int i = childCount - 1;
            int i2 = 0;
            if (i >= 0) {
                int i3 = 0;
                while (true) {
                    View childAt = viewGroup.getChildAt(i3);
                    if (!CardBackgroundView.class.isInstance(childAt)) {
                        Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type T of com.oplus.systemui.plugins.seedling.util.ViewUtilKt.removeViewsExceptTarget");
                        arrayList.add(childAt);
                    } else if (childAt instanceof ViewGroup) {
                        Q((ViewGroup) childAt);
                    }
                    if (i3 == i) {
                        break;
                    } else {
                        i3++;
                    }
                }
            }
            int size = arrayList.size();
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                View view = (View) obj;
                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.View");
                viewGroup.removeView(view);
            }
        }
    }

    public static int R(Context context, int i) {
        return (i != 0 && com.oplus.systemui.plugins.shared.utils.a.e(i) > 0.5d) ? context.getColor(R.color.notification_primary_text_color_light) : context.getColor(R.color.notification_primary_text_color_dark);
    }

    public static final boolean S(h hVar) {
        Intrinsics.checkNotNullParameter(hVar, "<this>");
        return (hVar instanceof com.oplus.systemui.plugins.seedling.engine.taskengine.i) && ((com.oplus.systemui.plugins.seedling.engine.taskengine.i) hVar).e();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0030, code lost:
    
        if (r1.equals("ON") == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0039, code lost:
    
        if (r1.equals("3") == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0042, code lost:
    
        if (r1.equals("2") == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
    
        if (r1.equals(com.oplus.pantanal.plugin.PluginFileUtilsKt.VAL_FORCE_COPY_STATUS_ON) == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0050, code lost:
    
        return com.oplus.systemui.plugins.shared.template.component.model.ButtonState.b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0057, code lost:
    
        if (r1.equals("0") == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x005c, code lost:
    
        return com.oplus.systemui.plugins.shared.template.component.model.ButtonState.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0063, code lost:
    
        if (r1.equals("DISABLE|ON") == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0068, code lost:
    
        return com.oplus.systemui.plugins.shared.template.component.model.ButtonState.e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x006f, code lost:
    
        if (r1.equals("DISABLE") == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0076, code lost:
    
        return com.oplus.systemui.plugins.shared.template.component.model.ButtonState.d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x001e, code lost:
    
        if (r1.equals("ON|DISABLE") == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0027, code lost:
    
        if (r1.equals("OFF") == false) goto L37;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.oplus.systemui.plugins.shared.template.component.model.ButtonState T(java.lang.String r1) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.util.Locale r0 = java.util.Locale.ROOT
            java.lang.String r1 = r1.toUpperCase(r0)
            java.lang.String r0 = "toUpperCase(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            int r0 = r1.hashCode()
            switch(r0) {
                case -1905676600: goto L69;
                case -1133750381: goto L5d;
                case 48: goto L51;
                case 49: goto L45;
                case 50: goto L3c;
                case 51: goto L33;
                case 2527: goto L2a;
                case 78159: goto L21;
                case 1862215083: goto L18;
                default: goto L17;
            }
        L17:
            goto L71
        L18:
            java.lang.String r0 = "ON|DISABLE"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L66
            goto L71
        L21:
            java.lang.String r0 = "OFF"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L5a
            goto L71
        L2a:
            java.lang.String r0 = "ON"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L4e
            goto L71
        L33:
            java.lang.String r0 = "3"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L66
            goto L71
        L3c:
            java.lang.String r0 = "2"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L74
            goto L71
        L45:
            java.lang.String r0 = "1"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L4e
            goto L71
        L4e:
            com.oplus.systemui.plugins.shared.template.component.model.ButtonState r1 = com.oplus.systemui.plugins.shared.template.component.model.ButtonState.b
            return r1
        L51:
            java.lang.String r0 = "0"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L5a
            goto L71
        L5a:
            com.oplus.systemui.plugins.shared.template.component.model.ButtonState r1 = com.oplus.systemui.plugins.shared.template.component.model.ButtonState.c
            return r1
        L5d:
            java.lang.String r0 = "DISABLE|ON"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L66
            goto L71
        L66:
            com.oplus.systemui.plugins.shared.template.component.model.ButtonState r1 = com.oplus.systemui.plugins.shared.template.component.model.ButtonState.e
            return r1
        L69:
            java.lang.String r0 = "DISABLE"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L74
        L71:
            com.oplus.systemui.plugins.shared.template.component.model.ButtonState r1 = com.oplus.systemui.plugins.shared.template.component.model.ButtonState.f
            return r1
        L74:
            com.oplus.systemui.plugins.shared.template.component.model.ButtonState r1 = com.oplus.systemui.plugins.shared.template.component.model.ButtonState.d
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.heytap.log.strategy.f.T(java.lang.String):com.oplus.systemui.plugins.shared.template.component.model.ButtonState");
    }

    public static final int U(LockNtfMode lockNtfMode) {
        Intrinsics.checkNotNullParameter(lockNtfMode, "<this>");
        int iOrdinal = lockNtfMode.ordinal();
        if (iOrdinal == 0) {
            return 0;
        }
        if (iOrdinal == 1) {
            return 1;
        }
        if (iOrdinal == 2) {
            return 2;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0070  */
    public static void V(ArrayList arrayList) {
        ArrayList arrayList2;
        int i;
        ArrayList arrayList3;
        int i2;
        int i3;
        String strD = com.heytap.log.util.f.a().d("opush-nx-dto-");
        if (arrayList.size() == 0) {
            com.heytap.log.util.f.a().f("opush-nx-dto-" + strD, "");
            return;
        }
        String string = TextUtils.isEmpty("") ? com.heytap.log.util.f.a().a.getString(com.heytap.log.a.B("opush-nx-dto-", strD), "") : "";
        if (arrayList.size() != 0) {
            if (TextUtils.isEmpty(string)) {
                arrayList2 = null;
            } else {
                String[] strArrSplit = string.split("#");
                if (strArrSplit.length > 0) {
                    arrayList2 = new ArrayList();
                    for (String str : strArrSplit) {
                        TraceConfigDto traceConfigDtoO = O(str);
                        if (traceConfigDtoO != null) {
                            arrayList2.add(traceConfigDtoO);
                        }
                    }
                } else {
                    arrayList2 = null;
                }
            }
            if (arrayList2 != null && arrayList2.size() > 0) {
                int size = arrayList2.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj = arrayList2.get(i4);
                    int i5 = i4 + 1;
                    TraceConfigDto traceConfigDto = (TraceConfigDto) obj;
                    if (traceConfigDto == null) {
                        i = size;
                        arrayList3 = arrayList2;
                        i2 = i5;
                        break;
                        break;
                    }
                    long jR = traceConfigDto.r();
                    int size2 = arrayList.size();
                    int i6 = 0;
                    while (true) {
                        if (i6 >= size2) {
                            String strD2 = com.heytap.log.util.f.a().d("opush-nx-dto-");
                            String string2 = TextUtils.isEmpty("") ? com.heytap.log.util.f.a().a.getString(com.heytap.log.a.B("opush-nx-dto-", strD2), "") : "";
                            if (!TextUtils.isEmpty(string2)) {
                                ArrayList arrayList4 = new ArrayList();
                                String[] strArrSplit2 = string2.split("#");
                                if (strArrSplit2.length > 0) {
                                    int length = strArrSplit2.length;
                                    i = size;
                                    arrayList3 = arrayList2;
                                    int i7 = 0;
                                    while (i7 < length) {
                                        int i8 = i7;
                                        String str2 = strArrSplit2[i8];
                                        int i9 = length;
                                        TraceConfigDto traceConfigDtoO2 = O(str2);
                                        if (traceConfigDtoO2 == null || jR != traceConfigDtoO2.r()) {
                                            i3 = i5;
                                            if (traceConfigDtoO2 != null) {
                                                Log.d("HLog_TaskUtils", "不需要删除指定info 信息 : " + str2);
                                                arrayList4.add(traceConfigDtoO2);
                                            }
                                        } else {
                                            Log.d("HLog_TaskUtils", "删除指定info 信息 : " + str2);
                                            i3 = i5;
                                        }
                                        i7 = i8 + 1;
                                        length = i9;
                                        i5 = i3;
                                    }
                                    i2 = i5;
                                    if (arrayList4.size() <= 0) {
                                        break;
                                    }
                                    Log.d("HLog_TaskUtils", "不需要删除指定info 信息 : " + arrayList4);
                                    int size3 = arrayList4.size();
                                    String strB = "";
                                    int i10 = 0;
                                    while (i10 < size3) {
                                        Object obj2 = arrayList4.get(i10);
                                        i10++;
                                        TraceConfigDto traceConfigDto2 = (TraceConfigDto) obj2;
                                        if (traceConfigDto2 != null) {
                                            String strG = g(traceConfigDto2);
                                            if (!TextUtils.isEmpty(strG)) {
                                                strB = com.heytap.log.a.B("#", strG);
                                            }
                                        }
                                    }
                                    Log.e("HLog_TaskUtils", "删除后existPushInfo pkgName : " + strD2 + " ; content : " + strB);
                                    com.heytap.log.util.f fVarA = com.heytap.log.util.f.a();
                                    StringBuilder sb = new StringBuilder("opush-nx-dto-");
                                    sb.append(strD2);
                                    fVarA.f(sb.toString(), strB);
                                    break;
                                }
                            }
                        } else {
                            Object obj3 = arrayList.get(i6);
                            i6++;
                            TraceConfigDto traceConfigDto3 = (TraceConfigDto) obj3;
                            if (traceConfigDto3 == null || jR != traceConfigDto3.r()) {
                            }
                        }
                        i = size;
                        arrayList3 = arrayList2;
                        i2 = i5;
                        break;
                    }
                    size = i;
                    arrayList2 = arrayList3;
                    i4 = i2;
                }
            }
        }
        String string3 = com.heytap.log.util.f.a().a.getString(com.heytap.log.a.B("opush-nx-dto-", strD), "");
        int size4 = arrayList.size();
        int i11 = 0;
        while (i11 < size4) {
            Object obj4 = arrayList.get(i11);
            i11++;
            TraceConfigDto traceConfigDto4 = (TraceConfigDto) obj4;
            if (!TextUtils.isEmpty(string3)) {
                String[] strArrSplit3 = string3.split("#");
                if (strArrSplit3.length > 0) {
                    int length2 = strArrSplit3.length;
                    int i12 = 0;
                    while (true) {
                        if (i12 < length2) {
                            TraceConfigDto traceConfigDtoO3 = O(strArrSplit3[i12]);
                            if (traceConfigDtoO3 == null || traceConfigDto4.r() != traceConfigDtoO3.r()) {
                                i12++;
                            }
                        }
                    }
                }
            }
            traceConfigDto4.J(1);
            String strG2 = g(traceConfigDto4);
            if (!TextUtils.isEmpty(strG2)) {
                string3 = com.heytap.log.a.g(string3, "#", strG2);
            }
        }
        if (TextUtils.isEmpty(string3)) {
            return;
        }
        Log.e("HLog_TaskUtils", "existPushInfo pkgName : " + strD + " ; content : " + string3);
        com.heytap.log.util.f fVarA2 = com.heytap.log.util.f.a();
        StringBuilder sb2 = new StringBuilder("opush-nx-dto-");
        sb2.append(strD);
        fVarA2.f(sb2.toString(), string3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v18 */
    public static RemoteAnimationTarget[] W(TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, ArrayMap arrayMap, Predicate predicate) {
        SurfaceControl surfaceControlBuild;
        boolean z;
        float f2;
        int i;
        WindowConfiguration windowConfiguration;
        boolean z2;
        RemoteAnimationTarget remoteAnimationTarget;
        int i2;
        int i3;
        TransitionInfo transitionInfo2 = transitionInfo;
        ArrayList arrayList = new ArrayList();
        int size = transitionInfo2.getChanges().size();
        int i4 = 0;
        int i5 = 0;
        while (i5 < size) {
            TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo2.getChanges().get(i5);
            int i6 = com.oplus.systemui.plugins.seedling.common.transition.x.a;
            WindowContainerToken windowContainerToken = (WindowContainerToken) o.x(change, "getLastParent", null, new Object[i4]);
            int mode = change.getMode();
            int i7 = WindowManager.TRANSIT_CHANGE;
            if (mode != i7 || (change.getFlags() & TransitionInfo.FLAG_MOVED_TO_TOP) == 0 || !change.getStartAbsBounds().equals(change.getEndAbsBounds()) || (windowContainerToken != null && !windowContainerToken.equals(change.getParent()))) {
                if (predicate.test(change)) {
                    int size2 = transitionInfo2.getChanges().size() - i5;
                    if (change.getParent() == null || (change.getFlags() & TransitionInfo.FLAG_IS_WALLPAPER) == 0) {
                        int iC = com.oplus.systemui.plugins.seedling.common.transition.x.c(change, transitionInfo2);
                        surfaceControlBuild = ((com.oplus.wrapper.view.SurfaceControl.Builder) o.y(com.oplus.wrapper.view.SurfaceControl.Builder.class.getName(), null, new Object[i4])).setContainerLayer().getBuilder().setName(change.getLeash().toString() + "_transition-leash").setHidden(i4).setParent(transitionInfo2.getRoot(iC).getLeash()).build();
                        if (change.getMode() == i7 && change.hasFlags(TransitionInfo.FLAG_MOVED_TO_TOP)) {
                            transaction.setAlpha(surfaceControlBuild, 0.0f);
                        }
                        int size3 = transitionInfo2.getChanges().size() - size2;
                        boolean zB = com.oplus.systemui.plugins.seedling.common.transition.x.b(transitionInfo2.getType());
                        int size4 = transitionInfo2.getChanges().size();
                        int mode2 = change.getMode();
                        z = true;
                        int iC2 = com.oplus.systemui.plugins.seedling.common.transition.x.c(change, transitionInfo2);
                        transaction.reparent(surfaceControlBuild, transitionInfo2.getRoot(iC2).getLeash());
                        int i8 = WindowManager.TRANSIT_OPEN;
                        Rect endAbsBounds = mode2 == i8 ? change.getEndAbsBounds() : change.getStartAbsBounds();
                        transaction.setPosition(surfaceControlBuild, endAbsBounds.left - transitionInfo2.getRoot(iC2).getOffset().x, endAbsBounds.top - transitionInfo2.getRoot(iC2).getOffset().y);
                        if (com.oplus.systemui.plugins.seedling.common.transition.x.a(change)) {
                            if (com.oplus.systemui.plugins.seedling.common.transition.x.b(mode2)) {
                                f2 = 0.0f;
                                transaction.setAlpha(surfaceControlBuild, 0.0f);
                            } else {
                                f2 = 0.0f;
                            }
                            transaction.setPosition(surfaceControlBuild, f2, f2);
                            transaction.setLayer(surfaceControlBuild, IntCompanionObject.MAX_VALUE);
                        } else if ((change.getFlags() & TransitionInfo.FLAG_IS_WALLPAPER) != 0) {
                            if (mode2 == i8 || mode2 == WindowManager.TRANSIT_TO_FRONT) {
                                transaction.setLayer(surfaceControlBuild, (transitionInfo2.getChanges().size() + (-size4)) - size3);
                            } else {
                                transaction.setLayer(surfaceControlBuild, (-size4) - size3);
                            }
                        } else if (com.oplus.systemui.plugins.seedling.common.transition.x.b(mode2)) {
                            if (zB) {
                                transaction.setLayer(surfaceControlBuild, (transitionInfo2.getChanges().size() + size4) - size3);
                                if ((change.getFlags() & TransitionInfo.FLAG_STARTING_WINDOW_TRANSFER_RECIPIENT) == 0) {
                                    transaction.setAlpha(surfaceControlBuild, 0.0f);
                                }
                            } else {
                                transaction.setLayer(surfaceControlBuild, size4 - size3);
                            }
                        } else if ((mode2 == WindowManager.TRANSIT_CLOSE || mode2 == WindowManager.TRANSIT_TO_BACK) && zB) {
                            transaction.setLayer(surfaceControlBuild, size4 - size3);
                        } else {
                            transaction.setLayer(surfaceControlBuild, (transitionInfo2.getChanges().size() + size4) - size3);
                        }
                        transaction.reparent(change.getLeash(), surfaceControlBuild);
                        transaction.setAlpha(change.getLeash(), 1.0f);
                        new com.oplus.wrapper.view.SurfaceControl.Transaction(transaction).show(change.getLeash());
                        Log.d("x", "createLeash leashSurface=" + surfaceControlBuild + ", info=" + transitionInfo2 + ", change=" + change);
                        if (!com.oplus.systemui.plugins.seedling.common.transition.x.a(change)) {
                            transaction.setPosition(change.getLeash(), 0.0f, 0.0f);
                        }
                        transaction.setLayer(change.getLeash(), 0);
                    } else {
                        surfaceControlBuild = change.getLeash();
                        z = true;
                    }
                    SurfaceControl surfaceControl = surfaceControlBuild;
                    arrayMap.put(change.getLeash(), surfaceControl);
                    if (com.oplus.systemui.plugins.seedling.common.transition.x.a(change)) {
                        int mode3 = change.getMode();
                        if (mode3 == WindowManager.TRANSIT_OPEN || mode3 == WindowManager.TRANSIT_TO_FRONT) {
                            i3 = RemoteAnimationTarget.MODE_OPENING;
                        } else {
                            i3 = (mode3 == WindowManager.TRANSIT_CLOSE || mode3 == WindowManager.TRANSIT_TO_BACK) ? RemoteAnimationTarget.MODE_CLOSING : RemoteAnimationTarget.MODE_CHANGING;
                        }
                        remoteAnimationTarget = new RemoteAnimationTarget(-1, i3, surfaceControl, false, (Rect) null, (Rect) null, IntCompanionObject.MAX_VALUE, new Point(0, 0), change.getStartAbsBounds(), change.getStartAbsBounds(), new WindowConfiguration(), true, (SurfaceControl) null, (Rect) null, (ActivityManager.RunningTaskInfo) null, false, WindowManager.LayoutParams.TYPE_DOCK_DIVIDER);
                    } else {
                        ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
                        if (taskInfo != null) {
                            i = taskInfo.taskId;
                            boolean z3 = !taskInfo.isRunning;
                            windowConfiguration = (WindowConfiguration) o.x(new com.oplus.wrapper.app.ActivityManager.RecentTaskInfo.RunningTaskInfo(taskInfo), "getWindowConfiguration", null, new Object[0]);
                            z2 = z3;
                        } else {
                            i = ActivityTaskManager.INVALID_TASK_ID;
                            windowConfiguration = new WindowConfiguration();
                            z2 = z;
                        }
                        int i9 = i;
                        WindowConfiguration windowConfiguration2 = windowConfiguration;
                        Rect rect = new Rect(change.getEndAbsBounds());
                        rect.offsetTo(change.getEndRelOffset().x, change.getEndRelOffset().y);
                        int mode4 = change.getMode();
                        if (mode4 == WindowManager.TRANSIT_OPEN || mode4 == WindowManager.TRANSIT_TO_FRONT) {
                            i2 = RemoteAnimationTarget.MODE_OPENING;
                        } else {
                            i2 = (mode4 == WindowManager.TRANSIT_CLOSE || mode4 == WindowManager.TRANSIT_TO_BACK) ? RemoteAnimationTarget.MODE_CLOSING : RemoteAnimationTarget.MODE_CHANGING;
                        }
                        remoteAnimationTarget = new RemoteAnimationTarget(i9, i2, surfaceControl, (change.getFlags() & TransitionInfo.FLAG_TRANSLUCENT) != 0 ? z : false, (Rect) null, new Rect(0, 0, 0, 0), size2, (Point) null, rect, new Rect(change.getEndAbsBounds()), windowConfiguration2, z2, (SurfaceControl) null, new Rect(change.getStartAbsBounds()), taskInfo, change.getAllowEnterPip(), WindowManager.LayoutParams.INVALID_WINDOW_TYPE);
                        o.x(remoteAnimationTarget, "setWillShowImeOnTarget", new Class[]{Boolean.TYPE}, Boolean.valueOf((change.getFlags() & TransitionInfo.FLAG_WILL_IME_SHOWN) != 0 ? z : false));
                        o.x(remoteAnimationTarget, "setRotationChange", new Class[]{Integer.TYPE}, Integer.valueOf(change.getEndRotation() - change.getStartRotation()));
                        remoteAnimationTarget.setBackgroundColor(change.getBackgroundColor());
                    }
                    arrayList.add(remoteAnimationTarget);
                }
                i5++;
                transitionInfo2 = transitionInfo;
                size = size;
                i4 = 0;
            }
            size = size;
            i5++;
            transitionInfo2 = transitionInfo;
            size = size;
            i4 = 0;
        }
        return (RemoteAnimationTarget[]) arrayList.toArray(new RemoteAnimationTarget[i4]);
    }

    public static final ValueAnimator a(View view, float f2, float f3, long j, PathInterpolator interpolator, boolean z, g gVar) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(interpolator, "interpolator");
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f2, f3);
        valueAnimatorOfFloat.setDuration(j);
        valueAnimatorOfFloat.setInterpolator(interpolator);
        valueAnimatorOfFloat.addUpdateListener(new com.oplus.systemui.plugins.seedling.util.k(0, view, gVar));
        if (z) {
            valueAnimatorOfFloat.addListener(new l(f3, view, gVar));
        }
        Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat, "apply(...)");
        return valueAnimatorOfFloat;
    }

    public static ValueAnimator b(View view, float f2, float f3, long j) {
        return a(view, f2, f3, j, com.oplus.systemui.plugins.seedling.util.g.c, false, null);
    }

    public static Bitmap c(Drawable drawable, int i, int i2) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicHeight <= 0 || intrinsicWidth <= 0) {
            return null;
        }
        float f2 = intrinsicWidth;
        float f3 = intrinsicHeight;
        float fMax = Math.max(i / f2, i2 / f3);
        int iMax = Math.max(1, Math.min((int) (f2 * fMax), (int) (fMax * f3)));
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iMax, iMax, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, iMax, iMax);
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    public static Bitmap d(Drawable drawable, int i, int i2) {
        if (drawable == null) {
            return null;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth <= i && intrinsicHeight <= i2 && (drawable instanceof BitmapDrawable)) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        if (intrinsicHeight <= 0 || intrinsicWidth <= 0) {
            return null;
        }
        float f2 = intrinsicWidth;
        float f3 = intrinsicHeight;
        float fMin = Math.min(1.0f, Math.min(i / f2, i2 / f3));
        int iMax = Math.max(1, (int) (f2 * fMin));
        int iMax2 = Math.max(1, (int) (fMin * f3));
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iMax, iMax2, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, iMax, iMax2);
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static int e(Context originalContext, WallpaperColors wc, double d2) {
        C0222h2 c0222h2;
        int i = 1;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Intrinsics.checkNotNullParameter(originalContext, "context");
        Intrinsics.checkNotNullParameter(wc, "wc");
        Color primaryColor = wc.getPrimaryColor();
        Intrinsics.checkNotNullExpressionValue(primaryColor, "getPrimaryColor(...)");
        int argb = primaryColor.toArgb();
        MaterialStyle style = MaterialStyle.b;
        int i2 = AbstractC0691xp.a;
        Intrinsics.checkNotNullParameter(originalContext, "originalContext");
        Intrinsics.checkNotNullParameter(style, "style");
        Ye.a("Material3ColorManager", "getUxPn() colorInt=" + argb + " isDark=false tone=" + d2 + " style=" + style);
        Integer it = Integer.valueOf(argb);
        Vg vg = new Vg(9, false);
        vg.c = it;
        Intrinsics.checkNotNullExpressionValue(vg, "DynamicColorsOptions.Bui…dSource(colorInt).build()");
        StringBuilder sb = new StringBuilder("getUxPn() seed = ");
        Intrinsics.checkNotNullExpressionValue(it, "it");
        sb.append(Integer.toHexString(argb));
        sb.append(' ');
        Ye.a("Material3ColorManager", sb.toString());
        C0574tk c0574tkK = Hc.k(false, originalContext, vg);
        C0161ep c0161ep = new C0161ep();
        if (d2 < 0.0d) {
            c0222h2 = new C0222h2("ux_p0", new C0607up(objArr3 == true ? 1 : 0), new C0635vp(objArr2 == true ? 1 : 0, c0161ep));
        } else if (d2 > 100.0d) {
            c0222h2 = new C0222h2("ux_p100", new C0607up(i), new C0635vp(i, c0161ep));
        } else {
            c0222h2 = new C0222h2("ux_p" + ((int) d2), new C0607up(2), new C0663wp(d2, objArr == true ? 1 : 0));
        }
        int iE = c0222h2.e(c0574tkK);
        Ye.a("Material3ColorManager", "getUxPn() color=" + iE);
        Intrinsics.checkNotNullExpressionValue(Integer.valueOf(iE), "getUxPnColor(...)");
        return iE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static int f(Context originalContext, WallpaperColors wc, double d2) {
        C0222h2 c0222h2;
        int i = 1;
        Object[] objArr = 0;
        Intrinsics.checkNotNullParameter(originalContext, "context");
        Intrinsics.checkNotNullParameter(wc, "wc");
        Color primaryColor = wc.getPrimaryColor();
        Intrinsics.checkNotNullExpressionValue(primaryColor, "getPrimaryColor(...)");
        int argb = primaryColor.toArgb();
        MaterialStyle style = MaterialStyle.b;
        int i2 = AbstractC0691xp.a;
        Intrinsics.checkNotNullParameter(originalContext, "originalContext");
        Intrinsics.checkNotNullParameter(style, "style");
        Ye.a("Material3ColorManager", "getUxSn() colorInt=" + argb + " isDark=false tone=" + d2 + " style=" + style);
        Integer it = Integer.valueOf(argb);
        Vg vg = new Vg(9, false);
        vg.c = it;
        Intrinsics.checkNotNullExpressionValue(vg, "DynamicColorsOptions.Bui…dSource(colorInt).build()");
        StringBuilder sb = new StringBuilder("getUxSn() seed = ");
        Intrinsics.checkNotNullExpressionValue(it, "it");
        sb.append(Integer.toHexString(argb));
        sb.append(' ');
        Ye.a("Material3ColorManager", sb.toString());
        C0574tk c0574tkK = Hc.k(false, originalContext, vg);
        C0161ep c0161ep = new C0161ep();
        if (d2 < 0.0d) {
            c0222h2 = new C0222h2("ux_s0", new C0607up(3), new C0635vp(objArr == true ? 1 : 0, c0161ep));
        } else if (d2 > 100.0d) {
            c0222h2 = new C0222h2("ux_s100", new C0607up(4), new C0635vp(i, c0161ep));
        } else {
            c0222h2 = new C0222h2("ux_s" + ((int) d2), new C0607up(5), new C0663wp(d2, i));
        }
        int iE = c0222h2.e(c0574tkK);
        Ye.a("Material3ColorManager", "getUxSn() color=" + iE);
        Intrinsics.checkNotNullExpressionValue(Integer.valueOf(iE), "getUxSnColor(...)");
        return iE;
    }

    public static String g(TraceConfigDto traceConfigDto) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("action", "enable_log_upload");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("traceId", traceConfigDto.r());
            jSONObject2.put("imei", traceConfigDto.m());
            jSONObject2.put("openId", traceConfigDto.l());
            jSONObject2.put("registrationId", "");
            jSONObject2.put("beginTime", traceConfigDto.a());
            jSONObject2.put("endTime", traceConfigDto.e());
            jSONObject2.put("force", traceConfigDto.g());
            jSONObject2.put(HLogConst.KEY_TRACE_PKG, traceConfigDto.s());
            jSONObject2.put("level", traceConfigDto.j());
            jSONObject2.put("console", traceConfigDto.c());
            jSONObject2.put("maxLogSize", traceConfigDto.k());
            jSONObject2.put("configurationChecks", traceConfigDto.q());
            jSONObject2.put("maxLogInCache", traceConfigDto.n());
            jSONObject2.put("nearxTraceSimpleRate", traceConfigDto.o());
            jSONObject2.put("keyWords", traceConfigDto.i());
            jSONObject2.put("isUpload", traceConfigDto.h());
            jSONObject2.put(HLogConst.KEY_BUSINESS, traceConfigDto.b());
            jSONObject2.put("source", traceConfigDto.p());
            jSONObject.put("content", jSONObject2);
            return jSONObject.toString();
        } catch (JSONException e2) {
            throw new RuntimeException(e2);
        }
    }

    public static TraceConfigDto h(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            TraceConfigDto traceConfigDto = new TraceConfigDto();
            traceConfigDto.L(jSONObject.optLong("traceId"));
            traceConfigDto.y(jSONObject.optString("encryClientId"));
            traceConfigDto.B(jSONObject.optInt("force"));
            traceConfigDto.M(jSONObject.optString(HLogConst.KEY_TRACE_PKG));
            traceConfigDto.u(jSONObject.optLong("beginTime"));
            traceConfigDto.z(jSONObject.optLong("endTime"));
            traceConfigDto.A(jSONObject.optInt("exactMatchTracePkg"));
            traceConfigDto.E(jSONObject.optInt("level"));
            traceConfigDto.x(jSONObject.optInt("console"));
            traceConfigDto.F(jSONObject.optInt("maxLogSize"));
            traceConfigDto.K(jSONObject.optInt("timesPerDay"));
            traceConfigDto.I(jSONObject.optInt("sample"));
            traceConfigDto.D(jSONObject.optString("keyWords"));
            traceConfigDto.w(jSONObject.optString("commons"));
            traceConfigDto.v(jSONObject.optString(HLogConst.KEY_BUSINESS));
            traceConfigDto.J(1);
            return traceConfigDto;
        } catch (JSONException e2) {
            throw new RuntimeException(e2);
        }
    }

    public static synchronized ArrayList i(String str) {
        TraceConfigDto traceConfigDtoH;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null && (traceConfigDtoH = h(jSONObjectOptJSONObject.toString())) != null) {
                    arrayList.add(traceConfigDtoH);
                }
            }
            return arrayList;
        } catch (JSONException unused) {
            return new ArrayList();
        }
    }

    public static CharSequence j(CharSequence charSequence, int i) {
        int i2;
        int i3;
        int i4;
        ColorStateList colorStateList;
        if (charSequence == null || !(charSequence instanceof Spanned)) {
            return charSequence;
        }
        Spanned spanned = (Spanned) charSequence;
        int i5 = 0;
        Object[] spans = spanned.getSpans(0, spanned.length(), Object.class);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(spanned.toString());
        int length = spans.length;
        int i6 = 0;
        while (i6 < length) {
            Object obj = spans[i6];
            if (obj instanceof NoCopySpan) {
                i2 = length;
                i3 = i6;
                i4 = i5;
            } else {
                int spanStart = spanned.getSpanStart(obj);
                int spanEnd = spanned.getSpanEnd(obj);
                int i7 = spanEnd - spanStart == charSequence.length() ? 1 : i5;
                Object underlying = obj instanceof CharacterStyle ? ((CharacterStyle) obj).getUnderlying() : obj;
                Object foregroundColorSpan = null;
                if (underlying instanceof TextAppearanceSpan) {
                    TextAppearanceSpan textAppearanceSpan = (TextAppearanceSpan) underlying;
                    ColorStateList textColor = textAppearanceSpan.getTextColor();
                    if (textColor != null) {
                        if (i7 != 0) {
                            i2 = length;
                            i3 = i6;
                            colorStateList = null;
                            i4 = i5;
                        } else {
                            int[] iArr = (int[]) o.x(textColor, "getColors", null, new Object[i5]);
                            int length2 = iArr.length;
                            int[] iArr2 = new int[length2];
                            int i8 = i5;
                            while (i8 < length2) {
                                int i9 = com.oplus.systemui.plugins.shared.utils.a.e(i) <= 0.17912878474d ? 1 : i5;
                                int i10 = iArr[i8];
                                iArr2[i8] = i9 != 0 ? n(i10, i, 3.0d) : m(i10, i, 3.0d);
                                i8++;
                                length = length;
                                i6 = i6;
                                i5 = 0;
                            }
                            i2 = length;
                            i3 = i6;
                            i4 = 0;
                            colorStateList = new ColorStateList((int[][]) ((int[][]) o.x(textColor, "getStates", null, new Object[0])).clone(), iArr2);
                        }
                        underlying = new TextAppearanceSpan(textAppearanceSpan.getFamily(), textAppearanceSpan.getTextStyle(), textAppearanceSpan.getTextSize(), colorStateList, textAppearanceSpan.getLinkTextColor());
                    } else {
                        i2 = length;
                        i3 = i6;
                        i4 = i5;
                    }
                    foregroundColorSpan = underlying;
                } else {
                    i2 = length;
                    i3 = i6;
                    i4 = i5;
                    if (!(underlying instanceof ForegroundColorSpan)) {
                        foregroundColorSpan = obj;
                    } else if (i7 == 0) {
                        int foregroundColor = ((ForegroundColorSpan) underlying).getForegroundColor();
                        foregroundColorSpan = new ForegroundColorSpan(((com.oplus.systemui.plugins.shared.utils.a.e(i) > 0.17912878474d ? 1 : (com.oplus.systemui.plugins.shared.utils.a.e(i) == 0.17912878474d ? 0 : -1)) <= 0 ? 1 : i4) != 0 ? n(foregroundColor, i, 3.0d) : m(foregroundColor, i, 3.0d));
                    }
                }
                if (foregroundColorSpan != null) {
                    spannableStringBuilder.setSpan(foregroundColorSpan, spanStart, spanEnd, spanned.getSpanFlags(obj));
                }
            }
            i6 = i3 + 1;
            i5 = i4;
            length = i2;
        }
        return spannableStringBuilder;
    }

    public static final boolean k(Bitmap bitmap, Bitmap bitmap2) {
        if (Intrinsics.areEqual(bitmap, bitmap2)) {
            return true;
        }
        if (bitmap != null && bitmap2 != null && bitmap.getWidth() == bitmap2.getWidth() && bitmap.getHeight() == bitmap2.getHeight() && bitmap.getConfig() == bitmap2.getConfig()) {
            return bitmap.sameAs(bitmap2);
        }
        return false;
    }

    public static final View l(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        m predicate = new m(11);
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        View viewP = p(view, predicate);
        if (viewP == null) {
            return null;
        }
        if (!viewP.getClipToOutline()) {
            viewP.setClipToOutline(true);
            viewP.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
        }
        return viewP;
    }

    public static int m(int i, int i2, double d2) {
        if (com.oplus.systemui.plugins.shared.utils.a.d(i, i2) >= d2) {
            return i;
        }
        double[] dArr = {dMax, d, d};
        com.oplus.systemui.plugins.shared.utils.a.c(Color.red(i), Color.green(i), Color.blue(i), dArr);
        double d3 = dArr[0];
        double d4 = dArr[1];
        double d5 = dArr[2];
        double dH = com.oplus.systemui.plugins.shared.utils.a.h(d3 / 95.047d);
        double dH2 = com.oplus.systemui.plugins.shared.utils.a.h(d4 / 100.0d);
        double dH3 = com.oplus.systemui.plugins.shared.utils.a.h(d5 / 108.883d);
        double d6 = 0.0d;
        double dMax = Math.max(0.0d, (116.0d * dH2) - 16.0d);
        double d7 = (dH - dH2) * 500.0d;
        double d8 = (dH2 - dH3) * 200.0d;
        for (int i3 = 0; i3 < 15 && dMax - d6 > 1.0E-5d; i3++) {
            double d9 = (d6 + dMax) / 2.0d;
            if (com.oplus.systemui.plugins.shared.utils.a.d(com.oplus.systemui.plugins.shared.utils.a.b(d9, d7, d8), i2) > d2) {
                d6 = d9;
            } else {
                dMax = d9;
            }
        }
        return com.oplus.systemui.plugins.shared.utils.a.b(d6, d7, d8);
    }

    public static int n(int i, int i2, double d2) {
        float f2;
        float fAbs;
        if (com.oplus.systemui.plugins.shared.utils.a.d(i, i2) >= d2) {
            return i;
        }
        float[] fArr = new float[3];
        float fRed = Color.red(i) / 255.0f;
        float fGreen = Color.green(i) / 255.0f;
        float fBlue = Color.blue(i) / 255.0f;
        float fMax = Math.max(fRed, Math.max(fGreen, fBlue));
        float fMin = Math.min(fRed, Math.min(fGreen, fBlue));
        float f3 = fMax - fMin;
        float f4 = (fMax + fMin) / 2.0f;
        float f5 = 1.0f;
        if (fMax == fMin) {
            f2 = 0.0f;
            fAbs = 0.0f;
        } else {
            f2 = fMax == fRed ? ((fGreen - fBlue) / f3) % 6.0f : fMax == fGreen ? ((fBlue - fRed) / f3) + 2.0f : ((fRed - fGreen) / f3) + 4.0f;
            fAbs = f3 / (1.0f - Math.abs((f4 * 2.0f) - 1.0f));
        }
        float f6 = 360.0f;
        float f7 = (f2 * 60.0f) % 360.0f;
        if (f7 < 0.0f) {
            f7 += 360.0f;
        }
        if (f7 < 0.0f) {
            f6 = 0.0f;
        } else if (f7 <= 360.0f) {
            f6 = f7;
        }
        fArr[0] = f6;
        if (fAbs < 0.0f) {
            fAbs = 0.0f;
        } else if (fAbs > 1.0f) {
            fAbs = 1.0f;
        }
        fArr[1] = fAbs;
        if (f4 < 0.0f) {
            f4 = 0.0f;
        } else if (f4 > 1.0f) {
            f4 = 1.0f;
        }
        fArr[2] = f4;
        for (int i3 = 0; i3 < 15 && f5 - f4 > 1.0E-5d; i3++) {
            float f8 = (f4 + f5) / 2.0f;
            fArr[2] = f8;
            if (com.oplus.systemui.plugins.shared.utils.a.d(com.oplus.systemui.plugins.shared.utils.a.a(fArr), i2) > d2) {
                f5 = f8;
            } else {
                f4 = f8;
            }
        }
        fArr[2] = f5;
        return com.oplus.systemui.plugins.shared.utils.a.a(fArr);
    }

    public static final int o(List list, long j, int i) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        if (list.isEmpty()) {
            return -1;
        }
        Iterator it = list.iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            }
            if (((r) it.next()).a > j) {
                break;
            }
            i2++;
        }
        if (i2 != -1) {
            return i2 != 0 ? i2 - 1 : i;
        }
        return H6.R(list);
    }

    public static final View p(View view, m mVar) {
        if (((Boolean) mVar.invoke(view)).booleanValue()) {
            return view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            Intrinsics.checkNotNull(childAt);
            View viewP = p(childAt, mVar);
            if (viewP != null) {
                return viewP;
            }
        }
        return null;
    }

    public static com.oplus.systemui.plugins.shared.data.media.model.z q(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        String strR = o.r(bundle, "template", null);
        Bundle bundleM = o.m(bundle, "icon");
        Intrinsics.checkNotNullParameter("badge", "key");
        return new com.oplus.systemui.plugins.shared.data.media.model.z(strR, bundleM, (Icon) o.q(bundle, "badge", Icon.class), o.r(bundle, "title", null), o.r(bundle, "content", null), o.m(bundle, "contentLabel"), o.m(bundle, "desPic"), o.m(bundle, "progress"), o.r(bundle, "processModel", null), o.r(bundle, "pkg", null), o.l(bundle, "active", false));
    }

    public static Object r(Class cls) {
        Object obj;
        com.oplus.systemui.plugins.baseservice.e eVar = a;
        eVar.getClass();
        Intrinsics.checkNotNullParameter(cls, "cls");
        synchronized (eVar.a) {
            if (!eVar.a.containsKey(cls)) {
                throw new IllegalArgumentException(("Unknown dependency " + cls).toString());
            }
            obj = eVar.a.get(cls);
        }
        return obj;
    }

    public static final float s(View view) {
        float f2;
        Intrinsics.checkNotNullParameter(view, "<this>");
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        if (view2 != null) {
            Intrinsics.checkNotNullParameter(view2, "<this>");
            int[] iArr = new int[2];
            view2.getLocationOnScreen(iArr);
            f2 = iArr[0];
        } else {
            f2 = 0.0f;
        }
        return f2 + view.getLeft() + (view.getMeasuredWidth() / 2);
    }

    public static final float t(View view) {
        float f2;
        Intrinsics.checkNotNullParameter(view, "<this>");
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        if (view2 != null) {
            Intrinsics.checkNotNullParameter(view2, "<this>");
            int[] iArr = new int[2];
            view2.getLocationOnScreen(iArr);
            f2 = iArr[1];
        } else {
            f2 = 0.0f;
        }
        return f2 + view.getTop() + (view.getMeasuredHeight() / 2);
    }

    public static void u(KeyStore keyStore, ArrayList arrayList, HashMap map) {
        if (keyStore == null || arrayList == null || map == null) {
            return;
        }
        try {
            Enumeration<String> enumerationAliases = keyStore.aliases();
            while (enumerationAliases.hasMoreElements()) {
                String strNextElement = enumerationAliases.nextElement();
                Certificate certificate = keyStore.getCertificate(strNextElement);
                if (certificate != null && (certificate instanceof X509Certificate)) {
                    if (strNextElement.startsWith("user:")) {
                        arrayList.add((X509Certificate) certificate);
                    } else if (strNextElement.startsWith("system:")) {
                        map.put((X509Certificate) certificate, strNextElement);
                    }
                }
            }
        } catch (Throwable th) {
            Log.w("CertificateUtil", "getCertsFromKeyStore : " + th.getMessage());
        }
    }

    public static String v(X509Certificate x509Certificate) {
        try {
            Collection<List<?>> subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
            if (subjectAlternativeNames == null) {
                return null;
            }
            for (List<?> list : subjectAlternativeNames) {
                for (int i = 0; i < list.size(); i++) {
                    String string = list.get(i).toString();
                    if (!TextUtils.isEmpty(string) && string.equals("2")) {
                        String string2 = list.get(i + 1).toString();
                        return (TextUtils.isEmpty(string2) || !string2.startsWith("*.")) ? string2 : string2.substring(2);
                    }
                }
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.oplus.systemui.plugins.r8.ge, java.lang.Object] */
    public static com.oplus.systemui.livealert.classic.common.b w() {
        return (com.oplus.systemui.livealert.classic.common.b) com.oplus.systemui.livealert.classic.common.b.c.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.oplus.systemui.plugins.r8.ge, java.lang.Object] */
    public static com.oplus.systemui.livealert.seedling.common.a x() {
        return (com.oplus.systemui.livealert.seedling.common.a) com.oplus.systemui.livealert.seedling.common.a.c.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.oplus.systemui.plugins.r8.ge, java.lang.Object] */
    public static com.oplus.systemui.plugins.seedling.capsule.m y() {
        return (com.oplus.systemui.plugins.seedling.capsule.m) com.oplus.systemui.plugins.seedling.capsule.m.c.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.oplus.systemui.plugins.r8.ge, java.lang.Object] */
    public static com.oplus.systemui.plugins.seedling.data.config.n z() {
        return (com.oplus.systemui.plugins.seedling.data.config.n) com.oplus.systemui.plugins.seedling.data.config.n.h.getValue();
    }

    public Object E() {
        if (this instanceof com.oplus.systemui.plugins.shared.data.protocol.d) {
            return ((com.oplus.systemui.plugins.shared.data.protocol.d) this).g;
        }
        if (this instanceof com.oplus.systemui.plugins.shared.data.protocol.c) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    public abstract boolean K(Context context, String str);
}
