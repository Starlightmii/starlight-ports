package androidx.preference;

import android.R;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;

/* JADX INFO: loaded from: classes.dex */
public class d extends p {
    public EditText w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public CharSequence f1934x0;

    @Override // androidx.preference.p, androidx.fragment.app.q, androidx.fragment.app.u
    public void J(Bundle bundle) {
        super.J(bundle);
        bundle.putCharSequence("EditTextPreferenceDialogFragment.text", this.f1934x0);
    }

    @Override // androidx.preference.p
    public final boolean e0() {
        return true;
    }

    @Override // androidx.preference.p
    public final void f0(View view) {
        super.f0(view);
        EditText editText = (EditText) view.findViewById(R.id.edit);
        this.w0 = editText;
        if (editText == null) {
            throw new IllegalStateException("Dialog view must contain an EditText with id @android:id/edit");
        }
        editText.requestFocus();
        this.w0.setText(this.f1934x0);
        EditText editText2 = this.w0;
        editText2.setSelection(editText2.getText().length());
        ((EditTextPreference) d0()).getClass();
    }

    @Override // androidx.preference.p
    public final void g0(boolean z10) {
        if (z10) {
            String string = this.w0.getText().toString();
            EditTextPreference editTextPreference = (EditTextPreference) d0();
            if (editTextPreference.f(string)) {
                editTextPreference.G(string);
            }
        }
    }

    @Override // androidx.preference.p, androidx.fragment.app.q, androidx.fragment.app.u
    public final void z(Bundle bundle) {
        super.z(bundle);
        if (bundle == null) {
            this.f1934x0 = ((EditTextPreference) d0()).Z;
        } else {
            this.f1934x0 = bundle.getCharSequence("EditTextPreferenceDialogFragment.text");
        }
    }
}
