package com.oplus.systemui.plugins.r8;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.oplus.systemui.plugins.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class Be extends BaseAdapter {
    public int b = -1;
    public final /* synthetic */ Ce c;

    public Be(Ce ce) {
        this.c = ce;
        a();
    }

    public final void a() {
        MenuC0069bg menuC0069bg = this.c.d;
        C0180fg c0180fg = menuC0069bg.w;
        if (c0180fg != null) {
            menuC0069bg.i();
            ArrayList arrayList = menuC0069bg.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((C0180fg) arrayList.get(i)) == c0180fg) {
                    this.b = i;
                    return;
                }
            }
        }
        this.b = -1;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C0180fg getItem(int i) {
        Ce ce = this.c;
        MenuC0069bg menuC0069bg = ce.d;
        menuC0069bg.i();
        ArrayList arrayList = menuC0069bg.j;
        ce.getClass();
        int i2 = this.b;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (C0180fg) arrayList.get(i);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        Ce ce = this.c;
        MenuC0069bg menuC0069bg = ce.d;
        menuC0069bg.i();
        int size = menuC0069bg.j.size();
        ce.getClass();
        return this.b < 0 ? size : size - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.c.c.inflate(R.layout.abc_list_menu_item_layout, viewGroup, false);
        }
        ((InterfaceC0626vg) view).a(getItem(i));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
