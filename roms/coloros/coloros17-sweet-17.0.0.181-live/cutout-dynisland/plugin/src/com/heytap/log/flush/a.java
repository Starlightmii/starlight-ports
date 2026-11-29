package com.heytap.log.flush;

import com.heytap.log.Logger;
import com.heytap.log.core.b;
import com.heytap.log.util.c;
import com.heytap.log.util.f;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ a(int i, Object obj) {
        this.b = i;
        this.c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                new b();
                long jCurrentTimeMillis = System.currentTimeMillis();
                String strD = f.a().d("cache-nx-dir");
                String strD2 = f.a().d("log-nx-dir");
                com.heytap.log.core.f fVar = new com.heytap.log.core.f();
                int[] iArr = Logger.p;
                fVar.logan_init(strD, strD2, 100, new String(c.m(iArr).getBytes()), new String(c.m(iArr).getBytes()), 768000);
                fVar.logan_debug(true);
                String strA = b.a(jCurrentTimeMillis, "HLog_File_" + ((String) this.c) + "_");
                File file = new File(strA);
                if (!file.exists()) {
                    file.mkdirs();
                }
                fVar.logan_open(strA);
                fVar.logan_flush();
                fVar.logan_clean();
                try {
                    Thread.sleep(500L);
                    return;
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            default:
                System.currentTimeMillis();
                synchronized (((com.heytap.log.nx.http.a) this.c).g) {
                    com.heytap.log.nx.http.a aVar = (com.heytap.log.nx.http.a) this.c;
                    com.heytap.log.strategy.f.u(aVar.b, aVar.e, aVar.d);
                    ((com.heytap.log.nx.http.a) this.c).f.set(true);
                    ((com.heytap.log.nx.http.a) this.c).g.notifyAll();
                    break;
                }
                return;
        }
    }
}
