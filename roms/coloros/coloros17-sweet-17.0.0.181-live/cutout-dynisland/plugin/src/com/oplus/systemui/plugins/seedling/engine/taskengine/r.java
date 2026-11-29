package com.oplus.systemui.plugins.seedling.engine.taskengine;

import java.util.ArrayList;
import java.util.function.Consumer;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class r extends k {
    public final ArrayList o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(String name) {
        super(name, true);
        Intrinsics.checkNotNullParameter(name, "name");
        this.o = new ArrayList();
    }

    public final r t(h action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.o.add(action);
        if (action instanceof c) {
            ((c) action).h = this;
        }
        return this;
    }

    public final void u(String name, Consumer action) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(action, "action");
        t(new g(name, action));
    }
}
