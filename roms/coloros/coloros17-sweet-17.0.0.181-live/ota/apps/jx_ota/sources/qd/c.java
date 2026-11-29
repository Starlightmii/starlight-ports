package qd;

import android.content.ContextWrapper;
import android.content.DialogInterface;
import android.content.Intent;
import androidx.appcompat.app.j;
import com.oplus.ota.R;
import com.oplus.otaui.activity.EntryActivity;
import ec.g;
import n8.h;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12662a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f12663b;

    public /* synthetic */ c(Object obj, int i9) {
        this.f12662a = i9;
        this.f12663b = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i9) {
        switch (this.f12662a) {
            case 0:
                ((j) ((f) this.f12663b).d).dismiss();
                break;
            default:
                ContextWrapper contextWrapper = (ContextWrapper) this.f12663b;
                if (i9 == 0) {
                    Intent intent = new Intent(contextWrapper.getString(R.string.backup_restore_action));
                    if ("oneplus-exp".equalsIgnoreCase(h.c())) {
                        intent.setPackage(contextWrapper.getString(R.string.backup_restore_package_name_op_ex));
                    } else {
                        intent.setPackage(contextWrapper.getString(R.string.backup_restore_package_name));
                    }
                    if (intent.resolveActivity(contextWrapper.getPackageManager()) != null) {
                        contextWrapper.startActivity(intent);
                    }
                    dialogInterface.dismiss();
                    break;
                } else if (i9 == 1) {
                    Intent intent2 = new Intent(contextWrapper, (Class<?>) EntryActivity.class);
                    if (g.m()) {
                        intent2.putExtra("button_click", "ab_start_install_immediately");
                    } else {
                        intent2.putExtra("button_click", "none_start_install_immediately");
                    }
                    contextWrapper.startActivity(intent2);
                    dialogInterface.dismiss();
                    break;
                } else if (i9 == 2) {
                    dialogInterface.dismiss();
                    break;
                }
                break;
        }
    }
}
