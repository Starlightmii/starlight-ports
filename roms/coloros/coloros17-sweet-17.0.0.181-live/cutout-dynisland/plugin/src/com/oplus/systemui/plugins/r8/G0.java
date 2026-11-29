package com.oplus.systemui.plugins.r8;

import android.graphics.Canvas;
import com.coui.appcompat.seekbar.effect.DrawPhase;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class G0 implements M0 {
    public final ArrayList a;

    public G0(ArrayList arrayList) {
        this.a = arrayList;
    }

    @Override // com.oplus.systemui.plugins.r8.M0
    public V2 a() {
        ArrayList arrayList = this.a;
        return ((Xd) arrayList.get(0)).c() ? new Fb(arrayList, 1) : new C0182fi(arrayList);
    }

    @Override // com.oplus.systemui.plugins.r8.M0
    public List b() {
        return this.a;
    }

    @Override // com.oplus.systemui.plugins.r8.M0
    public boolean c() {
        ArrayList arrayList = this.a;
        return arrayList.size() == 1 && ((Xd) arrayList.get(0)).c();
    }

    public void d(Canvas canvas, C0241hl state, float f, DrawPhase phase) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(phase, "phase");
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            InterfaceC0176fc interfaceC0176fc = (InterfaceC0176fc) obj;
            if (interfaceC0176fc.isEnabled() && interfaceC0176fc.a() == phase) {
                interfaceC0176fc.b(canvas, state);
            }
        }
    }

    public G0() {
        this.a = new ArrayList();
    }
}
