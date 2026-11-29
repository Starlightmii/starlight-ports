package androidx.room;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import com.oplus.systemui.plugins.r8.Ig;
import com.oplus.systemui.plugins.r8.Jg;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class MultiInstanceInvalidationService extends Service {
    public int b = 0;
    public final HashMap c = new HashMap();
    public final Ig d = new Ig(this);
    public final Jg e = new Jg(this);

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return this.e;
    }
}
