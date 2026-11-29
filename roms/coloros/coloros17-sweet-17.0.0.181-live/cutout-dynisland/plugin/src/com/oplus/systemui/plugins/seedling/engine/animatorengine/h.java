package com.oplus.systemui.plugins.seedling.engine.animatorengine;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import com.oplus.systemui.plugins.r8.AbstractC0594uc;
import com.oplus.systemui.plugins.seedling.engine.taskengine.ActionStatus;
import com.oplus.systemui.plugins.seedling.engine.taskengine.InterruptResult;
import com.oplus.systemui.plugins.seedling.engine.utils.ListenerContainer$RepeatStrategy;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class h extends com.oplus.systemui.plugins.seedling.engine.taskengine.k implements k, l {
    public final ArrayList o;
    public com.oplus.systemui.plugins.seedling.engine.utils.d p;
    public boolean q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(String name, boolean z) {
        super(name, z);
        Intrinsics.checkNotNullParameter(name, "name");
        this.o = new ArrayList();
        this.q = true;
        AbstractC0594uc.E(FragmentStatus.d, FragmentStatus.e, FragmentStatus.f);
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.animatorengine.l
    public final l f(AnimatorListenerAdapter listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.p == null) {
            ListenerContainer$RepeatStrategy listenerContainer$RepeatStrategy = ListenerContainer$RepeatStrategy.b;
            this.p = new com.oplus.systemui.plugins.seedling.engine.utils.d();
        }
        com.oplus.systemui.plugins.seedling.engine.utils.d dVar = this.p;
        if (dVar != null) {
            dVar.a(listener);
        }
        return this;
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.animatorengine.k
    public final Animator g(o context) {
        Animator animator;
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.o.isEmpty()) {
            return null;
        }
        context.getClass();
        Intrinsics.checkNotNullParameter(this, "scene");
        ArrayList arrayList = context.a;
        if (arrayList.isEmpty()) {
            context.b = this;
            context.d.clear();
            context.e.clear();
            context.f.clear();
        }
        arrayList.add(0, this);
        if (context.a.size() == 1 && !Intrinsics.areEqual(context.b, this)) {
            h hVar = context.b;
            Intrinsics.checkNotNull(hVar);
            throw new AnimatorSceneException(this, com.heytap.log.a.B("context bind to AnimationScene ", hVar.i));
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = this.o;
        int size = arrayList4.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList4.get(i);
            i++;
            k kVar = (k) obj;
            Animator animatorG = kVar.g(context);
            if (animatorG != null) {
                arrayList2.add(animatorG);
                arrayList3.add(kVar);
            }
        }
        if (arrayList2.isEmpty()) {
            animator = null;
        } else {
            int size2 = arrayList2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                context.a((Animator) arrayList2.get(i2), (k) arrayList3.get(i2));
            }
            if (arrayList2.size() > 1) {
                AnimatorSet animatorSet = new AnimatorSet();
                if (this.q) {
                    animatorSet.playSequentially(arrayList2);
                } else {
                    animatorSet.playTogether(arrayList2);
                }
                animator = animatorSet;
            } else {
                animator = (Animator) arrayList2.get(0);
            }
        }
        if (animator != null) {
            if (Intrinsics.areEqual(context.b, this)) {
                animator.addListener(new f(this, true, this.p));
                context.a(animator, this);
            } else {
                com.oplus.systemui.plugins.seedling.engine.utils.d dVar = this.p;
                if (dVar != null && !dVar.e.isEmpty()) {
                    animator.addListener(new f(this, false, dVar));
                }
            }
        }
        return animator;
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.taskengine.k
    public final InterruptResult q(Object obj) {
        o arg = (o) obj;
        Intrinsics.checkNotNullParameter(arg, "arg");
        if (!this.j) {
            return InterruptResult.c;
        }
        Animator animator = arg.c;
        if (animator != null) {
            animator.cancel();
        }
        return InterruptResult.b;
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.taskengine.k
    public final void s(Object obj) {
        o arg = (o) obj;
        Intrinsics.checkNotNullParameter(arg, "arg");
        if (k() != ActionStatus.c || this.k.get()) {
            com.heytap.log.core.bean.b.g("AnimatorScene", new com.oplus.systemui.livealert.classic.origin.a(14, this));
            r();
        }
        Animator animatorG = g(arg);
        if (animatorG == null) {
            j();
        } else {
            arg.c = animatorG;
            animatorG.start();
        }
    }

    public final com.heytap.log.collect.auto.d t(k fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return new com.heytap.log.collect.auto.d(this, fragment);
    }

    public final void u(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        int size = arrayList.size();
        ArrayList arrayList2 = this.o;
        if (size <= 1) {
            if (arrayList.size() == 1) {
                k fragment = (k) arrayList.get(0);
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                this.q = true;
                arrayList2.clear();
                arrayList2.add(fragment);
                return;
            }
            return;
        }
        k fragment2 = (k) arrayList.get(0);
        Intrinsics.checkNotNullParameter(fragment2, "fragment");
        this.q = true;
        arrayList2.clear();
        arrayList2.add(fragment2);
        int size2 = arrayList.size();
        for (int i = 1; i < size2; i++) {
            k fragment3 = (k) arrayList.get(i);
            Intrinsics.checkNotNullParameter(fragment3, "fragment");
            if (this.q) {
                arrayList2.add(fragment3);
            } else {
                h hVar = new h("", true);
                hVar.q = false;
                hVar.o.addAll(arrayList2);
                this.q = true;
                arrayList2.clear();
                arrayList2.add(hVar);
                arrayList2.add(fragment3);
            }
        }
    }

    public final void v(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        int size = arrayList.size();
        int i = 0;
        com.heytap.log.collect.auto.d dVar = null;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            k kVar = (k) obj;
            if (dVar == null) {
                dVar = new com.heytap.log.collect.auto.d(this, kVar);
            } else {
                dVar.R(kVar);
            }
        }
    }

    public h(boolean z) {
        this("", z);
    }
}
