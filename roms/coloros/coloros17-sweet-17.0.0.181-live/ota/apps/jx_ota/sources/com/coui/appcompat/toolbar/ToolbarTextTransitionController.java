package com.coui.appcompat.toolbar;

import android.view.View;
import androidx.appcompat.app.l0;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public class ToolbarTextTransitionController extends BaseTransitionController {
    private g1.i mEnterTextAlphaAnim;
    private Runnable mEnterTextAlphaChannelDone;
    private View mEnterTextAlphaDriver;
    private g1.i mExitTextAlphaAnim;
    private Runnable mExitTextAlphaChannelDone;
    private View mExitTextAlphaDriver;
    private ToolbarGroupTransitionParams mParams;

    private void animateFade(final View view, final boolean z10, boolean z11, final Runnable runnable) {
        this.mAnimatedViews.add(view);
        float f3 = z10 ? 1.0f : 0.0f;
        view.setVisibility(0);
        if (!z11) {
            view.setAlpha(z10 ? 0.0f : 1.0f);
        }
        final float f10 = f3;
        Runnable runnable2 = new Runnable() { // from class: com.coui.appcompat.toolbar.n
            @Override // java.lang.Runnable
            public final void run() {
                this.f4805a.lambda$animateFade$1(view, f10, z10, runnable);
            }
        };
        g1.i iVarObtainTextAlphaSpring = obtainTextAlphaSpring(view, z10);
        if (z10) {
            this.mEnterTextAlphaChannelDone = runnable2;
        } else {
            this.mExitTextAlphaChannelDone = runnable2;
        }
        if (!this.mRunningAnimations.contains(iVarObtainTextAlphaSpring)) {
            this.mRunningAnimations.add(iVarObtainTextAlphaSpring);
        }
        iVarObtainTextAlphaSpring.k(f3);
    }

    private void configureTextAlphaSpring(g1.i iVar, boolean z10) {
        ToolbarGroupTransitionParams toolbarGroupTransitionParamsParams = params();
        g3.b textEnterAlphaSpring = z10 ? toolbarGroupTransitionParamsParams.getTextEnterAlphaSpring() : toolbarGroupTransitionParamsParams.getTextExitAlphaSpring();
        g1.j jVar = new g1.j(z10 ? 1.0f : 0.0f);
        jVar.a(textEnterAlphaSpring.f9080a);
        jVar.b(textEnterAlphaSpring.f9081b);
        iVar.x = jVar;
        iVar.h(z10 ? 0.00390625f : toolbarGroupTransitionParamsParams.getTextExitAlphaMinimumVisibleChange());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$animateFade$1(View view, float f3, boolean z10, Runnable runnable) {
        view.setAlpha(f3);
        if (!z10) {
            view.setVisibility(8);
        }
        this.mAnimatedViews.remove(view);
        if (runnable != null) {
            runnable.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$obtainTextAlphaSpring$2(g1.i iVar, g1.h hVar, boolean z10, float f3, float f10) {
        Runnable runnable;
        this.mRunningAnimations.remove(iVar);
        if (z10 || (runnable = this.mEnterTextAlphaChannelDone) == null) {
            return;
        }
        runnable.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$obtainTextAlphaSpring$3(g1.i iVar, g1.h hVar, boolean z10, float f3, float f10) {
        Runnable runnable;
        this.mRunningAnimations.remove(iVar);
        if (z10 || (runnable = this.mExitTextAlphaChannelDone) == null) {
            return;
        }
        runnable.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startCrossFade$0(int[] iArr, Runnable runnable) {
        int i9 = iArr[0] - 1;
        iArr[0] = i9;
        if (i9 > 0 || runnable == null) {
            return;
        }
        runnable.run();
    }

    private g1.i obtainTextAlphaSpring(View view, boolean z10) {
        g1.i iVar = z10 ? this.mEnterTextAlphaAnim : this.mExitTextAlphaAnim;
        View view2 = z10 ? this.mEnterTextAlphaDriver : this.mExitTextAlphaDriver;
        if (iVar != null && view2 == view) {
            return iVar;
        }
        if (iVar != null) {
            iVar.c();
        }
        final g1.i iVar2 = new g1.i(view, (androidx.dynamicanimation.animation.e) g1.h.f9035w);
        configureTextAlphaSpring(iVar2, z10);
        if (z10) {
            this.mEnterTextAlphaAnim = iVar2;
            this.mEnterTextAlphaDriver = view;
            final int i9 = 0;
            iVar2.a(new g1.f(this) { // from class: com.coui.appcompat.toolbar.m

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ ToolbarTextTransitionController f4804b;

                {
                    this.f4804b = this;
                }

                @Override // g1.f
                public final void e(g1.h hVar, boolean z11, float f3, float f10) {
                    switch (i9) {
                        case 0:
                            this.f4804b.lambda$obtainTextAlphaSpring$2(iVar2, hVar, z11, f3, f10);
                            break;
                        default:
                            this.f4804b.lambda$obtainTextAlphaSpring$3(iVar2, hVar, z11, f3, f10);
                            break;
                    }
                }
            });
        } else {
            this.mExitTextAlphaAnim = iVar2;
            this.mExitTextAlphaDriver = view;
            final int i10 = 1;
            iVar2.a(new g1.f(this) { // from class: com.coui.appcompat.toolbar.m

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ ToolbarTextTransitionController f4804b;

                {
                    this.f4804b = this;
                }

                @Override // g1.f
                public final void e(g1.h hVar, boolean z11, float f3, float f10) {
                    switch (i10) {
                        case 0:
                            this.f4804b.lambda$obtainTextAlphaSpring$2(iVar2, hVar, z11, f3, f10);
                            break;
                        default:
                            this.f4804b.lambda$obtainTextAlphaSpring$3(iVar2, hVar, z11, f3, f10);
                            break;
                    }
                }
            });
        }
        return iVar2;
    }

    private ToolbarGroupTransitionParams params() {
        if (this.mParams == null) {
            this.mParams = ToolbarGroupTransitionParamsExtKt.get(ToolbarGroupTransitionParams.INSTANCE);
        }
        return this.mParams;
    }

    @Override // com.coui.appcompat.toolbar.BaseTransitionController
    public boolean isAtRestingState(View view) {
        return view.getAlpha() >= 0.99f;
    }

    public void release() {
        cancelAll();
        this.mAnimatedViews.clear();
        this.mExitTextAlphaAnim = null;
        this.mEnterTextAlphaAnim = null;
        this.mExitTextAlphaDriver = null;
        this.mEnterTextAlphaDriver = null;
        this.mExitTextAlphaChannelDone = null;
        this.mEnterTextAlphaChannelDone = null;
        this.mParams = null;
    }

    @Override // com.coui.appcompat.toolbar.BaseTransitionController
    public void resetView(View view) {
        view.setAlpha(1.0f);
    }

    public void startCrossFade(View view, View view2, Runnable runnable) {
        HashSet<View> hashSet = new HashSet(this.mAnimatedViews);
        this.mAnimatedViews.clear();
        HashSet hashSet2 = new HashSet();
        if (view != null) {
            hashSet2.add(view);
        }
        if (view2 != null) {
            hashSet2.add(view2);
        }
        for (View view3 : hashSet) {
            if (view3 != null && !hashSet2.contains(view3)) {
                view3.setAlpha(1.0f);
            }
        }
        boolean z10 = false;
        int i9 = (view != null ? 1 : 0) + (view2 != null ? 1 : 0);
        if (i9 == 0) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        l0 l0Var = new l0(11, new int[]{i9}, runnable);
        if (view != null) {
            animateFade(view, false, hashSet.contains(view) && !isAtRestingState(view), l0Var);
        }
        if (view2 != null) {
            if (hashSet.contains(view2) && !isAtRestingState(view2)) {
                z10 = true;
            }
            animateFade(view2, true, z10, l0Var);
        }
    }
}
