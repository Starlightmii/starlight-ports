package a2;

import android.view.View;
import com.coui.appcompat.edittext.COUIInputView;

/* JADX INFO: loaded from: classes.dex */
public final class c0 implements View.OnFocusChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f48b;

    public /* synthetic */ c0(Object obj, int i9) {
        this.f47a = i9;
        this.f48b = obj;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z10) {
        switch (this.f47a) {
            case 0:
                COUIInputView cOUIInputView = (COUIInputView) this.f48b;
                COUIInputView.e(cOUIInputView, z10);
                cOUIInputView.s(true);
                break;
            case 1:
                com.google.android.material.textfield.e eVar = (com.google.android.material.textfield.e) this.f48b;
                eVar.e(com.google.android.material.textfield.e.d(eVar));
                break;
            default:
                com.google.android.material.textfield.m mVar = (com.google.android.material.textfield.m) this.f48b;
                mVar.f5845a.setEndIconActivated(z10);
                if (!z10) {
                    mVar.h(false);
                    mVar.f5837j = false;
                }
                break;
        }
    }
}
