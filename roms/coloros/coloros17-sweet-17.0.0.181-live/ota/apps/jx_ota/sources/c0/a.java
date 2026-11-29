package c0;

import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import androidx.appcompat.widget.a2;
import androidx.appcompat.widget.f3;
import androidx.view.e;
import b9.d;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends BaseAdapter implements Filterable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f2692a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f2693b;
    public Cursor c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public d f2694e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public a2 f2695f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public b f2696g;

    public abstract void a(View view, Cursor cursor);

    public void b(Cursor cursor) {
        Cursor cursor2 = this.c;
        if (cursor == cursor2) {
            cursor2 = null;
        } else {
            if (cursor2 != null) {
                d dVar = this.f2694e;
                if (dVar != null) {
                    cursor2.unregisterContentObserver(dVar);
                }
                a2 a2Var = this.f2695f;
                if (a2Var != null) {
                    cursor2.unregisterDataSetObserver(a2Var);
                }
            }
            this.c = cursor;
            if (cursor != null) {
                d dVar2 = this.f2694e;
                if (dVar2 != null) {
                    cursor.registerContentObserver(dVar2);
                }
                a2 a2Var2 = this.f2695f;
                if (a2Var2 != null) {
                    cursor.registerDataSetObserver(a2Var2);
                }
                this.d = cursor.getColumnIndexOrThrow("_id");
                this.f2692a = true;
                notifyDataSetChanged();
            } else {
                this.d = -1;
                this.f2692a = false;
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
        if (!this.f2692a || (cursor = this.c) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i9, View view, ViewGroup viewGroup) {
        if (!this.f2692a) {
            return null;
        }
        this.c.moveToPosition(i9);
        if (view == null) {
            f3 f3Var = (f3) this;
            view = f3Var.f756j.inflate(f3Var.f755i, viewGroup, false);
        }
        a(view, this.c);
        return view;
    }

    @Override // android.widget.Filterable
    public final Filter getFilter() {
        if (this.f2696g == null) {
            b bVar = new b();
            bVar.f2697a = this;
            this.f2696g = bVar;
        }
        return this.f2696g;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i9) {
        Cursor cursor;
        if (!this.f2692a || (cursor = this.c) == null) {
            return null;
        }
        cursor.moveToPosition(i9);
        return this.c;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i9) {
        Cursor cursor;
        if (this.f2692a && (cursor = this.c) != null && cursor.moveToPosition(i9)) {
            return this.c.getLong(this.d);
        }
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i9, View view, ViewGroup viewGroup) {
        if (!this.f2692a) {
            throw new IllegalStateException("this should only be called when the cursor is valid");
        }
        if (!this.c.moveToPosition(i9)) {
            throw new IllegalStateException(e.f(i9, "couldn't move cursor to position "));
        }
        if (view == null) {
            view = d(viewGroup);
        }
        a(view, this.c);
        return view;
    }
}
