package dd;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.database.ContentObserver;
import android.os.Handler;
import n8.l;
import v8.d;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8593a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f8594b;

    public /* synthetic */ c(Handler handler) {
        super(handler);
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z10) {
        switch (this.f8593a) {
            case 0:
                super.onChange(z10);
                l.d("SettingsDBObserver", "onChange ,selfChange: " + z10);
                Context context = this.f8594b;
                if (ub.a.f(context)) {
                    Intent intent = new Intent();
                    intent.setAction("oplus.intent.action.OTA_DISABLE_SYSTEM_UPDATE");
                    intent.setComponent(new ComponentName("com.oplus.ota", "com.oplus.ota.service.OTAService"));
                    context.startService(intent);
                }
                break;
            default:
                if (!t8.a.f13150a.get() && t8.a.b(this.f8594b)) {
                    d.j("DrsNetPermissionGate", "UE toggle changed to ON, re-evaluate L0");
                    t8.a.d("l0_ue_observer", null);
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Context context, Handler handler) {
        super(handler);
        this.f8594b = context;
    }
}
