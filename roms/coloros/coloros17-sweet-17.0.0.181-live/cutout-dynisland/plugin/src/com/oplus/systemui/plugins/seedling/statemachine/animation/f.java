package com.oplus.systemui.plugins.seedling.statemachine.animation;

import com.oplus.systemui.plugins.seedling.engine.statemachineengine.q;
import java.util.Set;
import java.util.function.Function;
import kotlin.collections.EmptySet;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class f {
    public final q a;
    public String b = "";
    public String c = "";
    public String d = "";
    public Function e = new com.oplus.systemui.plugins.seedling.statemachine.d(6);
    public Set f = EmptySet.b;
    public String g = "";

    public f(q qVar) {
        this.a = qVar;
    }

    public final void a() {
        q qVar = this.a;
        if (qVar != null) {
            qVar.e(new e(this, this.b, this.c, this.d, this.g));
        }
    }

    public final void b(Set triggers) {
        Intrinsics.checkNotNullParameter(triggers, "triggers");
        this.f = triggers;
    }
}
