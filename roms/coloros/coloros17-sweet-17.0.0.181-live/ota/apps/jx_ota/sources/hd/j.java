package hd;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.DialogInterface;
import android.content.Intent;
import android.util.ArrayMap;
import android.widget.Toast;
import com.oplus.ota.R;

/* JADX INFO: loaded from: classes2.dex */
public final class j implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9672a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f9673b;
    public final /* synthetic */ Object c;

    public j(sc.c cVar, Context context) {
        this.c = cVar;
        this.f9673b = context;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i9) {
        switch (this.f9672a) {
            case 0:
                ed.a.I((ContextWrapper) this.f9673b, "41", "compatibility_button");
                if (n8.g.L1((ContextWrapper) this.f9673b)) {
                    dd.a.a0((ContextWrapper) this.f9673b, (String) this.c);
                } else if (n8.g.m1((String) this.c)) {
                    dd.a.l0((ContextWrapper) this.f9673b, (String) this.c);
                    Toast.makeText((ContextWrapper) this.f9673b, R.string.will_update_at_night_msg_os16, 0).show();
                } else if (!n8.g.i1((String) this.c)) {
                    n8.l.d("OTA_NoticeAlertDialog", "installPackageImmediately");
                    dd.a.E((ContextWrapper) this.f9673b, "global_dialog_install");
                    String str = (String) ic.f.f9938f.l("3,3,3,3,3", "upgrade_show_install_dialog_time_interval");
                    int iE = ic.f.f9938f.e(0, "show_install_dialog_count_dcs");
                    ArrayMap arrayMap = new ArrayMap();
                    arrayMap.put("notification_type", String.valueOf(1));
                    arrayMap.put("frequency", str);
                    arrayMap.put("dialog_cur_index", String.valueOf(iE));
                    arrayMap.put("click_type", String.valueOf(5));
                    ed.a.o((ContextWrapper) this.f9673b, arrayMap);
                } else {
                    dd.a.v((ContextWrapper) this.f9673b, 3, "compatibilityDialogDownload");
                }
                break;
            default:
                Intent intent = new Intent("com.oplus.otaui.action.enterprise.packageinfo");
                intent.setPackage("com.oplus.ota");
                intent.setFlags(268435456);
                this.f9673b.startActivity(intent);
                ((sc.c) this.c).f13066a = null;
                break;
        }
    }

    public j(ContextWrapper contextWrapper, String str) {
        this.f9673b = contextWrapper;
        this.c = str;
    }
}
