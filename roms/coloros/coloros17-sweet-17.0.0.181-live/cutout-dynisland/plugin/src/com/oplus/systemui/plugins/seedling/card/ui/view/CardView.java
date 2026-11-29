package com.oplus.systemui.plugins.seedling.card.ui.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.C0057b4;
import com.oplus.systemui.plugins.r8.C0709yf;
import com.oplus.systemui.plugins.seedling.animatorscenes.I;
import com.oplus.systemui.plugins.seedling.base.m;
import com.oplus.systemui.plugins.seedling.capsule.animation.C0794c;
import com.oplus.systemui.plugins.seedling.card.ui.model.o;
import com.oplus.systemui.plugins.seedling.data.interactor.n;
import com.oplus.systemui.plugins.seedling.state.q;
import com.oplus.wrapper.os.Debug;
import com.oplus.wrapper.os.Trace;
import java.io.PrintWriter;
import java.util.List;
import java.util.Map;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class CardView extends FrameLayout implements m {
    public static final C0057b4 l = new C0057b4(2);
    public boolean b;
    public boolean c;
    public final Rect d;
    public ValueAnimator e;
    public k f;
    public final g g;
    public o h;
    public View i;
    public C0794c j;
    public final b k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = new Rect();
        this.g = new g(0, this);
        this.k = new b(this, 1);
        setImportantForAccessibility(2);
        n();
    }

    public static void d(CardView cardView, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        int width = cardView.getWidth();
        Rect rect = cardView.d;
        rect.set(0, 0, width, iIntValue);
        cardView.setLeftTopRightBottomForBlur(rect);
        com.oplus.systemui.plugins.common.util.k.c(cardView, rect, 0.0f, com.oplus.systemui.plugins.seedling.util.c.f(), 12);
        CardContainer cardContainer = cardView.getCardContainer();
        if (cardContainer != null) {
            cardContainer.invalidate();
        }
    }

    public static void e(CardView cardView) {
        CardBackgroundView bgView = cardView.getBgView();
        if (bgView != null) {
            bgView.setBlurRadiusFollowAlpha(cardView.getAlpha());
        }
    }

    private final CardBackgroundView getBgView() {
        return (CardBackgroundView) findViewById(R.id.seedling_card_bg);
    }

    private final CardContainer getCardContainer() {
        ViewParent parent = getParent();
        if (parent instanceof CardContainer) {
            return (CardContainer) parent;
        }
        return null;
    }

    private final int getIntrinsicHeight() {
        View view = this.i;
        return view != null ? view.getHeight() : getHeight();
    }

    @Override // com.oplus.systemui.plugins.seedling.base.m
    public final void a(boolean z) {
        ValueAnimator valueAnimator;
        this.c = z;
        if (z && (valueAnimator = this.e) != null) {
            valueAnimator.cancel();
        }
        o oVar = this.h;
        if (oVar != null) {
            oVar.d.h(oVar.c, !z);
        }
    }

    @Override // com.oplus.systemui.plugins.seedling.base.m
    public final void b(float f) {
    }

    @Override // com.oplus.systemui.plugins.seedling.base.m
    public final void c(boolean z) {
        this.b = z;
        CardBackgroundView bgView = getBgView();
        if (bgView != null) {
            bgView.setBlockViewState(z);
        }
        o oVar = this.h;
        if (oVar != null) {
            oVar.d.a(oVar.c, z);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.dispatchDraw(canvas);
        k kVar = this.f;
        if (kVar != null) {
            kVar.b(canvas, getWidth(), getHeight());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        o oVar;
        if (motionEvent == null) {
            return super.dispatchTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e eVar = com.oplus.systemui.plugins.seedling.card.ui.viewmodel.h.r;
        if (action == 0) {
            o oVar2 = this.h;
            if (oVar2 != null) {
                com.oplus.systemui.plugins.seedling.card.ui.model.a aVar = new com.oplus.systemui.plugins.seedling.card.ui.model.a(oVar2);
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                eVar.p(context).g(aVar);
            }
        } else if ((action == 1 || action == 3) && (oVar = this.h) != null) {
            com.oplus.systemui.plugins.seedling.card.ui.model.b bVar = new com.oplus.systemui.plugins.seedling.card.ui.model.b(oVar);
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            eVar.p(context2).g(bVar);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void f() {
        setScaleX(0.0f);
        setScaleY(0.0f);
        setAlpha(1.0f);
    }

    public final void g() {
        CardBackgroundView bgView = getBgView();
        if (bgView != null) {
            bgView.setBounds(null);
        }
        setClipToOutline(false);
        setOutlineProvider(new com.oplus.systemui.plugins.common.util.j(null, com.oplus.systemui.plugins.seedling.util.c.f()));
    }

    public final int getActualHeight() {
        ValueAnimator valueAnimator = this.e;
        Object animatedValue = valueAnimator != null ? valueAnimator.getAnimatedValue() : null;
        Integer num = animatedValue instanceof Integer ? (Integer) animatedValue : null;
        return num != null ? num.intValue() : getHeight();
    }

    public final C0794c getAnimatorState() {
        return this.j;
    }

    public final boolean getBlockViewState() {
        return this.b;
    }

    public final View getContentView() {
        return this.i;
    }

    public List<String> getShowingKeyList() {
        return EmptyList.b;
    }

    public final void h(o viewItem) {
        ViewTreeObserver viewTreeObserver;
        ViewTreeObserver viewTreeObserver2;
        Resources resources;
        Resources resources2;
        Intrinsics.checkNotNullParameter(viewItem, "viewItem");
        this.h = viewItem;
        com.heytap.log.strategy.f.Q(this);
        View view = viewItem.c;
        Boolean bool = Boolean.FALSE;
        Context context = getContext();
        Configuration configuration = (context == null || (resources2 = context.getResources()) == null) ? null : resources2.getConfiguration();
        Context context2 = view.getContext();
        com.oplus.systemui.plugins.common.util.o.B("CapsuleCard", "CardView", "attachContentView： " + bool + " config:" + configuration + " contentView.config:" + ((context2 == null || (resources = context2.getResources()) == null) ? null : resources.getConfiguration()), 8);
        CardBackgroundView bgView = getBgView();
        if (bgView != null) {
            bgView.setBounds(null);
        }
        addView(view);
        this.i = view;
        o oVar = this.h;
        if (oVar != null) {
            com.heytap.log.collect.auto.d dVar = oVar.e;
            n nVar = (n) dVar.c;
            nVar.Q();
            long jCurrentTimeMillis = System.currentTimeMillis();
            com.oplus.systemui.plugins.livealert.lib.m mVar = nVar.a;
            com.oplus.systemui.plugins.common.util.o.d("Track", "CardsRepository", com.heytap.log.a.B("card show - ", mVar.getKey()), null, 8);
            com.heytap.log.core.bean.c cVar = com.oplus.systemui.plugins.common.track.k.g;
            com.oplus.systemui.plugins.common.track.k kVarR = cVar.r();
            com.oplus.systemui.plugins.seedling.card.data.repo.e eVar = (com.oplus.systemui.plugins.seedling.card.data.repo.e) dVar.d;
            kVarR.c(eVar.a, 3, mVar.getKey());
            cVar.r().j(mVar.getKey(), "seedlingShowTime", jCurrentTimeMillis);
            com.oplus.systemui.plugins.common.track.k kVarR2 = cVar.r();
            String key = mVar.getKey();
            String key2 = mVar.getKey();
            String string = mVar.t().getString("componentName", "");
            int i = nVar.i;
            kVarR2.d(3, eVar.a, "seeding_statusbar_state", key, com.heytap.log.core.bean.b.c(key2, string, Integer.valueOf(i)));
            cVar.r().e(eVar.a, mVar.getKey());
            Map mapN = mVar.n();
            Object obj = mapN != null ? mapN.get("milestoneMark") : null;
            if (!Intrinsics.areEqual(obj instanceof String ? (String) obj : null, "")) {
                cVar.r().d(3, eVar.a, "seeding_statusbar_state_milestone", mVar.getKey(), com.heytap.log.core.bean.b.c(mVar.getKey(), mVar.t().getString("componentName", ""), Integer.valueOf(i)));
            }
        }
        View rootView = getRootView();
        b bVar = this.k;
        if (rootView != null && (viewTreeObserver2 = rootView.getViewTreeObserver()) != null) {
            viewTreeObserver2.removeOnPreDrawListener(bVar);
        }
        View rootView2 = getRootView();
        if (rootView2 != null && (viewTreeObserver = rootView2.getViewTreeObserver()) != null) {
            viewTreeObserver.addOnPreDrawListener(bVar);
        }
        setOutlineSpotShadowColor(com.oplus.systemui.plugins.seedling.util.c.d(0.8f));
    }

    public final void i() {
        k kVar = this.f;
        if (kVar != null) {
            kVar.f();
        }
        CardContainer cardContainer = getCardContainer();
        if (cardContainer != null) {
            Intrinsics.checkNotNullParameter(this, "card");
            if (cardContainer.o == this) {
                cardContainer.o = null;
                cardContainer.p = 0;
                cardContainer.q = 0;
            }
        }
        com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "CardView", "[SpotLight] cancelSpotLightPressEffect", null, 8);
    }

    public final void j() {
        ViewTreeObserver viewTreeObserver;
        o oVar = this.h;
        if (oVar != null) {
            com.heytap.log.collect.auto.d dVar = oVar.e;
            n nVar = (n) dVar.c;
            nVar.H();
            com.oplus.systemui.plugins.livealert.lib.m mVar = nVar.a;
            com.oplus.systemui.plugins.common.util.o.d("Track", "CardsRepository", com.heytap.log.a.B("card onHide - ", mVar.getKey()), null, 8);
            com.oplus.systemui.plugins.common.track.k.g.r().h(((com.oplus.systemui.plugins.seedling.card.data.repo.e) dVar.d).a, nVar, 3, q.i.D().c.b, com.heytap.log.core.bean.b.c(mVar.getKey(), mVar.t().getString("componentName", ""), Integer.valueOf(nVar.i)));
        }
        this.i = null;
        this.h = null;
        CardBackgroundView bgView = getBgView();
        if (bgView != null) {
            bgView.setBackground(null);
        }
        View rootView = getRootView();
        if (rootView != null && (viewTreeObserver = rootView.getViewTreeObserver()) != null) {
            viewTreeObserver.removeOnPreDrawListener(this.k);
        }
        com.heytap.log.strategy.f.Q(this);
    }

    public final void k() {
        setAlpha(0.0f);
        setScaleX(1.0f);
        setScaleY(1.0f);
        setTranslationY(0.0f);
        setClipToOutline(false);
        setOutlineProvider(new com.oplus.systemui.plugins.common.util.j(null, com.oplus.systemui.plugins.seedling.util.c.f()));
        Drawable foreground = getForeground();
        if (foreground != null) {
            foreground.setAlpha(0);
        }
        this.j = null;
        View contentView = getContentView();
        if (contentView != null) {
            contentView.setAlpha(1.0f);
        }
        View contentView2 = getContentView();
        if (contentView2 != null) {
            contentView2.setRenderEffect(null);
        }
        setLeftTopRightBottomForBlur(new Rect(0, 0, getMeasuredWidth(), getMeasuredHeight()));
        CardBackgroundView bgView = getBgView();
        if (bgView != null) {
            bgView.setBounds(null);
        }
        setOutlineSpotShadowColor(com.oplus.systemui.plugins.seedling.util.c.d(0.8f));
    }

    public final void l(PrintWriter pw) {
        Context context;
        Resources resources;
        Resources resources2;
        Intrinsics.checkNotNullParameter(pw, "pw");
        pw.println("CardView  state: ");
        pw.println("\tviewItem: " + this.h);
        pw.println("\tcontentView: " + this.i);
        pw.println("\tscaleX: " + getScaleX() + ", scaleY: " + getScaleY() + ", alpha: " + getAlpha());
        boolean clipToOutline = getClipToOutline();
        StringBuilder sb = new StringBuilder("\tclipToOutline: ");
        sb.append(clipToOutline);
        pw.println(sb.toString());
        Context context2 = getContext();
        Configuration configuration = null;
        pw.println("\tconfig: " + ((context2 == null || (resources2 = context2.getResources()) == null) ? null : resources2.getConfiguration()));
        View view = this.i;
        if (view != null && (context = view.getContext()) != null && (resources = context.getResources()) != null) {
            configuration = resources.getConfiguration();
        }
        pw.println("\tcontentView.config: " + configuration);
        CardBackgroundView bgView = getBgView();
        if (bgView != null) {
            Intrinsics.checkNotNullParameter(pw, "pw");
            pw.println("CardBackgroundView  state: ");
            pw.println("\tenableBlur: " + bgView.b);
            pw.println("\tbackground: " + bgView.getBackground());
        }
    }

    public final void m() {
        CardBackgroundView bgView = getBgView();
        if (bgView == null || !bgView.b) {
            return;
        }
        bgView.setLeftTopRightBottom(0, 0, bgView.getMeasuredWidth(), bgView.getMeasuredHeight());
        bgView.d = null;
    }

    public final void n() {
        if ((com.oplus.systemui.plugins.seedling.state.g.f.A().c & 2) == 0) {
            k kVar = this.f;
            if (kVar != null) {
                kVar.e();
            }
            this.f = null;
            return;
        }
        if (this.f != null) {
            return;
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.f = new k(context, "CardView");
        if (isAttachedToWindow()) {
            k kVar2 = this.f;
            if (kVar2 != null) {
                kVar2.d(this);
            }
            k kVar3 = this.f;
            if (kVar3 != null) {
                kVar3.g(getWidth(), getHeight());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.oplus.systemui.plugins.seedling.state.g.f.A().d(this.g);
        n();
        k kVar = this.f;
        if (kVar != null) {
            kVar.d(this);
        }
        k kVar2 = this.f;
        if (kVar2 != null) {
            kVar2.g(getWidth(), getHeight());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        com.oplus.systemui.plugins.seedling.state.g.f.A().e(this.g);
        k kVar = this.f;
        if (kVar != null) {
            kVar.e();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        o oVar = this.h;
        if ((oVar != null ? oVar.f : false) || !this.b) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int intrinsicHeight = getIntrinsicHeight();
        super.onLayout(z, i, i2, i3, i4);
        int intrinsicHeight2 = getIntrinsicHeight();
        if (intrinsicHeight == intrinsicHeight2 || intrinsicHeight == 0 || intrinsicHeight2 == 0) {
            return;
        }
        ValueAnimator valueAnimator = this.e;
        if (valueAnimator != null) {
            Object animatedValue = valueAnimator.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            intrinsicHeight = ((Integer) animatedValue).intValue();
            valueAnimator.cancel();
        }
        if (this.c || !isShown()) {
            return;
        }
        View view = this.i;
        if (!Intrinsics.areEqual(view != null ? view.getTag() : null, "cardViewLayoutAnimatorSupport") || Math.abs(intrinsicHeight - intrinsicHeight2) < 3) {
            return;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(intrinsicHeight, intrinsicHeight2);
        valueAnimatorOfInt.setDuration(200L);
        valueAnimatorOfInt.setInterpolator(l);
        valueAnimatorOfInt.addUpdateListener(new C0709yf(9, this));
        valueAnimatorOfInt.addListener(new I(this, 6));
        this.e = valueAnimatorOfInt;
        valueAnimatorOfInt.start();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        k kVar = this.f;
        if (kVar != null) {
            kVar.g(i, i2);
        }
        com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "CardView", AbstractC0517rj.k(com.heytap.log.a.n("[SpotLight] onSizeChanged w=", i, i2, " h=", " old="), i3, i4, "x"), null, 8);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        super.requestLayout();
        if (this.b && com.oplus.systemui.plugins.common.config.b.d.q().c) {
            String callers = Debug.getCallers(30);
            long j = Trace.TRACE_TAG_VIEW;
            Trace.traceBegin(j, "blockState and requestLayout!: trace=" + callers + "}");
            com.oplus.systemui.plugins.common.util.o.t("Capsule", "CardView", "requestLayout: blockState and requestLayout!: trace=" + (callers != null ? StringsKt.take(callers, 950) : null));
            Trace.traceEnd(j);
        }
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        super.setAlpha(f);
        CardBackgroundView bgView = getBgView();
        if (bgView != null) {
            bgView.setBlurRadiusFollowAlpha(f);
        }
    }

    public final void setAnimatorState(C0794c c0794c) {
        this.j = c0794c;
    }

    public final void setLeftTopRightBottomForBlur(Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        CardBackgroundView bgView = getBgView();
        if (bgView != null) {
            bgView.setLeftTopRightBottom(rect);
        }
    }

    public void setShouldBlockVisibilityChanges(boolean z) {
    }
}
