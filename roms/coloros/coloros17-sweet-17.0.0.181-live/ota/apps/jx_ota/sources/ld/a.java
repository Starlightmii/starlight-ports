package ld;

import android.content.DialogInterface;
import android.content.Intent;
import com.oplus.otaui.enterprise.ui.EnterpriseDownloadActivity;
import java.util.ArrayList;
import n8.l;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11452a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ EnterpriseDownloadActivity f11453b;

    public /* synthetic */ a(int i9, EnterpriseDownloadActivity enterpriseDownloadActivity) {
        this.f11452a = i9;
        this.f11453b = enterpriseDownloadActivity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i9) {
        EnterpriseDownloadActivity enterpriseDownloadActivity = this.f11453b;
        switch (this.f11452a) {
            case 0:
                Intent intent = new Intent("oplus.intent.action.CLEAR_MAIN_ACTIVITY");
                intent.putExtra("enter_from", "StorageMonitor");
                intent.putExtra("DEEP_CLEAN", 2);
                intent.addFlags(335544320);
                enterpriseDownloadActivity.G.startActivity(intent);
                break;
            case 1:
                l.g("EnterpriseDownloadActivity", "User do not agree use cellular to download");
                ArrayList arrayList = EnterpriseDownloadActivity.T;
                enterpriseDownloadActivity.t0(5);
                dialogInterface.dismiss();
                break;
            case 2:
                ArrayList arrayList2 = EnterpriseDownloadActivity.T;
                enterpriseDownloadActivity.v0(0);
                break;
            case 3:
                Intent intent2 = new Intent(enterpriseDownloadActivity.G, (Class<?>) EnterpriseDownloadActivity.class);
                intent2.setFlags(268435456);
                intent2.putExtra("query_again_immediately", true);
                enterpriseDownloadActivity.G.startActivity(intent2);
                dialogInterface.dismiss();
                break;
            case 4:
                Intent intent3 = new Intent(enterpriseDownloadActivity.G, (Class<?>) EnterpriseDownloadActivity.class);
                intent3.setFlags(268435456);
                intent3.putExtra("query_again_immediately", true);
                enterpriseDownloadActivity.G.startActivity(intent3);
                dialogInterface.dismiss();
                break;
            default:
                Intent intent4 = new Intent(enterpriseDownloadActivity.G, (Class<?>) EnterpriseDownloadActivity.class);
                intent4.setFlags(268435456);
                intent4.putExtra("query_again_immediately", true);
                enterpriseDownloadActivity.G.startActivity(intent4);
                dialogInterface.dismiss();
                break;
        }
    }
}
