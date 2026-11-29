package com.oplus.systemui.plugins.shared.template.component.media.animator;

import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.r8.AbstractC0383mo;
import com.oplus.systemui.plugins.r8.AbstractC0411no;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class d extends AbstractC0411no {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ Function0 b;
    public final /* synthetic */ Function0 c;

    public d(boolean z, Function0 function0, Function0 function1) {
        this.a = z;
        this.b = function0;
        this.c = function1;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0411no, com.oplus.systemui.plugins.r8.InterfaceC0355lo
    public final void a(AbstractC0383mo transition) {
        Intrinsics.checkNotNullParameter(transition, "transition");
        o.d("Template", "MediaSectionAnimationBuild", "isEnter=" + this.a + "  onTransitionCancel transition=" + transition, null, 8);
        Function0 function0 = this.c;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0355lo
    public final void d(AbstractC0383mo transition) {
        Intrinsics.checkNotNullParameter(transition, "transition");
        o.d("Template", "MediaSectionAnimationBuild", "isEnter=" + this.a + " onTransitionEnd transition=" + transition, null, 8);
        Function0 function0 = this.c;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0411no, com.oplus.systemui.plugins.r8.InterfaceC0355lo
    public final void e(AbstractC0383mo transition) {
        Intrinsics.checkNotNullParameter(transition, "transition");
        o.d("Template", "MediaSectionAnimationBuild", "isEnter=" + this.a + " onTransitionStart transition=" + transition, null, 8);
        Function0 function0 = this.b;
        if (function0 != null) {
            function0.invoke();
        }
    }
}
