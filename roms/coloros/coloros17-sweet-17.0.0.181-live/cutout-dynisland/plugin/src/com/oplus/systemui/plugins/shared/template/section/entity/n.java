package com.oplus.systemui.plugins.shared.template.section.entity;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.shared.data.model.LACardSectionStyle;
import com.oplus.systemui.plugins.shared.template.component.model.PositionEnum;
import com.oplus.systemui.plugins.shared.template.component.module.AbstractC0863a;
import com.oplus.systemui.plugins.shared.template.component.view.ContentSwitchView;
import com.oplus.systemui.plugins.shared.template.component.view.CustomLottieView;
import com.oplus.systemui.plugins.shared.template.component.view.CustomProgressBarView;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class n extends x {
    public final /* synthetic */ int k;
    public final com.oplus.systemui.plugins.shared.template.section.viewmodel.a l;
    public final ViewGroup m;
    public final com.oplus.systemui.plugins.shared.template.component.module.i n;
    public final com.oplus.systemui.plugins.shared.template.component.module.i o;
    public final com.oplus.systemui.plugins.shared.template.component.module.i p;
    public final Object q;
    public final AbstractC0863a r;
    public final AbstractC0863a s;

    public n(Context context, com.oplus.systemui.plugins.shared.template.section.viewmodel.a vm, ViewGroup containerView, int i) {
        this.k = i;
        switch (i) {
            case 1:
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(vm, "vm");
                Intrinsics.checkNotNullParameter(containerView, "containerView");
                this.l = vm;
                this.m = containerView;
                this.q = LACardSectionStyle.l;
                View viewFindViewById = containerView.findViewById(R.id.img_primary);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                this.r = new com.oplus.systemui.plugins.shared.template.component.module.p(context, containerView, (CustomLottieView) viewFindViewById, vm.c(), "pic");
                View viewFindViewById2 = containerView.findViewById(R.id.title);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
                this.n = new com.oplus.systemui.plugins.shared.template.component.module.i(context, containerView, (ContentSwitchView) viewFindViewById2, vm.c(), "title");
                View viewFindViewById3 = containerView.findViewById(R.id.content_primary);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
                this.o = new com.oplus.systemui.plugins.shared.template.component.module.i(context, containerView, (ContentSwitchView) viewFindViewById3, vm.c(), "content");
                View viewFindViewById4 = containerView.findViewById(R.id.content_secondary);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
                this.p = new com.oplus.systemui.plugins.shared.template.component.module.i(context, containerView, (ContentSwitchView) viewFindViewById4, vm.c(), "subContent");
                View viewFindViewById5 = containerView.findViewById(R.id.custom_progress_bar_view);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
                this.s = new com.oplus.systemui.plugins.shared.template.component.module.u(context, containerView, (CustomProgressBarView) viewFindViewById5, vm.g(), true);
                break;
            default:
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(vm, "vm");
                Intrinsics.checkNotNullParameter(containerView, "containerView");
                this.l = vm;
                this.m = containerView;
                View viewFindViewById6 = containerView.findViewById(R.id.title_left);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
                this.n = new com.oplus.systemui.plugins.shared.template.component.module.i(context, containerView, (ContentSwitchView) viewFindViewById6, vm.c(), "titleLeft");
                View viewFindViewById7 = containerView.findViewById(R.id.content_left);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
                this.o = new com.oplus.systemui.plugins.shared.template.component.module.i(context, containerView, (ContentSwitchView) viewFindViewById7, vm.c(), "contentLeft");
                View viewFindViewById8 = containerView.findViewById(R.id.title_center);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
                this.p = new com.oplus.systemui.plugins.shared.template.component.module.i(context, containerView, (ContentSwitchView) viewFindViewById8, vm.c(), "titleCenter");
                View viewFindViewById9 = containerView.findViewById(R.id.content_center);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
                this.q = new com.oplus.systemui.plugins.shared.template.component.module.i(context, containerView, (ContentSwitchView) viewFindViewById9, vm.c(), "contentCenter");
                View viewFindViewById10 = containerView.findViewById(R.id.title_right);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
                this.r = new com.oplus.systemui.plugins.shared.template.component.module.i(context, containerView, (ContentSwitchView) viewFindViewById10, vm.c(), "titleRight");
                View viewFindViewById11 = containerView.findViewById(R.id.content_right);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
                this.s = new com.oplus.systemui.plugins.shared.template.component.module.i(context, containerView, (ContentSwitchView) viewFindViewById11, vm.c(), "contentRight");
                break;
        }
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.entity.w
    public final Object a() {
        switch (this.k) {
            case 0:
                return LACardSectionStyle.h;
            default:
                return (LACardSectionStyle) this.q;
        }
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.entity.w
    public final com.oplus.systemui.plugins.shared.template.section.viewmodel.a c() {
        switch (this.k) {
            case 0:
                break;
        }
        return this.l;
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.entity.d, com.oplus.systemui.plugins.shared.template.section.entity.w
    public final Map g() {
        switch (this.k) {
            case 0:
                com.oplus.systemui.plugins.shared.template.component.module.i iVar = this.n;
                Pair pair = new Pair(iVar.f, iVar);
                com.oplus.systemui.plugins.shared.template.component.module.i iVar2 = this.o;
                Pair pair2 = new Pair(iVar2.f, iVar2);
                com.oplus.systemui.plugins.shared.template.component.module.i iVar3 = this.p;
                Pair pair3 = new Pair(iVar3.f, iVar3);
                com.oplus.systemui.plugins.shared.template.component.module.i iVar4 = (com.oplus.systemui.plugins.shared.template.component.module.i) this.q;
                Pair pair4 = new Pair(iVar4.f, iVar4);
                com.oplus.systemui.plugins.shared.template.component.module.i iVar5 = (com.oplus.systemui.plugins.shared.template.component.module.i) this.r;
                Pair pair5 = new Pair(iVar5.f, iVar5);
                com.oplus.systemui.plugins.shared.template.component.module.i iVar6 = (com.oplus.systemui.plugins.shared.template.component.module.i) this.s;
                return kotlin.collections.a.J(pair, pair2, pair3, pair4, pair5, new Pair(iVar6.f, iVar6));
            default:
                com.oplus.systemui.plugins.shared.template.component.module.p pVar = (com.oplus.systemui.plugins.shared.template.component.module.p) this.r;
                Pair pair6 = new Pair(pVar.f, pVar);
                com.oplus.systemui.plugins.shared.template.component.module.i iVar7 = this.n;
                Pair pair7 = new Pair(iVar7.f, iVar7);
                com.oplus.systemui.plugins.shared.template.component.module.i iVar8 = this.o;
                Pair pair8 = new Pair(iVar8.f, iVar8);
                com.oplus.systemui.plugins.shared.template.component.module.i iVar9 = this.p;
                Pair pair9 = new Pair(iVar9.f, iVar9);
                com.oplus.systemui.plugins.shared.template.component.module.u uVar = (com.oplus.systemui.plugins.shared.template.component.module.u) this.s;
                uVar.getClass();
                return kotlin.collections.a.J(pair6, pair7, pair8, pair9, new Pair("progress", uVar));
        }
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.entity.w
    public final ViewGroup h() {
        switch (this.k) {
            case 0:
                break;
        }
        return this.m;
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.entity.d
    public void l(Map posMap) {
        switch (this.k) {
            case 0:
                Intrinsics.checkNotNullParameter(posMap, "posMap");
                for (String str : posMap.keySet()) {
                    PositionEnum positionEnum = (PositionEnum) posMap.get(str);
                    if (positionEnum != null) {
                        int iHashCode = str.hashCode();
                        ViewGroup viewGroup = this.m;
                        if (iHashCode != -1959270720) {
                            if (iHashCode != 264537883) {
                                if (iHashCode == 2047435630 && str.equals("spacePos")) {
                                    Intrinsics.checkNotNull(viewGroup, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
                                    View viewFindViewById = viewGroup.findViewById(R.id.center_line);
                                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                                    View viewFindViewById2 = viewGroup.findViewById(R.id.center_line);
                                    Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
                                    View viewFindViewById3 = viewGroup.findViewById(R.id.center_line);
                                    Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
                                    com.heytap.log.core.bean.b.S((ConstraintLayout) viewGroup, viewFindViewById, viewGroup, (ConstraintLayout) viewGroup, viewFindViewById2, viewFindViewById3, positionEnum, false);
                                }
                            } else if (str.equals("contentPos")) {
                                View viewFindViewById4 = viewGroup.findViewById(R.id.left_line);
                                Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
                                ConstraintLayout constraintLayout = (ConstraintLayout) viewFindViewById4;
                                View viewFindViewById5 = viewGroup.findViewById(R.id.content_left);
                                Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
                                View viewFindViewById6 = viewGroup.findViewById(R.id.left_line);
                                Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
                                View viewFindViewById7 = viewGroup.findViewById(R.id.right_line);
                                Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
                                View viewFindViewById8 = viewGroup.findViewById(R.id.content_right);
                                Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
                                View viewFindViewById9 = viewGroup.findViewById(R.id.right_line);
                                Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
                                com.heytap.log.core.bean.b.S(constraintLayout, viewFindViewById5, viewFindViewById6, (ConstraintLayout) viewFindViewById7, viewFindViewById8, viewFindViewById9, positionEnum, true);
                            }
                        } else if (str.equals("labelPos")) {
                            View viewFindViewById10 = viewGroup.findViewById(R.id.left_line);
                            Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
                            ConstraintLayout constraintLayout2 = (ConstraintLayout) viewFindViewById10;
                            View viewFindViewById11 = viewGroup.findViewById(R.id.title_left);
                            Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
                            View viewFindViewById12 = viewGroup.findViewById(R.id.left_line);
                            Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
                            View viewFindViewById13 = viewGroup.findViewById(R.id.right_line);
                            Intrinsics.checkNotNullExpressionValue(viewFindViewById13, "findViewById(...)");
                            View viewFindViewById14 = viewGroup.findViewById(R.id.title_right);
                            Intrinsics.checkNotNullExpressionValue(viewFindViewById14, "findViewById(...)");
                            View viewFindViewById15 = viewGroup.findViewById(R.id.right_line);
                            Intrinsics.checkNotNullExpressionValue(viewFindViewById15, "findViewById(...)");
                            com.heytap.log.core.bean.b.S(constraintLayout2, viewFindViewById11, viewFindViewById12, (ConstraintLayout) viewFindViewById13, viewFindViewById14, viewFindViewById15, positionEnum, false);
                        }
                    }
                }
                break;
            default:
                super.l(posMap);
                break;
        }
    }
}
