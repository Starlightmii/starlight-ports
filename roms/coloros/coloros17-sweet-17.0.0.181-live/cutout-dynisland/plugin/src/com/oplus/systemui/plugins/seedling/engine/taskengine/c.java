package com.oplus.systemui.plugins.seedling.engine.taskengine;

import com.oplus.systemui.plugins.r8.T3;
import com.oplus.systemui.plugins.seedling.animatorscenes.C0781q;
import com.oplus.systemui.plugins.seedling.engine.utils.ListenerContainer$RepeatStrategy;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes.dex */
public abstract class c extends com.oplus.systemui.plugins.seedling.engine.utils.c implements h {
    public T3 d;
    public final com.oplus.systemui.plugins.seedling.engine.utils.d e;
    public d f;
    public final AtomicReference g;
    public r h;
    public final String i;

    public c(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        ListenerContainer$RepeatStrategy listenerContainer$RepeatStrategy = ListenerContainer$RepeatStrategy.b;
        this.e = new com.oplus.systemui.plugins.seedling.engine.utils.d();
        this.g = new AtomicReference(ActionStatus.b);
        if (name.length() != 0) {
            this.i = name;
            return;
        }
        this.i = "Action-" + this.b;
    }

    public final boolean h(e listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        return this.e.a(listener);
    }

