package com.coui.appcompat;

import android.content.Context;
import android.graphics.BlendMode;
import android.graphics.Color;

/* JADX INFO: loaded from: classes.dex */
public final class b extends a {
    public final float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f3308e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final BlendMode f3309f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f3310g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final BlendMode f3311h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(float f3, String str, BlendMode blendModeLayer1, String str2, BlendMode blendModeLayer2) {
        super(f3, blendModeLayer1, blendModeLayer2);
        kotlin.jvm.internal.j.g(blendModeLayer1, "blendModeLayer1");
        kotlin.jvm.internal.j.g(blendModeLayer2, "blendModeLayer2");
        this.d = f3;
        this.f3308e = str;
        this.f3309f = blendModeLayer1;
        this.f3310g = str2;
        this.f3311h = blendModeLayer2;
    }

    @Override // com.coui.appcompat.a
    public final int a(Context context) {
        return Color.parseColor(this.f3308e);
    }

    @Override // com.coui.appcompat.a
    public final int b(Context context) {
        return Color.parseColor(this.f3310g);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Float.compare(this.d, bVar.d) == 0 && kotlin.jvm.internal.j.b(this.f3308e, bVar.f3308e) && this.f3309f == bVar.f3309f && kotlin.jvm.internal.j.b(this.f3310g, bVar.f3310g) && this.f3311h == bVar.f3311h;
    }

    public final int hashCode() {
        return this.f3311h.hashCode() + dc.a.b((this.f3309f.hashCode() + dc.a.b(Float.hashCode(this.d) * 31, 31, this.f3308e)) * 31, 31, this.f3310g);
    }

    public final String toString() {
        return "BlurEffectParams(blurRadius=" + this.d + ", colorLayer1=" + this.f3308e + ", blendModeLayer1=" + this.f3309f + ", colorLayer2=" + this.f3310g + ", blendModeLayer2=" + this.f3311h + ')';
    }
}
