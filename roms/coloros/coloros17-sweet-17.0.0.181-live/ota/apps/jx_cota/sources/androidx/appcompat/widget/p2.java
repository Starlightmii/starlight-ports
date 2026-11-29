package androidx.appcompat.widget;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;

/* JADX INFO: loaded from: classes.dex */
public final class p2 implements TextWatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SearchView f821a;

    public p2(SearchView searchView) {
        this.f821a = searchView;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i7, int i10, int i11) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i7, int i10, int i11) {
        SearchView searchView = this.f821a;
        Editable text = searchView.f582a.getText();
        searchView.G = text;
        boolean zIsEmpty = TextUtils.isEmpty(text);
        searchView.l(!zIsEmpty);
        int i12 = 8;
        if (searchView.F && !searchView.f604y && zIsEmpty) {
            searchView.f586f.setVisibility(8);
            i12 = 0;
        }
        searchView.f588h.setVisibility(i12);
        searchView.h();
        searchView.k();
        charSequence.toString();
    }
}
