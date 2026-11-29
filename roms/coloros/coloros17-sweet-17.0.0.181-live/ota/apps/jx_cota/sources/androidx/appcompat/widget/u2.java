package androidx.appcompat.widget;

import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class u2 implements View.OnKeyListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SearchView f869a;

    public u2(SearchView searchView) {
        this.f869a = searchView;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i7, KeyEvent keyEvent) {
        SearchView searchView = this.f869a;
        if (searchView.J != null) {
            SearchView.SearchAutoComplete searchAutoComplete = searchView.f582a;
            if (!searchAutoComplete.isPopupShowing() || searchAutoComplete.getListSelection() == -1) {
                if (TextUtils.getTrimmedLength(searchAutoComplete.getText()) != 0 && keyEvent.hasNoModifiers() && keyEvent.getAction() == 1 && i7 == 66) {
                    view.cancelLongPress();
                    searchView.getContext().startActivity(searchView.a("android.intent.action.SEARCH", null, null, searchAutoComplete.getText().toString()));
                    return true;
                }
            } else if (searchView.J != null && searchView.f605z != null && keyEvent.getAction() == 0 && keyEvent.hasNoModifiers()) {
                if (i7 == 66 || i7 == 84 || i7 == 61) {
                    searchView.d(searchAutoComplete.getListSelection());
                    return true;
                }
                if (i7 == 21 || i7 == 22) {
                    searchAutoComplete.setSelection(i7 == 21 ? 0 : searchAutoComplete.length());
                    searchAutoComplete.setListSelection(0);
                    searchAutoComplete.clearListSelection();
                    w2.b(searchAutoComplete, 1);
                    if (searchAutoComplete.enoughToFilter()) {
                        searchAutoComplete.showDropDown();
                    }
                    return true;
                }
                if (i7 == 19) {
                    searchAutoComplete.getListSelection();
                    return false;
                }
            }
        }
        return false;
    }
}
