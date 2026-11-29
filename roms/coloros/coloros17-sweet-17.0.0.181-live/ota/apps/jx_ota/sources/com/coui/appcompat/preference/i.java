package com.coui.appcompat.preference;

import android.R;
import android.app.Dialog;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.preference.DialogPreference;
import com.coui.appcompat.edittext.COUIEditText;
import com.coui.appcompat.uiutil.AnimLevel;
import com.support.dialog.R$style;

/* JADX INFO: loaded from: classes.dex */
public class i extends androidx.preference.d {
    public w1.e B0;
    public COUIEditText y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public boolean f4317z0 = false;
    public AnimLevel A0 = b3.d.f2616a;

    @Override // androidx.fragment.app.u
    public final void I() {
        this.J = true;
        COUIEditText cOUIEditText = this.y0;
        if (cOUIEditText != null) {
            cOUIEditText.setFocusable(true);
            this.y0.requestFocus();
            Dialog dialog = this.f1731j0;
            if (dialog != null) {
                dialog.getWindow().setSoftInputMode(5);
            }
        }
    }

    @Override // androidx.preference.d, androidx.preference.p, androidx.fragment.app.q, androidx.fragment.app.u
    public final void J(Bundle bundle) {
        super.J(bundle);
        COUIEditText cOUIEditText = this.y0;
        if (cOUIEditText != null) {
            bundle.putCharSequence("EditTextPreferenceDialogFragment.text", cOUIEditText.getText());
            bundle.putBoolean("ListPreferenceDialogFragment.SAVE_STATE_BLUR_BACKGROUND", this.f4317z0);
        }
    }

    @Override // androidx.fragment.app.q, androidx.fragment.app.u
    public final void K() {
        super.K();
        if (d0() == null) {
            a0(false, false);
            return;
        }
        w1.e eVar = this.B0;
        if (eVar != null) {
            eVar.G();
        }
    }

    @Override // androidx.preference.p, androidx.fragment.app.q
    public final Dialog b0() {
        FragmentActivity fragmentActivityI = i();
        w1.e eVar = new w1.e(U(), R$style.COUIAlertDialog_BottomAssignment);
        eVar.C(d0().T);
        eVar.t(d0().U);
        eVar.h(d0().W, this);
        eVar.f(d0().X, this);
        this.B0 = eVar;
        int i9 = this.t0;
        COUIEditTextPreference cOUIEditTextPreference = null;
        View viewInflate = i9 == 0 ? null : LayoutInflater.from(fragmentActivityI).inflate(i9, (ViewGroup) null);
        if (viewInflate == null) {
            Log.d("COUIEditTextPreferenceDialogFragment", "COUIEditTextPreferenceDialogFragment  contentView == null ");
            return this.B0.a();
        }
        this.y0 = (COUIEditText) viewInflate.findViewById(R.id.edit);
        f0(viewInflate);
        this.B0.i(viewInflate);
        if (d0() != null) {
            f0(viewInflate);
        }
        DialogPreference dialogPreferenceD0 = d0();
        if (dialogPreferenceD0 != null && (dialogPreferenceD0 instanceof COUIEditTextPreference)) {
            cOUIEditTextPreference = (COUIEditTextPreference) dialogPreferenceD0;
            this.f4317z0 = cOUIEditTextPreference.f4185j0;
            this.A0 = cOUIEditTextPreference.f4186k0;
        }
        w1.e eVar2 = this.B0;
        eVar2.S.d(this.f4317z0, this.A0);
        androidx.appcompat.app.j jVarA = eVar2.a();
        this.y0.addTextChangedListener(new h(jVarA, cOUIEditTextPreference != null ? cOUIEditTextPreference.f4180e0 : false));
        return jVarA;
    }
}
