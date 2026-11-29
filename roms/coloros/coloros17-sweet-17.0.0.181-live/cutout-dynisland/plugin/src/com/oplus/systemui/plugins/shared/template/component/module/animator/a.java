package com.oplus.systemui.plugins.shared.template.component.module.animator;

import android.graphics.drawable.Drawable;
import android.view.animation.Animation;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public Drawable a;
    public Animation b;
    public String c;
    public boolean d;
    public int e;
    public Pair f;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.areEqual(this.a, aVar.a) && Intrinsics.areEqual(this.b, aVar.b) && Intrinsics.areEqual(this.c, aVar.c) && this.d == aVar.d && this.e == aVar.e && Intrinsics.areEqual(this.f, aVar.f);
    }

    public final int hashCode() {
        Drawable drawable = this.a;
        int iHashCode = (drawable == null ? 0 : drawable.hashCode()) * 31;
        Animation animation = this.b;
        int iC = com.heytap.log.a.c(this.e, com.heytap.log.a.d(AbstractC0517rj.b((iHashCode + (animation == null ? 0 : animation.hashCode())) * 31, 31, this.c), 31, this.d), 31);
        Pair pair = this.f;
        return iC + (pair != null ? pair.hashCode() : 0);
    }

    public final String toString() {
        return "AnimState(drawable=" + this.a + ", viewAnim=" + this.b + ", lottieRes=" + this.c + ", lottieLoaded=" + this.d + ", shouldPlayCount=" + this.e + ", pendingData=" + this.f + ")";
    }
}
