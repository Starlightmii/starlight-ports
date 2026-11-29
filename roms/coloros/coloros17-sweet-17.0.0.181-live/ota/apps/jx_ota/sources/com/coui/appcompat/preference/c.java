package com.coui.appcompat.preference;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import androidx.fragment.app.FragmentActivity;
import com.support.preference.R$id;

/* JADX INFO: loaded from: classes.dex */
public final class c extends ArrayAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ListView f4308a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a f4309b;
    public final /* synthetic */ d c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar, FragmentActivity fragmentActivity, int i9, int i10, CharSequence[] charSequenceArr, ListView listView, a aVar) {
        super(fragmentActivity, i9, i10, charSequenceArr);
        this.c = dVar;
        this.f4308a = listView;
        this.f4309b = aVar;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final long getItemId(int i9) {
        return i9;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i9, View view, ViewGroup viewGroup) {
        View view2 = super.getView(i9, view, viewGroup);
        d dVar = this.c;
        int i10 = 1;
        if (i9 == dVar.A0) {
            ListView listView = this.f4308a;
            listView.setItemChecked(listView.getHeaderViewsCount() + i9, true);
        }
        View viewFindViewById = view2.findViewById(R$id.item_divider);
        int count = getCount();
        if (viewFindViewById != null) {
            if (count == 1 || i9 == count - 1) {
                viewFindViewById.setVisibility(8);
            } else {
                viewFindViewById.setVisibility(0);
            }
        }
        view2.setOnClickListener(new b(this, i9, 0));
        int length = ((COUIActivityDialogPreference) dVar.d0()).Z.length;
        if (length == 1) {
            i10 = 4;
        } else if (i9 != 0) {
            i10 = i9 == length - 1 ? 3 : 2;
        }
        a8.e.K(view2, i10);
        return view2;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final boolean hasStableIds() {
        return true;
    }
}
