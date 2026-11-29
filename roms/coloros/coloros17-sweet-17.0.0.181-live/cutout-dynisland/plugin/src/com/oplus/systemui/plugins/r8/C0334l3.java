package com.oplus.systemui.plugins.r8;

import android.graphics.Canvas;
import android.graphics.Rect;
import com.coui.appcompat.seekbar.effect.DrawPhase;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.l3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0334l3 implements InterfaceC0176fc {
    public final com.coui.appcompat.seekbar.a a;
    public boolean b;
    public final Rect c;
    public float d;

    public C0334l3(com.coui.appcompat.seekbar.a hostView) {
        Intrinsics.checkNotNullParameter(hostView, "hostView");
        this.a = hostView;
        this.c = new Rect();
        this.d = -1.0f;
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
        return this.b;
    }
}
