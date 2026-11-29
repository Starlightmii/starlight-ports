package com.oplus.systemui.plugins.shared.template.component.view.progressBar;

import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends a {
    public final boolean d;
    public final Drawable e;

    public b(float f, float f2, int i, boolean z, Drawable drawable) {
        super(i, f, f2);
        this.d = z;
        this.e = drawable;
    }

    public final String toString() {
        return "Point(start=" + this.a + ", end=" + this.b + ", color=" + this.c + ", faded=" + this.d + ", drawable=" + (this.e != null) + ")";
    }
}
