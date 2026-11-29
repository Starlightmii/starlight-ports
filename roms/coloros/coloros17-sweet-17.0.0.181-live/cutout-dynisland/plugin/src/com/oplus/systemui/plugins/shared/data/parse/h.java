package com.oplus.systemui.plugins.shared.data.parse;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.service.notification.StatusBarNotification;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import android.view.animation.Animation;
import com.coui.appcompat.vibrateutil.VibrateUtils;
import com.oplus.pantanal.plugin.PluginFileUtilsKt;
import com.oplus.seedling.sdk.statistics.StatisticsTrackUtil;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.r8.AbstractC0547sl;
import com.oplus.systemui.plugins.r8.AbstractC0594uc;
import com.oplus.systemui.plugins.r8.H6;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.r8.L6;
import com.oplus.systemui.plugins.r8.Oc;
import com.oplus.systemui.plugins.r8.Qc;
import com.oplus.systemui.plugins.r8.Rc;
import com.oplus.systemui.plugins.r8.T7;
import com.oplus.systemui.plugins.shared.template.component.model.ButtonListModel$LayoutMode;
import com.oplus.systemui.plugins.shared.template.component.model.ButtonState;
import com.oplus.systemui.plugins.shared.template.component.model.C0845a;
import com.oplus.systemui.plugins.shared.template.component.model.C0846b;
import com.oplus.systemui.plugins.shared.template.component.model.C0850f;
import com.oplus.systemui.plugins.shared.template.component.model.C0851g;
import com.oplus.systemui.plugins.shared.template.component.model.C0854j;
import com.oplus.systemui.plugins.shared.template.component.model.C0857m;
import com.oplus.systemui.plugins.shared.template.component.model.C0858n;
import com.oplus.systemui.plugins.shared.template.component.model.C0859o;
import com.oplus.systemui.plugins.shared.template.component.model.C0860p;
import com.oplus.systemui.plugins.shared.template.component.model.C0861q;
import com.oplus.systemui.plugins.shared.template.component.model.CheckedStyle;
import com.oplus.systemui.plugins.shared.template.component.model.FontWeight;
import com.oplus.systemui.plugins.shared.template.component.model.G;
import com.oplus.systemui.plugins.shared.template.component.model.H;
import com.oplus.systemui.plugins.shared.template.component.model.I;
import com.oplus.systemui.plugins.shared.template.component.model.InterfaceC0849e;
import com.oplus.systemui.plugins.shared.template.component.model.InterfaceC0852h;
import com.oplus.systemui.plugins.shared.template.component.model.InterfaceC0856l;
import com.oplus.systemui.plugins.shared.template.component.model.K;
import com.oplus.systemui.plugins.shared.template.component.model.L;
import com.oplus.systemui.plugins.shared.template.component.model.LabelType;
import com.oplus.systemui.plugins.shared.template.component.model.M;
import com.oplus.systemui.plugins.shared.template.component.model.N;
import com.oplus.systemui.plugins.shared.template.component.model.O;
import com.oplus.systemui.plugins.shared.template.component.model.ProgressModel$TrackPosition;
import com.oplus.systemui.plugins.shared.template.component.model.Q;
import com.oplus.systemui.plugins.shared.template.component.model.S;
import com.oplus.systemui.plugins.shared.template.component.model.SizeType;
import com.oplus.systemui.plugins.shared.template.component.model.SpanTypes;
import com.oplus.systemui.plugins.shared.template.component.view.IconLabelView;
import com.oplus.utrace.db.UTraceSQLiteHelperKt;
import com.oplus.utrace.lib.HLogConst;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public abstract class h {
    public final Context a;
    public final Context b;
    public final int c;
    public final int d;
    public final int e;
    public final o f;

    public h(Context context, Context hostContext) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(hostContext, "hostContext");
        this.a = context;
        this.b = hostContext;
        this.c = T7.a(context, R.color.white_with_15_percent_alpha);
        this.d = (int) context.getResources().getDimension(R.dimen.button_actions_icon_space);
        this.e = (int) context.getResources().getDimension(R.dimen.button_actions_label_space);
        this.f = new o(context);
    }

    public static boolean h(JSONObject jSONObject, String pascalKey) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(pascalKey, "pascalKey");
        return jSONObject.has(pascalKey) || jSONObject.has(j(pascalKey));
    }

    public static JSONObject i(JSONObject jSONObject, String pascalKey) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(pascalKey, "pascalKey");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(pascalKey);
        return jSONObjectOptJSONObject == null ? jSONObject.optJSONObject(j(pascalKey)) : jSONObjectOptJSONObject;
    }

    public static String j(String str) {
        if (str.length() == 0) {
            return str;
        }
        char lowerCase = Character.toLowerCase(str.charAt(0));
        String strSubstring = str.substring(1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return lowerCase + strSubstring;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0075  */
    /* JADX WARN: Code duplicated, block: B:53:0x029b  */
    public final C0857m a(JSONObject buttonList, String listName, StatusBarNotification data, LiveAreaType areaType) {
        ButtonListModel$LayoutMode buttonListModel$LayoutMode;
        String str;
        ButtonListModel$LayoutMode buttonListModel$LayoutMode2;
        ArrayList arrayList;
        String str2;
        int i;
        int dimensionPixelSize;
        Integer numValueOf;
        Context context;
        L lP;
        String str3;
        String str4;
        String str5;
        C0858n c0858n;
        String str6;
        String str7;
        String str8;
        String str9;
        C0858n c0858n2;
        LinkedHashMap linkedHashMap;
        h hVar = this;
        Intrinsics.checkNotNullParameter(buttonList, "buttonList");
        Intrinsics.checkNotNullParameter(listName, "listName");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(areaType, "areaType");
        JSONArray jSONArrayOptJSONArray = buttonList.optJSONArray(listName);
        if (jSONArrayOptJSONArray == null) {
            return null;
        }
        String str10 = buttonList.optString("arr", "def");
        InterfaceC0206ge interfaceC0206ge = f.a;
        Intrinsics.checkNotNull(str10);
        String str11 = "str";
        Intrinsics.checkNotNullParameter(str10, "str");
        String lowerCase = str10.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        int iHashCode = lowerCase.hashCode();
        if (iHashCode != 99333) {
            if (iHashCode != 100664) {
                if (iHashCode == 114366 && lowerCase.equals("syd")) {
                    buttonListModel$LayoutMode = ButtonListModel$LayoutMode.d;
                } else {
                    buttonListModel$LayoutMode = ButtonListModel$LayoutMode.e;
                }
            } else if (lowerCase.equals("eqd")) {
                buttonListModel$LayoutMode = ButtonListModel$LayoutMode.c;
            } else {
                buttonListModel$LayoutMode = ButtonListModel$LayoutMode.e;
            }
        } else if (lowerCase.equals("def")) {
            buttonListModel$LayoutMode = ButtonListModel$LayoutMode.b;
        } else {
            buttonListModel$LayoutMode = ButtonListModel$LayoutMode.e;
        }
        ArrayList arrayList2 = new ArrayList();
        int length = jSONArrayOptJSONArray.length();
        int i2 = 0;
        boolean z = false;
        boolean z2 = false;
        while (true) {
            if (i2 >= length) {
                str = str10;
                buttonListModel$LayoutMode2 = buttonListModel$LayoutMode;
                arrayList = arrayList2;
                str2 = "desc";
                i = 1;
                break;
            }
            JSONObject label = jSONArrayOptJSONArray.optJSONObject(i2);
            Intrinsics.checkNotNull(label);
            i = 1;
            Intrinsics.checkNotNullParameter(label, "button");
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(areaType, "areaType");
            JSONArray jSONArray = jSONArrayOptJSONArray;
            int i3 = length;
            Set setE = AbstractC0594uc.E("BUTTON", PluginFileUtilsKt.VAL_FORCE_COPY_STATUS_ON);
            int i4 = i2;
            boolean z3 = z;
            String strOptString = label.optString("style");
            str = str10;
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            buttonListModel$LayoutMode2 = buttonListModel$LayoutMode;
            Locale locale = Locale.ROOT;
            String upperCase = strOptString.toUpperCase(locale);
            ArrayList arrayList3 = arrayList2;
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            boolean zContains = setE.contains(upperCase);
            Context context2 = hVar.b;
            if (zContains && label.has("checkedStyle")) {
                InterfaceC0206ge interfaceC0206ge2 = f.a;
                String strOptString2 = label.optString("checkedStyle", "DEFAULT");
                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                Intrinsics.checkNotNullParameter(strOptString2, str11);
                String upperCase2 = strOptString2.toUpperCase(locale);
                Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
                CheckedStyle checkedStyle = (Intrinsics.areEqual(upperCase2, "SWITCH") || Intrinsics.areEqual(upperCase2, PluginFileUtilsKt.VAL_FORCE_COPY_STATUS_ON)) ? CheckedStyle.c : CheckedStyle.b;
                String strOptString3 = label.optString(StatisticsTrackUtil.KEY_STATE);
                Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                ButtonState buttonStateO = f.o(strOptString3);
                str5 = str11;
                LinkedHashMap linkedHashMapE = f.e(context2, label.optJSONObject("stateList"), data);
                if (checkedStyle != CheckedStyle.c) {
                    str3 = StatisticsTrackUtil.KEY_STATE;
                    str4 = "stateList";
                } else {
                    ButtonState buttonState = ButtonState.b;
                    ButtonState buttonState2 = ButtonState.c;
                    str4 = "stateList";
                    ButtonState buttonState3 = ButtonState.d;
                    str3 = StatisticsTrackUtil.KEY_STATE;
                    if (H6.S(buttonState, buttonState2, buttonState3, ButtonState.e).contains(buttonStateO)) {
                        LinkedHashMap linkedHashMapC = f.c(context2, label.optJSONObject("thumbTint"), data);
                        LinkedHashMap linkedHashMapC2 = f.c(context2, label.optJSONObject("trackTint"), data);
                        Intrinsics.checkNotNullParameter(label, "label");
                        Intrinsics.checkNotNullParameter(data, "data");
                        Intrinsics.checkNotNullParameter(areaType, "areaType");
                        String strOptString4 = label.optString("style");
                        Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
                        String upperCase3 = strOptString4.toUpperCase(locale);
                        Intrinsics.checkNotNullExpressionValue(upperCase3, "toUpperCase(...)");
                        boolean zContains2 = AbstractC0594uc.E("BUTTON", PluginFileUtilsKt.VAL_FORCE_COPY_STATUS_ON).contains(upperCase3);
                        String strOptString5 = label.optString(UTraceSQLiteHelperKt.COL_TYPE);
                        Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
                        LabelType labelTypeQ = f.q(strOptString5);
                        SizeType sizeTypeR = f.r(label.optString(HLogConst.KEY_SIZE));
                        String strOptString6 = label.optString("intent");
                        Intrinsics.checkNotNullExpressionValue(strOptString6, "optString(...)");
                        Pair pairH = f.h(context2, strOptString6, data);
                        Intent intent = (Intent) pairH.a();
                        PendingIntent pendingIntent = (PendingIntent) pairH.b();
                        Pair pair = new Pair(sizeTypeR, areaType);
                        str2 = "desc";
                        String strOptString7 = label.optString(str2);
                        Intrinsics.checkNotNullExpressionValue(strOptString7, "optString(...)");
                        com.oplus.systemui.plugins.shared.template.component.model.w wVar = new com.oplus.systemui.plugins.shared.template.component.model.w((com.oplus.systemui.plugins.shared.template.component.model.r) null, (L) null, (InterfaceC0856l) null, labelTypeQ, zContains2, 0.0f, (IconLabelView.IconPosition) null, (IconLabelView.Shape) null, (Integer) null, pair, 0, intent, pendingIntent, strOptString7, 2504);
                        str9 = "stateBg";
                        LinkedHashMap linkedHashMapE2 = f.e(context2, label.optJSONObject(str9), data);
                        str8 = "stateText";
                        LinkedHashMap linkedHashMapF = f.f(context2, label.optJSONObject(str8), data);
                        str7 = "stateDesc";
                        LinkedHashMap linkedHashMapF2 = f.f(context2, label.optJSONObject(str7), data);
                        String strOptString8 = label.optString(str2);
                        Intrinsics.checkNotNullExpressionValue(strOptString8, "optString(...)");
                        str6 = "tag";
                        c0858n = new C0858n(buttonStateO, wVar, linkedHashMapE, linkedHashMapE2, linkedHashMapF, linkedHashMapF2, null, strOptString8, label.optString(str6), new S(linkedHashMapC, linkedHashMapC2), 64);
                    }
                }
                str2 = "desc";
                str6 = "tag";
                str7 = "stateDesc";
                str8 = "stateText";
                str9 = "stateBg";
                c0858n = null;
            } else {
                str2 = "desc";
                str3 = StatisticsTrackUtil.KEY_STATE;
                str5 = str11;
                str4 = "stateList";
                str6 = "tag";
                str7 = "stateDesc";
                str8 = "stateText";
                str9 = "stateBg";
                c0858n = null;
            }
            if (c0858n == null) {
                InterfaceC0206ge interfaceC0206ge3 = f.a;
                String strOptString9 = label.optString(str3);
                Intrinsics.checkNotNullExpressionValue(strOptString9, "optString(...)");
                ButtonState buttonStateO2 = f.o(strOptString9);
                hVar = this;
                o oVar = hVar.f;
                com.oplus.systemui.plugins.shared.template.component.model.w wVarC = hVar.c(label, data, areaType, oVar.b);
                LinkedHashMap linkedHashMapE3 = f.e(context2, label.optJSONObject(str4), data);
                LinkedHashMap linkedHashMapE4 = f.e(context2, label.optJSONObject(str9), data);
                LinkedHashMap linkedHashMapF3 = f.f(context2, label.optJSONObject(str8), data);
                LinkedHashMap linkedHashMapF4 = f.f(context2, label.optJSONObject(str7), data);
                JSONObject jSONObjectOptJSONObject = label.optJSONObject("stateAllList");
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(areaType, "areaType");
                if (jSONObjectOptJSONObject == null) {
                    linkedHashMap = null;
                } else {
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(next);
                        if (jSONObjectOptJSONObject2 != null) {
                            InterfaceC0206ge interfaceC0206ge4 = f.a;
                            Intrinsics.checkNotNull(next);
                            ButtonState buttonStateO3 = f.o(next);
                            com.oplus.systemui.plugins.shared.template.component.model.w wVarC2 = hVar.c(jSONObjectOptJSONObject2, data, areaType, oVar.b);
                            String strOptString10 = jSONObjectOptJSONObject2.optString(str2);
                            Intrinsics.checkNotNullExpressionValue(strOptString10, "optString(...)");
                            linkedHashMap2.put(buttonStateO3, new C0858n(buttonStateO3, wVarC2, null, null, null, null, null, strOptString10, jSONObjectOptJSONObject2.optString(str6), null, 636));
                        }
                    }
                    if (linkedHashMap2.isEmpty()) {
                        linkedHashMap = null;
                    } else {
                        linkedHashMap = linkedHashMap2;
                    }
                }
                String strOptString11 = label.optString(str2);
                Intrinsics.checkNotNullExpressionValue(strOptString11, "optString(...)");
                c0858n2 = new C0858n(buttonStateO2, wVarC, linkedHashMapE3, linkedHashMapE4, linkedHashMapF3, linkedHashMapF4, linkedHashMap, strOptString11, label.optString(str6), null, 512);
            } else {
                hVar = this;
                c0858n2 = c0858n;
            }
            arrayList = arrayList3;
            arrayList.add(c0858n2);
            com.oplus.systemui.plugins.shared.template.component.model.w wVar2 = ((C0858n) L6.h0(arrayList)).b;
            if ((wVar2 != null ? wVar2.i : null) == IconLabelView.Shape.c || label.has("ProgressWidget")) {
                z = true;
            } else {
                z2 = true;
                z = z3;
            }
            if (areaType == LiveAreaType.g) {
                break;
            }
            i2 = i4 + 1;
            arrayList2 = arrayList;
            jSONArrayOptJSONArray = jSONArray;
            length = i3;
            str10 = str;
            buttonListModel$LayoutMode = buttonListModel$LayoutMode2;
            str11 = str5;
        }
        Context context3 = hVar.a;
        if (z2 && z) {
            int size = arrayList.size();
            int i5 = 0;
            while (i5 < size) {
                C0858n c0858nB = (C0858n) arrayList.get(i5);
                com.oplus.systemui.plugins.shared.template.component.model.w wVar3 = c0858nB.b;
                if (wVar3 != null) {
                    int iOrdinal = areaType.ordinal();
                    if (iOrdinal != i) {
                        numValueOf = iOrdinal != 3 ? wVar3.j : Integer.valueOf(context3.getResources().getDimensionPixelSize(R.dimen.button_height));
                    } else {
                        numValueOf = Integer.valueOf(context3.getResources().getDimensionPixelSize(R.dimen.button_small_height));
                    }
                    if (areaType == LiveAreaType.c) {
                        c0858nB = C0858n.b(c0858nB, com.oplus.systemui.plugins.shared.template.component.model.w.b(wVar3, null, null, numValueOf, 32255));
                        context = context3;
                        size = size;
                    } else {
                        float dimension = context3.getResources().getDimension(R.dimen.text_mini_icon_text_size);
                        com.oplus.systemui.plugins.shared.template.component.model.r rVarB = wVar3.a;
                        C0860p c0860p = rVarB instanceof C0860p ? (C0860p) rVarB : null;
                        if (c0860p != null) {
                            rVarB = C0860p.b(c0860p, null, Float.valueOf(dimension), null, null, null, null, 0, 0, 0, 4091);
                        }
                        int dimensionPixelSize2 = context3.getResources().getDimensionPixelSize(R.dimen.label_icon_regular_size);
                        IconLabelView.Shape shape = IconLabelView.Shape.c;
                        IconLabelView.Shape shape2 = wVar3.i;
                        L l = wVar3.b;
                        boolean z4 = shape2 == shape || (l instanceof K);
                        if (l instanceof H) {
                            H h = (H) l;
                            Drawable drawable = h.a;
                            context = context3;
                            String str12 = h.k;
                            Intrinsics.checkNotNullParameter(str12, str2);
                            lP = new H(drawable, h.b, h.c, h.d, h.e, dimensionPixelSize2, dimensionPixelSize2, h.h, h.i, h.j, str12);
                        } else {
                            context = context3;
                            lP = l instanceof G ? G.p((G) l, dimensionPixelSize2, dimensionPixelSize2, null, 31999) : l;
                        }
                        if (!z4) {
                            l = lP;
                        }
                        c0858nB = C0858n.b(c0858nB, com.oplus.systemui.plugins.shared.template.component.model.w.b(wVar3, rVarB, l, numValueOf, 32252));
                    }
                } else {
                    context = context3;
                    size = size;
                }
                arrayList.set(i5, c0858nB);
                i = 1;
                i5++;
                size = size;
                context3 = context;
            }
        }
        Context context4 = context3;
        if (z2 && z) {
            dimensionPixelSize = context4.getResources().getDimensionPixelSize(R.dimen.button_padding);
        } else {
            dimensionPixelSize = z ? hVar.d : hVar.e;
        }
        return new C0857m(arrayList, buttonListModel$LayoutMode2, str, dimensionPixelSize);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:100:0x020c  */
    /* JADX WARN: Code duplicated, block: B:103:0x0220  */
    /* JADX WARN: Code duplicated, block: B:141:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:144:0x0300  */
    /* JADX WARN: Code duplicated, block: B:146:0x0313  */
    /* JADX WARN: Code duplicated, block: B:147:0x0315  */
    /* JADX WARN: Code duplicated, block: B:149:0x0320  */
    /* JADX WARN: Code duplicated, block: B:150:0x0325  */
    /* JADX WARN: Code duplicated, block: B:153:0x035b  */
    /* JADX WARN: Code duplicated, block: B:156:0x0374  */
    /* JADX WARN: Code duplicated, block: B:162:0x038e  */
    /* JADX WARN: Code duplicated, block: B:166:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:168:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:171:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:173:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:174:0x03ca  */
    /* JADX WARN: Code duplicated, block: B:178:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:179:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:186:0x03a3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:187:0x03b4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:189:0x0388 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x0109  */
    /* JADX WARN: Code duplicated, block: B:61:0x0116  */
    /* JADX WARN: Code duplicated, block: B:64:0x011e  */
    /* JADX WARN: Code duplicated, block: B:65:0x012e  */
    /* JADX WARN: Code duplicated, block: B:67:0x013d  */
    /* JADX WARN: Code duplicated, block: B:68:0x014a  */
    /* JADX WARN: Code duplicated, block: B:71:0x0161  */
    /* JADX WARN: Code duplicated, block: B:72:0x016e  */
    /* JADX WARN: Code duplicated, block: B:75:0x017a  */
    /* JADX WARN: Code duplicated, block: B:77:0x0184  */
    /* JADX WARN: Code duplicated, block: B:78:0x018e  */
    /* JADX WARN: Code duplicated, block: B:82:0x0199  */
    /* JADX WARN: Code duplicated, block: B:83:0x019c  */
    /* JADX WARN: Code duplicated, block: B:85:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:87:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:89:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:91:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:93:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:94:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:97:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:99:0x0205  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v12, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r10v13, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r10v18, types: [java.util.ArrayList] */
    public final com.oplus.systemui.plugins.shared.template.component.model.r b(JSONObject content, StatusBarNotification data, LiveAreaType areaType, C0859o defaultContentModel, int i) {
        int i2;
        FontWeight fontWeight;
        FontWeight fontWeight2;
        int iIntValue;
        Context context;
        Float floatOrNull;
        Object objValueOf;
        Integer num;
        int iOptInt;
        int i3;
        Integer num2;
        String upperCase;
        int i4;
        int i5;
        int iE;
        int i6;
        int iE2;
        int i7;
        String upperCase2;
        int iIntValue2;
        JSONArray jSONArrayOptJSONArray;
        ?? spanAttrs;
        Intent intent;
        PendingIntent pendingIntent;
        String text;
        CharSequence charSequence;
        int iIntValue3;
        int length;
        SpannableString spannableString;
        int iE3;
        int iE4;
        int iOrdinal;
        Integer num3;
        Object foregroundColorSpan;
        boolean zOptBoolean;
        Long lValueOf;
        int iIntValue4;
        Q q;
        Integer num4;
        Integer num5;
        String strOptString;
        String strOptString2;
        Integer numValueOf;
        int i8;
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(areaType, "areaType");
        Intrinsics.checkNotNullParameter(defaultContentModel, "defaultContentModel");
        if (!content.has("when") && !content.has("text")) {
            int i9 = CustomUIParseException.b;
            Iterator<String> itKeys = content.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            throw com.heytap.log.core.bean.b.D("createContentModel", "text/when", "areaType=" + areaType + ", contentKeys=" + AbstractC0547sl.N(AbstractC0547sl.L(itKeys)));
        }
        boolean z = content.optLong("when", -1L) != -1;
        boolean zOptBoolean2 = content.optBoolean("countDown", false);
        JSONObject jSONObjectOptJSONObject = content.optJSONObject("textAttr");
        if (jSONObjectOptJSONObject != null) {
            FontWeight fontWeight3 = defaultContentModel.e;
            Intrinsics.checkNotNullParameter(fontWeight3, "<this>");
            int iOrdinal2 = fontWeight3.ordinal();
            if (iOrdinal2 == 0) {
                i8 = 0;
                i2 = 0;
            } else if (iOrdinal2 == 1) {
                i8 = 1;
                i2 = 0;
            } else {
                if (iOrdinal2 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                i2 = 0;
                i8 = 2;
            }
            int iOptInt2 = jSONObjectOptJSONObject.optInt("fontWeight", i8);
            if (iOptInt2 == 0) {
                fontWeight = FontWeight.b;
            } else if (iOptInt2 != 1) {
                fontWeight = iOptInt2 != 2 ? null : FontWeight.d;
            } else {
                fontWeight = FontWeight.c;
            }
            if (fontWeight == null) {
            }
            fontWeight2 = fontWeight;
            if (jSONObjectOptJSONObject != null || (strOptString2 = jSONObjectOptJSONObject.optString("textStyle")) == null) {
                iIntValue = defaultContentModel.d;
            } else {
                Intrinsics.checkNotNullParameter(strOptString2, "<this>");
                switch (strOptString2) {
                    case "ITALIC":
                        numValueOf = 2;
                        break;
                    case "BOLD_ITALIC":
                        numValueOf = 3;
                        break;
                    case "NORMAL":
                        numValueOf = Integer.valueOf(i2);
                        break;
                    case "BOLD":
                        numValueOf = 1;
                        break;
                    default:
                        numValueOf = null;
                        break;
                }
                if (numValueOf != null) {
                    iIntValue = numValueOf.intValue();
                } else {
                    iIntValue = defaultContentModel.d;
                }
            }
            context = this.a;
            if (i != 0) {
                objValueOf = Float.valueOf(context.getResources().getDimension(R.dimen.button_text_dense_size));
            } else {
                String strOptString3 = content.optString("textSize");
                Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                floatOrNull = StringsKt.toFloatOrNull(strOptString3);
                if (floatOrNull != null) {
                    objValueOf = Integer.valueOf(com.oplus.systemui.plugins.common.util.o.f(context, floatOrNull.floatValue()));
                } else {
                    objValueOf = Float.valueOf(defaultContentModel.c);
                }
            }
            String strOptString4 = content.optString("textColor");
            Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
            num = (Integer) g(data, strOptString4);
            if (jSONObjectOptJSONObject != null) {
                iOptInt = jSONObjectOptJSONObject.optInt("maxLine", defaultContentModel.f);
            } else {
                iOptInt = defaultContentModel.f;
            }
            i3 = iOptInt;
            if (jSONObjectOptJSONObject != null) {
                strOptString = jSONObjectOptJSONObject.optString("ellipsize");
                num2 = num;
                if (strOptString != null) {
                    upperCase = strOptString.toUpperCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                }
                if (Intrinsics.areEqual(upperCase, "NONE")) {
                    i4 = i2;
                } else {
                    i4 = defaultContentModel.g;
                }
                if (jSONObjectOptJSONObject != null) {
                    i5 = 3;
                    iE = AbstractC0594uc.e(jSONObjectOptJSONObject.optInt("animDir", defaultContentModel.k), i2, 3);
                } else {
                    i5 = 3;
                    iE = defaultContentModel.k;
                }
                i6 = iE;
                if (jSONObjectOptJSONObject != null) {
                    if (areaType == LiveAreaType.b) {
                        i7 = 0;
                    } else {
                        iE2 = defaultContentModel.l;
                    }
                    String str = UTraceSQLiteHelperKt.COL_TYPE;
                    String strOptString5 = content.optString(UTraceSQLiteHelperKt.COL_TYPE);
                    Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
                    upperCase2 = strOptString5.toUpperCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
                    if (Intrinsics.areEqual(upperCase2, "TEXT")) {
                        String strOptString6 = content.optString("bgColor");
                        Intrinsics.checkNotNullExpressionValue(strOptString6, "optString(...)");
                        num5 = (Integer) g(data, strOptString6);
                        if (num5 != null) {
                            iIntValue2 = num5.intValue();
                        } else {
                            iIntValue2 = 0;
                        }
                    } else {
                        iIntValue2 = 0;
                    }
                    InterfaceC0206ge interfaceC0206ge = f.a;
                    jSONArrayOptJSONArray = content.optJSONArray("textSpans");
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(data, "data");
                    if (jSONArrayOptJSONArray != null || jSONArrayOptJSONArray.length() == 0) {
                        spanAttrs = EmptyList.b;
                    } else {
                        Rc rcI = AbstractC0594uc.I(0, jSONArrayOptJSONArray.length());
                        spanAttrs = new ArrayList();
                        for (Iterator it = rcI.iterator(); ((Qc) it).d; it = it) {
                            JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(((Oc) it).nextInt());
                            if (jSONObjectOptJSONObject2 != null) {
                                String strOptString7 = jSONObjectOptJSONObject2.optString(str);
                                Intrinsics.checkNotNullExpressionValue(strOptString7, "optString(...)");
                                String upperCase3 = strOptString7.toUpperCase(Locale.ROOT);
                                Intrinsics.checkNotNullExpressionValue(upperCase3, "toUpperCase(...)");
                                SpanTypes spanTypes = (Intrinsics.areEqual(upperCase3, "5") || Intrinsics.areEqual(upperCase3, "STRIKETHROUGH_SPAN")) ? SpanTypes.c : SpanTypes.b;
                                int iOptInt3 = jSONObjectOptJSONObject2.optInt("flag", 33);
                                int i10 = (iOptInt3 == 17 || iOptInt3 == 18 || iOptInt3 == 33 || iOptInt3 == 34) ? iOptInt3 : 33;
                                SpanTypes spanTypes2 = SpanTypes.b;
                                if (spanTypes == spanTypes2) {
                                    InterfaceC0206ge interfaceC0206ge2 = f.a;
                                    String strOptString8 = jSONObjectOptJSONObject2.optString("color");
                                    Intrinsics.checkNotNullExpressionValue(strOptString8, "optString(...)");
                                    num4 = (Integer) f.m(context, strOptString8, data);
                                } else {
                                    num4 = null;
                                }
                                q = (spanTypes == spanTypes2 && num4 == null) ? null : new Q(jSONObjectOptJSONObject2.optInt("start", 0), jSONObjectOptJSONObject2.optInt("end", 0), i10, spanTypes, num4);
                            } else {
                                q = null;
                            }
                            if (q != null) {
                                spanAttrs.add(q);
                            }
                            str = str;
                        }
                    }
                    InterfaceC0206ge interfaceC0206ge3 = f.a;
                    String strOptString9 = content.optString("intent");
                    Intrinsics.checkNotNullExpressionValue(strOptString9, "optString(...)");
                    Pair pairH = f.h(this.b, strOptString9, data);
                    intent = (Intent) pairH.a();
                    pendingIntent = (PendingIntent) pairH.b();
                    if (z) {
                        zOptBoolean = content.optBoolean("started", false);
                        long jN = f.n(content.optLong("when", 0L), zOptBoolean2);
                        if (zOptBoolean) {
                            lValueOf = null;
                        } else {
                            lValueOf = Long.valueOf(System.currentTimeMillis());
                        }
                        if (num2 != null) {
                            iIntValue4 = num2.intValue();
                        } else {
                            iIntValue4 = defaultContentModel.b;
                        }
                        return new C0861q(jN, lValueOf, zOptBoolean2, zOptBoolean, content.optBoolean("showMs", false), false, content.optString("format", null), Integer.valueOf(iIntValue4), Float.valueOf(objValueOf.floatValue()), Integer.valueOf(iIntValue), fontWeight2, iIntValue2, intent, pendingIntent, i6, i7, 32);
                    }
                    text = content.optString("text", "");
                    Intrinsics.checkNotNullExpressionValue(text, "optString(...)");
                    Intrinsics.checkNotNullParameter(text, "text");
                    Intrinsics.checkNotNullParameter(spanAttrs, "spanAttrs");
                    if (text.length() != 0 && !spanAttrs.isEmpty()) {
                        charSequence = text;
                        charSequence = text;
                        length = text.length();
                        spannableString = new SpannableString(text);
                        for (Q q2 : spanAttrs) {
                            iE3 = AbstractC0594uc.e(q2.a, 0, length);
                            iE4 = AbstractC0594uc.e(q2.b, 0, length);
                            if (iE3 >= iE4) {
                                iOrdinal = q2.d.ordinal();
                                if (iOrdinal != 0) {
                                    num3 = q2.e;
                                    if (num3 != null) {
                                        foregroundColorSpan = new ForegroundColorSpan(num3.intValue());
                                    } else {
                                        foregroundColorSpan = null;
                                    }
                                } else {
                                    if (iOrdinal == 1) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    foregroundColorSpan = new StrikethroughSpan();
                                }
                                spannableString.setSpan(foregroundColorSpan, iE3, iE4, q2.c);
                            }
                        }
                        charSequence = spannableString;
                    }
                    if (num2 != null) {
                        iIntValue3 = num2.intValue();
                    } else {
                        iIntValue3 = defaultContentModel.b;
                    }
                    return new C0860p(charSequence, Integer.valueOf(iIntValue3), Float.valueOf(objValueOf.floatValue()), Integer.valueOf(iIntValue), fontWeight2, Integer.valueOf(i3), Integer.valueOf(i4), iIntValue2, intent, pendingIntent, i6, i7);
                }
                iE2 = AbstractC0594uc.e(jSONObjectOptJSONObject.optInt("animEffect", defaultContentModel.l), -1, i5);
                i7 = iE2;
                String str2 = UTraceSQLiteHelperKt.COL_TYPE;
                String strOptString10 = content.optString(UTraceSQLiteHelperKt.COL_TYPE);
                Intrinsics.checkNotNullExpressionValue(strOptString10, "optString(...)");
                upperCase2 = strOptString10.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
                if (Intrinsics.areEqual(upperCase2, "TEXT")) {
                    String strOptString11 = content.optString("bgColor");
                    Intrinsics.checkNotNullExpressionValue(strOptString11, "optString(...)");
                    num5 = (Integer) g(data, strOptString11);
                    if (num5 != null) {
                        iIntValue2 = num5.intValue();
                    } else {
                        iIntValue2 = 0;
                    }
                } else {
                    iIntValue2 = 0;
                }
                InterfaceC0206ge interfaceC0206ge4 = f.a;
                jSONArrayOptJSONArray = content.optJSONArray("textSpans");
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(data, "data");
                if (jSONArrayOptJSONArray != null) {
                    spanAttrs = EmptyList.b;
                } else {
                    spanAttrs = EmptyList.b;
                }
                InterfaceC0206ge interfaceC0206ge5 = f.a;
                String strOptString12 = content.optString("intent");
                Intrinsics.checkNotNullExpressionValue(strOptString12, "optString(...)");
                Pair pairH2 = f.h(this.b, strOptString12, data);
                intent = (Intent) pairH2.a();
                pendingIntent = (PendingIntent) pairH2.b();
                if (z) {
                    zOptBoolean = content.optBoolean("started", false);
                    long jN2 = f.n(content.optLong("when", 0L), zOptBoolean2);
                    if (zOptBoolean) {
                        lValueOf = null;
                    } else {
                        lValueOf = Long.valueOf(System.currentTimeMillis());
                    }
                    if (num2 != null) {
                        iIntValue4 = num2.intValue();
                    } else {
                        iIntValue4 = defaultContentModel.b;
                    }
                    return new C0861q(jN2, lValueOf, zOptBoolean2, zOptBoolean, content.optBoolean("showMs", false), false, content.optString("format", null), Integer.valueOf(iIntValue4), Float.valueOf(objValueOf.floatValue()), Integer.valueOf(iIntValue), fontWeight2, iIntValue2, intent, pendingIntent, i6, i7, 32);
                }
                text = content.optString("text", "");
                Intrinsics.checkNotNullExpressionValue(text, "optString(...)");
                Intrinsics.checkNotNullParameter(text, "text");
                Intrinsics.checkNotNullParameter(spanAttrs, "spanAttrs");
                if (text.length() != 0) {
                    charSequence = text;
                    charSequence = text;
                    length = text.length();
                    spannableString = new SpannableString(text);
                    while (r1.hasNext()) {
                        iE3 = AbstractC0594uc.e(q2.a, 0, length);
                        iE4 = AbstractC0594uc.e(q2.b, 0, length);
                        if (iE3 >= iE4) {
                            iOrdinal = q2.d.ordinal();
                            if (iOrdinal != 0) {
                                num3 = q2.e;
                                if (num3 != null) {
                                    foregroundColorSpan = new ForegroundColorSpan(num3.intValue());
                                } else {
                                    foregroundColorSpan = null;
                                }
                            } else {
                                if (iOrdinal == 1) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                foregroundColorSpan = new StrikethroughSpan();
                            }
                            spannableString.setSpan(foregroundColorSpan, iE3, iE4, q2.c);
                        }
                    }
                    charSequence = spannableString;
                }
                if (num2 != null) {
                    iIntValue3 = num2.intValue();
                } else {
                    iIntValue3 = defaultContentModel.b;
                }
                return new C0860p(charSequence, Integer.valueOf(iIntValue3), Float.valueOf(objValueOf.floatValue()), Integer.valueOf(iIntValue), fontWeight2, Integer.valueOf(i3), Integer.valueOf(i4), iIntValue2, intent, pendingIntent, i6, i7);
            }
            num2 = num;
            upperCase = null;
            if (Intrinsics.areEqual(upperCase, "NONE")) {
                i4 = i2;
            } else {
                i4 = defaultContentModel.g;
            }
            if (jSONObjectOptJSONObject != null) {
                i5 = 3;
                iE = AbstractC0594uc.e(jSONObjectOptJSONObject.optInt("animDir", defaultContentModel.k), i2, 3);
            } else {
                i5 = 3;
                iE = defaultContentModel.k;
            }
            i6 = iE;
            if (jSONObjectOptJSONObject != null) {
                if (areaType == LiveAreaType.b) {
                    i7 = 0;
                } else {
                    iE2 = defaultContentModel.l;
                }
                String str3 = UTraceSQLiteHelperKt.COL_TYPE;
                String strOptString13 = content.optString(UTraceSQLiteHelperKt.COL_TYPE);
                Intrinsics.checkNotNullExpressionValue(strOptString13, "optString(...)");
                upperCase2 = strOptString13.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
                if (Intrinsics.areEqual(upperCase2, "TEXT")) {
                    String strOptString14 = content.optString("bgColor");
                    Intrinsics.checkNotNullExpressionValue(strOptString14, "optString(...)");
                    num5 = (Integer) g(data, strOptString14);
                    if (num5 != null) {
                        iIntValue2 = num5.intValue();
                    } else {
                        iIntValue2 = 0;
                    }
                } else {
                    iIntValue2 = 0;
                }
                InterfaceC0206ge interfaceC0206ge6 = f.a;
                jSONArrayOptJSONArray = content.optJSONArray("textSpans");
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(data, "data");
                if (jSONArrayOptJSONArray != null) {
                    spanAttrs = EmptyList.b;
                } else {
                    spanAttrs = EmptyList.b;
                }
                InterfaceC0206ge interfaceC0206ge7 = f.a;
                String strOptString15 = content.optString("intent");
                Intrinsics.checkNotNullExpressionValue(strOptString15, "optString(...)");
                Pair pairH3 = f.h(this.b, strOptString15, data);
                intent = (Intent) pairH3.a();
                pendingIntent = (PendingIntent) pairH3.b();
                if (z) {
                    zOptBoolean = content.optBoolean("started", false);
                    long jN3 = f.n(content.optLong("when", 0L), zOptBoolean2);
                    if (zOptBoolean) {
                        lValueOf = null;
                    } else {
                        lValueOf = Long.valueOf(System.currentTimeMillis());
                    }
                    if (num2 != null) {
                        iIntValue4 = num2.intValue();
                    } else {
                        iIntValue4 = defaultContentModel.b;
                    }
                    return new C0861q(jN3, lValueOf, zOptBoolean2, zOptBoolean, content.optBoolean("showMs", false), false, content.optString("format", null), Integer.valueOf(iIntValue4), Float.valueOf(objValueOf.floatValue()), Integer.valueOf(iIntValue), fontWeight2, iIntValue2, intent, pendingIntent, i6, i7, 32);
                }
                text = content.optString("text", "");
                Intrinsics.checkNotNullExpressionValue(text, "optString(...)");
                Intrinsics.checkNotNullParameter(text, "text");
                Intrinsics.checkNotNullParameter(spanAttrs, "spanAttrs");
                if (text.length() != 0) {
                    charSequence = text;
                    charSequence = text;
                    length = text.length();
                    spannableString = new SpannableString(text);
                    while (r1.hasNext()) {
                        iE3 = AbstractC0594uc.e(q2.a, 0, length);
                        iE4 = AbstractC0594uc.e(q2.b, 0, length);
                        if (iE3 >= iE4) {
                            iOrdinal = q2.d.ordinal();
                            if (iOrdinal != 0) {
                                num3 = q2.e;
                                if (num3 != null) {
                                    foregroundColorSpan = new ForegroundColorSpan(num3.intValue());
                                } else {
                                    foregroundColorSpan = null;
                                }
                            } else {
                                if (iOrdinal == 1) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                foregroundColorSpan = new StrikethroughSpan();
                            }
                            spannableString.setSpan(foregroundColorSpan, iE3, iE4, q2.c);
                        }
                    }
                    charSequence = spannableString;
                }
                if (num2 != null) {
                    iIntValue3 = num2.intValue();
                } else {
                    iIntValue3 = defaultContentModel.b;
                }
                return new C0860p(charSequence, Integer.valueOf(iIntValue3), Float.valueOf(objValueOf.floatValue()), Integer.valueOf(iIntValue), fontWeight2, Integer.valueOf(i3), Integer.valueOf(i4), iIntValue2, intent, pendingIntent, i6, i7);
            }
            iE2 = AbstractC0594uc.e(jSONObjectOptJSONObject.optInt("animEffect", defaultContentModel.l), -1, i5);
            i7 = iE2;
            String str4 = UTraceSQLiteHelperKt.COL_TYPE;
            String strOptString16 = content.optString(UTraceSQLiteHelperKt.COL_TYPE);
            Intrinsics.checkNotNullExpressionValue(strOptString16, "optString(...)");
            upperCase2 = strOptString16.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
            if (Intrinsics.areEqual(upperCase2, "TEXT")) {
                String strOptString17 = content.optString("bgColor");
                Intrinsics.checkNotNullExpressionValue(strOptString17, "optString(...)");
                num5 = (Integer) g(data, strOptString17);
                if (num5 != null) {
                    iIntValue2 = num5.intValue();
                } else {
                    iIntValue2 = 0;
                }
            } else {
                iIntValue2 = 0;
            }
            InterfaceC0206ge interfaceC0206ge8 = f.a;
            jSONArrayOptJSONArray = content.optJSONArray("textSpans");
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(data, "data");
            if (jSONArrayOptJSONArray != null) {
                spanAttrs = EmptyList.b;
            } else {
                spanAttrs = EmptyList.b;
            }
            InterfaceC0206ge interfaceC0206ge9 = f.a;
            String strOptString18 = content.optString("intent");
            Intrinsics.checkNotNullExpressionValue(strOptString18, "optString(...)");
            Pair pairH4 = f.h(this.b, strOptString18, data);
            intent = (Intent) pairH4.a();
            pendingIntent = (PendingIntent) pairH4.b();
            if (z) {
                zOptBoolean = content.optBoolean("started", false);
                long jN4 = f.n(content.optLong("when", 0L), zOptBoolean2);
                if (zOptBoolean) {
                    lValueOf = null;
                } else {
                    lValueOf = Long.valueOf(System.currentTimeMillis());
                }
                if (num2 != null) {
                    iIntValue4 = num2.intValue();
                } else {
                    iIntValue4 = defaultContentModel.b;
                }
                return new C0861q(jN4, lValueOf, zOptBoolean2, zOptBoolean, content.optBoolean("showMs", false), false, content.optString("format", null), Integer.valueOf(iIntValue4), Float.valueOf(objValueOf.floatValue()), Integer.valueOf(iIntValue), fontWeight2, iIntValue2, intent, pendingIntent, i6, i7, 32);
            }
            text = content.optString("text", "");
            Intrinsics.checkNotNullExpressionValue(text, "optString(...)");
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(spanAttrs, "spanAttrs");
            if (text.length() != 0) {
                charSequence = text;
                charSequence = text;
                length = text.length();
                spannableString = new SpannableString(text);
                while (r1.hasNext()) {
                    iE3 = AbstractC0594uc.e(q2.a, 0, length);
                    iE4 = AbstractC0594uc.e(q2.b, 0, length);
                    if (iE3 >= iE4) {
                        iOrdinal = q2.d.ordinal();
                        if (iOrdinal != 0) {
                            num3 = q2.e;
                            if (num3 != null) {
                                foregroundColorSpan = new ForegroundColorSpan(num3.intValue());
                            } else {
                                foregroundColorSpan = null;
                            }
                        } else {
                            if (iOrdinal == 1) {
                                throw new NoWhenBranchMatchedException();
                            }
                            foregroundColorSpan = new StrikethroughSpan();
                        }
                        spannableString.setSpan(foregroundColorSpan, iE3, iE4, q2.c);
                    }
                }
                charSequence = spannableString;
            }
            if (num2 != null) {
                iIntValue3 = num2.intValue();
            } else {
                iIntValue3 = defaultContentModel.b;
            }
            return new C0860p(charSequence, Integer.valueOf(iIntValue3), Float.valueOf(objValueOf.floatValue()), Integer.valueOf(iIntValue), fontWeight2, Integer.valueOf(i3), Integer.valueOf(i4), iIntValue2, intent, pendingIntent, i6, i7);
        }
        i2 = 0;
        fontWeight = defaultContentModel.e;
        fontWeight2 = fontWeight;
        if (jSONObjectOptJSONObject != null) {
            iIntValue = defaultContentModel.d;
        } else {
            iIntValue = defaultContentModel.d;
        }
        context = this.a;
        if (i != 0) {
            objValueOf = Float.valueOf(context.getResources().getDimension(R.dimen.button_text_dense_size));
        } else {
            String strOptString19 = content.optString("textSize");
            Intrinsics.checkNotNullExpressionValue(strOptString19, "optString(...)");
            floatOrNull = StringsKt.toFloatOrNull(strOptString19);
            if (floatOrNull != null) {
                objValueOf = Integer.valueOf(com.oplus.systemui.plugins.common.util.o.f(context, floatOrNull.floatValue()));
            } else {
                objValueOf = Float.valueOf(defaultContentModel.c);
            }
        }
        String strOptString20 = content.optString("textColor");
        Intrinsics.checkNotNullExpressionValue(strOptString20, "optString(...)");
        num = (Integer) g(data, strOptString20);
        if (jSONObjectOptJSONObject != null) {
            iOptInt = jSONObjectOptJSONObject.optInt("maxLine", defaultContentModel.f);
        } else {
            iOptInt = defaultContentModel.f;
        }
        i3 = iOptInt;
        if (jSONObjectOptJSONObject != null) {
            strOptString = jSONObjectOptJSONObject.optString("ellipsize");
            num2 = num;
            if (strOptString != null) {
                upperCase = strOptString.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            }
            if (Intrinsics.areEqual(upperCase, "NONE")) {
                i4 = i2;
            } else {
                i4 = defaultContentModel.g;
            }
            if (jSONObjectOptJSONObject != null) {
                i5 = 3;
                iE = AbstractC0594uc.e(jSONObjectOptJSONObject.optInt("animDir", defaultContentModel.k), i2, 3);
            } else {
                i5 = 3;
                iE = defaultContentModel.k;
            }
            i6 = iE;
            if (jSONObjectOptJSONObject != null) {
                if (areaType == LiveAreaType.b) {
                    i7 = 0;
                } else {
                    iE2 = defaultContentModel.l;
                }
                String str5 = UTraceSQLiteHelperKt.COL_TYPE;
                String strOptString110 = content.optString(UTraceSQLiteHelperKt.COL_TYPE);
                Intrinsics.checkNotNullExpressionValue(strOptString110, "optString(...)");
                upperCase2 = strOptString110.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
                if (Intrinsics.areEqual(upperCase2, "TEXT")) {
                    String strOptString111 = content.optString("bgColor");
                    Intrinsics.checkNotNullExpressionValue(strOptString111, "optString(...)");
                    num5 = (Integer) g(data, strOptString111);
                    if (num5 != null) {
                        iIntValue2 = num5.intValue();
                    } else {
                        iIntValue2 = 0;
                    }
                } else {
                    iIntValue2 = 0;
                }
                InterfaceC0206ge interfaceC0206ge10 = f.a;
                jSONArrayOptJSONArray = content.optJSONArray("textSpans");
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(data, "data");
                if (jSONArrayOptJSONArray != null) {
                    spanAttrs = EmptyList.b;
                } else {
                    spanAttrs = EmptyList.b;
                }
                InterfaceC0206ge interfaceC0206ge11 = f.a;
                String strOptString112 = content.optString("intent");
                Intrinsics.checkNotNullExpressionValue(strOptString112, "optString(...)");
                Pair pairH5 = f.h(this.b, strOptString112, data);
                intent = (Intent) pairH5.a();
                pendingIntent = (PendingIntent) pairH5.b();
                if (z) {
                    zOptBoolean = content.optBoolean("started", false);
                    long jN5 = f.n(content.optLong("when", 0L), zOptBoolean2);
                    if (zOptBoolean) {
                        lValueOf = null;
                    } else {
                        lValueOf = Long.valueOf(System.currentTimeMillis());
                    }
                    if (num2 != null) {
                        iIntValue4 = num2.intValue();
                    } else {
                        iIntValue4 = defaultContentModel.b;
                    }
                    return new C0861q(jN5, lValueOf, zOptBoolean2, zOptBoolean, content.optBoolean("showMs", false), false, content.optString("format", null), Integer.valueOf(iIntValue4), Float.valueOf(objValueOf.floatValue()), Integer.valueOf(iIntValue), fontWeight2, iIntValue2, intent, pendingIntent, i6, i7, 32);
                }
                text = content.optString("text", "");
                Intrinsics.checkNotNullExpressionValue(text, "optString(...)");
                Intrinsics.checkNotNullParameter(text, "text");
                Intrinsics.checkNotNullParameter(spanAttrs, "spanAttrs");
                if (text.length() != 0) {
                    charSequence = text;
                    charSequence = text;
                    length = text.length();
                    spannableString = new SpannableString(text);
                    while (r1.hasNext()) {
                        iE3 = AbstractC0594uc.e(q2.a, 0, length);
                        iE4 = AbstractC0594uc.e(q2.b, 0, length);
                        if (iE3 >= iE4) {
                            iOrdinal = q2.d.ordinal();
                            if (iOrdinal != 0) {
                                num3 = q2.e;
                                if (num3 != null) {
                                    foregroundColorSpan = new ForegroundColorSpan(num3.intValue());
                                } else {
                                    foregroundColorSpan = null;
                                }
                            } else {
                                if (iOrdinal == 1) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                foregroundColorSpan = new StrikethroughSpan();
                            }
                            spannableString.setSpan(foregroundColorSpan, iE3, iE4, q2.c);
                        }
                    }
                    charSequence = spannableString;
                }
                if (num2 != null) {
                    iIntValue3 = num2.intValue();
                } else {
                    iIntValue3 = defaultContentModel.b;
                }
                return new C0860p(charSequence, Integer.valueOf(iIntValue3), Float.valueOf(objValueOf.floatValue()), Integer.valueOf(iIntValue), fontWeight2, Integer.valueOf(i3), Integer.valueOf(i4), iIntValue2, intent, pendingIntent, i6, i7);
            }
            iE2 = AbstractC0594uc.e(jSONObjectOptJSONObject.optInt("animEffect", defaultContentModel.l), -1, i5);
            i7 = iE2;
            String str6 = UTraceSQLiteHelperKt.COL_TYPE;
            String strOptString113 = content.optString(UTraceSQLiteHelperKt.COL_TYPE);
            Intrinsics.checkNotNullExpressionValue(strOptString113, "optString(...)");
            upperCase2 = strOptString113.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
            if (Intrinsics.areEqual(upperCase2, "TEXT")) {
                String strOptString114 = content.optString("bgColor");
                Intrinsics.checkNotNullExpressionValue(strOptString114, "optString(...)");
                num5 = (Integer) g(data, strOptString114);
                if (num5 != null) {
                    iIntValue2 = num5.intValue();
                } else {
                    iIntValue2 = 0;
                }
            } else {
                iIntValue2 = 0;
            }
            InterfaceC0206ge interfaceC0206ge12 = f.a;
            jSONArrayOptJSONArray = content.optJSONArray("textSpans");
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(data, "data");
            if (jSONArrayOptJSONArray != null) {
                spanAttrs = EmptyList.b;
            } else {
                spanAttrs = EmptyList.b;
            }
            InterfaceC0206ge interfaceC0206ge13 = f.a;
            String strOptString115 = content.optString("intent");
            Intrinsics.checkNotNullExpressionValue(strOptString115, "optString(...)");
            Pair pairH6 = f.h(this.b, strOptString115, data);
            intent = (Intent) pairH6.a();
            pendingIntent = (PendingIntent) pairH6.b();
            if (z) {
                zOptBoolean = content.optBoolean("started", false);
                long jN6 = f.n(content.optLong("when", 0L), zOptBoolean2);
                if (zOptBoolean) {
                    lValueOf = null;
                } else {
                    lValueOf = Long.valueOf(System.currentTimeMillis());
                }
                if (num2 != null) {
                    iIntValue4 = num2.intValue();
                } else {
                    iIntValue4 = defaultContentModel.b;
                }
                return new C0861q(jN6, lValueOf, zOptBoolean2, zOptBoolean, content.optBoolean("showMs", false), false, content.optString("format", null), Integer.valueOf(iIntValue4), Float.valueOf(objValueOf.floatValue()), Integer.valueOf(iIntValue), fontWeight2, iIntValue2, intent, pendingIntent, i6, i7, 32);
            }
            text = content.optString("text", "");
            Intrinsics.checkNotNullExpressionValue(text, "optString(...)");
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(spanAttrs, "spanAttrs");
            if (text.length() != 0) {
                charSequence = text;
                charSequence = text;
                length = text.length();
                spannableString = new SpannableString(text);
                while (r1.hasNext()) {
                    iE3 = AbstractC0594uc.e(q2.a, 0, length);
                    iE4 = AbstractC0594uc.e(q2.b, 0, length);
                    if (iE3 >= iE4) {
                        iOrdinal = q2.d.ordinal();
                        if (iOrdinal != 0) {
                            num3 = q2.e;
                            if (num3 != null) {
                                foregroundColorSpan = new ForegroundColorSpan(num3.intValue());
                            } else {
                                foregroundColorSpan = null;
                            }
                        } else {
                            if (iOrdinal == 1) {
                                throw new NoWhenBranchMatchedException();
                            }
                            foregroundColorSpan = new StrikethroughSpan();
                        }
                        spannableString.setSpan(foregroundColorSpan, iE3, iE4, q2.c);
                    }
                }
                charSequence = spannableString;
            }
            if (num2 != null) {
                iIntValue3 = num2.intValue();
            } else {
                iIntValue3 = defaultContentModel.b;
            }
            return new C0860p(charSequence, Integer.valueOf(iIntValue3), Float.valueOf(objValueOf.floatValue()), Integer.valueOf(iIntValue), fontWeight2, Integer.valueOf(i3), Integer.valueOf(i4), iIntValue2, intent, pendingIntent, i6, i7);
        }
        num2 = num;
        upperCase = null;
        if (Intrinsics.areEqual(upperCase, "NONE")) {
            i4 = i2;
        } else {
            i4 = defaultContentModel.g;
        }
        if (jSONObjectOptJSONObject != null) {
            i5 = 3;
            iE = AbstractC0594uc.e(jSONObjectOptJSONObject.optInt("animDir", defaultContentModel.k), i2, 3);
        } else {
            i5 = 3;
            iE = defaultContentModel.k;
        }
        i6 = iE;
        if (jSONObjectOptJSONObject != null) {
            if (areaType == LiveAreaType.b) {
                i7 = 0;
            } else {
                iE2 = defaultContentModel.l;
            }
            String str7 = UTraceSQLiteHelperKt.COL_TYPE;
            String strOptString116 = content.optString(UTraceSQLiteHelperKt.COL_TYPE);
            Intrinsics.checkNotNullExpressionValue(strOptString116, "optString(...)");
            upperCase2 = strOptString116.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
            if (Intrinsics.areEqual(upperCase2, "TEXT")) {
                String strOptString117 = content.optString("bgColor");
                Intrinsics.checkNotNullExpressionValue(strOptString117, "optString(...)");
                num5 = (Integer) g(data, strOptString117);
                if (num5 != null) {
                    iIntValue2 = num5.intValue();
                } else {
                    iIntValue2 = 0;
                }
            } else {
                iIntValue2 = 0;
            }
            InterfaceC0206ge interfaceC0206ge14 = f.a;
            jSONArrayOptJSONArray = content.optJSONArray("textSpans");
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(data, "data");
            if (jSONArrayOptJSONArray != null) {
                spanAttrs = EmptyList.b;
            } else {
                spanAttrs = EmptyList.b;
            }
            InterfaceC0206ge interfaceC0206ge15 = f.a;
            String strOptString118 = content.optString("intent");
            Intrinsics.checkNotNullExpressionValue(strOptString118, "optString(...)");
            Pair pairH7 = f.h(this.b, strOptString118, data);
            intent = (Intent) pairH7.a();
            pendingIntent = (PendingIntent) pairH7.b();
            if (z) {
                zOptBoolean = content.optBoolean("started", false);
                long jN7 = f.n(content.optLong("when", 0L), zOptBoolean2);
                if (zOptBoolean) {
                    lValueOf = null;
                } else {
                    lValueOf = Long.valueOf(System.currentTimeMillis());
                }
                if (num2 != null) {
                    iIntValue4 = num2.intValue();
                } else {
                    iIntValue4 = defaultContentModel.b;
                }
                return new C0861q(jN7, lValueOf, zOptBoolean2, zOptBoolean, content.optBoolean("showMs", false), false, content.optString("format", null), Integer.valueOf(iIntValue4), Float.valueOf(objValueOf.floatValue()), Integer.valueOf(iIntValue), fontWeight2, iIntValue2, intent, pendingIntent, i6, i7, 32);
            }
            text = content.optString("text", "");
            Intrinsics.checkNotNullExpressionValue(text, "optString(...)");
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(spanAttrs, "spanAttrs");
            if (text.length() != 0) {
                charSequence = text;
                charSequence = text;
                length = text.length();
                spannableString = new SpannableString(text);
                while (r1.hasNext()) {
                    iE3 = AbstractC0594uc.e(q2.a, 0, length);
                    iE4 = AbstractC0594uc.e(q2.b, 0, length);
                    if (iE3 >= iE4) {
                        iOrdinal = q2.d.ordinal();
                        if (iOrdinal != 0) {
                            num3 = q2.e;
                            if (num3 != null) {
                                foregroundColorSpan = new ForegroundColorSpan(num3.intValue());
                            } else {
                                foregroundColorSpan = null;
                            }
                        } else {
                            if (iOrdinal == 1) {
                                throw new NoWhenBranchMatchedException();
                            }
                            foregroundColorSpan = new StrikethroughSpan();
                        }
                        spannableString.setSpan(foregroundColorSpan, iE3, iE4, q2.c);
                    }
                }
                charSequence = spannableString;
            }
            if (num2 != null) {
                iIntValue3 = num2.intValue();
            } else {
                iIntValue3 = defaultContentModel.b;
            }
            return new C0860p(charSequence, Integer.valueOf(iIntValue3), Float.valueOf(objValueOf.floatValue()), Integer.valueOf(iIntValue), fontWeight2, Integer.valueOf(i3), Integer.valueOf(i4), iIntValue2, intent, pendingIntent, i6, i7);
        }
        iE2 = AbstractC0594uc.e(jSONObjectOptJSONObject.optInt("animEffect", defaultContentModel.l), -1, i5);
        i7 = iE2;
        String str8 = UTraceSQLiteHelperKt.COL_TYPE;
        String strOptString119 = content.optString(UTraceSQLiteHelperKt.COL_TYPE);
        Intrinsics.checkNotNullExpressionValue(strOptString119, "optString(...)");
        upperCase2 = strOptString119.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
        if (Intrinsics.areEqual(upperCase2, "TEXT")) {
            String strOptString1110 = content.optString("bgColor");
            Intrinsics.checkNotNullExpressionValue(strOptString1110, "optString(...)");
            num5 = (Integer) g(data, strOptString1110);
            if (num5 != null) {
                iIntValue2 = num5.intValue();
            } else {
                iIntValue2 = 0;
            }
        } else {
            iIntValue2 = 0;
        }
        InterfaceC0206ge interfaceC0206ge16 = f.a;
        jSONArrayOptJSONArray = content.optJSONArray("textSpans");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        if (jSONArrayOptJSONArray != null) {
            spanAttrs = EmptyList.b;
        } else {
            spanAttrs = EmptyList.b;
        }
        InterfaceC0206ge interfaceC0206ge17 = f.a;
        String strOptString1111 = content.optString("intent");
        Intrinsics.checkNotNullExpressionValue(strOptString1111, "optString(...)");
        Pair pairH8 = f.h(this.b, strOptString1111, data);
        intent = (Intent) pairH8.a();
        pendingIntent = (PendingIntent) pairH8.b();
        if (z) {
            zOptBoolean = content.optBoolean("started", false);
            long jN8 = f.n(content.optLong("when", 0L), zOptBoolean2);
            if (zOptBoolean) {
                lValueOf = null;
            } else {
                lValueOf = Long.valueOf(System.currentTimeMillis());
            }
            if (num2 != null) {
                iIntValue4 = num2.intValue();
            } else {
                iIntValue4 = defaultContentModel.b;
            }
            return new C0861q(jN8, lValueOf, zOptBoolean2, zOptBoolean, content.optBoolean("showMs", false), false, content.optString("format", null), Integer.valueOf(iIntValue4), Float.valueOf(objValueOf.floatValue()), Integer.valueOf(iIntValue), fontWeight2, iIntValue2, intent, pendingIntent, i6, i7, 32);
        }
        text = content.optString("text", "");
        Intrinsics.checkNotNullExpressionValue(text, "optString(...)");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(spanAttrs, "spanAttrs");
        if (text.length() != 0) {
            charSequence = text;
            charSequence = text;
            length = text.length();
            spannableString = new SpannableString(text);
            while (r1.hasNext()) {
                iE3 = AbstractC0594uc.e(q2.a, 0, length);
                iE4 = AbstractC0594uc.e(q2.b, 0, length);
                if (iE3 >= iE4) {
                    iOrdinal = q2.d.ordinal();
                    if (iOrdinal != 0) {
                        num3 = q2.e;
                        if (num3 != null) {
                            foregroundColorSpan = new ForegroundColorSpan(num3.intValue());
                        } else {
                            foregroundColorSpan = null;
                        }
                    } else {
                        if (iOrdinal == 1) {
                            throw new NoWhenBranchMatchedException();
                        }
                        foregroundColorSpan = new StrikethroughSpan();
                    }
                    spannableString.setSpan(foregroundColorSpan, iE3, iE4, q2.c);
                }
            }
            charSequence = spannableString;
        }
        if (num2 != null) {
            iIntValue3 = num2.intValue();
        } else {
            iIntValue3 = defaultContentModel.b;
        }
        return new C0860p(charSequence, Integer.valueOf(iIntValue3), Float.valueOf(objValueOf.floatValue()), Integer.valueOf(iIntValue), fontWeight2, Integer.valueOf(i3), Integer.valueOf(i4), iIntValue2, intent, pendingIntent, i6, i7);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:172:0x041b  */
    /* JADX WARN: Code duplicated, block: B:177:0x042b  */
    /* JADX WARN: Code duplicated, block: B:17:0x0099  */
    /* JADX WARN: Code duplicated, block: B:181:0x0439  */
    /* JADX WARN: Code duplicated, block: B:182:0x043c  */
    /* JADX WARN: Code duplicated, block: B:21:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:24:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:26:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:27:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:28:0x00ba  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final com.oplus.systemui.plugins.shared.template.component.model.w c(JSONObject label, StatusBarNotification data, LiveAreaType areaType, C0859o defaultContentModel) {
        IconLabelView.Shape shape;
        String str;
        Object obj;
        Triple triple;
        Triple triple2;
        int dimensionPixelSize;
        C0859o c0859o;
        C0859o c0859o2;
        h hVar;
        int i;
        IconLabelView.IconPosition iconPosition;
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(areaType, "areaType");
        Intrinsics.checkNotNullParameter(defaultContentModel, "defaultContentModel");
        String strOptString = label.optString("iconPosition");
        String strOptString2 = label.optString("style");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
        Locale locale = Locale.ROOT;
        String upperCase = strOptString2.toUpperCase(locale);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        boolean zContains = AbstractC0594uc.E("BUTTON", PluginFileUtilsKt.VAL_FORCE_COPY_STATUS_ON).contains(upperCase);
        InterfaceC0206ge interfaceC0206ge = f.a;
        String strOptString3 = label.optString(UTraceSQLiteHelperKt.COL_TYPE);
        Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
        LabelType type = f.q(strOptString3);
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(type, "type");
        String strOptString4 = label.optString("shape");
        Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
        String upperCase2 = strOptString4.toUpperCase(locale);
        Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
        switch (upperCase2.hashCode()) {
            case -1841345251:
                if (upperCase2.equals("SQUARE")) {
                    shape = IconLabelView.Shape.b;
                } else if (type != LabelType.c) {
                    shape = IconLabelView.Shape.b;
                } else {
                    shape = IconLabelView.Shape.c;
                }
                break;
            case -387072689:
                if (upperCase2.equals("RECTANGLE")) {
                    shape = IconLabelView.Shape.d;
                } else if (type != LabelType.c) {
                    shape = IconLabelView.Shape.b;
                } else {
                    shape = IconLabelView.Shape.c;
                }
                break;
            case VibrateUtils.VIBRATE_SOFT_MIN_FREQUENCY /* 48 */:
                if (upperCase2.equals("0")) {
                    shape = IconLabelView.Shape.c;
                } else if (type != LabelType.c) {
                    shape = IconLabelView.Shape.b;
                } else {
                    shape = IconLabelView.Shape.c;
                }
                break;
            case 49:
                if (upperCase2.equals(PluginFileUtilsKt.VAL_FORCE_COPY_STATUS_ON)) {
                    shape = IconLabelView.Shape.b;
                } else if (type != LabelType.c) {
                    shape = IconLabelView.Shape.b;
                } else {
                    shape = IconLabelView.Shape.c;
                }
                break;
            case 50:
                if (upperCase2.equals("2")) {
                    shape = IconLabelView.Shape.d;
                } else if (type != LabelType.c) {
                    shape = IconLabelView.Shape.b;
                } else {
                    shape = IconLabelView.Shape.c;
                }
                break;
            case 1988079824:
                if (upperCase2.equals("CIRCLE")) {
                    shape = IconLabelView.Shape.c;
                } else if (type != LabelType.c) {
                    shape = IconLabelView.Shape.b;
                } else {
                    shape = IconLabelView.Shape.c;
                }
                break;
            default:
                if (type != LabelType.c) {
                    shape = IconLabelView.Shape.b;
                } else {
                    shape = IconLabelView.Shape.c;
                }
                break;
        }
        String strOptString5 = label.optString(HLogConst.KEY_SIZE);
        Intrinsics.checkNotNull(strOptString5);
        com.oplus.systemui.plugins.shared.template.component.model.r rVarB = null;
        if (strOptString5.length() <= 0) {
            strOptString5 = null;
        }
        if (strOptString5 == null) {
            JSONObject jSONObjectOptJSONObject = label.optJSONObject("icon");
            strOptString5 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString(HLogConst.KEY_SIZE) : null;
        }
        SizeType size = f.r(strOptString5);
        boolean z = false;
        int i2 = (size != SizeType.e || label.optInt("denseMode") == 0) ? 0 : 1;
        Context context = this.a;
        if (zContains) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(size, "size");
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(areaType, "areaType");
            Intrinsics.checkNotNullParameter(shape, "shape");
            if (areaType == LiveAreaType.g) {
                obj = "2";
                int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.button_mini_icon_size);
                str = strOptString;
                triple2 = new Triple(Integer.valueOf(dimensionPixelSize2), Integer.valueOf(dimensionPixelSize2), 0);
            } else {
                str = strOptString;
                obj = "2";
                if (e.a[type.ordinal()] == 1) {
                    int dimensionPixelSize3 = size == SizeType.c ? context.getResources().getDimensionPixelSize(R.dimen.button_small_pic_size) : shape == IconLabelView.Shape.d ? context.getResources().getDimensionPixelSize(R.dimen.button_pic_size) : context.getResources().getDimensionPixelSize(R.dimen.button_large_pic_size);
                    triple2 = new Triple(Integer.valueOf(dimensionPixelSize3), Integer.valueOf(dimensionPixelSize3), 0);
                } else {
                    int dimensionPixelSize4 = (size == SizeType.c || areaType == LiveAreaType.c) ? context.getResources().getDimensionPixelSize(R.dimen.button_small_pic_size) : context.getResources().getDimensionPixelSize(R.dimen.button_pic_size);
                    triple2 = new Triple(Integer.valueOf(dimensionPixelSize4), Integer.valueOf(dimensionPixelSize4), 0);
                }
            }
            shape = shape;
        } else {
            str = strOptString;
            obj = "2";
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(size, "size");
            Intrinsics.checkNotNullParameter(type, "type");
            int iOrdinal = type.ordinal();
            if (iOrdinal == 1) {
                triple = new Triple(Integer.valueOf(context.getResources().getDimensionPixelSize(R.dimen.label_height)), 0, Integer.valueOf(context.getResources().getDimensionPixelSize(R.dimen.label_radius)));
            } else if (iOrdinal != 5) {
                int dimensionPixelSize5 = context.getResources().getDimensionPixelSize(R.dimen.pic_label_size);
                triple = new Triple(Integer.valueOf(dimensionPixelSize5), Integer.valueOf(dimensionPixelSize5), Integer.valueOf(context.getResources().getDimensionPixelSize(R.dimen.label_pic_radius)));
            } else {
                int dimensionPixelSize6 = size == SizeType.b ? context.getResources().getDimensionPixelSize(R.dimen.button_icon_and_text_mini_size) : context.getResources().getDimensionPixelSize(R.dimen.button_large_icon_text_height);
                triple = new Triple(Integer.valueOf(dimensionPixelSize6), Integer.valueOf(dimensionPixelSize6), 0);
            }
            triple2 = triple;
        }
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(areaType, "areaType");
        Intrinsics.checkNotNullParameter(size, "sizeType");
        Intrinsics.checkNotNullParameter(type, "type");
        if (zContains) {
            if (areaType == LiveAreaType.g) {
                dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.button_mini_card_size);
            } else if (areaType == LiveAreaType.b) {
                dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.button_mini_height);
            } else if (size == SizeType.b || size == SizeType.c || areaType == LiveAreaType.c) {
                dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.button_small_height);
            } else {
                dimensionPixelSize = type == LabelType.c ? context.getResources().getDimensionPixelSize(R.dimen.button_height) : context.getResources().getDimensionPixelSize(R.dimen.button_mid_height);
            }
        } else if (e.a[type.ordinal()] == 2) {
            dimensionPixelSize = size == SizeType.b ? context.getResources().getDimensionPixelSize(R.dimen.button_small_icon_text_height) : context.getResources().getDimensionPixelSize(R.dimen.button_large_icon_text_height);
        } else {
            dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.label_height);
        }
        int i3 = dimensionPixelSize;
        String strOptString6 = label.optString("bgColor");
        Intrinsics.checkNotNullExpressionValue(strOptString6, "optString(...)");
        Object objG = g(data, strOptString6);
        boolean z2 = objG instanceof Drawable;
        Context context2 = this.b;
        InterfaceC0856l interfaceC0856lT = (z2 || (objG instanceof Icon)) ? f.t(context2, objG) : objG instanceof Integer ? new C0854j(((Number) objG).intValue()) : null;
        String strOptString7 = label.optString("intent");
        Intrinsics.checkNotNullExpressionValue(strOptString7, "optString(...)");
        Pair pairH = f.h(context2, strOptString7, data);
        Intent intent = (Intent) pairH.a();
        PendingIntent pendingIntent = (PendingIntent) pairH.b();
        String strOptString8 = label.optString("text");
        Intrinsics.checkNotNullExpressionValue(strOptString8, "optString(...)");
        if (strOptString8.length() > 0 && type != LabelType.c) {
            z = true;
        }
        boolean zHas = label.has("when");
        if (type == LabelType.b) {
            c0859o2 = defaultContentModel;
        } else {
            LabelType labelType = LabelType.g;
            o oVar = this.f;
            if (type == labelType) {
                if (areaType == LiveAreaType.c) {
                    C0859o c0859o3 = oVar.c;
                    float dimension = context.getResources().getDimension(R.dimen.text_small_size);
                    CharSequence rawText = c0859o3.a;
                    Intrinsics.checkNotNullParameter(rawText, "rawText");
                    FontWeight textWeight = c0859o3.e;
                    Intrinsics.checkNotNullParameter(textWeight, "textWeight");
                    c0859o2 = new C0859o(rawText, c0859o3.b, dimension, c0859o3.d, textWeight, c0859o3.f, c0859o3.g, c0859o3.h, c0859o3.i, c0859o3.j, c0859o3.k, c0859o3.l);
                } else {
                    c0859o = size == SizeType.b ? oVar.c : oVar.d;
                }
            } else if (zContains) {
                int iOrdinal2 = size.ordinal();
                if (iOrdinal2 == 0 || iOrdinal2 == 1) {
                    c0859o = oVar.e;
                } else {
                    if (iOrdinal2 != 2 && iOrdinal2 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    c0859o = oVar.f;
                }
            } else {
                c0859o = oVar.b;
            }
            c0859o2 = c0859o;
        }
        if (z || zHas) {
            hVar = this;
            i = i2;
            rVarB = hVar.b(label, data, areaType, c0859o2, i);
        } else {
            hVar = this;
            i = i2;
        }
        L lE = hVar.e(label, data, triple2, areaType);
        if (str != null) {
            switch (str.hashCode()) {
                case 49:
                    if (!str.equals(PluginFileUtilsKt.VAL_FORCE_COPY_STATUS_ON)) {
                        iconPosition = IconLabelView.IconPosition.b;
                    } else {
                        iconPosition = IconLabelView.IconPosition.d;
                    }
                    break;
                case 50:
                    if (!str.equals(obj)) {
                        iconPosition = IconLabelView.IconPosition.b;
                    } else {
                        iconPosition = IconLabelView.IconPosition.c;
                    }
                    break;
                case 51:
                    if (!str.equals("3")) {
                        iconPosition = IconLabelView.IconPosition.b;
                    } else {
                        iconPosition = IconLabelView.IconPosition.e;
                    }
                    break;
                case 83253:
                    if (!str.equals("TOP")) {
                        iconPosition = IconLabelView.IconPosition.b;
                    } else {
                        iconPosition = IconLabelView.IconPosition.d;
                    }
                    break;
                case 77974012:
                    if (!str.equals("RIGHT")) {
                        iconPosition = IconLabelView.IconPosition.b;
                    } else {
                        iconPosition = IconLabelView.IconPosition.c;
                    }
                    break;
                case 1965067819:
                    if (!str.equals("BOTTOM")) {
                        iconPosition = IconLabelView.IconPosition.b;
                    } else {
                        iconPosition = IconLabelView.IconPosition.e;
                    }
                    break;
                default:
                    iconPosition = IconLabelView.IconPosition.b;
                    break;
            }
        } else {
            iconPosition = IconLabelView.IconPosition.b;
        }
        IconLabelView.IconPosition iconPosition2 = iconPosition;
        Pair pair = new Pair(size, areaType);
        String strOptString9 = label.optString("desc");
        Intrinsics.checkNotNullExpressionValue(strOptString9, "optString(...)");
        return new com.oplus.systemui.plugins.shared.template.component.model.w(rVarB, lE, interfaceC0856lT, type, zContains, 0.0f, iconPosition2, shape, Integer.valueOf(i3), pair, i, intent, pendingIntent, strOptString9, 72);
    }

    public final H d(JSONObject iconJson, StatusBarNotification data) {
        LiveAreaType areaType = LiveAreaType.f;
        Intrinsics.checkNotNullParameter(iconJson, "iconJson");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(areaType, "areaType");
        InterfaceC0206ge interfaceC0206ge = f.a;
        Pair pairP = f.p(iconJson);
        String strOptString = iconJson.optString("icon");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        Object objG = g(data, strOptString);
        Context context = this.b;
        Drawable drawableS = f.s(context, objG);
        String strOptString2 = iconJson.optString("intent");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
        Pair pairH = f.h(context, strOptString2, data);
        Intent intent = (Intent) pairH.a();
        PendingIntent pendingIntent = (PendingIntent) pairH.b();
        Context context2 = this.a;
        int dimensionPixelSize = context2.getResources().getDimensionPixelSize(R.dimen.card_template_app_icon_size);
        int iIntValue = ((Number) pairP.c()).intValue();
        int dimensionPixelSize2 = context2.getResources().getDimensionPixelSize(R.dimen.card_template_app_icon_size);
        float dimensionPixelSize3 = context2.getResources().getDimensionPixelSize(R.dimen.card_template_app_icon_radius);
        String strOptString3 = iconJson.optString("desc");
        Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
        return new H(drawableS, null, iIntValue, dimensionPixelSize, dimensionPixelSize2, dimensionPixelSize3, intent, pendingIntent, strOptString3, 10);
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00da  */
    public final L e(JSONObject pic, StatusBarNotification data, Triple triple, LiveAreaType areaType) {
        String iconRes;
        InterfaceC0852h c0851g;
        JSONObject jSONObjectOptJSONObject;
        Intrinsics.checkNotNullParameter(pic, "pic");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(areaType, "areaType");
        JSONObject jSONObjectOptJSONObject2 = pic.optJSONObject("Icon");
        if (jSONObjectOptJSONObject2 == null) {
            jSONObjectOptJSONObject2 = pic.optJSONObject("icon");
        }
        JSONObject jSONObjectOptJSONObject3 = pic.optJSONObject("ProgressWidget");
        if (jSONObjectOptJSONObject3 == null) {
            jSONObjectOptJSONObject3 = pic.optJSONObject("progressWidget");
        }
        if (jSONObjectOptJSONObject2 == null && jSONObjectOptJSONObject3 == null) {
            return null;
        }
        boolean z = jSONObjectOptJSONObject3 == null;
        JSONObject json = jSONObjectOptJSONObject2 == null ? jSONObjectOptJSONObject3 : jSONObjectOptJSONObject2;
        if (!z) {
            jSONObjectOptJSONObject2 = jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optJSONObject("icon") : null;
        } else if (jSONObjectOptJSONObject2 == null) {
            int i = CustomUIParseException.b;
            throw com.heytap.log.core.bean.b.D("createPicModel", "Icon/icon", "areaType=" + areaType + ", isIcon=true");
        }
        if (jSONObjectOptJSONObject2 == null || (iconRes = jSONObjectOptJSONObject2.optString("icon")) == null) {
            iconRes = "";
        }
        JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optJSONObject("anim") : null;
        String strOptString = jSONObjectOptJSONObject4 != null ? jSONObjectOptJSONObject4.optString("animSrc") : null;
        if (strOptString == null || strOptString.length() == 0) {
            c0851g = null;
        } else {
            Object objG = g(data, strOptString);
            if (objG == null) {
                c0851g = null;
            } else if (objG instanceof Drawable) {
                c0851g = new C0846b((Drawable) objG);
            } else if (objG instanceof InterfaceC0849e) {
                c0851g = new C0850f((InterfaceC0849e) objG, jSONObjectOptJSONObject4.optInt("repeat", 1));
            } else if (objG instanceof String) {
                c0851g = new C0845a((String) objG, jSONObjectOptJSONObject4.optInt("repeat", 1));
            } else if (objG instanceof Animation) {
                c0851g = new C0851g((Animation) objG);
            } else {
                c0851g = null;
            }
        }
        InterfaceC0206ge interfaceC0206ge = f.a;
        Pair pairP = f.p(jSONObjectOptJSONObject2);
        int iIntValue = ((Number) pairP.a()).intValue();
        boolean zBooleanValue = ((Boolean) pairP.b()).booleanValue();
        Object objG2 = g(data, iconRes);
        InterfaceC0852h interfaceC0852h = c0851g;
        SizeType iconSizeType = f.r(json != null ? json.optString(HLogConst.KEY_SIZE) : null);
        boolean z2 = z;
        String strOptString2 = json.optString("intent");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
        Pair pairH = f.h(this.b, strOptString2, data);
        Intent intent = (Intent) pairH.a();
        PendingIntent pendingIntent = (PendingIntent) pairH.b();
        Intrinsics.checkNotNull(json);
        Intrinsics.checkNotNullParameter(iconRes, "iconRes");
        Intrinsics.checkNotNullParameter(areaType, "areaType");
        Intrinsics.checkNotNullParameter(iconSizeType, "iconSizeType");
        Intrinsics.checkNotNullParameter(json, "json");
        StringBuilder sb = new StringBuilder();
        sb.append(iconRes);
        sb.append('|');
        sb.append(z2 ? "bitmap" : "progress");
        char c = '|';
        sb.append('|');
        String str = iconRes;
        sb.append(areaType.name());
        sb.append('|');
        sb.append(iconSizeType.name());
        sb.append('|');
        sb.append(iIntValue);
        sb.append('|');
        sb.append(zBooleanValue);
        if (triple != null) {
            sb.append('|');
            sb.append(triple.d() + "," + triple.e() + "," + triple.f());
            c = '|';
        }
        sb.append(c);
        sb.append(json.optString(HLogConst.KEY_SIZE));
        sb.append(c);
        sb.append(json.optString("intent"));
        sb.append(c);
        sb.append(json.optString("desc"));
        sb.append(c);
        String string = (jSONObjectOptJSONObject2 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("anim")) == null) ? null : jSONObjectOptJSONObject.toString();
        if (string == null) {
            string = "";
        }
        sb.append(string);
        if (!z2 && jSONObjectOptJSONObject3 != null) {
            sb.append('|');
            sb.append(jSONObjectOptJSONObject3.optString("progress"));
            sb.append('|');
            sb.append(jSONObjectOptJSONObject3.optInt("showProgress"));
            sb.append('|');
            JSONObject jSONObjectOptJSONObject5 = jSONObjectOptJSONObject3.optJSONObject("ring");
            String string2 = jSONObjectOptJSONObject5 != null ? jSONObjectOptJSONObject5.toString() : null;
            if (string2 == null) {
                string2 = "";
            }
            sb.append(string2);
            sb.append('|');
            sb.append(json.optString("bgColor"));
            sb.append('|');
            JSONObject jSONObjectOptJSONObject6 = json.optJSONObject("color");
            String string3 = jSONObjectOptJSONObject6 != null ? jSONObjectOptJSONObject6.toString() : null;
            sb.append(string3 == null ? "" : string3);
        }
        I i2 = new I(objG2, sb.toString());
        String key = data.getKey();
        Intrinsics.checkNotNullExpressionValue(key, "getKey(...)");
        return f.k(key, i2, new CustomUIBaseConverter$createPicModel$1(data, str, iconSizeType, areaType, objG2, this, triple, iIntValue, zBooleanValue, z2, json, interfaceC0852h, intent, pendingIntent, i2, jSONObjectOptJSONObject3));
    }

    public final O f(JSONObject progress, StatusBarNotification data) {
        JSONObject jSONObject;
        String str;
        Object obj;
        com.oplus.systemui.plugins.shared.template.component.model.w wVar;
        Object obj2;
        M m;
        com.oplus.systemui.plugins.shared.template.component.model.w wVar2;
        int color;
        N n;
        LiveAreaType areaType = LiveAreaType.f;
        Intrinsics.checkNotNullParameter(progress, "progress");
        String str2 = "data";
        Intrinsics.checkNotNullParameter(data, "data");
        String str3 = "areaType";
        Intrinsics.checkNotNullParameter(areaType, "areaType");
        String strOptString = progress.optString("desc");
        JSONObject jSONObjectOptJSONObject = progress.optJSONObject("trackIcon");
        String strOptString2 = progress.optString("trackPosition");
        JSONArray jSONArrayOptJSONArray = progress.optJSONArray("segList");
        o oVar = this.f;
        String str4 = "optString(...)";
        if (jSONArrayOptJSONArray != null) {
            Rc rcI = AbstractC0594uc.I(0, jSONArrayOptJSONArray.length());
            ArrayList arrayList = new ArrayList();
            Iterator it = rcI.iterator();
            while (((Qc) it).d) {
                JSONObject segment = jSONArrayOptJSONArray.optJSONObject(((Oc) it).nextInt());
                if (segment != null) {
                    Intrinsics.checkNotNullParameter(segment, "segment");
                    Intrinsics.checkNotNullParameter(data, "data");
                    Intrinsics.checkNotNullParameter(areaType, "areaType");
                    int iOptInt = segment.optInt("length");
                    String strOptString3 = segment.optString("color");
                    Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                    Object objG = g(data, strOptString3);
                    Integer num = objG instanceof Integer ? (Integer) objG : null;
                    int iIntValue = num != null ? num.intValue() : this.c;
                    JSONObject jSONObjectOptJSONObject2 = segment.optJSONObject("label");
                    n = new N(iOptInt, iIntValue, jSONObjectOptJSONObject2 != null ? c(jSONObjectOptJSONObject2, data, areaType, oVar.b) : null);
                } else {
                    n = null;
                }
                if (n != null) {
                    arrayList.add(n);
                }
                jSONArrayOptJSONArray = jSONArrayOptJSONArray;
                strOptString2 = strOptString2;
                jSONObjectOptJSONObject = jSONObjectOptJSONObject;
            }
            jSONObject = jSONObjectOptJSONObject;
            str = strOptString2;
            obj = arrayList;
        } else {
            jSONObject = jSONObjectOptJSONObject;
            str = strOptString2;
            obj = EmptyList.b;
        }
        JSONArray jSONArrayOptJSONArray2 = progress.optJSONArray("pointList");
        if (jSONArrayOptJSONArray2 != null) {
            Rc rcI2 = AbstractC0594uc.I(0, jSONArrayOptJSONArray2.length());
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = rcI2.iterator();
            while (((Qc) it2).d) {
                JSONObject point = jSONArrayOptJSONArray2.optJSONObject(((Oc) it2).nextInt());
                if (point != null) {
                    Intrinsics.checkNotNullParameter(point, "point");
                    Intrinsics.checkNotNullParameter(data, str2);
                    Intrinsics.checkNotNullParameter(areaType, str3);
                    int iOptInt2 = point.optInt("position");
                    JSONObject jSONObjectOptJSONObject3 = point.optJSONObject("icon");
                    String strOptString4 = point.optString("color");
                    Intrinsics.checkNotNullExpressionValue(strOptString4, str4);
                    Object objG2 = g(data, strOptString4);
                    Integer num2 = objG2 instanceof Integer ? (Integer) objG2 : null;
                    if (num2 != null) {
                        color = num2.intValue();
                        wVar2 = null;
                    } else {
                        wVar2 = null;
                        color = this.a.getResources().getColor(R.color.default_point_color, null);
                    }
                    JSONObject jSONObjectOptJSONObject4 = point.optJSONObject("label");
                    m = new M(iOptInt2, jSONObjectOptJSONObject3 != null ? d(jSONObjectOptJSONObject3, data) : wVar2, color, jSONObjectOptJSONObject4 != null ? c(jSONObjectOptJSONObject4, data, areaType, oVar.g) : wVar2);
                } else {
                    str4 = str4;
                    m = null;
                }
                if (m != null) {
                    arrayList2.add(m);
                }
                jSONArrayOptJSONArray2 = jSONArrayOptJSONArray2;
                str2 = str2;
                str3 = str3;
                it2 = it2;
                str4 = str4;
            }
            wVar = null;
            obj2 = arrayList2;
        } else {
            wVar = null;
            obj2 = EmptyList.b;
        }
        int iOptInt3 = progress.optInt("progress");
        int iOptInt4 = progress.optInt(HLogConst.KEY_SIZE);
        JSONObject jSONObjectOptJSONObject5 = progress.optJSONObject("label");
        boolean zOptBoolean = progress.optBoolean("styledByProgress");
        boolean zOptBoolean2 = progress.optBoolean("indeterminate");
        int iOptInt5 = progress.optInt("segSpace", 0);
        String strOptString5 = progress.optString("lightEffect");
        Intrinsics.checkNotNull(strOptString5);
        String str5 = (String) g(data, strOptString5);
        if (str5 != null) {
            strOptString5 = str5;
        }
        ArrayList arrayListN = com.heytap.log.strategy.f.N(strOptString5);
        H hD = jSONObject != null ? d(jSONObject, data) : wVar;
        InterfaceC0206ge interfaceC0206ge = f.a;
        Intrinsics.checkNotNull(str);
        String str6 = str;
        Intrinsics.checkNotNullParameter(str6, "str");
        String upperCase = str6.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        ProgressModel$TrackPosition progressModel$TrackPosition = Intrinsics.areEqual(upperCase, "TOP") ? ProgressModel$TrackPosition.b : ProgressModel$TrackPosition.c;
        ArrayList arrayListS0 = L6.s0((Collection) obj);
        ArrayList arrayListS1 = L6.s0((Collection) obj2);
        com.oplus.systemui.plugins.shared.template.component.model.w wVarC = jSONObjectOptJSONObject5 != null ? c(jSONObjectOptJSONObject5, data, areaType, oVar.b) : wVar;
        Intrinsics.checkNotNull(strOptString);
        return new O(hD, progressModel$TrackPosition, arrayListS0, arrayListS1, iOptInt3, iOptInt4, wVarC, zOptBoolean, zOptBoolean2, arrayListN, iOptInt5, strOptString);
    }

    public final Object g(StatusBarNotification statusBarNotification, String str) {
        InterfaceC0206ge interfaceC0206ge = f.a;
        return f.m(this.b, str, statusBarNotification);
    }
}
