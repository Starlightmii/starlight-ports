package com.oplus.systemui.plugins.shared.template.section.media;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.coui.appcompat.indicator.COUIPageIndicator;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.r8.Gb;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.r8.Nf;
import com.oplus.systemui.plugins.r8.R8;
import com.oplus.systemui.plugins.r8.Y6;
import com.oplus.systemui.plugins.shared.data.model.LACardSectionStyle;
import com.oplus.systemui.plugins.shared.template.component.media.view.MediaBackGroundView;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class e1 extends com.oplus.systemui.plugins.shared.template.section.entity.x {
    public static final /* synthetic */ int E = 0;
    public float A;
    public float B;
    public int C;
    public final com.oplus.systemui.plugins.seedling.data.interactor.a D;
    public final Context k;
    public final M l;
    public final ViewGroup m;
    public final LACardSectionStyle n;
    public final com.oplus.systemui.plugins.shared.template.page.entity.t o;
    public final boolean p;
    public com.oplus.systemui.plugins.shared.template.common.a q;
    public final COUIPageIndicator r;
    public final ViewPager2 s;
    public final b1 t;
    public boolean u;
    public com.oplus.systemui.plugins.shared.template.animator.page.d v;
    public final InterfaceC0206ge w;
    public ViewGroup x;
    public final Gb y;
    public boolean z;

    public e1(Context context, M vm, ViewGroup containerView, com.oplus.systemui.plugins.shared.template.page.entity.t tVar) {
        LACardSectionStyle style = LACardSectionStyle.m;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        Intrinsics.checkNotNullParameter(style, "style");
        this.k = context;
        this.l = vm;
        this.m = containerView;
        this.n = style;
        this.o = tVar;
        this.p = true;
        View viewFindViewById = containerView.findViewById(R.id.page_indicator);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.r = (COUIPageIndicator) viewFindViewById;
        View viewFindViewById2 = containerView.findViewById(R.id.music_viewpager);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.s = (ViewPager2) viewFindViewById2;
        this.t = new b1(this);
        this.w = kotlin.a.b(new com.oplus.systemui.plugins.shared.data.media.model.w(15, this));
        this.y = new Gb(context.getResources().getDimensionPixelSize(R.dimen.media_card_view_pager_item_spacing), 1);
        this.A = 1.0f;
        this.C = -1;
        this.D = new com.oplus.systemui.plugins.seedling.data.interactor.a(14, this);
    }

    public static final void q(e1 e1Var, int i) {
        View childAt = e1Var.s.getChildAt(0);
        RecyclerView recyclerView = childAt instanceof RecyclerView ? (RecyclerView) childAt : null;
        if (recyclerView != null) {
            recyclerView.stopScroll();
        }
        RecyclerView.LayoutManager layoutManager = recyclerView != null ? recyclerView.getLayoutManager() : null;
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager != null) {
            linearLayoutManager.scrollToPositionWithOffset(i, 0);
        }
    }

    public static final void r(e1 e1Var, int i) {
        if (e1Var.z) {
            return;
        }
        ViewPager2 viewPager2 = e1Var.s;
        if (viewPager2.getCurrentItem() == i || i < 0 || i >= e1Var.t.getItemCount()) {
            e1Var.u();
            return;
        }
        try {
            Object obj = viewPager2.o.c;
            viewPager2.c(i, false);
            Unit unit = Unit.a;
        } catch (Throwable th) {
            kotlin.b.a(th);
        }
        e1Var.u();
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.entity.w
    public final Object a() {
        return this.n;
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.entity.x, com.oplus.systemui.plugins.shared.template.section.entity.d, com.oplus.systemui.plugins.shared.template.section.entity.w
    public final com.oplus.systemui.plugins.shared.template.common.a b() {
        b1 b1Var = this.t;
        ViewPager2 viewPager2 = this.s;
        viewPager2.setAdapter(b1Var);
        viewPager2.setOrientation(0);
        viewPager2.setOffscreenPageLimit(3);
        viewPager2.setClipChildren(false);
        viewPager2.setPageTransformer(this.y);
        ((ArrayList) viewPager2.d.b).add(new Y6(this));
        R8 r8 = R8.a;
        this.q = com.oplus.systemui.plugins.shared.template.common.b.a(this.m, Nf.a.e, new MediaPlayerMultiCardSection$bind$1(this, null));
        return super.b();
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.entity.w
    public final com.oplus.systemui.plugins.shared.template.section.viewmodel.a c() {
        return this.l;
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.entity.x, com.oplus.systemui.plugins.shared.template.section.entity.d, com.oplus.systemui.plugins.shared.template.section.entity.w
    public final void dispose() {
        C0894g.d.c(this.k).c = null;
        com.oplus.systemui.plugins.shared.template.common.a aVar = this.q;
        if (aVar != null) {
            aVar.dispose();
        }
        ViewPager2 viewPager2 = this.s;
        viewPager2.removeCallbacks(this.D);
        b1 b1Var = this.t;
        b1Var.submitList(null);
        View childAt = b1Var.a.s.getChildAt(0);
        RecyclerView recyclerView = childAt instanceof RecyclerView ? (RecyclerView) childAt : null;
        if (recyclerView != null) {
            int childCount = recyclerView.getChildCount();
            for (int i = 0; i < childCount; i++) {
                RecyclerView.ViewHolder childViewHolder = recyclerView.getChildViewHolder(recyclerView.getChildAt(i));
                if (childViewHolder instanceof c1) {
                    c1 c1Var = (c1) childViewHolder;
                    s1 s1Var = c1Var.b;
                    if (s1Var != null) {
                        s1Var.dispose();
                    }
                    c1Var.b = null;
                    c1Var.c = null;
                    c1Var.d = null;
                }
            }
            recyclerView.getRecycledViewPool().clear();
        }
        viewPager2.setPageTransformer(null);
        viewPager2.setAdapter(null);
        super.dispose();
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.entity.w
    public final ViewGroup h() {
        return this.m;
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.entity.x
    public final boolean o() {
        return this.p;
    }

    public final void s(float f) {
        ViewPager2 viewPager2 = this.s;
        int childCount = viewPager2.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewPager2.getChildAt(i);
            childAt.setScaleX(f);
            childAt.setScaleY(f);
        }
        viewPager2.k.invalidateItemDecorations();
        viewPager2.invalidate();
    }

    public final void t() {
        s(1.0f);
        v(0.0f);
    }

    public final void u() {
        try {
            b1 b1Var = this.t;
            c1 c1VarA = b1Var.a(b1Var.a.s.getCurrentItem());
            s1 s1Var = c1VarA != null ? c1VarA.b : null;
            if (s1Var != null) {
                C0894g.d.c(this.k).c = s1Var;
                Unit unit = Unit.a;
            }
        } catch (Throwable th) {
            kotlin.b.a(th);
        }
    }

    public final void v(float f) {
        s1 s1Var;
        b1 b1Var = this.t;
        int itemCount = b1Var.getItemCount();
        for (int i = 0; i < itemCount; i++) {
            c1 c1VarA = b1Var.a(i);
            if (c1VarA != null && (s1Var = c1VarA.b) != null) {
                K0 k0 = s1Var.k;
                com.oplus.systemui.plugins.common.util.o.d("Template", "MediaPlayerSection", "updateMediaStroke strokeAlpha=" + f + ", enableStrokeLight=" + ((kotlinx.coroutines.flow.p) k0.R.b).getValue(), null, 8);
                boolean zBooleanValue = ((Boolean) ((kotlinx.coroutines.flow.p) k0.R.b).getValue()).booleanValue();
                MediaBackGroundView mediaBackGroundView = s1Var.q;
                if (zBooleanValue) {
                    mediaBackGroundView.setStrokeAlpha(0.0f);
                } else {
                    mediaBackGroundView.setStrokeAlpha(f);
                }
            }
        }
    }
}
