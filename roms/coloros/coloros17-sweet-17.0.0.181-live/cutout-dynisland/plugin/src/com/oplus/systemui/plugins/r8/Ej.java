package com.oplus.systemui.plugins.r8;

import android.app.Activity;
import androidx.lifecycle.Lifecycle$Event;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Ej {
    /* JADX WARN: Multi-variable type inference failed */
    public static void a(Activity activity, Lifecycle$Event event) {
        C0512re c0512reA;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(event, "event");
        if (!(activity instanceof InterfaceC0457pe) || (c0512reA = ((InterfaceC0457pe) activity).a()) == null) {
            return;
        }
        c0512reA.d(event);
    }
}
