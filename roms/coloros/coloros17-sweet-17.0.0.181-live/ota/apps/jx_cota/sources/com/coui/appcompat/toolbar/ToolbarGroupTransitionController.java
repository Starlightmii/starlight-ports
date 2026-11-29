package com.coui.appcompat.toolbar;

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class ToolbarGroupTransitionController extends BaseTransitionController {
    private Runnable mAlphaChannelDone;
    private y3.h mAlphaEnterAnim;
    private y3.h mAlphaExitAnim;
    private Runnable mBlurChannelDone;
    private y3.h mBlurEnterAnim;
    private y3.h mBlurExitAnim;
    private View mChannelPrimary;
    private ToolbarGroupTransitionParams mParams;
    private Runnable mScaleChannelDone;
    private y3.h mScaleEnterAnim;
    private y3.h mScaleExitAnim;
    private final q0.h mBlurEnterFloatHolder = new q0.h();
    private final q0.h mBlurExitFloatHolder = new q0.h();
    private final ArrayList<View> mChannelChildren = new ArrayList<>();

    public static final class TransitionState {
        float mEndAlpha;
        float mEndBlur;
        float mEndScale;
        float mStartAlpha;
        float mStartBlur;
        float mStartScale;

        private TransitionState() {
        }
    }

    private void applyInitialAlphaScale(List<View> list, float f2, float f10) {
        for (View view : list) {
            view.setAlpha(f2);
            view.setScaleX(f10);
            view.setScaleY(f10);
            this.mAnimatedViews.add(view);
        }
    }

    private void applyInitialBlur(List<View> list, float f2) {
        for (View view : list) {
            applyBlur(view, f2);
            this.mCurrentBlur.put(view, Float.valueOf(f2));
        }
    }

    private void cancelAllGroupSprings() {
        cancelAnimIfRunning(this.mAlphaEnterAnim);
        cancelAnimIfRunning(this.mAlphaExitAnim);
        cancelAnimIfRunning(this.mScaleEnterAnim);
        cancelAnimIfRunning(this.mScaleExitAnim);
        cancelAnimIfRunning(this.mBlurEnterAnim);
        cancelAnimIfRunning(this.mBlurExitAnim);
    }

    private static void cancelAnimIfRunning(y3.h hVar) {
        if (hVar == null || !hVar.f10770h) {
            return;
        }
        hVar.c();
    }

    private TransitionState computeTransitionState(List<View> list, ToolbarGroupTransitionParams toolbarGroupTransitionParams, boolean z10, Set<View> set) {
        TransitionState transitionState = new TransitionState();
        transitionState.mEndAlpha = z10 ? 1.0f : 0.0f;
        transitionState.mEndScale = z10 ? 1.0f : toolbarGroupTransitionParams.getButtonExitScaleTo();
        transitionState.mEndBlur = z10 ? 0.0f : toolbarGroupTransitionParams.getButtonExitMaxBlurRadius();
        boolean z11 = false;
        View view = list.get(0);
        if (set.contains(view) && !isAtRestingState(view)) {
            z11 = true;
        }
        if (z10) {
            if (z11) {
                transitionState.mStartAlpha = view.getAlpha();
                transitionState.mStartScale = view.getScaleX();
            } else {
                transitionState.mStartAlpha = 0.0f;
                transitionState.mStartScale = toolbarGroupTransitionParams.getButtonEnterScaleFrom();
            }
        } else if (z11) {
            transitionState.mStartAlpha = view.getAlpha();
            transitionState.mStartScale = view.getScaleX();
        } else {
            transitionState.mStartAlpha = 1.0f;
            transitionState.mStartScale = 1.0f;
        }
        Float f2 = this.mCurrentBlur.get(view);
        if (z10) {
            transitionState.mStartBlur = f2 != null ? f2.floatValue() : toolbarGroupTransitionParams.getButtonEnterMaxBlurRadius();
            return transitionState;
        }
        if (z11) {
            transitionState.mStartBlur = f2 != null ? f2.floatValue() : 0.0f;
            return transitionState;
        }
        transitionState.mStartBlur = 0.0f;
        return transitionState;
    }

    private Runnable createCompletionRunnable(final List<View> list, final Runnable runnable, int i7) {
        final int[] iArr = {i7};
        return new Runnable() { // from class: com.coui.appcompat.toolbar.h
            @Override // java.lang.Runnable
            public final void run() {
                this.f4060a.lambda$createCompletionRunnable$0(iArr, list, runnable);
            }
        };
    }

    private void ensureAlphaEnterAnim(View view) {
        if (this.mAlphaEnterAnim != null) {
            return;
        }
        z5.a buttonEnterAlphaSpring = params().getButtonEnterAlphaSpring();
        y3.h hVar = new y3.h(view, y3.g.f10763x, 1.0f);
        y3.i iVar = new y3.i(1.0f);
        iVar.a(buttonEnterAlphaSpring.f11069a);
        iVar.b(buttonEnterAlphaSpring.f11070b);
        hVar.f10778y = iVar;
        hVar.h(0.00390625f);
        int i7 = 2;
        hVar.b(new g(this, i7));
        hVar.a(new i(this, hVar, i7));
        this.mAlphaEnterAnim = hVar;
    }

    private void ensureAlphaExitAnim(View view) {
        if (this.mAlphaExitAnim != null) {
            return;
        }
        ToolbarGroupTransitionParams toolbarGroupTransitionParamsParams = params();
        z5.a buttonExitAlphaSpring = toolbarGroupTransitionParamsParams.getButtonExitAlphaSpring();
        y3.h hVar = new y3.h(view, y3.g.f10763x, 1.0f);
        y3.i iVar = new y3.i(0.0f);
        iVar.a(buttonExitAlphaSpring.f11069a);
        iVar.b(buttonExitAlphaSpring.f11070b);
        hVar.f10778y = iVar;
        hVar.h(toolbarGroupTransitionParamsParams.getButtonGroupExitAlphaMinimumVisibleChange());
        int i7 = 4;
        hVar.b(new g(this, i7));
        hVar.a(new i(this, hVar, i7));
        this.mAlphaExitAnim = hVar;
    }

    private void ensureBlurEnterAnim() {
        if (this.mBlurEnterAnim != null) {
            return;
        }
        z5.a buttonEnterBlurSpring = params().getButtonEnterBlurSpring();
        y3.h hVar = new y3.h(this.mBlurEnterFloatHolder);
        y3.i iVar = new y3.i(0.0f);
        iVar.a(buttonEnterBlurSpring.f11069a);
        iVar.b(buttonEnterBlurSpring.f11070b);
        hVar.f10778y = iVar;
        hVar.h(1.0f);
        int i7 = 5;
        hVar.b(new g(this, i7));
        hVar.a(new i(this, hVar, i7));
        this.mBlurEnterAnim = hVar;
    }

    private void ensureBlurExitAnim() {
        if (this.mBlurExitAnim != null) {
            return;
        }
        ToolbarGroupTransitionParams toolbarGroupTransitionParamsParams = params();
        z5.a buttonExitBlurSpring = toolbarGroupTransitionParamsParams.getButtonExitBlurSpring();
        y3.h hVar = new y3.h(this.mBlurExitFloatHolder);
        y3.i iVar = new y3.i(0.0f);
        iVar.a(buttonExitBlurSpring.f11069a);
        iVar.b(buttonExitBlurSpring.f11070b);
        hVar.f10778y = iVar;
        hVar.h(toolbarGroupTransitionParamsParams.getButtonGroupExitBlurMinimumVisibleChange());
        hVar.b(new g(this, 0));
        hVar.a(new i(this, hVar, 1));
        this.mBlurExitAnim = hVar;
    }

    private void ensurePrimaryForChannels(View view) {
        View view2 = this.mChannelPrimary;
        if (view2 != null && view2 != view) {
            cancelAllGroupSprings();
            resetAllAnim();
        }
        this.mChannelPrimary = view;
    }

    private void ensureScaleEnterAnim(View view) {
        if (this.mScaleEnterAnim != null) {
            return;
        }
        z5.a buttonEnterScaleSpring = params().getButtonEnterScaleSpring();
        y3.h hVar = new y3.h(view, y3.g.f10758s, 1.0f);
        y3.i iVar = new y3.i(1.0f);
        iVar.a(buttonEnterScaleSpring.f11069a);
        iVar.b(buttonEnterScaleSpring.f11070b);
        hVar.f10778y = iVar;
        hVar.h(0.001f);
        int i7 = 3;
        hVar.b(new g(this, i7));
        hVar.a(new i(this, hVar, i7));
        this.mScaleEnterAnim = hVar;
    }

    private void ensureScaleExitAnim(View view) {
        if (this.mScaleExitAnim != null) {
            return;
        }
        ToolbarGroupTransitionParams toolbarGroupTransitionParamsParams = params();
        z5.a buttonExitScaleSpring = toolbarGroupTransitionParamsParams.getButtonExitScaleSpring();
        y3.h hVar = new y3.h(view, y3.g.f10758s, 1.0f);
        y3.i iVar = new y3.i(1.0f);
        iVar.a(buttonExitScaleSpring.f11069a);
        iVar.b(buttonExitScaleSpring.f11070b);
        hVar.f10778y = iVar;
        hVar.h(toolbarGroupTransitionParamsParams.getButtonGroupExitScaleMinimumVisibleChange());
        hVar.b(new g(this, 1));
        hVar.a(new i(this, hVar, 0));
        this.mScaleExitAnim = hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createCompletionRunnable$0(int[] iArr, List list, Runnable runnable) {
        int i7 = iArr[0] - 1;
        iArr[0] = i7;
        if (i7 <= 0) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                View view = (View) it.next();
                this.mAnimatedViews.remove(view);
                this.mCurrentBlur.remove(view);
                this.mAppliedBlurRadius.remove(view);
            }
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$ensureAlphaEnterAnim$1(y3.g gVar, float f2, float f10) {
        View view = this.mChannelPrimary;
        for (int i7 = 0; i7 < this.mChannelChildren.size(); i7++) {
            View view2 = this.mChannelChildren.get(i7);
            if (view2 != null && view2 != view) {
                view2.setAlpha(f2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$ensureAlphaEnterAnim$2(y3.h hVar, y3.g gVar, boolean z10, float f2, float f10) {
        Runnable runnable;
        this.mRunningAnimations.remove(hVar);
        if (z10 || (runnable = this.mAlphaChannelDone) == null) {
            return;
        }
        runnable.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$ensureAlphaExitAnim$3(y3.g gVar, float f2, float f10) {
        View view = this.mChannelPrimary;
        for (int i7 = 0; i7 < this.mChannelChildren.size(); i7++) {
            View view2 = this.mChannelChildren.get(i7);
            if (view2 != null && view2 != view) {
                view2.setAlpha(f2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$ensureAlphaExitAnim$4(y3.h hVar, y3.g gVar, boolean z10, float f2, float f10) {
        Runnable runnable;
        this.mRunningAnimations.remove(hVar);
        if (z10 || (runnable = this.mAlphaChannelDone) == null) {
            return;
        }
        runnable.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$ensureBlurEnterAnim$10(y3.h hVar, y3.g gVar, boolean z10, float f2, float f10) {
        Runnable runnable;
        this.mRunningAnimations.remove(hVar);
        if (z10 || (runnable = this.mBlurChannelDone) == null) {
            return;
        }
        runnable.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$ensureBlurEnterAnim$9(y3.g gVar, float f2, float f10) {
        for (int i7 = 0; i7 < this.mChannelChildren.size(); i7++) {
            View view = this.mChannelChildren.get(i7);
            if (view != null) {
                this.mCurrentBlur.put(view, Float.valueOf(f2));
                applyBlur(view, f2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$ensureBlurExitAnim$11(y3.g gVar, float f2, float f10) {
        for (int i7 = 0; i7 < this.mChannelChildren.size(); i7++) {
            View view = this.mChannelChildren.get(i7);
            if (view != null) {
                this.mCurrentBlur.put(view, Float.valueOf(f2));
                applyBlur(view, f2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$ensureBlurExitAnim$12(y3.h hVar, y3.g gVar, boolean z10, float f2, float f10) {
        Runnable runnable;
        this.mRunningAnimations.remove(hVar);
        if (z10 || (runnable = this.mBlurChannelDone) == null) {
            return;
        }
        runnable.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$ensureScaleEnterAnim$5(y3.g gVar, float f2, float f10) {
        View view = this.mChannelPrimary;
        for (int i7 = 0; i7 < this.mChannelChildren.size(); i7++) {
            View view2 = this.mChannelChildren.get(i7);
            if (view2 != null) {
                if (view2 == view) {
                    view2.setScaleY(f2);
                } else {
                    view2.setScaleX(f2);
                    view2.setScaleY(f2);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$ensureScaleEnterAnim$6(y3.h hVar, y3.g gVar, boolean z10, float f2, float f10) {
        Runnable runnable;
        this.mRunningAnimations.remove(hVar);
        if (z10 || (runnable = this.mScaleChannelDone) == null) {
            return;
        }
        runnable.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$ensureScaleExitAnim$7(y3.g gVar, float f2, float f10) {
        View view = this.mChannelPrimary;
        for (int i7 = 0; i7 < this.mChannelChildren.size(); i7++) {
            View view2 = this.mChannelChildren.get(i7);
            if (view2 != null) {
                if (view2 == view) {
                    view2.setScaleY(f2);
                } else {
                    view2.setScaleX(f2);
                    view2.setScaleY(f2);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$ensureScaleExitAnim$8(y3.h hVar, y3.g gVar, boolean z10, float f2, float f10) {
        Runnable runnable;
        this.mRunningAnimations.remove(hVar);
        if (z10 || (runnable = this.mScaleChannelDone) == null) {
            return;
        }
        runnable.run();
    }

    private ToolbarGroupTransitionParams params() {
        if (this.mParams == null) {
            this.mParams = ToolbarGroupTransitionParamsExtKt.get(ToolbarGroupTransitionParams.Companion);
        }
        return this.mParams;
    }

    private void resetAllAnim() {
        this.mAlphaEnterAnim = null;
        this.mAlphaExitAnim = null;
        this.mScaleEnterAnim = null;
        this.mScaleExitAnim = null;
        this.mBlurEnterAnim = null;
        this.mBlurExitAnim = null;
    }

    private void resetStaleAnimatedViews(Set<View> set, Set<View> set2) {
        for (View view : set) {
            if (view != null && !set2.contains(view)) {
                resetView(view);
                this.mCurrentBlur.remove(view);
                this.mAppliedBlurRadius.remove(view);
            }
        }
    }

    private boolean runIfEmptyAndComplete(List<View> list, Runnable runnable) {
        if (!list.isEmpty()) {
            return false;
        }
        this.mCurrentBlur.clear();
        this.mAppliedBlurRadius.clear();
        if (runnable == null) {
            return true;
        }
        runnable.run();
        return true;
    }

    private void startAlphaSpring(List<View> list, boolean z10, float f2, Runnable runnable) {
        View view = list.get(0);
        if (z10) {
            ensureAlphaEnterAnim(view);
        } else {
            ensureAlphaExitAnim(view);
        }
        y3.h hVar = z10 ? this.mAlphaEnterAnim : this.mAlphaExitAnim;
        this.mAlphaChannelDone = runnable;
        if (!this.mRunningAnimations.contains(hVar)) {
            this.mRunningAnimations.add(hVar);
        }
        hVar.k(f2);
    }

    private void startBlurSpring(List<View> list, boolean z10, float f2, float f10, Runnable runnable) {
        if (z10) {
            ensureBlurEnterAnim();
        } else {
            ensureBlurExitAnim();
        }
        y3.h hVar = z10 ? this.mBlurEnterAnim : this.mBlurExitAnim;
        q0.h hVar2 = z10 ? this.mBlurEnterFloatHolder : this.mBlurExitFloatHolder;
        this.mBlurChannelDone = runnable;
        if (!hVar.f10770h) {
            hVar2.f8379a = f2;
        }
        if (!this.mRunningAnimations.contains(hVar)) {
            this.mRunningAnimations.add(hVar);
        }
        hVar.k(f10);
    }

    private void startScaleSpring(List<View> list, boolean z10, float f2, Runnable runnable) {
        View view = list.get(0);
        if (z10) {
            ensureScaleEnterAnim(view);
        } else {
            ensureScaleExitAnim(view);
        }
        y3.h hVar = z10 ? this.mScaleEnterAnim : this.mScaleExitAnim;
        this.mScaleChannelDone = runnable;
        if (!this.mRunningAnimations.contains(hVar)) {
            this.mRunningAnimations.add(hVar);
        }
        hVar.k(f2);
    }

    @Override // com.coui.appcompat.toolbar.BaseTransitionController
    public boolean isAtRestingState(View view) {
        return view.getAlpha() >= 0.99f && view.getScaleX() >= 0.99f && view.getScaleY() >= 0.99f;
    }

    public void release() {
        cancelAll();
        this.mAnimatedViews.clear();
        this.mCurrentBlur.clear();
        this.mAppliedBlurRadius.clear();
        this.mChannelPrimary = null;
        this.mChannelChildren.clear();
        resetAllAnim();
        this.mAlphaChannelDone = null;
        this.mScaleChannelDone = null;
        this.mBlurChannelDone = null;
        this.mParams = null;
    }

    @Override // com.coui.appcompat.toolbar.BaseTransitionController
    public void resetView(View view) {
        view.setAlpha(1.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        BaseTransitionController.clearBlurEffect(view);
    }

    public void startTransition(List<View> list, boolean z10, Runnable runnable) {
        HashSet hashSet = new HashSet(this.mAnimatedViews);
        this.mAnimatedViews.clear();
        resetStaleAnimatedViews(hashSet, new HashSet(list));
        if (runIfEmptyAndComplete(list, runnable)) {
            return;
        }
        ToolbarGroupTransitionParams toolbarGroupTransitionParamsParams = params();
        ensurePrimaryForChannels(list.get(0));
        cancelAllGroupSprings();
        TransitionState transitionStateComputeTransitionState = computeTransitionState(list, toolbarGroupTransitionParamsParams, z10, hashSet);
        applyInitialAlphaScale(list, transitionStateComputeTransitionState.mStartAlpha, transitionStateComputeTransitionState.mStartScale);
        applyInitialBlur(list, transitionStateComputeTransitionState.mStartBlur);
        this.mChannelChildren.clear();
        this.mChannelChildren.addAll(list);
        Runnable runnableCreateCompletionRunnable = createCompletionRunnable(list, runnable, this.mBlurEnabled ? 3 : 2);
        startAlphaSpring(list, z10, transitionStateComputeTransitionState.mEndAlpha, runnableCreateCompletionRunnable);
        startScaleSpring(list, z10, transitionStateComputeTransitionState.mEndScale, runnableCreateCompletionRunnable);
        if (this.mBlurEnabled) {
            startBlurSpring(list, z10, transitionStateComputeTransitionState.mStartBlur, transitionStateComputeTransitionState.mEndBlur, runnableCreateCompletionRunnable);
        }
    }
}
