package com.coui.appcompat.preference;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Point;
import android.os.Bundle;
import android.view.View;
import com.coui.appcompat.uiutil.AnimLevel;
import com.support.dialog.R$layout;
import com.support.dialog.R$style;
import java.util.HashSet;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class r extends androidx.preference.k {
    public CharSequence A0;
    public String B0;
    public CharSequence[] C0;
    public CharSequence[] D0;
    public CharSequence[] E0;
    public String F0;
    public String G0;
    public w1.e H0;
    public k I0;
    public boolean[] J0;
    public COUIMultiSelectListPreference K0;
    public boolean L0 = true;
    public boolean M0 = false;
    public AnimLevel N0 = b3.d.f2616a;

    @Override // androidx.preference.k, androidx.preference.p, androidx.fragment.app.q, androidx.fragment.app.u
    public final void J(Bundle bundle) {
        super.J(bundle);
        bundle.putBooleanArray("COUIMultiSelectListPreferenceDialogFragment.values", this.I0.f13560f);
        CharSequence charSequence = this.A0;
        if (charSequence != null) {
            bundle.putString("COUIMultiSelectListPreferenceDialogFragment.title", String.valueOf(charSequence));
        }
        String str = this.B0;
        if (str != null) {
            bundle.putString("COUIMultiSelectListPreferenceDialogFragment.message", str);
        }
        bundle.putString("COUIMultiSelectListPreferenceDialogFragment.positiveButtonText", String.valueOf(this.F0));
        bundle.putString("COUIMultiSelectListPreferenceDialogFragment.negativeButtonTextitle", String.valueOf(this.G0));
        bundle.putCharSequenceArray("COUIMultiSelectListPreferenceDialogFragment.summarys", this.E0);
        bundle.putBoolean("ListPreferenceDialogFragment.SAVE_STATE_FOLLOWHAND", this.L0);
        bundle.putBoolean("ListPreferenceDialogFragment.SAVE_STATE_BLUR_BACKGROUND", this.M0);
        bundle.putInt("ListPreferenceDialogFragment.SAVE_STATE_BLUR_ANIM_LAVEL", this.N0.getIntValue());
    }

    @Override // androidx.fragment.app.q, androidx.fragment.app.u
    public final void K() {
        super.K();
        if (d0() == null) {
            a0(false, false);
            return;
        }
        w1.e eVar = this.H0;
        if (eVar != null) {
            eVar.G();
        }
    }

    @Override // androidx.preference.p, androidx.fragment.app.q
    public final Dialog b0() {
        Point point;
        View view;
        this.I0 = new k(k(), R$layout.coui_select_dialog_multichoice, this.C0, this.E0, this.J0, true, 1);
        Context contextK = k();
        Objects.requireNonNull(contextK);
        w1.e eVar = new w1.e(contextK, R$style.COUIAlertDialog_BottomAssignment);
        eVar.C(this.A0);
        eVar.t(this.B0);
        eVar.p(this.I0, this);
        eVar.h(this.F0, this);
        eVar.f(this.G0, this);
        eVar.S.d(this.M0, this.N0);
        this.H0 = eVar;
        if (!this.L0) {
            return eVar.a();
        }
        Point point2 = new Point();
        COUIMultiSelectListPreference cOUIMultiSelectListPreference = this.K0;
        if (cOUIMultiSelectListPreference != null) {
            view = cOUIMultiSelectListPreference.f4229i0;
            point = cOUIMultiSelectListPreference.f4228h0;
        } else {
            point = point2;
            view = null;
        }
        return view == null ? this.H0.a() : this.H0.m(view, point);
    }

    @Override // androidx.preference.k, androidx.preference.p
    public final void g0(boolean z10) {
        COUIMultiSelectListPreference cOUIMultiSelectListPreference;
        super.g0(z10);
        if (z10) {
            HashSet hashSet = new HashSet();
            boolean[] zArr = this.I0.f13560f;
            for (int i9 = 0; i9 < zArr.length; i9++) {
                CharSequence[] charSequenceArr = this.D0;
                if (i9 >= charSequenceArr.length) {
                    break;
                }
                if (zArr[i9]) {
                    hashSet.add(charSequenceArr[i9].toString());
                }
            }
            if (d0() == null || (cOUIMultiSelectListPreference = (COUIMultiSelectListPreference) d0()) == null || !cOUIMultiSelectListPreference.f(hashSet)) {
                return;
            }
            cOUIMultiSelectListPreference.G(hashSet);
        }
    }

    @Override // androidx.preference.k, androidx.preference.p, androidx.fragment.app.q, androidx.fragment.app.u
    public final void z(Bundle bundle) {
        CharSequence[] charSequenceArr;
        super.z(bundle);
        if (bundle != null && d0() == null) {
            this.A0 = bundle.getString("COUIMultiSelectListPreferenceDialogFragment.title");
            this.B0 = bundle.getString("COUIMultiSelectListPreferenceDialogFragment.message");
            this.C0 = bundle.getCharSequenceArray("MultiSelectListPreferenceDialogFragmentCompat.entries");
            this.D0 = bundle.getCharSequenceArray("MultiSelectListPreferenceDialogFragmentCompat.entryValues");
            this.E0 = bundle.getCharSequenceArray("COUIMultiSelectListPreferenceDialogFragment.summarys");
            this.F0 = bundle.getString("COUIMultiSelectListPreferenceDialogFragment.positiveButtonText");
            this.G0 = bundle.getString("COUIMultiSelectListPreferenceDialogFragment.negativeButtonTextitle");
            this.J0 = bundle.getBooleanArray("COUIMultiSelectListPreferenceDialogFragment.values");
            this.L0 = bundle.getBoolean("ListPreferenceDialogFragment.SAVE_STATE_FOLLOWHAND");
            this.M0 = bundle.getBoolean("ListPreferenceDialogFragment.SAVE_STATE_BLUR_BACKGROUND");
            this.N0 = AnimLevel.valueOf(bundle.getInt("ListPreferenceDialogFragment.SAVE_STATE_BLUR_ANIM_LAVEL", b3.d.f2616a.getIntValue()));
            e2.a.c("COUIMultiDialogFragment", "OnCreate, mPreference == null");
            return;
        }
        COUIMultiSelectListPreference cOUIMultiSelectListPreference = (COUIMultiSelectListPreference) d0();
        this.K0 = cOUIMultiSelectListPreference;
        CharSequence[] charSequenceArr2 = cOUIMultiSelectListPreference.Z;
        if (charSequenceArr2 == null || (charSequenceArr = cOUIMultiSelectListPreference.f1879a0) == null) {
            throw new IllegalStateException("MultiSelectListPreference requires an entries array and an entryValues array.");
        }
        this.A0 = cOUIMultiSelectListPreference.T;
        this.B0 = cOUIMultiSelectListPreference.U;
        this.C0 = charSequenceArr2;
        this.D0 = charSequenceArr;
        this.E0 = null;
        this.F0 = cOUIMultiSelectListPreference.W;
        this.G0 = cOUIMultiSelectListPreference.X;
        HashSet hashSet = cOUIMultiSelectListPreference.f1880b0;
        boolean[] zArr = new boolean[charSequenceArr2.length];
        int i9 = 0;
        while (true) {
            CharSequence[] charSequenceArr3 = this.C0;
            if (i9 >= charSequenceArr3.length) {
                this.J0 = zArr;
                COUIMultiSelectListPreference cOUIMultiSelectListPreference2 = this.K0;
                this.L0 = cOUIMultiSelectListPreference2.f4232l0;
                this.M0 = cOUIMultiSelectListPreference2.m0;
                this.N0 = cOUIMultiSelectListPreference2.f4233n0;
                return;
            }
            zArr[i9] = hashSet.contains(charSequenceArr3[i9].toString());
            i9++;
        }
    }
}
