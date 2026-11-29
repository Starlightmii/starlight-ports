package com.oplus.systemui.plugins.seedling.engine.statemachineengine;

import com.oplus.systemui.plugins.seedling.engine.taskengine.SequenceTask$InterruptStrategy;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class m {
    public final StateMachine$ChangeStateStrategy a;
    public final SequenceTask$InterruptStrategy b;
    public final int c;
    public final boolean d;

    public m() {
        StateMachine$ChangeStateStrategy changeStateStrategy = StateMachine$ChangeStateStrategy.c;
        SequenceTask$InterruptStrategy interruptStrategy = SequenceTask$InterruptStrategy.d;
        Intrinsics.checkNotNullParameter(changeStateStrategy, "changeStateStrategy");
        Intrinsics.checkNotNullParameter(interruptStrategy, "interruptStrategy");
        this.a = changeStateStrategy;
        this.b = interruptStrategy;
        this.c = 10;
        this.d = true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.a == mVar.a && this.b == mVar.b && this.c == mVar.c && this.d == mVar.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + com.heytap.log.a.d(com.heytap.log.a.c(this.c, (this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31), 31, false);
    }

    public final String toString() {
        return "Config(changeStateStrategy=" + this.a + ", interruptStrategy=" + this.b + ", stackCapacity=" + this.c + ", supportForceTransfer=false, throwException=" + this.d + ")";
    }
}
