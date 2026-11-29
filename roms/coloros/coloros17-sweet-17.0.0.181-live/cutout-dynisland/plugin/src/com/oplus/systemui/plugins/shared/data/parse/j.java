package com.oplus.systemui.plugins.shared.data.parse;

import android.content.Context;
import android.graphics.Bitmap;
import android.service.notification.StatusBarNotification;
import android.widget.RemoteViews;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.shared.data.model.LACardSectionStyle;
import com.oplus.systemui.plugins.shared.data.model.LayoutAlign;
import com.oplus.systemui.plugins.shared.template.component.model.C0857m;
import com.oplus.systemui.plugins.shared.template.component.model.C0860p;
import com.oplus.systemui.plugins.shared.template.component.model.C0862s;
import com.oplus.systemui.plugins.shared.template.component.model.G;
import com.oplus.systemui.plugins.shared.template.component.model.InterfaceC0856l;
import com.oplus.systemui.plugins.shared.template.component.model.L;
import com.oplus.systemui.plugins.shared.template.component.model.PositionEnum;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class j extends h {
    public final Context g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(Context context, Context hostContext) {
        super(context, hostContext);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(hostContext, "hostContext");
        this.g = hostContext;
    }

    public final com.oplus.systemui.plugins.shared.data.model.e k(JSONObject cardData, StatusBarNotification data, LiveAreaType areaType) {
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(areaType, "areaType");
        JSONObject jSONObjectOptJSONObject = cardData.optJSONObject("attr");
        InterfaceC0206ge interfaceC0206ge = f.a;
        InterfaceC0856l interfaceC0856lG = f.g(this.g, jSONObjectOptJSONObject, data, "background");
        String strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("gravity") : null;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C0857m c0857mA = a(cardData, "btns", data, areaType);
        if (c0857mA != null) {
            linkedHashMap.put("buttonList", c0857mA);
        }
        return new com.oplus.systemui.plugins.shared.data.model.e(f.i(strOptString, LayoutAlign.c), LACardSectionStyle.f, linkedHashMap, interfaceC0856lG, null, 16);
    }

    public final com.oplus.systemui.plugins.shared.data.model.e l(JSONObject cardData, StatusBarNotification data, LiveAreaType areaType) {
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(areaType, "areaType");
        JSONObject jSONObjectOptJSONObject = cardData.optJSONObject("attr");
        InterfaceC0206ge interfaceC0206ge = f.a;
        Context context = this.g;
        InterfaceC0856l interfaceC0856lG = f.g(context, jSONObjectOptJSONObject, data, "background");
        String strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("gravity") : null;
        String strOptString2 = cardData.optString("rvId");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
        RemoteViews remoteViews = (RemoteViews) f.m(context, strOptString2, data);
        if (remoteViews != null) {
            String packageName = data.getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
            return new com.oplus.systemui.plugins.shared.data.model.e(f.i(strOptString, LayoutAlign.b), LACardSectionStyle.e, kotlin.collections.a.K(new Pair("customModule", new C0862s(remoteViews, packageName))), interfaceC0856lG, null, 16);
        }
        int i = CustomUIParseException.b;
        throw com.heytap.log.core.bean.b.D("cardCustomSectionConverter", "remoteView", "areaType=" + areaType + ", rvId=" + cardData.optString("rvId") + ", pkg=" + data.getPackageName());
    }

    public final com.oplus.systemui.plugins.shared.data.model.e m(JSONObject cardData, StatusBarNotification data, LiveAreaType areaType, LinkedHashMap linkedHashMap) {
        j jVar;
        StatusBarNotification statusBarNotification;
        LiveAreaType liveAreaType;
        JSONObject jSONObjectOptJSONObject;
        L lE;
        L lE2;
        Bitmap bitmap;
        CharSequence charSequenceG;
        CharSequence charSequenceG2;
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(areaType, "areaType");
        JSONObject jSONObjectOptJSONObject2 = cardData.optJSONObject("attr");
        InterfaceC0206ge interfaceC0206ge = f.a;
        InterfaceC0856l interfaceC0856lG = f.g(this.g, jSONObjectOptJSONObject2, data, "background");
        String strOptString = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optString("gravity") : null;
        JSONObject jSONObjectOptJSONObject3 = cardData.optJSONObject("firstIcon");
        JSONObject jSONObjectOptJSONObject4 = cardData.optJSONObject("firstTitle");
        JSONObject jSONObjectOptJSONObject5 = cardData.optJSONObject("firstContent");
        JSONArray jSONArrayOptJSONArray = cardData.optJSONArray("lastIcons");
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        o oVar = this.f;
        if (jSONObjectOptJSONObject4 != null) {
            com.oplus.systemui.plugins.shared.template.component.model.r rVarB = b(jSONObjectOptJSONObject4, data, areaType, oVar.k, 0);
            linkedHashMap2.put("content", rVarB);
            C0860p c0860p = rVarB instanceof C0860p ? (C0860p) rVarB : null;
            if (c0860p != null && (charSequenceG2 = c0860p.g()) != null && linkedHashMap != null) {
                linkedHashMap.put("oplus.AodTitle", charSequenceG2.toString());
            }
        }
        if (jSONObjectOptJSONObject5 != null) {
            jVar = this;
            statusBarNotification = data;
            liveAreaType = areaType;
            com.oplus.systemui.plugins.shared.template.component.model.r rVarB2 = jVar.b(jSONObjectOptJSONObject5, statusBarNotification, liveAreaType, oVar.m, 0);
            linkedHashMap2.put("subContent", rVarB2);
            C0860p c0860p2 = rVarB2 instanceof C0860p ? (C0860p) rVarB2 : null;
            if (c0860p2 != null && (charSequenceG = c0860p2.g()) != null && linkedHashMap != null) {
                linkedHashMap.put("oplus.AodContent", charSequenceG.toString());
            }
        } else {
            jVar = this;
            statusBarNotification = data;
            liveAreaType = areaType;
        }
        if (jSONObjectOptJSONObject3 != null && (lE2 = jVar.e(jSONObjectOptJSONObject3, statusBarNotification, null, liveAreaType)) != null) {
            linkedHashMap2.put("image", lE2);
            G g = lE2 instanceof G ? (G) lE2 : null;
            if (g != null && (bitmap = g.a) != null && linkedHashMap != null) {
                linkedHashMap.put("oplus.AodIcon", bitmap);
            }
        }
        C0857m c0857mA = jVar.a(cardData, "lastBtns", statusBarNotification, liveAreaType);
        if (c0857mA != null) {
            linkedHashMap2.put("buttonList", c0857mA);
        } else if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0 && (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) != null && (lE = jVar.e(jSONObjectOptJSONObject, statusBarNotification, null, liveAreaType)) != null) {
            linkedHashMap2.put("picModule", lE);
        }
        return new com.oplus.systemui.plugins.shared.data.model.e(f.i(strOptString, LayoutAlign.b), LACardSectionStyle.i, linkedHashMap2, interfaceC0856lG, null, 16);
    }

    public final com.oplus.systemui.plugins.shared.data.model.e n(JSONObject cardData, StatusBarNotification data, LiveAreaType areaType) {
        Object obj;
        Object obj2;
        j jVar;
        StatusBarNotification statusBarNotification;
        LiveAreaType liveAreaType;
        j jVar2;
        StatusBarNotification statusBarNotification2;
        LiveAreaType liveAreaType2;
        L lE;
        L lE2;
        L lE3;
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(areaType, "areaType");
        JSONObject jSONObjectOptJSONObject = cardData.optJSONObject("attr");
        InterfaceC0206ge interfaceC0206ge = f.a;
        InterfaceC0856l interfaceC0856lG = f.g(this.g, jSONObjectOptJSONObject, data, "background");
        String strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("gravity") : null;
        JSONObject jSONObjectOptJSONObject2 = cardData.optJSONObject("firstContent");
        JSONObject jSONObjectOptJSONObject3 = cardData.optJSONObject("firstLabel");
        JSONObject jSONObjectOptJSONObject4 = cardData.optJSONObject("firstTitle");
        JSONObject jSONObjectOptJSONObject5 = cardData.optJSONObject("firstIcon");
        JSONObject jSONObjectOptJSONObject6 = cardData.optJSONObject("lastContent");
        JSONObject jSONObjectOptJSONObject7 = cardData.optJSONObject("lastLabel");
        JSONObject jSONObjectOptJSONObject8 = cardData.optJSONObject("lastTitle");
        JSONObject jSONObjectOptJSONObject9 = cardData.optJSONObject("lastIcon");
        JSONObject jSONObjectOptJSONObject10 = cardData.optJSONObject("spaceIcon");
        JSONObject jSONObjectOptJSONObject11 = cardData.optJSONObject("spaceSubText");
        JSONObject jSONObjectOptJSONObject12 = cardData.optJSONObject("spaceText");
        JSONObject jSONObjectOptJSONObject13 = cardData.optJSONObject("firstExLabel");
        JSONObject jSONObjectOptJSONObject14 = cardData.optJSONObject("lastExLabel");
        JSONObject jSONObjectOptJSONObject15 = cardData.optJSONObject("firstLabelSub");
        JSONObject jSONObjectOptJSONObject16 = cardData.optJSONObject("lastLabelSub");
        String strOptString2 = cardData.optString("contentPos");
        String strOptString3 = cardData.optString("labelPos");
        String strOptString4 = cardData.optString("exLabelPos");
        String strOptString5 = cardData.optString("spacePos");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (jSONObjectOptJSONObject5 != null && (lE3 = e(jSONObjectOptJSONObject5, data, null, areaType)) != null) {
            linkedHashMap.put("picLeft", lE3);
        }
        o oVar = this.f;
        if (jSONObjectOptJSONObject4 != null) {
            obj = "spacePos";
            obj2 = "contentPos";
            linkedHashMap.put("titleLeft", b(jSONObjectOptJSONObject4, data, areaType, oVar.j, 0));
        } else {
            obj = "spacePos";
            obj2 = "contentPos";
        }
        if (jSONObjectOptJSONObject3 != null) {
            linkedHashMap.put("subTitleLeft", b(jSONObjectOptJSONObject3, data, areaType, oVar.o, 0));
        }
        if (jSONObjectOptJSONObject2 != null) {
            jVar = this;
            statusBarNotification = data;
            liveAreaType = areaType;
            linkedHashMap.put("contentLeft", jVar.b(jSONObjectOptJSONObject2, statusBarNotification, liveAreaType, oVar.n, 0));
        } else {
            jVar = this;
            statusBarNotification = data;
            liveAreaType = areaType;
        }
        if (jSONObjectOptJSONObject9 != null && (lE2 = jVar.e(jSONObjectOptJSONObject9, statusBarNotification, null, liveAreaType)) != null) {
            linkedHashMap.put("picRight", lE2);
        }
        if (jSONObjectOptJSONObject8 != null) {
            linkedHashMap.put("titleRight", jVar.b(jSONObjectOptJSONObject8, statusBarNotification, liveAreaType, oVar.j, 0));
        }
        if (jSONObjectOptJSONObject7 != null) {
            linkedHashMap.put("subTitleRight", b(jSONObjectOptJSONObject7, data, areaType, oVar.o, 0));
        }
        if (jSONObjectOptJSONObject6 != null) {
            jVar2 = this;
            statusBarNotification2 = data;
            liveAreaType2 = areaType;
            linkedHashMap.put("contentRight", jVar2.b(jSONObjectOptJSONObject6, statusBarNotification2, liveAreaType2, oVar.n, 0));
        } else {
            jVar2 = this;
            statusBarNotification2 = data;
            liveAreaType2 = areaType;
        }
        if (jSONObjectOptJSONObject10 != null && (lE = jVar2.e(jSONObjectOptJSONObject10, statusBarNotification2, null, liveAreaType2)) != null) {
            linkedHashMap.put("pic", lE);
        }
        if (jSONObjectOptJSONObject11 != null) {
            linkedHashMap.put("subContentCenter", jVar2.b(jSONObjectOptJSONObject11, statusBarNotification2, liveAreaType2, oVar.o, 0));
        }
        if (jSONObjectOptJSONObject12 != null) {
            linkedHashMap.put("contentCenter", b(jSONObjectOptJSONObject12, data, areaType, oVar.r, 0));
        }
        if (jSONObjectOptJSONObject13 != null) {
            linkedHashMap.put("exSubTitleLeft", b(jSONObjectOptJSONObject13, data, areaType, oVar.o, 0));
        }
        if (jSONObjectOptJSONObject14 != null) {
            linkedHashMap.put("exSubTitleRight", b(jSONObjectOptJSONObject14, data, areaType, oVar.o, 0));
        }
        if (jSONObjectOptJSONObject15 != null) {
            linkedHashMap.put("subTitleLeftSub", b(jSONObjectOptJSONObject15, data, areaType, oVar.p, 0));
        }
        if (jSONObjectOptJSONObject16 != null) {
            linkedHashMap.put("subTitleRightSub", b(jSONObjectOptJSONObject16, data, areaType, oVar.p, 0));
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        Intrinsics.checkNotNull(strOptString2);
        if (strOptString2.length() > 0) {
            linkedHashMap2.put(obj2, f.l(strOptString2, PositionEnum.LEFT));
        }
        Intrinsics.checkNotNull(strOptString3);
        if (strOptString3.length() > 0) {
            linkedHashMap2.put("labelPos", f.l(strOptString3, PositionEnum.TOP));
        }
        Intrinsics.checkNotNull(strOptString4);
        if (strOptString4.length() > 0) {
            linkedHashMap2.put("exLabelPos", f.l(strOptString4, PositionEnum.TOP));
        }
        Intrinsics.checkNotNull(strOptString5);
        if (strOptString5.length() > 0) {
            linkedHashMap2.put(obj, f.l(strOptString5, PositionEnum.MIDDLE));
        }
        return new com.oplus.systemui.plugins.shared.data.model.e(f.i(strOptString, LayoutAlign.b), LACardSectionStyle.g, linkedHashMap, interfaceC0856lG, linkedHashMap2);
    }
}
