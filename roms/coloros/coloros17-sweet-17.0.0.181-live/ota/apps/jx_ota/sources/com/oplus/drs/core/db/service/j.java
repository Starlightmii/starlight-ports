package com.oplus.drs.core.db.service;

import android.text.TextUtils;
import android.util.LruCache;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import java.util.HashSet;
import java.util.Iterator;
import java.util.TreeSet;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class j {
    public static final HashSet c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w9.a f7428a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LruCache f7429b = new LruCache(10);

    static {
        HashSet hashSet = new HashSet(10);
        c = hashSet;
        hashSet.add("access");
        hashSet.add(ClientDataEntity.COL_APP_ID);
        hashSet.add("app_version");
        hashSet.add("app_version_code");
        hashSet.add("client_id");
        hashSet.add("user_id");
        hashSet.add("custom_client_id");
        hashSet.add("event_access");
        hashSet.add("custom_head");
        hashSet.add("usertoken");
    }

    public j(w9.a aVar) {
        this.f7428a = aVar;
    }

    public static void a(StringBuilder sb2, JSONObject jSONObject) {
        if (jSONObject == null) {
            sb2.append("null");
            return;
        }
        TreeSet<String> treeSet = new TreeSet();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            treeSet.add(itKeys.next());
        }
        sb2.append('{');
        boolean z10 = true;
        for (String str : treeSet) {
            if (!z10) {
                sb2.append(',');
            }
            sb2.append(JSONObject.quote(str));
            sb2.append(':');
            b(sb2, jSONObject.opt(str));
            z10 = false;
        }
        sb2.append('}');
    }

    public static void b(StringBuilder sb2, Object obj) {
        if (obj == null || obj == JSONObject.NULL) {
            sb2.append("null");
            return;
        }
        if (obj instanceof JSONObject) {
            a(sb2, (JSONObject) obj);
            return;
        }
        if (!(obj instanceof JSONArray)) {
            if (obj instanceof String) {
                sb2.append(JSONObject.quote((String) obj));
                return;
            } else if ((obj instanceof Number) || (obj instanceof Boolean)) {
                sb2.append(String.valueOf(obj));
                return;
            } else {
                sb2.append(JSONObject.quote(String.valueOf(obj)));
                return;
            }
        }
        JSONArray jSONArray = (JSONArray) obj;
        if (jSONArray == null) {
            sb2.append("null");
            return;
        }
        sb2.append('[');
        for (int i9 = 0; i9 < jSONArray.length(); i9++) {
            if (i9 > 0) {
                sb2.append(',');
            }
            b(sb2, jSONArray.opt(i9));
        }
        sb2.append(']');
    }

    public final void c(h9.c cVar) {
        Long l4;
        Object obj;
        if (this.f7428a == null || TextUtils.isEmpty(cVar.d)) {
            if (this.f7428a != null || TextUtils.isEmpty(cVar.d)) {
                return;
            }
            cVar.f9578e = cVar.d;
            return;
        }
        String string = cVar.d;
        if (!TextUtils.isEmpty(string)) {
            try {
                JSONObject jSONObject = new JSONObject(string);
                Iterator it = c.iterator();
                while (it.hasNext()) {
                    jSONObject.remove((String) it.next());
                }
                StringBuilder sb2 = new StringBuilder(256);
                a(sb2, jSONObject);
                string = sb2.toString();
            } catch (Exception unused) {
            }
        }
        synchronized (this.f7429b) {
            l4 = (Long) this.f7429b.get(string);
        }
        String str = null;
        if (l4 == null) {
            try {
                obj = r8.e.i(new a(4, this, string)).get();
            } catch (Exception unused2) {
                obj = null;
            }
            l4 = (Long) obj;
            if (l4 != null && l4.longValue() > 0) {
                synchronized (this.f7429b) {
                    this.f7429b.put(string, l4);
                }
            }
        }
        if (l4 == null || l4.longValue() <= 0) {
            cVar.f9578e = cVar.d;
            return;
        }
        cVar.c = l4.longValue();
        String str2 = cVar.d;
        if (!TextUtils.isEmpty(str2)) {
            try {
                JSONObject jSONObject2 = new JSONObject(str2);
                JSONObject jSONObject3 = new JSONObject();
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (c.contains(next)) {
                        jSONObject3.put(next, jSONObject2.get(next));
                    }
                }
                String string2 = jSONObject3.toString();
                if (string2.length() > 2) {
                    str = string2;
                }
            } catch (Exception unused3) {
            }
        }
        cVar.f9578e = str;
    }
}
