package com.oplus.systemui.plugins.shared.data.protocol;

import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class r {
    public static final InterfaceC0206ge d = kotlin.a.b(new com.oplus.systemui.plugins.seedling.notification.rule.c(12));
    public final String a;
    public final boolean b;
    public final List c;

    public r(String str, List list, boolean z) {
        this.a = str;
        this.b = z;
        this.c = list;
    }

    public final boolean a(Object data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            if (((Class) it.next()).isInstance(data)) {
                return true;
            }
        }
        return false;
    }
}
