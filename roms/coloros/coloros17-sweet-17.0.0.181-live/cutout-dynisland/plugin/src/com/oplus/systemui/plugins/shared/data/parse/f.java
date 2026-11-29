package com.oplus.systemui.plugins.shared.data.parse;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.SystemClock;
import android.service.notification.StatusBarNotification;
import android.text.Annotation;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.style.ForegroundColorSpan;
import android.util.ArrayMap;
import android.view.animation.Animation;
import com.coui.appcompat.vibrateutil.VibrateUtils;
import com.oplus.pantanal.plugin.PluginFileUtilsKt;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.shared.template.component.model.ButtonState;
import com.oplus.systemui.plugins.shared.template.component.model.C0845a;
import com.oplus.systemui.plugins.shared.template.component.model.C0846b;
import com.oplus.systemui.plugins.shared.template.component.model.C0850f;
import com.oplus.systemui.plugins.shared.template.component.model.C0851g;
import com.oplus.systemui.plugins.shared.template.component.model.C0853i;
import com.oplus.systemui.plugins.shared.template.component.model.C0854j;
import com.oplus.systemui.plugins.shared.template.component.model.C0855k;
import com.oplus.systemui.plugins.shared.template.component.model.C0859o;
import com.oplus.systemui.plugins.shared.template.component.model.C0860p;
import com.oplus.systemui.plugins.shared.template.component.model.C0861q;
import com.oplus.systemui.plugins.shared.template.component.model.GradientModel$GradientType;
import com.oplus.systemui.plugins.shared.template.component.model.I;
import com.oplus.systemui.plugins.shared.template.component.model.InterfaceC0849e;
import com.oplus.systemui.plugins.shared.template.component.model.InterfaceC0856l;
import com.oplus.systemui.plugins.shared.template.component.model.L;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class f {
    public static final InterfaceC0206ge a = kotlin.a.b(new com.oplus.systemui.plugins.seedling.notification.rule.c(10));

    public static CharSequence a(Context hostContext, Context pluginContext, CharSequence charSequence) {
        Integer numSemanticStyleToColorRes;
        Intrinsics.checkNotNullParameter(hostContext, "hostContext");
        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
        if (charSequence == null || charSequence.length() == 0 || !(charSequence instanceof Spanned)) {
            return charSequence == null ? "" : charSequence;
        }
        Spanned spanned = (Spanned) charSequence;
        Object[] spans = spanned.getSpans(0, spanned.length(), Object.class);
        Intrinsics.checkNotNull(spans);
        for (Object obj : spans) {
            if ((obj instanceof Annotation) && Intrinsics.areEqual(((Annotation) obj).getKey(), "android.app.notification.semanticStyle")) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence.toString());
                Iterator it = ArrayIteratorKt.iterator(spans);
                while (it.hasNext()) {
                    Object next = it.next();
                    int spanStart = spanned.getSpanStart(next);
                    int spanEnd = spanned.getSpanEnd(next);
                    int spanFlags = spanned.getSpanFlags(next);
                    if (next instanceof Annotation) {
                        spannableStringBuilder.setSpan(next, spanStart, spanEnd, spanFlags);
                        Annotation annotation = (Annotation) next;
                        if (Intrinsics.areEqual(annotation.getKey(), "android.app.notification.semanticStyle")) {
                            String value = annotation.getValue();
                            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                            Integer intOrNull = StringsKt.toIntOrNull(value);
                            Integer numValueOf = null;
                            if (intOrNull != null) {
                                int iIntValue = intOrNull.intValue();
                                if (Build.VERSION.SDK_INT < 36 || (numSemanticStyleToColorRes = Notification.semanticStyleToColorRes(iIntValue)) == null) {
                                    Resources resources = pluginContext.getResources();
                                    if (iIntValue == 1) {
                                        numValueOf = Integer.valueOf(resources.getColor(R.color.metric_semantic_info_color, null));
                                    } else if (iIntValue == 2) {
                                        numValueOf = Integer.valueOf(resources.getColor(R.color.metric_semantic_safe_color, null));
                                    } else if (iIntValue == 3) {
                                        numValueOf = Integer.valueOf(resources.getColor(R.color.metric_semantic_caution_color, null));
                                    } else if (iIntValue == 4) {
                                        numValueOf = Integer.valueOf(resources.getColor(R.color.metric_semantic_danger_color, null));
                                    }
                                } else {
                                    numValueOf = Integer.valueOf(hostContext.getColor(numSemanticStyleToColorRes.intValue()));
                                }
                            }
                            if (numValueOf != null) {
                                spannableStringBuilder.setSpan(new ForegroundColorSpan(numValueOf.intValue()), spanStart, spanEnd, spanFlags);
                            }
                        }
                    } else {
                        spannableStringBuilder.setSpan(next, spanStart, spanEnd, spanFlags);
                    }
                }
                return spannableStringBuilder;
            }
        }
        return charSequence;
    }

    public static com.oplus.systemui.plugins.shared.template.component.model.r b(com.oplus.systemui.plugins.shared.template.component.model.r model, C0859o defaultModel) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(defaultModel, "defaultModel");
        if (model instanceof C0860p) {
            C0860p c0860p = (C0860p) model;
            float f = defaultModel.c;
            return C0860p.b(c0860p, Integer.valueOf(defaultModel.b), Float.valueOf(f), Integer.valueOf(defaultModel.d), defaultModel.e, Integer.valueOf(defaultModel.f), Integer.valueOf(defaultModel.g), defaultModel.h, c0860p.k, c0860p.l, 769);
        }
        if (!(model instanceof C0861q)) {
            return model;
        }
        C0861q c0861q = (C0861q) model;
        float f2 = defaultModel.c;
        return new C0861q(c0861q.a, c0861q.b, c0861q.c, c0861q.d, c0861q.e, c0861q.f, c0861q.g, Integer.valueOf(defaultModel.b), Float.valueOf(f2), Integer.valueOf(defaultModel.d), defaultModel.e, defaultModel.h, c0861q.m, c0861q.n, c0861q.o, c0861q.p);
    }

    public static LinkedHashMap c(Context hostContext, JSONObject jSONObject, StatusBarNotification data) {
        Intrinsics.checkNotNullParameter(hostContext, "hostContext");
        Intrinsics.checkNotNullParameter(data, "data");
        if (jSONObject == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String strOptString = jSONObject.optString(next);
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            Integer num = (Integer) m(hostContext, strOptString, data);
            if (num != null) {
                Intrinsics.checkNotNull(next);
                linkedHashMap.put(com.heytap.log.strategy.f.T(next), num);
            }
        }
        if (linkedHashMap.isEmpty()) {
            return null;
        }
        return linkedHashMap;
    }

    public static com.oplus.systemui.plugins.shared.template.component.model.u d(Context context, JSONObject jSONObject, StatusBarNotification data) {
        GradientModel$GradientType gradientModel$GradientType;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        if (jSONObject == null) {
            return null;
        }
        int iOptInt = jSONObject.optInt("gradient");
        int iOptInt2 = jSONObject.optInt("ori");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("colors");
        ArrayList arrayList = new ArrayList();
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                String string = jSONArrayOptJSONArray.getString(i);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                Integer num = (Integer) m(context, string, data);
                if (num != null) {
                    arrayList.add(Integer.valueOf(num.intValue()));
                }
            }
        }
        if (iOptInt == 0) {
            gradientModel$GradientType = GradientModel$GradientType.c;
        } else if (iOptInt != 1) {
            gradientModel$GradientType = iOptInt != 2 ? GradientModel$GradientType.b : GradientModel$GradientType.e;
        } else {
            gradientModel$GradientType = GradientModel$GradientType.d;
        }
        return new com.oplus.systemui.plugins.shared.template.component.model.u(gradientModel$GradientType, iOptInt2, arrayList);
    }

    public static LinkedHashMap e(Context hostContext, JSONObject jSONObject, StatusBarNotification data) {
        Intrinsics.checkNotNullParameter(hostContext, "hostContext");
        Intrinsics.checkNotNullParameter(data, "data");
        if (jSONObject == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Intrinsics.checkNotNull(next);
            InterfaceC0856l interfaceC0856lG = g(hostContext, jSONObject, data, next);
            if (interfaceC0856lG != null) {
                linkedHashMap.put(com.heytap.log.strategy.f.T(next), interfaceC0856lG);
            }
        }
        if (linkedHashMap.isEmpty()) {
            return null;
        }
        return linkedHashMap;
    }

    public static LinkedHashMap f(Context hostContext, JSONObject jSONObject, StatusBarNotification data) {
        Intrinsics.checkNotNullParameter(hostContext, "hostContext");
        Intrinsics.checkNotNullParameter(data, "data");
        if (jSONObject != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Intrinsics.checkNotNull(next);
                ButtonState buttonStateT = com.heytap.log.strategy.f.T(next);
                String strOptString = jSONObject.optString(next);
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                linkedHashMap.put(buttonStateT, strOptString);
            }
            if (!linkedHashMap.isEmpty()) {
                return linkedHashMap;
            }
        }
        return null;
    }

    public static InterfaceC0856l g(Context hostContext, JSONObject jSONObject, StatusBarNotification data, String key) {
        Object objOpt;
        String strOptString;
        Intrinsics.checkNotNullParameter(hostContext, "hostContext");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(key, "key");
        if (jSONObject != null && (objOpt = jSONObject.opt(key)) != null) {
            int iOptInt = 1;
            if (objOpt instanceof JSONObject) {
                JSONObject jSONObject2 = (JSONObject) objOpt;
                strOptString = jSONObject2.optString("animSrc");
                iOptInt = jSONObject2.optInt("repeat", 1);
                if (strOptString.length() == 0) {
                    strOptString = null;
                }
            } else if (objOpt instanceof String) {
                strOptString = (String) objOpt;
            }
            if (strOptString == null) {
                int i = CustomUIParseException.b;
                throw com.heytap.log.core.bean.b.w("getBackgroundModel", "background", "animSrc is empty or unsupported bgValue type", "key=" + key + ", bgValue=" + objOpt);
            }
            Object objE = com.oplus.systemui.plugins.shared.data.protocol.a.a((com.oplus.systemui.plugins.shared.data.protocol.a) a.getValue(), hostContext, strOptString, data).E();
            if (objE instanceof Integer) {
                return new C0854j(((Number) objE).intValue());
            }
            if ((objE instanceof AnimatedVectorDrawable) || (objE instanceof AnimatedImageDrawable)) {
                Intrinsics.checkNotNull(objE, "null cannot be cast to non-null type android.graphics.drawable.Drawable");
                return new C0853i(new C0846b((Drawable) objE));
            }
            if ((objE instanceof Drawable) || (objE instanceof Icon)) {
                return t(hostContext, objE);
            }
            if (objE instanceof Animation) {
                return new C0853i(new C0851g((Animation) objE));
            }
            if (objE instanceof InterfaceC0849e) {
                return new C0853i(new C0850f((InterfaceC0849e) objE, iOptInt));
            }
            if (objE instanceof String) {
                return new C0853i(new C0845a((String) objE, iOptInt));
            }
        }
        return null;
    }

    public static Pair h(Context hostContext, String key, StatusBarNotification data) {
        Intrinsics.checkNotNullParameter(hostContext, "hostContext");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(data, "data");
        Object objM = m(hostContext, key, data);
        return new Pair(objM instanceof Intent ? (Intent) objM : null, objM instanceof PendingIntent ? (PendingIntent) objM : null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001e, code lost:
    
        if (r1.equals("0x50") == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0023, code lost:
    
        return com.oplus.systemui.plugins.shared.data.model.LayoutAlign.e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002a, code lost:
    
        if (r1.equals("0x30") == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0033, code lost:
    
        if (r1.equals("0x10") == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x003c, code lost:
    
        if (r1.equals("TOP") == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0041, code lost:
    
        return com.oplus.systemui.plugins.shared.data.model.LayoutAlign.d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0048, code lost:
    
        if (r1.equals("CENTER_VERTICAL") == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x004d, code lost:
    
        return com.oplus.systemui.plugins.shared.data.model.LayoutAlign.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0015, code lost:
    
        if (r1.equals("BOTTOM") == false) goto L31;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.oplus.systemui.plugins.shared.data.model.LayoutAlign i(java.lang.String r1, com.oplus.systemui.plugins.shared.data.model.LayoutAlign r2) {
        /*
            java.lang.String r0 = "default"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            if (r1 == 0) goto L4e
            int r0 = r1.hashCode()
            switch(r0) {
                case -1235462112: goto L42;
                case 83253: goto L36;
                case 1546855: goto L2d;
                case 1546917: goto L24;
                case 1546979: goto L18;
                case 1965067819: goto Lf;
                default: goto Le;
            }
        Le:
            goto L4e
        Lf:
            java.lang.String r0 = "BOTTOM"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L21
            goto L4e
        L18:
            java.lang.String r0 = "0x50"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L21
            goto L4e
        L21:
            com.oplus.systemui.plugins.shared.data.model.LayoutAlign r1 = com.oplus.systemui.plugins.shared.data.model.LayoutAlign.e
            return r1
        L24:
            java.lang.String r0 = "0x30"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L3f
            goto L4e
        L2d:
            java.lang.String r0 = "0x10"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L4b
            goto L4e
        L36:
            java.lang.String r0 = "TOP"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L3f
            goto L4e
        L3f:
            com.oplus.systemui.plugins.shared.data.model.LayoutAlign r1 = com.oplus.systemui.plugins.shared.data.model.LayoutAlign.d
            return r1
        L42:
            java.lang.String r0 = "CENTER_VERTICAL"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L4b
            goto L4e
        L4b:
            com.oplus.systemui.plugins.shared.data.model.LayoutAlign r1 = com.oplus.systemui.plugins.shared.data.model.LayoutAlign.c
            return r1
        L4e:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.shared.data.parse.f.i(java.lang.String, com.oplus.systemui.plugins.shared.data.model.LayoutAlign):com.oplus.systemui.plugins.shared.data.model.LayoutAlign");
    }

    public static Pair j(Context context, StatusBarNotification data) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.mini_card_primary_icon_size);
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.mini_card_butten_size);
        Icon largeIcon = data.getNotification().getLargeIcon();
        Drawable drawableLoadDrawable = largeIcon != null ? largeIcon.loadDrawable(context) : null;
        int intrinsicWidth = drawableLoadDrawable != null ? drawableLoadDrawable.getIntrinsicWidth() : 0;
        int intrinsicHeight = drawableLoadDrawable != null ? drawableLoadDrawable.getIntrinsicHeight() : 0;
        if (intrinsicHeight == 0 || intrinsicWidth == 0) {
            return new Pair(Integer.valueOf(dimensionPixelSize), Integer.valueOf(dimensionPixelSize));
        }
        float f = intrinsicWidth / intrinsicHeight;
        if (intrinsicWidth > intrinsicHeight) {
            return new Pair(Integer.valueOf((int) (dimensionPixelSize / f)), Integer.valueOf(dimensionPixelSize));
        }
        if (intrinsicWidth != intrinsicHeight) {
            return new Pair(Integer.valueOf(dimensionPixelSize2), Integer.valueOf((int) (f * dimensionPixelSize2)));
        }
        int dimensionPixelSize3 = context.getResources().getDimensionPixelSize(R.dimen.mini_card_primary_icon_size);
        return new Pair(Integer.valueOf(dimensionPixelSize3), Integer.valueOf(dimensionPixelSize3));
    }

    public static L k(String serviceKey, I key, Function0 factory) {
        Intrinsics.checkNotNullParameter(serviceKey, "notificationKey");
        Intrinsics.checkNotNullParameter(key, "cacheKey");
        Intrinsics.checkNotNullParameter(factory, "factory");
        ArrayMap arrayMap = com.oplus.systemui.plugins.shared.utils.f.a;
        Intrinsics.checkNotNullParameter(serviceKey, "serviceKey");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(factory, "factory");
        return (L) com.oplus.systemui.plugins.shared.utils.f.a(serviceKey, key, null, factory);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0025, code lost:
    
        if (r1.equals("3") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002e, code lost:
    
        if (r1.equals("2") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0037, code lost:
    
        if (r1.equals(com.oplus.pantanal.plugin.PluginFileUtilsKt.VAL_FORCE_COPY_STATUS_ON) == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0040, code lost:
    
        if (r1.equals("0") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0049, code lost:
    
        if (r1.equals("right") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x004e, code lost:
    
        return com.oplus.systemui.plugins.shared.template.component.model.PositionEnum.RIGHT;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0055, code lost:
    
        if (r1.equals("left") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x005a, code lost:
    
        return com.oplus.systemui.plugins.shared.template.component.model.PositionEnum.LEFT;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0061, code lost:
    
        if (r1.equals("top") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0066, code lost:
    
        return com.oplus.systemui.plugins.shared.template.component.model.PositionEnum.TOP;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x006d, code lost:
    
        if (r1.equals("middle") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0072, code lost:
    
        return com.oplus.systemui.plugins.shared.template.component.model.PositionEnum.MIDDLE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0079, code lost:
    
        if (r1.equals("bottom") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x007e, code lost:
    
        return com.oplus.systemui.plugins.shared.template.component.model.PositionEnum.BOTTOM;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x001c, code lost:
    
        if (r1.equals("4") == false) goto L43;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.oplus.systemui.plugins.shared.template.component.model.PositionEnum l(java.lang.String r1, com.oplus.systemui.plugins.shared.template.component.model.PositionEnum r2) {
        /*
            java.lang.String r0 = "pos"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r0 = "defaultPosition"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            int r0 = r1.hashCode()
            switch(r0) {
                case -1383228885: goto L73;
                case -1074341483: goto L67;
                case 115029: goto L5b;
                case 3317767: goto L4f;
                case 108511772: goto L43;
                default: goto L11;
            }
        L11:
            switch(r0) {
                case 48: goto L3a;
                case 49: goto L31;
                case 50: goto L28;
                case 51: goto L1f;
                case 52: goto L16;
                default: goto L14;
            }
        L14:
            goto L7b
        L16:
            java.lang.String r0 = "4"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L70
            goto L7b
        L1f:
            java.lang.String r0 = "3"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L7c
            goto L7b
        L28:
            java.lang.String r0 = "2"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L4c
            goto L7b
        L31:
            java.lang.String r0 = "1"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L64
            goto L7b
        L3a:
            java.lang.String r0 = "0"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L58
            goto L7b
        L43:
            java.lang.String r0 = "right"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L4c
            goto L7b
        L4c:
            com.oplus.systemui.plugins.shared.template.component.model.PositionEnum r1 = com.oplus.systemui.plugins.shared.template.component.model.PositionEnum.RIGHT
            return r1
        L4f:
            java.lang.String r0 = "left"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L58
            goto L7b
        L58:
            com.oplus.systemui.plugins.shared.template.component.model.PositionEnum r1 = com.oplus.systemui.plugins.shared.template.component.model.PositionEnum.LEFT
            return r1
        L5b:
            java.lang.String r0 = "top"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L64
            goto L7b
        L64:
            com.oplus.systemui.plugins.shared.template.component.model.PositionEnum r1 = com.oplus.systemui.plugins.shared.template.component.model.PositionEnum.TOP
            return r1
        L67:
            java.lang.String r0 = "middle"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L70
            goto L7b
        L70:
            com.oplus.systemui.plugins.shared.template.component.model.PositionEnum r1 = com.oplus.systemui.plugins.shared.template.component.model.PositionEnum.MIDDLE
            return r1
        L73:
            java.lang.String r0 = "bottom"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L7c
        L7b:
            return r2
        L7c:
            com.oplus.systemui.plugins.shared.template.component.model.PositionEnum r1 = com.oplus.systemui.plugins.shared.template.component.model.PositionEnum.BOTTOM
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.shared.data.parse.f.l(java.lang.String, com.oplus.systemui.plugins.shared.template.component.model.PositionEnum):com.oplus.systemui.plugins.shared.template.component.model.PositionEnum");
    }

    public static Object m(Context hostContext, String key, StatusBarNotification data) {
        Intrinsics.checkNotNullParameter(hostContext, "hostContext");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(data, "data");
        return com.oplus.systemui.plugins.shared.data.protocol.a.a((com.oplus.systemui.plugins.shared.data.protocol.a) a.getValue(), hostContext, key, data).E();
    }

    public static long n(long j, boolean z) {
        if (!z) {
            return j;
        }
        return SystemClock.elapsedRealtime() + (j - System.currentTimeMillis());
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
    public static com.oplus.systemui.plugins.shared.template.component.model.ButtonState o(java.lang.String r1) {
        /*
            java.lang.String r0 = "str"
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
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.shared.data.parse.f.o(java.lang.String):com.oplus.systemui.plugins.shared.template.component.model.ButtonState");
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0052  */
    /* JADX WARN: Code duplicated, block: B:25:0x005d  */
    /* JADX WARN: Code duplicated, block: B:27:0x0065  */
    /* JADX WARN: Code duplicated, block: B:28:0x0069  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static Pair p(JSONObject jSONObject) {
        int i = 0;
        if (jSONObject == null) {
            return new Pair(0, Boolean.FALSE);
        }
        String strOptString = jSONObject.optString("shape");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        String upperCase = strOptString.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        boolean z = true;
        switch (upperCase.hashCode()) {
            case -1841345251:
                if (!upperCase.equals("SQUARE")) {
                    z = false;
                }
                break;
            case -387072689:
                if (!upperCase.equals("RECTANGLE")) {
                    z = false;
                } else if (jSONObject.optBoolean("cornerEnable", true)) {
                    z = false;
                } else {
                    z = false;
                    i = 2;
                }
                break;
            case VibrateUtils.VIBRATE_SOFT_MIN_FREQUENCY /* 48 */:
                if (!upperCase.equals("0")) {
                    z = false;
                } else {
                    i = 1;
                }
                break;
            case 49:
                if (!upperCase.equals(PluginFileUtilsKt.VAL_FORCE_COPY_STATUS_ON)) {
                    z = false;
                }
                break;
            case 50:
                if (!upperCase.equals("2")) {
                    z = false;
                } else if (jSONObject.optBoolean("cornerEnable", true)) {
                    z = false;
                } else {
                    z = false;
                    i = 2;
                }
                break;
            case 1988079824:
                if (!upperCase.equals("CIRCLE")) {
                    z = false;
                } else {
                    i = 1;
                }
                break;
            default:
                z = false;
                break;
        }
        return new Pair(Integer.valueOf(i), Boolean.valueOf(z));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x002b, code lost:
    
        if (r1.equals("4") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0034, code lost:
    
        if (r1.equals("3") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003d, code lost:
    
        if (r1.equals("2") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0046, code lost:
    
        if (r1.equals(com.oplus.pantanal.plugin.PluginFileUtilsKt.VAL_FORCE_COPY_STATUS_ON) == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004f, code lost:
    
        if (r1.equals("ICON_AND_TEXT") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0054, code lost:
    
        return com.oplus.systemui.plugins.shared.template.component.model.LabelType.g;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x005b, code lost:
    
        if (r1.equals("ICON_LABEL") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0060, code lost:
    
        return com.oplus.systemui.plugins.shared.template.component.model.LabelType.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0067, code lost:
    
        if (r1.equals("LABEL") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x006c, code lost:
    
        return com.oplus.systemui.plugins.shared.template.component.model.LabelType.d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0073, code lost:
    
        if (r1.equals("TEXT_LABEL") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0078, code lost:
    
        return com.oplus.systemui.plugins.shared.template.component.model.LabelType.e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x007f, code lost:
    
        if (r1.equals("STROKE_LABEL") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0086, code lost:
    
        return com.oplus.systemui.plugins.shared.template.component.model.LabelType.f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0022, code lost:
    
        if (r1.equals("5") == false) goto L43;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.oplus.systemui.plugins.shared.template.component.model.LabelType q(java.lang.String r1) {
        /*
            java.lang.String r0 = "str"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.util.Locale r0 = java.util.Locale.ROOT
            java.lang.String r1 = r1.toUpperCase(r0)
            java.lang.String r0 = "toUpperCase(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            int r0 = r1.hashCode()
            switch(r0) {
                case -1313355251: goto L79;
                case -706227902: goto L6d;
                case 72189652: goto L61;
                case 1239883662: goto L55;
                case 1693575099: goto L49;
                default: goto L17;
            }
        L17:
            switch(r0) {
                case 49: goto L40;
                case 50: goto L37;
                case 51: goto L2e;
                case 52: goto L25;
                case 53: goto L1c;
                default: goto L1a;
            }
        L1a:
            goto L81
        L1c:
            java.lang.String r0 = "5"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L52
            goto L81
        L25:
            java.lang.String r0 = "4"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L84
            goto L81
        L2e:
            java.lang.String r0 = "3"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L76
            goto L81
        L37:
            java.lang.String r0 = "2"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L6a
            goto L81
        L40:
            java.lang.String r0 = "1"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L5e
            goto L81
        L49:
            java.lang.String r0 = "ICON_AND_TEXT"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L52
            goto L81
        L52:
            com.oplus.systemui.plugins.shared.template.component.model.LabelType r1 = com.oplus.systemui.plugins.shared.template.component.model.LabelType.g
            return r1
        L55:
            java.lang.String r0 = "ICON_LABEL"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L5e
            goto L81
        L5e:
            com.oplus.systemui.plugins.shared.template.component.model.LabelType r1 = com.oplus.systemui.plugins.shared.template.component.model.LabelType.c
            return r1
        L61:
            java.lang.String r0 = "LABEL"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L6a
            goto L81
        L6a:
            com.oplus.systemui.plugins.shared.template.component.model.LabelType r1 = com.oplus.systemui.plugins.shared.template.component.model.LabelType.d
            return r1
        L6d:
            java.lang.String r0 = "TEXT_LABEL"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L76
            goto L81
        L76:
            com.oplus.systemui.plugins.shared.template.component.model.LabelType r1 = com.oplus.systemui.plugins.shared.template.component.model.LabelType.e
            return r1
        L79:
            java.lang.String r0 = "STROKE_LABEL"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L84
        L81:
            com.oplus.systemui.plugins.shared.template.component.model.LabelType r1 = com.oplus.systemui.plugins.shared.template.component.model.LabelType.b
            return r1
        L84:
            com.oplus.systemui.plugins.shared.template.component.model.LabelType r1 = com.oplus.systemui.plugins.shared.template.component.model.LabelType.f
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.shared.data.parse.f.q(java.lang.String):com.oplus.systemui.plugins.shared.template.component.model.LabelType");
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0037, code lost:
    
        if (r2.equals("SMALL") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0040, code lost:
    
        if (r2.equals("LARGE") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0049, code lost:
    
        if (r2.equals("MINI") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0052, code lost:
    
        if (r2.equals("3") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0057, code lost:
    
        return com.oplus.systemui.plugins.shared.template.component.model.SizeType.e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x005e, code lost:
    
        if (r2.equals(com.oplus.pantanal.plugin.PluginFileUtilsKt.VAL_FORCE_COPY_STATUS_ON) == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0063, code lost:
    
        return com.oplus.systemui.plugins.shared.template.component.model.SizeType.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x006a, code lost:
    
        if (r2.equals("0") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x006f, code lost:
    
        return com.oplus.systemui.plugins.shared.template.component.model.SizeType.b;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.oplus.systemui.plugins.shared.template.component.model.SizeType r(java.lang.String r2) {
        /*
            if (r2 == 0) goto Le
            java.util.Locale r0 = java.util.Locale.ROOT
            java.lang.String r2 = r2.toUpperCase(r0)
            java.lang.String r0 = "toUpperCase(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            goto Lf
        Le:
            r2 = 0
        Lf:
            if (r2 == 0) goto L70
            int r0 = r2.hashCode()
            r1 = 48
            if (r0 == r1) goto L64
            r1 = 49
            if (r0 == r1) goto L58
            r1 = 51
            if (r0 == r1) goto L4c
            r1 = 2366551(0x241c57, float:3.316244E-39)
            if (r0 == r1) goto L43
            r1 = 72205083(0x44dc31b, float:2.4187222E-36)
            if (r0 == r1) goto L3a
            r1 = 79011047(0x4b59ce7, float:4.2696988E-36)
            if (r0 == r1) goto L31
            goto L70
        L31:
            java.lang.String r0 = "SMALL"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L61
            goto L70
        L3a:
            java.lang.String r0 = "LARGE"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L55
            goto L70
        L43:
            java.lang.String r0 = "MINI"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L6d
            goto L70
        L4c:
            java.lang.String r0 = "3"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L55
            goto L70
        L55:
            com.oplus.systemui.plugins.shared.template.component.model.SizeType r2 = com.oplus.systemui.plugins.shared.template.component.model.SizeType.e
            return r2
        L58:
            java.lang.String r0 = "1"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L61
            goto L70
        L61:
            com.oplus.systemui.plugins.shared.template.component.model.SizeType r2 = com.oplus.systemui.plugins.shared.template.component.model.SizeType.c
            return r2
        L64:
            java.lang.String r0 = "0"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L6d
            goto L70
        L6d:
            com.oplus.systemui.plugins.shared.template.component.model.SizeType r2 = com.oplus.systemui.plugins.shared.template.component.model.SizeType.b
            return r2
        L70:
            com.oplus.systemui.plugins.shared.template.component.model.SizeType r2 = com.oplus.systemui.plugins.shared.template.component.model.SizeType.d
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.shared.data.parse.f.r(java.lang.String):com.oplus.systemui.plugins.shared.template.component.model.SizeType");
    }

    public static Drawable s(Context hostContext, Object obj) {
        Intrinsics.checkNotNullParameter(hostContext, "hostContext");
        if (obj instanceof Drawable) {
            return (Drawable) obj;
        }
        if (obj instanceof Icon) {
            return ((Icon) obj).loadDrawable(hostContext);
        }
        return null;
    }

    public static C0855k t(Context hostContext, Object obj) {
        Drawable drawableMutate;
        Drawable drawableNewDrawable;
        Intrinsics.checkNotNullParameter(hostContext, "hostContext");
        Drawable drawableS = s(hostContext, obj);
        if (drawableS == null) {
            return null;
        }
        Drawable.ConstantState constantState = drawableS.getConstantState();
        if (constantState == null || (drawableNewDrawable = constantState.newDrawable()) == null || (drawableMutate = drawableNewDrawable.mutate()) == null) {
            drawableMutate = drawableS.mutate();
            Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
        }
        return new C0855k(drawableMutate);
    }
}
