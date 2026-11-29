package androidx.preference;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class ListPreferenceDialogFragment extends PreferenceDialogFragment {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1876i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public CharSequence[] f1877j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public CharSequence[] f1878p;

    @Deprecated
    public ListPreferenceDialogFragment() {
    }

    @Override // androidx.preference.PreferenceDialogFragment
    public final void c(boolean z10) {
        int i9;
        ListPreference listPreference = (ListPreference) a();
        if (!z10 || (i9 = this.f1876i) < 0) {
            return;
        }
        String string = this.f1878p[i9].toString();
        if (listPreference.f(string)) {
            listPreference.I(string);
        }
    }

    @Override // androidx.preference.PreferenceDialogFragment
    public final void d(AlertDialog.Builder builder) {
        builder.setSingleChoiceItems(this.f1877j, this.f1876i, new g(this, 0));
        builder.setPositiveButton((CharSequence) null, (DialogInterface.OnClickListener) null);
    }

    @Override // androidx.preference.PreferenceDialogFragment, android.app.DialogFragment, android.app.Fragment
    public final void onCreate(Bundle bundle) {
        CharSequence[] charSequenceArr;
        super.onCreate(bundle);
        if (bundle != null) {
            this.f1876i = bundle.getInt("ListPreferenceDialogFragment.index", 0);
            this.f1877j = bundle.getCharSequenceArray("ListPreferenceDialogFragment.entries");
            this.f1878p = bundle.getCharSequenceArray("ListPreferenceDialogFragment.entryValues");
            return;
        }
        ListPreference listPreference = (ListPreference) a();
        if (listPreference.Z == null || (charSequenceArr = listPreference.f1872a0) == null) {
            throw new IllegalStateException("ListPreference requires an entries array and an entryValues array.");
        }
        this.f1876i = listPreference.G(listPreference.f1873b0);
        this.f1877j = listPreference.Z;
        this.f1878p = charSequenceArr;
    }

    @Override // androidx.preference.PreferenceDialogFragment, android.app.DialogFragment, android.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("ListPreferenceDialogFragment.index", this.f1876i);
        bundle.putCharSequenceArray("ListPreferenceDialogFragment.entries", this.f1877j);
        bundle.putCharSequenceArray("ListPreferenceDialogFragment.entryValues", this.f1878p);
    }
}
