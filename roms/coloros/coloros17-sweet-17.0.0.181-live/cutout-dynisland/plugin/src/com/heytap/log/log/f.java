package com.heytap.log.log;

import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.heytap.log.ISimpleLog;
import com.heytap.log.Logger;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class f implements ISimpleLog {
    public h a;
    public com.heytap.log.appender.a b;
    public e c;
    public Object d;
    public int e;
    public long f;
    public com.oplus.systemui.plugins.baseservice.common.d g;
    public long h;
    public g i;

    public final boolean a() {
        g gVar = this.i;
        if (gVar != null) {
            gVar.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = gVar.g + gVar.f;
            Logger logger = gVar.c;
            if (j <= jCurrentTimeMillis) {
                gVar.g = 0L;
                ConcurrentLinkedQueue concurrentLinkedQueue = gVar.b;
                if (concurrentLinkedQueue == null || logger == null || concurrentLinkedQueue.size() < gVar.a) {
                }
            } else if (logger != null) {
                logger.c("SafeConLinkedQueue", "canWriteLog 限制业务日志输入 ... ... ");
                return false;
            }
            return false;
        }
        return true;
    }

    public final void b(d dVar) {
        if (this.c.c) {
            return;
        }
        String str = dVar.a;
        String str2 = dVar.c;
        if (TextUtils.isEmpty(str)) {
            dVar.a = "hlog";
        }
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        if (this.a == null) {
            Log.e("NearX-HLog_LogProcessor", "HLog未初始化-->" + dVar.c);
            return;
        }
        g gVar = this.i;
        if (gVar != null) {
            if (gVar.b == null) {
                gVar.b = new ConcurrentLinkedQueue();
            }
            if (gVar.b != null) {
                AtomicInteger atomicInteger = gVar.e;
                int i = atomicInteger.get();
                int i2 = gVar.a;
                AtomicBoolean atomicBoolean = gVar.d;
                if (i > i2) {
                    if (!atomicBoolean.get()) {
                        atomicBoolean.set(true);
                        atomicInteger.set(gVar.b.size());
                    }
                    Logger logger = gVar.c;
                    if (logger != null) {
                        logger.d("SafeConLinkedQueue", "超出一级缓存容量..... size : " + i2);
                    }
                    if (gVar.g == 0) {
                        gVar.g = System.currentTimeMillis();
                    }
                } else {
                    atomicBoolean.set(false);
                    gVar.b.offer(dVar);
                    atomicInteger.getAndIncrement();
                }
            }
            if (Looper.myLooper() == Looper.getMainLooper()) {
                long j = this.h + 1;
                this.h = j;
                if (j > 100) {
                    this.h = 0L;
                }
            } else {
                this.h = 0L;
            }
            if (this.h == 0) {
                synchronized (this.d) {
                    this.d.notify();
                }
            }
        }
    }

    @Override // com.heytap.log.ISimpleLog
    public final void d(String str, String str2) {
        b(new d((byte) 2, str, str2));
    }

    @Override // com.heytap.log.ISimpleLog
    public final void e(String str, String str2) {
        b(new d((byte) 5, str, str2));
    }

    @Override // com.heytap.log.ISimpleLog
    public final void i(String str, String str2) {
        b(new d((byte) 3, str, str2));
    }

    @Override // com.heytap.log.ISimpleLog
    public final void v(String str, String str2) {
        b(new d((byte) 1, str, str2));
    }

    @Override // com.heytap.log.ISimpleLog
    public final void w(String str, String str2) {
        b(new d((byte) 4, str, str2));
    }
}
