package com.oplus.systemui.livealert.template.origin;

import android.app.Notification;
import android.os.Bundle;
import android.os.SystemClock;
import android.service.notification.StatusBarNotification;
import com.oplus.seedling.sdk.statistics.StatisticsTrackUtil;
import com.oplus.systemui.plugins.baseservice.common.d;
import com.oplus.systemui.plugins.common.util.c;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.livealert.lib.EntryType;
import com.oplus.systemui.plugins.livealert.lib.LiveAlertType;
import com.oplus.systemui.plugins.livealert.lib.SourceType;
import com.oplus.systemui.plugins.livealert.lib.ViewSize;
import com.oplus.systemui.plugins.livealert.lib.j;
import com.oplus.systemui.plugins.livealert.lib.m;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class b implements m {
    public StatusBarNotification a;
    public final EntryType b;
    public JSONObject c;
    public final JSONObject d;
    public Bundle e;
    public long f;
    public long g;
    public boolean h;
    public boolean i;
    public final ArrayList j;
    public final d k;
    public final String l;
    public final String m;
    public Map n;

    public b(StatusBarNotification sbn, EntryType entranceType) {
        JSONObject jSONObject;
        String strConcat;
        Bundle bundle;
        String string;
        Bundle bundle2;
        String string2;
        Intrinsics.checkNotNullParameter(sbn, "sbn");
        Intrinsics.checkNotNullParameter(entranceType, "entranceType");
        this.a = sbn;
        this.b = entranceType;
        Notification notification = sbn.getNotification();
        JSONObject jSONObject2 = null;
        if (notification == null || (bundle2 = notification.extras) == null || (string2 = bundle2.getString("oplusLiveAlertOptions")) == null) {
            jSONObject = null;
        } else {
            try {
                jSONObject = new JSONObject(string2);
            } catch (JSONException unused) {
                jSONObject = null;
            }
        }
        this.c = jSONObject;
        Notification notification2 = this.a.getNotification();
        if (notification2 != null && (bundle = notification2.extras) != null && (string = bundle.getString("oplusLiveAlertAppConfig")) != null) {
            try {
                jSONObject2 = new JSONObject(string);
            } catch (JSONException unused2) {
            }
        }
        this.d = jSONObject2;
        this.f = SystemClock.uptimeMillis();
        this.g = this.a.getPostTime();
        this.j = new ArrayList();
        this.k = new d(6, this);
        String packageName = this.a.getPackageName();
        String tag = this.a.getTag();
        this.l = com.heytap.log.a.C("laid_", packageName, (tag == null || (strConcat = "_".concat(tag)) == null) ? "" : strConcat);
        String key = this.a.getKey();
        Intrinsics.checkNotNullExpressionValue(key, "getKey(...)");
        this.m = key;
    }

    public static final String w(b bVar) {
        Map map = bVar.n;
        Object obj = map != null ? map.get("receiverUri") : null;
        String str = obj instanceof String ? (String) obj : null;
        return str == null ? "" : str;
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
        JSONObject jSONObject = this.c;
        if (jSONObject != null) {
            return jSONObject.optInt("remindType", 0);
        }
        return 0;
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final String e() {
        String strOptString;
        JSONObject jSONObject = this.c;
        return (jSONObject == null || (strOptString = jSONObject.optString("dataSourcePkgName")) == null) ? this.a.getPackageName() : strOptString;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b) {
            return Intrinsics.areEqual(this.m, ((b) obj).m);
        }
        o.d("Origin", "DefaultLiveAlertDataModel", "not default data " + (obj != null ? obj.getClass() : null), null, 8);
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
        return this.m;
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
        JSONObject jSONObject = this.c;
        if (jSONObject != null) {
            return jSONObject.optBoolean("isMilestone", true);
        }
        return true;
    }

    public final int hashCode() {
        return this.m.hashCode();
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final LiveAlertType i() {
        return LiveAlertType.c;
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final synchronized List j() {
        return EmptyList.b;
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final EntryType k() {
        return this.b;
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final j l() {
        return this.k;
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final synchronized boolean m() {
        int size;
        ArrayList arrayList;
        size = this.j.size();
        arrayList = new ArrayList();
        if (this.a.getNotification().getSmallIcon() != null) {
            int iOrdinal = this.b.ordinal();
            if (iOrdinal == 0) {
                arrayList.add(ViewSize.c);
                arrayList.add(ViewSize.e);
            } else if (iOrdinal == 1) {
                arrayList.add(ViewSize.c);
                arrayList.add(ViewSize.e);
                arrayList.add(ViewSize.f);
            } else {
                if (iOrdinal != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                arrayList.add(ViewSize.d);
            }
        }
        return size >= arrayList.size();
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final Map n() {
        return this.n;
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final String o() {
        String strOptString;
        JSONObject jSONObject = this.d;
        return (jSONObject == null || (strOptString = jSONObject.optString("dataSourcePkgName")) == null) ? this.a.getPackageName() : strOptString;
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final boolean p() {
        return false;
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final String q() {
        return this.l;
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final boolean r() {
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObject = this.c;
        if (jSONObject == null || (jSONArrayOptJSONArray = jSONObject.optJSONArray("showHostMap")) == null) {
            return true;
        }
        Integer numValueOf = Integer.valueOf(this.b.a());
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
        JSONObject jSONObject = this.c;
        if (jSONObject != null && (jSONArrayOptJSONArray = jSONObject.optJSONArray("lockScreenShowHostMap")) != null) {
            Integer numValueOf = Integer.valueOf(this.b.a());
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
        try {
            Bundle bundle3 = this.e;
            if (bundle3 != null) {
                return bundle3;
            }
            Bundle bundle4 = new Bundle();
            bundle4.putString("serviceTitleName", "");
            bundle4.putInt("switchType", 0);
            bundle4.putInt("supportEntrance", 64);
            bundle4.putString("brandCode", "");
            bundle4.putString(StatisticsTrackUtil.KEY_SERVICE_INSTANCE_ID, "");
            bundle4.putLong("intentId", 0L);
            bundle4.putString("policy", "");
            Notification notification = this.a.getNotification();
            bundle4.putParcelable("icon", notification != null ? notification.getLargeIcon() : null);
            Notification notification2 = this.a.getNotification();
            if (notification2 == null || (bundle2 = notification2.extras) == null || (charSequence2 = bundle2.getCharSequence("android.title")) == null || (string = charSequence2.toString()) == null) {
                string = "";
            }
            bundle4.putString("title", string);
            Notification notification3 = this.a.getNotification();
            if (notification3 == null || (bundle = notification3.extras) == null || (charSequence = bundle.getCharSequence("android.text")) == null || (string2 = charSequence.toString()) == null) {
                string2 = "";
            }
            bundle4.putString("des", string2);
            bundle4.putBoolean("isCallStyle", Intrinsics.areEqual(this.a.getNotification().extras.getString("android.template"), Notification.CallStyle.class.getName()));
            this.e = bundle4;
            return bundle4;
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

    public final synchronized void x() {
        JSONObject jSONObject;
        JSONObject jSONObjectOptJSONObject;
        Bundle bundle;
        String string;
        this.f = SystemClock.uptimeMillis();
        Notification notification = this.a.getNotification();
        if (notification == null || (bundle = notification.extras) == null || (string = bundle.getString("oplusLiveAlertOptions")) == null) {
            jSONObject = null;
        } else {
            try {
                jSONObject = new JSONObject(string);
            } catch (JSONException unused) {
                jSONObject = null;
            }
        }
        this.c = jSONObject;
        this.n = (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("extensibleActionMap")) == null) ? null : c.d(jSONObjectOptJSONObject);
        if (h()) {
            this.g = SystemClock.uptimeMillis();
        }
        Iterator it = this.j.iterator();
        if (it.hasNext()) {
            com.heytap.log.a.s(it.next());
            throw null;
        }
        this.e = null;
    }
}
