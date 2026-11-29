package androidx.viewpager2.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.a1;
import androidx.recyclerview.widget.k0;
import androidx.recyclerview.widget.n1;
import androidx.recyclerview.widget.o1;
import com.coui.appcompat.viewpager.COUIViewPager2;

/* JADX INFO: loaded from: classes.dex */
public final class n extends k0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f2312e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f2313f;

    public /* synthetic */ n(ViewGroup viewGroup, int i7) {
        this.f2312e = i7;
        this.f2313f = viewGroup;
    }

    @Override // androidx.recyclerview.widget.k0
    public o1 d(a1 a1Var) {
        switch (this.f2312e) {
            case 1:
                if (!(a1Var instanceof n1)) {
                    return null;
                }
                COUIViewPager2 cOUIViewPager2 = (COUIViewPager2) this.f2313f;
                y8.c cVar = cOUIViewPager2.f4106x.f4118b;
                return cVar != null ? new com.coui.appcompat.viewpager.f(this, cOUIViewPager2.f4088e.getContext(), cVar) : new com.coui.appcompat.viewpager.g(this, cOUIViewPager2.f4088e.getContext());
            default:
                return super.d(a1Var);
        }
    }

    @Override // androidx.recyclerview.widget.k0
    public final View g(a1 a1Var) {
        switch (this.f2312e) {
            case 0:
                Object obj = ((ViewPager2) this.f2313f).f2277n.f8585a;
                break;
            default:
                Object obj2 = ((COUIViewPager2) this.f2313f).f4097o.f8585a;
                break;
        }
        return super.g(a1Var);
    }
}
