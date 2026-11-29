package com.heytap.log.collect.auto;

import com.heytap.log.log.h;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static com.oplus.systemui.plugins.baseservice.common.d c;
    public static h d;
    public int a;
    public boolean b;

    public static void a(b bVar, boolean z, boolean z2) {
        if (c == null) {
            return;
        }
        if (!z) {
            int i = bVar.a - 1;
            bVar.a = i;
            if (i == 0 || z2) {
                com.heytap.log.collect.c cVar = new com.heytap.log.collect.c("session", "session end", (byte) 4, null, null);
                h hVar = d;
                if (hVar != null) {
                    hVar.i(cVar);
                    return;
                } else {
                    c.B(cVar, 104);
                    return;
                }
            }
            return;
        }
        int i2 = bVar.a;
        bVar.a = i2 + 1;
        if (i2 != 0 || z2) {
            return;
        }
        com.heytap.log.collect.c cVar2 = new com.heytap.log.collect.c("session", "session start", (byte) 4, null, null);
        h hVar2 = d;
        if (hVar2 != null) {
            hVar2.i(cVar2);
        } else {
            c.B(cVar2, 104);
        }
        try {
            com.heytap.log.collect.c cVar3 = new com.heytap.log.collect.c("Network_Info", com.heytap.log.util.c.h(), (byte) 4, null, null);
            h hVar3 = d;
            if (hVar3 != null) {
                hVar3.i(cVar3);
            } else {
                c.B(cVar3, 103);
            }
        } catch (Exception unused) {
        }
    }
}
