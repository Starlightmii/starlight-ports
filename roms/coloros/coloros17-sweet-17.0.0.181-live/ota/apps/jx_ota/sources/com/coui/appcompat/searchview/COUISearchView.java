package com.coui.appcompat.searchview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.WindowInsets;
import androidx.appcompat.widget.SearchView;
import com.support.toolbar.R$id;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
public class COUISearchView extends SearchView {
    public SearchView.SearchAutoComplete V;
    public final COUIHintAnimationLayout W;

    public COUISearchView(Context context) {
        super(context);
    }

    public COUIHintAnimationLayout getHintAnimationLayout() {
        return this.W;
    }

    public SearchView.SearchAutoComplete getSearchAutoComplete() {
        SearchView.SearchAutoComplete searchAutoComplete = this.V;
        if (searchAutoComplete != null) {
            return searchAutoComplete;
        }
        try {
            Field declaredField = SearchView.class.getDeclaredField("mSearchSrcTextView");
            declaredField.setAccessible(true);
            SearchView.SearchAutoComplete searchAutoComplete2 = (SearchView.SearchAutoComplete) declaredField.get(this);
            this.V = searchAutoComplete2;
            return searchAutoComplete2;
        } catch (Exception e3) {
            e3.printStackTrace();
            return null;
        }
    }

    public static class COUISearchAutoComplete extends SearchView.SearchAutoComplete {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f4628i;

        public COUISearchAutoComplete(Context context) {
            super(context);
            this.f4628i = false;
        }

        @Override // androidx.appcompat.widget.SearchView.SearchAutoComplete, android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public final boolean onKeyPreIme(int i9, KeyEvent keyEvent) {
            WindowInsets rootWindowInsets;
            boolean zOnKeyPreIme = super.onKeyPreIme(i9, keyEvent);
            if (this.f4628i || (rootWindowInsets = getRootView().getRootWindowInsets()) == null || rootWindowInsets.isVisible(WindowInsets.Type.ime()) || i9 != 4) {
                return zOnKeyPreIme;
            }
            return false;
        }

        public void setEnableNativeKeyPreIme(boolean z10) {
            this.f4628i = z10;
        }

        public COUISearchAutoComplete(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f4628i = false;
        }

        public COUISearchAutoComplete(Context context, AttributeSet attributeSet, int i9) {
            super(context, attributeSet, i9);
            this.f4628i = false;
        }
    }

    public COUISearchView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public COUISearchView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.W = (COUIHintAnimationLayout) findViewById(R$id.search_animation_layout);
    }
}
