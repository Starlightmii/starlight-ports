package androidx.core.view;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public abstract class i1 extends h1 {
    public i1(n1 n1Var, WindowInsets windowInsets) {
        super(n1Var, windowInsets);
    }

    @Override // androidx.core.view.l1
    public n1 a() {
        return n1.f(this.c.consumeDisplayCutout(), null);
    }

    @Override // androidx.core.view.l1
    public g e() {
        DisplayCutout displayCutout = this.c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new g(displayCutout);
    }

    @Override // androidx.core.view.l1
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof i1) {
            return Objects.equals(this.c, ((i1) obj).c) && Objects.equals(null, null);
        }
        return false;
    }

    @Override // androidx.core.view.l1
    public int hashCode() {
        return this.c.hashCode();
    }
}
