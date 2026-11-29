package androidx.viewpager2.widget;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.m1;
import androidx.recyclerview.widget.s1;
import androidx.recyclerview.widget.t1;
import com.coui.appcompat.viewpager.COUIViewPager2;

/* JADX INFO: loaded from: classes.dex */
public final class j extends LinearLayoutManager {
    public final /* synthetic */ int E;
    public final /* synthetic */ ViewGroup F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j(ViewGroup viewGroup, int i9) {
        super(1);
        this.E = i9;
        this.F = viewGroup;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.e1
    public void B0(RecyclerView recyclerView, int i9) {
        switch (this.E) {
            case 1:
                com.coui.appcompat.viewpager.f fVar = new com.coui.appcompat.viewpager.f((COUIViewPager2) this.F, recyclerView.getContext());
                fVar.f2073s = i9;
                C0(fVar);
                break;
            default:
                super.B0(recyclerView, i9);
                break;
        }
    }

    @Override // androidx.recyclerview.widget.e1
    public void C0(s1 s1Var) {
        switch (this.E) {
            case 1:
                super.C0(s1Var);
                ((COUIViewPager2) this.F).C.e(true);
                break;
            default:
                super.C0(s1Var);
                break;
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void E0(t1 t1Var, int[] iArr) {
        switch (this.E) {
            case 0:
                ViewPager2 viewPager2 = (ViewPager2) this.F;
                int offscreenPageLimit = viewPager2.getOffscreenPageLimit();
                if (offscreenPageLimit != -1) {
                    int pageSize = viewPager2.getPageSize() * offscreenPageLimit;
                    iArr[0] = pageSize;
                    iArr[1] = pageSize;
                } else {
                    super.E0(t1Var, iArr);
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
                    super.E0(t1Var, iArr);
                }
                break;
        }
    }

    @Override // androidx.recyclerview.widget.e1
    public final void W(m1 m1Var, t1 t1Var, a0.e eVar) {
        switch (this.E) {
            case 0:
                super.W(m1Var, t1Var, eVar);
                ((ViewPager2) this.F).f2387z.getClass();
                break;
            default:
                super.W(m1Var, t1Var, eVar);
                ((COUIViewPager2) this.F).f4823g.getClass();
                break;
        }
    }

    @Override // androidx.recyclerview.widget.e1
    public void i0(int i9) {
        switch (this.E) {
            case 1:
                if (i9 == 0) {
                    ((COUIViewPager2) this.F).C.e(false);
                }
                break;
        }
    }

    @Override // androidx.recyclerview.widget.e1
    public final boolean j0(m1 m1Var, t1 t1Var, int i9, Bundle bundle) {
        switch (this.E) {
            case 0:
                ((ViewPager2) this.F).f2387z.getClass();
                break;
            default:
                ((COUIViewPager2) this.F).f4823g.getClass();
                break;
        }
        return super.j0(m1Var, t1Var, i9, bundle);
    }

    @Override // androidx.recyclerview.widget.e1
    public final boolean o0(RecyclerView recyclerView, View view, Rect rect, boolean z10, boolean z11) {
        switch (this.E) {
        }
        return false;
    }
}
