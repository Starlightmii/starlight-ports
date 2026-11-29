package com.heytap.log.core;

import android.os.Process;
import android.text.TextUtils;
import com.heytap.log.Logger;
import com.oplus.utrace.lib.HLogConst;
import java.text.SimpleDateFormat;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes.dex */
public final class h implements j {
    public static boolean c = false;
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ h(i iVar, int i) {
        this.a = i;
        this.b = iVar;
    }

    @Override // com.heytap.log.core.j
    public void a(int i, String str) {
        switch (this.a) {
            case 0:
                j jVar = ((i) this.b).u;
                if (jVar != null) {
                    jVar.a(i, str);
                }
                break;
            default:
                j jVar2 = ((i) this.b).u;
                if (jVar2 != null) {
                    jVar2.a(i, str);
                }
                break;
        }
    }

    public void b() {
        d dVar = (d) this.b;
        if (dVar == null) {
            throw new RuntimeException("Please initialize Logan first");
        }
        if (TextUtils.isEmpty(dVar.b)) {
            return;
        }
        e eVar = new e();
        eVar.a = LoganModel$Action.d;
        dVar.a.add(eVar);
    }

    public void c(com.heytap.log.core.bean.a aVar) {
        d dVar = (d) this.b;
        if (dVar == null) {
            throw new RuntimeException("Please initialize Logan first with keyflag");
        }
        Logger logger = dVar.e;
        if (TextUtils.isEmpty(aVar.b)) {
            return;
        }
        e eVar = new e();
        eVar.a = LoganModel$Action.b;
        l lVar = new l();
        lVar.a = aVar.a;
        lVar.c = aVar.b;
        lVar.b = aVar.c;
        lVar.f = System.currentTimeMillis();
        lVar.g = aVar.e;
        lVar.d = aVar.g;
        lVar.e = aVar.f;
        lVar.h = aVar.d;
        eVar.b = lVar;
        LinkedBlockingQueue linkedBlockingQueue = dVar.a;
        try {
            linkedBlockingQueue.put(eVar);
            logger.o.getAndIncrement();
            if (logger.o.get() % 100 == 0) {
                logger.o.set(linkedBlockingQueue.size());
            }
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public void d(String str, String str2, byte b, int i) {
        d dVar = (d) this.b;
        if (dVar == null) {
            throw new RuntimeException("Please initialize Logan first");
        }
        Logger logger = dVar.e;
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        e eVar = new e();
        eVar.a = LoganModel$Action.b;
        l lVar = new l();
        String name = Thread.currentThread().getName();
        long jMyTid = Process.myTid();
        lVar.a = str;
        lVar.c = str2;
        lVar.b = b;
        lVar.f = System.currentTimeMillis();
        lVar.g = i;
        lVar.d = jMyTid;
        lVar.e = name;
        eVar.b = lVar;
        LinkedBlockingQueue linkedBlockingQueue = dVar.a;
        try {
            linkedBlockingQueue.put(eVar);
            logger.o.getAndIncrement();
            if (logger.o.get() % 100 == 0) {
                logger.o.set(linkedBlockingQueue.size());
            }
        } catch (Throwable unused) {
        }
    }

    public h(Logger logger) {
        d dVar;
        this.a = 2;
        c = logger.l();
        d dVar2 = new d();
        dVar2.c = HLogConst.DEFAULT_MAX_LOG_FILES_MB;
        new SimpleDateFormat("yyyy-MM-dd");
        c cVar = logger.i;
        if (!TextUtils.isEmpty(cVar.b) && !TextUtils.isEmpty(cVar.c) && cVar.i != null) {
            byte[] bArr = cVar.j;
        }
        dVar2.e = logger;
        c cVar2 = logger.i;
        String str = cVar2.c;
        dVar2.b = str;
        String str2 = cVar2.b;
        String str3 = cVar2.d;
        long j = cVar2.f;
        long j2 = cVar2.h;
        long j3 = cVar2.e;
        int i = (int) cVar2.g;
        dVar2.c = i;
        long j4 = cVar2.a;
        String str4 = new String(cVar2.i);
        String str5 = new String(cVar2.j);
        if (i < 200) {
            dVar2.c = HLogConst.DEFAULT_MAX_LOG_FILES_MB;
        }
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue(dVar2.c);
        dVar2.a = linkedBlockingQueue;
        logger.c("HLog", "second cache size : " + dVar2.c);
        logger.c("HLog", "mAllLogsFileSize : " + j4);
        if (dVar2.d == null) {
            dVar = dVar2;
            i iVar = new i(logger, linkedBlockingQueue, str2, str, j, j3, j2, str4, str5, str3, j4);
            dVar.d = iVar;
            iVar.setName("logan-thread");
            dVar.d.start();
        } else {
            dVar = dVar2;
        }
        this.b = dVar;
    }
}
