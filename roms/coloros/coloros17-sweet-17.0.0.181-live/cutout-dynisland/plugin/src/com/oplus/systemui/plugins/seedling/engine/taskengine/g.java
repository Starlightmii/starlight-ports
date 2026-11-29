package com.oplus.systemui.plugins.seedling.engine.taskengine;

import com.oplus.systemui.plugins.seedling.engine.statemachineengine.C0822a;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0829c;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0832f;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class g extends a {
    public final /* synthetic */ int m = 2;
    public final Object n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(String name, BiConsumer func) {
        super(name);
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(func, "func");
        this.n = func;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x004a  */
    @Override // com.oplus.systemui.plugins.seedling.engine.taskengine.a
    public final void p(Object obj) throws Throwable {
        Object objA;
        Object objA2;
        boolean z;
        switch (this.m) {
            case 0:
                try {
                    ((BiConsumer) this.n).accept(obj, new f(this, obj));
                    objA = Unit.a;
                } catch (Throwable th) {
                    objA = kotlin.b.a(th);
                }
                Throwable thA = Result.a(objA);
                if (thA != null) {
                    o(obj, thA);
                }
                break;
            case 1:
                try {
                    ((Consumer) this.n).accept(obj);
                    objA2 = Unit.a;
                } catch (Throwable th2) {
                    objA2 = kotlin.b.a(th2);
                }
                Throwable thA2 = Result.a(objA2);
                if (thA2 != null) {
                    o(obj, thA2);
                }
                j();
                break;
            default:
                com.oplus.systemui.plugins.seedling.engine.statemachineengine.r arg = (com.oplus.systemui.plugins.seedling.engine.statemachineengine.r) obj;
                Intrinsics.checkNotNullParameter(arg, "arg");
                C0822a c0822a = arg.b;
                StringBuilder sb = new StringBuilder("update context of scene ");
                String str = (String) this.n;
                sb.append(str);
                sb.append(", event ");
                sb.append(c0822a.d);
                com.oplus.systemui.plugins.common.util.o.d("StateMachine", "Action", sb.toString(), null, 8);
                com.oplus.systemui.plugins.seedling.statemachine.event.b bVar = arg.a;
                if (Intrinsics.areEqual(str, "CAPSULE_TO_CARD")) {
                    C0822a c0822a2 = arg.b;
                    if ((c0822a2 instanceof C0829c) || (c0822a2 instanceof C0832f)) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                }
                bVar.h = z;
                j();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(String name, Consumer func) {
        super(name);
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(func, "func");
        this.n = func;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(String sceneName) {
        super("ContextUpdate");
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        this.n = sceneName;
    }
}
