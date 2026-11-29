package com.oplus.systemui.plugins.r8;

import com.oplus.drs.core.model.TrackType;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.jh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0292jh {
    public String A;
    public String B;
    public String C;
    public String D;
    public final String a;
    public final String b;
    public final HashMap c;
    public final String d;
    public final TrackType e;
    public final int f;
    public long g = System.currentTimeMillis();
    public int h = 2;
    public String i = "";
    public String j = UUID.randomUUID().toString();
    public HashMap k = new HashMap();
    public String l;
    public String m;
    public JSONObject n;
    public String o;
    public String p;
    public String q;
    public int r;
    public String s;
    public String t;
    public String u;
    public String v;
    public int w;
    public String x;
    public String y;
    public String z;

    public C0292jh(String str, String str2, Map map, String str3, TrackType trackType, int i) {
        this.a = str;
        this.b = str2;
        this.c = new HashMap(map);
        this.d = str3;
        this.e = trackType;
        this.f = i;
    }
}
