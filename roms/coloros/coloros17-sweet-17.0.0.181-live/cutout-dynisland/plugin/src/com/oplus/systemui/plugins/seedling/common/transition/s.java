package com.oplus.systemui.plugins.seedling.common.transition;

import android.view.animation.PathInterpolator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class s {
    public final PathInterpolator a;
    public final PathInterpolator b;
    public final PathInterpolator c;
    public final PathInterpolator d;

    public s(PathInterpolator positionInterpolator, PathInterpolator positionXInterpolator, PathInterpolator contentBeforeFadeOutInterpolator, PathInterpolator contentAfterFadeInInterpolator) {
        Intrinsics.checkNotNullParameter(positionInterpolator, "positionInterpolator");
        Intrinsics.checkNotNullParameter(positionXInterpolator, "positionXInterpolator");
        Intrinsics.checkNotNullParameter(contentBeforeFadeOutInterpolator, "contentBeforeFadeOutInterpolator");
        Intrinsics.checkNotNullParameter(contentAfterFadeInInterpolator, "contentAfterFadeInInterpolator");
        this.a = positionInterpolator;
        this.b = positionXInterpolator;
        this.c = contentBeforeFadeOutInterpolator;
        this.d = contentAfterFadeInInterpolator;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return Intrinsics.areEqual(this.a, sVar.a) && Intrinsics.areEqual(this.b, sVar.b) && Intrinsics.areEqual(this.c, sVar.c) && Intrinsics.areEqual(this.d, sVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Interpolators(positionInterpolator=" + this.a + ", positionXInterpolator=" + this.b + ", contentBeforeFadeOutInterpolator=" + this.c + ", contentAfterFadeInInterpolator=" + this.d + ")";
    }
}
