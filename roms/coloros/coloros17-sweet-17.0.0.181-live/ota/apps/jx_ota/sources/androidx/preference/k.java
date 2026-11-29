package androidx.preference;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public class k extends p {
    public final HashSet w0 = new HashSet();

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public boolean f1944x0;
    public CharSequence[] y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public CharSequence[] f1945z0;

    @Override // androidx.preference.p, androidx.fragment.app.q, androidx.fragment.app.u
    public void J(Bundle bundle) {
        super.J(bundle);
        bundle.putStringArrayList("MultiSelectListPreferenceDialogFragmentCompat.values", new ArrayList<>(this.w0));
        bundle.putBoolean("MultiSelectListPreferenceDialogFragmentCompat.changed", this.f1944x0);
        bundle.putCharSequenceArray("MultiSelectListPreferenceDialogFragmentCompat.entries", this.y0);
        bundle.putCharSequenceArray("MultiSelectListPreferenceDialogFragmentCompat.entryValues", this.f1945z0);
    }

    @Override // androidx.preference.p
    public void g0(boolean z10) {
        if (z10 && this.f1944x0) {
            MultiSelectListPreference multiSelectListPreference = (MultiSelectListPreference) d0();
            HashSet hashSet = this.w0;
            if (multiSelectListPreference.f(hashSet)) {
                multiSelectListPreference.G(hashSet);
            }
        }
        this.f1944x0 = false;
    }

    @Override // androidx.preference.p
    public final void h0(androidx.appcompat.app.i iVar) {
        int length = this.f1945z0.length;
        boolean[] zArr = new boolean[length];
        for (int i9 = 0; i9 < length; i9++) {
            zArr[i9] = this.w0.contains(this.f1945z0[i9].toString());
        }
        CharSequence[] charSequenceArr = this.y0;
        j jVar = new j(this, 1);
        androidx.appcompat.app.e eVar = (androidx.appcompat.app.e) iVar.f477b;
        eVar.f413q = charSequenceArr;
        eVar.f421z = jVar;
        eVar.f418v = zArr;
        eVar.f419w = true;
    }

    @Override // androidx.preference.p, androidx.fragment.app.q, androidx.fragment.app.u
    public void z(Bundle bundle) {
        CharSequence[] charSequenceArr;
        super.z(bundle);
        HashSet hashSet = this.w0;
        if (bundle != null) {
            hashSet.clear();
            hashSet.addAll(bundle.getStringArrayList("MultiSelectListPreferenceDialogFragmentCompat.values"));
            this.f1944x0 = bundle.getBoolean("MultiSelectListPreferenceDialogFragmentCompat.changed", false);
            this.y0 = bundle.getCharSequenceArray("MultiSelectListPreferenceDialogFragmentCompat.entries");
            this.f1945z0 = bundle.getCharSequenceArray("MultiSelectListPreferenceDialogFragmentCompat.entryValues");
            return;
        }
        MultiSelectListPreference multiSelectListPreference = (MultiSelectListPreference) d0();
        if (multiSelectListPreference.Z == null || (charSequenceArr = multiSelectListPreference.f1879a0) == null) {
            throw new IllegalStateException("MultiSelectListPreference requires an entries array and an entryValues array.");
        }
        hashSet.clear();
        hashSet.addAll(multiSelectListPreference.f1880b0);
        this.f1944x0 = false;
        this.y0 = multiSelectListPreference.Z;
        this.f1945z0 = charSequenceArr;
    }
}
