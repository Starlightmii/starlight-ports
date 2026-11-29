package com.oplus.systemui.plugins.r8;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.j6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0281j6 {
    public static final C0254i6 b = new C0254i6();
    public final Object a;

    public /* synthetic */ C0281j6(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0281j6) {
            return Intrinsics.areEqual(this.a, ((C0281j6) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        Object obj = this.a;
        if (obj instanceof C0226h6) {
            return ((C0226h6) obj).toString();
        }
        return "Value(" + obj + ')';
    }
}
