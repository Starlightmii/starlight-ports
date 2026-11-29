package com.oplus.systemui.plugins.r8;

import android.content.res.Resources;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class Sj {
    public final Resources a;
    public final Resources.Theme b;

    public Sj(Resources resources, Resources.Theme theme) {
        this.a = resources;
        this.b = theme;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && Sj.class == obj.getClass()) {
            Sj sj = (Sj) obj;
            if (this.a.equals(sj.a) && Objects.equals(this.b, sj.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }
}
