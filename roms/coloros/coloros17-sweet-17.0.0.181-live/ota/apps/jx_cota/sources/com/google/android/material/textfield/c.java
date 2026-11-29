package com.google.android.material.textfield;

import android.graphics.drawable.Drawable;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import com.google.android.material.internal.CheckableImageButton;
import i0.o0;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4823a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p f4824b;

    public /* synthetic */ c(p pVar, int i7) {
        this.f4823a = i7;
        this.f4824b = pVar;
    }

    public final void a(TextInputLayout textInputLayout) {
        p pVar = this.f4824b;
        switch (this.f4823a) {
            case 0:
                EditText editText = textInputLayout.getEditText();
                g gVar = (g) pVar;
                textInputLayout.setEndIconVisible(g.d(gVar));
                b bVar = gVar.f4832f;
                editText.setOnFocusChangeListener(bVar);
                gVar.f4859c.setOnFocusChangeListener(bVar);
                a aVar = gVar.f4831e;
                editText.removeTextChangedListener(aVar);
                editText.addTextChangedListener(aVar);
                return;
            case 1:
                EditText editText2 = textInputLayout.getEditText();
                if (!(editText2 instanceof AutoCompleteTextView)) {
                    throw new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
                }
                AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText2;
                o oVar = (o) pVar;
                int boxBackgroundMode = oVar.f4857a.getBoxBackgroundMode();
                if (boxBackgroundMode == 2) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(oVar.f4853n);
                } else if (boxBackgroundMode == 1) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(oVar.f4852m);
                }
                oVar.e(autoCompleteTextView);
                autoCompleteTextView.setOnTouchListener(new m(oVar, autoCompleteTextView));
                autoCompleteTextView.setOnFocusChangeListener(oVar.f4846f);
                autoCompleteTextView.setOnDismissListener(new n(oVar));
                autoCompleteTextView.setThreshold(0);
                j jVar = oVar.f4845e;
                autoCompleteTextView.removeTextChangedListener(jVar);
                autoCompleteTextView.addTextChangedListener(jVar);
                textInputLayout.setEndIconCheckable(true);
                textInputLayout.setErrorIconDrawable((Drawable) null);
                if (autoCompleteTextView.getKeyListener() == null && oVar.f4854o.isTouchExplorationEnabled()) {
                    CheckableImageButton checkableImageButton = oVar.f4859c;
                    WeakHashMap weakHashMap = o0.f6329a;
                    checkableImageButton.setImportantForAccessibility(2);
                }
                textInputLayout.setTextInputAccessibilityDelegate(oVar.f4847g);
                textInputLayout.setEndIconVisible(true);
                return;
            default:
                EditText editText3 = textInputLayout.getEditText();
                t tVar = (t) pVar;
                tVar.f4859c.setChecked(true ^ t.d(tVar));
                j jVar2 = tVar.f4884e;
                editText3.removeTextChangedListener(jVar2);
                editText3.addTextChangedListener(jVar2);
                return;
        }
    }
}
