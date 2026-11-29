package com.oplus.systemui.plugins.r8;

import java.util.HashMap;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.wi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0656wi {
    public static final C0248i0 a;

    static {
        C0248i0 c0248i0 = new C0248i0();
        c0248i0.c = new HashMap();
        a = c0248i0;
    }

    public static void a(String str, String str2, String str3, long j) {
        StringBuilder sbM = AbstractC0517rj.m("event.start", str2, "_", str3, "_");
        sbM.append(str);
        ((HashMap) a.c).put(sbM.toString(), String.valueOf(j));
    }

    public static void b(String str, String str2, String str3, String str4) {
        StringBuilder sbM = AbstractC0517rj.m("kv.start", str2, "_", str4, "_");
        sbM.append(str);
        a.i(sbM.toString(), str3);
    }
}
