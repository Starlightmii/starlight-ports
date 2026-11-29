package com.coui.appcompat.preference;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.t0;
import androidx.recyclerview.widget.w1;
import com.coui.appcompat.cardlist.COUICardListSelectedItemLayout;
import com.support.preference.R$dimen;
import com.support.preference.R$layout;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class w extends t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f4338a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f4339b;
    public int c;
    public ArrayList d;

    @Override // androidx.recyclerview.widget.t0
    public final int getItemCount() {
        return this.d.size();
    }

    @Override // androidx.recyclerview.widget.t0
    public final int getItemViewType(int i9) {
        return i9 == 0 ? 0 : 1;
    }

    @Override // androidx.recyclerview.widget.t0
    public final void onBindViewHolder(w1 w1Var, int i9) {
        y yVar = (y) w1Var;
        x xVar = (x) this.d.get(i9);
        TextView textView = yVar.f4340a;
        xVar.getClass();
        textView.setText((CharSequence) null);
        COUICardListSelectedItemLayout cOUICardListSelectedItemLayout = yVar.f4341b;
        cOUICardListSelectedItemLayout.setRadius(this.f4339b);
        cOUICardListSelectedItemLayout.setBackgroundColor(this.c);
        if (i9 <= 0) {
            if (i9 == 0) {
                cOUICardListSelectedItemLayout.setClickable(false);
                cOUICardListSelectedItemLayout.setPositionInGroup(1);
                return;
            }
            return;
        }
        int size = this.d.size() - 1;
        Context context = this.f4338a;
        if (i9 == size) {
            cOUICardListSelectedItemLayout.setPositionInGroup(3);
            cOUICardListSelectedItemLayout.setPaddingRelative(cOUICardListSelectedItemLayout.getPaddingStart(), cOUICardListSelectedItemLayout.getPaddingTop(), cOUICardListSelectedItemLayout.getPaddingEnd(), context.getResources().getDimensionPixelOffset(R$dimen.recommended_recyclerView_padding_bottom));
        } else if (cOUICardListSelectedItemLayout.getPaddingBottom() == context.getResources().getDimensionPixelOffset(R$dimen.recommended_recyclerView_padding_bottom)) {
            cOUICardListSelectedItemLayout.setPaddingRelative(cOUICardListSelectedItemLayout.getPaddingStart(), cOUICardListSelectedItemLayout.getPaddingTop(), cOUICardListSelectedItemLayout.getPaddingEnd(), 0);
            cOUICardListSelectedItemLayout.setPositionInGroup(2);
        } else {
            cOUICardListSelectedItemLayout.setPositionInGroup(2);
        }
        cOUICardListSelectedItemLayout.setOnClickListener(new v());
    }

    @Override // androidx.recyclerview.widget.t0
    public final w1 onCreateViewHolder(ViewGroup viewGroup, int i9) {
        return i9 == 0 ? new y(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.item_recommended_head_textview, viewGroup, false)) : new y(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.item_recommended_common_textview, viewGroup, false));
    }
}
