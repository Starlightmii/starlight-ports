package com.oplus.systemui.plugins.livealert.lib;

import android.view.View;
import java.io.PrintWriter;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public interface h {
    Object b(String str);

    default void c(PrintWriter pw) {
        Intrinsics.checkNotNullParameter(pw, "pw");
    }

    ViewSize d();

    View f(boolean z);

    void g(k kVar);

    void m(i iVar);

    Boolean performClick(Map map);
}
