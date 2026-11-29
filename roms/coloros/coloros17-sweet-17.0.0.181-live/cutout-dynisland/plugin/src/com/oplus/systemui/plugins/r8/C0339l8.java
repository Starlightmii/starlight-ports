package com.oplus.systemui.plugins.r8;

import android.database.Cursor;
import android.util.Log;
import android.widget.Filter;
import androidx.appcompat.widget.SearchView;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.l8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0339l8 extends Filter {
    public AbstractC0311k8 a;

    @Override // android.widget.Filter
    public final CharSequence convertResultToString(Object obj) {
        return ((Tm) this.a).c((Cursor) obj);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0034  */
    @Override // android.widget.Filter
    public final Filter.FilterResults performFiltering(CharSequence charSequence) {
        String string;
        Cursor cursorG;
        Tm tm = (Tm) this.a;
        if (charSequence == null) {
            string = "";
        } else {
            tm.getClass();
            string = charSequence.toString();
        }
        SearchView searchView = tm.l;
        if (searchView.getVisibility() == 0 && searchView.getWindowVisibility() == 0) {
            try {
                cursorG = tm.g(tm.m, string);
                if (cursorG != null) {
                    cursorG.getCount();
                } else {
                    cursorG = null;
                }
            } catch (RuntimeException e) {
                Log.w("SuggestionsAdapter", "Search suggestions query threw an exception.", e);
            }
        } else {
            cursorG = null;
        }
        Filter.FilterResults filterResults = new Filter.FilterResults();
        if (cursorG != null) {
            filterResults.count = cursorG.getCount();
            filterResults.values = cursorG;
        } else {
            filterResults.count = 0;
            filterResults.values = null;
        }
        return filterResults;
    }

    @Override // android.widget.Filter
    public final void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
        AbstractC0311k8 abstractC0311k8 = this.a;
        Cursor cursor = abstractC0311k8.d;
        Object obj = filterResults.values;
        if (obj == null || obj == cursor) {
            return;
        }
        ((Tm) abstractC0311k8).b((Cursor) obj);
    }
}
