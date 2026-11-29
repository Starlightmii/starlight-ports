package com.oplus.systemui.plugins.seedling.capsule.ui.view;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.heytap.log.strategy.f;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.r8.AbstractC0266ij;
import com.oplus.systemui.plugins.r8.H6;
import com.oplus.systemui.plugins.r8.O3;
import com.oplus.systemui.plugins.seedling.animatorscenes.AnimatorSceneType;
import com.oplus.systemui.plugins.seedling.base.m;
import com.oplus.systemui.plugins.seedling.capsule.data.model.ContentState;
import com.oplus.systemui.plugins.seedling.capsule.h;
import com.oplus.systemui.plugins.seedling.capsule.j;
import com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.B;
import com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.u;
import com.oplus.systemui.plugins.seedling.data.config.n;
import com.oplus.systemui.plugins.seedling.statemachine.i;
import com.oplus.systemui.plugins.seedling.util.g;
import com.oplus.view.OplusSmoothRoundedManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class CapsuleContainer extends FrameLayout implements m {
    public static final /* synthetic */ int y = 0;
    public int b;
    public int c;
    public int d;
    public int e;
    public float f;
    public Integer g;
    public FrameLayout h;
    public ImageView i;
    public ImageView j;
    public final ArrayList k;
    public String l;
    public ContentState m;
    public u n;
    public boolean o;
    public boolean p;
    public O3 q;
    public float r;
    public boolean s;
    public boolean t;
    public boolean u;
    public h v;
    public final a w;
    public boolean x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CapsuleContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.g = 0;
        this.k = new ArrayList();
        this.l = "";
        this.m = ContentState.b;
        this.w = new a(this, 0);
    }

    public static void d(CapsuleContainer capsuleContainer) {
        float dimension = capsuleContainer.getResources().getDimension(R.dimen.capsule_miniview_movement_distance) * capsuleContainer.getRandomGear();
        o.t("Capsule", "CapsuleContainer", "startMiniViewMovement: moveDistance=" + dimension);
        ViewPropertyAnimator duration = capsuleContainer.getLeftMoon().animate().translationX(-dimension).setDuration(300L);
        PathInterpolator pathInterpolator = g.b;
        duration.setInterpolator(pathInterpolator).start();
        capsuleContainer.getRightMoon().animate().translationX(dimension).setDuration(300L).setInterpolator(pathInterpolator).start();
        if (capsuleContainer.j()) {
            a aVar = capsuleContainer.w;
            capsuleContainer.removeCallbacks(aVar);
            Object obj = n.h;
            capsuleContainer.postDelayed(aVar, f.z().d().b);
        }
    }

    private final O3 getCardFeedBackHelper() {
        if (this.q == null) {
            this.q = new O3(this);
        }
        O3 o3 = this.q;
        Intrinsics.checkNotNull(o3);
        return o3;
    }

    private final int getDefaultMaxHeight() {
        return ((Boolean) com.oplus.systemui.plugins.common.config.a.j.getValue()).booleanValue() ? getResources().getDimensionPixelSize(R.dimen.capsule_layout_max_height_high) : getResources().getDimensionPixelSize(R.dimen.capsule_layout_max_height);
    }

    private final int getDesiredCapsuleViewHeight() {
        int i = this.c;
        return i > 0 ? i : getDefaultMaxHeight();
    }

    private final int getRandomGear() {
        AbstractC0266ij.b.getClass();
        return AbstractC0266ij.c.d();
    }

    private final void setMiniContentView(View view) {
        getMiniView().removeAllViews();
        if (view != null) {
            ViewParent parent = view.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(view);
            }
            getMiniView().addView(view, new FrameLayout.LayoutParams(-1, -1));
        }
    }

    @Override // com.oplus.systemui.plugins.seedling.base.m
    public final void a(boolean z) {
        this.p = z;
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            KeyEvent.Callback childAt = getChildAt(i);
            if (childAt instanceof m) {
                ((m) childAt).a(z);
            }
        }
    }

    @Override // com.oplus.systemui.plugins.seedling.base.m
    public final void b(float f) {
        this.f = f;
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            KeyEvent.Callback childAt = getChildAt(i);
            if (childAt instanceof m) {
                ((m) childAt).b(f);
            }
        }
        if (f < 0.15f) {
            getLeftMoon().setImageTintList(ColorStateList.valueOf(getContext().getResources().getColor(R.color.capsule_moon_light_color)));
            getRightMoon().setImageTintList(ColorStateList.valueOf(getContext().getResources().getColor(R.color.capsule_moon_light_color)));
        } else {
            getLeftMoon().setImageTintList(ColorStateList.valueOf(getContext().getResources().getColor(R.color.capsule_moon_dark_color)));
            getRightMoon().setImageTintList(ColorStateList.valueOf(getContext().getResources().getColor(R.color.capsule_moon_dark_color)));
        }
    }

    @Override // com.oplus.systemui.plugins.seedling.base.m
    public final void c(boolean z) {
        this.o = z;
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            KeyEvent.Callback childAt = getChildAt(i);
            if (childAt instanceof m) {
                ((m) childAt).c(z);
            }
        }
    }

    public final boolean e() {
        return !this.k.isEmpty() || j() || this.m == ContentState.d;
    }

    public final CapsuleView f(String key) {
        Object obj;
        Intrinsics.checkNotNullParameter(key, "key");
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        int i = 0;
        do {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i);
            i++;
        } while (!Intrinsics.areEqual(((com.oplus.systemui.plugins.seedling.capsule.ui.model.g) obj).a, key));
        com.oplus.systemui.plugins.seedling.capsule.ui.model.g gVar = (com.oplus.systemui.plugins.seedling.capsule.ui.model.g) obj;
        ViewParent parent = gVar != null ? gVar.b.getParent() : null;
        if (parent instanceof CapsuleView) {
            return (CapsuleView) parent;
        }
        return null;
    }

    public final Pair g(int i) {
        int i2;
        int measuredHeight = (getMeasuredHeight() - i) / 2;
        int i3 = this.d;
        if (i3 >= 0 && i3 < (i2 = this.e) && i2 <= i) {
            return new Pair(Integer.valueOf(i3 + measuredHeight), Integer.valueOf(measuredHeight + this.e));
        }
        StringBuilder sbN = com.heytap.log.a.n("getCutoutTopBottom: blankTop=", i3, this.e, " blankBottom=", " capsuleViewHeight=");
        sbN.append(i);
        o.B("Capsule", "CapsuleContainer", sbN.toString(), 8);
        int dimensionPixelOffset = getResources().getDimensionPixelOffset(R.dimen.capsule_appear_init_width_height);
        return new Pair(Integer.valueOf((getMeasuredHeight() - dimensionPixelOffset) / 2), Integer.valueOf((getMeasuredHeight() + dimensionPixelOffset) / 2));
    }

    public final int getBlankWidth() {
        return this.b;
    }

    public final int getCapsuleViewNum() {
        return this.k.size();
    }

    public final h getController() {
        return this.v;
    }

    public final ImageView getLeftMoon() {
        ImageView imageView = this.i;
        if (imageView != null) {
            return imageView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("leftMoon");
        return null;
    }

    public final int getMaxHeight() {
        return this.c;
    }

    public final FrameLayout getMiniView() {
        FrameLayout frameLayout = this.h;
        if (frameLayout != null) {
            return frameLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("miniView");
        return null;
    }

    public final float getMoonTransitionY() {
        return this.r;
    }

    public final ImageView getRightMoon() {
        ImageView imageView = this.j;
        if (imageView != null) {
            return imageView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rightMoon");
        return null;
    }

    public List<String> getShowingKeyList() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.k;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(((com.oplus.systemui.plugins.seedling.capsule.ui.model.g) obj).a);
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10, types: [com.oplus.systemui.plugins.seedling.capsule.data.model.e] */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r13v3, types: [com.oplus.systemui.plugins.seedling.capsule.data.repo.e] */
    /* JADX WARN: Type inference failed for: r16v0, types: [android.graphics.Rect, com.oplus.systemui.plugins.common.util.d] */
    /* JADX WARN: Type inference failed for: r18v0, types: [android.view.View, android.view.ViewGroup, com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleContainer, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Iterable, java.lang.Object, java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [android.view.View] */
    public final void h(com.oplus.systemui.plugins.seedling.capsule.ui.model.f uiState, boolean z) {
        ?? r5;
        Throwable th;
        CapsuleView capsuleView;
        Object obj;
        com.oplus.systemui.plugins.seedling.capsule.ui.model.g gVar;
        com.heytap.log.collect.auto.d dVar;
        com.heytap.log.collect.auto.d dVar2;
        String str;
        Object next;
        Intrinsics.checkNotNullParameter(uiState, "uiState");
        o.t("Capsule", "CapsuleContainer", "handleUiStateChanged: uiState=" + uiState + " keepCurrent: " + z + " oldContentState:" + this.m + " oldCurrentKey=" + this.l);
        ContentState contentState = this.m;
        this.m = uiState.c;
        String str2 = this.l;
        this.l = (z && contentState == ContentState.b) ? str2 : uiState.b;
        ?? r2 = uiState.a;
        int size = r2.size();
        int i = this.b;
        int i2 = this.c;
        StringBuilder sbN = com.heytap.log.a.n("handleViewListChanged: size=", size, i, " blankWidth: ", ", maxHeight: ");
        sbN.append(i2);
        Throwable th2 = null;
        o.d("Capsule", "CapsuleContainer", sbN.toString(), null, 8);
        ArrayList arrayList = this.k;
        arrayList.clear();
        arrayList.addAll(r2);
        ArrayList arrayList2 = new ArrayList();
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt instanceof CapsuleView) {
                com.oplus.systemui.plugins.seedling.capsule.ui.model.g viewItem = ((CapsuleView) childAt).getViewItem();
                if (viewItem == null) {
                    arrayList2.add(childAt);
                } else {
                    Iterator it = r2.iterator();
                    do {
                        boolean zHasNext = it.hasNext();
                        str = viewItem.a;
                        if (!zHasNext) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!Intrinsics.areEqual(((com.oplus.systemui.plugins.seedling.capsule.ui.model.g) next).a, str));
                    com.oplus.systemui.plugins.seedling.capsule.ui.model.g gVar2 = (com.oplus.systemui.plugins.seedling.capsule.ui.model.g) next;
                    if (gVar2 == null) {
                        if (Intrinsics.areEqual(this.l, str)) {
                            arrayList.add(viewItem);
                        } else {
                            arrayList2.add(childAt);
                        }
                    } else if (!Intrinsics.areEqual(gVar2.b, viewItem.b)) {
                        arrayList2.add(childAt);
                    }
                }
            }
        }
        int size2 = arrayList2.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList2.get(i4);
            i4++;
            CapsuleView capsuleView2 = (CapsuleView) obj2;
            u uVar = this.n;
            if (uVar != null) {
                com.oplus.systemui.plugins.seedling.capsule.ui.model.g viewItem2 = capsuleView2.getViewItem();
                String str3 = viewItem2 != null ? viewItem2.a : null;
                if (str3 != null) {
                }
            }
            com.oplus.systemui.plugins.seedling.capsule.ui.model.g gVar3 = capsuleView2.g;
            if (gVar3 != null) {
                ((com.oplus.systemui.plugins.seedling.capsule.data.repo.e) gVar3.f).d(gVar3.b, null);
            }
            com.oplus.systemui.plugins.seedling.capsule.ui.model.g gVar4 = capsuleView2.g;
            if (gVar4 != null && (dVar2 = gVar4.g) != null) {
                dVar2.E();
            }
            capsuleView2.c(false);
            capsuleView2.g = null;
            capsuleView2.removeAllViews();
            removeView(capsuleView2);
        }
        int i5 = 0;
        for (Object obj3 : r2) {
            int i6 = i5 + 1;
            if (i5 < 0) {
                Throwable th3 = th2;
                H6.V();
                throw th3;
            }
            com.oplus.systemui.plugins.seedling.capsule.ui.model.g viewItem3 = (com.oplus.systemui.plugins.seedling.capsule.ui.model.g) obj3;
            View view = viewItem3.b;
            if (view.getParent() instanceof CapsuleView) {
                ViewParent parent = view.getParent();
                Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleView");
                capsuleView = (CapsuleView) parent;
                th = th2;
            } else {
                View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.seedling_capsule_view, (ViewGroup) this, false);
                Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleView");
                CapsuleView capsuleView3 = (CapsuleView) viewInflate;
                capsuleView3.setTranslationZ(1.0f);
                ?? r13 = (com.oplus.systemui.plugins.seedling.capsule.data.repo.e) viewItem3.f;
                r13.b(view, false);
                r13.a(this.b, view);
                r13.c(view, this.c);
                Intrinsics.checkNotNullParameter(viewItem3, "viewItem");
                capsuleView3.g = viewItem3;
                ?? r10 = capsuleView3.c ? th2 : capsuleView3;
                View view2 = viewItem3.b;
                r13.d(view2, r10);
                if (capsuleView3.isAttachedToWindow() && (gVar = capsuleView3.g) != null && (dVar = gVar.g) != null) {
                    dVar.I();
                }
                capsuleView3.removeAllViews();
                capsuleView3.addView(view2);
                u uVar2 = this.n;
                if (uVar2 != null) {
                    String key = viewItem3.a;
                    Intrinsics.checkNotNullParameter(key, "key");
                    B viewModel = (B) uVar2.r.get(key);
                    if (viewModel == null) {
                        viewModel = new B(uVar2.a, uVar2.l);
                        ArrayList arrayList3 = uVar2.m;
                        int size3 = arrayList3.size();
                        th = th2;
                        int i7 = 0;
                        do {
                            if (i7 >= size3) {
                                obj = th;
                                break;
                            } else {
                                obj = arrayList3.get(i7);
                                i7++;
                            }
                        } while (!Intrinsics.areEqual(((com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj).a, key));
                        com.oplus.systemui.plugins.seedling.capsule.data.model.a model = (com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj;
                        if (model != null) {
                            Intrinsics.checkNotNullParameter(model, "model");
                            viewModel.b = model;
                        }
                        uVar2.r.put(key, viewModel);
                    } else {
                        th = th2;
                    }
                    Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                    capsuleView3.b = viewModel;
                    com.heytap.log.core.bean.c cVar = new com.heytap.log.core.bean.c(26);
                    if (!Intrinsics.areEqual(cVar, viewModel.c)) {
                        viewModel.c = cVar;
                    }
                } else {
                    th = th2;
                }
                capsuleView = capsuleView3;
            }
            ViewParent parent2 = capsuleView.getParent();
            if (parent2 == null) {
                addView(capsuleView, i6);
            } else if (Intrinsics.areEqual(parent2, (Object) this)) {
                int iIndexOfChild = indexOfChild(capsuleView);
                if (i5 != (iIndexOfChild <= 0 ? -1 : iIndexOfChild - 1)) {
                    removeView(capsuleView);
                    addView(capsuleView, i6);
                }
            } else {
                o.B("Capsule", "CapsuleContainer", "handleViewListChanged: has wrong parent! parent=" + parent2, 8);
                if (parent2 instanceof ViewGroup) {
                    ((ViewGroup) parent2).removeView(capsuleView);
                    addView(capsuleView, i6);
                }
            }
            i5 = i6;
            th2 = th;
        }
        ?? r16 = th2;
        if (arrayList.isEmpty()) {
            j.b = r16;
        }
        o.d("Capsule", "CapsuleContainer", "handleViewHiddenStateChanged: currKey=" + this.l + " contentState=" + this.m, r16, 8);
        boolean z2 = this.m != ContentState.b;
        int size4 = arrayList.size();
        int i8 = 0;
        while (i8 < size4) {
            Object obj4 = arrayList.get(i8);
            i8++;
            com.oplus.systemui.plugins.seedling.capsule.ui.model.g gVar5 = (com.oplus.systemui.plugins.seedling.capsule.ui.model.g) obj4;
            ViewParent parent3 = gVar5.b.getParent();
            if (parent3 instanceof CapsuleView) {
                ((CapsuleView) parent3).setHidden(!Intrinsics.areEqual(this.l, gVar5.a) || z2);
            }
        }
        boolean zB = uiState.b();
        if (this.m == ContentState.d) {
            getLeftMoon().setVisibility(8);
            getRightMoon().setVisibility(8);
        } else {
            setMoonViewShown(zB);
        }
        if (!Intrinsics.areEqual(str2, this.l)) {
            int size5 = arrayList.size();
            int i9 = 0;
            do {
                if (i9 >= size5) {
                    r5 = r16;
                    break;
                } else {
                    r5 = arrayList.get(i9);
                    i9++;
                }
            } while (!Intrinsics.areEqual(((com.oplus.systemui.plugins.seedling.capsule.ui.model.g) r5).a, this.l));
            com.oplus.systemui.plugins.seedling.capsule.ui.model.g gVar6 = (com.oplus.systemui.plugins.seedling.capsule.ui.model.g) r5;
            setMiniContentView(gVar6 != null ? gVar6.c : r16);
        }
        setCapsuleMiniViewShown(this.m == ContentState.c);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0017  */
    public final boolean i(MotionEvent event) {
        boolean z;
        if (event != null) {
            if (j.b != null) {
                Intrinsics.checkNotNullParameter(event, "event");
                Rect rect = j.b;
                if (rect == null) {
                    z = false;
                } else {
                    int x = (int) event.getX();
                    int y2 = (int) event.getY();
                    if (x <= rect.left || x >= rect.right || y2 >= rect.bottom) {
                        z = false;
                    } else {
                        z = true;
                    }
                }
                this.x = z;
            }
            int x2 = (int) event.getX();
            int y3 = (int) event.getY();
            int left = getLeft() + 1;
            if (x2 < getRight() && left <= x2 && y3 < getBottom()) {
                return true;
            }
        }
        return false;
    }

    public final boolean j() {
        return getMiniView().getVisibility() == 0;
    }

    public final void k() {
        u uVar;
        o.t("Capsule", "CapsuleContainer", "onSwipeLeft");
        if (e() && (uVar = this.n) != null) {
            uVar.k(com.oplus.systemui.plugins.seedling.capsule.ui.model.c.c);
        }
    }

    public final void l() {
        u uVar;
        o.t("Capsule", "CapsuleContainer", "onSwipeRight");
        if (e() && (uVar = this.n) != null) {
            uVar.k(com.oplus.systemui.plugins.seedling.capsule.ui.model.d.c);
        }
    }

    public final void m(MotionEvent motionEvent) {
        getCardFeedBackHelper().a(motionEvent);
        this.u = true;
        o.t("Capsule", "CapsuleContainer", "onTouchDown");
    }

    public final void n() {
        if (this.u) {
            this.u = false;
            getCardFeedBackHelper().b();
        }
        o.t("Capsule", "CapsuleContainer", "onTouchUp");
    }

    public final void o() {
        if (getLeftMoon().getVisibility() == 0) {
            com.heytap.log.core.bean.c.h(7, 0.0f, 0.0f, 0.0f).a(getLeftMoon());
        }
        if (getRightMoon().getVisibility() == 0) {
            com.heytap.log.core.bean.c.h(7, 0.0f, 0.0f, 0.0f).a(getRightMoon());
        }
        CapsuleView capsuleViewF = f(this.l);
        if (capsuleViewF != null) {
            int measuredWidth = (int) ((getMeasuredWidth() - capsuleViewF.getMeasuredWidth()) / 2.0f);
            int measuredHeight = (int) ((getMeasuredHeight() - capsuleViewF.getMeasuredHeight()) / 2.0f);
            com.heytap.log.core.bean.c.g(measuredWidth, measuredHeight, capsuleViewF.getMeasuredWidth() + measuredWidth, capsuleViewF.getMeasuredHeight() + measuredHeight).a(capsuleViewF);
            com.oplus.systemui.plugins.seedling.capsule.ui.model.g viewItem = capsuleViewF.getViewItem();
            if (viewItem != null) {
                com.heytap.log.core.bean.c.f(0.0f, 0.0f, 0.0f, 0.0f, 31).a(viewItem.b);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.n != null) {
            AnimatorSceneType animatorSceneType = i.a.a.j;
            if (animatorSceneType == AnimatorSceneType.CAPSULE_SEIZE || animatorSceneType == AnimatorSceneType.CAPSULE_APPEAR) {
                o.t("Capsule", "BaseCapsuleContainerViewModel", "onChanged: interruptCurEvent animationType=" + animatorSceneType + "!");
                i.d();
            }
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.h = (FrameLayout) requireViewById(R.id.mimi_view);
        getMiniView().setBackground(getContext().getResources().getDrawable((OplusSmoothRoundedManager.isSmoothRadiusOn() && com.oplus.systemui.plugins.common.util.a.b()) ? R.drawable.mini_view_smooth_bg_ic : R.drawable.capsule_view_bg_ic, null));
        this.i = (ImageView) requireViewById(R.id.left_moon);
        this.j = (ImageView) requireViewById(R.id.right_moon);
        if (com.oplus.systemui.plugins.seedling.util.f.a) {
            post(new a(this, 1));
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        int measuredWidth = 0;
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                if (childAt instanceof CapsuleView) {
                    int width = this.s | this.t ? ((CapsuleView) childAt).getWidth() : ((CapsuleView) childAt).getMeasuredWidth();
                    int height = this.s | this.t ? ((CapsuleView) childAt).getHeight() : ((CapsuleView) childAt).getMeasuredHeight();
                    int measuredWidth2 = (getMeasuredWidth() - width) / 2;
                    int measuredHeight = (getMeasuredHeight() - height) / 2;
                    CapsuleView capsuleView = (CapsuleView) childAt;
                    capsuleView.layout(measuredWidth2, measuredHeight, measuredWidth2 + width, height + measuredHeight);
                    measuredWidth = ((!this.s && !this.t) || capsuleView.getVisibility() != 0) ? (capsuleView.getWidthChanging() && capsuleView.getVisibility() == 0) ? capsuleView.getMeasuredWidth() - capsuleView.getCapsuleDrawableWidth() : 0 : capsuleView.getMeasuredWidth() - width;
                } else if (Intrinsics.areEqual(childAt, getMiniView())) {
                    int measuredWidth3 = (getMeasuredWidth() - childAt.getMeasuredWidth()) / 2;
                    int measuredHeight2 = ((getMeasuredHeight() - getDesiredCapsuleViewHeight()) / 2) + this.d;
                    childAt.layout(measuredWidth3, measuredHeight2, childAt.getMeasuredWidth() + measuredWidth3, childAt.getMeasuredHeight() + measuredHeight2);
                }
            }
        }
        if (getLeftMoon().getVisibility() != 8) {
            int paddingLeft = getPaddingLeft();
            int measuredHeight3 = (getMeasuredHeight() - getLeftMoon().getMeasuredHeight()) / 2;
            getLeftMoon().layout(paddingLeft, measuredHeight3, getLeftMoon().getMeasuredWidth() + paddingLeft, getLeftMoon().getMeasuredHeight() + measuredHeight3);
            if (measuredWidth != 0) {
                getLeftMoon().setTranslationX(measuredWidth / 2.0f);
            }
        }
        if (getRightMoon().getVisibility() != 8) {
            int measuredWidth4 = getMeasuredWidth() - getPaddingRight();
            int measuredHeight4 = (getMeasuredHeight() - getRightMoon().getMeasuredHeight()) / 2;
            getRightMoon().layout(measuredWidth4 - getRightMoon().getMeasuredWidth(), measuredHeight4, measuredWidth4, getRightMoon().getMeasuredHeight() + measuredHeight4);
            if (measuredWidth != 0) {
                getRightMoon().setTranslationX((-measuredWidth) / 2.0f);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        CapsuleContainer capsuleContainer;
        int i3;
        int i4;
        int iCombineMeasuredStates;
        int iMax;
        int iMax2;
        int childCount = getChildCount();
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        while (i5 < childCount) {
            View childAt = this.getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                if (childAt instanceof CapsuleView) {
                    capsuleContainer = this;
                    i3 = i;
                    i4 = i2;
                    capsuleContainer.measureChildWithMargins(childAt, i3, 0, i4, 0);
                    CapsuleView capsuleView = (CapsuleView) childAt;
                    if (!capsuleView.c) {
                        ViewGroup.LayoutParams layoutParams = capsuleView.getLayoutParams();
                        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                        iMax = Math.max(i7, capsuleView.getMeasuredWidth() + layoutParams2.leftMargin + layoutParams2.rightMargin);
                        iMax2 = Math.max(i8, capsuleView.getMeasuredHeight() + layoutParams2.topMargin + layoutParams2.bottomMargin);
                        iCombineMeasuredStates = View.combineMeasuredStates(i9, capsuleView.getMeasuredState());
                    }
                } else {
                    capsuleContainer = this;
                    i3 = i;
                    i4 = i2;
                    if (Intrinsics.areEqual(childAt, capsuleContainer.getMiniView())) {
                        capsuleContainer.measureChildWithMargins(childAt, i3, 0, i4, 0);
                        ViewGroup.LayoutParams layoutParams3 = childAt.getLayoutParams();
                        Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) layoutParams3;
                        iMax = Math.max(i7, childAt.getMeasuredWidth() + layoutParams4.leftMargin + layoutParams4.rightMargin);
                        iMax2 = Math.max(i8, childAt.getMeasuredHeight() + layoutParams4.topMargin + layoutParams4.bottomMargin);
                        iCombineMeasuredStates = View.combineMeasuredStates(i9, childAt.getMeasuredState());
                    } else {
                        capsuleContainer.measureChildWithMargins(childAt, i3, 0, i4, 0);
                        ViewGroup.LayoutParams layoutParams5 = childAt.getLayoutParams();
                        Intrinsics.checkNotNull(layoutParams5, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                        FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) layoutParams5;
                        int measuredWidth = childAt.getMeasuredWidth() + layoutParams6.leftMargin + layoutParams6.rightMargin + i6;
                        int iMax3 = Math.max(i8, childAt.getMeasuredHeight() + layoutParams6.topMargin + layoutParams6.bottomMargin);
                        iCombineMeasuredStates = View.combineMeasuredStates(i9, childAt.getMeasuredState());
                        i8 = iMax3;
                        i6 = measuredWidth;
                    }
                    i9 = iCombineMeasuredStates;
                }
                i8 = iMax2;
                i7 = iMax;
                i9 = iCombineMeasuredStates;
            } else {
                capsuleContainer = this;
                i3 = i;
                i4 = i2;
            }
            i5++;
            this = capsuleContainer;
            i = i3;
            i2 = i4;
        }
        CapsuleContainer capsuleContainer2 = this;
        int i10 = i2;
        int paddingRight = i6 + i7;
        if (paddingRight > 0) {
            paddingRight += capsuleContainer2.getPaddingRight() + capsuleContainer2.getPaddingLeft();
        }
        capsuleContainer2.setMeasuredDimension(View.MeasureSpec.makeMeasureSpec(paddingRight, 1073741824), View.resolveSizeAndState(i8, i10, i9 << 16));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        if (view instanceof m) {
            o.d("Capsule", "CapsuleContainer", "onViewAdded: " + view + ", " + this.o + ", " + this.p + " " + this.f, null, 8);
            m mVar = (m) view;
            mVar.c(this.o);
            mVar.a(this.p);
            mVar.b(this.f);
        }
        super.onViewAdded(view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public final void onViewRemoved(View view) {
        if (view instanceof m) {
            m mVar = (m) view;
            mVar.c(false);
            mVar.a(false);
        }
        super.onViewRemoved(view);
    }

    public final void p() {
        CapsuleView capsuleViewF = f(this.l);
        if (capsuleViewF != null) {
            o.t("Capsule", "CapsuleContainer", "reset capsule view");
            if (capsuleViewF.getMeasuredWidth() == capsuleViewF.getWidth() && capsuleViewF.getMeasuredHeight() == capsuleViewF.getHeight()) {
                return;
            }
            int measuredWidth = (int) ((getMeasuredWidth() - capsuleViewF.getMeasuredWidth()) / 2.0f);
            int measuredHeight = (int) ((getMeasuredHeight() - capsuleViewF.getMeasuredHeight()) / 2.0f);
            capsuleViewF.setLeftTopRightBottom(measuredWidth, measuredHeight, capsuleViewF.getMeasuredWidth() + measuredWidth, capsuleViewF.getMeasuredHeight() + measuredHeight);
        }
    }

    public final void setCapsuleMiniViewShown(boolean z) {
        getMiniView().setVisibility(z ? 0 : 8);
        a aVar = this.w;
        removeCallbacks(aVar);
        if (z) {
            Object obj = n.h;
            postDelayed(aVar, f.z().d().b);
        }
    }

    public final void setController(h hVar) {
        this.v = hVar;
    }

    public final void setHotAreaClick(boolean z) {
        this.x = z;
    }

    public final void setIsAnimatorContinuity(boolean z) {
        this.t = z;
    }

    public final void setIsAnimatorRunning(boolean z) {
        this.s = z;
    }

    public final void setMoonViewShown(boolean z) {
        getLeftMoon().setVisibility(z ? 0 : 8);
        getRightMoon().setVisibility(z ? 0 : 8);
    }
}
