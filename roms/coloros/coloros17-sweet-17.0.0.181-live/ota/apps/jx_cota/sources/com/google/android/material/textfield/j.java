package com.google.android.material.textfield;

import android.animation.AnimatorSet;
import android.text.Editable;
import android.text.TextUtils;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import com.coui.appcompat.searchview.COUIHintAnimationLayout;
import com.google.android.material.internal.TextWatcherAdapter;

/* JADX INFO: loaded from: classes.dex */
public final class j extends TextWatcherAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4838a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4839b;

    public /* synthetic */ j(int i7, Object obj) {
        this.f4838a = i7;
        this.f4839b = obj;
    }

    @Override // com.google.android.material.internal.TextWatcherAdapter, android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        switch (this.f4838a) {
            case 0:
                o oVar = (o) this.f4839b;
                EditText editText = oVar.f4857a.getEditText();
                if (!(editText instanceof AutoCompleteTextView)) {
                    throw new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
                }
                AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText;
                if (oVar.f4854o.isTouchExplorationEnabled() && o.g(autoCompleteTextView) && !oVar.f4859c.hasFocus()) {
                    autoCompleteTextView.dismissDropDown();
                }
                autoCompleteTextView.post(new a8.k(3, this, autoCompleteTextView));
                return;
            case 1:
            default:
                super.afterTextChanged(editable);
                return;
            case 2:
                COUIHintAnimationLayout cOUIHintAnimationLayout = (COUIHintAnimationLayout) this.f4839b;
                if (TextUtils.isEmpty(cOUIHintAnimationLayout.f3789n.getText().toString())) {
                    if (TextUtils.isEmpty(cOUIHintAnimationLayout.f3783g)) {
                        return;
                    }
                    AnimatorSet animatorSet = cOUIHintAnimationLayout.f3785i;
                    if (animatorSet == null || !animatorSet.isRunning()) {
                        AnimatorSet animatorSet2 = cOUIHintAnimationLayout.f3784h;
                        if (animatorSet2 == null || !animatorSet2.isRunning()) {
                            cOUIHintAnimationLayout.f3782f.setText(cOUIHintAnimationLayout.f3783g);
                            cOUIHintAnimationLayout.f3782f.setVisibility(0);
                            cOUIHintAnimationLayout.getNextHintTextView().setVisibility(8);
                            return;
                        }
                        return;
                    }
                    return;
                }
                cOUIHintAnimationLayout.removeCallbacks(cOUIHintAnimationLayout.f3780c);
                cOUIHintAnimationLayout.d.setVisibility(8);
                cOUIHintAnimationLayout.f3781e.setVisibility(8);
                AnimatorSet animatorSet3 = cOUIHintAnimationLayout.f3785i;
                if (animatorSet3 != null && animatorSet3.isRunning()) {
                    cOUIHintAnimationLayout.f3785i.cancel();
                }
                AnimatorSet animatorSet4 = cOUIHintAnimationLayout.f3784h;
                if (animatorSet4 != null && animatorSet4.isRunning()) {
                    cOUIHintAnimationLayout.f3784h.cancel();
                }
                cOUIHintAnimationLayout.d.setTranslationY(0.0f);
                cOUIHintAnimationLayout.d.setAlpha(1.0f);
                cOUIHintAnimationLayout.f3781e.setTranslationY(0.0f);
                cOUIHintAnimationLayout.f3781e.setAlpha(1.0f);
                cOUIHintAnimationLayout.f3791p = false;
                return;
        }
    }

    @Override // com.google.android.material.internal.TextWatcherAdapter, android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i7, int i10, int i11) {
        switch (this.f4838a) {
            case 1:
                t tVar = (t) this.f4839b;
                tVar.f4859c.setChecked(!t.d(tVar));
                break;
            default:
                super.beforeTextChanged(charSequence, i7, i10, i11);
                break;
        }
    }
}
