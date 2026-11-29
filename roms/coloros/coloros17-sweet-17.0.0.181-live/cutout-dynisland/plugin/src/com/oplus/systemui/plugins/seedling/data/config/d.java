package com.oplus.systemui.plugins.seedling.data.config;

import android.util.SparseArray;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.r8.I6;
import com.oplus.systemui.plugins.seedling.notification.rule.NotificationLAStyle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import kotlin.Pair;
import kotlin.collections.EmptySet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class d implements b {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final Object f;
    public final SparseArray g;
    public final SparseArray h;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:34:0x00d8  */
    public d(String defaultStyle, String defaultScore, String defaultLevel, String disableSeedling, String ignorePromotedPermission) {
        NotificationLAStyle notificationLAStyle;
        Intrinsics.checkNotNullParameter(defaultStyle, "defaultStyle");
        Intrinsics.checkNotNullParameter(defaultScore, "defaultScore");
        Intrinsics.checkNotNullParameter(defaultLevel, "defaultLevel");
        Intrinsics.checkNotNullParameter(disableSeedling, "disableSeedling");
        Intrinsics.checkNotNullParameter(ignorePromotedPermission, "ignorePromotedPermission");
        this.a = defaultStyle;
        this.b = defaultScore;
        this.c = defaultLevel;
        this.d = disableSeedling;
        this.e = ignorePromotedPermission;
        this.f = EmptySet.b;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int i = 0;
        List listD = StringsKt.D(defaultStyle, new String[]{";"}, 0, 6);
        ArrayList arrayList = new ArrayList(I6.W(listD));
        Iterator it = listD.iterator();
        while (it.hasNext()) {
            arrayList.add(StringsKt__StringsKt.trim((CharSequence) ((String) it.next())).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            String lowerCase = ((String) obj2).toLowerCase(Locale.ROOT);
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
        o.d("Base", "LiveAlertGlobeConfigData", "ruleStrList: " + arrayList2 + " ruleMap: " + linkedHashSet, null, 8);
        this.f = linkedHashSet;
        this.g = a(this.b);
        this.h = a(this.c);
    }

    public static SparseArray a(String str) {
        Pair pair;
        SparseArray sparseArray = new SparseArray();
        Iterator it = StringsKt.D(str, new String[]{";"}, 0, 6).iterator();
        while (it.hasNext()) {
            List listD = StringsKt.D((String) it.next(), new String[]{":"}, 0, 6);
            if (listD.size() == 2) {
                try {
                    pair = new Pair(Integer.valueOf(Integer.parseInt((String) listD.get(0))), Float.valueOf(Float.parseFloat((String) listD.get(1))));
                } catch (NumberFormatException unused) {
                    o.j("Base", "LiveAlertGlobeConfigData", "error: " + listD.get(0) + ", " + listD.get(1), 8);
                    pair = null;
                }
            } else {
                pair = null;
            }
            if (pair == null) {
                return new SparseArray();
            }
            sparseArray.put(((Number) pair.c()).intValue(), pair.d());
        }
        return sparseArray;
    }

    public final String toString() {
        return "LiveAlertGlobeConfigData(defaultStyle=" + this.a + ", defaultScore=" + this.b + ", defaultLevel=" + this.c + "), disableSeedling=" + this.d + "ignorePromotedPermission=" + this.e;
    }
}
