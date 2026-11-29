package com.oplus.systemui.plugins.r8;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Sq extends Rq {
    public Sq(Wq wq, WindowInsets windowInsets) {
        super(wq, windowInsets);
    }

    @Override // com.oplus.systemui.plugins.r8.Vq
    public Wq a() {
        return Wq.b(this.c.consumeDisplayCutout(), null);
    }

    @Override // com.oplus.systemui.plugins.r8.Vq
    public T8 e() {
        DisplayCutout displayCutout = this.c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new T8(displayCutout);
    }

    @Override // com.oplus.systemui.plugins.r8.Vq
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Sq) {
            return Objects.equals(this.c, ((Sq) obj).c) && Objects.equals(null, null);
        }
        return false;
    }

    @Override // com.oplus.systemui.plugins.r8.Vq
    public int hashCode() {
        return this.c.hashCode();
    }
}
