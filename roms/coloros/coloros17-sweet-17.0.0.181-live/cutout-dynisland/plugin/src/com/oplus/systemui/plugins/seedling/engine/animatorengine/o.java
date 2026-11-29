package com.oplus.systemui.plugins.seedling.engine.animatorengine;

import android.animation.Animator;
import com.oplus.systemui.plugins.r8.AbstractC0594uc;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public class o {
    public final ArrayList a;
    public h b;
    public Animator c;
    public final HashMap d;
    public final HashMap e;
    public final HashMap f;
    public final com.oplus.systemui.plugins.seedling.capsule.data.model.b g;

    public o(List prePlayContexts) {
        Intrinsics.checkNotNullParameter(prePlayContexts, "prePlayContexts");
        this.a = new ArrayList();
        this.d = new HashMap();
        this.e = new HashMap();
        this.f = new HashMap();
        this.g = new com.oplus.systemui.plugins.seedling.capsule.data.model.b(2, this);
        AbstractC0594uc.E(FragmentStatus.d, FragmentStatus.e);
    }

    public final void a(Animator animator, k fragment) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        animator.addListener(this.g);
        HashMap map = this.d;
        k fragment2 = (k) map.get(animator);
        if (fragment2 == null) {
            map.put(animator, fragment);
        } else if (fragment2 instanceof m) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            ((m) fragment2).b.add(fragment);
        } else {
            m mVar = new m();
            mVar.b = new LinkedHashSet();
            Intrinsics.checkNotNullParameter(fragment2, "fragment");
            mVar.b.add(fragment2);
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            mVar.b.add(fragment);
            map.put(animator, mVar);
        }
        this.e.put(fragment, animator);
        HashMap map2 = this.f;
        FragmentStatus status = FragmentStatus.b;
        Intrinsics.checkNotNullParameter(status, "status");
        n nVar = new n();
        nVar.a = status;
        nVar.b = 0L;
        nVar.c = 0L;
        map2.put(fragment, nVar);
    }
}
