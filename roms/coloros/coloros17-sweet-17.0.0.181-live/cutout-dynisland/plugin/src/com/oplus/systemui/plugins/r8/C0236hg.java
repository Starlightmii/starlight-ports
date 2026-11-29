package com.oplus.systemui.plugins.r8;

import android.view.CollapsibleActionView;
import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.hg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0236hg extends FrameLayout implements F6 {
    public final CollapsibleActionView b;

    /* JADX WARN: Multi-variable type inference failed */
    public C0236hg(View view) {
        super(view.getContext());
        this.b = (CollapsibleActionView) view;
        addView(view);
    }

    @Override // com.oplus.systemui.plugins.r8.F6
    public final void a() {
        this.b.onActionViewExpanded();
    }

    @Override // com.oplus.systemui.plugins.r8.F6
    public final void d() {
        this.b.onActionViewCollapsed();
    }
}
