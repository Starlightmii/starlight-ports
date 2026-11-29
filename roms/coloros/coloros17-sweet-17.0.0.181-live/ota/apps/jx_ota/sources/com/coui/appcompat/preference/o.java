package com.coui.appcompat.preference;

import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.widget.d2;
import com.coui.appcompat.poplist.o0;
import com.google.android.material.textfield.MaterialAutoCompleteTextView;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class o implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4325b;

    public /* synthetic */ o(Object obj, int i9) {
        this.f4324a = i9;
        this.f4325b = obj;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i9, long j2) {
        CharSequence[] charSequenceArr;
        Object item;
        switch (this.f4324a) {
            case 0:
                COUIMenuPreference cOUIMenuPreference = (COUIMenuPreference) this.f4325b;
                ArrayList arrayList = cOUIMenuPreference.C0;
                int i10 = -1;
                if (arrayList != null && i9 >= 0 && i9 < arrayList.size() && ((o0) arrayList.get(i9)) != null) {
                    for (int i11 = 0; i11 <= i9 && i11 < arrayList.size(); i11++) {
                        if (((o0) arrayList.get(i11)) != null) {
                            i10++;
                        }
                    }
                }
                if (i10 < 0 || (charSequenceArr = cOUIMenuPreference.f4221x0) == null || i10 >= charSequenceArr.length) {
                    e2.a.a("COUIMenuPreference", "OnItemClick: skip value update, position=" + i9 + ", valueIndex=" + i10);
                } else if (cOUIMenuPreference.f(charSequenceArr[i10].toString())) {
                    cOUIMenuPreference.J(cOUIMenuPreference.f4221x0[i10].toString());
                }
                ((com.coui.appcompat.poplist.m) cOUIMenuPreference.D0.c).dismiss();
                break;
            default:
                MaterialAutoCompleteTextView materialAutoCompleteTextView = (MaterialAutoCompleteTextView) this.f4325b;
                if (i9 < 0) {
                    d2 d2Var = materialAutoCompleteTextView.f5766e;
                    item = !d2Var.E.isShowing() ? null : d2Var.c.getSelectedItem();
                } else {
                    item = materialAutoCompleteTextView.getAdapter().getItem(i9);
                }
                MaterialAutoCompleteTextView.a(materialAutoCompleteTextView, item);
                AdapterView.OnItemClickListener onItemClickListener = materialAutoCompleteTextView.getOnItemClickListener();
                d2 d2Var2 = materialAutoCompleteTextView.f5766e;
                if (onItemClickListener != null) {
                    if (view == null || i9 < 0) {
                        view = d2Var2.E.isShowing() ? d2Var2.c.getSelectedView() : null;
                        i9 = !d2Var2.E.isShowing() ? -1 : d2Var2.c.getSelectedItemPosition();
                        j2 = !d2Var2.E.isShowing() ? Long.MIN_VALUE : d2Var2.c.getSelectedItemId();
                    }
                    onItemClickListener.onItemClick(d2Var2.c, view, i9, j2);
                }
                d2Var2.dismiss();
                break;
        }
    }
}
