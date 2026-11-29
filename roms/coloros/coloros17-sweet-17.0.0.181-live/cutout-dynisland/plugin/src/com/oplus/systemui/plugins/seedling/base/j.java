package com.oplus.systemui.plugins.seedling.base;

import android.graphics.RectF;
import android.view.WindowInsets;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class j {
    public final /* synthetic */ k a;

    public j(k kVar) {
        this.a = kVar;
    }

    public final void a(RectF rect) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        k kVar = this.a;
        if (Intrinsics.areEqual(kVar.j, rect)) {
            return;
        }
        kVar.j = rect;
        WindowInsets rootWindowInsets = kVar.a.getRootWindowInsets();
        kVar.i = rootWindowInsets != null ? rootWindowInsets.getDisplayCutout() : null;
        kVar.a();
    }
}
