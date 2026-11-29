package com.oplus.systemui.plugins.r8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class Yf extends BaseAdapter {
    public final MenuC0069bg b;
    public int c = -1;
    public boolean d;
    public final boolean e;
    public final LayoutInflater f;
    public final int g;

    public Yf(MenuC0069bg menuC0069bg, LayoutInflater layoutInflater, boolean z, int i) {
        this.e = z;
        this.f = layoutInflater;
        this.b = menuC0069bg;
        this.g = i;
        a();
    }

    public final void a() {
        MenuC0069bg menuC0069bg = this.b;
        C0180fg c0180fg = menuC0069bg.w;
        if (c0180fg != null) {
            menuC0069bg.i();
            ArrayList arrayList = menuC0069bg.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((C0180fg) arrayList.get(i)) == c0180fg) {
                    this.c = i;
                    return;
                }
            }
        }
        this.c = -1;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C0180fg getItem(int i) {
        ArrayList arrayListL;
        MenuC0069bg menuC0069bg = this.b;
        if (this.e) {
            menuC0069bg.i();
            arrayListL = menuC0069bg.j;
        } else {
            arrayListL = menuC0069bg.l();
        }
        int i2 = this.c;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (C0180fg) arrayListL.get(i);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        ArrayList arrayListL;
        MenuC0069bg menuC0069bg = this.b;
        if (this.e) {
            menuC0069bg.i();
            arrayListL = menuC0069bg.j;
        } else {
            arrayListL = menuC0069bg.l();
        }
        return this.c < 0 ? arrayListL.size() : arrayListL.size() - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        boolean z = false;
        if (view == null) {
            view = this.f.inflate(this.g, viewGroup, false);
        }
        int i2 = getItem(i).b;
        int i3 = i - 1;
        int i4 = i3 >= 0 ? getItem(i3).b : i2;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        if (this.b.m() && i2 != i4) {
            z = true;
        }
        listMenuItemView.setGroupDividerEnabled(z);
        InterfaceC0626vg interfaceC0626vg = (InterfaceC0626vg) view;
        if (this.d) {
            listMenuItemView.setForceShowIcon(true);
        }
        interfaceC0626vg.a(getItem(i));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
