package jd;

import android.content.Intent;
import android.widget.Toast;
import com.oplus.ota.R;
import com.oplus.otaui.activity.EntryActivity;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public final class y implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10501a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ z f10502b;

    public /* synthetic */ y(z zVar, int i9) {
        this.f10501a = i9;
        this.f10502b = zVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        z zVar = this.f10502b;
        switch (this.f10501a) {
            case 0:
                EntryActivity entryActivity = zVar.f10503a.I;
                Toast.makeText(entryActivity, entryActivity.getString(R.string.upgrade_network_error), 0).show();
                break;
            case 1:
                EntryActivity entryActivity2 = zVar.f10503a;
                AtomicBoolean atomicBoolean = EntryActivity.r0;
                entryActivity2.J0();
                break;
            case 2:
                qd.f.d().o(zVar.f10503a.I, new hd.m(8));
                break;
            case 3:
                qd.f.d().j(20201217, zVar.f10503a.I);
                break;
            case 4:
                EntryActivity entryActivity3 = zVar.f10503a;
                entryActivity3.C0(entryActivity3.M);
                qd.f.d().j(202008122, zVar.f10503a.I);
                break;
            case 5:
                qd.f.d().j(123476, zVar.f10503a.I);
                break;
            default:
                EntryActivity entryActivity4 = zVar.f10503a;
                AtomicBoolean atomicBoolean2 = EntryActivity.r0;
                entryActivity4.X0();
                zVar.f10503a.onNewIntent(new Intent());
                break;
        }
    }
}
