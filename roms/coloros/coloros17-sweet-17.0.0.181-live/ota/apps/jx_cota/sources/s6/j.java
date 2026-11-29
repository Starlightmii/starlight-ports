package s6;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class j extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9008a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k f9009b;

    public /* synthetic */ j(k kVar, int i7) {
        this.f9008a = i7;
        this.f9009b = kVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        switch (this.f9008a) {
            case 1:
                super.onAnimationEnd(animator);
                k kVar = this.f9009b;
                super/*android.graphics.drawable.Drawable*/.setVisible(false, false);
                ArrayList arrayList = kVar.f9015f;
                if (arrayList != null && !kVar.f9016g) {
                    int size = arrayList.size();
                    int i7 = 0;
                    while (i7 < size) {
                        Object obj = arrayList.get(i7);
                        i7++;
                        ((c) obj).a();
                    }
                    break;
                }
                break;
            default:
                super.onAnimationEnd(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.f9008a) {
            case 0:
                super.onAnimationStart(animator);
                k kVar = this.f9009b;
                ArrayList arrayList = kVar.f9015f;
                if (arrayList != null && !kVar.f9016g) {
                    int size = arrayList.size();
                    int i7 = 0;
                    while (i7 < size) {
                        Object obj = arrayList.get(i7);
                        i7++;
                        ((c) obj).getClass();
                    }
                    break;
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
