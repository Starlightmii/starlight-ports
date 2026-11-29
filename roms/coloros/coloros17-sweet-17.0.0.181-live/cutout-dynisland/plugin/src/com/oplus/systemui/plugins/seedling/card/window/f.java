package com.oplus.systemui.plugins.seedling.card.window;

import android.content.Context;
import android.graphics.Rect;
import com.oplus.systemui.livealert.seedling.origin.z;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.R6;
import com.oplus.systemui.plugins.seedling.base.k;
import com.oplus.systemui.plugins.seedling.card.ui.model.n;
import com.oplus.systemui.plugins.seedling.card.ui.view.InstantContainer;
import java.util.LinkedList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class f extends k {
    public final InstantContainer r;
    public boolean s;
    public final LinkedList t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Context pluginContext, Context sysUiContext, InstantContainer instantContainer) {
        super(pluginContext, sysUiContext, instantContainer);
        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
        Intrinsics.checkNotNullParameter(sysUiContext, "sysUiContext");
        Intrinsics.checkNotNullParameter(instantContainer, "instantContainer");
        this.r = instantContainer;
        this.t = new LinkedList();
    }

    public static /* synthetic */ void o(f fVar, n nVar, int i) {
        fVar.n(nVar, (i & 2) == 0, true);
    }

    @Override // com.oplus.systemui.plugins.seedling.base.k
    public final void f(int i, Rect absoluteRect, Rect seedlingRect) {
        Intrinsics.checkNotNullParameter(absoluteRect, "holeRect");
        Intrinsics.checkNotNullParameter(seedlingRect, "seedlingRect");
        if (!seedlingRect.contains(absoluteRect) || i < seedlingRect.bottom) {
            o.B("CapsuleCard", "InstantContainerViewController", "onPositionChanged: sbHeight=" + i + " seedling(" + seedlingRect + ") is not contains hole(" + absoluteRect + ")!", 8);
        }
        int iHeight = seedlingRect.height();
        InstantContainer instantContainer = this.r;
        int i2 = instantContainer.d;
        if (i2 != iHeight) {
            o.t("CapsuleCard", "InstantContainer", AbstractC0517rj.g(i2, iHeight, "onMaxHeightChanged:", " "));
            instantContainer.d = iHeight;
            n nVar = instantContainer.n;
            if (nVar != null) {
                nVar.e.j(nVar.c, iHeight);
            }
        }
        int i3 = absoluteRect.left;
        int i4 = absoluteRect.top;
        int i5 = seedlingRect.top;
        Rect rect = new Rect(i3, i4 - i5, absoluteRect.right, absoluteRect.bottom - i5);
        Intrinsics.checkNotNullParameter(rect, "rect");
        Intrinsics.checkNotNullParameter(absoluteRect, "absoluteRect");
        o.t("CapsuleCard", "InstantContainer", "onCutoutChanged: " + instantContainer.n + ", " + rect + " " + absoluteRect);
        int i6 = absoluteRect.top - rect.top;
        Rect rect2 = instantContainer.c;
        int i7 = rect2.top;
        Rect rect3 = instantContainer.b;
        boolean z = i6 != i7 - rect3.top;
        if (!Intrinsics.areEqual(absoluteRect, rect2)) {
            rect2.set(absoluteRect);
        }
        if (!Intrinsics.areEqual(rect, rect3) && rect.left != 0) {
            rect3.set(rect);
            n nVar2 = instantContainer.n;
            if (nVar2 != null) {
                nVar2.e.c(rect3.width(), nVar2.c);
            }
            n nVar3 = instantContainer.n;
            if (nVar3 != null) {
                nVar3.e.b(nVar3.c, rect);
            }
        }
        if (z) {
            instantContainer.s();
        }
    }

    public final void j() {
        o(this, null, 6);
    }

    public final void k(Function0 done) {
        Intrinsics.checkNotNullParameter(done, "done");
        this.t.add(done);
        if (this.s) {
            return;
        }
        this.s = true;
        R6 block = new R6(4);
        Intrinsics.checkNotNullParameter(block, "block");
        com.oplus.systemui.plugins.seedling.engine.utils.a aVar = new com.oplus.systemui.plugins.seedling.engine.utils.a(new z(10, block, this.r));
        final int i = 0;
        Function1 block2 = new Function1(this) { // from class: com.oplus.systemui.plugins.seedling.card.window.e
            public final /* synthetic */ f c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                com.oplus.systemui.plugins.seedling.engine.utils.a it = (com.oplus.systemui.plugins.seedling.engine.utils.a) obj;
                switch (i) {
                    case 0:
                        Intrinsics.checkNotNullParameter(it, "it");
                        f fVar = this.c;
                        fVar.m();
                        fVar.l();
                        break;
                    default:
                        Intrinsics.checkNotNullParameter(it, "it");
                        o.B("CapsuleCard", "InstantContainerViewController", "requestAnimation timeout!", 8);
                        f fVar2 = this.c;
                        fVar2.m();
                        fVar2.l();
                        break;
                }
                return Unit.a;
            }
        };
        Intrinsics.checkNotNullParameter(block2, "block");
        aVar.b = block2;
        final int i2 = 1;
        Function1 block3 = new Function1(this) { // from class: com.oplus.systemui.plugins.seedling.card.window.e
            public final /* synthetic */ f c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                com.oplus.systemui.plugins.seedling.engine.utils.a it = (com.oplus.systemui.plugins.seedling.engine.utils.a) obj;
                switch (i2) {
                    case 0:
                        Intrinsics.checkNotNullParameter(it, "it");
                        f fVar = this.c;
                        fVar.m();
                        fVar.l();
                        break;
                    default:
                        Intrinsics.checkNotNullParameter(it, "it");
                        o.B("CapsuleCard", "InstantContainerViewController", "requestAnimation timeout!", 8);
                        f fVar2 = this.c;
                        fVar2.m();
                        fVar2.l();
                        break;
                }
                return Unit.a;
            }
        };
        Intrinsics.checkNotNullParameter(block3, "block");
        aVar.c = block3;
        aVar.b();
    }

    public final void l() {
        if (this.s) {
            this.s = false;
            LinkedList linkedList = this.t;
            LinkedList linkedList2 = new LinkedList(linkedList);
            linkedList.clear();
            while (!linkedList2.isEmpty()) {
                Function0 function0 = (Function0) linkedList2.poll();
                if (function0 != null) {
                    function0.invoke();
                }
            }
        }
    }

    public final void m() {
        this.r.setAlpha(0.0f);
    }

    public final void n(n nVar, boolean z, boolean z2) {
        StringBuilder sb = new StringBuilder("setInstantUiState: uiState: ");
        sb.append(nVar);
        sb.append(", instantContainer: ");
        InstantContainer instantContainer = this.r;
        sb.append(instantContainer);
        o.t("CapsuleCard", "InstantContainerViewController", sb.toString());
        instantContainer.k(nVar, z, z2);
    }
}
