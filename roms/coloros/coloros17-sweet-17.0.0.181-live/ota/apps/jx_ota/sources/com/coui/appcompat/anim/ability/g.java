package com.coui.appcompat.anim.ability;

import android.os.Looper;
import android.view.View;
import com.coui.appcompat.poplist.RoundFrameLayout;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3204a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p f3205b;

    public /* synthetic */ g(p pVar, int i9) {
        this.f3204a = i9;
        this.f3205b = pVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i9 = this.f3204a;
        p this$0 = this.f3205b;
        switch (i9) {
            case 0:
                kotlin.jvm.internal.j.g(this$0, "this$0");
                RoundFrameLayout roundFrameLayout = this$0.c;
                if (roundFrameLayout != null && roundFrameLayout.isAttachedToWindow() && this$0.f3219b.f3203h && this$0.f3219b.i()) {
                    if (roundFrameLayout.isAttachedToWindow()) {
                        roundFrameLayout.c(this$0.f3225j.f3241a, this$0.f3225j.f3241a, true);
                    }
                    if (!this$0.f3220e) {
                        float f3 = this$0.f3223h.f3197a;
                        RoundFrameLayout roundFrameLayout2 = this$0.c;
                        if (roundFrameLayout2 != null) {
                            if (kotlin.jvm.internal.j.b(Looper.myLooper(), Looper.getMainLooper())) {
                                this$0.d(f3);
                            } else {
                                roundFrameLayout2.post(new i(this$0, f3, 0));
                            }
                        }
                    }
                    RoundFrameLayout roundFrameLayout3 = this$0.c;
                    if (roundFrameLayout3 != null) {
                        roundFrameLayout3.postOnAnimation(this$0.B);
                    }
                    break;
                }
                break;
            default:
                float fG = hg.c.g(this$0.f3225j.f3241a, this$0.f3219b.e());
                this$0.f3225j.f3241a = fG;
                this$0.f3219b.f3200e = hg.c.g(fG, 0.0f);
                View viewJ = this$0.j();
                if (viewJ != null) {
                    float alpha = viewJ.getAlpha();
                    this$0.f3224i.f3184a = alpha;
                    f fVar = this$0.f3219b;
                    fVar.getClass();
                    fVar.f3201f = hg.c.h(alpha, 0.0f, 1.0f);
                }
                this$0.g();
                this$0.f3218a.J = false;
                this$0.f3219b.f3202g = 0;
                break;
        }
    }
}
