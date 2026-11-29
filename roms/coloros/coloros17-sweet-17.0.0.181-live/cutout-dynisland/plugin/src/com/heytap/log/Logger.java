package com.heytap.log;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Environment;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.coui.appcompat.vibrateutil.VibrateUtils;
import com.google.gson.internal.LazilyParsedNumber;
import com.heytap.log.collect.auto.c;
import com.heytap.log.collect.b;
import com.heytap.log.dto.TraceConfigDto;
import com.heytap.log.log.h;
import com.heytap.log.nx.obus.TaskStatisicsBean;
import com.heytap.log.uploader.g;
import com.heytap.log.uploader.i;
import com.heytap.log.uploader.k;
import com.heytap.log.util.e;
import com.heytap.log.util.f;
import com.oplus.channel.server.factory.AlwaysPuller;
import com.oplus.systemui.plugins.baseservice.common.d;
import com.oplus.systemui.plugins.r8.AbstractC0716ym;
import com.oplus.systemui.plugins.r8.C0209gh;
import com.oplus.systemui.plugins.r8.C0237hh;
import com.oplus.systemui.plugins.r8.C0313ka;
import com.oplus.systemui.plugins.r8.C0376mh;
import com.oplus.systemui.plugins.r8.C0660wm;
import com.oplus.systemui.plugins.r8.C0667x1;
import com.oplus.systemui.plugins.r8.C0688xm;
import com.oplus.systemui.plugins.r8.C0741zj;
import com.oplus.systemui.plugins.r8.C2;
import com.oplus.systemui.plugins.r8.Co;
import com.oplus.systemui.plugins.r8.D2;
import com.oplus.systemui.plugins.r8.Fo;
import com.oplus.systemui.plugins.r8.G6;
import com.oplus.systemui.plugins.r8.Tb;
import com.oplus.utrace.hlog.HLogUploaderTaskKt;
import com.oplus.utrace.lib.ConstValuesKt;
import com.oplus.utrace.lib.HLogConst;
import java.io.File;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class Logger {
    public static final int[] p = {33, 32, 35, 34, 37, 36, 39, 38, 41, 40, 33, 32, 35, 34, 37, 36};
    public k a;
    public com.heytap.log.appender.a b;
    public b d;
    public c e;
    public d f;
    public Context g;
    public com.heytap.log.core.c i;
    public com.heytap.log.config.a j;
    public Settings k;
    public com.heytap.log.nx.obus.b l;
    public com.heytap.log.config.b m;
    public e n;
    public h c = new h(0);
    public boolean h = false;
    public final AtomicInteger o = new AtomicInteger(0);

    public final void a(String str) {
        com.heytap.log.config.b bVar;
        if (TextUtils.isEmpty(str) || (bVar = this.m) == null) {
            return;
        }
        boolean zIsEmpty = TextUtils.isEmpty(str);
        Logger logger = bVar.c;
        TraceConfigDto traceConfigDto = null;
        if (!zIsEmpty) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                TraceConfigDto traceConfigDto2 = new TraceConfigDto();
                traceConfigDto2.v(jSONObject.optString(HLogConst.KEY_BUSINESS));
                traceConfigDto2.L(jSONObject.optInt("traceId"));
                traceConfigDto2.G(jSONObject.optString("imei"));
                traceConfigDto2.y(jSONObject.optString("openId"));
                traceConfigDto2.u(jSONObject.optLong("beginTime"));
                traceConfigDto2.z(jSONObject.optLong("endTime"));
                traceConfigDto2.B(jSONObject.optInt("force"));
                traceConfigDto2.M(jSONObject.optString(HLogConst.KEY_TRACE_PKG));
                traceConfigDto2.E(jSONObject.optInt("level"));
                traceConfigDto2.x(jSONObject.optInt("console"));
                traceConfigDto2.F(jSONObject.optInt("maxLogSize"));
                traceConfigDto2.K(jSONObject.optInt("configurationChecks"));
                traceConfigDto2.H(jSONObject.optInt("maxLogInCache"));
                traceConfigDto2.I(jSONObject.optInt("nearxTraceSimpleRate"));
                traceConfigDto2.D(jSONObject.optString("keyWords"));
                traceConfigDto2.C(jSONObject.optInt("isUpload", 0));
                traceConfigDto2.J(2);
                traceConfigDto = traceConfigDto2;
            } catch (JSONException e) {
                logger.g().e("NearX-HLog_MultiConfigManager", e.toString());
            }
        }
        if (traceConfigDto == null) {
            return;
        }
        if (!logger.k.k.equalsIgnoreCase(traceConfigDto.b())) {
            logger.c("NearX-HLog_MultiConfigManager", "opush business is not equal to local business !");
            return;
        }
        logger.c("NearX-HLog_MultiConfigManager", "checkOPushPushTask dto : " + traceConfigDto.toString());
        if (!bVar.h(traceConfigDto) && logger.g != null) {
            logger.c("NearX-HLog_MultiConfigManager", "Push dto REV_TASK");
            TaskStatisicsBean taskStatisicsBean = new TaskStatisicsBean(traceConfigDto.r(), traceConfigDto.b(), traceConfigDto.s(), 200, "", 0L);
            taskStatisicsBean.setTaskChannel(1);
            taskStatisicsBean.setTaskType(0);
            Context context = logger.g;
            com.heytap.log.nx.obus.b bVar2 = logger.l;
            if (bVar2 != null) {
                bVar2.c(context, "sdk_rev_task", taskStatisicsBean);
            }
        }
        bVar.n(traceConfigDto);
        if (!TextUtils.isEmpty(bVar.d)) {
            f.a().f(bVar.e, bVar.d);
        }
        bVar.e();
        if (System.currentTimeMillis() > traceConfigDto.e()) {
            TraceConfigDto traceConfigDto3 = traceConfigDto;
            logger.n(logger.k.k, traceConfigDto.r() + "", traceConfigDto3.a(), traceConfigDto3.e(), traceConfigDto3.g() == 0, new d(2, bVar));
        }
    }

    public final void b(String str, String str2) {
        e eVar = this.n;
        if (eVar != null) {
            eVar.a(2, str, str2);
        }
    }

    public final void c(String str, String str2) {
        e eVar = this.n;
        if (eVar != null) {
            Logger logger = (Logger) eVar.b;
            if ((logger == null || logger.h) && !TextUtils.isEmpty(str2)) {
                if (TextUtils.isEmpty(str)) {
                    str = "";
                }
                if (!TextUtils.isEmpty(str2) && str2.contains("http") && eVar.a && !logger.h) {
                    str2 = com.heytap.log.util.c.l(str2);
                }
                if (str.contains("NearX-HLog_")) {
                    str = str.replace("NearX-HLog_", "");
                }
                String strB = a.B("HLog-", str);
                if (strB.length() > 22) {
                    strB = strB.substring(0, 22);
                }
                Log.d(strB, "[" + ((String) eVar.c) + "]" + str2);
            }
        }
    }

    public final void d(String str, String str2) {
        this.n.a(5, str, str2);
    }

    public final void e() {
        this.a = null;
        this.c = null;
        this.f = null;
        b bVar = this.d;
        if (bVar != null) {
            Context context = com.heytap.log.util.a.e;
            if (context != null) {
                ((Application) context).unregisterActivityLifecycleCallbacks((com.heytap.log.collect.a) bVar.e);
            }
            this.d = null;
        }
        this.g = null;
        com.heytap.log.appender.a aVar = this.b;
        if (aVar != null && ((NLogWriter) aVar.c) != null) {
            aVar.u();
        }
        this.b = null;
        if (com.heytap.log.strategy.e.h() == null || !com.heytap.log.strategy.e.h().o()) {
            return;
        }
        com.heytap.log.strategy.e.h().v(this.g);
    }

    public final void f(boolean z) {
        com.heytap.log.appender.a aVar = this.b;
        if (aVar != null) {
            b("Logger", "flush : " + z);
            if (z) {
                aVar.v();
                return;
            }
            aVar.u();
            NLogWriter nLogWriter = (NLogWriter) aVar.c;
            if (nLogWriter != null) {
                try {
                    nLogWriter.a.b();
                } catch (Exception e) {
                    Log.e("NLogWriter", "flush : " + e.toString());
                }
            }
        }
    }

    public final h g() {
        h hVar = this.c;
        return hVar != null ? hVar : new h(0);
    }

    public final void h(String str, String str2) {
        this.n.a(3, str, str2);
    }

    public final void i(final Settings settings) {
        Log.i("Logger", "hlog sdk version : 1.1.4.0");
        Context context = settings.a;
        if (context == null) {
            Log.e("Logger", "init fail,context is null");
            return;
        }
        int i = settings.i;
        String strK = com.heytap.log.util.a.k(context);
        if (!TextUtils.isEmpty(strK) && strK.contains(":hlog")) {
            if (settings.p) {
                Log.e("Logger", "当前进程名 : " + strK + " 该进程是:hlog 子进程,hlog sdk不进行初始化");
                return;
            }
            return;
        }
        this.h = settings.p;
        Context context2 = settings.a;
        this.g = context2;
        com.heytap.log.util.a.l(context2);
        com.heytap.log.util.a.f = this.g;
        if (!TextUtils.isEmpty("1.1.4.0")) {
            try {
                String strReplace = "1.1.4.0".replace(".", "");
                if (!TextUtils.isEmpty(strReplace) && strReplace.length() > 0) {
                    Long.parseLong(strReplace);
                }
            } catch (Throwable unused) {
            }
        }
        this.k = settings;
        String str = settings.c;
        String str2 = settings.b;
        long j = ((long) settings.j) * ConstValuesKt.DAY;
        StringBuilder sb = new StringBuilder();
        sb.append(settings.e);
        String strJ = a.j(sb, settings.k, "_");
        int[] iArr = p;
        byte[] bytes = com.heytap.log.util.c.m(iArr).getBytes();
        byte[] bytes2 = com.heytap.log.util.c.m(iArr).getBytes();
        com.heytap.log.core.c cVar = new com.heytap.log.core.c();
        cVar.a = 1761607680L;
        cVar.d = "";
        cVar.e = HLogUploaderTaskKt.DEFAULT_MAX_FILE_SIZE;
        cVar.f = ConstValuesKt.WEEK;
        cVar.g = 500L;
        cVar.h = 52428800L;
        cVar.i = "0123456789012345".getBytes();
        "0123456789012345".getBytes();
        cVar.b = str;
        cVar.c = str2;
        cVar.e = HLogUploaderTaskKt.DEFAULT_MAX_FILE_SIZE;
        cVar.h = 52428800L;
        cVar.f = j;
        cVar.i = bytes;
        cVar.j = bytes2;
        cVar.d = strJ;
        cVar.g = 500L;
        cVar.a = 1761607680L;
        cVar.k = 50000;
        this.i = cVar;
        e eVar = new e();
        eVar.b = this;
        eVar.a = com.heytap.log.util.a.e();
        try {
            eVar.c = this.k.k;
            com.heytap.log.util.a.k(this.g);
        } catch (Throwable unused2) {
        }
        this.n = eVar;
        this.b = new com.heytap.log.appender.a(this);
        com.heytap.log.config.a aVar = new com.heytap.log.config.a();
        aVar.a = "maxTimePerDay";
        aVar.b = null;
        System.currentTimeMillis();
        C0313ka c0313ka = C0313ka.d;
        Map map = Collections.EMPTY_MAP;
        List list = Collections.EMPTY_LIST;
        new ThreadLocal();
        new ConcurrentHashMap();
        C0667x1 c0667x1 = new C0667x1(9, map, list);
        ArrayList arrayList = new ArrayList();
        Co co = Fo.A;
        arrayList.add(co);
        C2 c2 = C0376mh.b;
        arrayList.add(c2);
        arrayList.add(c0313ka);
        arrayList.addAll(list);
        Co co2 = Fo.p;
        arrayList.add(co2);
        C0741zj c0741zj = Fo.g;
        arrayList.add(c0741zj);
        C0741zj c0741zj2 = Fo.d;
        arrayList.add(c0741zj2);
        C0741zj c0741zj3 = Fo.e;
        arrayList.add(c0741zj3);
        C0741zj c0741zj4 = Fo.f;
        arrayList.add(c0741zj4);
        C0237hh c0237hh = Fo.k;
        Class cls = Long.TYPE;
        arrayList.add(new C0741zj(cls, Long.class, c0237hh));
        C0237hh c0237hh2 = new C0237hh(1);
        Class cls2 = Double.TYPE;
        arrayList.add(new C0741zj(cls2, Double.class, c0237hh2));
        C0237hh c0237hh3 = new C0237hh(2);
        Class cls3 = Float.TYPE;
        arrayList.add(new C0741zj(cls3, Float.class, c0237hh3));
        C0209gh c0209gh = C0237hh.b;
        arrayList.add(c0209gh);
        Co co3 = Fo.h;
        arrayList.add(co3);
        Co co4 = Fo.i;
        arrayList.add(co4);
        Class<AtomicLong> cls4 = AtomicLong.class;
        arrayList.add(new Co(cls4, new C0688xm(new C0688xm(c0237hh, 1), 3), 0));
        Class<AtomicLongArray> cls5 = AtomicLongArray.class;
        arrayList.add(new Co(cls5, new C0688xm(new C0688xm(c0237hh, 2), 3), 0));
        Co co5 = Fo.j;
        arrayList.add(co5);
        C0741zj c0741zj5 = Fo.l;
        arrayList.add(c0741zj5);
        Co co6 = Fo.q;
        arrayList.add(co6);
        Co co7 = Fo.r;
        arrayList.add(co7);
        C0237hh c0237hh4 = Fo.m;
        Class<BigDecimal> cls6 = BigDecimal.class;
        arrayList.add(new Co(cls6, c0237hh4, 0));
        C0237hh c0237hh5 = Fo.n;
        Class<BigInteger> cls7 = BigInteger.class;
        arrayList.add(new Co(cls7, c0237hh5, 0));
        C0237hh c0237hh6 = Fo.o;
        Class<LazilyParsedNumber> cls8 = LazilyParsedNumber.class;
        arrayList.add(new Co(cls8, c0237hh6, 0));
        Co co8 = Fo.s;
        arrayList.add(co8);
        Co co9 = Fo.t;
        arrayList.add(co9);
        Co co10 = Fo.v;
        arrayList.add(co10);
        Co co11 = Fo.w;
        arrayList.add(co11);
        Co co12 = Fo.y;
        arrayList.add(co12);
        Co co13 = Fo.u;
        arrayList.add(co13);
        Co co14 = Fo.b;
        arrayList.add(co14);
        C2 c3 = C0660wm.e;
        arrayList.add(c3);
        C0209gh c0209gh2 = Fo.x;
        arrayList.add(c0209gh2);
        boolean z = AbstractC0716ym.a;
        if (z) {
            arrayList.add(AbstractC0716ym.c);
            arrayList.add(AbstractC0716ym.b);
            arrayList.add(AbstractC0716ym.d);
        }
        C2 c4 = D2.d;
        arrayList.add(c4);
        Co co15 = Fo.a;
        arrayList.add(co15);
        arrayList.add(new G6(c0667x1, 0));
        arrayList.add(new G6(c0667x1, 2));
        G6 g6 = new G6(c0667x1, 1);
        arrayList.add(g6);
        C2 c5 = Fo.B;
        arrayList.add(c5);
        arrayList.add(new C0741zj(c0667x1, c0313ka, g6, list));
        Collections.unmodifiableList(arrayList);
        f.a().b("effort", -1);
        g();
        aVar.d = this;
        String str3 = this.k.k;
        aVar.a = "maxTimePerDay".concat(this.k.k);
        this.j = aVar;
        com.heytap.log.config.a aVar2 = this.j;
        if (settings.n != null) {
            aVar2.getClass();
        } else {
            aVar2.getClass();
        }
        TraceConfigDto traceConfigDto = new TraceConfigDto();
        traceConfigDto.E(3);
        traceConfigDto.x(i);
        aVar2.b = traceConfigDto;
        traceConfigDto.x(i);
        ((TraceConfigDto) aVar2.b).E(3);
        aVar2.c = (TraceConfigDto) aVar2.b;
        this.f = new d(4, this.b);
        b bVar = new b();
        bVar.b = 0;
        bVar.a = false;
        bVar.e = new com.heytap.log.collect.a(bVar);
        this.d = bVar;
        h hVar = new h(this.b, this.j, this.f, this);
        this.c = hVar;
        b bVar2 = this.d;
        d dVar = this.f;
        bVar2.c = this;
        Context context3 = com.heytap.log.util.a.e;
        if (context3 != null) {
            ((Application) context3).registerActivityLifecycleCallbacks((com.heytap.log.collect.a) bVar2.e);
            ArrayList arrayList2 = new ArrayList();
            bVar2.d = arrayList2;
            com.heytap.log.collect.auto.b bVar3 = new com.heytap.log.collect.auto.b();
            bVar3.a = 0;
            bVar3.b = false;
            com.heytap.log.collect.auto.b.c = dVar;
            com.heytap.log.collect.auto.b.d = hVar;
            arrayList2.add(bVar3);
        }
        this.c.getClass();
        final String strReplace2 = this.g.getPackageName().replace(".", "");
        this.m = new com.heytap.log.config.b(this, strReplace2);
        com.heytap.log.config.a aVar3 = this.j;
        h hVar2 = this.c;
        k kVar = new k();
        kVar.a = 0L;
        kVar.c = 0;
        kVar.f = null;
        com.heytap.log.config.a aVar4 = new com.heytap.log.config.a();
        aVar4.a = "maxTimePerDay";
        aVar4.b = null;
        System.currentTimeMillis();
        new ThreadLocal();
        new ConcurrentHashMap();
        C0667x1 c0667x2 = new C0667x1(9, map, list);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(co);
        arrayList3.add(c2);
        arrayList3.add(c0313ka);
        arrayList3.addAll(list);
        arrayList3.add(co2);
        arrayList3.add(c0741zj);
        arrayList3.add(c0741zj2);
        arrayList3.add(c0741zj3);
        arrayList3.add(c0741zj4);
        arrayList3.add(new C0741zj(cls, Long.class, c0237hh));
        arrayList3.add(new C0741zj(cls2, Double.class, new C0237hh(1)));
        arrayList3.add(new C0741zj(cls3, Float.class, new C0237hh(2)));
        arrayList3.add(c0209gh);
        arrayList3.add(co3);
        arrayList3.add(co4);
        arrayList3.add(new Co(cls4, new C0688xm(new C0688xm(c0237hh, 1), 3), 0));
        arrayList3.add(new Co(cls5, new C0688xm(new C0688xm(c0237hh, 2), 3), 0));
        arrayList3.add(co5);
        arrayList3.add(c0741zj5);
        arrayList3.add(co6);
        arrayList3.add(co7);
        arrayList3.add(new Co(cls6, c0237hh4, 0));
        arrayList3.add(new Co(cls7, c0237hh5, 0));
        arrayList3.add(new Co(cls8, c0237hh6, 0));
        arrayList3.add(co8);
        arrayList3.add(co9);
        arrayList3.add(co10);
        arrayList3.add(co11);
        arrayList3.add(co12);
        arrayList3.add(co13);
        arrayList3.add(co14);
        arrayList3.add(c3);
        arrayList3.add(c0209gh2);
        if (z) {
            arrayList3.add(AbstractC0716ym.c);
            arrayList3.add(AbstractC0716ym.b);
            arrayList3.add(AbstractC0716ym.d);
        }
        arrayList3.add(c4);
        arrayList3.add(co15);
        arrayList3.add(new G6(c0667x2, 0));
        arrayList3.add(new G6(c0667x2, 2));
        G6 g7 = new G6(c0667x2, 1);
        arrayList3.add(g7);
        arrayList3.add(c5);
        arrayList3.add(new C0741zj(c0667x2, c0313ka, g7, list));
        Collections.unmodifiableList(arrayList3);
        f.a().b("effort", -1);
        kVar.i = aVar4;
        kVar.m = new Tb();
        kVar.n = "";
        kVar.o = "";
        kVar.p = "";
        kVar.q = "";
        kVar.s = 0;
        kVar.b = settings;
        kVar.k = this;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(settings.d);
        kVar.f = a.j(sb2, File.separator, ".zip");
        kVar.h = settings.m;
        kVar.i = aVar3;
        kVar.j = hVar2;
        if (hVar2 == null) {
            kVar.j = new h(0);
        }
        b bVar4 = new b();
        bVar4.a = false;
        bVar4.b = 3600000;
        bVar4.c = this;
        bVar4.d = "discrete_".concat(this.k.k);
        String strD = f.a().d("hlogcfg_".concat(this.k.k));
        c("Discrete", "isDiscreteEnable 本地读取的离散配置信息: " + strD);
        bVar4.b(this, strD);
        bVar4.a = bVar4.a;
        c("Discrete", "enableDiscrete : " + bVar4.a);
        kVar.r = bVar4;
        if (kVar.t == null) {
            HandlerThread handlerThread = new HandlerThread("hlog_uploadthread");
            kVar.t = handlerThread;
            handlerThread.start();
        }
        kVar.d = new g(kVar, kVar.t.getLooper(), settings);
        kVar.u = true;
        kVar.l = "/data" + Environment.getDataDirectory().getAbsolutePath() + "/" + settings.a.getPackageName() + "/databases";
        this.a = kVar;
        com.heytap.log.appender.a aVar5 = this.b;
        if (aVar5 != null) {
            kVar.g = aVar5;
        }
        if (this.e == null) {
            d dVar2 = this.f;
            c cVar2 = new c();
            cVar2.b = dVar2;
            cVar2.c = this;
            this.e = cVar2;
            cVar2.a = Thread.getDefaultUncaughtExceptionHandler();
            Thread.setDefaultUncaughtExceptionHandler(cVar2);
        }
        d dVar3 = this.f;
        h hVar3 = this.c;
        com.heytap.log.collect.auto.d dVar4 = new com.heytap.log.collect.auto.d(0);
        dVar4.c = dVar3;
        dVar4.d = hVar3;
        com.heytap.log.util.g.a(new com.heytap.log.brd.a(dVar4, this.g));
        Runnable runnable = new Runnable() { // from class: com.heytap.log.Logger.1
            @Override // java.lang.Runnable
            public final void run() {
                Logger logger = Logger.this;
                try {
                    Thread.sleep(500L);
                    logger.j.i();
                } catch (Exception e) {
                    logger.b("Logger", "clearKitHistoryZipFiles error: " + e.getMessage());
                }
            }
        };
        ThreadPoolExecutor threadPoolExecutor = com.heytap.log.util.g.a;
        threadPoolExecutor.execute(runnable);
        Context context4 = this.g;
        com.heytap.log.nx.obus.a aVar6 = new com.heytap.log.nx.obus.a();
        aVar6.b = context4;
        String str4 = this.k.h;
        com.heytap.log.nx.obus.a aVar7 = new com.heytap.log.nx.obus.a();
        aVar7.b = aVar6.b;
        if (aVar7.b == null) {
            throw new IllegalStateException("hlog: AppContext is not initialization");
        }
        com.heytap.log.nx.obus.b bVar5 = new com.heytap.log.nx.obus.b();
        bVar5.c = false;
        bVar5.d = false;
        bVar5.b = this;
        bVar5.a = aVar7;
        this.l = bVar5;
        b("Logger", "sdk version : 1.1.4.0");
        b("Logger", "sdk business : " + com.heytap.log.util.c.l(this.k.k));
        threadPoolExecutor.execute(new Runnable() { // from class: com.heytap.log.Logger.2
            @Override // java.lang.Runnable
            public final void run() {
                Logger logger = Logger.this;
                try {
                    if (logger.g != null && logger.k != null) {
                        String strD2 = f.a().d("opush-nx-dto-");
                        boolean zIsEmpty = TextUtils.isEmpty(strD2);
                        String str5 = strReplace2;
                        if (zIsEmpty || !strD2.equalsIgnoreCase(str5)) {
                            f.a().f("opush-nx-dto-", str5);
                        }
                        com.heytap.log.strategy.e.h().l(logger.g);
                        if (com.heytap.log.strategy.e.h().n()) {
                            logger.b("Logger", "init start using reQueryKitConfig ...");
                            com.heytap.log.strategy.e eVarH = com.heytap.log.strategy.e.h();
                            String str6 = logger.k.k;
                            Logger logger2 = this;
                            ConcurrentHashMap concurrentHashMap = eVarH.g;
                            if (concurrentHashMap != null) {
                                try {
                                    concurrentHashMap.remove(str6);
                                    concurrentHashMap.put(str6, logger2);
                                } catch (Throwable unused3) {
                                }
                            }
                            com.heytap.log.strategy.e eVarH2 = com.heytap.log.strategy.e.h();
                            Context context5 = logger.g;
                            String str7 = logger.k.k;
                            eVarH2.getClass();
                            try {
                                if (!eVarH2.h.get()) {
                                    com.heytap.log.strategy.e.d("reQueryKitConfig : intance not initial .");
                                } else if (eVarH2.n()) {
                                    com.heytap.log.util.g.a(new com.heytap.log.strategy.a(eVarH2, context5, str7));
                                } else {
                                    com.heytap.log.strategy.e.d("reQueryKitConfig : can not support kit!");
                                }
                            } catch (Throwable unused4) {
                            }
                            k kVar2 = logger.a;
                            if (kVar2 != null && kVar2.u) {
                                com.heytap.log.uploader.e eVar2 = new com.heytap.log.uploader.e();
                                Message messageObtain = Message.obtain();
                                messageObtain.obj = eVar2;
                                kVar2.d.sendMessageDelayed(messageObtain, 60000L);
                            }
                        }
                        Settings settings2 = settings;
                        if (settings2.b() != null && settings2.b().b()) {
                            logger.j(logger.k.k);
                        }
                        com.heytap.log.appender.a aVar8 = logger.b;
                        if (aVar8 != null) {
                            aVar8.u();
                            return;
                        }
                        return;
                    }
                    logger.b("Logger", "Logger async init skipped: dependencies not ready");
                } catch (Exception e) {
                    logger.b("Logger", "Logger async init error: " + e.getMessage());
                }
            }
        });
    }

    public final void j(String str) {
        k kVar = this.a;
        if (kVar != null) {
            com.heytap.log.uploader.f fVar = new com.heytap.log.uploader.f() { // from class: com.heytap.log.Logger.3
                @Override // com.heytap.log.uploader.f
                public final void a() {
                    com.heytap.log.config.b bVar = Logger.this.m;
                    if (bVar != null) {
                        bVar.a();
                    }
                }

                @Override // com.heytap.log.uploader.f
                public final void b() {
                    com.heytap.log.config.b bVar = Logger.this.m;
                    if (bVar != null) {
                        bVar.a();
                    }
                }
            };
            if (kVar.u) {
                Logger logger = kVar.k;
                logger.getClass();
                if (com.heytap.log.strategy.e.h() != null && com.heytap.log.strategy.e.h().o()) {
                    logger.b("UpMgr", "kit 模式不发起cdn请求");
                    return;
                }
                Message messageObtain = Message.obtain();
                i iVar = new i();
                iVar.a = str;
                iVar.b = fVar;
                messageObtain.obj = iVar;
                b bVar = kVar.r;
                if (bVar != null) {
                    g gVar = kVar.d;
                    if (bVar.a && gVar != null) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        if (((Random) bVar.e) == null) {
                            bVar.e = new Random();
                        }
                        SharedPreferences sharedPreferences = f.a().a;
                        String str2 = (String) bVar.d;
                        long j = 0;
                        long j2 = sharedPreferences.getLong(str2, 0L);
                        Logger logger2 = (Logger) bVar.c;
                        if (j2 <= 0) {
                            int iNextInt = ((Random) bVar.e).nextInt(bVar.b - 1999) + VibrateUtils.STRENGTH_MAX_STEP;
                            j = iNextInt;
                            long j3 = jCurrentTimeMillis + j;
                            f.a().e(j3, str2);
                            logger2.c("Discrete", "makeRandomDiscreteLen raiseLen : " + iNextInt);
                            logger2.c("Discrete", "makeRandomDiscreteLen discreteTime : " + j3);
                        } else if (j2 < jCurrentTimeMillis) {
                            f.a().e(0L, (String) bVar.d);
                            logger2.c("Discrete", "makeRandomDiscreteLen 离散时间已过，立即执行请求！");
                        } else {
                            j = j2 - jCurrentTimeMillis;
                            logger2.c("Discrete", "makeRandomDiscreteLen 离上次约定的离散时间还差 ：" + j);
                            f.a().e(jCurrentTimeMillis + j, str2);
                        }
                        logger2.c("Discrete", "needDiscrete 逻辑将在" + j + "毫秒后开始请求cdn");
                        gVar.sendMessageDelayed(messageObtain, j);
                        return;
                    }
                }
                logger.b("UpMgr", "不需要离散，走原有默认逻辑");
                if (TextUtils.isEmpty(kVar.n) && TextUtils.isEmpty(kVar.o)) {
                    kVar.d.sendMessageDelayed(messageObtain, AlwaysPuller.INTERVAL_REBIND);
                } else {
                    kVar.d.sendMessage(messageObtain);
                }
            }
        }
    }

    public final void k(TraceConfigDto traceConfigDto) {
        h("Logger", "innerMultiUpload userTraceConfigDto : " + traceConfigDto);
        if (TextUtils.isEmpty(this.k.k) || !this.k.k.equalsIgnoreCase(traceConfigDto.b()) || System.currentTimeMillis() < traceConfigDto.e() - 15000) {
            return;
        }
        h("Logger", "start to upload log," + traceConfigDto.r());
        b("Logger", "uploading , configDto:" + traceConfigDto);
        String str = this.k.k;
        String str2 = traceConfigDto.r() + "";
        long jA = traceConfigDto.a();
        long jE = traceConfigDto.e();
        boolean z = traceConfigDto.g() == 0;
        this.k.getClass();
        n(str, str2, jA, jE, z, null);
    }

    public final boolean l() {
        return this.h || this.n.a;
    }

    public final void m() {
        com.heytap.log.log.e eVar;
        com.heytap.log.core.d dVar;
        if (this.c != null) {
            Log.e("HLog", "HLog quit..................");
            h hVar = this.c;
            com.heytap.log.appender.a aVar = (com.heytap.log.appender.a) hVar.d;
            if (((NLogWriter) aVar.c) != null) {
                aVar.u();
                com.heytap.log.core.h hVar2 = ((NLogWriter) aVar.c).a;
                if (hVar2 != null && (dVar = (com.heytap.log.core.d) hVar2.b) != null) {
                    try {
                        com.heytap.log.core.i iVar = dVar.d;
                        if (iVar != null) {
                            iVar.e = false;
                            dVar.d.interrupt();
                        }
                    } catch (Exception unused) {
                    }
                }
            }
            com.heytap.log.log.f fVar = (com.heytap.log.log.f) hVar.b;
            if (fVar != null && (eVar = fVar.c) != null && eVar.isAlive()) {
                com.heytap.log.log.e eVar2 = fVar.c;
                eVar2.c = true;
                eVar2.interrupt();
            }
            k kVar = this.a;
            HandlerThread handlerThread = kVar.t;
            if (handlerThread != null) {
                kVar.u = true ^ handlerThread.quitSafely();
            }
            c cVar = this.e;
            Thread.setDefaultUncaughtExceptionHandler(cVar.a);
            cVar.a = null;
            if (com.heytap.log.strategy.e.h() != null) {
                com.heytap.log.strategy.e.h().v(this.g);
            }
        }
    }

    public final void n(String str, String str2, long j, long j2, boolean z, d dVar) {
        b("Logger", "uploadMulti:" + this.a);
        k kVar = this.a;
        if (kVar != null) {
            if (dVar != null) {
                kVar.e = dVar;
            }
            b("Logger", "uploadMulti , traceId:" + str2);
            com.heytap.log.uploader.h hVar = new com.heytap.log.uploader.h();
            hVar.a = str;
            hVar.b = j;
            hVar.c = j2;
            hVar.d = z;
            hVar.e = str2;
            this.a.g(hVar, 0L);
        }
    }

    public final void o(String str, String str2) {
        this.n.a(4, str, str2);
    }
}
