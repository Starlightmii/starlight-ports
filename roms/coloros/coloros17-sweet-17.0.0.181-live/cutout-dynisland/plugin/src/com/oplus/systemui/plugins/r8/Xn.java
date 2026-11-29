package com.oplus.systemui.plugins.r8;

import android.content.Context;
import android.graphics.Canvas;
import com.coui.appcompat.seekbar.effect.DrawPhase;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class Xn implements InterfaceC0176fc {
    public final com.coui.appcompat.seekbar.a a;
    public final C0730z8 b;
    public Function1 c;
    public final C0587u5 d;

    public Xn(Context context, com.coui.appcompat.seekbar.a hostView) {
        E4 e4;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(hostView, "hostView");
        this.a = hostView;
        this.b = new C0730z8(2);
        C0587u5 c0587u5 = new C0587u5(context);
        G4 g4 = new G4(1, this);
        ArrayList arrayList = c0587u5.b;
        if (!arrayList.contains(g4)) {
            arrayList.add(g4);
        }
        c0587u5.j(true);
        c0587u5.k(true);
        ArrayList arrayList2 = c0587u5.a;
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                e4 = null;
                break;
            }
            Object obj = arrayList2.get(i2);
            i2++;
            InterfaceC0224h4 interfaceC0224h4 = (InterfaceC0224h4) obj;
            if (interfaceC0224h4 instanceof E4) {
                e4 = (E4) interfaceC0224h4;
                break;
            }
        }
        if (e4 == null) {
            c0587u5.a(new E4(c0587u5.i));
        }
        Float.isNaN(c0587u5.h);
        C0108d c0108d = new C0108d(4);
        c0108d.b |= 320;
        c0587u5.k = c0108d;
        c0587u5.j.b(c0108d, c0587u5.d, c0587u5.e);
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            InterfaceC0224h4 interfaceC0224h5 = (InterfaceC0224h4) obj2;
            if (interfaceC0224h5 != null) {
                int i3 = c0587u5.d;
                int i4 = c0587u5.e;
                AbstractC0335l4 abstractC0335l4 = (AbstractC0335l4) interfaceC0224h5;
                abstractC0335l4.g = i3;
                abstractC0335l4.h = i4;
                abstractC0335l4.f();
            }
        }
        int i5 = c0108d.b;
        if ((i5 & 8) != 0 || (i5 & 16) != 0 || (65536 & i5) != 0 || (i5 & 131072) != 0) {
            c0587u5.f.d = true;
            int i6 = i5 & 131072;
        }
        this.d = c0587u5;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0176fc
    public final DrawPhase a() {
        return DrawPhase.c;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0176fc
    public final void b(Canvas canvas, C0241hl state) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(state, "state");
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0176fc
    public final boolean isEnabled() {
        this.b.getClass();
        return true;
    }
}
