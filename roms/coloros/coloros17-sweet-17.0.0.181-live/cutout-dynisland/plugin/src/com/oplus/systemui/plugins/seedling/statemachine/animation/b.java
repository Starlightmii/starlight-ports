package com.oplus.systemui.plugins.seedling.statemachine.animation;

import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.r8.AbstractC0324kl;
import com.oplus.systemui.plugins.seedling.animatorscenes.B0;
import com.oplus.systemui.plugins.seedling.engine.animatorengine.AnimatorPlayer$ConflictStrategy;
import com.oplus.systemui.plugins.seedling.engine.animatorengine.h;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.r;
import com.oplus.systemui.plugins.seedling.engine.taskengine.ActionStatus;
import com.oplus.systemui.plugins.seedling.engine.taskengine.InterruptResult;
import com.oplus.systemui.plugins.seedling.engine.taskengine.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class b extends k {
    public final String o;
    public final AnimatorPlayer$ConflictStrategy p;
    public h q;
    public final B0 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(String actionName, B0 getter) {
        super(actionName + "_ANIMATION", true);
        Intrinsics.checkNotNullParameter(actionName, "name");
        Intrinsics.checkNotNullParameter(getter, "getter");
        AnimatorPlayer$ConflictStrategy playStrategy = AnimatorPlayer$ConflictStrategy.b;
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        Intrinsics.checkNotNullParameter(playStrategy, "playStrategy");
        this.o = actionName;
        this.p = playStrategy;
        this.r = getter;
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.taskengine.k, com.oplus.systemui.plugins.seedling.engine.taskengine.i
    public final boolean e() {
        h hVar = this.q;
        return hVar != null ? hVar.j : this.j;
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.taskengine.k
    public final InterruptResult q(Object obj) {
        Object obj2;
        r arg = (r) obj;
        Intrinsics.checkNotNullParameter(arg, "arg");
        h scene = this.q;
        if (scene == null) {
            return InterruptResult.b;
        }
        Object obj3 = null;
        o.d("StateMachine", scene.i, "try interrupt " + scene + " " + scene.j, null, 8);
        if (!scene.j) {
            return InterruptResult.c;
        }
        com.oplus.systemui.plugins.seedling.statemachine.event.b bVar = arg.a;
        o.d("StateMachine", "AnimationAction", "cancel scene with context player", null, 8);
        com.heytap.log.appender.a aVar = bVar.f;
        synchronized (aVar) {
            try {
                Intrinsics.checkNotNullParameter(scene, "scene");
                ArrayList arrayList = (ArrayList) aVar.c;
                int size = arrayList.size();
                int i = 0;
                int i2 = 0;
                do {
                    if (i2 >= size) {
                        obj2 = null;
                        break;
                    }
                    obj2 = arrayList.get(i2);
                    i2++;
                } while (!Intrinsics.areEqual(((com.oplus.systemui.plugins.seedling.engine.animatorengine.d) obj2).a, scene));
                com.oplus.systemui.plugins.seedling.engine.animatorengine.d dVar = (com.oplus.systemui.plugins.seedling.engine.animatorengine.d) obj2;
                if (dVar == null) {
                    ArrayList arrayList2 = (ArrayList) aVar.d;
                    int size2 = arrayList2.size();
                    while (i < size2) {
                        Object obj4 = arrayList2.get(i);
                        i++;
                        if (Intrinsics.areEqual(((com.oplus.systemui.plugins.seedling.engine.animatorengine.d) obj4).a, scene)) {
                            obj3 = obj4;
                            break;
                        }
                    }
                    dVar = (com.oplus.systemui.plugins.seedling.engine.animatorengine.d) obj3;
                }
                if (dVar != null) {
                    h hVar = dVar.a;
                    if (hVar.j) {
                        hVar.p(dVar.b);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return InterruptResult.b;
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.taskengine.k
    public final void s(Object obj) {
        int i;
        r arg = (r) obj;
        Intrinsics.checkNotNullParameter(arg, "arg");
        o.d("StateMachine", "AnimationAction", com.heytap.log.a.h("raise ", arg.b.d, " with scene ", this.o), null, 8);
        if (this.q == null) {
            B0 b0 = this.r;
            this.q = b0 != null ? (h) b0.invoke() : null;
        }
        h scene = this.q;
        if (scene == null) {
            return;
        }
        scene.h(new com.oplus.systemui.plugins.seedling.engine.taskengine.e() { // from class: com.oplus.systemui.plugins.seedling.statemachine.animation.a
            @Override // com.oplus.systemui.plugins.seedling.engine.taskengine.e
            public final void b(com.oplus.systemui.plugins.seedling.engine.taskengine.h hVar, ActionStatus actionStatus, ActionStatus target) {
                Intrinsics.checkNotNullParameter(hVar, "<unused var>");
                Intrinsics.checkNotNullParameter(actionStatus, "<unused var>");
                Intrinsics.checkNotNullParameter(target, "target");
                int iOrdinal = target.ordinal();
                b bVar = this.b;
                if (iOrdinal == 2) {
                    bVar.j();
                } else {
                    if (iOrdinal != 3) {
                        return;
                    }
                    bVar.r();
                }
            }
        });
        com.oplus.systemui.plugins.seedling.statemachine.event.b bVar = arg.a;
        o.d("StateMachine", "AnimationAction", "play scene with context player", null, 8);
        com.heytap.log.appender.a aVar = bVar.f;
        AnimatorPlayer$ConflictStrategy strategy = this.p;
        synchronized (aVar) {
            try {
                Intrinsics.checkNotNullParameter(scene, "scene");
                Intrinsics.checkNotNullParameter(strategy, "strategy");
                if (strategy == AnimatorPlayer$ConflictStrategy.d || ((ArrayList) aVar.c).isEmpty()) {
                    List listB = AbstractC0324kl.B(scene);
                    List listW = aVar.w();
                    Iterator it = listB.iterator();
                    while (it.hasNext()) {
                        aVar.A(new com.oplus.systemui.plugins.seedling.engine.animatorengine.d(aVar, (h) it.next(), new com.oplus.systemui.plugins.seedling.engine.animatorengine.o(listW)));
                    }
                } else if (strategy == AnimatorPlayer$ConflictStrategy.b) {
                    while (true) {
                        ArrayList arrayList = (ArrayList) aVar.d;
                        i = 0;
                        if (arrayList.isEmpty()) {
                            break;
                        }
                        com.oplus.systemui.plugins.seedling.engine.animatorengine.d dVar = (com.oplus.systemui.plugins.seedling.engine.animatorengine.d) arrayList.remove(0);
                        if (!Intrinsics.areEqual(dVar, (com.oplus.systemui.plugins.seedling.engine.animatorengine.d) aVar.e)) {
                            h hVar = dVar.a;
                            if (hVar.j) {
                                hVar.p(dVar.b);
                            }
                        }
                    }
                    aVar.D(scene);
                    ArrayList arrayList2 = (ArrayList) aVar.c;
                    int size = arrayList2.size();
                    while (i < size) {
                        Object obj2 = arrayList2.get(i);
                        i++;
                        com.oplus.systemui.plugins.seedling.engine.animatorengine.d dVar2 = (com.oplus.systemui.plugins.seedling.engine.animatorengine.d) obj2;
                        h hVar2 = dVar2.a;
                        if (hVar2.j) {
                            hVar2.p(dVar2.b);
                        }
                    }
                } else if (strategy == AnimatorPlayer$ConflictStrategy.c) {
                    aVar.D(scene);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
