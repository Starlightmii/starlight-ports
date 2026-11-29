package androidx.viewpager2.widget;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.i1;
import androidx.recyclerview.widget.o1;
import androidx.recyclerview.widget.p1;
import com.coui.appcompat.viewpager.COUIViewPager2;

/* JADX INFO: loaded from: classes.dex */
public final class k extends LinearLayoutManager {
    public final /* synthetic */ int E;
    public final /* synthetic */ ViewGroup F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k(ViewGroup viewGroup, int i7) {
        super(1);
        this.E = i7;
        this.F = viewGroup;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.a1
    public void B0(RecyclerView recyclerView, int i7) {
        switch (this.E) {
            case 1:
                com.coui.appcompat.viewpager.e eVar = new com.coui.appcompat.viewpager.e((COUIViewPager2) this.F, recyclerView.getContext());
                eVar.f1903s = i7;
                C0(eVar);
                break;
            default:
                super.B0(recyclerView, i7);
                break;
        }
    }

    @Override // androidx.recyclerview.widget.a1
    public void C0(o1 o1Var) {
        switch (this.E) {
            case 1:
                super.C0(o1Var);
                ((COUIViewPager2) this.F).f4105w.b(true);
                break;
            default:
                super.C0(o1Var);
                break;
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void E0(p1 p1Var, int[] iArr) {
        switch (this.E) {
            case 0:
                ViewPager2 viewPager2 = (ViewPager2) this.F;
                int offscreenPageLimit = viewPager2.getOffscreenPageLimit();
                if (offscreenPageLimit != -1) {
                    int pageSize = viewPager2.getPageSize() * offscreenPageLimit;
                    iArr[0] = pageSize;
                    iArr[1] = pageSize;
                } else {
                    super.E0(p1Var, iArr);
                }
                break;
            default:
                COUIViewPager2 cOUIViewPager2 = (COUIViewPager2) this.F;
                int offscreenPageLimit2 = cOUIViewPager2.getOffscreenPageLimit();
                if (offscreenPageLimit2 != -1) {
                    int pageSize2 = cOUIViewPager2.getPageSize() * offscreenPageLimit2;
                    iArr[0] = pageSize2;
                    iArr[1] = pageSize2;
                } else {
                    super.E0(p1Var, iArr);
                }
                break;
        }
    }

    @Override // androidx.recyclerview.widget.a1
    public final void W(i1 i1Var, p1 p1Var, j0.g gVar) {
        switch (this.E) {
            case 0:
                super.W(i1Var, p1Var, gVar);
                ((ViewPager2) this.F).f2283t.getClass();
                break;
            default:
                super.W(i1Var, p1Var, gVar);
                ((COUIViewPager2) this.F).f4090g.getClass();
                break;
        }
    }

    @Override // androidx.recyclerview.widget.a1
    public void i0(int i7) {
        switch (this.E) {
            case 1:
                if (i7 == 0) {
                    ((COUIViewPager2) this.F).f4105w.b(false);
                }
                break;
        }
    }

    @Override // androidx.recyclerview.widget.a1
    public final boolean j0(i1 i1Var, p1 p1Var, int i7, Bundle bundle) {
        switch (this.E) {
            case 0:
                ((ViewPager2) this.F).f2283t.getClass();
                break;
            default:
                ((COUIViewPager2) this.F).f4090g.getClass();
                break;
        }
        return super.j0(i1Var, p1Var, i7, bundle);
    }

    @Override // androidx.recyclerview.widget.a1
    public final boolean o0(RecyclerView recyclerView, View view, Rect rect, boolean z10, boolean z11) {
        switch (this.E) {
        }
        return false;
    }
}
