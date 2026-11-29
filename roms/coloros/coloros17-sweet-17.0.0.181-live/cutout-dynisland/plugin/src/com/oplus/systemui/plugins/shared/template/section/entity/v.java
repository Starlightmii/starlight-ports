package com.oplus.systemui.plugins.shared.template.section.entity;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.shared.data.model.LACardSectionStyle;
import com.oplus.systemui.plugins.shared.template.component.model.PositionEnum;
import com.oplus.systemui.plugins.shared.template.component.view.ContentSwitchView;
import com.oplus.systemui.plugins.shared.template.component.view.CustomLottieView;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class v extends x {
    public final com.oplus.systemui.plugins.shared.template.component.module.i A;
    public final com.oplus.systemui.plugins.shared.template.section.viewmodel.a k;
    public final ViewGroup l;
    public final com.oplus.systemui.plugins.shared.template.component.module.p m;
    public final com.oplus.systemui.plugins.shared.template.component.module.i n;
    public final com.oplus.systemui.plugins.shared.template.component.module.i o;
    public final com.oplus.systemui.plugins.shared.template.component.module.i p;
    public final com.oplus.systemui.plugins.shared.template.component.module.p q;
    public final com.oplus.systemui.plugins.shared.template.component.module.i r;
    public final com.oplus.systemui.plugins.shared.template.component.module.i s;
    public final com.oplus.systemui.plugins.shared.template.component.module.p t;
    public final com.oplus.systemui.plugins.shared.template.component.module.i u;
    public final com.oplus.systemui.plugins.shared.template.component.module.i v;
    public final com.oplus.systemui.plugins.shared.template.component.module.i w;
    public final com.oplus.systemui.plugins.shared.template.component.module.i x;
    public final com.oplus.systemui.plugins.shared.template.component.module.i y;
    public final com.oplus.systemui.plugins.shared.template.component.module.i z;

    public v(Context context, com.oplus.systemui.plugins.shared.template.section.viewmodel.a vm, ViewGroup containerView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        this.k = vm;
        this.l = containerView;
        View viewFindViewById = containerView.findViewById(R.id.icon_left);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.m = new com.oplus.systemui.plugins.shared.template.component.module.p(context, containerView, (CustomLottieView) viewFindViewById, vm.c(), "picLeft");
        View viewFindViewById2 = containerView.findViewById(R.id.title_left);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.n = new com.oplus.systemui.plugins.shared.template.component.module.i(context, containerView, (ContentSwitchView) viewFindViewById2, vm.c(), "titleLeft");
        View viewFindViewById3 = containerView.findViewById(R.id.sub_title_left);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.o = new com.oplus.systemui.plugins.shared.template.component.module.i(context, containerView, (ContentSwitchView) viewFindViewById3, vm.c(), "subTitleLeft");
        View viewFindViewById4 = containerView.findViewById(R.id.content_left);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.p = new com.oplus.systemui.plugins.shared.template.component.module.i(context, containerView, (ContentSwitchView) viewFindViewById4, vm.c(), "contentLeft");
        View viewFindViewById5 = containerView.findViewById(R.id.title_center);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.q = new com.oplus.systemui.plugins.shared.template.component.module.p(context, containerView, (CustomLottieView) viewFindViewById5, vm.c(), "pic");
        View viewFindViewById6 = containerView.findViewById(R.id.sub_content_center);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.r = new com.oplus.systemui.plugins.shared.template.component.module.i(context, containerView, (ContentSwitchView) viewFindViewById6, vm.c(), "subContentCenter");
        View viewFindViewById7 = containerView.findViewById(R.id.content_center);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.s = new com.oplus.systemui.plugins.shared.template.component.module.i(context, containerView, (ContentSwitchView) viewFindViewById7, vm.c(), "contentCenter");
        View viewFindViewById8 = containerView.findViewById(R.id.icon_right);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.t = new com.oplus.systemui.plugins.shared.template.component.module.p(context, containerView, (CustomLottieView) viewFindViewById8, vm.c(), "picRight");
        View viewFindViewById9 = containerView.findViewById(R.id.title_right);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.u = new com.oplus.systemui.plugins.shared.template.component.module.i(context, containerView, (ContentSwitchView) viewFindViewById9, vm.c(), "titleRight");
        View viewFindViewById10 = containerView.findViewById(R.id.sub_title_right);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        this.v = new com.oplus.systemui.plugins.shared.template.component.module.i(context, containerView, (ContentSwitchView) viewFindViewById10, vm.c(), "subTitleRight");
        View viewFindViewById11 = containerView.findViewById(R.id.content_right);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
        this.w = new com.oplus.systemui.plugins.shared.template.component.module.i(context, containerView, (ContentSwitchView) viewFindViewById11, vm.c(), "contentRight");
        View viewFindViewById12 = containerView.findViewById(R.id.ex_sub_title_left);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
        this.x = new com.oplus.systemui.plugins.shared.template.component.module.i(context, containerView, (ContentSwitchView) viewFindViewById12, vm.c(), "exSubTitleLeft");
        View viewFindViewById13 = containerView.findViewById(R.id.ex_sub_title_right);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById13, "findViewById(...)");
        this.y = new com.oplus.systemui.plugins.shared.template.component.module.i(context, containerView, (ContentSwitchView) viewFindViewById13, vm.c(), "exSubTitleRight");
        View viewFindViewById14 = containerView.findViewById(R.id.sub_title_left_sub);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById14, "findViewById(...)");
        this.z = new com.oplus.systemui.plugins.shared.template.component.module.i(context, containerView, (ContentSwitchView) viewFindViewById14, vm.c(), "subTitleLeftSub");
        View viewFindViewById15 = containerView.findViewById(R.id.sub_title_right_sub);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById15, "findViewById(...)");
        this.A = new com.oplus.systemui.plugins.shared.template.component.module.i(context, containerView, (ContentSwitchView) viewFindViewById15, vm.c(), "subTitleRightSub");
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.entity.w
    public final Object a() {
        return LACardSectionStyle.g;
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.entity.w
    public final com.oplus.systemui.plugins.shared.template.section.viewmodel.a c() {
        return this.k;
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.entity.d, com.oplus.systemui.plugins.shared.template.section.entity.w
    public final Map g() {
        com.oplus.systemui.plugins.shared.template.component.module.p pVar = this.m;
        Pair pair = new Pair(pVar.f, pVar);
        com.oplus.systemui.plugins.shared.template.component.module.i iVar = this.n;
        Pair pair2 = new Pair(iVar.f, iVar);
        com.oplus.systemui.plugins.shared.template.component.module.i iVar2 = this.o;
        Pair pair3 = new Pair(iVar2.f, iVar2);
        com.oplus.systemui.plugins.shared.template.component.module.i iVar3 = this.p;
        Pair pair4 = new Pair(iVar3.f, iVar3);
        com.oplus.systemui.plugins.shared.template.component.module.p pVar2 = this.q;
        Pair pair5 = new Pair(pVar2.f, pVar2);
        com.oplus.systemui.plugins.shared.template.component.module.i iVar4 = this.r;
        Pair pair6 = new Pair(iVar4.f, iVar4);
        com.oplus.systemui.plugins.shared.template.component.module.i iVar5 = this.s;
        Pair pair7 = new Pair(iVar5.f, iVar5);
        com.oplus.systemui.plugins.shared.template.component.module.p pVar3 = this.t;
        Pair pair8 = new Pair(pVar3.f, pVar3);
        com.oplus.systemui.plugins.shared.template.component.module.i iVar6 = this.u;
        Pair pair9 = new Pair(iVar6.f, iVar6);
        com.oplus.systemui.plugins.shared.template.component.module.i iVar7 = this.v;
        Pair pair10 = new Pair(iVar7.f, iVar7);
        com.oplus.systemui.plugins.shared.template.component.module.i iVar8 = this.w;
        Pair pair11 = new Pair(iVar8.f, iVar8);
        com.oplus.systemui.plugins.shared.template.component.module.i iVar9 = this.x;
        Pair pair12 = new Pair(iVar9.f, iVar9);
        com.oplus.systemui.plugins.shared.template.component.module.i iVar10 = this.y;
        Pair pair13 = new Pair(iVar10.f, iVar10);
        com.oplus.systemui.plugins.shared.template.component.module.i iVar11 = this.z;
        Pair pair14 = new Pair(iVar11.f, iVar11);
        com.oplus.systemui.plugins.shared.template.component.module.i iVar12 = this.A;
        return kotlin.collections.a.J(pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, pair9, pair10, pair11, pair12, pair13, pair14, new Pair(iVar12.f, iVar12));
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.entity.w
    public final ViewGroup h() {
        return this.l;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.oplus.systemui.plugins.shared.template.section.entity.d
    public final void l(Map posMap) {
        Intrinsics.checkNotNullParameter(posMap, "posMap");
        for (String str : posMap.keySet()) {
            PositionEnum positionEnum = (PositionEnum) posMap.get(str);
            if (positionEnum != null) {
                int iHashCode = str.hashCode();
                ViewGroup viewGroup = this.l;
                switch (iHashCode) {
                    case -1959270720:
                        if (str.equals("labelPos")) {
                            View viewFindViewById = viewGroup.findViewById(R.id.left_line);
                            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                            View viewFindViewById2 = viewGroup.findViewById(R.id.sub_title_left_line);
                            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
                            View viewFindViewById3 = viewGroup.findViewById(R.id.title_left);
                            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
                            View viewFindViewById4 = viewGroup.findViewById(R.id.right_line);
                            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
                            View viewFindViewById5 = viewGroup.findViewById(R.id.sub_title_right_line);
                            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
                            View viewFindViewById6 = viewGroup.findViewById(R.id.title_right);
                            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
                            com.heytap.log.core.bean.b.S((ConstraintLayout) viewFindViewById, viewFindViewById2, viewFindViewById3, (ConstraintLayout) viewFindViewById4, viewFindViewById5, viewFindViewById6, positionEnum, false);
                        }
                        break;
                    case 264537883:
                        if (str.equals("contentPos")) {
                            View viewFindViewById7 = viewGroup.findViewById(R.id.left_line);
                            Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
                            ConstraintLayout constraintLayout = (ConstraintLayout) viewFindViewById7;
                            View viewFindViewById8 = viewGroup.findViewById(R.id.content_left);
                            Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
                            View viewFindViewById9 = viewGroup.findViewById(R.id.left_line);
                            Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
                            View viewFindViewById10 = viewGroup.findViewById(R.id.right_line);
                            Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
                            View viewFindViewById11 = viewGroup.findViewById(R.id.content_right);
                            Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
                            View viewFindViewById12 = viewGroup.findViewById(R.id.right_line);
                            Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
                            com.heytap.log.core.bean.b.S(constraintLayout, viewFindViewById8, viewFindViewById9, (ConstraintLayout) viewFindViewById10, viewFindViewById11, viewFindViewById12, positionEnum, true);
                        }
                        break;
                    case 1881142419:
                        if (str.equals("exLabelPos")) {
                            View viewFindViewById13 = viewGroup.findViewById(R.id.left_line);
                            Intrinsics.checkNotNullExpressionValue(viewFindViewById13, "findViewById(...)");
                            View viewFindViewById14 = viewGroup.findViewById(R.id.ex_sub_title_left);
                            Intrinsics.checkNotNullExpressionValue(viewFindViewById14, "findViewById(...)");
                            View viewFindViewById15 = viewGroup.findViewById(R.id.title_left);
                            Intrinsics.checkNotNullExpressionValue(viewFindViewById15, "findViewById(...)");
                            View viewFindViewById16 = viewGroup.findViewById(R.id.right_line);
                            Intrinsics.checkNotNullExpressionValue(viewFindViewById16, "findViewById(...)");
                            View viewFindViewById17 = viewGroup.findViewById(R.id.ex_sub_title_right);
                            Intrinsics.checkNotNullExpressionValue(viewFindViewById17, "findViewById(...)");
                            View viewFindViewById18 = viewGroup.findViewById(R.id.title_right);
                            Intrinsics.checkNotNullExpressionValue(viewFindViewById18, "findViewById(...)");
                            com.heytap.log.core.bean.b.S((ConstraintLayout) viewFindViewById13, viewFindViewById14, viewFindViewById15, (ConstraintLayout) viewFindViewById16, viewFindViewById17, viewFindViewById18, positionEnum, false);
                        }
                        break;
                    case 2047435630:
                        if (str.equals("spacePos")) {
                            Intrinsics.checkNotNull(viewGroup, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
                            View viewFindViewById19 = viewGroup.findViewById(R.id.center_line);
                            Intrinsics.checkNotNullExpressionValue(viewFindViewById19, "findViewById(...)");
                            View viewFindViewById20 = viewGroup.findViewById(R.id.center_line);
                            Intrinsics.checkNotNullExpressionValue(viewFindViewById20, "findViewById(...)");
                            View viewFindViewById21 = viewGroup.findViewById(R.id.center_line);
                            Intrinsics.checkNotNullExpressionValue(viewFindViewById21, "findViewById(...)");
                            com.heytap.log.core.bean.b.S((ConstraintLayout) viewGroup, viewFindViewById19, viewGroup, (ConstraintLayout) viewGroup, viewFindViewById20, viewFindViewById21, positionEnum, false);
                        }
                        break;
                }
            }
        }
    }
}
