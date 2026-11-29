package androidx.appcompat.widget;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.oplus.romupdate.R;
import defpackage.ba;
import defpackage.da;
import defpackage.f5;
import defpackage.ie;
import defpackage.oa;
import defpackage.r0;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class h implements oa {
    public ba a;
    public da b;
    public final /* synthetic */ Toolbar c;

    public h(Toolbar toolbar) {
        this.c = toolbar;
    }

    @Override // defpackage.oa
    public final void a(ba baVar, boolean z) {
    }

    @Override // defpackage.oa
    public final boolean c(da daVar) {
        Toolbar toolbar = this.c;
        KeyEvent.Callback callback = toolbar.i;
        if (callback instanceof f5) {
            ((f5) callback).onActionViewCollapsed();
        }
        toolbar.removeView(toolbar.i);
        toolbar.removeView(toolbar.h);
        toolbar.i = null;
        ArrayList arrayList = toolbar.E;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            toolbar.addView((View) arrayList.get(size));
        }
        arrayList.clear();
        this.b = null;
        toolbar.requestLayout();
        daVar.C = false;
        daVar.n.p(false);
        return true;
    }

    @Override // defpackage.oa
    public final boolean f(da daVar) {
        Toolbar toolbar = this.c;
        int i = toolbar.n;
        int i2 = 2;
        if (toolbar.h == null) {
            AppCompatImageButton appCompatImageButton = new AppCompatImageButton(toolbar.getContext(), null, R.attr.toolbarNavigationButtonStyle);
            toolbar.h = appCompatImageButton;
            appCompatImageButton.setImageDrawable(toolbar.f);
            toolbar.h.setContentDescription(toolbar.g);
            Toolbar.LayoutParams layoutParamsF = Toolbar.f();
            layoutParamsF.a = (i & 112) | 8388611;
            layoutParamsF.b = 2;
            toolbar.h.setLayoutParams(layoutParamsF);
            AppCompatImageButton appCompatImageButton2 = toolbar.h;
            r0 r0Var = new r0(i2);
            r0Var.b = toolbar;
            VarHandle.storeStoreFence();
            appCompatImageButton2.setOnClickListener(r0Var);
        }
        ViewParent parent = toolbar.h.getParent();
        if (parent != toolbar) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(toolbar.h);
            }
            toolbar.addView(toolbar.h);
        }
        View actionView = daVar.getActionView();
        toolbar.i = actionView;
        this.b = daVar;
        ViewParent parent2 = actionView.getParent();
        if (parent2 != toolbar) {
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(toolbar.i);
            }
            Toolbar.LayoutParams layoutParamsF2 = Toolbar.f();
            layoutParamsF2.a = (i & 112) | 8388611;
            layoutParamsF2.b = 2;
            toolbar.i.setLayoutParams(layoutParamsF2);
            toolbar.addView(toolbar.i);
        }
        for (int childCount = toolbar.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = toolbar.getChildAt(childCount);
            if (((Toolbar.LayoutParams) childAt.getLayoutParams()).b != 2 && childAt != toolbar.a) {
                toolbar.removeViewAt(childCount);
                toolbar.E.add(childAt);
            }
        }
        toolbar.requestLayout();
        daVar.C = true;
        daVar.n.p(false);
        KeyEvent.Callback callback = toolbar.i;
        if (callback instanceof f5) {
            ((f5) callback).onActionViewExpanded();
        }
        return true;
    }

    @Override // defpackage.oa
    public final void g() {
        if (this.b != null) {
            ba baVar = this.a;
            if (baVar != null) {
                int size = baVar.f.size();
                for (int i = 0; i < size; i++) {
                    if (this.a.getItem(i) == this.b) {
                        return;
                    }
                }
            }
            c(this.b);
        }
    }

    @Override // defpackage.oa
    public final void i(Context context, ba baVar) {
        da daVar;
        ba baVar2 = this.a;
        if (baVar2 != null && (daVar = this.b) != null) {
            baVar2.d(daVar);
        }
        this.a = baVar;
    }

    @Override // defpackage.oa
    public final boolean j(ie ieVar) {
        return false;
    }

    @Override // defpackage.oa
    public final boolean k() {
        return false;
    }
}
