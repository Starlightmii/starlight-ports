package com.oplus.systemui.plugins.shared.template.animator.immersive;

import android.graphics.Rect;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class d {
    public final boolean a;
    public final boolean b;
    public final Rect c;
    public final Rect d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;

    public d(boolean z, boolean z2, Rect capsuleBounds, Rect listBounds, boolean z3, boolean z4, boolean z5, boolean z6, int i) {
        z3 = (i & 16) != 0 ? false : z3;
        z4 = (i & 32) != 0 ? false : z4;
        z5 = (i & 64) != 0 ? false : z5;
        z6 = (i & 128) != 0 ? false : z6;
        Intrinsics.checkNotNullParameter(capsuleBounds, "capsuleBounds");
        Intrinsics.checkNotNullParameter(listBounds, "listBounds");
        this.a = z;
        this.b = z2;
        this.c = capsuleBounds;
        this.d = listBounds;
        this.e = z3;
        this.f = z4;
        this.g = z5;
        this.h = z6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.a == dVar.a && this.b == dVar.b && Intrinsics.areEqual(this.c, dVar.c) && Intrinsics.areEqual(this.d, dVar.d) && this.e == dVar.e && this.f == dVar.f && this.g == dVar.g && this.h == dVar.h;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.h) + com.heytap.log.a.d(com.heytap.log.a.d(com.heytap.log.a.d((this.d.hashCode() + ((this.c.hashCode() + com.heytap.log.a.d(Boolean.hashCode(this.a) * 31, 31, this.b)) * 31)) * 31, 31, this.e), 31, this.f), 31, this.g);
    }

    public final String toString() {
        return "SceneContext(immediateStart=" + this.a + ", ended=" + this.b + ", capsuleBounds=" + this.c + ", listBounds=" + this.d + ", largeScreen=" + this.e + ", supportLyric=" + this.f + ", lyricMode=" + this.g + ", fullscreenArt=" + this.h + ")";
    }
}
