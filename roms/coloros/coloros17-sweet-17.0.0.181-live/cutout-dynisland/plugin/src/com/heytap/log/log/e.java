package com.heytap.log.log;

import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.heytap.log.Logger;
import com.heytap.log.NLogWriter;
import com.heytap.log.Settings;
import com.heytap.log.dto.TraceConfigDto;
import com.heytap.log.uploader.k;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: classes.dex */
public final class e extends Thread {
    public final g b;
    public boolean c = false;
    public final /* synthetic */ f d;

    public e(f fVar, g gVar) {
        this.d = fVar;
        this.b = gVar;
    }

    /* JADX WARN: Code duplicated, block: B:116:0x01cc A[Catch: all -> 0x01f0, TryCatch #0 {, blocks: (B:105:0x01a5, B:107:0x01ab, B:110:0x01b2, B:112:0x01b8, B:114:0x01be, B:116:0x01cc, B:118:0x01d4, B:120:0x01de, B:122:0x01e6, B:130:0x01f5, B:132:0x01fb), top: B:175:0x01a5 }] */
    /* JADX WARN: Code duplicated, block: B:118:0x01d4 A[Catch: all -> 0x01f0, TryCatch #0 {, blocks: (B:105:0x01a5, B:107:0x01ab, B:110:0x01b2, B:112:0x01b8, B:114:0x01be, B:116:0x01cc, B:118:0x01d4, B:120:0x01de, B:122:0x01e6, B:130:0x01f5, B:132:0x01fb), top: B:175:0x01a5 }] */
    /* JADX WARN: Code duplicated, block: B:120:0x01de A[Catch: all -> 0x01f0, TryCatch #0 {, blocks: (B:105:0x01a5, B:107:0x01ab, B:110:0x01b2, B:112:0x01b8, B:114:0x01be, B:116:0x01cc, B:118:0x01d4, B:120:0x01de, B:122:0x01e6, B:130:0x01f5, B:132:0x01fb), top: B:175:0x01a5 }] */
    /* JADX WARN: Code duplicated, block: B:130:0x01f5 A[Catch: all -> 0x01f0, TRY_ENTER, TryCatch #0 {, blocks: (B:105:0x01a5, B:107:0x01ab, B:110:0x01b2, B:112:0x01b8, B:114:0x01be, B:116:0x01cc, B:118:0x01d4, B:120:0x01de, B:122:0x01e6, B:130:0x01f5, B:132:0x01fb), top: B:175:0x01a5 }] */
    /* JADX WARN: Code duplicated, block: B:175:0x01a5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:183:0x025f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:203:0x0214 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:224:0x0005 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:227:0x0005 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:234:0x0205 A[SYNTHETIC] */
    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        g gVar;
        ConcurrentLinkedQueue concurrentLinkedQueue;
        d dVar;
        com.heytap.log.config.a aVar;
        String str;
        com.heytap.log.appender.a aVar2;
        com.heytap.log.core.bean.a aVar3;
        NLogWriter nLogWriter;
        TraceConfigDto traceConfigDto;
        String strI;
        String[] strArrSplit;
        int length;
        int i;
        String str2;
        com.heytap.log.core.h hVar;
        com.heytap.log.core.d dVar2;
        super.run();
        while (!this.c) {
            if (this.b != null) {
                com.heytap.log.appender.a aVar4 = this.d.b;
                aVar4.u();
                NLogWriter nLogWriter2 = (NLogWriter) aVar4.c;
                long j = (nLogWriter2 == null || (hVar = nLogWriter2.a) == null || (dVar2 = (com.heytap.log.core.d) hVar.b) == null) ? 0L : dVar2.e.o.get();
                if (j > 450) {
                    try {
                        if (!Thread.currentThread().isInterrupted()) {
                            Thread.sleep(1L);
                        }
                    } catch (Throwable unused) {
                    }
                } else {
                    g gVar2 = this.b;
                    ConcurrentLinkedQueue concurrentLinkedQueue2 = gVar2.b;
                    if (concurrentLinkedQueue2 == null || concurrentLinkedQueue2.isEmpty()) {
                        dVar = null;
                    } else {
                        dVar = (d) gVar2.b.poll();
                        gVar2.e.getAndDecrement();
                    }
                    if (dVar == null) {
                        synchronized (this.d.d) {
                            try {
                                g gVar3 = this.b;
                                ConcurrentLinkedQueue concurrentLinkedQueue3 = gVar3.b;
                                if (concurrentLinkedQueue3 != null) {
                                    gVar3.e.set(concurrentLinkedQueue3.size());
                                }
                                this.d.d.wait();
                            } catch (Throwable unused2) {
                            }
                        }
                    } else {
                        f fVar = this.d;
                        boolean z = true;
                        if (fVar.b != null && j > 200) {
                            if (fVar.e == 0) {
                                fVar.f = System.currentTimeMillis();
                            }
                            this.d.e++;
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            f fVar2 = this.d;
                            if (fVar2.e >= 10 && jCurrentTimeMillis - fVar2.f < 1000) {
                                fVar2.e = 0;
                                try {
                                    if (!Thread.currentThread().isInterrupted()) {
                                        Thread.sleep(100L);
                                    }
                                } catch (InterruptedException unused3) {
                                    Thread.currentThread().interrupt();
                                } catch (Throwable unused4) {
                                }
                            }
                            f fVar3 = this.d;
                            if (jCurrentTimeMillis - fVar3.f >= 1000) {
                                fVar3.e = 0;
                            }
                            try {
                                if (!Thread.currentThread().isInterrupted()) {
                                    Thread.sleep(20L);
                                }
                            } catch (InterruptedException unused5) {
                                Thread.currentThread().interrupt();
                            } catch (Throwable unused6) {
                            }
                        }
                        if (dVar.f == 0) {
                            h hVar2 = this.d.a;
                            if (hVar2 == null) {
                                Log.e("NearX-HLog_LogProcessor", "HLog未初始化-->" + dVar.c);
                            } else {
                                String str3 = dVar.a;
                                String str4 = dVar.c;
                                byte b = dVar.b;
                                if (!TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str4) && ((com.heytap.log.config.a) hVar2.c) != null) {
                                    Logger logger = (Logger) hVar2.f;
                                    k kVar = logger != null ? logger.a : null;
                                    if (kVar != null && kVar.u) {
                                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                                        if (jCurrentTimeMillis2 > kVar.a + 15000) {
                                            kVar.a = jCurrentTimeMillis2;
                                            Message messageObtain = Message.obtain();
                                            messageObtain.obj = new com.heytap.log.uploader.c();
                                            kVar.d.sendMessageDelayed(messageObtain, 0L);
                                        }
                                    }
                                    com.heytap.log.config.a aVar5 = (com.heytap.log.config.a) hVar2.c;
                                    TraceConfigDto traceConfigDto2 = (TraceConfigDto) aVar5.c;
                                    if (traceConfigDto2 == null || !traceConfigDto2.t()) {
                                        if (((TraceConfigDto) aVar5.b) == null) {
                                            Settings settings = ((Logger) aVar5.d).k;
                                            if (settings != null) {
                                                aVar5.j(settings.i);
                                            } else {
                                                aVar5.j(3);
                                            }
                                        }
                                        if (b >= ((TraceConfigDto) aVar5.b).j() && b < 6) {
                                            aVar = (com.heytap.log.config.a) hVar2.c;
                                            synchronized (aVar) {
                                                if (TextUtils.isEmpty(str4) && !TextUtils.isEmpty(str3) && (traceConfigDto = (TraceConfigDto) aVar.c) != null && traceConfigDto.t()) {
                                                    strI = ((TraceConfigDto) aVar.c).i();
                                                    if (!TextUtils.isEmpty(strI)) {
                                                        if (strI.contains(",")) {
                                                            strArrSplit = strI.split(",");
                                                            length = strArrSplit.length;
                                                            i = 0;
                                                            while (true) {
                                                                if (i < length) {
                                                                    str2 = strArrSplit[i];
                                                                    if (str4.contains(str2) && !str3.contains(str2)) {
                                                                        i++;
                                                                    }
                                                                }
                                                            }
                                                        } else if (!str4.contains(strI) && !str3.contains(strI)) {
                                                            z = false;
                                                        }
                                                    }
                                                }
                                                z = false;
                                            }
                                            dVar.i = z;
                                            if (!TextUtils.isEmpty(dVar.a)) {
                                                str = dVar.c;
                                                if (!TextUtils.isEmpty(str) && (aVar2 = (com.heytap.log.appender.a) hVar2.d) != null) {
                                                    aVar3 = new com.heytap.log.core.bean.a();
                                                    aVar3.d = false;
                                                    aVar3.f = Thread.currentThread().getName();
                                                    Thread.currentThread().getId();
                                                    aVar3.a = dVar.a;
                                                    aVar3.b = str;
                                                    aVar3.c = dVar.b;
                                                    aVar3.g = dVar.h;
                                                    aVar3.f = dVar.g;
                                                    aVar3.e = 101;
                                                    aVar3.d = dVar.i;
                                                    aVar2.u();
                                                    nLogWriter = (NLogWriter) aVar2.c;
                                                    if (nLogWriter != null) {
                                                        try {
                                                            nLogWriter.a.c(aVar3);
                                                        } catch (Exception e) {
                                                            Log.e("NLogWriter", "append : " + e.toString());
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } else if (b >= ((TraceConfigDto) aVar5.c).j() && b < 6) {
                                        aVar = (com.heytap.log.config.a) hVar2.c;
                                        synchronized (aVar) {
                                            if (TextUtils.isEmpty(str4)) {
                                                z = false;
                                            } else {
                                                strI = ((TraceConfigDto) aVar.c).i();
                                                if (!TextUtils.isEmpty(strI)) {
                                                    if (strI.contains(",")) {
                                                        strArrSplit = strI.split(",");
                                                        length = strArrSplit.length;
                                                        i = 0;
                                                        while (true) {
                                                            if (i < length) {
                                                                str2 = strArrSplit[i];
                                                                if (str4.contains(str2)) {
                                                                }
                                                            }
                                                            i++;
                                                        }
                                                    } else if (!str4.contains(strI)) {
                                                        z = false;
                                                    }
                                                }
                                                z = false;
                                            }
                                            dVar.i = z;
                                            if (!TextUtils.isEmpty(dVar.a)) {
                                                str = dVar.c;
                                                if (!TextUtils.isEmpty(str)) {
                                                    aVar3 = new com.heytap.log.core.bean.a();
                                                    aVar3.d = false;
                                                    aVar3.f = Thread.currentThread().getName();
                                                    Thread.currentThread().getId();
                                                    aVar3.a = dVar.a;
                                                    aVar3.b = str;
                                                    aVar3.c = dVar.b;
                                                    aVar3.g = dVar.h;
                                                    aVar3.f = dVar.g;
                                                    aVar3.e = 101;
                                                    aVar3.d = dVar.i;
                                                    aVar2.u();
                                                    nLogWriter = (NLogWriter) aVar2.c;
                                                    if (nLogWriter != null) {
                                                        nLogWriter.a.c(aVar3);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            com.oplus.systemui.plugins.baseservice.common.d dVar3 = this.d.g;
                            if (dVar3 != null) {
                                dVar3.B(dVar.d, dVar.e);
                            }
                        }
                    }
                }
            }
        }
        Log.e("NearX-HLog_LogProcessor", "***********************************************");
        Log.e("NearX-HLog_LogProcessor", "*******************LogProcessor线程退出*****************");
        Log.e("NearX-HLog_LogProcessor", "***********************************************");
        g gVar4 = this.b;
        if (gVar4 != null) {
            if ((gVar4.b != null ? gVar4.e.get() : 0) <= 0 || (concurrentLinkedQueue = (gVar = this.b).b) == null) {
                return;
            }
            concurrentLinkedQueue.clear();
            gVar.e.set(0);
        }
    }
}
