package com.oplus.systemui.plugins.r8;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0163f {
    public final Wh a;
    public final InterfaceC0622vc b;
    public Object c;

    public AbstractC0163f(Wh param, InterfaceC0622vc update) {
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(update, "update");
        this.a = param;
        this.b = update;
        this.c = param.b;
    }

    public abstract Object a();

    public final void b(Object obj) {
        if (Intrinsics.areEqual(this.c, obj)) {
            return;
        }
        this.c = obj;
        String str = this.a.a;
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Any");
        this.b.f(obj, str);
    }
}
