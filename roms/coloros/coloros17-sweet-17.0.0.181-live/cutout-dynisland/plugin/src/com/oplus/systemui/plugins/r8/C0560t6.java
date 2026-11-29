package com.oplus.systemui.plugins.r8;

import com.oplus.systemui.plugins.seedling.animatorscenes.InterfaceC0750a0;
import com.oplus.systemui.plugins.seedling.capsule.data.model.CapsuleSizeChangeAnimationSegment;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleContainer;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleView;
import com.oplus.systemui.plugins.seedling.plugin.process.StatusBarAnimationType;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.t6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0560t6 implements InterfaceC0750a0 {
    public boolean b;
    public Object c;
    public Object d;
    public Object e;

    public int[] a() {
        synchronized (this) {
            try {
                if (!this.b) {
                    return null;
                }
                int length = ((long[]) this.c).length;
                for (int i = 0; i < length; i++) {
                    int i2 = 1;
                    boolean z = ((long[]) this.c)[i] > 0;
                    boolean[] zArr = (boolean[]) this.d;
                    if (z != zArr[i]) {
                        int[] iArr = (int[]) this.e;
                        if (!z) {
                            i2 = 2;
                        }
                        iArr[i] = i2;
                    } else {
                        ((int[]) this.e)[i] = 0;
                    }
                    zArr[i] = z;
                }
                this.b = false;
                return (int[]) ((int[]) this.e).clone();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.InterfaceC0750a0
    public com.oplus.systemui.plugins.seedling.engine.animatorengine.h k() {
        com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
        com.oplus.systemui.plugins.seedling.capsule.data.model.c cVar = (com.oplus.systemui.plugins.seedling.capsule.data.model.c) this.e;
        ArrayList arrayList = cVar.d;
        CapsuleView capsuleView = (CapsuleView) this.d;
        CapsuleContainer capsuleContainer = (CapsuleContainer) this.c;
        com.oplus.systemui.plugins.seedling.capsule.animation.P p = new com.oplus.systemui.plugins.seedling.capsule.animation.P(capsuleContainer, capsuleView, cVar);
        int iD = ((CapsuleSizeChangeAnimationSegment) L6.b0(arrayList)).d();
        int iC = ((CapsuleSizeChangeAnimationSegment) L6.h0(arrayList)).c();
        long[] jArr = {300, 450};
        hVar.t(p).R(new com.oplus.systemui.plugins.seedling.capsule.animation.N(capsuleContainer, hVar.b, new com.oplus.systemui.plugins.seedling.capsule.animation.K(iC >= iD ? StatusBarAnimationType.EXPAND_OUT : StatusBarAnimationType.SHRINK_IN, jArr, F2.V(jArr), 0L), this.b, iC > iD ? capsuleContainer.getMeasuredWidth() : capsuleContainer.getMeasuredWidth() + (iC - iD)));
        return hVar;
    }
}
