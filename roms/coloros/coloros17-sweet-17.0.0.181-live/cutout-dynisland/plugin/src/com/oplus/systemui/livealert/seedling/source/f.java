package com.oplus.systemui.livealert.seedling.source;

import android.view.SurfaceControl;
import com.oplus.dynamicframerate.DynamicFrameRateManager;
import com.oplus.systemui.plugins.r8.K8;
import com.oplus.systemui.plugins.r8.Li;
import com.oplus.systemui.plugins.seedling.animatorscenes.AnimatorSceneType;
import com.oplus.systemui.plugins.shared.template.component.module.animator.k;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements Runnable {
    public final /* synthetic */ int b = 3;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ f(int i, k kVar, com.oplus.systemui.plugins.shared.template.component.module.animator.h hVar) {
        this.c = i;
        this.d = kVar;
        this.e = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                SeedlingSourceProvider.notifyProcessDied$lambda$10((SeedlingSourceProvider) this.d, this.c, (String) this.e);
                break;
            case 1:
                ((Li) ((K8) this.d).c).a(this.c, (Serializable) this.e);
                break;
            case 2:
                DynamicFrameRateManager.setFrameRateNoContext((Integer) this.d, (SurfaceControl.Transaction) null, ((AnimatorSceneType) this.e).a(), this.c, com.oplus.systemui.plugins.seedling.util.a.a);
                break;
            default:
                if (this.c == ((k) this.d).g) {
                    ((com.oplus.systemui.plugins.shared.template.component.module.animator.h) this.e).invoke();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ f(SeedlingSourceProvider seedlingSourceProvider, int i, String str) {
        this.d = seedlingSourceProvider;
        this.c = i;
        this.e = str;
    }

    public /* synthetic */ f(K8 k8, int i, Serializable serializable) {
        this.d = k8;
        this.c = i;
        this.e = serializable;
    }

    public /* synthetic */ f(Integer num, AnimatorSceneType animatorSceneType, int i) {
        this.d = num;
        this.e = animatorSceneType;
        this.c = i;
    }
}
