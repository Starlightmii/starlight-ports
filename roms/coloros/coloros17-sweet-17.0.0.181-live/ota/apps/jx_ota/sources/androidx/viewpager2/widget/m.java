package androidx.viewpager2.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.e1;
import androidx.recyclerview.widget.o0;
import androidx.recyclerview.widget.r1;
import androidx.recyclerview.widget.s1;
import com.coui.appcompat.viewpager.COUIViewPager2;

/* JADX INFO: loaded from: classes.dex */
public final class m extends o0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f2412e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f2413f;

    public /* synthetic */ m(ViewGroup viewGroup, int i9) {
        this.f2412e = i9;
        this.f2413f = viewGroup;
    }

    @Override // androidx.recyclerview.widget.o0
    public s1 d(e1 e1Var) {
        switch (this.f2412e) {
            case 1:
                if (!(e1Var instanceof r1)) {
                    return null;
                }
                COUIViewPager2 cOUIViewPager2 = (COUIViewPager2) this.f2413f;
                com.coui.appcompat.viewpager.d dVar = cOUIViewPager2.D.f4847b;
                return dVar != null ? new com.coui.appcompat.viewpager.g(this, cOUIViewPager2.f4821e.getContext(), dVar) : new com.coui.appcompat.viewpager.h(this, cOUIViewPager2.f4821e.getContext());
            default:
                return super.d(e1Var);
        }
    }

    @Override // androidx.recyclerview.widget.o0
    public final View g(e1 e1Var) {
        switch (this.f2412e) {
            case 0:
                Object obj = ((ViewPager2) this.f2413f).f2382t.f8911b;
                break;
            default:
                Object obj2 = ((COUIViewPager2) this.f2413f).f4831u.f10402a;
                break;
        }
        return super.g(e1Var);
    }
}
