package com.heytap.log.uploader;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.Log;
import com.heytap.log.Logger;
import com.heytap.log.Settings;
import com.heytap.log.UrlProvider;
import com.heytap.log.dto.TraceConfigDto;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

/* JADX INFO: loaded from: classes.dex */
public final class g extends Handler {
    public final Settings a;
    public final /* synthetic */ k b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(k kVar, Looper looper, Settings settings) {
        super(looper);
        this.b = kVar;
        this.a = settings;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) throws Throwable {
        com.heytap.log.nx.http.c cVarA;
        int i = 1;
        super.handleMessage(message);
        if (message.obj == null || this.b.k == null) {
            return;
        }
        Settings settings = this.a;
        if (settings == null || settings.b() == null || this.a.b().b()) {
            Object obj = message.obj;
            if (obj instanceof h) {
                this.b.k.c("UpMgr", "本地的打捞任务和opush任务");
                h hVar = (h) message.obj;
                this.b.k.c("UpMgr", "UploadMultiBody:" + hVar + " MultiConfMgr:" + this.b.k.m);
                if (hVar != null && !TextUtils.isEmpty(hVar.e) && this.b.k.m != null) {
                    long j = Long.parseLong(hVar.e);
                    Logger logger = this.b.k;
                    com.heytap.log.config.b bVar = logger.m;
                    if (bVar != null) {
                        StringBuilder sb = new StringBuilder("isLocalTaskTraceId:");
                        TraceConfigDto traceConfigDtoF = bVar.f(j);
                        sb.append((traceConfigDtoF != null && com.heytap.log.util.a.i() && traceConfigDtoF.p() == 1) || !(traceConfigDtoF == null || traceConfigDtoF.p() == 1));
                        logger.c("UpMgr", sb.toString());
                        TraceConfigDto traceConfigDtoF2 = bVar.f(j);
                        if ((traceConfigDtoF2 != null && com.heytap.log.util.a.i() && traceConfigDtoF2.p() == 1) || (traceConfigDtoF2 != null && traceConfigDtoF2.p() != 1)) {
                            k.a(this.b, hVar);
                            return;
                        }
                    }
                }
            } else if (obj instanceof c) {
                this.b.k.b("UpMgr", "CheckWhetherUploadBody Mgr:" + this.b.k.m);
                com.heytap.log.config.b bVar2 = this.b.k.m;
                if (bVar2 != null) {
                    bVar2.a();
                }
            }
            this.b.k.getClass();
            if (com.heytap.log.strategy.e.h() != null) {
                this.b.k.getClass();
                if (com.heytap.log.strategy.e.h().o()) {
                    if (message.obj instanceof e) {
                        Logger logger2 = this.b.k;
                        com.heytap.log.config.b bVar3 = logger2.m;
                        if (bVar3 != null && logger2.j != null) {
                            bVar3.m();
                            this.b.k.c("UpMgr", "配置是否有变更 : true");
                            this.b.k.m.e();
                        }
                        this.b.k.c("UpMgr", "检查配置是否有更新 !");
                        k kVar = this.b;
                        if (kVar.u) {
                            e eVar = new e();
                            Message messageObtain = Message.obtain();
                            messageObtain.obj = eVar;
                            kVar.d.sendMessageDelayed(messageObtain, 60000L);
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
            Object obj2 = message.obj;
            if (obj2 instanceof h) {
                k.a(this.b, (h) obj2);
                return;
            }
            if (!(obj2 instanceof i)) {
                if (!(obj2 instanceof d)) {
                    if (obj2 instanceof c) {
                        this.b.k.b("UpMgr", "CheckWhetherUploadBody mCheckUploadTime：" + this.b.s + " Mgr:" + this.b.k.m);
                        k kVar2 = this.b;
                        com.heytap.log.config.b bVar4 = kVar2.k.m;
                        if (bVar4 != null) {
                            int i2 = kVar2.s;
                            kVar2.s = i2 + 1;
                            if (i2 > 3) {
                                kVar2.s = 0;
                                bVar4.m();
                                this.b.k.m.e();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                d dVar = (d) obj2;
                k kVar3 = this.b;
                Settings settings2 = kVar3.b;
                Logger logger3 = kVar3.k;
                if (kVar3.h == null) {
                    logger3.d("report_log_info", "upload code error : HttpDelegate is null");
                    return;
                }
                if (dVar == null) {
                    logger3.d("report_log_info", "upload code error : UploadBody is null");
                    return;
                }
                try {
                    String strB = UrlProvider.b(dVar.a, dVar.b, dVar.c, settings2);
                    if (logger3.l()) {
                        logger3.b("report_log_info", "doStatusReportForCdn finalUrl : " + strB);
                    }
                    if (com.heytap.log.util.a.e()) {
                        Log.i("UpMgr", "" + com.heytap.log.util.c.l("shttp:".concat(settings2.k)));
                    }
                    com.heytap.log.log.h hVar2 = new com.heytap.log.log.h(1);
                    hVar2.c = strB;
                    hVar2.b = "GET";
                    com.heytap.log.nx.http.c cVarZ = com.heytap.log.core.bean.c.z(hVar2);
                    if (com.heytap.log.util.a.e()) {
                        Log.i("UpMgr", "" + com.heytap.log.util.c.l("shttp:".concat(settings2.k)));
                    }
                    if (cVarZ.a == 200) {
                        logger3.b("report_log_info", "report config status successfully .");
                        return;
                    } else {
                        logger3.d("report_log_info", "report config status failure .");
                        return;
                    }
                } catch (Exception e) {
                    logger3.d("report_log_info", "report upload network exception:" + e.toString());
                    return;
                }
            }
            com.heytap.log.collect.b bVar5 = this.b.r;
            if (bVar5 != null) {
                com.heytap.log.util.f.a().e(0L, (String) bVar5.d);
            }
            com.heytap.log.config.a aVar = this.b.k.j;
            if (aVar != null) {
                long jB = com.heytap.log.util.f.a().b((String) aVar.a, 10);
                Date date = new Date(com.heytap.log.util.f.a().c("lastCheckTime"));
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
                long j2 = 1;
                if (simpleDateFormat.format(date).equals(simpleDateFormat.format(new Date()))) {
                    long jC = com.heytap.log.util.f.a().c("hasCheckTimes");
                    com.heytap.log.util.f.a().e(1 + jC, "hasCheckTimes");
                    j2 = jC;
                } else {
                    com.heytap.log.util.f.a().e(1L, "hasCheckTimes");
                }
                com.heytap.log.util.f.a().e(System.currentTimeMillis(), "lastCheckTime");
                if (jB - j2 > 0) {
                    i iVar = (i) message.obj;
                    k kVar4 = this.b;
                    String str = iVar.a;
                    f fVar = iVar.b;
                    Object obj3 = com.heytap.log.util.a.a;
                    if (kVar4.h == null) {
                        kVar4.k.d("upload_log_info", "check upload failed : HttpDelegate is null");
                        return;
                    }
                    try {
                        kVar4.k.m.b();
                        com.heytap.log.log.h hVar3 = new com.heytap.log.log.h(1);
                        StringBuilder sb2 = new StringBuilder();
                        kVar4.b.getClass();
                        kVar4.b.getClass();
                        sb2.append(UrlProvider.a());
                        sb2.append("/usertrace/log/cdn/config/");
                        sb2.append(str);
                        String string = sb2.toString();
                        hVar3.c = string;
                        String str2 = kVar4.l;
                        com.heytap.log.collect.auto.d dVar2 = new com.heytap.log.collect.auto.d(i);
                        dVar2.c = str2;
                        File file = new File(str2);
                        if (!file.exists()) {
                            file.mkdirs();
                        }
                        dVar2.d = "cdn.gz";
                        hVar3.f = dVar2;
                        kVar4.h.getClass();
                        com.heytap.log.nx.http.a aVar2 = com.heytap.log.nx.http.b.a;
                        synchronized (com.heytap.log.nx.http.b.class) {
                            cVarA = com.heytap.log.nx.http.b.a(hVar3);
                        }
                        ArrayMap arrayMap = cVarA.c;
                        if (arrayMap == null || !arrayMap.containsKey("hlogcfg")) {
                            i = 1;
                            com.heytap.log.collect.b bVar6 = kVar4.r;
                            if (bVar6 != null) {
                                bVar6.b(kVar4.k, "");
                            }
                        } else {
                            String str3 = (String) cVarA.c.get("hlogcfg");
                            if (kVar4.k.l()) {
                                kVar4.k.b("UpMgr", "doMultiUploadCheckerForCdn discreate : " + str3);
                            }
                            com.heytap.log.collect.b bVar7 = kVar4.r;
                            if (bVar7 != null) {
                                bVar7.b(kVar4.k, str3);
                            }
                        }
                        if (com.heytap.log.util.a.e()) {
                            Log.i("UpMgr", "" + com.heytap.log.util.c.l("chttp:".concat(kVar4.b.k)));
                        }
                        ArrayList arrayListF = kVar4.f(cVarA);
                        if (kVar4.k.l()) {
                            kVar4.k.b("UpMgr", "doMultiUploadCheckerForCdn: " + string + " code : " + cVarA.a);
                            Logger logger4 = kVar4.k;
                            StringBuilder sb3 = new StringBuilder("doMultiUploadCheckerForCdn cdnConfigDtos : ");
                            sb3.append(arrayListF);
                            logger4.b("UpMgr", sb3.toString());
                        }
                        ArrayList arrayListB = kVar4.b(arrayListF);
                        if (arrayListB == null || arrayListB.size() <= 0) {
                            fVar.b();
                            return;
                        }
                        TraceConfigDto traceConfigDto = (TraceConfigDto) arrayListB.get(0);
                        if (kVar4.k.l()) {
                            kVar4.k.b("UpMgr", "doMultiUploadCheckerForCdn configDto : " + traceConfigDto);
                        }
                        com.heytap.log.config.a aVar3 = kVar4.i;
                        if (aVar3 != null) {
                            aVar3.q(traceConfigDto);
                            if (kVar4.k.l()) {
                                kVar4.k.b("UpMgr", "doMultiUploadCheckerForCdn effort configDto : " + traceConfigDto);
                            }
                        }
                        if (traceConfigDto.a() == 1000) {
                            String str4 = traceConfigDto.r() + "";
                            if (kVar4.u) {
                                d dVar3 = new d();
                                dVar3.a = str4;
                                dVar3.b = i;
                                dVar3.c = "new config save to database";
                                Message messageObtain2 = Message.obtain();
                                messageObtain2.obj = dVar3;
                                kVar4.d.sendMessage(messageObtain2);
                            }
                            fVar.b();
                            return;
                        }
                        if (kVar4.k.l()) {
                            kVar4.k.h("upload_log_info", "+need upload log");
                        }
                        com.heytap.log.config.b bVar8 = kVar4.k.m;
                        bVar8.getClass();
                        if (!arrayListB.isEmpty()) {
                            int size = arrayListB.size();
                            int i3 = 0;
                            while (i3 < size) {
                                Object obj4 = arrayListB.get(i3);
                                i3++;
                                TraceConfigDto traceConfigDto2 = (TraceConfigDto) obj4;
                                if (traceConfigDto2 != null) {
                                    traceConfigDto2.J(0);
                                }
                                bVar8.n(traceConfigDto2);
                            }
                            if (!TextUtils.isEmpty(bVar8.d)) {
                                com.heytap.log.util.f.a().f(bVar8.e, bVar8.d);
                            }
                        }
                        fVar.a();
                        return;
                    } catch (Exception e2) {
                        e2.toString();
                        fVar.b();
                        return;
                    }
                }
            }
            this.b.k.b("UpMgr", "check times have already used , no time left !");
            this.b.k.b("UpMgr", "start check all tasks directly !");
            com.heytap.log.config.b bVar9 = this.b.k.m;
            if (bVar9 != null) {
                bVar9.a();
            }
        }
    }
}
