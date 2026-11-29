package com.oplus.systemui.plugins.r8;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.sl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0547sl extends AbstractC0575tl {
    public static InterfaceC0464pl L(Iterator it) {
        Intrinsics.checkNotNullParameter(it, "<this>");
        E2 e2 = new E2(3, it);
        Intrinsics.checkNotNullParameter(e2, "<this>");
        return new C0450p7(e2);
    }

    public static Fa M(InterfaceC0464pl interfaceC0464pl, Function1 transform) {
        Intrinsics.checkNotNullParameter(interfaceC0464pl, "<this>");
        Intrinsics.checkNotNullParameter(transform, "transform");
        return new Fa(interfaceC0464pl, transform);
    }

    public static List N(InterfaceC0464pl interfaceC0464pl) {
        Intrinsics.checkNotNullParameter(interfaceC0464pl, "<this>");
        Iterator it = interfaceC0464pl.iterator();
        if (!it.hasNext()) {
            return EmptyList.b;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return AbstractC0324kl.B(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }
}
