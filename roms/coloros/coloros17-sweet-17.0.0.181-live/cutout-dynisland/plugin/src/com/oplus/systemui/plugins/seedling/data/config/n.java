package com.oplus.systemui.plugins.seedling.data.config;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import com.oplus.seedling.sdk.statistics.StatisticsTrackUtil;
import com.oplus.systemui.livealert.seedling.origin.q;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.r8.I6;
import com.oplus.systemui.plugins.r8.L6;
import com.oplus.systemui.plugins.r8.Mi;
import com.oplus.systemui.plugins.seedling.notification.rule.NotificationLAStyle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.EmptySet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class n {
    public static final Object h = kotlin.a.a(LazyThreadSafetyMode.b, new com.oplus.systemui.livealert.classic.common.a(27));
    public Handler b;
    public boolean c;
    public Context d;
    public final Object a = kotlin.a.a(LazyThreadSafetyMode.b, new com.oplus.systemui.livealert.classic.common.a(28));
    public final ConcurrentHashMap e = new ConcurrentHashMap();
    public final ArrayList f = new ArrayList();
    public final q g = new q(7, this);

    public static String b(String str) {
        return StringsKt__StringsJVMKt.startsWith$default(str, "laid_", false, 2, null) ? (String) L6.d0(StringsKt.D(str, new String[]{"_"}, 0, 6), 1) : str;
    }

    public final boolean a(String id) {
        e eVarF;
        Intrinsics.checkNotNullParameter(id, "id");
        return (f(id) == null && !Intrinsics.areEqual("ubiquitousGuideServiceId", id)) || ((eVarF = f(id)) != null && eVarF.c == 1);
    }

    public final d c() {
        g gVar = (g) g();
        gVar.getClass();
        Intrinsics.checkNotNullParameter("liveAlertConfig", "tagName");
        Map map = gVar.e;
        b bVar = map != null ? (b) map.get("liveAlertConfig") : null;
        return bVar != null ? (d) bVar : new d("None", "", "", "", "");
    }

    public final a d() {
        g gVar = (g) g();
        gVar.getClass();
        Intrinsics.checkNotNullParameter("bubbleConfig", "tagName");
        Map map = gVar.e;
        b bVar = map != null ? (b) map.get("bubbleConfig") : null;
        return bVar != null ? (a) bVar : new a(600000L, 180000L, "", "");
    }

    public final ArrayList e() {
        int i = 0;
        List listD = StringsKt.D(c().e, new String[]{";"}, 0, 6);
        ArrayList arrayList = new ArrayList(I6.W(listD));
        Iterator it = listD.iterator();
        while (it.hasNext()) {
            arrayList.add(StringsKt__StringsKt.trim((CharSequence) ((String) it.next())).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    public final e f(String id) {
        String strB;
        Intrinsics.checkNotNullParameter(id, "id");
        ConcurrentHashMap concurrentHashMap = this.e;
        e eVar = (e) concurrentHashMap.get(id);
        if (eVar != null) {
            return eVar;
        }
        if (StringsKt__StringsJVMKt.startsWith$default(id, "laid_", false, 2, null) && (strB = b(id)) != null) {
            return (e) concurrentHashMap.get("laid_".concat(strB));
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.oplus.systemui.plugins.r8.ge, java.lang.Object] */
    public final c g() {
        return (c) this.a.getValue();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:75:0x0179  */
    public final void h(CopyOnWriteArrayList copyOnWriteArrayList) {
        NotificationLAStyle notificationLAStyle;
        boolean z = true;
        if (copyOnWriteArrayList == null) {
            o.j("EntryData", "WhiteListDataManager", "onChanged failed for null list", 8);
            return;
        }
        this.e.clear();
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            e eVar = (e) it.next();
            this.e.put(eVar.a, eVar);
        }
        Object defaultStyles = c().f;
        LinkedHashSet configs = new LinkedHashSet();
        Iterator it2 = copyOnWriteArrayList.iterator();
        while (true) {
            int i = 0;
            if (!it2.hasNext()) {
                o.d("EntryData", "WhiteListDataManager", "updateLAConfigData:" + defaultStyles + " " + configs, null, 8);
                Object obj = com.oplus.systemui.plugins.seedling.notification.rule.b.h;
                com.oplus.systemui.plugins.seedling.notification.rule.b bVarA = com.heytap.log.strategy.f.A();
                bVarA.getClass();
                Intrinsics.checkNotNullParameter(configs, "configs");
                bVarA.a.g(configs);
                com.oplus.systemui.plugins.seedling.notification.rule.b bVarA2 = com.heytap.log.strategy.f.A();
                bVarA2.getClass();
                Intrinsics.checkNotNullParameter(defaultStyles, "defaultStyles");
                bVarA2.c.g(defaultStyles);
                com.oplus.systemui.plugins.seedling.notification.rule.b bVarA3 = com.heytap.log.strategy.f.A();
                ArrayList pkgList = e();
                bVarA3.getClass();
                Intrinsics.checkNotNullParameter(pkgList, "pkgList");
                bVarA3.e.g(pkgList);
                o.t("EntryData", "WhiteListDataManager", "setCanDeleteDataList");
                ArrayList arrayList = this.f;
                arrayList.clear();
                for (Map.Entry entry : this.e.entrySet()) {
                    String str = (String) entry.getKey();
                    e eVar2 = (e) entry.getValue();
                    if (eVar2.c == 0) {
                        Bundle bundle = new Bundle();
                        bundle.putString(StatisticsTrackUtil.KEY_SERVICE_ID, str);
                        bundle.putInt("canDelete", eVar2.c);
                        arrayList.add(bundle);
                    }
                }
                Handler handler = this.b;
                if (handler == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bgHandler");
                    handler = null;
                }
                handler.post(new m(this, 2));
                o.d("EntryData", "WhiteListDataManager", "updateDisableSeedlingConfig: " + c().d, null, 8);
                Context context = this.d;
                if (context != null) {
                    if (((Boolean) com.oplus.systemui.plugins.common.config.a.g.getValue()).booleanValue()) {
                        Handler handler2 = this.b;
                        if (handler2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("bgHandler");
                            handler2 = null;
                        }
                        handler2.post(new com.oplus.systemui.livealert.classic.source.d(19, this, context));
                    }
                    Handler handler3 = this.b;
                    if (handler3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("bgHandler");
                        handler3 = null;
                    }
                    handler3.post(new Mi(context, 2));
                }
                com.oplus.systemui.plugins.baseservice.config.a aVar = (com.oplus.systemui.plugins.baseservice.config.a) com.heytap.log.strategy.f.r(com.oplus.systemui.plugins.baseservice.config.a.class);
                synchronized (aVar.a) {
                    try {
                        ArrayList arrayList2 = aVar.a;
                        int size = arrayList2.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj2 = arrayList2.get(i2);
                            i2++;
                            ((com.oplus.systemui.livealert.notification.source.f) obj2).e();
                        }
                        Unit unit = Unit.a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                o.d("EntryData", "WhiteListDataManager", "onChanged-mWhiteMap: " + this.e, null, 8);
                return;
            }
            e eVar3 = (e) it2.next();
            if (StringsKt__StringsJVMKt.startsWith$default(eVar3.a, "laid_", false, 2, null)) {
                String str2 = eVar3.a;
                String strB = b(str2);
                String str3 = strB == null ? str2 : strB;
                ConcurrentHashMap concurrentHashMap = this.e;
                e eVar4 = (e) concurrentHashMap.get(str2);
                String str4 = eVar4 != null ? eVar4.p : null;
                e eVar5 = (e) concurrentHashMap.get(str2);
                boolean z2 = !((eVar5 == null || eVar5.q != 0) ? false : z);
                e eVar6 = (e) concurrentHashMap.get(str2);
                Float fValueOf = eVar6 != null ? Float.valueOf(eVar6.r) : null;
                e eVar7 = (e) concurrentHashMap.get(str2);
                Integer numValueOf = eVar7 != null ? Integer.valueOf(eVar7.s) : null;
                String str5 = str4;
                float fFloatValue = fValueOf != null ? fValueOf.floatValue() : 8.0f;
                int iIntValue = numValueOf != null ? numValueOf.intValue() : 2;
                String defaultStyle = String.valueOf(str5);
                boolean z3 = z;
                Intrinsics.checkNotNullParameter(defaultStyle, "defaultStyle");
                Intrinsics.checkNotNullParameter("", "defaultScore");
                Intrinsics.checkNotNullParameter("", "defaultLevel");
                Intrinsics.checkNotNullParameter("", "disableSeedling");
                Intrinsics.checkNotNullParameter("", "ignorePromotedPermission");
                EmptySet emptySet = EmptySet.b;
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                List listD = StringsKt.D(defaultStyle, new String[]{";"}, 0, 6);
                ArrayList arrayList3 = new ArrayList(I6.W(listD));
                Iterator it3 = listD.iterator();
                while (it3.hasNext()) {
                    arrayList3.add(StringsKt__StringsKt.trim((CharSequence) ((String) it3.next())).toString());
                }
                ArrayList arrayList4 = new ArrayList();
                int size2 = arrayList3.size();
                while (i < size2) {
                    Object obj3 = arrayList3.get(i);
                    i++;
                    if (((String) obj3).length() > 0) {
                        arrayList4.add(obj3);
                    }
                }
                int size3 = arrayList4.size();
                int i3 = 0;
                while (i3 < size3) {
                    Object obj4 = arrayList4.get(i3);
                    i3++;
                    String lowerCase = ((String) obj4).toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    switch (lowerCase) {
                        case "standardstyle":
                            notificationLAStyle = NotificationLAStyle.c;
                            break;
                        case "customstyle":
                            notificationLAStyle = NotificationLAStyle.e;
                            break;
                        case "callstyle":
                            notificationLAStyle = NotificationLAStyle.g;
                            break;
                        case "bigtextstyle":
                            notificationLAStyle = NotificationLAStyle.d;
                            break;
                        case "progressstyle":
                            notificationLAStyle = NotificationLAStyle.f;
                            break;
                        default:
                            notificationLAStyle = NotificationLAStyle.b;
                            break;
                    }
                    linkedHashSet.add(notificationLAStyle);
                }
                o.d("Base", "LiveAlertGlobeConfigData", "ruleStrList: " + arrayList4 + " ruleMap: " + linkedHashSet, null, 8);
                d.a("");
                d.a("");
                configs.add(new com.oplus.systemui.plugins.seedling.notification.rule.a(str3, fFloatValue, iIntValue, z2, linkedHashSet));
                z = z3;
            }
        }
    }
}
