package com.google.android.material.textfield;

import a8.b0;
import android.text.method.PasswordTransformationMethod;
import android.widget.EditText;
import com.google.android.material.R$drawable;
import com.google.android.material.R$string;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes.dex */
public final class t extends p {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final j f4884e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c f4885f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final d f4886g;

    public t(TextInputLayout textInputLayout, int i7) {
        super(textInputLayout, i7);
        this.f4884e = new j(1, this);
        this.f4885f = new c(this, 2);
        this.f4886g = new d(this, 2);
    }

    public static boolean d(t tVar) {
        EditText editText = tVar.f4857a.getEditText();
        return editText != null && (editText.getTransformationMethod() instanceof PasswordTransformationMethod);
    }

    @Override // com.google.android.material.textfield.p
    public final void a() {
        int i7 = this.d;
        if (i7 == 0) {
            i7 = R$drawable.design_password_eye;
        }
        TextInputLayout textInputLayout = this.f4857a;
        textInputLayout.setEndIconDrawable(i7);
        textInputLayout.setEndIconContentDescription(textInputLayout.getResources().getText(R$string.password_toggle_content_description));
        textInputLayout.setEndIconVisible(true);
        textInputLayout.setEndIconCheckable(true);
        textInputLayout.setEndIconOnClickListener(new b0(7, this));
        LinkedHashSet linkedHashSet = textInputLayout.f4769b0;
        c cVar = this.f4885f;
        linkedHashSet.add(cVar);
        if (textInputLayout.f4772e != null) {
            cVar.a(textInputLayout);
        }
        textInputLayout.f4775f0.add(this.f4886g);
        EditText editText = textInputLayout.getEditText();
        if (editText != null) {
            if (editText.getInputType() == 16 || editText.getInputType() == 128 || editText.getInputType() == 144 || editText.getInputType() == 224) {
                editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
            }
        }
    }
}
