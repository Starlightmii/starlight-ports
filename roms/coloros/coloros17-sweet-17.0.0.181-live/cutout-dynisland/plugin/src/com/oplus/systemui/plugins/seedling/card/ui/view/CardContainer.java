package com.oplus.systemui.plugins.seedling.card.ui.view;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.seedling.base.m;
import com.oplus.systemui.plugins.seedling.card.ui.model.o;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class CardContainer extends COUIRecyclerView implements m {
    public static final /* synthetic */ int x = 0;
    public com.oplus.systemui.plugins.seedling.card.ui.viewmodel.h b;
    public Object c;
    public com.oplus.systemui.plugins.seedling.card.ui.model.k d;
    public final LinkedHashMap e;
    public e f;
    public int g;
    public final int h;
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public CardView o;
    public int p;
    public int q;
    public final int r;
    public final com.oplus.systemui.plugins.seedling.card.ui.view.touch.b s;
    public final InterfaceC0206ge t;
    public final InterfaceC0206ge u;
    public final InterfaceC0206ge v;
    public final b w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = EmptyList.b;
        this.e = new LinkedHashMap();
        context.getResources().getDimensionPixelSize(R.dimen.capsule_corner_radius);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.capsule_card_divider_height);
        this.h = dimensionPixelSize;
        this.n = true;
        int iB = com.oplus.systemui.plugins.seedling.util.c.b(context) - dimensionPixelSize;
        this.r = iB;
        this.s = new com.oplus.systemui.plugins.seedling.card.ui.view.touch.b(context, new c(this));
        this.t = kotlin.a.b(new a(context, 0));
        this.u = kotlin.a.b(new com.oplus.systemui.livealert.classic.origin.a(6, this));
        this.v = kotlin.a.b(new a(context, 1));
        this.w = new b(this, 0);
        setAdapter(getCardListAdapter());
        setPadding(getPaddingLeft(), getPaddingTop(), getPaddingRight(), iB);
        setLayoutManager(getCardLayoutManager());
        addItemDecoration(getCardItemDecoration());
        setDispatchEventWhileScrolling(true);
        setEnableVibrator(false);
    }

    private final com.oplus.systemui.plugins.seedling.card.ui.decoration.a getCardItemDecoration() {
        return (com.oplus.systemui.plugins.seedling.card.ui.decoration.a) this.u.getValue();
    }

    private final LinearLayoutManager getCardLayoutManager() {
        return (LinearLayoutManager) this.v.getValue();
    }

    private final com.oplus.systemui.plugins.seedling.card.ui.adapter.d getCardListAdapter() {
        return (com.oplus.systemui.plugins.seedling.card.ui.adapter.d) this.t.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CardView getLastCardView() {
        RecyclerView.Adapter adapter = getAdapter();
        int itemCount = adapter != null ? adapter.getItemCount() : 0;
        if (itemCount != 0) {
            RecyclerView.LayoutManager layoutManager = getLayoutManager();
            View viewFindViewByPosition = layoutManager != null ? layoutManager.findViewByPosition(itemCount - 1) : null;
            if (viewFindViewByPosition instanceof CardView) {
                return (CardView) viewFindViewByPosition;
            }
        }
        return null;
    }

    @Override // com.oplus.systemui.plugins.seedling.base.m
    public final void a(boolean z) {
        this.j = z;
        Iterator<T> it = getCardViews().iterator();
        while (it.hasNext()) {
            ((CardView) it.next()).a(z);
        }
    }

    @Override // com.oplus.systemui.plugins.seedling.base.m
    public final void b(float f) {
    }

    @Override // com.oplus.systemui.plugins.seedling.base.m
    public final void c(boolean z) {
        this.i = z;
        Iterator<T> it = getCardViews().iterator();
        while (it.hasNext()) {
            ((CardView) it.next()).c(z);
        }
    }

    @Override // androidx.recyclerview.widget.COUIRecyclerView, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.dispatchDraw(canvas);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0085  */
    /* JADX WARN: Code duplicated, block: B:38:0x0089  */
    @Override // androidx.recyclerview.widget.COUIRecyclerView, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent p0) {
        CardView cardView;
        CardView cardView2;
        Intrinsics.checkNotNullParameter(p0, "p0");
        if (!this.n) {
            return true;
        }
        if (p0.getActionMasked() == 0) {
            setInterceptTouchEventEnable(false);
        }
        this.s.b(this, p0);
        if ((com.oplus.systemui.plugins.seedling.state.g.f.A().c & 2) != 0 && !this.m) {
            int actionMasked = p0.getActionMasked();
            if (actionMasked == 0) {
                this.p = 0;
                this.q = 0;
                View viewFindChildViewUnder = findChildViewUnder(p0.getX(), p0.getY());
                CardView cardView3 = viewFindChildViewUnder instanceof CardView ? (CardView) viewFindChildViewUnder : null;
                int childCount = getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = getChildAt(i);
                    if ((childAt instanceof CardView) && childAt != cardView3) {
                        ((CardView) childAt).i();
                    }
                }
                this.o = cardView3;
                if (cardView3 != null) {
                    g(cardView3, p0, p0.getX(), p0.getY());
                }
            } else if (actionMasked == 1) {
                cardView = this.o;
                if (cardView != null) {
                    g(cardView, p0, p0.getX(), p0.getY());
                }
                this.o = null;
                this.p = 0;
                this.q = 0;
            } else if (actionMasked == 2) {
                CardView cardView4 = this.o;
                if (cardView4 != null && p0.getPointerCount() > 0) {
                    int historySize = p0.getHistorySize();
                    for (int i2 = 0; i2 < historySize; i2++) {
                        g(cardView4, p0, p0.getHistoricalX(0, i2), p0.getHistoricalY(0, i2));
                    }
                    g(cardView4, p0, p0.getX(0), p0.getY(0));
                }
            } else if (actionMasked == 3) {
                cardView = this.o;
                if (cardView != null) {
                    g(cardView, p0, p0.getX(), p0.getY());
                }
                this.o = null;
                this.p = 0;
                this.q = 0;
            } else if (actionMasked == 6 && (cardView2 = this.o) != null) {
                int actionIndex = p0.getActionIndex();
                g(cardView2, p0, p0.getX(actionIndex), p0.getY(actionIndex));
            }
        }
        return super.dispatchTouchEvent(p0);
    }

    public final void g(CardView cardView, MotionEvent motionEvent, float f, float f2) {
        float left = (f - cardView.getLeft()) - cardView.getTranslationX();
        float top = (f2 - cardView.getTop()) - cardView.getTranslationY();
        int i = this.p;
        boolean z = (i == 0 && this.q == 0) ? false : true;
        if (z) {
            left += i;
        }
        if (z) {
            top += this.q;
        }
        MotionEvent ev = MotionEvent.obtain(motionEvent);
        ev.setLocation(left, top);
        Intrinsics.checkNotNull(ev);
        Intrinsics.checkNotNullParameter(ev, "ev");
        k kVar = cardView.f;
        if (kVar != null) {
            kVar.c(ev);
        }
        ev.recycle();
    }

    public final int getBottomMargin() {
        return this.r;
    }

    public final com.oplus.systemui.plugins.seedling.card.ui.model.k getCardUiState() {
        return this.d;
    }

    public final List<CardView> getCardViews() {
        ArrayList arrayList = new ArrayList();
        RecyclerView.Adapter adapter = getAdapter();
        int itemCount = adapter != null ? adapter.getItemCount() : 0;
        for (int i = 0; i < itemCount; i++) {
            RecyclerView.LayoutManager layoutManager = getLayoutManager();
            View viewFindViewByPosition = layoutManager != null ? layoutManager.findViewByPosition(i) : null;
            CardView cardView = viewFindViewByPosition instanceof CardView ? (CardView) viewFindViewByPosition : null;
            if (cardView != null) {
                arrayList.add(cardView);
            }
        }
        return arrayList;
    }

    public final List<Integer> getItemViewsCenter() {
        List<CardView> cardViews = getCardViews();
        ArrayList arrayList = new ArrayList();
        for (CardView cardView : cardViews) {
            arrayList.add(Integer.valueOf((((cardView.getMeasuredHeight() / 2) + cardView.getTop()) - getScrollY()) + ((int) getTranslationY())));
        }
        return arrayList;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Iterable, java.lang.Object] */
    public List<String> getShowingKeyList() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            arrayList.add(((o) it.next()).a);
        }
        return arrayList;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.List] */
    public final void h(PrintWriter pw) {
        Intrinsics.checkNotNullParameter(pw, "pw");
        pw.println("CardContainer  state: ");
        com.heytap.log.a.t("\tview list: ", this.c.size(), pw);
        pw.println("\tmapViewList: " + this.e.size());
        com.heytap.log.a.t("\tvisibility: ", getVisibility(), pw);
        com.heytap.log.a.t("\tpreShowViews: ", this.g, pw);
        com.heytap.log.a.v("\tisBlockedUpdate: ", this.i, pw);
        com.heytap.log.a.v("\tisBlockedAnimation: ", this.j, pw);
        com.heytap.log.a.v("\tisSlideUpAction: ", this.k, pw);
        com.heytap.log.a.v("\tenableOverScroll: ", this.l, pw);
        com.oplus.systemui.plugins.seedling.card.ui.adapter.d cardListAdapter = getCardListAdapter();
        cardListAdapter.getClass();
        Intrinsics.checkNotNullParameter(pw, "pw");
        pw.println("CardListAdapter  state: ");
        com.heytap.log.a.t("\tdata: ", cardListAdapter.b.size(), pw);
        com.heytap.log.a.t("\tmapData: ", cardListAdapter.c.size(), pw);
        this.s.a(pw);
        Iterator<T> it = getCardViews().iterator();
        while (it.hasNext()) {
            ((CardView) it.next()).l(pw);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Iterable, java.lang.Object, java.util.Collection, java.util.List] */
    public final void i() {
        e eVar;
        ?? newData = this.c;
        LinkedHashMap linkedHashMap = this.e;
        linkedHashMap.clear();
        for (o oVar : newData) {
            linkedHashMap.put(oVar.c, oVar);
        }
        com.oplus.systemui.plugins.seedling.card.ui.adapter.d cardListAdapter = getCardListAdapter();
        cardListAdapter.getClass();
        Intrinsics.checkNotNullParameter(newData, "newData");
        LinkedHashMap linkedHashMap2 = cardListAdapter.c;
        linkedHashMap2.clear();
        for (o oVar2 : newData) {
            linkedHashMap2.put(oVar2.c, oVar2);
        }
        ArrayList arrayList = cardListAdapter.b;
        com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "CardListAdapter", "updateData, oldData: " + arrayList + " newData: " + ((Object) newData) + " mapData: " + linkedHashMap2, null, 8);
        DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(new com.oplus.systemui.plugins.seedling.card.ui.adapter.c(cardListAdapter, newData));
        Intrinsics.checkNotNullExpressionValue(diffResultCalculateDiff, "calculateDiff(...)");
        arrayList.clear();
        arrayList.addAll(newData);
        diffResultCalculateDiff.dispatchUpdatesTo(cardListAdapter);
        if (newData.isEmpty()) {
            stopScroll();
            getRecycledViewPool().clear();
        }
        this.g = linkedHashMap.size();
        if (getVisibility() != 0 || (eVar = this.f) == null) {
            return;
        }
        eVar.getViewTreeObserver().addOnGlobalLayoutListener(eVar.j);
    }

    public final void j(com.oplus.systemui.plugins.seedling.card.ui.viewmodel.h viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "CardContainer", "initViewModel", null, 8);
        this.b = viewModel;
        com.oplus.systemui.plugins.seedling.card.ui.adapter.d cardListAdapter = getCardListAdapter();
        com.oplus.systemui.plugins.seedling.card.ui.viewmodel.h hVar = this.b;
        cardListAdapter.e = hVar;
        if (hVar != null) {
            c cVar = new c(this);
            if (Intrinsics.areEqual(cVar, hVar.l)) {
                return;
            }
            hVar.l = cVar;
        }
    }

    public final void k() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int iB = com.oplus.systemui.plugins.seedling.util.c.b(context) - this.h;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        com.oplus.systemui.plugins.seedling.card.window.i iVarS = com.oplus.systemui.plugins.seedling.card.window.i.o.s(context2, null);
        com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "CardContainer", com.heytap.log.a.e(iVarS.i, "updateCardContainerLp orientation ", "}"), null, 8);
        if (iVarS.k()) {
            iB = 0;
        }
        setTranslationY(iB);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            layoutParams.width = com.oplus.systemui.plugins.seedling.util.c.c(context3, displayMetrics.widthPixels, displayMetrics.heightPixels);
        }
        ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
        com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "CardContainer", "updateCardContainerLp, card width: " + (layoutParams2 != null ? Integer.valueOf(layoutParams2.width) : null) + " top " + iB, null, 8);
    }

    @Override // androidx.recyclerview.widget.COUIRecyclerView, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        scrollToPosition(0);
        setOverScrollEnable(true);
        getViewTreeObserver().addOnPreDrawListener(this.w);
    }

    @Override // androidx.recyclerview.widget.COUIRecyclerView, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.c = EmptyList.b;
        this.e.clear();
        com.oplus.systemui.plugins.seedling.card.ui.adapter.d cardListAdapter = getCardListAdapter();
        cardListAdapter.b.clear();
        cardListAdapter.c.clear();
        cardListAdapter.f.clear();
        cardListAdapter.notifyDataSetChanged();
        removeAllViews();
        getViewTreeObserver().removeOnPreDrawListener(this.w);
    }

    @Override // androidx.recyclerview.widget.COUIRecyclerView, android.view.View
    public final void onOverScrolled(int i, int i2, boolean z, boolean z2) {
        super.onOverScrolled(i, i2, z, z2);
        this.p = i;
        this.q = i2;
    }

    @Override // androidx.recyclerview.widget.COUIRecyclerView, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i2 == i4 && i == i3) {
            return;
        }
        com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "CardContainer", AbstractC0517rj.k(com.heytap.log.a.n("onSizeChanged, h:", i2, i4, ", oldh:", ", w:"), i, i3, ", oldw:"), null, 8);
        e eVar = this.f;
        if (eVar != null) {
            eVar.getViewTreeObserver().addOnGlobalLayoutListener(eVar.j);
        }
    }

    @Override // androidx.recyclerview.widget.COUIRecyclerView, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if ((motionEvent != null && motionEvent.getAction() == 0) || ((motionEvent != null && motionEvent.getAction() == 1) || (motionEvent != null && motionEvent.getAction() == 3))) {
            setInterceptTouchEventEnable(false);
        }
        if (!this.m && this.l) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        if (view instanceof m) {
            m mVar = (m) view;
            mVar.a(this.j);
            mVar.c(this.i);
        }
        super.onViewAdded(view);
    }

    public final void setEnableDispatchEvent(boolean z) {
        this.n = z;
    }

    public final void setInterceptTouchEventEnable(boolean z) {
        this.m = z;
        if (z) {
            this.o = null;
            this.p = 0;
            this.q = 0;
        }
    }

    @Override // androidx.recyclerview.widget.COUIRecyclerView
    public void setOverScrollEnable(boolean z) {
        super.setOverScrollEnable(z);
        this.l = z;
    }
}
