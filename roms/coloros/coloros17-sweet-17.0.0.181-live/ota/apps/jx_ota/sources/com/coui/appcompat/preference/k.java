package com.coui.appcompat.preference;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.support.dialog.R$id;

/* JADX INFO: loaded from: classes.dex */
public final class k extends x1.d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f4318h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k(Context context, int i9, CharSequence[] charSequenceArr, CharSequence[] charSequenceArr2, boolean[] zArr, boolean z10, int i10) {
        super(context, i9, charSequenceArr, charSequenceArr2, zArr, z10);
        this.f4318h = i10;
    }

    @Override // x1.d, android.widget.Adapter
    public final View getView(int i9, View view, ViewGroup viewGroup) {
        switch (this.f4318h) {
            case 0:
                View view2 = super.getView(i9, view, viewGroup);
                View viewFindViewById = view2.findViewById(R$id.item_divider);
                int count = getCount();
                if (viewFindViewById != null) {
                    if (count == 1 || i9 == count - 1) {
                        viewFindViewById.setVisibility(8);
                    } else {
                        viewFindViewById.setVisibility(0);
                    }
                }
                return view2;
            default:
                View view3 = super.getView(i9, view, viewGroup);
                View viewFindViewById2 = view3.findViewById(R$id.item_divider);
                int count2 = getCount();
                if (viewFindViewById2 != null) {
                    if (count2 == 1 || i9 == count2 - 1) {
                        viewFindViewById2.setVisibility(8);
                    } else {
                        viewFindViewById2.setVisibility(0);
                    }
                }
                return view3;
        }
    }
}
