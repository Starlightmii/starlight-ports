package com.google.android.material.textfield;

import a2.a0;
import android.text.method.PasswordTransformationMethod;
import android.widget.EditText;
import com.google.android.material.R$drawable;
import com.google.android.material.R$string;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes.dex */
public final class q extends n {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h f5869e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a f5870f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b f5871g;

    public q(TextInputLayout textInputLayout, int i9) {
        super(textInputLayout, i9);
        this.f5869e = new h(this, 1);
        this.f5870f = new a(this, 2);
        this.f5871g = new b(this, 2);
    }

    public static boolean d(q qVar) {
        EditText editText = qVar.f5845a.getEditText();
        return editText != null && (editText.getTransformationMethod() instanceof PasswordTransformationMethod);
    }

    @Override // com.google.android.material.textfield.n
    public final void a() {
        int i9 = this.d;
        if (i9 == 0) {
            i9 = R$drawable.design_password_eye;
        }
        TextInputLayout textInputLayout = this.f5845a;
        textInputLayout.setEndIconDrawable(i9);
        textInputLayout.setEndIconContentDescription(textInputLayout.getResources().getText(R$string.password_toggle_content_description));
        textInputLayout.setEndIconVisible(true);
        textInputLayout.setEndIconCheckable(true);
        textInputLayout.setEndIconOnClickListener(new a0(this, 9));
        LinkedHashSet linkedHashSet = textInputLayout.f5784h0;
        a aVar = this.f5870f;
        linkedHashSet.add(aVar);
        if (textInputLayout.f5777e != null) {
            aVar.a(textInputLayout);
        }
        textInputLayout.f5790l0.add(this.f5871g);
        EditText editText = textInputLayout.getEditText();
        if (editText != null) {
            if (editText.getInputType() == 16 || editText.getInputType() == 128 || editText.getInputType() == 144 || editText.getInputType() == 224) {
                editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
            }
        }
    }
}
