package com.oplus.systemui.plugins.seedling.capsule.data.model;

import android.animation.Animator;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class c {
    public final int a;
    public final boolean b;
    public final Animator c;
    public final ArrayList d;
    public boolean e;

    public c(int i, boolean z, Animator animator, ArrayList animValue) {
        Intrinsics.checkNotNullParameter(animValue, "animValue");
        this.a = i;
        this.b = z;
        this.c = animator;
        this.d = animValue;
        this.e = false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.a == cVar.a && this.b == cVar.b && Intrinsics.areEqual(this.c, cVar.c) && Intrinsics.areEqual(this.d, cVar.d) && this.e == cVar.e;
    }

    public final int hashCode() {
        int iD = com.heytap.log.a.d(Integer.hashCode(this.a) * 31, 31, this.b);
        Animator animator = this.c;
        return Boolean.hashCode(this.e) + ((this.d.hashCode() + ((iD + (animator == null ? 0 : animator.hashCode())) * 31)) * 31);
    }

    public final String toString() {
        return "CapsuleSizeChangeAnimationData(type=" + this.a + ", needBlurEffect=" + this.b + ", animObject=" + this.c + ", animValue=" + this.d + ", isStart=" + this.e + ")";
    }
}
