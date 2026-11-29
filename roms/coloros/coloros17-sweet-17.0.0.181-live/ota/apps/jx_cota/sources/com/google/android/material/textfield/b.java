package com.google.android.material.textfield;

import android.view.View;
import com.coui.appcompat.edittext.COUIInputView;

/* JADX INFO: loaded from: classes.dex */
public final class b implements View.OnFocusChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4821a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4822b;

    public /* synthetic */ b(int i7, Object obj) {
        this.f4821a = i7;
        this.f4822b = obj;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z10) {
        switch (this.f4821a) {
            case 0:
                g gVar = (g) this.f4822b;
                gVar.e(g.d(gVar));
                break;
            case 1:
                o oVar = (o) this.f4822b;
                oVar.f4857a.setEndIconActivated(z10);
                if (!z10) {
                    oVar.h(false);
                    oVar.j = false;
                }
                break;
            default:
                COUIInputView cOUIInputView = (COUIInputView) this.f4822b;
                COUIInputView.f(cOUIInputView, z10);
                cOUIInputView.t(true);
                break;
        }
    }
}
