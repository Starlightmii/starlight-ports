package com.oplus.systemui.plugins.r8;

import android.content.Context;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class kr extends AbstractC0249i1 {
    public static kr c;

    public static kr q() {
        if (c == null) {
            synchronized (kr.class) {
                try {
                    if (c == null) {
                        c = new kr();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return c;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0249i1
    public final void m(Context context, ArrayList arrayList, boolean z) {
        r(arrayList, "OUID", "");
        r(arrayList, "OUID_STATUS", "FALSE");
        or.a.b(context, arrayList, z);
    }

    public final void r(ArrayList arrayList, String str, String str2) {
        if (arrayList.contains(str)) {
            ((ConcurrentHashMap) this.a).put(str, new vr(str2, jr.f(str) + System.currentTimeMillis()));
            arrayList.remove(str);
        }
    }
}
