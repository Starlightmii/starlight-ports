package i0;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public abstract class d1 extends c1 {
    public d1(i1 i1Var, WindowInsets windowInsets) {
        super(i1Var, windowInsets);
    }

    @Override // i0.g1
    public i1 a() {
        return i1.f(this.f6299c.consumeDisplayCutout(), null);
    }

    @Override // i0.g1
    public g e() {
        DisplayCutout displayCutout = this.f6299c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new g(displayCutout);
    }

    @Override // i0.g1
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d1) {
            return Objects.equals(this.f6299c, ((d1) obj).f6299c) && Objects.equals(null, null);
        }
        return false;
    }

    @Override // i0.g1
    public int hashCode() {
        return this.f6299c.hashCode();
    }
}
