package n0;

import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import androidx.appcompat.widget.a2;
import androidx.appcompat.widget.e3;

/* JADX INFO: loaded from: classes.dex */
public abstract class b extends BaseAdapter implements Filterable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f7209a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f7210b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Cursor f7211c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f7212e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public a2 f7213f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public c f7214g;

    public abstract void a(View view, Cursor cursor);

    public void b(Cursor cursor) {
        Cursor cursor2 = this.f7211c;
        if (cursor == cursor2) {
            cursor2 = null;
        } else {
            if (cursor2 != null) {
                a aVar = this.f7212e;
                if (aVar != null) {
                    cursor2.unregisterContentObserver(aVar);
                }
                a2 a2Var = this.f7213f;
                if (a2Var != null) {
                    cursor2.unregisterDataSetObserver(a2Var);
                }
            }
            this.f7211c = cursor;
            if (cursor != null) {
                a aVar2 = this.f7212e;
                if (aVar2 != null) {
                    cursor.registerContentObserver(aVar2);
                }
                a2 a2Var2 = this.f7213f;
                if (a2Var2 != null) {
                    cursor.registerDataSetObserver(a2Var2);
                }
                this.d = cursor.getColumnIndexOrThrow("_id");
                this.f7209a = true;
                notifyDataSetChanged();
            } else {
                this.d = -1;
                this.f7209a = false;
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
        if (!this.f7209a || (cursor = this.f7211c) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i7, View view, ViewGroup viewGroup) {
        if (!this.f7209a) {
            return null;
        }
        this.f7211c.moveToPosition(i7);
        if (view == null) {
            e3 e3Var = (e3) this;
            view = e3Var.j.inflate(e3Var.f721i, viewGroup, false);
        }
        a(view, this.f7211c);
        return view;
    }

    @Override // android.widget.Filterable
    public final Filter getFilter() {
        if (this.f7214g == null) {
            c cVar = new c();
            cVar.f7215a = this;
            this.f7214g = cVar;
        }
        return this.f7214g;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i7) {
        Cursor cursor;
        if (!this.f7209a || (cursor = this.f7211c) == null) {
            return null;
        }
        cursor.moveToPosition(i7);
        return this.f7211c;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i7) {
        Cursor cursor;
        if (this.f7209a && (cursor = this.f7211c) != null && cursor.moveToPosition(i7)) {
            return this.f7211c.getLong(this.d);
        }
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i7, View view, ViewGroup viewGroup) {
        if (!this.f7209a) {
            throw new IllegalStateException("this should only be called when the cursor is valid");
        }
        if (!this.f7211c.moveToPosition(i7)) {
            throw new IllegalStateException(okio.a.f(i7, "couldn't move cursor to position "));
        }
        if (view == null) {
            view = d(viewGroup);
        }
        a(view, this.f7211c);
        return view;
    }
}
