package cc;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.google.gson.h;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;

/* JADX INFO: loaded from: classes.dex */
public final class f extends a8.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f2919h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2920i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f2921j;

    @Override // a8.e
    public final void R(h hVar) {
        h hVar2 = new h();
        hVar2.k("batteryStatus", this.f2919h);
        hVar2.i(Boolean.valueOf(this.f2921j), "batteryPresent");
        hVar2.j("batteryHealth", Integer.valueOf(this.f2920i));
        hVar2.k("sdkVersion", "1.1.0");
        hVar.h("OtherInfo", hVar2);
    }

    @Override // a8.e
    public final void r(Context context) {
        Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (intentRegisterReceiver != null) {
            int intExtra = intentRegisterReceiver.getIntExtra(ClientDataEntity.COL_STATUS, -1);
            if (intExtra == 1) {
                this.f2919h = "unknown";
            } else if (intExtra == 2) {
                this.f2919h = "charging";
            } else if (intExtra == 3) {
                this.f2919h = "discharging";
            } else if (intExtra == 4) {
                this.f2919h = "not_charging";
            } else if (intExtra != 5) {
                this.f2919h = "unknown";
            } else {
                this.f2919h = "full";
            }
            this.f2921j = intentRegisterReceiver.getBooleanExtra("present", false);
            this.f2920i = intentRegisterReceiver.getIntExtra("health", 1);
        }
    }
}
