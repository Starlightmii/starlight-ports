package com.coui.appcompat.preference;

import android.app.Dialog;
import android.graphics.Point;
import android.os.Bundle;
import android.view.View;
import com.coui.appcompat.uiutil.AnimLevel;
import com.support.dialog.R$layout;
import com.support.dialog.R$style;
import com.support.preference.R$string;

/* JADX INFO: loaded from: classes.dex */
public class l extends androidx.preference.h {
    public String A0;
    public CharSequence[] B0;
    public CharSequence[] C0;
    public CharSequence[] D0;
    public w1.e E0;
    public COUIListPreference G0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public CharSequence f4319z0;
    public int F0 = -1;
    public boolean H0 = true;
    public boolean I0 = false;
    public AnimLevel J0 = b3.d.f2616a;

    @Override // androidx.preference.h, androidx.preference.p, androidx.fragment.app.q, androidx.fragment.app.u
    public final void J(Bundle bundle) {
        super.J(bundle);
        bundle.putInt("COUIListPreferenceDialogFragment.index", this.F0);
        CharSequence charSequence = this.f4319z0;
        if (charSequence != null) {
            bundle.putString("COUIListPreferenceDialogFragment.title", String.valueOf(charSequence));
        }
        String str = this.A0;
        if (str != null) {
            bundle.putString("COUIListPreferenceDialogFragment.message", str);
        }
        bundle.putCharSequenceArray("COUListPreferenceDialogFragment.summarys", this.D0);
        bundle.putBoolean("ListPreferenceDialogFragment.SAVE_STATE_FOLLOWHAND", this.H0);
        bundle.putBoolean("ListPreferenceDialogFragment.SAVE_STATE_BLUR_BACKGROUND", this.I0);
        bundle.putInt("ListPreferenceDialogFragment.SAVE_STATE_BLUR_ANIM_LAVEL", this.J0.getIntValue());
    }

    @Override // androidx.fragment.app.q, androidx.fragment.app.u
    public final void K() {
        super.K();
        if (d0() == null) {
            a0(false, false);
            return;
        }
        w1.e eVar = this.E0;
        if (eVar != null) {
            eVar.G();
        }
    }

    @Override // androidx.preference.p, androidx.fragment.app.q
    public final Dialog b0() {
        boolean[] zArr;
        int i9;
        CharSequence[] charSequenceArr = this.B0;
        View view = null;
        if (charSequenceArr == null || (i9 = this.F0) < 0 || i9 >= charSequenceArr.length) {
            zArr = null;
        } else {
            boolean[] zArr2 = new boolean[charSequenceArr.length];
            zArr2[i9] = true;
            zArr = zArr2;
        }
        k kVar = new k(k(), R$layout.coui_select_dialog_singlechoice, this.B0, this.D0, zArr, false, 0);
        w1.e eVar = new w1.e(U(), R$style.COUIAlertDialog_BottomAssignment);
        eVar.C(this.f4319z0);
        eVar.t(this.A0);
        eVar.v(R$string.dialog_cancel, null);
        eVar.S.d(this.I0, this.J0);
        eVar.p(kVar, new androidx.preference.g(this, 3));
        this.E0 = eVar;
        if (!this.H0) {
            return eVar.a();
        }
        Point point = new Point();
        COUIListPreference cOUIListPreference = this.G0;
        if (cOUIListPreference != null) {
            view = cOUIListPreference.f4198k0;
            point = cOUIListPreference.f4197j0;
        }
        return view == null ? this.E0.a() : this.E0.m(view, point);
    }

    @Override // androidx.preference.h, androidx.preference.p
    public final void g0(boolean z10) {
        int i9;
        if (!z10 || this.B0 == null || (i9 = this.F0) < 0) {
            return;
        }
        CharSequence[] charSequenceArr = this.C0;
        if (i9 < charSequenceArr.length) {
            String string = charSequenceArr[i9].toString();
            if (d0() != null) {
                COUIListPreference cOUIListPreference = (COUIListPreference) d0();
                if (cOUIListPreference.f(string)) {
                    cOUIListPreference.I(string);
                }
            }
        }
    }

    @Override // androidx.preference.h, androidx.preference.p, androidx.fragment.app.q, androidx.fragment.app.u
    public final void z(Bundle bundle) {
        super.z(bundle);
        if (bundle != null && d0() == null) {
            this.F0 = bundle.getInt("COUIListPreferenceDialogFragment.index", -1);
            this.f4319z0 = bundle.getString("COUIListPreferenceDialogFragment.title");
            this.A0 = bundle.getString("COUIListPreferenceDialogFragment.message");
            this.B0 = bundle.getCharSequenceArray("ListPreferenceDialogFragment.entries");
            this.C0 = bundle.getCharSequenceArray("ListPreferenceDialogFragment.entryValues");
            this.D0 = bundle.getCharSequenceArray("COUListPreferenceDialogFragment.summarys");
            this.H0 = bundle.getBoolean("ListPreferenceDialogFragment.SAVE_STATE_FOLLOWHAND");
            this.I0 = bundle.getBoolean("ListPreferenceDialogFragment.SAVE_STATE_BLUR_BACKGROUND");
            this.J0 = AnimLevel.valueOf(bundle.getInt("ListPreferenceDialogFragment.SAVE_STATE_BLUR_ANIM_LAVEL", b3.d.f2616a.getIntValue()));
            e2.a.c("COUIListDialogFragment", "OnCreate, mPreference == null");
            return;
        }
        COUIListPreference cOUIListPreference = (COUIListPreference) d0();
        this.G0 = cOUIListPreference;
        if (cOUIListPreference.Z == null || cOUIListPreference.f1872a0 == null) {
            throw new IllegalStateException("ListPreference requires an entries array and an entryValues array.");
        }
        this.f4319z0 = cOUIListPreference.T;
        this.A0 = cOUIListPreference.U;
        this.D0 = null;
        this.F0 = cOUIListPreference.G(cOUIListPreference.f1873b0);
        COUIListPreference cOUIListPreference2 = this.G0;
        this.B0 = cOUIListPreference2.Z;
        this.C0 = cOUIListPreference2.f1872a0;
        this.H0 = cOUIListPreference2.f4200n0;
        this.I0 = cOUIListPreference2.f4201o0;
        this.J0 = cOUIListPreference2.f4202p0;
    }
}
