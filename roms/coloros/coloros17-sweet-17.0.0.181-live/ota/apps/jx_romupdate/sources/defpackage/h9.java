package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import androidx.appcompat.view.menu.ExpandedMenuView;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class h9 implements oa, AdapterView.OnItemClickListener {
    public Context a;
    public LayoutInflater b;
    public ba c;
    public ExpandedMenuView d;
    public na e;
    public g9 f;

    public h9(ContextWrapper contextWrapper) {
        this.a = contextWrapper;
        this.b = LayoutInflater.from(contextWrapper);
    }

    @Override // defpackage.oa
    public final void a(ba baVar, boolean z) {
        na naVar = this.e;
        if (naVar != null) {
            naVar.a(baVar, z);
        }
    }

    @Override // defpackage.oa
    public final boolean c(da daVar) {
        return false;
    }

    @Override // defpackage.oa
    public final void e(na naVar) {
        throw null;
    }

    @Override // defpackage.oa
    public final boolean f(da daVar) {
        return false;
    }

    @Override // defpackage.oa
    public final void g() {
        g9 g9Var = this.f;
        if (g9Var != null) {
            g9Var.notifyDataSetChanged();
        }
    }

    @Override // defpackage.oa
    public final void i(Context context, ba baVar) {
        if (this.a != null) {
            this.a = context;
            if (this.b == null) {
                this.b = LayoutInflater.from(context);
            }
        }
        this.c = baVar;
        g9 g9Var = this.f;
        if (g9Var != null) {
            g9Var.notifyDataSetChanged();
        }
    }

    @Override // defpackage.oa
    public final boolean j(ie ieVar) {
        boolean zHasVisibleItems = ieVar.hasVisibleItems();
        Context context = ieVar.a;
        if (!zHasVisibleItems) {
            return false;
        }
        ca caVar = new ca();
        caVar.a = ieVar;
        r1 r1Var = new r1(context);
        n1 n1Var = r1Var.a;
        h9 h9Var = new h9(n1Var.a);
        caVar.c = h9Var;
        h9Var.e = caVar;
        ieVar.b(h9Var, context);
        h9 h9Var2 = caVar.c;
        if (h9Var2.f == null) {
            h9Var2.f = new g9(h9Var2);
        }
        n1Var.g = h9Var2.f;
        n1Var.h = caVar;
        View view = ieVar.o;
        if (view != null) {
            n1Var.e = view;
        } else {
            n1Var.c = ieVar.n;
            n1Var.d = ieVar.m;
        }
        n1Var.f = caVar;
        s1 s1VarA = r1Var.a();
        caVar.b = s1VarA;
        s1VarA.setOnDismissListener(caVar);
        WindowManager.LayoutParams attributes = caVar.b.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        caVar.b.show();
        na naVar = this.e;
        if (naVar == null) {
            return true;
        }
        naVar.e(ieVar);
        return true;
    }

    @Override // defpackage.oa
    public final boolean k() {
        return false;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        this.c.q(this.f.getItem(i), this, 0);
    }
}
