package androidx.appcompat.app;

import android.R;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;

/* JADX INFO: loaded from: classes.dex */
public final class b extends ArrayAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AlertController$RecycleListView f378a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f379b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(e eVar, ContextThemeWrapper contextThemeWrapper, int i9, CharSequence[] charSequenceArr, AlertController$RecycleListView alertController$RecycleListView) {
        super(contextThemeWrapper, i9, R.id.text1, charSequenceArr);
        this.f379b = eVar;
        this.f378a = alertController$RecycleListView;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i9, View view, ViewGroup viewGroup) {
        View view2 = super.getView(i9, view, viewGroup);
        boolean[] zArr = this.f379b.f418v;
        if (zArr != null && zArr[i9]) {
            this.f378a.setItemChecked(i9, true);
        }
        return view2;
    }
}
