package com.oplus.systemui.plugins.seedling.engine.statemachineengine;

import com.oplus.systemui.plugins.seedling.animatorscenes.C0753c;
import com.oplus.systemui.plugins.seedling.animatorscenes.w0;
import com.oplus.systemui.plugins.seedling.engine.utils.ListenerContainer$RepeatStrategy;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Stack;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Function;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes.dex */
public final class q {
    public final com.oplus.systemui.plugins.seedling.statemachine.event.b a;
    public final LinkedHashMap b;
    public final LinkedHashMap c;
    public final AtomicReference d;
    public final AtomicReference e;
    public final AtomicReference f;
    public final AtomicReference g;
    public final AtomicBoolean h;
    public final AtomicBoolean i;
    public final AtomicBoolean j;
    public final o k;
    public com.oplus.systemui.plugins.seedling.engine.utils.d l;
    public com.oplus.systemui.plugins.seedling.engine.utils.d m;
    public com.oplus.systemui.plugins.seedling.engine.utils.d n;

    public q(com.oplus.systemui.plugins.seedling.statemachine.event.b context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.b = new LinkedHashMap();
        this.c = new LinkedHashMap();
        this.d = new AtomicReference();
        this.e = new AtomicReference();
        this.f = new AtomicReference();
        this.g = new AtomicReference();
        this.h = new AtomicBoolean(false);
        this.i = new AtomicBoolean(false);
        this.j = new AtomicBoolean(false);
        this.k = new o(this);
        q qVar = context.b;
        if (qVar != null && !Intrinsics.areEqual(qVar, this)) {
            throw new IllegalArgumentException("context has been attach to other state machine");
        }
        context.b = this;
        C0823b c0823b = new C0823b("STATE-START");
        d(c0823b);
        d(new C0823b("STATE-END"));
        k(c0823b);
    }

    public final void a(com.oplus.systemui.plugins.seedling.engine.taskengine.q qVar, AbstractC0825d abstractC0825d, AbstractC0825d abstractC0825d2) {
        qVar.u("setCurState:" + abstractC0825d2.i, new g(this, abstractC0825d2, abstractC0825d, 1));
    }

