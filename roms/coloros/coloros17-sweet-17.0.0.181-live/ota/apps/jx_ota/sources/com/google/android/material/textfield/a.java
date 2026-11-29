package com.google.android.material.textfield;

import a2.c0;
import android.graphics.drawable.Drawable;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import androidx.core.view.e0;
import androidx.core.view.t0;
import com.google.android.material.internal.CheckableImageButton;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5810a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n f5811b;

    public /* synthetic */ a(n nVar, int i9) {
        this.f5810a = i9;
        this.f5811b = nVar;
    }

    public final void a(TextInputLayout textInputLayout) {
        n nVar = this.f5811b;
        switch (this.f5810a) {
            case 0:
                EditText editText = textInputLayout.getEditText();
                e eVar = (e) nVar;
                textInputLayout.setEndIconVisible(e.d(eVar));
                c0 c0Var = eVar.f5819f;
                editText.setOnFocusChangeListener(c0Var);
                eVar.c.setOnFocusChangeListener(c0Var);
                a2.h hVar = eVar.f5818e;
                editText.removeTextChangedListener(hVar);
                editText.addTextChangedListener(hVar);
                return;
            case 1:
                EditText editText2 = textInputLayout.getEditText();
                if (!(editText2 instanceof AutoCompleteTextView)) {
                    throw new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
                }
                AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText2;
                m mVar = (m) nVar;
                int boxBackgroundMode = mVar.f5845a.getBoxBackgroundMode();
                if (boxBackgroundMode == 2) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(mVar.f5841n);
                } else if (boxBackgroundMode == 1) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(mVar.f5840m);
                }
                mVar.e(autoCompleteTextView);
                autoCompleteTextView.setOnTouchListener(new k(mVar, autoCompleteTextView));
                autoCompleteTextView.setOnFocusChangeListener(mVar.f5833f);
                autoCompleteTextView.setOnDismissListener(new l(mVar));
                autoCompleteTextView.setThreshold(0);
                h hVar2 = mVar.f5832e;
                autoCompleteTextView.removeTextChangedListener(hVar2);
                autoCompleteTextView.addTextChangedListener(hVar2);
                textInputLayout.setEndIconCheckable(true);
                textInputLayout.setErrorIconDrawable((Drawable) null);
                if (autoCompleteTextView.getKeyListener() == null && mVar.f5842o.isTouchExplorationEnabled()) {
                    CheckableImageButton checkableImageButton = mVar.c;
                    WeakHashMap weakHashMap = t0.f1408a;
                    e0.s(checkableImageButton, 2);
                }
                textInputLayout.setTextInputAccessibilityDelegate(mVar.f5834g);
                textInputLayout.setEndIconVisible(true);
                return;
            default:
                EditText editText3 = textInputLayout.getEditText();
                q qVar = (q) nVar;
                qVar.c.setChecked(true ^ q.d(qVar));
                h hVar3 = qVar.f5869e;
                editText3.removeTextChangedListener(hVar3);
                editText3.addTextChangedListener(hVar3);
                return;
        }
    }
}
