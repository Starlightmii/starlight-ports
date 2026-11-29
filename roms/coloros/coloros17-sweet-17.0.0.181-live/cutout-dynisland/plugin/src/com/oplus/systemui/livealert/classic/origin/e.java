package com.oplus.systemui.livealert.classic.origin;

import android.app.Notification;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.service.notification.StatusBarNotification;
import com.oplus.seedling.sdk.statistics.StatisticsTrackUtil;
import com.oplus.systemui.plugins.livealert.lib.EntryType;
import com.oplus.systemui.plugins.livealert.lib.LiveAlertType;
import com.oplus.systemui.plugins.livealert.lib.SourceType;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.r8.L6;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class e implements com.oplus.systemui.plugins.livealert.lib.m {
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
    public final float o;
    public Map p;
    public boolean q;
    public final InterfaceC0206ge r;

    public e(StatusBarNotification sbn, com.oplus.systemui.plugins.shared.api.d dVar, EntryType entranceType) {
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
        this.m = "default_" + this.a.getPackageName() + "_" + this.a.getId();
        String key = this.a.getKey();
        Intrinsics.checkNotNullExpressionValue(key, "getKey(...)");
        this.n = key;
        this.o = 101.0f;
        this.p = kotlin.collections.a.E();
        this.r = kotlin.a.b(new a(0, this));
    }

    public static final String w(e eVar) {
        Object obj = eVar.p.get("receiverUri");
        String str = obj instanceof String ? (String) obj : null;
        return str == null ? "" : str;
    }

    public final synchronized void A() {
        com.oplus.systemui.plugins.shared.api.d dVar;
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            o oVar = (o) obj;
            if (!oVar.h && (dVar = oVar.b.b) != null) {
                oVar.c.o(dVar);
            }
        }
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final boolean a() {
        return true;
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final long b() {
        return this.a.getPostTime();
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final float c() {
        return this.o;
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
        if (obj instanceof e) {
            return Intrinsics.areEqual(this.n, ((e) obj).n);
        }
        com.oplus.systemui.plugins.common.util.o.d("Origin", "DefaultLiveAlertDataModel", "not default data " + (obj != null ? obj.getClass() : null), null, 8);
        return false;
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final long f() {
        return this.f;
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final int g() {
        return 1;
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final String getKey() {
        return this.n;
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final SourceType getSourceType() {
        return SourceType.SOURCE_COMMON;
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final int getUserId() {
        if (!((Boolean) this.r.getValue()).booleanValue()) {
            return this.a.getUserId();
        }
        JSONObject jSONObject = this.d;
        int userId = this.a.getUserId();
        return jSONObject != null ? jSONObject.optInt("userId", userId) : userId;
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
    public final com.oplus.systemui.plugins.livealert.lib.j l() {
        return this.l;
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final synchronized boolean m() {
        return this.j.size() >= ((ArrayList) new b(this).b()).size();
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final Map n() {
        return this.p;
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
        if (jSONObject == null || (jSONArrayOptJSONArray = jSONObject.optJSONArray("showHostMap")) == null) {
            return true;
        }
        Integer numValueOf = Integer.valueOf(this.c.a());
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

    /* JADX WARN: Code duplicated, block: B:23:0x0048  */
    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final synchronized Bundle t() {
        ComponentName componentNameResolveActivity;
        String string;
        String string2;
        Bundle bundle;
        CharSequence charSequence;
        Bundle bundle2;
        CharSequence charSequence2;
        Bundle bundle3;
        try {
            Bundle bundle4 = this.e;
            if (bundle4 != null) {
                return bundle4;
            }
            Notification notification = this.a.getNotification();
            Bundle bundle5 = null;
            Bundle bundle6 = (notification == null || (bundle3 = notification.extras) == null) ? null : (Bundle) bundle3.getParcelable("oplus.pinTaskInfo", Bundle.class);
            Intent intent = bundle6 != null ? (Intent) bundle6.getParcelable("baseIntent", Intent.class) : null;
            com.oplus.systemui.plugins.livealert.lib.l lVar = com.oplus.systemui.livealert.classic.common.c.b.i().a;
            if (lVar != null) {
                Context context = lVar.a;
                if (intent != null) {
                    componentNameResolveActivity = intent.resolveActivity(context.getPackageManager());
                } else {
                    componentNameResolveActivity = null;
                }
            } else {
                componentNameResolveActivity = null;
            }
            Bundle bundle7 = new Bundle();
            bundle7.putString("serviceTitleName", "");
            bundle7.putInt("switchType", 0);
            bundle7.putString("brandCode", "");
            bundle7.putString(StatisticsTrackUtil.KEY_SERVICE_INSTANCE_ID, "");
            bundle7.putLong("intentId", 0L);
            bundle7.putString("policy", "");
            Notification notification2 = this.a.getNotification();
            bundle7.putParcelable("icon", notification2 != null ? notification2.getLargeIcon() : null);
            Notification notification3 = this.a.getNotification();
            if (notification3 == null || (bundle2 = notification3.extras) == null || (charSequence2 = bundle2.getCharSequence("android.title")) == null || (string = charSequence2.toString()) == null) {
                string = "";
            }
            bundle7.putString("title", string);
            Notification notification4 = this.a.getNotification();
            if (notification4 == null || (bundle = notification4.extras) == null || (charSequence = bundle.getCharSequence("android.text")) == null || (string2 = charSequence.toString()) == null) {
                string2 = "";
            }
            bundle7.putString("des", string2);
            bundle7.putInt("taskId", bundle6 != null ? bundle6.getInt("taskId") : -1);
            com.oplus.systemui.plugins.shared.api.d dVar = this.b;
            if (dVar == null) {
                dVar = null;
            }
            if (dVar != null) {
                Object obj = dVar.a.b.get("oplus.capsuleBubbleDuration");
                Long l = obj instanceof Long ? (Long) obj : null;
                if (l != null) {
                    bundle5 = new Bundle();
                    bundle5.putLong("bubbleDuration", l.longValue() * 1000);
                }
            }
            if (bundle5 != null) {
                bundle7.putAll(bundle5);
            }
            bundle7.putString("componentName", String.valueOf(componentNameResolveActivity));
            this.e = bundle7;
            return bundle7;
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
        Object[] objArr2 = 0;
        synchronized (this) {
            try {
                this.h = true;
                if (!this.i) {
                    ArrayList arrayList = this.j;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        o oVar = (o) obj;
                        oVar.getClass();
                        com.oplus.systemui.plugins.common.util.n.a(new h(z, (Object) oVar, (int) (objArr2 == true ? 1 : 0)));
                    }
                    if (!this.j.isEmpty()) {
                        e eVar = this.l.b;
                        if (w(eVar).length() != 0) {
                            Object obj2 = com.oplus.systemui.livealert.classic.common.b.c;
                            com.heytap.log.strategy.f.w().a().post(new c(eVar, objArr == true ? 1 : 0));
                        }
                    }
                    this.j.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean y() {
        Object obj = this.p.get("overrideTransition");
        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final synchronized void z() {
        Map mapE;
        JSONObject jSONObjectOptJSONObject;
        try {
            boolean z = com.oplus.systemui.plugins.common.util.c.a;
            JSONObject jSONObjectC = com.oplus.systemui.plugins.common.util.c.c(this.a, ((Boolean) this.r.getValue()).booleanValue());
            this.d = jSONObjectC;
            if (jSONObjectC == null || (jSONObjectOptJSONObject = jSONObjectC.optJSONObject("extensibleActionMap")) == null || (mapE = com.oplus.systemui.plugins.common.util.c.d(jSONObjectOptJSONObject)) == null) {
                mapE = kotlin.collections.a.E();
            }
            Intrinsics.checkNotNullParameter(mapE, "<set-?>");
            this.p = mapE;
            this.q = true;
            this.f = SystemClock.uptimeMillis();
            if (h()) {
                this.g = SystemClock.uptimeMillis();
            }
            this.e = null;
        } catch (Throwable th) {
            throw th;
        }
    }
}
