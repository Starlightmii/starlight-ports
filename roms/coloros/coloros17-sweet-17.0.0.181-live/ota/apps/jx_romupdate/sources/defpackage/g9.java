package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.oplus.romupdate.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class g9 extends BaseAdapter {
    public int a = -1;
    public final /* synthetic */ h9 b;

    public g9(h9 h9Var) {
        this.b = h9Var;
        a();
    }

    public final void a() {
        ba baVar = this.b.c;
        da daVar = baVar.v;
        if (daVar != null) {
            baVar.i();
            ArrayList arrayList = baVar.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((da) arrayList.get(i)) == daVar) {
                    this.a = i;
                    return;
                }
            }
        }
        this.a = -1;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final da getItem(int i) {
        h9 h9Var = this.b;
        ba baVar = h9Var.c;
        baVar.i();
        ArrayList arrayList = baVar.j;
        h9Var.getClass();
        int i2 = this.a;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (da) arrayList.get(i);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        h9 h9Var = this.b;
        ba baVar = h9Var.c;
        baVar.i();
        int size = baVar.j.size();
        h9Var.getClass();
        return this.a < 0 ? size : size - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.b.b.inflate(R.layout.abc_list_menu_item_layout, viewGroup, false);
        }
        ((pa) view).a(getItem(i));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
