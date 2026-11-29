package com.oplus.systemui.plugins.r8;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import androidx.appcompat.widget.SearchView;

/* JADX INFO: loaded from: classes2.dex */
public final class Gk implements TextWatcher {
    public final /* synthetic */ SearchView b;

    public Gk(SearchView searchView) {
        this.b = searchView;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        SearchView searchView = this.b;
        Editable text = searchView.q.getText();
        searchView.W = text;
        boolean zIsEmpty = TextUtils.isEmpty(text);
        searchView.v(!zIsEmpty);
        int i4 = 8;
        if (searchView.V && !searchView.O && zIsEmpty) {
            searchView.v.setVisibility(8);
            i4 = 0;
        }
        searchView.x.setVisibility(i4);
        searchView.r();
        searchView.u();
        charSequence.toString();
    }
}
