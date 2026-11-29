package hd;

import android.content.DialogInterface;

/* JADX INFO: loaded from: classes2.dex */
public final class m implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9677a;

    private final void a(DialogInterface dialogInterface, int i9) {
    }

    private final void b(DialogInterface dialogInterface, int i9) {
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i9) {
        switch (this.f9677a) {
            case 0:
                n8.l.c("OTA_NoticeAlertDialog", "Click Dialog: mNoticeAutoInstallDialog  Negative Button");
                dialogInterface.dismiss();
                break;
            case 1:
                n8.l.c("OTA_NoticeAlertDialog", "Click Dialog: mNoticeAutoInstallDialog  Negative Button");
                dialogInterface.dismiss();
                break;
            case 2:
                n8.l.c("OTA_NoticeAlertDialog", "Click Dialog: DIALOG_UPDATE_AT_NIGHT Negative Button");
                dialogInterface.dismiss();
                break;
            case 3:
            case 4:
                break;
            case 5:
                dialogInterface.dismiss();
                break;
            case 6:
                dialogInterface.dismiss();
                break;
            case 7:
                dialogInterface.dismiss();
                break;
            case 8:
                dialogInterface.dismiss();
                break;
            case 9:
                dialogInterface.dismiss();
                break;
            case 10:
                dialogInterface.dismiss();
                break;
            case 11:
                dialogInterface.dismiss();
                break;
            default:
                dialogInterface.dismiss();
                break;
        }
    }
}
