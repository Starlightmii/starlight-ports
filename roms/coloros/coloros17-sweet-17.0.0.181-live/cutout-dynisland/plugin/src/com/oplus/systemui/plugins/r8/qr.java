package com.oplus.systemui.plugins.r8;

import android.content.Context;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class qr extends AbstractC0249i1 {
    public static qr c;

    public static qr q() {
        if (c == null) {
            synchronized (qr.class) {
                try {
                    if (c == null) {
                        c = new qr();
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
        if (((String) this.b).equals("OP_APP")) {
            tr.a.b(context, arrayList, z);
        } else {
            wr.a.b(context, arrayList, z);
        }
    }
}
