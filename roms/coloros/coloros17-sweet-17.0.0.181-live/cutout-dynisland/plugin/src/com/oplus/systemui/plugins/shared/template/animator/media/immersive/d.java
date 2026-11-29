package com.oplus.systemui.plugins.shared.template.animator.media.immersive;

import com.oplus.systemui.plugins.r8.C0086c5;
import com.oplus.systemui.plugins.r8.Z3;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Z3 {
    public final /* synthetic */ e a;
    public final /* synthetic */ C0086c5 b;

    public d(e eVar, C0086c5 c0086c5) {
        this.a = eVar;
        this.b = c0086c5;
    }

    @Override // com.oplus.systemui.plugins.r8.Z3
    public final void a(float f) {
        e eVar = this.a;
        if (!eVar.l) {
            eVar.l = true;
            eVar.k();
        }
        ArrayList arrayList = this.b.o;
        int iIndexOf = arrayList.indexOf(this);
        if (iIndexOf >= 0) {
            arrayList.set(iIndexOf, null);
        }
    }
}
