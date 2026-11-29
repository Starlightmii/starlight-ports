package com.coui.appcompat.edittext;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class a implements View.OnFocusChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ COUICodeInputView f3304a;

    public a(COUICodeInputView cOUICodeInputView) {
        this.f3304a = cOUICodeInputView;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z10) {
        COUICodeInputView cOUICodeInputView = this.f3304a;
        COUICodeInputView.CodeItemView codeItemView = (COUICodeInputView.CodeItemView) cOUICodeInputView.f3223f.get(Math.min(cOUICodeInputView.f3221c.size(), cOUICodeInputView.f3219a - 1));
        codeItemView.setIsSelected(z10);
        codeItemView.invalidate();
    }
}
