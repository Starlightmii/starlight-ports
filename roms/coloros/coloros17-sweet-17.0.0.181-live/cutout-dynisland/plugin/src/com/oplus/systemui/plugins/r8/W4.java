package com.oplus.systemui.plugins.r8;

import android.graphics.Path;
import com.oplus.graphics.OplusPathAdapter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class W4 {
    public final int a;
    public final OplusPathAdapter b;

    public W4(Path path) {
        Intrinsics.checkNotNullParameter(path, "path");
        int iO = Hc.o();
        this.a = iO;
        if (iO == 1) {
            this.b = new OplusPathAdapter(path, iO);
        }
    }
}
