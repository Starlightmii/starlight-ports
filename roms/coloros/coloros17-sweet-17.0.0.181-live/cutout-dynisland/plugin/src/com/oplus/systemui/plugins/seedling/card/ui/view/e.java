package com.oplus.systemui.plugins.seedling.card.ui.view;

import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.graphics.Region;
import android.util.Property;
import android.view.AttachedSurfaceControl;
import android.view.DisplayCutout;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.C0645w7;
import com.oplus.systemui.plugins.seedling.animatorscenes.C0784s;
import com.oplus.systemui.plugins.seedling.card.ui.model.l;
import com.oplus.systemui.plugins.seedling.card.ui.viewmodel.o;
import com.oplus.systemui.plugins.seedling.card.ui.viewmodel.s;
import com.oplus.systemui.plugins.seedling.plugin.ContextHandler;
import com.oplus.systemui.plugins.seedling.state.q;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class e extends FrameLayout {
    public o b;
    public CardContainer c;
    public InstantContainer d;
    public int e;
    public int f;
    public DisplayCutout g;
    public final Rect h;
    public final C0645w7 i;
    public final d j;
    public ObjectAnimator k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(Context context) {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = context.getDisplay().getRotation();
        this.h = new Rect();
        this.i = new C0645w7(1073756804);
        this.j = new d(this);
    }

    public final void a(boolean z) {
        InstantContainer instantContainer;
        float fG;
        InstantContainer instantContainer2;
        com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "CardContainerRoot", "updateContainerLp. curState: ".concat(com.oplus.systemui.plugins.seedling.statemachine.i.b()), null, 8);
        if (!z || this.e != 2 || ((!Intrinsics.areEqual(com.oplus.systemui.plugins.seedling.statemachine.i.b(), "INSTANT_CARD_STATE") || (instantContainer2 = getInstantContainer()) == null || !instantContainer2.l()) && !Intrinsics.areEqual(com.oplus.systemui.plugins.seedling.statemachine.i.b(), "CARD_STATE") && !Intrinsics.areEqual(com.oplus.systemui.plugins.seedling.statemachine.i.b(), "CARD_STATE_AUTO") && !Intrinsics.areEqual(com.oplus.systemui.plugins.seedling.statemachine.i.b(), "CARD_STATE_MANUAL"))) {
            g();
            f();
            if (Intrinsics.areEqual(com.oplus.systemui.plugins.seedling.statemachine.i.b(), "INSTANT_CARD_STATE") && (instantContainer = this.d) != null) {
                instantContainer.s();
            }
            d();
            return;
        }
        if (q.i.D().c.g == 2) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            fG = 0 - com.oplus.systemui.plugins.seedling.util.c.g(context);
        } else {
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            fG = com.oplus.systemui.plugins.seedling.util.c.g(context2);
        }
        ObjectAnimator objectAnimator = this.k;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(this, PropertyValuesHolder.ofFloat((Property<?, Float>) FrameLayout.TRANSLATION_Y, getTranslationY(), fG));
        objectAnimatorOfPropertyValuesHolder.setDuration(200L);
        objectAnimatorOfPropertyValuesHolder.setInterpolator(com.oplus.systemui.plugins.seedling.util.g.c);
        objectAnimatorOfPropertyValuesHolder.addListener(new C0784s(3, this));
        this.k = objectAnimatorOfPropertyValuesHolder;
        objectAnimatorOfPropertyValuesHolder.start();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:57:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:60:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:67:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:71:0x00db  */
    /* JADX WARN: Code duplicated, block: B:73:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:75:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:80:0x010d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:83:0x0113  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final boolean b(MotionEvent event) {
        float f;
        s sVar;
        View instantView;
        float y;
        CardContainer cardContainer;
        float translationY;
        boolean z;
        Rect rect;
        int x;
        boolean z2;
        o oVar;
        com.oplus.systemui.plugins.seedling.card.ui.viewmodel.h hVar;
        if (event != null && event.getAction() == 4) {
            if (event.getX() != 0.0f || event.getY() != 0.0f || event.getToolType(0) != 0) {
                String strB = com.oplus.systemui.plugins.seedling.statemachine.i.b();
                switch (strB.hashCode()) {
                    case -1900669310:
                        if (strB.equals("CARD_STATE")) {
                            y = event.getY();
                            cardContainer = this.c;
                            if (cardContainer != null) {
                                translationY = cardContainer.getTranslationY();
                            } else {
                                translationY = 0.0f;
                            }
                            if (y <= translationY || event.getY() <= 0.0f) {
                                z = true;
                            } else {
                                z = false;
                            }
                            boolean z3 = com.oplus.systemui.plugins.seedling.capsule.j.a;
                            Intrinsics.checkNotNullParameter(event, "event");
                            rect = com.oplus.systemui.plugins.seedling.capsule.j.b;
                            if (rect == null) {
                                z2 = false;
                            } else {
                                x = (int) event.getX();
                                int y2 = (int) event.getY();
                                if ((x < rect.left && x <= rect.right) || y2 >= rect.bottom) {
                                    z2 = false;
                                }
                            }
                            com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "CardContainerRoot", "handleTouchEventForCard, ACTION_OUTSIDE touchNotOnStatusBar: " + z + ", touchNotInHotArea: " + z2, null, 8);
                            if (!z || z2) {
                                oVar = this.b;
                                if (oVar != null && (hVar = oVar.c) != null) {
                                    hVar.f(com.oplus.systemui.plugins.seedling.card.ui.model.d.g);
                                }
                                return true;
                            }
                        }
                        break;
                    case -1698707520:
                        if (strB.equals("INSTANT_CARD_STATE")) {
                            float y3 = event.getY();
                            InstantContainer instantContainer = this.d;
                            if (instantContainer == null || (instantView = instantContainer.getInstantView()) == null) {
                                f = 0.0f;
                            } else {
                                ViewGroup.LayoutParams layoutParams = instantView.getLayoutParams();
                                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                                f = marginLayoutParams != null ? marginLayoutParams.topMargin : 0;
                            }
                            boolean z4 = y3 > f || event.getY() <= 0.0f;
                            com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "CardContainerRoot", AbstractC0517rj.j("handleTouchEventForInstant, action: ACTION_OUTSIDE touchNotOnStatusBar: ", z4), null, 8);
                            if (z4) {
                                o oVar2 = this.b;
                                if (oVar2 != null && (sVar = oVar2.d) != null) {
                                    sVar.g(l.f);
                                    return true;
                                }
                                return true;
                            }
                        }
                        break;
                    case -1596507828:
                        if (strB.equals("CARD_STATE_AUTO")) {
                            y = event.getY();
                            cardContainer = this.c;
                            if (cardContainer != null) {
                                translationY = cardContainer.getTranslationY();
                            } else {
                                translationY = 0.0f;
                            }
                            if (y <= translationY) {
                                z = true;
                            } else {
                                z = true;
                            }
                            boolean z5 = com.oplus.systemui.plugins.seedling.capsule.j.a;
                            Intrinsics.checkNotNullParameter(event, "event");
                            rect = com.oplus.systemui.plugins.seedling.capsule.j.b;
                            if (rect == null) {
                                z2 = false;
                            } else {
                                x = (int) event.getX();
                                int y4 = (int) event.getY();
                                z2 = x < rect.left ? true : true;
                            }
                            com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "CardContainerRoot", "handleTouchEventForCard, ACTION_OUTSIDE touchNotOnStatusBar: " + z + ", touchNotInHotArea: " + z2, null, 8);
                            if (!z) {
                            }
                            oVar = this.b;
                            if (oVar != null) {
                                hVar.f(com.oplus.systemui.plugins.seedling.card.ui.model.d.g);
                            }
                            return true;
                        }
                        break;
                    case -615789533:
                        if (strB.equals("CARD_STATE_MANUAL")) {
                            y = event.getY();
                            cardContainer = this.c;
                            if (cardContainer != null) {
                                translationY = cardContainer.getTranslationY();
                            } else {
                                translationY = 0.0f;
                            }
                            if (y <= translationY) {
                                z = true;
                            } else {
                                z = true;
                            }
                            boolean z6 = com.oplus.systemui.plugins.seedling.capsule.j.a;
                            Intrinsics.checkNotNullParameter(event, "event");
                            rect = com.oplus.systemui.plugins.seedling.capsule.j.b;
                            if (rect == null) {
                                z2 = false;
                            } else {
                                x = (int) event.getX();
                                int y5 = (int) event.getY();
                                if (x < rect.left) {
                                }
                            }
                            com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "CardContainerRoot", "handleTouchEventForCard, ACTION_OUTSIDE touchNotOnStatusBar: " + z + ", touchNotInHotArea: " + z2, null, 8);
                            if (!z) {
                            }
                            oVar = this.b;
                            if (oVar != null) {
                                hVar.f(com.oplus.systemui.plugins.seedling.card.ui.model.d.g);
                            }
                            return true;
                        }
                        break;
                }
            } else {
                com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "CardContainerRoot", "handleTouchEventForCard, toolType unknown.");
                return false;
            }
        }
        return false;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void c(String reason) {
        o oVar;
        s sVar;
        com.oplus.systemui.plugins.seedling.card.ui.viewmodel.h hVar;
        Intrinsics.checkNotNullParameter(reason, "reason");
        com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "CardContainerRoot", "notify navigationKey, " + reason, null, 8);
        String strB = com.oplus.systemui.plugins.seedling.statemachine.i.b();
        switch (strB.hashCode()) {
            case -1900669310:
                if (!strB.equals("CARD_STATE")) {
                    return;
                }
                break;
            case -1698707520:
                if (!strB.equals("INSTANT_CARD_STATE") || (oVar = this.b) == null || (sVar = oVar.d) == null) {
                    return;
                }
                sVar.g(l.j);
                return;
            case -1596507828:
                if (!strB.equals("CARD_STATE_AUTO")) {
                    return;
                }
                break;
            case -615789533:
                if (!strB.equals("CARD_STATE_MANUAL")) {
                    return;
                }
                break;
            default:
                return;
        }
        o oVar2 = this.b;
        if (oVar2 == null || (hVar = oVar2.c) == null) {
            return;
        }
        hVar.f(com.oplus.systemui.plugins.seedling.card.ui.model.f.g);
    }

    public final void d() {
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        d dVar = this.j;
        viewTreeObserver.removeOnGlobalLayoutListener(dVar);
        CardContainer cardContainer = this.c;
        if (cardContainer == null) {
            return;
        }
        if (!cardContainer.isLaidOut() || cardContainer.isLayoutRequested()) {
            getViewTreeObserver().addOnGlobalLayoutListener(dVar);
        } else {
            e();
            h();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "CardContainerRoot", "dispatchKeyEvent, KeyEvent: " + keyEvent, null, 8);
        if (keyEvent != null && keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
            c("keyEvent: " + keyEvent);
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    public final void e() {
        com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "CardContainerRoot", "setTouchableRegion. curState: ".concat(com.oplus.systemui.plugins.seedling.statemachine.i.b()), null, 8);
        String strB = com.oplus.systemui.plugins.seedling.statemachine.i.b();
        int iHashCode = strB.hashCode();
        if (iHashCode != -1900669310) {
            if (iHashCode != -1596507828) {
                if (iHashCode != -615789533 || !strB.equals("CARD_STATE_MANUAL")) {
                    return;
                }
            } else if (!strB.equals("CARD_STATE_AUTO")) {
                return;
            }
        } else if (!strB.equals("CARD_STATE")) {
            return;
        }
        AttachedSurfaceControl rootSurfaceControl = getRootSurfaceControl();
        if (rootSurfaceControl != null) {
            int[] iArr = new int[2];
            CardContainer cardContainer = this.c;
            if (cardContainer != null) {
                cardContainer.getLocationOnScreen(iArr);
            }
            int i = iArr[0];
            CardContainer cardContainer2 = this.c;
            int width = (cardContainer2 != null ? cardContainer2.getWidth() : 0) + i;
            int i2 = iArr[1];
            CardContainer cardContainer3 = this.c;
            int paddingTop = i2 + (cardContainer3 != null ? cardContainer3.getPaddingTop() : 0);
            CardContainer cardContainer4 = this.c;
            int height = (cardContainer4 != null ? cardContainer4.getHeight() : 0) + paddingTop;
            CardContainer cardContainer5 = this.c;
            int paddingTop2 = height - (cardContainer5 != null ? cardContainer5.getPaddingTop() : 0);
            CardContainer cardContainer6 = this.c;
            int bottomMargin = paddingTop2 - (cardContainer6 != null ? cardContainer6.getBottomMargin() : 0);
            CardContainer cardContainer7 = this.c;
            Integer numValueOf = cardContainer7 != null ? Integer.valueOf(cardContainer7.getPaddingTop()) : null;
            CardContainer cardContainer8 = this.c;
            Integer numValueOf2 = cardContainer8 != null ? Integer.valueOf(cardContainer8.getWidth()) : null;
            CardContainer cardContainer9 = this.c;
            Integer numValueOf3 = cardContainer9 != null ? Integer.valueOf(cardContainer9.getHeight()) : null;
            StringBuilder sbN = com.heytap.log.a.n("calculateCardTouchableRegion, left: ", i, paddingTop, " top: ", " right: ");
            com.heytap.log.a.x(sbN, width, " bottom: ", bottomMargin, " paddingTop: ");
            sbN.append(numValueOf);
            sbN.append(" width: ");
            sbN.append(numValueOf2);
            sbN.append(" height: ");
            sbN.append(numValueOf3);
            com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "CardContainerRoot", sbN.toString(), null, 8);
            rootSurfaceControl.setTouchableRegion(new Region(i, paddingTop, width, bottomMargin));
        }
    }

    public final void f() {
        String strB = com.oplus.systemui.plugins.seedling.statemachine.i.b();
        int iHashCode = strB.hashCode();
        if (iHashCode != -1900669310) {
            if (iHashCode != -1596507828) {
                if (iHashCode != -615789533 || !strB.equals("CARD_STATE_MANUAL")) {
                    return;
                }
            } else if (!strB.equals("CARD_STATE_AUTO")) {
                return;
            }
        } else if (!strB.equals("CARD_STATE")) {
            return;
        }
        CardContainer cardContainer = this.c;
        if (cardContainer != null) {
            cardContainer.k();
        }
    }

    public final void g() {
        Integer numValueOf;
        int iE;
        Pair pair;
        Pair pair2;
        int iE2;
        com.oplus.systemui.plugins.seedling.data.config.l lVar = com.oplus.systemui.plugins.seedling.data.config.l.m;
        if (lVar != null) {
            int iB = lVar.g;
            if (iB == -1) {
                iB = lVar.b();
            }
            numValueOf = Integer.valueOf(iB);
        } else {
            numValueOf = null;
        }
        if (numValueOf == null || numValueOf.intValue() != 0) {
            setPadding(0, getPaddingTop(), 0, getPaddingBottom());
            return;
        }
        int rotation = getContext().getDisplay().getRotation();
        if (rotation != 1) {
            if (rotation != 3) {
                pair2 = new Pair(0, 0);
            } else {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                if (com.oplus.systemui.plugins.seedling.util.c.j(context, 3)) {
                    Context context2 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    iE2 = com.oplus.systemui.plugins.seedling.util.c.e(context2);
                } else {
                    iE2 = 0;
                }
                pair = new Pair(Integer.valueOf(iE2), 0);
            }
            int iIntValue = ((Number) pair2.a()).intValue();
            int iIntValue2 = ((Number) pair2.b()).intValue();
            setPadding(iIntValue, getPaddingTop(), iIntValue2, getPaddingBottom());
            com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "CardContainerRoot", AbstractC0517rj.k(new StringBuilder("updateCardContainerRootPadding: leftPadding:"), iIntValue, iIntValue2, ", rightPadding: "), null, 8);
        }
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        if (com.oplus.systemui.plugins.seedling.util.c.j(context3, 1)) {
            Context context4 = getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            iE = com.oplus.systemui.plugins.seedling.util.c.e(context4);
        } else {
            iE = 0;
        }
        pair = new Pair(0, Integer.valueOf(iE));
        pair2 = pair;
        int iIntValue3 = ((Number) pair2.a()).intValue();
        int iIntValue4 = ((Number) pair2.b()).intValue();
        setPadding(iIntValue3, getPaddingTop(), iIntValue4, getPaddingBottom());
        com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "CardContainerRoot", AbstractC0517rj.k(new StringBuilder("updateCardContainerRootPadding: leftPadding:"), iIntValue3, iIntValue4, ", rightPadding: "), null, 8);
    }

    public final CardContainer getCardContainer() {
        return this.c;
    }

    public final int getCardStartLocation() {
        Rect rect = this.h;
        if (rect.width() == 0) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            return com.oplus.systemui.plugins.seedling.util.c.g(context) / 2;
        }
        int i = (rect.top + rect.bottom) / 2;
        if (i < 0) {
            return 0;
        }
        return i;
    }

    public final InstantContainer getInstantContainer() {
        return this.d;
    }

    public final View getInstantView() {
        InstantContainer instantContainer = this.d;
        if (instantContainer != null) {
            return instantContainer.getInstantView();
        }
        return null;
    }

    public final boolean h() {
        WindowInsets rootWindowInsets = getRootWindowInsets();
        if (Intrinsics.areEqual(rootWindowInsets != null ? rootWindowInsets.getDisplayCutout() : null, this.g)) {
            return false;
        }
        WindowInsets rootWindowInsets2 = getRootWindowInsets();
        this.g = rootWindowInsets2 != null ? rootWindowInsets2.getDisplayCutout() : null;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.e = getResources().getConfiguration().orientation;
        Context sysUiCtx = ContextHandler.Companion.getInstance().getSysUiCtx();
        if (sysUiCtx != null) {
            this.i.b(sysUiCtx.getResources());
        }
        h();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.e = configuration != null ? configuration.orientation : 0;
        int rotation = getContext().getDisplay().getRotation();
        if (ContextHandler.Companion.getInstance().getSysUiCtx() != null) {
            boolean zA = this.i.a(configuration);
            if (!zA) {
                int i = this.f;
                zA = (i == 1 && rotation == 3) || (i == 3 && rotation == 1);
            }
            com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "CardContainerRoot", "configChanged: " + zA + ", orientation: " + this.e + " rotation: " + rotation);
            if (zA) {
                a(false);
            }
        }
        h();
        this.f = rotation;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (b(motionEvent)) {
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (b(motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }
}
