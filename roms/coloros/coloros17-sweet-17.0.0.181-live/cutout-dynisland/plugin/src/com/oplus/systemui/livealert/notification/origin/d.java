package com.oplus.systemui.livealert.notification.origin;

import android.app.Notification;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import com.oplus.seedling.sdk.statistics.StatisticsTrackUtil;
import com.oplus.systemui.livealert.classic.origin.h;
import com.oplus.systemui.plugins.common.util.n;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.livealert.lib.EntryType;
import com.oplus.systemui.plugins.livealert.lib.LiveAlertType;
import com.oplus.systemui.plugins.livealert.lib.SourceType;
import com.oplus.systemui.plugins.livealert.lib.j;
import com.oplus.systemui.plugins.livealert.lib.m;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.r8.L6;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class d implements m {
    public StatusBarNotification a;
    public com.oplus.systemui.plugins.shared.api.d b;
    public final EntryType c;
    public JSONObject d;
    public Bundle e;
    public long f;
    public long g;
    public boolean h;
    public boolean i;
    public final ArrayList j;
    public final Bundle k;
    public final b l;
    public final String m;
    public final String n;
    public Map o;
    public boolean p;
    public final InterfaceC0206ge q;

    public d(StatusBarNotification sbn, com.oplus.systemui.plugins.shared.api.d dVar, EntryType entranceType) {
        String strConcat;
        Intrinsics.checkNotNullParameter(sbn, "sbn");
        Intrinsics.checkNotNullParameter(entranceType, "entranceType");
        this.a = sbn;
        this.b = dVar;
        this.c = entranceType;
        this.f = SystemClock.uptimeMillis();
        this.g = this.a.getPostTime();
        this.j = new ArrayList();
        Bundle bundle = new Bundle();
        bundle.putString("key", this.a.getKey());
        bundle.putInt(StatisticsTrackUtil.KEY_ENTRANCE, entranceType.a());
        this.k = bundle;
        this.l = new b(this);
        String packageName = this.a.getPackageName();
        String tag = this.a.getTag();
        this.m = com.heytap.log.a.C("laid_", packageName, (tag == null || (strConcat = "_".concat(tag)) == null) ? "" : strConcat);
        String key = this.a.getKey();
        Intrinsics.checkNotNullExpressionValue(key, "getKey(...)");
        this.n = key;
        this.o = kotlin.collections.a.E();
        this.q = kotlin.a.b(new com.oplus.systemui.livealert.classic.origin.a(1, this));
    }

    public static final String w(d dVar) {
        Object obj = dVar.o.get("receiverUri");
        String str = obj instanceof String ? (String) obj : null;
        return str == null ? "" : str;
    }

    public final synchronized void A() {
        Map mapE;
        JSONObject jSONObjectOptJSONObject;
        try {
            boolean z = com.oplus.systemui.plugins.common.util.c.a;
            JSONObject jSONObjectC = com.oplus.systemui.plugins.common.util.c.c(this.a, ((Boolean) this.q.getValue()).booleanValue());
            this.d = jSONObjectC;
            if (jSONObjectC == null || (jSONObjectOptJSONObject = jSONObjectC.optJSONObject("extensibleActionMap")) == null || (mapE = com.oplus.systemui.plugins.common.util.c.d(jSONObjectOptJSONObject)) == null) {
                mapE = kotlin.collections.a.E();
            }
            Intrinsics.checkNotNullParameter(mapE, "<set-?>");
            this.o = mapE;
            this.p = true;
            this.f = SystemClock.uptimeMillis();
            if (h()) {
                this.g = SystemClock.uptimeMillis();
            }
            this.e = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void B() {
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            e eVar = (e) obj;
            com.oplus.systemui.plugins.shared.api.d dVar = eVar.b.b;
            if (dVar != null) {
                eVar.c.o(dVar);
            }
        }
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final boolean a() {
        return false;
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final long b() {
        return this.a.getPostTime();
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final float c() {
        return Intrinsics.areEqual(this.a.getNotification().extras.getString("android.template"), Notification.CallStyle.class.getName()) ? 15.0f : 8.0f;
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final int d() {
        JSONObject jSONObject = this.d;
        if (jSONObject != null) {
            return jSONObject.optInt("remindType", 0);
        }
        return 0;
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final String e() {
        String strOptString;
        JSONObject jSONObject = this.d;
        return (jSONObject == null || (strOptString = jSONObject.optString("dataSourcePkgName")) == null) ? this.a.getPackageName() : strOptString;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d) {
            return Intrinsics.areEqual(this.n, ((d) obj).n);
        }
        o.d("Origin", "NotificationLADataModel", "not default data " + (obj != null ? obj.getClass() : null), null, 8);
        return false;
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final long f() {
        return this.f;
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final int g() {
        return 2;
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final String getKey() {
        return this.n;
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final SourceType getSourceType() {
        return SourceType.SOURCE_NOTIFICATION;
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final int getUserId() {
        return this.a.getUserId();
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final boolean h() {
        JSONObject jSONObject = this.d;
        if (jSONObject != null) {
            return jSONObject.optBoolean("isMilestone", false);
        }
        return false;
    }

    public final int hashCode() {
        return this.n.hashCode();
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final LiveAlertType i() {
        return LiveAlertType.c;
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final synchronized List j() {
        return L6.r0(this.j);
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final EntryType k() {
        return this.c;
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final j l() {
        return this.l;
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final synchronized boolean m() {
        return this.j.size() >= ((ArrayList) new b(this).b()).size() || this.c == EntryType.ENTRY_AOD;
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final Map n() {
        return this.o;
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final String o() {
        return this.a.getPackageName();
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final boolean p() {
        return false;
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final String q() {
        return this.m;
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final boolean r() {
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObject = this.d;
        EntryType entryType = this.c;
        if (jSONObject == null || (jSONArrayOptJSONArray = jSONObject.optJSONArray("showHostMap")) == null) {
            return entryType == EntryType.ENTRY_STATUS_BAR;
        }
        Integer numValueOf = Integer.valueOf(entryType.a());
        int length = jSONArrayOptJSONArray.length();
        for (int i = 0; i < length; i++) {
            if (Intrinsics.areEqual(jSONArrayOptJSONArray.opt(i), numValueOf)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final boolean s() {
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObject = this.d;
        if (jSONObject != null && (jSONArrayOptJSONArray = jSONObject.optJSONArray("lockScreenShowHostMap")) != null) {
            Integer numValueOf = Integer.valueOf(this.c.a());
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                if (Intrinsics.areEqual(jSONArrayOptJSONArray.opt(i), numValueOf)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final synchronized Bundle t() {
        String string;
        String string2;
        Bundle bundle;
        CharSequence charSequence;
        Bundle bundle2;
        CharSequence charSequence2;
        Bundle bundle3;
        Icon icon;
        try {
            Bundle bundle4 = this.e;
            if (bundle4 != null) {
                return bundle4;
            }
            Bundle bundle5 = new Bundle();
            bundle5.putString("serviceTitleName", "");
            bundle5.putInt("switchType", 0);
            bundle5.putInt("supportEntrance", 64);
            bundle5.putString("brandCode", "");
            bundle5.putString(StatisticsTrackUtil.KEY_SERVICE_INSTANCE_ID, "");
            bundle5.putLong("intentId", 0L);
            bundle5.putString("policy", "");
            com.oplus.systemui.plugins.shared.api.d dVar = this.b;
            Icon smallIcon = null;
            if (dVar == null) {
                dVar = null;
            }
            Bundle bundleA = dVar != null ? dVar.a() : null;
            if (bundleA != null) {
                bundle5.putAll(bundleA);
            } else {
                Notification notification = this.a.getNotification();
                if (notification == null || (bundle2 = notification.extras) == null || (charSequence2 = bundle2.getCharSequence("android.title")) == null || (string = charSequence2.toString()) == null) {
                    string = "";
                }
                bundle5.putString("title", string);
                Notification notification2 = this.a.getNotification();
                if (notification2 == null || (bundle = notification2.extras) == null || (charSequence = bundle.getCharSequence("android.text")) == null || (string2 = charSequence.toString()) == null) {
                    string2 = "";
                }
                bundle5.putString("des", string2);
            }
            bundle5.putBoolean("isCallStyle", Intrinsics.areEqual(this.a.getNotification().extras.getString("android.template"), Notification.CallStyle.class.getName()));
            bundle5.putBoolean("isSupportAod", z());
            Notification notification3 = this.a.getNotification();
            if (notification3 == null || (bundle3 = notification3.extras) == null || (icon = (Icon) bundle3.getParcelable("oplus_small_icon", Icon.class)) == null) {
                Notification notification4 = this.a.getNotification();
                if (notification4 != null) {
                    smallIcon = notification4.getSmallIcon();
                }
            } else {
                smallIcon = icon;
            }
            bundle5.putParcelable("smallIcon", smallIcon);
            this.e = bundle5;
            return bundle5;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final long u() {
        return this.g;
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final Boolean v() {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final synchronized void x() {
        boolean z = false;
        Object[] objArr = 0;
        int i = 1;
        synchronized (this) {
            try {
                this.h = true;
                if (!this.i) {
                    ArrayList arrayList = this.j;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        e eVar = (e) obj;
                        eVar.getClass();
                        n.a(new h(z, eVar, i));
                    }
                    if (!this.j.isEmpty()) {
                        d dVar = this.l.b;
                        if (w(dVar).length() != 0) {
                            Object obj2 = com.oplus.systemui.livealert.notification.common.a.c;
                            com.heytap.log.core.bean.b.n().a().post(new c(dVar, objArr == true ? 1 : 0));
                        }
                        this.j.clear();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean y() {
        Object obj = this.o.get("overrideTransition");
        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final boolean z() {
        String string = this.a.getNotification().extras.getString("android.template");
        if (TextUtils.isEmpty(string) && this.a.getNotification().contentView == null) {
            return true;
        }
        return (Build.VERSION.SDK_INT >= 36 && Intrinsics.areEqual(string, a.k().getName())) || Intrinsics.areEqual(string, Notification.BigTextStyle.class.getName()) || Intrinsics.areEqual(string, Notification.MetricStyle.class.getName());
    }
}
