package com.oplus.systemui.plugins.shared.template.section.entity;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.r8.C0057b4;
import com.oplus.systemui.plugins.r8.C0107cq;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.r8.Nf;
import com.oplus.systemui.plugins.shared.data.model.LACardSectionStyle;
import com.oplus.systemui.plugins.shared.template.component.view.ContentSwitchView;
import com.oplus.systemui.plugins.shared.template.component.view.CustomLottieView;
import com.oplus.systemui.plugins.shared.template.component.view.IconLabelView;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class s extends x {
    public static final C0057b4 H = new C0057b4(2);
    public final com.oplus.systemui.plugins.shared.template.component.module.i A;
    public final com.oplus.systemui.plugins.shared.template.component.module.i B;
    public final com.oplus.systemui.plugins.shared.template.component.module.n C;
    public final com.oplus.systemui.plugins.shared.template.component.module.n D;
    public final com.oplus.systemui.plugins.shared.template.component.module.n E;
    public final LACardSectionStyle F;
    public final com.oplus.systemui.plugins.shared.template.component.view.b G;
    public final Context k;
    public final com.oplus.systemui.plugins.shared.template.section.viewmodel.a l;
    public final ViewGroup m;
    public com.oplus.systemui.plugins.shared.template.common.a n;
    public final ViewGroup o;
    public final ViewGroup p;
    public final ViewGroup q;
    public final ViewGroup r;
    public final CustomLottieView s;
    public final CustomLottieView t;
    public final InterfaceC0206ge u;
    public final InterfaceC0206ge v;
    public final InterfaceC0206ge w;
    public final com.oplus.systemui.plugins.shared.template.component.module.p x;
    public final com.oplus.systemui.plugins.shared.template.component.module.p y;
    public final com.oplus.systemui.plugins.shared.template.component.module.i z;

    public s(Context context, com.oplus.systemui.plugins.shared.template.section.viewmodel.a vm, ViewGroup containerView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        this.k = context;
        this.l = vm;
        this.m = containerView;
        View viewFindViewById = containerView.findViewById(R.id.title_line);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.o = (ViewGroup) viewFindViewById;
        View viewFindViewById2 = containerView.findViewById(R.id.title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        ContentSwitchView contentSwitchView = (ContentSwitchView) viewFindViewById2;
        View viewFindViewById3 = containerView.findViewById(R.id.content_line);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.p = (ViewGroup) viewFindViewById3;
        View viewFindViewById4 = containerView.findViewById(R.id.sub_content_line);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.q = (ViewGroup) viewFindViewById4;
        View viewFindViewById5 = containerView.findViewById(R.id.icon_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.r = (ViewGroup) viewFindViewById5;
        View viewFindViewById6 = containerView.findViewById(R.id.img_primary);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        CustomLottieView customLottieView = (CustomLottieView) viewFindViewById6;
        this.s = customLottieView;
        View viewFindViewById7 = containerView.findViewById(R.id.img_secondary);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        CustomLottieView customLottieView2 = (CustomLottieView) viewFindViewById7;
        this.t = customLottieView2;
        final int i = 0;
        this.u = kotlin.a.b(new Function0(this) { // from class: com.oplus.systemui.plugins.shared.template.section.entity.o
            public final /* synthetic */ s c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i) {
                    case 0:
                        com.oplus.systemui.plugins.shared.template.animator.transition.c cVar = new com.oplus.systemui.plugins.shared.template.animator.transition.c(this.c.o);
                        cVar.b();
                        cVar.c(s.H);
                        return cVar;
                    case 1:
                        com.oplus.systemui.plugins.shared.template.animator.transition.c cVar2 = new com.oplus.systemui.plugins.shared.template.animator.transition.c(this.c.p);
                        cVar2.b();
                        cVar2.c(s.H);
                        return cVar2;
                    default:
                        com.oplus.systemui.plugins.shared.template.animator.transition.c cVar3 = new com.oplus.systemui.plugins.shared.template.animator.transition.c(this.c.q);
                        cVar3.b();
                        cVar3.c(s.H);
                        return cVar3;
                }
            }
        });
        final int i2 = 1;
        this.v = kotlin.a.b(new Function0(this) { // from class: com.oplus.systemui.plugins.shared.template.section.entity.o
            public final /* synthetic */ s c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        com.oplus.systemui.plugins.shared.template.animator.transition.c cVar = new com.oplus.systemui.plugins.shared.template.animator.transition.c(this.c.o);
                        cVar.b();
                        cVar.c(s.H);
                        return cVar;
                    case 1:
                        com.oplus.systemui.plugins.shared.template.animator.transition.c cVar2 = new com.oplus.systemui.plugins.shared.template.animator.transition.c(this.c.p);
                        cVar2.b();
                        cVar2.c(s.H);
                        return cVar2;
                    default:
                        com.oplus.systemui.plugins.shared.template.animator.transition.c cVar3 = new com.oplus.systemui.plugins.shared.template.animator.transition.c(this.c.q);
                        cVar3.b();
                        cVar3.c(s.H);
                        return cVar3;
                }
            }
        });
        final int i3 = 2;
        this.w = kotlin.a.b(new Function0(this) { // from class: com.oplus.systemui.plugins.shared.template.section.entity.o
            public final /* synthetic */ s c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i3) {
                    case 0:
                        com.oplus.systemui.plugins.shared.template.animator.transition.c cVar = new com.oplus.systemui.plugins.shared.template.animator.transition.c(this.c.o);
                        cVar.b();
                        cVar.c(s.H);
                        return cVar;
                    case 1:
                        com.oplus.systemui.plugins.shared.template.animator.transition.c cVar2 = new com.oplus.systemui.plugins.shared.template.animator.transition.c(this.c.p);
                        cVar2.b();
                        cVar2.c(s.H);
                        return cVar2;
                    default:
                        com.oplus.systemui.plugins.shared.template.animator.transition.c cVar3 = new com.oplus.systemui.plugins.shared.template.animator.transition.c(this.c.q);
                        cVar3.b();
                        cVar3.c(s.H);
                        return cVar3;
                }
            }
        });
        this.x = new com.oplus.systemui.plugins.shared.template.component.module.p(context, containerView, customLottieView, vm.c(), "pic");
        this.y = new com.oplus.systemui.plugins.shared.template.component.module.p(context, containerView, customLottieView2, vm.c(), "mark");
        this.z = new com.oplus.systemui.plugins.shared.template.component.module.i(context, containerView, contentSwitchView, vm.c(), "title");
        View viewFindViewById8 = containerView.findViewById(R.id.content_primary);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.A = new com.oplus.systemui.plugins.shared.template.component.module.i(context, containerView, (ContentSwitchView) viewFindViewById8, vm.c(), "content");
        View viewFindViewById9 = containerView.findViewById(R.id.content_secondary);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.B = new com.oplus.systemui.plugins.shared.template.component.module.i(context, containerView, (ContentSwitchView) viewFindViewById9, vm.c(), "subContent");
        View viewFindViewById10 = containerView.findViewById(R.id.label_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        this.C = new com.oplus.systemui.plugins.shared.template.component.module.n(context, containerView, (IconLabelView) viewFindViewById10, vm.c(), "titleLabel");
        View viewFindViewById11 = containerView.findViewById(R.id.label_content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
        this.D = new com.oplus.systemui.plugins.shared.template.component.module.n(context, containerView, (IconLabelView) viewFindViewById11, vm.c(), "contentLabel");
        View viewFindViewById12 = containerView.findViewById(R.id.label_secondary);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
        this.E = new com.oplus.systemui.plugins.shared.template.component.module.n(context, containerView, (IconLabelView) viewFindViewById12, vm.c(), "subContentLabel");
        this.F = LACardSectionStyle.c;
        this.G = new com.oplus.systemui.plugins.shared.template.component.view.b(3, this);
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.entity.w
    public final Object a() {
        return this.F;
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.entity.x, com.oplus.systemui.plugins.shared.template.section.entity.d, com.oplus.systemui.plugins.shared.template.section.entity.w
    public final com.oplus.systemui.plugins.shared.template.common.a b() {
        super.b();
        if (com.oplus.systemui.plugins.common.util.o.u(this.k)) {
            InterfaceC0206ge interfaceC0206ge = this.u;
            ((com.oplus.systemui.plugins.shared.template.animator.transition.c) interfaceC0206ge.getValue()).a();
            com.oplus.systemui.plugins.shared.template.animator.transition.c cVar = (com.oplus.systemui.plugins.shared.template.animator.transition.c) interfaceC0206ge.getValue();
            p listener = new p(this);
            cVar.getClass();
            Intrinsics.checkNotNullParameter(listener, "listener");
            cVar.c = listener;
            InterfaceC0206ge interfaceC0206ge2 = this.v;
            ((com.oplus.systemui.plugins.shared.template.animator.transition.c) interfaceC0206ge2.getValue()).a();
            com.oplus.systemui.plugins.shared.template.animator.transition.c cVar2 = (com.oplus.systemui.plugins.shared.template.animator.transition.c) interfaceC0206ge2.getValue();
            q listener2 = new q(this);
            cVar2.getClass();
            Intrinsics.checkNotNullParameter(listener2, "listener");
            cVar2.c = listener2;
            InterfaceC0206ge interfaceC0206ge3 = this.w;
            ((com.oplus.systemui.plugins.shared.template.animator.transition.c) interfaceC0206ge3.getValue()).a();
            com.oplus.systemui.plugins.shared.template.animator.transition.c cVar3 = (com.oplus.systemui.plugins.shared.template.animator.transition.c) interfaceC0206ge3.getValue();
            r listener3 = new r(this);
            cVar3.getClass();
            Intrinsics.checkNotNullParameter(listener3, "listener");
            cVar3.c = listener3;
        }
        this.x.d.setOnClickListener(this.G);
        com.oplus.systemui.plugins.shared.template.common.a aVarA = com.oplus.systemui.plugins.shared.template.common.b.a(this.m, Nf.a.e, new CardNormalSection$bind$4(this, null));
        this.n = aVarA;
        return aVarA;
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.entity.w
    public final com.oplus.systemui.plugins.shared.template.section.viewmodel.a c() {
        return this.l;
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.entity.x, com.oplus.systemui.plugins.shared.template.section.entity.d, com.oplus.systemui.plugins.shared.template.section.entity.w
    public final void dispose() {
        super.dispose();
        ((com.oplus.systemui.plugins.shared.template.animator.transition.c) this.u.getValue()).d();
        ((com.oplus.systemui.plugins.shared.template.animator.transition.c) this.v.getValue()).d();
        ((com.oplus.systemui.plugins.shared.template.animator.transition.c) this.w.getValue()).d();
        com.oplus.systemui.plugins.shared.template.common.a aVar = this.n;
        if (aVar != null) {
            aVar.dispose();
        }
        this.n = null;
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.entity.d, com.oplus.systemui.plugins.shared.template.section.entity.w
    public final void f() {
        Object next;
        super.f();
        Object obj = null;
        q(null);
        ViewGroup viewGroup = this.p;
        C0107cq c0107cq = new C0107cq(viewGroup);
        do {
            if (!c0107cq.hasNext()) {
                next = null;
                break;
            }
            next = c0107cq.next();
        } while (((View) next).getVisibility() != 0);
        if (next == null) {
            viewGroup.setVisibility(8);
        } else {
            viewGroup.setVisibility(0);
        }
        ViewGroup viewGroup2 = this.q;
        C0107cq c0107cq2 = new C0107cq(viewGroup2);
        while (c0107cq2.hasNext()) {
            Object next2 = c0107cq2.next();
            if (((View) next2).getVisibility() == 0) {
                obj = next2;
                break;
            }
        }
        if (obj == null) {
            viewGroup2.setVisibility(8);
        } else {
            viewGroup2.setVisibility(0);
        }
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.entity.d, com.oplus.systemui.plugins.shared.template.section.entity.w
    public final Map g() {
        com.oplus.systemui.plugins.shared.template.component.module.p pVar = this.x;
        Pair pair = new Pair(pVar.f, pVar);
        com.oplus.systemui.plugins.shared.template.component.module.p pVar2 = this.y;
        Pair pair2 = new Pair(pVar2.f, pVar2);
        com.oplus.systemui.plugins.shared.template.component.module.i iVar = this.z;
        Pair pair3 = new Pair(iVar.f, iVar);
        com.oplus.systemui.plugins.shared.template.component.module.i iVar2 = this.A;
        Pair pair4 = new Pair(iVar2.f, iVar2);
        com.oplus.systemui.plugins.shared.template.component.module.i iVar3 = this.B;
        Pair pair5 = new Pair(iVar3.f, iVar3);
        com.oplus.systemui.plugins.shared.template.component.module.n nVar = this.C;
        Pair pair6 = new Pair(nVar.f, nVar);
        com.oplus.systemui.plugins.shared.template.component.module.n nVar2 = this.D;
        Pair pair7 = new Pair(nVar2.f, nVar2);
        com.oplus.systemui.plugins.shared.template.component.module.n nVar3 = this.E;
        return kotlin.collections.a.J(pair, pair2, pair3, pair4, pair5, pair6, pair7, new Pair(nVar3.f, nVar3));
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.entity.w
    public final ViewGroup h() {
        return this.m;
    }

    public final void q(Boolean bool) {
        boolean zBooleanValue;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = this.s.getVisibility() == 0 || this.t.getVisibility() == 0;
        }
        this.r.setVisibility(zBooleanValue ? 0 : 8);
    }
}
