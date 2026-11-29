package com.heytap.log;

import android.util.Log;
import com.heytap.log.core.d;
import com.heytap.log.core.h;
import com.heytap.log.core.j;

/* JADX INFO: loaded from: classes.dex */
public class NLogWriter {
    public h a;
    public Logger b;

    /* JADX INFO: renamed from: com.heytap.log.NLogWriter$1, reason: invalid class name */
    class AnonymousClass1 implements j {
        @Override // com.heytap.log.core.j
        public final void a(int i, String str) {
            Log.i("NLogWriter", "loganProtocolStatus: " + str + "," + i);
        }
    }

    public final void a() {
        try {
            h hVar = new h(this.b);
            this.a = hVar;
            ((d) hVar.b).d.u = new AnonymousClass1();
        } catch (Throwable th) {
            Log.e("NLogWriter", "init : " + th.toString());
        }
    }
}
