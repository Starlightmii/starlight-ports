package nd;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.provider.Settings;
import com.oplus.otaui.activity.EntryActivity;
import com.oplus.otaui.enterprise.ui.EnterpriseDownloadActivity;
import n8.g;
import n8.l;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11909a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f11910b;
    public final Context c;

    public /* synthetic */ a(Context context, int i9, int i10) {
        this.f11909a = i10;
        this.f11910b = i9;
        this.c = context;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i9) {
        switch (this.f11909a) {
            case 0:
                if (this.f11910b == 1) {
                    if (i9 == -1) {
                        l.c("EnterpriseOTADialogHelper", "Click Dialog: FAILURE_NO_ENOUGH_SPACE Positive Button");
                        Intent intent = new Intent("oplus.intent.action.CLEAR_MAIN_ACTIVITY");
                        intent.putExtra("enter_from", "StorageMonitor");
                        intent.putExtra("DEEP_CLEAN", 2);
                        intent.addFlags(335544320);
                        ((EnterpriseDownloadActivity) this.c).startActivity(intent);
                    } else {
                        l.c("EnterpriseOTADialogHelper", "Click Dialog: FAILURE_NO_ENOUGH_SPACE Negative Button");
                    }
                    dialogInterface.dismiss();
                    break;
                }
                break;
            case 1:
                dc.a.v(i9, "onSingleClick whick = ", "OTADialogHelper");
                EntryActivity entryActivity = (EntryActivity) this.c;
                if (i9 == 0) {
                    l.c("OTADialogHelper", "we change other to wlan_data keys!");
                    Settings.Global.putInt(entryActivity.getContentResolver(), "auto_download_network_type", i9);
                    g.h2(i9, entryActivity);
                    g.d2(i9, entryActivity);
                    ed.a.I(entryActivity, "21", "auto_download_switch");
                } else if (i9 == 1) {
                    Settings.Global.putInt(entryActivity.getContentResolver(), "auto_download_network_type", i9);
                    g.h2(i9, entryActivity);
                    g.d2(i9, entryActivity);
                    ed.a.I(entryActivity, "22", "auto_download_switch");
                } else if (i9 == 2) {
                    l.c("OTADialogHelper", "we change other to data keys!");
                    Settings.Global.putInt(entryActivity.getContentResolver(), "auto_download_network_type", i9);
                    g.h2(i9, entryActivity);
                    g.d2(i9, entryActivity);
                    ed.a.I(entryActivity, "23", "auto_download_switch");
                } else if (i9 == 3) {
                    l.c("OTADialogHelper", "already choose this type: " + i9 + "do nothing!");
                }
                ed.a.l(this.f11910b, entryActivity);
                dialogInterface.dismiss();
                break;
            default:
                int i10 = this.f11910b;
                Context context = this.c;
                switch (i10) {
                    case 123472:
                    case 123473:
                    case 123474:
                    case 123487:
                        Intent intent2 = new Intent(context, (Class<?>) EntryActivity.class);
                        intent2.setFlags(268435456);
                        intent2.putExtra("button_click", "query_again_immediately");
                        context.startActivity(intent2);
                        dialogInterface.dismiss();
                        break;
                    case 123476:
                    case 20201217:
                    case 202008122:
                        if (i9 == -1) {
                            l.c("OTADialogHelper", "Click Dialog: FAILURE_NO_ENOUGH_SPACE Positive Button");
                            ed.a.I(context, "31", "storage_clear");
                            Intent intent3 = new Intent("oplus.intent.action.CLEAR_MAIN_ACTIVITY");
                            intent3.putExtra("enter_from", "StorageMonitor");
                            intent3.putExtra("DEEP_CLEAN", 2);
                            intent3.addFlags(335544320);
                            if (intent3.resolveActivity(context.getPackageManager()) != null) {
                                context.startActivity(intent3);
                            }
                        } else {
                            l.c("OTADialogHelper", "Click Dialog: FAILURE_NO_ENOUGH_SPACE Negative Button");
                        }
                        dialogInterface.dismiss();
                        break;
                    case 123478:
                        if (i9 == -1) {
                            l.c("OTADialogHelper", "Click Dialog: DIALOG_ROOT_INFORMATION Positive Button");
                            Intent intent4 = new Intent(context, (Class<?>) EntryActivity.class);
                            intent4.setFlags(268435456);
                            intent4.putExtra("button_click", "query_again_immediately");
                            context.startActivity(intent4);
                        } else {
                            l.c("OTADialogHelper", "Click Dialog: DIALOG_ROOT_INFORMATION Negative Button");
                        }
                        dialogInterface.dismiss();
                        break;
                    default:
                        l.c("OTADialogHelper", "the dialog id is not exist!");
                        break;
                }
                break;
        }
    }

    public a(EntryActivity entryActivity, int i9) {
        this.f11909a = 1;
        this.c = entryActivity;
        this.f11910b = i9;
    }
}
