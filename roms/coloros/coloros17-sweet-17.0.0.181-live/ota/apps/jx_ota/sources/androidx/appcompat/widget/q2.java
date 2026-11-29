package androidx.appcompat.widget;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;

/* JADX INFO: loaded from: classes.dex */
public final class q2 implements TextWatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SearchView f851a;

    public q2(SearchView searchView) {
        this.f851a = searchView;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i9, int i10, int i11) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i9, int i10, int i11) {
        SearchView searchView = this.f851a;
        Editable text = searchView.f642a.getText();
        searchView.M = text;
        boolean zIsEmpty = TextUtils.isEmpty(text);
        searchView.l(!zIsEmpty);
        int i12 = 8;
        if (searchView.L && !searchView.E && zIsEmpty) {
            searchView.f645f.setVisibility(8);
            i12 = 0;
        }
        searchView.f647h.setVisibility(i12);
        searchView.h();
        searchView.k();
        charSequence.toString();
    }
}