    public final void b(C listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.l == null) {
            ListenerContainer$RepeatStrategy listenerContainer$RepeatStrategy = ListenerContainer$RepeatStrategy.b;
            this.l = new com.oplus.systemui.plugins.seedling.engine.utils.d();
        }
        com.oplus.systemui.plugins.seedling.engine.utils.d dVar = this.l;
        if (dVar != null) {
            dVar.a(listener);
        }
    }

    public final void c(com.oplus.systemui.plugins.seedling.engine.taskengine.q qVar, AbstractC0825d abstractC0825d, AbstractC0825d abstractC0825d2) {
        qVar.u("setCurState:" + abstractC0825d2.i, new g(this, abstractC0825d2, abstractC0825d, 0));
    }

    public final void d(AbstractC0825d state) {
        AbstractC0825d abstractC0825d;
        String str;
        Intrinsics.checkNotNullParameter(state, "state");
        String str2 = state.g;
        LinkedHashMap linkedHashMap = this.b;
        if (str2 != null && str2.length() != 0 && !linkedHashMap.containsKey(str2)) {
            throw new IllegalArgumentException("can not found state.parent");
        }
        q qVar = state.e;
        String child = state.i;
        if (qVar != null && !Intrinsics.areEqual(qVar, this)) {
            throw new IllegalArgumentException(com.heytap.log.a.C("state ", child, " attached to other state machine").toString());
        }
        state.e = this;
        linkedHashMap.put(child, state);
        if (str2 != null && str2.length() != 0 && (abstractC0825d = (AbstractC0825d) linkedHashMap.get(str2)) != null) {
            Intrinsics.checkNotNullParameter(child, "child");
            if (abstractC0825d.f == null) {
                abstractC0825d.f = new LinkedHashSet();
            }
            LinkedHashSet linkedHashSet = abstractC0825d.f;
            if (linkedHashSet != null) {
                linkedHashSet.add(child);
                if (linkedHashSet.size() == 1 && ((str = abstractC0825d.h) == null || str.length() == 0)) {
                    abstractC0825d.h = child;
                }
            }
        }
        AtomicReference atomicReference = this.d;
        AbstractC0825d abstractC0825d2 = (AbstractC0825d) atomicReference.get();
        if (abstractC0825d2 == null || !Intrinsics.areEqual(abstractC0825d2.i, child)) {
            return;
        }
        atomicReference.set(state);
    }

    public final void e(D transition) {
        Intrinsics.checkNotNullParameter(transition, "transition");
        Intrinsics.checkNotNullParameter(transition, "transition");
        LinkedHashMap linkedHashMap = this.b;
        String str = transition.d;
        if (!linkedHashMap.containsKey(str)) {
            throw new IllegalArgumentException(com.heytap.log.a.B("can not found source state ", str).toString());
        }
        String str2 = transition.f;
        if (!linkedHashMap.containsKey(str2)) {
            throw new IllegalArgumentException(com.heytap.log.a.B("can not found target state ", str2).toString());
        }
        q qVar = transition.i;
        if (qVar != null && !Intrinsics.areEqual(qVar, this)) {
            throw new IllegalArgumentException(com.heytap.log.a.j(new StringBuilder("state "), transition.e, " attached to other state machine").toString());
        }
        LinkedHashMap linkedHashMap2 = this.c;
        E e = (E) linkedHashMap2.get(str);
        if (e == null) {
            e = new E();
            linkedHashMap2.put(str, e);
        }
        transition.i = this;
        Intrinsics.checkNotNullParameter(transition, "transition");
        ArrayList arrayList = e.b;
        if (arrayList.contains(transition)) {
            arrayList.remove(transition);
        }
        if (Integer.MAX_VALUE > arrayList.size() - 1) {
            arrayList.add(transition);
        } else {
            arrayList.add(IntCompanionObject.MAX_VALUE, transition);
        }
    }

    public final AbstractC0825d f() {
        Object obj = this.d.get();
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        return (AbstractC0825d) obj;
    }

    public final com.oplus.systemui.plugins.seedling.engine.taskengine.q g(AbstractC0825d abstractC0825d, AbstractC0825d abstractC0825d2, com.oplus.systemui.plugins.seedling.engine.taskengine.h hVar) {
        String str = abstractC0825d.i + "->" + abstractC0825d2.i + "!same-level";
        com.oplus.systemui.plugins.seedling.statemachine.event.b bVar = this.a;
        com.oplus.systemui.plugins.seedling.engine.taskengine.q qVar = new com.oplus.systemui.plugins.seedling.engine.taskengine.q(str, bVar.a.b, 4);
        com.oplus.systemui.plugins.seedling.engine.utils.d dVar = this.m;
        if (dVar != null) {
            qVar.u("NotifyBeforeStateChanged", new l(dVar, abstractC0825d, abstractC0825d2, 0));
        }
        com.oplus.systemui.plugins.seedling.engine.taskengine.h hVarJ = abstractC0825d.j();
        if (hVarJ != null) {
            qVar.t(hVarJ);
        }
        m mVar = bVar.a;
        if (mVar.a == StateMachine$ChangeStateStrategy.b) {
            c(qVar, abstractC0825d, abstractC0825d2);
        }
        if (hVar != null) {
            qVar.t(hVar);
        }
        if (mVar.a == StateMachine$ChangeStateStrategy.c) {
            c(qVar, abstractC0825d, abstractC0825d2);
        }
        com.oplus.systemui.plugins.seedling.engine.taskengine.h hVarI = abstractC0825d2.i();
        if (hVarI != null) {
            qVar.t(hVarI);
        }
        if (mVar.a == StateMachine$ChangeStateStrategy.d) {
            c(qVar, abstractC0825d, abstractC0825d2);
        }
        return qVar;
    }

    public final AbstractC0825d h(String str) {
        return (AbstractC0825d) this.b.get(str);
    }

    public final void i(r rVar, Throwable th) {
        com.heytap.log.core.bean.b.l("StateMachine", new h(th, 0));
        if (this.a.a.d) {
            throw new StateMachineException(rVar, f(), th.getMessage(), th);
        }
    }

    public final void j(com.oplus.systemui.plugins.seedling.engine.taskengine.q qVar, r rVar) {
        Object objA;
        try {
            StateMachineListener$Action stateMachineListener$Action = StateMachineListener$Action.b;
            qVar.h(this.k);
            this.f.set(new p(qVar, rVar));
            com.oplus.systemui.plugins.seedling.statemachine.event.b bVar = this.a;
            C0822a event = rVar.b;
            Intrinsics.checkNotNullParameter(event, "event");
            bVar.d(bVar.e, event.d);
            objA = qVar.b(rVar);
        } catch (Throwable th) {
            objA = kotlin.b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            i(rVar, thA);
        }
    }

    public final void k(AbstractC0825d abstractC0825d) {
        AtomicReference atomicReference = this.d;
        AbstractC0825d state = (AbstractC0825d) atomicReference.get();
        com.oplus.systemui.plugins.seedling.statemachine.event.b bVar = this.a;
        if (state != null) {
            Intrinsics.checkNotNullParameter(state, "state");
            bVar.d(bVar.d, state.i);
        }
        n nVar = (n) this.e.get();
        if (nVar != null) {
            D transition = nVar.c;
            Intrinsics.checkNotNullParameter(transition, "transition");
            bVar.d(bVar.c, transition);
        }
        atomicReference.set(abstractC0825d);
    }

    public final EventResult l(C0822a event) {
        p pVar;
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.h.get() && (pVar = (p) this.f.get()) != null) {
            r rVar = pVar.b;
            if (Intrinsics.areEqual(rVar.b, event)) {
                com.oplus.systemui.plugins.seedling.engine.taskengine.q qVar = pVar.a;
                if (qVar.e()) {
                    com.heytap.log.core.bean.b.g("StateMachine", new C0753c(12, event, pVar));
                    int iOrdinal = qVar.p(rVar).ordinal();
                    if (iOrdinal == 0) {
                        return EventResult.b;
                    }
                    if (iOrdinal == 1) {
                        return EventResult.c;
                    }
                    if (iOrdinal == 2) {
                        return EventResult.d;
                    }
                    if (iOrdinal == 3) {
                        return EventResult.e;
                    }
                    throw new NoWhenBranchMatchedException();
                }
            }
            return EventResult.c;
        }
        return EventResult.d;
    }

    /* JADX WARN: Code duplicated, block: B:143:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:16:0x0080  */
    /* JADX WARN: Code duplicated, block: B:21:0x0093  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, com.oplus.systemui.plugins.seedling.engine.statemachineengine.EventResult] */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, com.oplus.systemui.plugins.seedling.engine.statemachineengine.EventResult] */
    /* JADX WARN: Type inference failed for: r3v0, types: [T, com.oplus.systemui.plugins.seedling.engine.statemachineengine.EventResult] */
    /* JADX WARN: Type inference failed for: r6v1, types: [T, com.oplus.systemui.plugins.seedling.engine.statemachineengine.EventResult] */
    public final EventResult m(C0822a event) {
        n nVar;
        boolean z;
        com.oplus.systemui.plugins.seedling.engine.taskengine.h hVarH;
        com.oplus.systemui.plugins.seedling.engine.taskengine.q qVarG;
        String str;
        boolean z2;
        D d;
        AbstractC0825d abstractC0825dH;
        Object obj;
        Function functionH;
        boolean zBooleanValue;
        Boolean bool;
        Intrinsics.checkNotNullParameter(event, "event");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = EventResult.d;
        AtomicBoolean atomicBoolean = this.h;
        int i = 0;
        boolean z3 = true;
        if (atomicBoolean.compareAndSet(false, true)) {
            objectRef.element = EventResult.c;
            AtomicReference atomicReference = this.g;
            atomicReference.set(event);
            com.oplus.systemui.plugins.seedling.statemachine.event.b bVar = this.a;
            r rVar = new r(bVar, event);
            AbstractC0825d abstractC0825dF = f();
            r arg = new r(bVar, event);
            while (true) {
                if (abstractC0825dF == null) {
                    nVar = null;
                    break;
                }
                E e = (E) this.c.get(abstractC0825dF.i);
                if (e != null) {
                    Intrinsics.checkNotNullParameter(arg, "arg");
                    ArrayList arrayList = e.b;
                    int size = arrayList.size();
                    z2 = z3;
                    int i2 = i;
                    do {
                        if (i2 >= size) {
                            obj = null;
                            break;
                        }
                        obj = arrayList.get(i2);
                        i2++;
                        D d2 = (D) obj;
                        d2.getClass();
                        Intrinsics.checkNotNullParameter(arg, "arg");
                        if (d2.j().isEmpty()) {
                            functionH = d2.h();
                            if (functionH != null) {
                                zBooleanValue = z2;
                            } else {
                                zBooleanValue = z2;
                            }
                        } else if (d2.j().contains(arg.b.d)) {
                            functionH = d2.h();
                            if (functionH != null || (bool = (Boolean) functionH.apply(arg)) == null) {
                                zBooleanValue = z2;
                            } else {
                                zBooleanValue = bool.booleanValue();
                            }
                        } else {
                            zBooleanValue = false;
                        }
                    } while (!zBooleanValue);
                    d = (D) obj;
                } else {
                    z2 = z3;
                    d = null;
                }
                if (d != null) {
                    boolean z4 = d.h;
                    String str2 = d.f;
                    if (z4) {
                        abstractC0825dH = h(str2);
                        while (abstractC0825dH != null) {
                            LinkedHashSet linkedHashSet = abstractC0825dH.f;
                            if (!(linkedHashSet != null ? !linkedHashSet.isEmpty() : false)) {
                                break;
                            }
                            AbstractC0825d abstractC0825dH2 = h(abstractC0825dH.d);
                            abstractC0825dH = abstractC0825dH2 == null ? h(abstractC0825dH.h) : abstractC0825dH2;
                        }
                    } else if (!d.g) {
                        abstractC0825dH = h(str2);
                        while (abstractC0825dH != null) {
                            LinkedHashSet linkedHashSet2 = abstractC0825dH.f;
                            if (!(linkedHashSet2 != null ? !linkedHashSet2.isEmpty() : false)) {
                                break;
                            }
                            abstractC0825dH = h(abstractC0825dH.h);
                        }
                    } else {
                        abstractC0825dH = h(str2);
                        boolean z5 = z2;
                        while (abstractC0825dH != null) {
                            LinkedHashSet linkedHashSet3 = abstractC0825dH.f;
                            if (!(linkedHashSet3 != null ? !linkedHashSet3.isEmpty() : false)) {
                                break;
                            }
                            if (z5) {
                                AbstractC0825d abstractC0825dH3 = h(abstractC0825dH.d);
                                abstractC0825dH = abstractC0825dH3 == null ? h(abstractC0825dH.h) : abstractC0825dH3;
                                z5 = false;
                            } else {
                                abstractC0825dH = h(abstractC0825dH.h);
                            }
                        }
                    }
                    if (abstractC0825dH != null) {
                        nVar = new n(f(), abstractC0825dH, d);
                        break;
                    }
                }
                abstractC0825dF = h(abstractC0825dF.g);
                z3 = z2;
                i = 0;
            }
            if (nVar != null) {
                com.heytap.log.core.bean.b.g("StateMachine", new com.oplus.systemui.livealert.classic.origin.a(16, nVar));
                this.i.set(false);
                this.e.set(nVar);
                AbstractC0825d abstractC0825d = nVar.a;
                String str3 = abstractC0825d.g;
                AbstractC0825d abstractC0825d2 = nVar.b;
                D d3 = nVar.c;
                if (str3 == null && abstractC0825d2.g == null) {
                    qVarG = g(abstractC0825d, abstractC0825d2, d3.i());
                } else if (str3 == null || (str = abstractC0825d2.g) == null || str3 != str) {
                    com.oplus.systemui.plugins.seedling.engine.taskengine.h hVarI = d3.i();
                    ArrayList arrayList2 = new ArrayList();
                    AbstractC0825d abstractC0825dH4 = abstractC0825d;
                    while (abstractC0825dH4 != null) {
                        arrayList2.add(abstractC0825dH4);
                        abstractC0825dH4 = h(abstractC0825dH4.g);
                    }
                    Stack stack = new Stack();
                    AbstractC0825d abstractC0825dH5 = abstractC0825d2;
                    int size2 = 0;
                    while (abstractC0825dH5 != null) {
                        size2 = arrayList2.indexOf(abstractC0825dH5);
                        if (size2 >= 0) {
                            break;
                        }
                        stack.push(abstractC0825dH5);
                        abstractC0825dH5 = h(abstractC0825dH5.g);
                    }
                    if (size2 < 0) {
                        size2 = arrayList2.size();
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append(abstractC0825d.i);
                    sb.append("->");
                    com.oplus.systemui.plugins.seedling.engine.taskengine.q qVar = new com.oplus.systemui.plugins.seedling.engine.taskengine.q(com.heytap.log.a.j(sb, abstractC0825d2.i, "!cross-level"), bVar.a.b, 4);
                    com.oplus.systemui.plugins.seedling.engine.utils.d dVar = this.m;
                    if (dVar != null) {
                        qVar.u("NotifyBeforeStateChanged", new l(dVar, abstractC0825d, abstractC0825d2, 0));
                    }
                    for (int i3 = 0; i3 < size2; i3++) {
                        com.oplus.systemui.plugins.seedling.engine.taskengine.h hVarJ = ((AbstractC0825d) arrayList2.get(i3)).j();
                        if (hVarJ != null) {
                            qVar.t(hVarJ);
                        }
                    }
                    m mVar = bVar.a;
                    if (mVar.a == StateMachine$ChangeStateStrategy.d) {
                        a(qVar, abstractC0825d, abstractC0825d2);
                    }
                    if (hVarI != null) {
                        qVar.t(hVarI);
                    }
                    StateMachine$ChangeStateStrategy stateMachine$ChangeStateStrategy = StateMachine$ChangeStateStrategy.c;
                    StateMachine$ChangeStateStrategy stateMachine$ChangeStateStrategy2 = mVar.a;
                    if (stateMachine$ChangeStateStrategy2 == stateMachine$ChangeStateStrategy) {
                        a(qVar, abstractC0825d, abstractC0825d2);
                    }
                    AbstractC0825d abstractC0825d3 = null;
                    while (stack.size() > 0) {
                        Object objPop = stack.pop();
                        if (abstractC0825d3 != null) {
                            qVar.u("setHistory", new w0(3, abstractC0825d3, ((AbstractC0825d) objPop).i));
                        }
                        abstractC0825d3 = (AbstractC0825d) objPop;
                        com.oplus.systemui.plugins.seedling.engine.taskengine.h hVarI2 = abstractC0825d3.i();
                        if (hVarI2 != null) {
                            qVar.t(hVarI2);
                        }
                    }
                    if (stateMachine$ChangeStateStrategy2 == StateMachine$ChangeStateStrategy.d) {
                        a(qVar, abstractC0825d, abstractC0825d2);
                    }
                    qVarG = qVar;
                } else {
                    qVarG = g(abstractC0825d, abstractC0825d2, d3.i());
                }
                j(qVarG, rVar);
                objectRef.element = EventResult.b;
            } else {
                AbstractC0825d abstractC0825dF2 = f();
                com.oplus.systemui.plugins.seedling.engine.taskengine.q qVar2 = new com.oplus.systemui.plugins.seedling.engine.taskengine.q(com.heytap.log.a.f(f().i, "!doo"), bVar.a.b, 4);
                while (abstractC0825dF2 != null) {
                    Function functionK = abstractC0825dF2.k();
                    if ((functionK != null ? Intrinsics.areEqual(functionK.apply(rVar), Boolean.TRUE) : false) && (hVarH = abstractC0825dF2.h()) != null) {
                        qVar2.t(hVarH);
                    }
                    abstractC0825dF2 = h(abstractC0825dF2.g);
                }
                ArrayList arrayList3 = qVar2.o;
                if (!arrayList3.isEmpty()) {
                    com.heytap.log.core.bean.b.g("StateMachine", new com.oplus.systemui.livealert.classic.origin.a(17, this));
                    com.oplus.systemui.plugins.seedling.engine.utils.d dVar2 = this.n;
                    if (dVar2 != null) {
                        com.oplus.systemui.plugins.seedling.engine.taskengine.g action = new com.oplus.systemui.plugins.seedling.engine.taskengine.g("BeforeDooAction", new j(dVar2, this, rVar));
                        Intrinsics.checkNotNullParameter(action, "action");
                        z = false;
                        arrayList3.add(0, action);
                        qVar2.u("AfterDooAction", new j(this, dVar2, rVar));
                    } else {
                        z = false;
                    }
                    this.j.set(z);
                    j(qVar2, rVar);
                    objectRef.element = EventResult.b;
                }
                if (objectRef.element != EventResult.b) {
                    atomicBoolean.set(z);
                    atomicReference.set(null);
                }
            }
            z = false;
            if (objectRef.element != EventResult.b) {
                atomicBoolean.set(z);
                atomicReference.set(null);
            }
        }
        com.heytap.log.core.bean.b.g("StateMachine", new C0753c(13, event, objectRef));
        return (EventResult) objectRef.element;
    }
}
