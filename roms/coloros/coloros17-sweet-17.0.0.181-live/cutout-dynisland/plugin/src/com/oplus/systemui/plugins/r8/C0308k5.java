package com.oplus.systemui.plugins.r8;

import android.graphics.drawable.LayerDrawable;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.k5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0308k5 extends LayerDrawable implements InterfaceC0538sc {
    public boolean b;

    @Override // android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public final int getOpacity() {
        return 0;
    }

    @Override // android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return true;
    }

    @Override // android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        boolean z = false;
        for (int i : iArr) {
            if (i == 16842910) {
                z = true;
                break;
            }
        }
        if (z != this.b) {
            this.b = z;
            if (!z) {
                reset();
            }
        }
        return super.onStateChange(iArr);
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0538sc
    public final void reset() {
        for (int i = 0; i < getNumberOfLayers(); i++) {
            Object drawable = getDrawable(i);
            if (drawable instanceof InterfaceC0538sc) {
                ((InterfaceC0538sc) drawable).reset();
            }
        }
    }
}
