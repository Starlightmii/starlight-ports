package androidx.preference;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public class h extends p {
    public int w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public CharSequence[] f1939x0;
    public CharSequence[] y0;

    @Override // androidx.preference.p, androidx.fragment.app.q, androidx.fragment.app.u
    public void J(Bundle bundle) {
        super.J(bundle);
        bundle.putInt("ListPreferenceDialogFragment.index", this.w0);
        bundle.putCharSequenceArray("ListPreferenceDialogFragment.entries", this.f1939x0);
        bundle.putCharSequenceArray("ListPreferenceDialogFragment.entryValues", this.y0);
    }

    @Override // androidx.preference.p
    public void g0(boolean z10) {
        int i9;
        if (!z10 || (i9 = this.w0) < 0) {
            return;
        }
        String string = this.y0[i9].toString();
        ListPreference listPreference = (ListPreference) d0();
        if (listPreference.f(string)) {
            listPreference.I(string);
        }
    }

    @Override // androidx.preference.p
    public final void h0(androidx.appcompat.app.i iVar) {
        CharSequence[] charSequenceArr = this.f1939x0;
        int i9 = this.w0;
        g gVar = new g(this, 1);
        androidx.appcompat.app.e eVar = (androidx.appcompat.app.e) iVar.f477b;
        eVar.f413q = charSequenceArr;
        eVar.f415s = gVar;
        eVar.f420y = i9;
        eVar.x = true;
        iVar.h(null, null);
    }

    @Override // androidx.preference.p, androidx.fragment.app.q, androidx.fragment.app.u
    public void z(Bundle bundle) {
        CharSequence[] charSequenceArr;
        super.z(bundle);
        if (bundle != null) {
            this.w0 = bundle.getInt("ListPreferenceDialogFragment.index", 0);
            this.f1939x0 = bundle.getCharSequenceArray("ListPreferenceDialogFragment.entries");
            this.y0 = bundle.getCharSequenceArray("ListPreferenceDialogFragment.entryValues");
            return;
        }
        ListPreference listPreference = (ListPreference) d0();
        if (listPreference.Z == null || (charSequenceArr = listPreference.f1872a0) == null) {
            throw new IllegalStateException("ListPreference requires an entries array and an entryValues array.");
        }
        this.w0 = listPreference.G(listPreference.f1873b0);
        this.f1939x0 = listPreference.Z;
        this.y0 = charSequenceArr;
    }
}
