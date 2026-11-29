package androidx.appcompat.app;

import android.R;
import android.content.Context;
import android.database.Cursor;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckedTextView;
import android.widget.CursorAdapter;

/* JADX INFO: loaded from: classes.dex */
public final class e extends CursorAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f292a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f293b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AlertController$RecycleListView f294c;
    public final /* synthetic */ k d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h f295e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(h hVar, ContextThemeWrapper contextThemeWrapper, Cursor cursor, AlertController$RecycleListView alertController$RecycleListView, k kVar) {
        super((Context) contextThemeWrapper, cursor, false);
        this.f295e = hVar;
        this.f294c = alertController$RecycleListView;
        this.d = kVar;
        Cursor cursor2 = getCursor();
        this.f292a = cursor2.getColumnIndexOrThrow(hVar.J);
        this.f293b = cursor2.getColumnIndexOrThrow(hVar.K);
    }

    @Override // android.widget.CursorAdapter
    public final void bindView(View view, Context context, Cursor cursor) {
        ((CheckedTextView) view.findViewById(R.id.text1)).setText(cursor.getString(this.f292a));
        this.f294c.setItemChecked(cursor.getPosition(), cursor.getInt(this.f293b) == 1);
    }

    @Override // android.widget.CursorAdapter
    public final View newView(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f295e.f310b.inflate(this.d.L, viewGroup, false);
    }
}
