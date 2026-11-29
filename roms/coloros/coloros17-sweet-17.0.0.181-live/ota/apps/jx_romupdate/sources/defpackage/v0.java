package defpackage;

import android.view.View;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.ActivityChooserView;
import androidx.appcompat.widget.b;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class v0 extends q7 {
    public final /* synthetic */ int j;
    public final /* synthetic */ View k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(ActionMenuItemView actionMenuItemView) {
        super(actionMenuItemView);
        this.j = 0;
        this.k = actionMenuItemView;
    }

    @Override // defpackage.q7
    public final xd b() {
        w0 w0Var;
        int i = this.j;
        View view = this.k;
        switch (i) {
            case 0:
                x0 x0Var = ((ActionMenuItemView) view).h;
                if (x0Var == null || (w0Var = x0Var.a.r) == null) {
                    return null;
                }
                return w0Var.a();
            case 1:
                w0 w0Var2 = ((z0) view).c.q;
                if (w0Var2 == null) {
                    return null;
                }
                return w0Var2.a();
            default:
                return ((ActivityChooserView) view).b();
        }
    }

    @Override // defpackage.q7
    public final boolean c() {
        xd xdVarB;
        int i = this.j;
        View view = this.k;
        switch (i) {
            case 0:
                ActionMenuItemView actionMenuItemView = (ActionMenuItemView) view;
                aa aaVar = actionMenuItemView.f;
                return aaVar != null && aaVar.a(actionMenuItemView.c) && (xdVarB = b()) != null && xdVarB.b();
            case 1:
                ((z0) view).c.l();
                return true;
            default:
                ActivityChooserView activityChooserView = (ActivityChooserView) view;
                if (activityChooserView.b().y.isShowing() || !activityChooserView.h) {
                    return true;
                }
                activityChooserView.a.getClass();
                k3.k("No data model. Did you call #setDataModel?");
                return false;
        }
    }

    @Override // defpackage.q7
    public boolean d() {
        int i = this.j;
        View view = this.k;
        switch (i) {
            case 1:
                b bVar = ((z0) view).c;
                if (bVar.s != null) {
                    return false;
                }
                bVar.d();
                return true;
            case 2:
                ((ActivityChooserView) view).a();
                return true;
            default:
                return super.d();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v0(View view, View view2, int i) {
        super(view2);
        this.j = i;
        this.k = view;
    }
}
