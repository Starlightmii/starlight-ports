package jd;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import com.oplus.ota.service.IOTAUICtrl;
import com.oplus.otaui.activity.EntryActivity;

/* JADX INFO: loaded from: classes2.dex */
public final class w implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ EntryActivity f10498a;

    public w(EntryActivity entryActivity) {
        this.f10498a = entryActivity;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        IOTAUICtrl iOTAUICtrlAsInterface = IOTAUICtrl.Stub.asInterface(iBinder);
        EntryActivity entryActivity = this.f10498a;
        entryActivity.f8225o0 = iOTAUICtrlAsInterface;
        try {
            iOTAUICtrlAsInterface.registerUpdateObserver(entryActivity.hashCode(), entryActivity.f8227q0);
        } catch (RemoteException e3) {
            n8.l.c("EntryActivity", e3.getMessage());
        }
        n8.l.c("EntryActivity", "onServiceConnected");
        String str = (String) entryActivity.f8215c0.get(0);
        String str2 = (String) entryActivity.f8215c0.get(1, "");
        if (str == null || str.isEmpty()) {
            return;
        }
        n8.l.i("EntryActivity", "do cached cmd : " + str + "downloadType : " + str2);
        if (str.equals("download")) {
            entryActivity.Z0(entryActivity.f8218g0, str2);
        } else if (str.equals("install")) {
            entryActivity.a1();
        } else if (str.equals("query")) {
            EntryActivity.y0(entryActivity);
        } else if (str.equals("taste_db")) {
            entryActivity.F0();
        } else if (str.equals("delete_data")) {
            entryActivity.G0();
        } else if (str.equals("pause_download")) {
            entryActivity.Q0();
        } else if (str.equals("retry_download")) {
            entryActivity.V0(str2);
        } else if (str.equals("ab_update_start")) {
            entryActivity.Y0();
        } else if (str.equals("ab_update_reboot")) {
            entryActivity.U0();
        } else if (str.equals("local_update_check")) {
            n8.l.i("EntryActivity", "do cached cmd : local_update_check");
            entryActivity.R0(entryActivity.X, entryActivity.U);
        } else if (str.equals("description_err_feedback")) {
            entryActivity.H0(entryActivity.V, entryActivity.W);
        }
        entryActivity.f8215c0.clear();
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        n8.l.c("EntryActivity", "onServiceDisconnected");
        EntryActivity entryActivity = this.f10498a;
        entryActivity.f8225o0 = null;
        entryActivity.A0();
    }
}
