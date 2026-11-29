package com.oplus.systemui.plugins.shared.template.section.entity;

import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.oplus.systemui.plugins.r8.C0589u7;
import com.oplus.systemui.plugins.r8.Nf;
import com.oplus.systemui.plugins.r8.R8;
import com.oplus.systemui.plugins.shared.data.model.LayoutAlign;
import com.oplus.systemui.plugins.shared.template.component.model.C0846b;
import com.oplus.systemui.plugins.shared.template.component.model.C0853i;
import com.oplus.systemui.plugins.shared.template.component.model.C0854j;
import com.oplus.systemui.plugins.shared.template.component.model.C0855k;
import com.oplus.systemui.plugins.shared.template.component.model.InterfaceC0852h;
import com.oplus.systemui.plugins.shared.template.component.model.InterfaceC0856l;
import com.oplus.systemui.plugins.shared.template.component.module.AbstractC0863a;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class d implements w {
    public com.oplus.systemui.plugins.shared.template.common.a a;
    public com.oplus.systemui.plugins.shared.template.page.entity.i b;
    public final Map c = kotlin.collections.a.E();

    @Override // com.oplus.systemui.plugins.shared.template.section.entity.w
    public com.oplus.systemui.plugins.shared.template.common.a b() {
        com.oplus.systemui.plugins.common.util.o.t("Template", "AbstractSection", "section bind, " + this + ", " + g());
        ViewGroup viewGroupH = h();
        R8 r8 = R8.a;
        com.oplus.systemui.plugins.shared.template.common.a aVarA = com.oplus.systemui.plugins.shared.template.common.b.a(viewGroupH, Nf.a.e, new AbstractSection$bind$1(this, null));
        this.a = aVarA;
        return aVarA;
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.entity.w
    public void dispose() {
        com.oplus.systemui.plugins.shared.template.common.a aVar = this.a;
        if (aVar != null) {
            aVar.dispose();
        }
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.entity.w
    public void f() {
        for (Map.Entry entry : g().entrySet()) {
            ((AbstractC0863a) entry.getValue()).m(((Boolean) c().g().getValue()).booleanValue());
            com.oplus.systemui.plugins.shared.template.component.model.v model = c().n(((AbstractC0863a) entry.getValue()).j(), ((AbstractC0863a) entry.getValue()).k());
            com.oplus.systemui.plugins.common.util.o.t("Template", "AbstractSection", "section-inflate, " + this + ", " + model);
            if (model != null) {
                ((AbstractC0863a) entry.getValue()).n();
                AbstractC0863a abstractC0863a = (AbstractC0863a) entry.getValue();
                abstractC0863a.getClass();
                Intrinsics.checkNotNullParameter(model, "model");
                abstractC0863a.b(model);
            } else {
                ((AbstractC0863a) entry.getValue()).l();
            }
        }
        j((InterfaceC0856l) c().m().getValue());
        k((LayoutAlign) c().i().getValue());
        l((Map) c().d().getValue());
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.entity.w
    public Map g() {
        return this.c;
    }

    public final void j(InterfaceC0856l interfaceC0856l) {
        ViewParent parent = h().getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.setBackground(null);
        }
        if (interfaceC0856l instanceof C0854j) {
            if (viewGroup != null) {
                viewGroup.setBackgroundColor(((C0854j) interfaceC0856l).a);
                return;
            }
            return;
        }
        if (interfaceC0856l instanceof C0855k) {
            if (viewGroup != null) {
                viewGroup.setBackground(com.heytap.log.core.bean.b.L(((C0855k) interfaceC0856l).a));
            }
        } else {
            if (interfaceC0856l instanceof C0853i) {
                InterfaceC0852h interfaceC0852h = ((C0853i) interfaceC0856l).a;
                if (!(interfaceC0852h instanceof C0846b) || viewGroup == null) {
                    return;
                }
                viewGroup.setBackground(com.heytap.log.core.bean.b.L(((C0846b) interfaceC0852h).a));
                return;
            }
            if (interfaceC0856l != null) {
                throw new NoWhenBranchMatchedException();
            }
            if (viewGroup != null) {
                viewGroup.setBackground(null);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00b6  */
    public final void k(LayoutAlign layoutAlign) {
        int i;
        ViewGroup.LayoutParams layoutParams = h().getLayoutParams();
        if (!(layoutParams instanceof C0589u7)) {
            boolean z = layoutParams instanceof FrameLayout.LayoutParams;
            if (z || (layoutParams instanceof LinearLayout.LayoutParams)) {
                int iOrdinal = layoutAlign.ordinal();
                if (iOrdinal == 0) {
                    i = 48;
                } else if (iOrdinal == 1) {
                    i = 16;
                } else if (iOrdinal == 2) {
                    i = 48;
                } else {
                    if (iOrdinal != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    i = 80;
                }
                if (z) {
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                    layoutParams2.gravity = i | (layoutParams2.gravity & 7);
                } else {
                    if (!(layoutParams instanceof LinearLayout.LayoutParams)) {
                        return;
                    }
                    LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) layoutParams;
                    layoutParams3.gravity = i | (layoutParams3.gravity & 7);
                }
                h().setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        int iOrdinal2 = layoutAlign.ordinal();
        if (iOrdinal2 == 0) {
            ViewGroup.LayoutParams layoutParams4 = h().getLayoutParams();
            Intrinsics.checkNotNull(layoutParams4, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            C0589u7 c0589u7 = (C0589u7) layoutParams4;
            c0589u7.h = -1;
            c0589u7.k = -1;
            c0589u7.A = 0.0f;
            h().setLayoutParams(c0589u7);
            return;
        }
        if (iOrdinal2 == 1) {
            ViewGroup.LayoutParams layoutParams5 = h().getLayoutParams();
            Intrinsics.checkNotNull(layoutParams5, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            C0589u7 c0589u8 = (C0589u7) layoutParams5;
            c0589u8.h = 0;
            c0589u8.k = 0;
            c0589u8.A = 0.5f;
            h().setLayoutParams(c0589u8);
            return;
        }
        if (iOrdinal2 == 2) {
            ViewGroup.LayoutParams layoutParams6 = h().getLayoutParams();
            Intrinsics.checkNotNull(layoutParams6, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            C0589u7 c0589u9 = (C0589u7) layoutParams6;
            c0589u9.h = 0;
            c0589u9.k = -1;
            c0589u9.A = 0.0f;
            h().setLayoutParams(c0589u9);
            return;
        }
        if (iOrdinal2 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        ViewGroup.LayoutParams layoutParams7 = h().getLayoutParams();
        Intrinsics.checkNotNull(layoutParams7, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        C0589u7 c0589u10 = (C0589u7) layoutParams7;
        c0589u10.h = -1;
        c0589u10.k = 0;
        c0589u10.A = 1.0f;
        h().setLayoutParams(c0589u10);
    }

    public void l(Map posMap) {
        Intrinsics.checkNotNullParameter(posMap, "posMap");
    }
}
