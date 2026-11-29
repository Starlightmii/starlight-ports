package t4;

import android.content.Context;
import android.graphics.BlendMode;
import android.graphics.Color;
import ka.i;
import x1.j;

/* JADX INFO: loaded from: classes.dex */
public final class a extends u3.a {
    public final float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f9370e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f9371f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final BlendMode f9372g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f9373h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final BlendMode f9374i;
    public final int j;

    /* JADX WARN: Illegal instructions before constructor call */
    public a(float f2, int i7, boolean z10, int i10, BlendMode blendMode, int i11) {
        BlendMode blendMode2 = BlendMode.SRC_OVER;
        i.e(blendMode2, "blendModeLayer1");
        i.e(blendMode, "blendModeLayer2");
        super(f2, blendMode2, blendMode);
        this.d = f2;
        this.f9370e = i7;
        this.f9371f = z10;
        this.f9372g = blendMode2;
        this.f9373h = i10;
        this.f9374i = blendMode;
        this.j = i11;
    }

    @Override // u3.a
    public final int a(Context context) {
        boolean z10 = this.f9371f;
        int i7 = this.f9370e;
        if (!z10 || context == null) {
            return i7;
        }
        int iD = j.d(context, i7);
        return Color.argb(this.j, Color.red(iD), Color.green(iD), Color.blue(iD));
    }

    @Override // u3.a
    public final int b(Context context) {
        return this.f9373h;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Float.compare(this.d, aVar.d) == 0 && this.f9370e == aVar.f9370e && this.f9371f == aVar.f9371f && this.f9372g == aVar.f9372g && this.f9373h == aVar.f9373h && this.f9374i == aVar.f9374i && this.j == aVar.j;
    }

    public final int hashCode() {
        return Integer.hashCode(this.j) + ((this.f9374i.hashCode() + ((Boolean.hashCode(false) + ((Integer.hashCode(this.f9373h) + ((this.f9372g.hashCode() + ((Boolean.hashCode(this.f9371f) + ((Integer.hashCode(this.f9370e) + (Float.hashCode(this.d) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ThemeBlurEffectParams(blurRadius=" + this.d + ", colorLayer1=" + this.f9370e + ", color1IsAttr=" + this.f9371f + ", blendModeLayer1=" + this.f9372g + ", colorLayer2=" + this.f9373h + ", color2IsAttr=false, blendModeLayer2=" + this.f9374i + ", themeAlpha=" + this.j + ')';
    }
}
