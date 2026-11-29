package com.google.android.material.textfield;

import android.animation.AnimatorSet;
import android.text.Editable;
import android.text.TextUtils;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import com.coui.appcompat.searchview.COUIHintAnimationLayout;
import com.google.android.material.internal.TextWatcherAdapter;

/* JADX INFO: loaded from: classes.dex */
public final class h extends TextWatcherAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5825a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5826b;

    public /* synthetic */ h(Object obj, int i9) {
        this.f5825a = i9;
        this.f5826b = obj;
    }

    @Override // com.google.android.material.internal.TextWatcherAdapter, android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        switch (this.f5825a) {
            case 0:
                m mVar = (m) this.f5826b;
                EditText editText = mVar.f5845a.getEditText();
                if (!(editText instanceof AutoCompleteTextView)) {
                    throw new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
                }
                AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText;
                if (mVar.f5842o.isTouchExplorationEnabled() && m.g(autoCompleteTextView) && !mVar.c.hasFocus()) {
                    autoCompleteTextView.dismissDropDown();
                }
                autoCompleteTextView.post(new a5.e(6, this, autoCompleteTextView));
                return;
            case 1:
            default:
                super.afterTextChanged(editable);
                return;
            case 2:
                COUIHintAnimationLayout cOUIHintAnimationLayout = (COUIHintAnimationLayout) this.f5826b;
                if (TextUtils.isEmpty(cOUIHintAnimationLayout.f4586t.getText().toString())) {
                    if (TextUtils.isEmpty(cOUIHintAnimationLayout.f4579g)) {
                        return;
                    }
                    AnimatorSet animatorSet = cOUIHintAnimationLayout.f4581i;
                    if (animatorSet == null || !animatorSet.isRunning()) {
                        AnimatorSet animatorSet2 = cOUIHintAnimationLayout.f4580h;
                        if (animatorSet2 == null || !animatorSet2.isRunning()) {
                            cOUIHintAnimationLayout.f4578f.setText(cOUIHintAnimationLayout.f4579g);
                            cOUIHintAnimationLayout.f4578f.setVisibility(0);
                            cOUIHintAnimationLayout.getNextHintTextView().setVisibility(8);
                            return;
                        }
                        return;
                    }
                    return;
                }
                cOUIHintAnimationLayout.removeCallbacks(cOUIHintAnimationLayout.c);
                cOUIHintAnimationLayout.d.setVisibility(8);
                cOUIHintAnimationLayout.f4577e.setVisibility(8);
                AnimatorSet animatorSet3 = cOUIHintAnimationLayout.f4581i;
                if (animatorSet3 != null && animatorSet3.isRunning()) {
                    cOUIHintAnimationLayout.f4581i.cancel();
                }
                AnimatorSet animatorSet4 = cOUIHintAnimationLayout.f4580h;
                if (animatorSet4 != null && animatorSet4.isRunning()) {
                    cOUIHintAnimationLayout.f4580h.cancel();
                }
                cOUIHintAnimationLayout.d.setTranslationY(0.0f);
                cOUIHintAnimationLayout.d.setAlpha(1.0f);
                cOUIHintAnimationLayout.f4577e.setTranslationY(0.0f);
                cOUIHintAnimationLayout.f4577e.setAlpha(1.0f);
                cOUIHintAnimationLayout.f4588v = false;
                return;
        }
    }

    @Override // com.google.android.material.internal.TextWatcherAdapter, android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i9, int i10, int i11) {
        switch (this.f5825a) {
            case 1:
                q qVar = (q) this.f5826b;
                qVar.c.setChecked(!q.d(qVar));
                break;
            default:
                super.beforeTextChanged(charSequence, i9, i10, i11);
                break;
        }
    }
}
