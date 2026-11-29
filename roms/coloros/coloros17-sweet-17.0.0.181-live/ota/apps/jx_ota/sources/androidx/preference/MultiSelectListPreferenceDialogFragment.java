package androidx.preference;

import android.app.AlertDialog;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class MultiSelectListPreferenceDialogFragment extends PreferenceDialogFragment {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final HashSet f1882i = new HashSet();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f1883j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public CharSequence[] f1884p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public CharSequence[] f1885r;

    @Deprecated
    public MultiSelectListPreferenceDialogFragment() {
    }

    @Override // androidx.preference.PreferenceDialogFragment
    public final void c(boolean z10) {
        MultiSelectListPreference multiSelectListPreference = (MultiSelectListPreference) a();
        if (z10 && this.f1883j) {
            HashSet hashSet = this.f1882i;
            if (multiSelectListPreference.f(hashSet)) {
                multiSelectListPreference.G(hashSet);
            }
        }
        this.f1883j = false;
    }

    @Override // androidx.preference.PreferenceDialogFragment
    public final void d(AlertDialog.Builder builder) {
        int length = this.f1885r.length;
        boolean[] zArr = new boolean[length];
        for (int i9 = 0; i9 < length; i9++) {
            zArr[i9] = this.f1882i.contains(this.f1885r[i9].toString());
        }
        builder.setMultiChoiceItems(this.f1884p, zArr, new j(this, 0));
    }

    @Override // androidx.preference.PreferenceDialogFragment, android.app.DialogFragment, android.app.Fragment
    public final void onCreate(Bundle bundle) {
        CharSequence[] charSequenceArr;
        super.onCreate(bundle);
        HashSet hashSet = this.f1882i;
        if (bundle != null) {
            hashSet.clear();
            hashSet.addAll(bundle.getStringArrayList("MultiSelectListPreferenceDialogFragment.values"));
            this.f1883j = bundle.getBoolean("MultiSelectListPreferenceDialogFragment.changed", false);
            this.f1884p = bundle.getCharSequenceArray("MultiSelectListPreferenceDialogFragment.entries");
            this.f1885r = bundle.getCharSequenceArray("MultiSelectListPreferenceDialogFragment.entryValues");
            return;
        }
        MultiSelectListPreference multiSelectListPreference = (MultiSelectListPreference) a();
        if (multiSelectListPreference.Z == null || (charSequenceArr = multiSelectListPreference.f1879a0) == null) {
            throw new IllegalStateException("MultiSelectListPreference requires an entries array and an entryValues array.");
        }
        hashSet.clear();
        hashSet.addAll(multiSelectListPreference.f1880b0);
        this.f1883j = false;
        this.f1884p = multiSelectListPreference.Z;
        this.f1885r = charSequenceArr;
    }

    @Override // androidx.preference.PreferenceDialogFragment, android.app.DialogFragment, android.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putStringArrayList("MultiSelectListPreferenceDialogFragment.values", new ArrayList<>(this.f1882i));
        bundle.putBoolean("MultiSelectListPreferenceDialogFragment.changed", this.f1883j);
        bundle.putCharSequenceArray("MultiSelectListPreferenceDialogFragment.entries", this.f1884p);
        bundle.putCharSequenceArray("MultiSelectListPreferenceDialogFragment.entryValues", this.f1885r);
    }
}
