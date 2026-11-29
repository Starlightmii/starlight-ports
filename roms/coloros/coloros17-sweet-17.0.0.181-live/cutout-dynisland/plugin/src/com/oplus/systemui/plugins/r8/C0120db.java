package com.oplus.systemui.plugins.r8;

import java.util.ArrayList;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.db, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0120db {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C0120db(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public final void a(Object obj) {
        switch (this.a) {
            case 0:
                C0147eb c0147eb = (C0147eb) obj;
                if (c0147eb == null) {
                    c0147eb = new C0147eb(-3);
                }
                ((C0667x1) this.b).x(c0147eb);
                return;
            default:
                C0147eb c0147eb2 = (C0147eb) obj;
                synchronized (AbstractC0175fb.c) {
                    try {
                        Xl xl = AbstractC0175fb.d;
                        ArrayList arrayList = (ArrayList) xl.get((String) this.b);
                        if (arrayList == null) {
                            return;
                        }
                        xl.remove((String) this.b);
                        for (int i = 0; i < arrayList.size(); i++) {
                            ((C0120db) arrayList.get(i)).a(c0147eb2);
                        }
                        return;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
        }
    }
}
