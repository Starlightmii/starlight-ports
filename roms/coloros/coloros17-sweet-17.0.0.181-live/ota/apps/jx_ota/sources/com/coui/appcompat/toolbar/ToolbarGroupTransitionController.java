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
    private g1.i mAlphaEnterAnim;
    private g1.i mAlphaExitAnim;
    private Runnable mBlurChannelDone;
    private g1.i mBlurEnterAnim;
    private g1.i mBlurExitAnim;
    private View mChannelPrimary;
    private ToolbarGroupTransitionParams mParams;
    private Runnable mScaleChannelDone;
    private g1.i mScaleEnterAnim;
    private g1.i mScaleExitAnim;
    private final androidx.dynamicanimation.animation.h mBlurEnterFloatHolder = new androidx.dynamicanimation.animation.h();
    private final androidx.dynamicanimation.animation.h mBlurExitFloatHolder = new androidx.dynamicanimation.animation.h();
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

    private void applyInitialAlphaScale(List<View> list, float f3, float f10) {
        for (View view : list) {
            view.setAlpha(f3);
            view.setScaleX(f10);
            view.setScaleY(f10);
            this.mAnimatedViews.add(view);
        }
    }

    private void applyInitialBlur(List<View> list, float f3) {
        for (View view : list) {
            applyBlur(view, f3);
            this.mCurrentBlur.put(view, Float.valueOf(f3));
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

    private static void cancelAnimIfRunning(g1.i iVar) {
        if (iVar == null || !iVar.f9042i) {
            return;
        }
        iVar.c();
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
        Float f3 = this.mCurrentBlur.get(view);
        if (z10) {
            transitionState.mStartBlur = f3 != null ? f3.floatValue() : toolbarGroupTransitionParams.getButtonEnterMaxBlurRadius();
        } else if (z11) {
            transitionState.mStartBlur = f3 != null ? f3.floatValue() : 0.0f;
        } else {
            transitionState.mStartBlur = 0.0f;
        }
        return transitionState;
    }

    private Runnable createCompletionRunnable(List<View> list, Runnable runnable, int i9) {
        return new bf.b(this, new int[]{i9}, list, runnable, 3);
    }

    private void ensureAlphaEnterAnim(View view) {
        if (this.mAlphaEnterAnim != null) {
            return;
        }
        g3.b buttonEnterAlphaSpring = params().getButtonEnterAlphaSpring();
        g1.i iVar = new g1.i(view, (androidx.dynamicanimation.animation.e) g1.h.f9035w);
        g1.j jVar = new g1.j(1.0f);
        jVar.a(buttonEnterAlphaSpring.f9080a);
        jVar.b(buttonEnterAlphaSpring.f9081b);
        iVar.x = jVar;
        iVar.h(0.00390625f);
        int i9 = 2;
        iVar.b(new i(this, i9));
        iVar.a(new j(this, iVar, i9));
        this.mAlphaEnterAnim = iVar;
    }

    private void ensureAlphaExitAnim(View view) {
        if (this.mAlphaExitAnim != null) {
            return;
        }
        ToolbarGroupTransitionParams toolbarGroupTransitionParamsParams = params();
        g3.b buttonExitAlphaSpring = toolbarGroupTransitionParamsParams.getButtonExitAlphaSpring();
        g1.i iVar = new g1.i(view, (androidx.dynamicanimation.animation.e) g1.h.f9035w);
        g1.j jVar = new g1.j(0.0f);
        jVar.a(buttonExitAlphaSpring.f9080a);
        jVar.b(buttonExitAlphaSpring.f9081b);
        iVar.x = jVar;
        iVar.h(toolbarGroupTransitionParamsParams.getButtonGroupExitAlphaMinimumVisibleChange());
        int i9 = 4;
        iVar.b(new i(this, i9));
        iVar.a(new j(this, iVar, i9));
        this.mAlphaExitAnim = iVar;
    }

    private void ensureBlurEnterAnim() {
        if (this.mBlurEnterAnim != null) {
            return;
        }
        g3.b buttonEnterBlurSpring = params().getButtonEnterBlurSpring();
        g1.i iVar = new g1.i(this.mBlurEnterFloatHolder);
        g1.j jVar = new g1.j(0.0f);
        jVar.a(buttonEnterBlurSpring.f9080a);
        jVar.b(buttonEnterBlurSpring.f9081b);
        iVar.x = jVar;
        iVar.h(1.0f);
        int i9 = 5;
        iVar.b(new i(this, i9));
        iVar.a(new j(this, iVar, i9));
        this.mBlurEnterAnim = iVar;
    }

    private void ensureBlurExitAnim() {
        if (this.mBlurExitAnim != null) {
            return;
        }
        ToolbarGroupTransitionParams toolbarGroupTransitionParamsParams = params();
        g3.b buttonExitBlurSpring = toolbarGroupTransitionParamsParams.getButtonExitBlurSpring();
        g1.i iVar = new g1.i(this.mBlurExitFloatHolder);
        g1.j jVar = new g1.j(0.0f);
        jVar.a(buttonExitBlurSpring.f9080a);
        jVar.b(buttonExitBlurSpring.f9081b);
        iVar.x = jVar;
        iVar.h(toolbarGroupTransitionParamsParams.getButtonGroupExitBlurMinimumVisibleChange());
        iVar.b(new i(this, 0));
        iVar.a(new j(this, iVar, 1));
        this.mBlurExitAnim = iVar;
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
        g3.b buttonEnterScaleSpring = params().getButtonEnterScaleSpring();
        g1.i iVar = new g1.i(view, (androidx.dynamicanimation.animation.e) g1.h.f9030r);
        g1.j jVar = new g1.j(1.0f);
        jVar.a(buttonEnterScaleSpring.f9080a);
        jVar.b(buttonEnterScaleSpring.f9081b);
        iVar.x = jVar;
        iVar.h(0.001f);
        int i9 = 3;
        iVar.b(new i(this, i9));
        iVar.a(new j(this, iVar, i9));
        this.mScaleEnterAnim = iVar;
    }

    private void ensureScaleExitAnim(View view) {
        if (this.mScaleExitAnim != null) {
            return;
        }
        ToolbarGroupTransitionParams toolbarGroupTransitionParamsParams = params();
        g3.b buttonExitScaleSpring = toolbarGroupTransitionParamsParams.getButtonExitScaleSpring();
        g1.i iVar = new g1.i(view, (androidx.dynamicanimation.animation.e) g1.h.f9030r);
        g1.j jVar = new g1.j(1.0f);
        jVar.a(buttonExitScaleSpring.f9080a);
        jVar.b(buttonExitScaleSpring.f9081b);
        iVar.x = jVar;
        iVar.h(toolbarGroupTransitionParamsParams.getButtonGroupExitScaleMinimumVisibleChange());
        iVar.b(new i(this, 1));
        iVar.a(new j(this, iVar, 0));
        this.mScaleExitAnim = iVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createCompletionRunnable$0(int[] iArr, List list, Runnable runnable) {
        int i9 = iArr[0] - 1;
        iArr[0] = i9;
        if (i9 <= 0) {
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
    public /* synthetic */ void lambda$ensureAlphaEnterAnim$1(g1.h hVar, float f3, float f10) {
        View view = this.mChannelPrimary;
        for (int i9 = 0; i9 < this.mChannelChildren.size(); i9++) {
            View view2 = this.mChannelChildren.get(i9);
            if (view2 != null && view2 != view) {
                view2.setAlpha(f3);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$ensureAlphaEnterAnim$2(g1.i iVar, g1.h hVar, boolean z10, float f3, float f10) {
        Runnable runnable;
        this.mRunningAnimations.remove(iVar);
        if (z10 || (runnable = this.mAlphaChannelDone) == null) {
            return;
        }
        runnable.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$ensureAlphaExitAnim$3(g1.h hVar, float f3, float f10) {
        View view = this.mChannelPrimary;
        for (int i9 = 0; i9 < this.mChannelChildren.size(); i9++) {
            View view2 = this.mChannelChildren.get(i9);
            if (view2 != null && view2 != view) {
                view2.setAlpha(f3);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$ensureAlphaExitAnim$4(g1.i iVar, g1.h hVar, boolean z10, float f3, float f10) {
        Runnable runnable;
        this.mRunningAnimations.remove(iVar);
        if (z10 || (runnable = this.mAlphaChannelDone) == null) {
            return;
        }
        runnable.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$ensureBlurEnterAnim$10(g1.i iVar, g1.h hVar, boolean z10, float f3, float f10) {
        Runnable runnable;
        this.mRunningAnimations.remove(iVar);
        if (z10 || (runnable = this.mBlurChannelDone) == null) {
            return;
        }
        runnable.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$ensureBlurEnterAnim$9(g1.h hVar, float f3, float f10) {
        for (int i9 = 0; i9 < this.mChannelChildren.size(); i9++) {
            View view = this.mChannelChildren.get(i9);
            if (view != null) {
                this.mCurrentBlur.put(view, Float.valueOf(f3));
                applyBlur(view, f3);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$ensureBlurExitAnim$11(g1.h hVar, float f3, float f10) {
        for (int i9 = 0; i9 < this.mChannelChildren.size(); i9++) {
            View view = this.mChannelChildren.get(i9);
            if (view != null) {
                this.mCurrentBlur.put(view, Float.valueOf(f3));
                applyBlur(view, f3);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$ensureBlurExitAnim$12(g1.i iVar, g1.h hVar, boolean z10, float f3, float f10) {
        Runnable runnable;
        this.mRunningAnimations.remove(iVar);
        if (z10 || (runnable = this.mBlurChannelDone) == null) {
            return;
        }
        runnable.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$ensureScaleEnterAnim$5(g1.h hVar, float f3, float f10) {
        View view = this.mChannelPrimary;
        for (int i9 = 0; i9 < this.mChannelChildren.size(); i9++) {
            View view2 = this.mChannelChildren.get(i9);
            if (view2 != null) {
                if (view2 == view) {
                    view2.setScaleY(f3);
                } else {
                    view2.setScaleX(f3);
                    view2.setScaleY(f3);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$ensureScaleEnterAnim$6(g1.i iVar, g1.h hVar, boolean z10, float f3, float f10) {
        Runnable runnable;
        this.mRunningAnimations.remove(iVar);
        if (z10 || (runnable = this.mScaleChannelDone) == null) {
            return;
        }
        runnable.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$ensureScaleExitAnim$7(g1.h hVar, float f3, float f10) {
        View view = this.mChannelPrimary;
        for (int i9 = 0; i9 < this.mChannelChildren.size(); i9++) {
            View view2 = this.mChannelChildren.get(i9);
            if (view2 != null) {
                if (view2 == view) {
                    view2.setScaleY(f3);
                } else {
                    view2.setScaleX(f3);
                    view2.setScaleY(f3);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$ensureScaleExitAnim$8(g1.i iVar, g1.h hVar, boolean z10, float f3, float f10) {
        Runnable runnable;
        this.mRunningAnimations.remove(iVar);
        if (z10 || (runnable = this.mScaleChannelDone) == null) {
            return;
        }
        runnable.run();
    }

    private ToolbarGroupTransitionParams params() {
        if (this.mParams == null) {
            this.mParams = ToolbarGroupTransitionParamsExtKt.get(ToolbarGroupTransitionParams.INSTANCE);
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

    private void startAlphaSpring(List<View> list, boolean z10, float f3, Runnable runnable) {
        View view = list.get(0);
        if (z10) {
            ensureAlphaEnterAnim(view);
        } else {
            ensureAlphaExitAnim(view);
        }
        g1.i iVar = z10 ? this.mAlphaEnterAnim : this.mAlphaExitAnim;
        this.mAlphaChannelDone = runnable;
        if (!this.mRunningAnimations.contains(iVar)) {
            this.mRunningAnimations.add(iVar);
        }
        iVar.k(f3);
    }

    private void startBlurSpring(List<View> list, boolean z10, float f3, float f10, Runnable runnable) {
        if (z10) {
            ensureBlurEnterAnim();
        } else {
            ensureBlurExitAnim();
        }
        g1.i iVar = z10 ? this.mBlurEnterAnim : this.mBlurExitAnim;
        androidx.dynamicanimation.animation.h hVar = z10 ? this.mBlurEnterFloatHolder : this.mBlurExitFloatHolder;
        this.mBlurChannelDone = runnable;
        if (!iVar.f9042i) {
            hVar.f1519a = f3;
        }
        if (!this.mRunningAnimations.contains(iVar)) {
            this.mRunningAnimations.add(iVar);
        }
        iVar.k(f10);
    }

    private void startScaleSpring(List<View> list, boolean z10, float f3, Runnable runnable) {
        View view = list.get(0);
        if (z10) {
            ensureScaleEnterAnim(view);
        } else {
            ensureScaleExitAnim(view);
        }
        g1.i iVar = z10 ? this.mScaleEnterAnim : this.mScaleExitAnim;
        this.mScaleChannelDone = runnable;
        if (!this.mRunningAnimations.contains(iVar)) {
            this.mRunningAnimations.add(iVar);
        }
        iVar.k(f3);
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
