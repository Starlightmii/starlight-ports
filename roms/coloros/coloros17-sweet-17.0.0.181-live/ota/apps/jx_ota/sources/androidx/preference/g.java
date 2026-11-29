package androidx.preference;

import android.content.ContextWrapper;
import android.content.DialogInterface;
import com.oplus.otaui.activity.EntryActivity;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class g implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1937a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1938b;

    public /* synthetic */ g(Object obj, int i9) {
        this.f1937a = i9;
        this.f1938b = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i9) {
        Object obj = this.f1938b;
        switch (this.f1937a) {
            case 0:
                ListPreferenceDialogFragment listPreferenceDialogFragment = (ListPreferenceDialogFragment) obj;
                listPreferenceDialogFragment.f1876i = i9;
                listPreferenceDialogFragment.f1908h = -1;
                dialogInterface.dismiss();
                break;
            case 1:
                h hVar = (h) obj;
                hVar.w0 = i9;
                hVar.v0 = -1;
                dialogInterface.dismiss();
                break;
            case 2:
                ((be.a) ((hd.q) obj).f9689h).a(i9);
                break;
            case 3:
                com.coui.appcompat.preference.l lVar = (com.coui.appcompat.preference.l) obj;
                lVar.F0 = i9;
                lVar.v0 = -1;
                dialogInterface.dismiss();
                break;
            case 4:
                ed.a.I((ContextWrapper) obj, "40", "compatibility_button");
                break;
            default:
                dialogInterface.cancel();
                jd.t tVar = (jd.t) obj;
                EntryActivity entryActivity = tVar.f10493b;
                AtomicBoolean atomicBoolean = EntryActivity.r0;
                entryActivity.G0();
                tVar.f10493b.J0();
                break;
        }
    }
}
