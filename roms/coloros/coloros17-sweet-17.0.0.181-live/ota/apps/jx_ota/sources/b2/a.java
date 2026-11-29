package b2;

import a8.e;
import android.content.Context;
import android.graphics.BlendMode;
import android.graphics.Color;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public final class a extends com.coui.appcompat.a {
    public final float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2579e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f2580f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final BlendMode f2581g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f2582h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final BlendMode f2583i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f2584j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(float f3, int i9, boolean z10, BlendMode blendModeLayer1, int i10, BlendMode blendModeLayer2, int i11) {
        super(f3, blendModeLayer1, blendModeLayer2);
        j.g(blendModeLayer1, "blendModeLayer1");
        j.g(blendModeLayer2, "blendModeLayer2");
        this.d = f3;
        this.f2579e = i9;
        this.f2580f = z10;
        this.f2581g = blendModeLayer1;
        this.f2582h = i10;
        this.f2583i = blendModeLayer2;
        this.f2584j = i11;
    }

    @Override // com.coui.appcompat.a
    public final int a(Context context) {
        boolean z10 = this.f2580f;
        int i9 = this.f2579e;
        if (!z10 || context == null) {
            return i9;
        }
        int iV = e.v(i9, context);
        return Color.argb(this.f2584j, Color.red(iV), Color.green(iV), Color.blue(iV));
    }

    @Override // com.coui.appcompat.a
    public final int b(Context context) {
        return this.f2582h;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Float.compare(this.d, aVar.d) == 0 && this.f2579e == aVar.f2579e && this.f2580f == aVar.f2580f && this.f2581g == aVar.f2581g && this.f2582h == aVar.f2582h && this.f2583i == aVar.f2583i && this.f2584j == aVar.f2584j;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f2584j) + ((this.f2583i.hashCode() + ((Boolean.hashCode(false) + dc.a.a(this.f2582h, (this.f2581g.hashCode() + ((Boolean.hashCode(this.f2580f) + dc.a.a(this.f2579e, Float.hashCode(this.d) * 31, 31)) * 31)) * 31, 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ThemeBlurEffectParams(blurRadius=");
        sb2.append(this.d);
        sb2.append(", colorLayer1=");
        sb2.append(this.f2579e);
        sb2.append(", color1IsAttr=");
        sb2.append(this.f2580f);
        sb2.append(", blendModeLayer1=");
        sb2.append(this.f2581g);
        sb2.append(", colorLayer2=");
        sb2.append(this.f2582h);
        sb2.append(", color2IsAttr=false, blendModeLayer2=");
        sb2.append(this.f2583i);
        sb2.append(", themeAlpha=");
        return dc.a.g(sb2, this.f2584j, ')');
    }
}
