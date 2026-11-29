package u3;

import android.content.Context;
import android.graphics.BlendMode;
import android.graphics.Color;

/* JADX INFO: loaded from: classes.dex */
public final class b extends a {
    public final float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f9568e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final BlendMode f9569f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f9570g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final BlendMode f9571h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(float f2, String str, BlendMode blendMode, String str2, BlendMode blendMode2) {
        super(f2, blendMode, blendMode2);
        ka.i.e(blendMode, "blendModeLayer1");
        ka.i.e(blendMode2, "blendModeLayer2");
        this.d = f2;
        this.f9568e = str;
        this.f9569f = blendMode;
        this.f9570g = str2;
        this.f9571h = blendMode2;
    }

    @Override // u3.a
    public final int a(Context context) {
        return Color.parseColor(this.f9568e);
    }

    @Override // u3.a
    public final int b(Context context) {
        return Color.parseColor(this.f9570g);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Float.compare(this.d, bVar.d) == 0 && ka.i.a(this.f9568e, bVar.f9568e) && this.f9569f == bVar.f9569f && ka.i.a(this.f9570g, bVar.f9570g) && this.f9571h == bVar.f9571h;
    }

    public final int hashCode() {
        return this.f9571h.hashCode() + ((this.f9570g.hashCode() + ((this.f9569f.hashCode() + ((this.f9568e.hashCode() + (Float.hashCode(this.d) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "BlurEffectParams(blurRadius=" + this.d + ", colorLayer1=" + this.f9568e + ", blendModeLayer1=" + this.f9569f + ", colorLayer2=" + this.f9570g + ", blendModeLayer2=" + this.f9571h + ')';
    }
}
