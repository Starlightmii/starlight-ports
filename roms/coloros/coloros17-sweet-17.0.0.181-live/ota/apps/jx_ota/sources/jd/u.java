package jd;

import android.content.DialogInterface;
import android.provider.Settings;
import com.oplus.otaui.activity.EntryActivity;

/* JADX INFO: loaded from: classes2.dex */
public final class u implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10494a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f10495b;
    public final /* synthetic */ EntryActivity c;

    public /* synthetic */ u(EntryActivity entryActivity, String str, int i9) {
        this.f10494a = i9;
        this.c = entryActivity;
        this.f10495b = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i9) {
        switch (this.f10494a) {
            case 0:
                if (i9 == -1) {
                    dialogInterface.dismiss();
                    EntryActivity entryActivity = this.c;
                    if (Settings.Global.getInt(entryActivity.I.getContentResolver(), "auto_download_network_type", 1) == 3) {
                        qd.f.d().c(entryActivity.I);
                    }
                    entryActivity.Z0(0, this.f10495b);
                    break;
                }
                break;
            default:
                if (i9 == -1) {
                    dialogInterface.dismiss();
                    EntryActivity entryActivity2 = this.c;
                    if (Settings.Global.getInt(entryActivity2.I.getContentResolver(), "auto_download_network_type", 1) == 3) {
                        qd.f.d().c(entryActivity2.I);
                    }
                    entryActivity2.Z0(0, this.f10495b);
                    break;
                }
                break;
        }
    }
}
