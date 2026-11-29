package defpackage;

import android.content.Context;
import android.database.ContentObserver;
import android.provider.Settings;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class mb extends ContentObserver {
    public final /* synthetic */ Context a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mb(Context context) {
        super(null);
        this.a = context;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        super.onChange(z);
        boolean zEquals = "1".equals(Settings.System.getString(this.a.getContentResolver(), "log_switch_type"));
        if (nb.a != zEquals) {
            nb.a = zEquals;
            Log.i("RUSApplication", "log switch changed, now is: " + nb.a);
        }
    }
}
