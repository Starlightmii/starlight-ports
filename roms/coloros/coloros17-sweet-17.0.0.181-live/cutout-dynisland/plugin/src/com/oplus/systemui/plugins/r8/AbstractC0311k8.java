package com.oplus.systemui.plugins.r8;

import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.k8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0311k8 extends BaseAdapter implements Filterable {
    public boolean b;
    public boolean c;
    public Cursor d;
    public int e;
    public com.oplus.systemui.livealert.seedling.origin.p f;
    public C0283j8 g;
    public C0339l8 h;

    public abstract void a(View view, Cursor cursor);

    public void b(Cursor cursor) {
        Cursor cursor2 = this.d;
        if (cursor == cursor2) {
            cursor2 = null;
        } else {
            if (cursor2 != null) {
                com.oplus.systemui.livealert.seedling.origin.p pVar = this.f;
                if (pVar != null) {
                    cursor2.unregisterContentObserver(pVar);
                }
                C0283j8 c0283j8 = this.g;
                if (c0283j8 != null) {
                    cursor2.unregisterDataSetObserver(c0283j8);
                }
            }
            this.d = cursor;
            if (cursor != null) {
                com.oplus.systemui.livealert.seedling.origin.p pVar2 = this.f;
                if (pVar2 != null) {
                    cursor.registerContentObserver(pVar2);
                }
                C0283j8 c0283j9 = this.g;
                if (c0283j9 != null) {
                    cursor.registerDataSetObserver(c0283j9);
                }
                this.e = cursor.getColumnIndexOrThrow("_id");
                this.b = true;
                notifyDataSetChanged();
            } else {
                this.e = -1;
                this.b = false;
                notifyDataSetInvalidated();
            }
        }
        if (cursor2 != null) {
            cursor2.close();
        }
    }

    public abstract String c(Cursor cursor);

    public abstract View d(ViewGroup viewGroup);

    @Override // android.widget.Adapter
    public final int getCount() {
        Cursor cursor;
        if (!this.b || (cursor = this.d) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i, View view, ViewGroup viewGroup) {
        if (!this.b) {
            return null;
        }
        this.d.moveToPosition(i);
        if (view == null) {
            Tm tm = (Tm) this;
            view = tm.k.inflate(tm.j, viewGroup, false);
        }
        a(view, this.d);
        return view;
    }

    @Override // android.widget.Filterable
    public final Filter getFilter() {
        if (this.h == null) {
            C0339l8 c0339l8 = new C0339l8();
            c0339l8.a = this;
            this.h = c0339l8;
        }
        return this.h;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i) {
        Cursor cursor;
        if (!this.b || (cursor = this.d) == null) {
            return null;
        }
        cursor.moveToPosition(i);
        return this.d;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        Cursor cursor;
        if (this.b && (cursor = this.d) != null && cursor.moveToPosition(i)) {
            return this.d.getLong(this.e);
        }
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (!this.b) {
            throw new IllegalStateException("this should only be called when the cursor is valid");
        }
        if (!this.d.moveToPosition(i)) {
            throw new IllegalStateException(AbstractC0517rj.h(i, "couldn't move cursor to position "));
        }
        if (view == null) {
            view = d(viewGroup);
        }
        a(view, this.d);
        return view;
    }
}
