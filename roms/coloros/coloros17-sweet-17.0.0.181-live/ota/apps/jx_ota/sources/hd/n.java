package hd;

import android.content.Context;
import android.content.DialogInterface;
import android.provider.Settings;
import android.widget.Toast;
import com.oplus.ota.R;

/* JADX INFO: loaded from: classes2.dex */
public final class n implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9678a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f9679b;

    public /* synthetic */ n(Context context, int i9) {
        this.f9678a = i9;
        this.f9679b = context;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i9) {
        switch (this.f9678a) {
            case 0:
                n8.l.c("OTA_NoticeAlertDialog", "Click Dialog: mNoticeAutoInstallDialog  POSITIVE Button");
                Context context = this.f9679b;
                Settings.Global.putInt(context.getContentResolver(), "auto_download_network_type", 1);
                n8.g.h2(1, context);
                Toast.makeText(context, context.getString(R.string.wlan_auto_download_toast), 0).show();
                dialogInterface.dismiss();
                break;
            case 1:
                n8.l.c("OTA_NoticeAlertDialog", "Click Dialog: mNoticeAutoInstallDialog  POSITIVE Button");
                Context context2 = this.f9679b;
                Settings.Global.putInt(context2.getContentResolver(), "can_update_at_night", 1);
                td.c.b(context2.getContentResolver(), "can_update_at_night", 1);
                Toast.makeText(context2, context2.getString(R.string.auto_intall_toast), 0).show();
                dialogInterface.dismiss();
                break;
            default:
                n8.l.c("OTA_NoticeAlertDialog", "Click Dialog: DIALOG_UPDATE_AT_NIGHT POSITIVE Button");
                Context context3 = this.f9679b;
                Settings.Global.putInt(context3.getContentResolver(), "can_update_at_night", 1);
                td.c.b(context3.getContentResolver(), "can_update_at_night", 1);
                ed.a.m(context3);
                dialogInterface.dismiss();
                break;
        }
    }
}
