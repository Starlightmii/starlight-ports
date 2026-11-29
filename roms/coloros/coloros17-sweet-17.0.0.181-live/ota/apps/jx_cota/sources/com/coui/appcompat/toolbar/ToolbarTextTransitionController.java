package com.coui.appcompat.toolbar;

import android.view.View;
import androidx.appcompat.app.t;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public class ToolbarTextTransitionController extends BaseTransitionController {
    private y3.h mEnterTextAlphaAnim;
    private Runnable mEnterTextAlphaChannelDone;
    private View mEnterTextAlphaDriver;
    private y3.h mExitTextAlphaAnim;
    private Runnable mExitTextAlphaChannelDone;
    private View mExitTextAlphaDriver;
    private ToolbarGroupTransitionParams mParams;

    private void animateFade(final View view, final boolean z10, boolean z11, final Runnable runnable) {
        this.mAnimatedViews.add(view);
        final float f2 = z10 ? 1.0f : 0.0f;
        view.setVisibility(0);
        if (!z11) {
            view.setAlpha(z10 ? 0.0f : 1.0f);
        }
        Runnable runnable2 = new Runnable() { // from class: com.coui.appcompat.toolbar.m
            @Override // java.lang.Runnable
            public final void run() {
                this.f4071a.lambda$animateFade$1(view, f2, z10, runnable);
            }
        };
        y3.h hVarObtainTextAlphaSpring = obtainTextAlphaSpring(view, z10);
        if (z10) {
            this.mEnterTextAlphaChannelDone = runnable2;
        } else {
            this.mExitTextAlphaChannelDone = runnable2;
        }
        if (!this.mRunningAnimations.contains(hVarObtainTextAlphaSpring)) {
            this.mRunningAnimations.add(hVarObtainTextAlphaSpring);
        }
        hVarObtainTextAlphaSpring.k(f2);
    }

    private void configureTextAlphaSpring(y3.h hVar, boolean z10) {
        ToolbarGroupTransitionParams toolbarGroupTransitionParamsParams = params();
        z5.a textEnterAlphaSpring = z10 ? toolbarGroupTransitionParamsParams.getTextEnterAlphaSpring() : toolbarGroupTransitionParamsParams.getTextExitAlphaSpring();
        y3.i iVar = new y3.i(z10 ? 1.0f : 0.0f);
        iVar.a(textEnterAlphaSpring.f11069a);
        iVar.b(textEnterAlphaSpring.f11070b);
        hVar.f10778y = iVar;
        hVar.h(z10 ? 0.00390625f : toolbarGroupTransitionParamsParams.getTextExitAlphaMinimumVisibleChange());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$animateFade$1(View view, float f2, boolean z10, Runnable runnable) {
        view.setAlpha(f2);
        if (!z10) {
            view.setVisibility(8);
        }
        this.mAnimatedViews.remove(view);
        if (runnable != null) {
            runnable.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$obtainTextAlphaSpring$2(y3.h hVar, y3.g gVar, boolean z10, float f2, float f10) {
        Runnable runnable;
        this.mRunningAnimations.remove(hVar);
        if (z10 || (runnable = this.mEnterTextAlphaChannelDone) == null) {
            return;
        }
        runnable.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$obtainTextAlphaSpring$3(y3.h hVar, y3.g gVar, boolean z10, float f2, float f10) {
        Runnable runnable;
        this.mRunningAnimations.remove(hVar);
        if (z10 || (runnable = this.mExitTextAlphaChannelDone) == null) {
            return;
        }
        runnable.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startCrossFade$0(int[] iArr, Runnable runnable) {
        int i7 = iArr[0] - 1;
        iArr[0] = i7;
        if (i7 > 0 || runnable == null) {
            return;
        }
        runnable.run();
    }

    private y3.h obtainTextAlphaSpring(View view, boolean z10) {
        y3.h hVar = z10 ? this.mEnterTextAlphaAnim : this.mExitTextAlphaAnim;
        View view2 = z10 ? this.mEnterTextAlphaDriver : this.mExitTextAlphaDriver;
        if (hVar != null && view2 == view) {
            return hVar;
        }
        if (hVar != null) {
            hVar.c();
        }
        final y3.h hVar2 = new y3.h(view, y3.g.f10763x, 1.0f);
        configureTextAlphaSpring(hVar2, z10);
        if (z10) {
            this.mEnterTextAlphaAnim = hVar2;
            this.mEnterTextAlphaDriver = view;
            final int i7 = 0;
            hVar2.a(new y3.e(this) { // from class: com.coui.appcompat.toolbar.l

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ ToolbarTextTransitionController f4069b;

                {
                    this.f4069b = this;
                }

                @Override // y3.e
                public final void onAnimationEnd(y3.g gVar, boolean z11, float f2, float f10) {
                    switch (i7) {
                        case 0:
                            this.f4069b.lambda$obtainTextAlphaSpring$2(hVar2, gVar, z11, f2, f10);
                            break;
                        default:
                            this.f4069b.lambda$obtainTextAlphaSpring$3(hVar2, gVar, z11, f2, f10);
                            break;
                    }
                }
            });
            return hVar2;
        }
        this.mExitTextAlphaAnim = hVar2;
        this.mExitTextAlphaDriver = view;
        final int i10 = 1;
        hVar2.a(new y3.e(this) { // from class: com.coui.appcompat.toolbar.l

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ ToolbarTextTransitionController f4069b;

            {
                this.f4069b = this;
            }

            @Override // y3.e
            public final void onAnimationEnd(y3.g gVar, boolean z11, float f2, float f10) {
                switch (i10) {
                    case 0:
                        this.f4069b.lambda$obtainTextAlphaSpring$2(hVar2, gVar, z11, f2, f10);
                        break;
                    default:
                        this.f4069b.lambda$obtainTextAlphaSpring$3(hVar2, gVar, z11, f2, f10);
                        break;
                }
            }
        });
        return hVar2;
    }

    private ToolbarGroupTransitionParams params() {
        if (this.mParams == null) {
            this.mParams = ToolbarGroupTransitionParamsExtKt.get(ToolbarGroupTransitionParams.Companion);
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
        int i7 = (view != null ? 1 : 0) + (view2 != null ? 1 : 0);
        if (i7 == 0) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        t tVar = new t(3, new int[]{i7}, runnable);
        if (view != null) {
            animateFade(view, false, hashSet.contains(view) && !isAtRestingState(view), tVar);
        }
        if (view2 != null) {
            if (hashSet.contains(view2) && !isAtRestingState(view2)) {
                z10 = true;
            }
            animateFade(view2, true, z10, tVar);
        }
    }
}
