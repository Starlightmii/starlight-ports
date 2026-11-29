package androidx.preference;

import android.content.DialogInterface;

/* JADX INFO: loaded from: classes.dex */
public final class j implements DialogInterface.OnMultiChoiceClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1942a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1943b;

    public /* synthetic */ j(Object obj, int i9) {
        this.f1942a = i9;
        this.f1943b = obj;
    }

    @Override // android.content.DialogInterface.OnMultiChoiceClickListener
    public final void onClick(DialogInterface dialogInterface, int i9, boolean z10) {
        switch (this.f1942a) {
            case 0:
                MultiSelectListPreferenceDialogFragment multiSelectListPreferenceDialogFragment = (MultiSelectListPreferenceDialogFragment) this.f1943b;
                if (!z10) {
                    multiSelectListPreferenceDialogFragment.f1883j |= multiSelectListPreferenceDialogFragment.f1882i.remove(multiSelectListPreferenceDialogFragment.f1885r[i9].toString());
                } else {
                    multiSelectListPreferenceDialogFragment.f1883j |= multiSelectListPreferenceDialogFragment.f1882i.add(multiSelectListPreferenceDialogFragment.f1885r[i9].toString());
                }
                break;
            default:
                k kVar = (k) this.f1943b;
                if (!z10) {
                    kVar.f1944x0 |= kVar.w0.remove(kVar.f1945z0[i9].toString());
                } else {
                    kVar.f1944x0 |= kVar.w0.add(kVar.f1945z0[i9].toString());
                }
                break;
        }
    }
}