    public final boolean i(ActionStatus target, List source) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(source, "source");
        Ref.IntRef intRef = new Ref.IntRef();
        synchronized (this.g) {
            while (intRef.element < source.size()) {
                try {
                    if (this.g.compareAndSet(source.get(intRef.element), target)) {
                        com.heytap.log.core.bean.b.g("ActionBase", new com.oplus.systemui.plugins.common.track.d(this, source, intRef, target));
                        break;
                    }
                    intRef.element++;
                } catch (Throwable th) {
                    throw th;
                }
            }
            Unit unit = Unit.a;
        }
        if (intRef.element >= source.size()) {
            com.heytap.log.core.bean.b.g("ActionBase", new C0781q(this, source, target, 3));
            return false;
        }
        ActionStatus actionStatus = (ActionStatus) source.get(intRef.element);
        d dVar = this.f;
        if (dVar != null) {
            dVar.g(target);
        }
        this.e.c(new com.oplus.systemui.plugins.seedling.engine.statemachineengine.l(this, actionStatus, target, 2));
        return true;
    }

    public boolean j() {
        boolean z;
        ActionStatus target = ActionStatus.d;
        ActionStatus source = ActionStatus.c;
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(source, "source");
        synchronized (this.g) {
            try {
                if (this.g.compareAndSet(source, target)) {
                    final int i = 0;
                    com.heytap.log.core.bean.b.g("ActionBase", new Function0(this, i) { // from class: com.oplus.systemui.plugins.seedling.engine.taskengine.b
                        public final /* synthetic */ int b;
                        public final /* synthetic */ c c;

                        {
                            this.b = i;
                            switch (i) {
                                case 1:
                                    ActionStatus actionStatus = ActionStatus.b;
                                    ActionStatus actionStatus2 = ActionStatus.b;
                                    this.c = this;
                                    break;
                                default:
                                    ActionStatus actionStatus3 = ActionStatus.b;
                                    ActionStatus actionStatus4 = ActionStatus.b;
                                    this.c = this;
                                    break;
                            }
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            switch (this.b) {
                                case 0:
                                    StringBuilder sbO = com.heytap.log.a.o("action '", this.c.i, "'.status changed from ");
                                    sbO.append(ActionStatus.c);
                                    sbO.append(" to ");
                                    sbO.append(ActionStatus.d);
                                    return sbO.toString();
                                default:
                                    c cVar = this.c;
                                    String str = cVar.i;
                                    Object obj = cVar.g.get();
                                    StringBuilder sbO2 = com.heytap.log.a.o("action '", str, "'.status can not change from ");
                                    sbO2.append(ActionStatus.c);
                                    sbO2.append(" to ");
                                    sbO2.append(ActionStatus.d);
                                    sbO2.append(", current status=");
                                    sbO2.append(obj);
                                    return sbO2.toString();
                            }
                        }
                    });
                    d dVar = this.f;
                    if (dVar != null) {
                        dVar.g(target);
                    }
                    this.e.c(new com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.f(this));
                    z = true;
                } else {
                    final int i2 = 1;
                    com.heytap.log.core.bean.b.g("ActionBase", new Function0(this, i2) { // from class: com.oplus.systemui.plugins.seedling.engine.taskengine.b
                        public final /* synthetic */ int b;
                        public final /* synthetic */ c c;

                        {
                            this.b = i2;
                            switch (i2) {
                                case 1:
                                    ActionStatus actionStatus = ActionStatus.b;
                                    ActionStatus actionStatus2 = ActionStatus.b;
                                    this.c = this;
                                    break;
                                default:
                                    ActionStatus actionStatus3 = ActionStatus.b;
                                    ActionStatus actionStatus4 = ActionStatus.b;
                                    this.c = this;
                                    break;
                            }
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            switch (this.b) {
                                case 0:
                                    StringBuilder sbO = com.heytap.log.a.o("action '", this.c.i, "'.status changed from ");
                                    sbO.append(ActionStatus.c);
                                    sbO.append(" to ");
                                    sbO.append(ActionStatus.d);
                                    return sbO.toString();
                                default:
                                    c cVar = this.c;
                                    String str = cVar.i;
                                    Object obj = cVar.g.get();
                                    StringBuilder sbO2 = com.heytap.log.a.o("action '", str, "'.status can not change from ");
                                    sbO2.append(ActionStatus.c);
                                    sbO2.append(" to ");
                                    sbO2.append(ActionStatus.d);
                                    sbO2.append(", current status=");
                                    sbO2.append(obj);
                                    return sbO2.toString();
                            }
                        }
                    });
                    z = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f = null;
        return z;
    }

    public final ActionStatus k() {
        Object obj = this.g.get();
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        return (ActionStatus) obj;
    }

    public final boolean l() {
        return k() == ActionStatus.d || k() == ActionStatus.e;
    }

    public final d m(Object obj) {
        Intrinsics.checkNotNullParameter(this, "action");
        d dVar = new d(this, obj);
        this.f = dVar;
        return dVar;
    }

    public final boolean n(e listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        return this.e.f(listener);
    }

    public final void o(Object obj, Throwable e) throws Throwable {
        Object objA;
        Intrinsics.checkNotNullParameter(e, "e");
        com.heytap.log.core.bean.b.l("ActionBase", new com.oplus.systemui.plugins.seedling.engine.statemachineengine.h(e, 1));
        if (this.d != null) {
            try {
                if (e instanceof ActionException) {
                    Object objA2 = ((ActionException) e).a();
                    Intrinsics.checkNotNull(objA2, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.engine.taskengine.IAction<T of com.oplus.systemui.plugins.seedling.engine.taskengine.ActionBase>");
                    Object objA3 = ((ActionException) e).a();
                    Intrinsics.checkNotNull(objA3, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.engine.taskengine.ActionBase<T of com.oplus.systemui.plugins.seedling.engine.taskengine.ActionBase>");
                    T3.a((h) objA2, new com.oplus.systemui.plugins.baseservice.common.d((c) objA3), obj, e);
                } else {
                    T3.a(this, new com.oplus.systemui.plugins.baseservice.common.d(this), obj, e);
                }
                e = null;
                objA = Unit.a;
            } catch (Throwable th) {
                objA = kotlin.b.a(th);
            }
            Throwable thA = Result.a(objA);
            if (thA != null) {
                e = thA;
            }
        }
        if (e != null) {
            if (!(e instanceof ActionException)) {
                e = new ActionException(this, obj, e);
            }
            r rVar = this.h;
            if (rVar == null) {
                throw e;
            }
            rVar.o(obj, e);
        }
    }
}
