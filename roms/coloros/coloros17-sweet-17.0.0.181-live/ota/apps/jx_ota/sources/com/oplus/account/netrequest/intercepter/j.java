package com.oplus.account.netrequest.intercepter;

import android.os.SystemClock;
import android.text.TextUtils;
import com.oplus.account.netrequest.annotation.AcAutoRetry;
import com.oplus.account.netrequest.annotation.AcRequestTimeOut;
import java.io.IOException;
import java.text.DateFormat;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import okhttp3.f0;
import okhttp3.i0;
import okhttp3.k0;
import okhttp3.w;
import okhttp3.x;
import okhttp3.y;

/* JADX INFO: loaded from: classes.dex */
public final class j extends c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile long f7212b = Long.MAX_VALUE;
    public static volatile long c;
    public static volatile long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile boolean f7213e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7214a;

    public /* synthetic */ j(int i9) {
        this.f7214a = i9;
    }

    private final k0 a(y yVar) {
        eg.f fVar = (eg.f) yVar;
        f0 f0Var = fVar.f8760e;
        if (isIgnoreIntercept(f0Var)) {
            e9.a.G("AcIntercept.Code301", "ignore intercept!");
            return fVar.b(f0Var);
        }
        k0 k0VarB = fVar.b(f0Var);
        if (200 != k0VarB.d) {
            e9.a.G("AcIntercept.Code301", "response null or code: " + Integer.valueOf(k0VarB.d) + " return response!");
            return k0VarB;
        }
        try {
            preParseResponse(k0VarB, new e().f12770b);
        } catch (Exception e3) {
            e9.a.G("AcIntercept.Code301", "parse CommonResponse in 301 error:" + e3.getMessage());
        }
        e9.a.G("AcIntercept.Code301", "response or error, errorData null return response! ");
        return k0VarB;
    }

    private final k0 b(y yVar) {
        String str;
        eg.f fVar = (eg.f) yVar;
        f0 f0Var = fVar.f8760e;
        if (isIgnoreIntercept(f0Var)) {
            e9.a.G("AcIntercept.Host", "ignore intercept!");
            return fVar.b(f0Var);
        }
        String str2 = "";
        String str3 = "" + f0Var.f12102a.f12252a + f0Var.f12102a.d;
        n9.b bVar = z7.a.f13790a;
        bVar.f11895b = str3;
        if (((ConcurrentHashMap) bVar.f11894a).containsKey((String) bVar.f11895b)) {
            x7.c cVar = (x7.c) ((ConcurrentHashMap) bVar.f11894a).get((String) bVar.f11895b);
            String str4 = (String) bVar.c;
            ConcurrentHashMap concurrentHashMap = cVar.f13582a;
            Iterator it = concurrentHashMap.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    str = (String) concurrentHashMap.get("default");
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                String str5 = (String) entry.getKey();
                Locale locale = Locale.ROOT;
                if (str5.toUpperCase(locale).contains(str4.toUpperCase(locale))) {
                    str = (String) entry.getValue();
                    break;
                }
            }
            str2 = str;
        }
        if (TextUtils.isEmpty(str2)) {
            e9.a.G("AcIntercept.Host", "ignore intercept: global domain empty!");
            return fVar.b(f0Var);
        }
        e9.a.G("AcIntercept.Host", "change host to : " + str2);
        com.oplus.ota.enterprise.download.b bVarC = f0Var.c();
        x xVarD = f0Var.d();
        x xVarH = x.h(str2);
        w wVarF = xVarD.f();
        wVarF.g(xVarH.f12252a);
        wVarF.d(xVarH.d);
        wVarF.f(xVarH.f12254e);
        bVarC.f8018b = wVarF.a();
        return fVar.b(bVarC.b());
    }

    @Override // okhttp3.z
    public final k0 intercept(y yVar) throws Exception {
        k0 k0VarB;
        boolean z10;
        Date date = null;
        Exception exc = null;
        date = null;
        switch (this.f7214a) {
            case 0:
                eg.f fVar = (eg.f) yVar;
                f0 f0Var = fVar.f8760e;
                long jNanoTime = System.nanoTime();
                k0 k0VarB2 = fVar.b(f0Var);
                long jNanoTime2 = System.nanoTime() - jNanoTime;
                String strA = k0VarB2.f12210f.a("Date");
                if (!TextUtils.isEmpty(strA)) {
                    TimeZone timeZone = a8.c.f164a;
                    if (strA.length() != 0) {
                        ParsePosition parsePosition = new ParsePosition(0);
                        Date date2 = ((DateFormat) a8.c.f165b.get()).parse(strA, parsePosition);
                        if (parsePosition.getIndex() == strA.length()) {
                            date = date2;
                        } else {
                            String[] strArr = a8.c.c;
                            synchronized (strArr) {
                                try {
                                    int length = strArr.length;
                                    int i9 = 0;
                                    while (true) {
                                        if (i9 < length) {
                                            DateFormat[] dateFormatArr = a8.c.d;
                                            DateFormat simpleDateFormat = dateFormatArr[i9];
                                            if (simpleDateFormat == null) {
                                                simpleDateFormat = new SimpleDateFormat(a8.c.c[i9], Locale.US);
                                                simpleDateFormat.setTimeZone(a8.c.f164a);
                                                dateFormatArr[i9] = simpleDateFormat;
                                            }
                                            parsePosition.setIndex(0);
                                            Date date3 = simpleDateFormat.parse(strA, parsePosition);
                                            if (parsePosition.getIndex() != 0) {
                                                date = date3;
                                            } else {
                                                i9++;
                                            }
                                        }
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        }
                    }
                    if (date != null) {
                        long time = date.getTime();
                        synchronized (j.class) {
                            boolean z11 = jNanoTime2 <= f7212b;
                            boolean z12 = time - d > 120000;
                            e9.a.G("AcIntercept.TimeSync", "CloudTimeSyncInterceptor durationTime:" + jNanoTime2 + ", isMoreAccurate:" + z11 + ", currServerTime:" + time + ", lastSavedServerTime: " + d + ", isExpired:" + z12);
                            if (z12 || z11) {
                                c = time - SystemClock.elapsedRealtime();
                                d = time;
                                if (jNanoTime2 > 0) {
                                    f7212b = jNanoTime2;
                                }
                                f7213e = true;
                                e9.a.G("AcIntercept.TimeSync", "CloudTimeSyncInterceptor refresh Time");
                            }
                        }
                    }
                    break;
                } else {
                    e9.a.G("AcIntercept.TimeSync", "standardTime is empty, return response!");
                }
                return k0VarB2;
            case 1:
                return a(yVar);
            case 2:
                eg.f fVar2 = (eg.f) yVar;
                f0 f0Var2 = fVar2.f8760e;
                AcAutoRetry acAutoRetry = (AcAutoRetry) a8.e.t(f0Var2, AcAutoRetry.class);
                if (acAutoRetry == null) {
                    e9.a.G("AcIntercept.autoRetry", "not intercept! autoRetryAnno is null");
                    return fVar2.b(f0Var2);
                }
                if (acAutoRetry.maxRetryCount() <= 0) {
                    e9.a.G("AcIntercept.autoRetry", "not intercept! maxRetryCount is:" + acAutoRetry.maxRetryCount());
                    return fVar2.b(f0Var2);
                }
                try {
                    k0VarB = ((eg.f) yVar).b(f0Var2);
                    try {
                        if (k0VarB.d()) {
                            return k0VarB;
                        }
                        z10 = false;
                        k0 k0Var = k0VarB;
                        if (!z10) {
                            return k0Var;
                        }
                        if (k0Var != null) {
                            k0Var.close();
                        }
                        k0 k0VarB3 = null;
                        boolean z13 = true;
                        for (int i10 = 1; z13 && i10 <= acAutoRetry.maxRetryCount(); i10++) {
                            try {
                                e9.a.G("AcIntercept.autoRetry", "before retry sleep, currRetryCount:" + i10);
                                Thread.sleep(acAutoRetry.retryInterval());
                                e9.a.G("AcIntercept.autoRetry", "after retry sleep, currRetryCount:" + i10);
                                if (k0VarB3 != null) {
                                    k0VarB3.close();
                                }
                                k0VarB3 = ((eg.f) yVar).b(f0Var2);
                                z13 = false;
                            } catch (InterruptedException e3) {
                                StringBuilder sbR = androidx.view.e.r(i10, "intercept retry interruptedException currRetryCount:", " ");
                                sbR.append(e3.getMessage());
                                e9.a.G("AcIntercept.autoRetry", sbR.toString());
                            } catch (Exception e10) {
                                z13 = e10 instanceof IOException;
                                e9.a.G("AcIntercept.autoRetry", "intercept retry exception currRetryCount:" + i10 + ",isNeedRetry：" + z13 + " " + e10.getMessage());
                                if (!z13) {
                                    throw e10;
                                }
                                exc = e10;
                            }
                        }
                        if (!(exc instanceof IOException)) {
                            return k0VarB3;
                        }
                        e9.a.G("AcIntercept.autoRetry", "retry exceed max still exception:" + exc.getMessage());
                        throw ((IOException) exc);
                    } catch (Exception e11) {
                        e = e11;
                        z10 = e instanceof IOException;
                        if (!z10) {
                            throw e;
                        }
                    }
                } catch (Exception e12) {
                    e = e12;
                    k0VarB = null;
                }
                break;
            case 3:
                eg.f fVar3 = (eg.f) yVar;
                f0 f0Var3 = fVar3.f8760e;
                if (isIgnoreIntercept(f0Var3)) {
                    e9.a.G("AcIntercept.Gzip", "ignore intercept!");
                    return fVar3.b(f0Var3);
                }
                if (f0Var3.d == null || f0Var3.a("Content-Encoding") != null) {
                    e9.a.G("AcIntercept.Gzip", "not interceptor!");
                    return fVar3.b(f0Var3);
                }
                i0 i0Var = f0Var3.d;
                long jA = i0Var.a();
                com.oplus.ota.enterprise.download.b bVarC = f0Var3.c();
                bVarC.c("Content-Encoding", "gzip");
                bVarC.d(f0Var3.f12103b, new f(i0Var));
                f0 f0VarB = bVarC.b();
                long jA2 = f0VarB.d.a();
                StringBuilder sbK = dc.a.k("compressed, body size from ", jA, " to ");
                sbK.append(jA2);
                e9.a.G("AcIntercept.Gzip", sbK.toString());
                return fVar3.b(f0VarB);
            case 4:
                eg.f fVar4 = (eg.f) yVar;
                f0 f0Var4 = fVar4.f8760e;
                w7.a aVar = (w7.a) a8.e.t(f0Var4, w7.a.class);
                if (aVar == null) {
                    e9.a.G("AcIntercept.replaceHeader", "encryptAnno is null, return！");
                    return fVar4.b(f0Var4);
                }
                String[] strArrFormHeaderKey = aVar.formHeaderKey();
                String[] replacedHeaderKey = aVar.toReplacedHeaderKey();
                if (strArrFormHeaderKey == null || replacedHeaderKey == null || strArrFormHeaderKey.length == 0 || replacedHeaderKey.length == 0 || strArrFormHeaderKey.length != replacedHeaderKey.length) {
                    e9.a.G("AcIntercept.replaceHeader", "keyArray error return：");
                    return fVar4.b(f0Var4);
                }
                com.oplus.ota.enterprise.download.b bVarC2 = f0Var4.c();
                for (int i11 = 0; i11 < strArrFormHeaderKey.length && i11 < replacedHeaderKey.length; i11++) {
                    if (TextUtils.isEmpty(f0Var4.a(strArrFormHeaderKey[i11]))) {
                        e9.a.G("AcIntercept.replaceHeader", "formHeaderKeyArray :" + i11 + " is null skip this header continue for while");
                    } else {
                        e9.a.G("AcIntercept.replaceHeader", "replace Header key:" + replacedHeaderKey[i11] + ", from value:" + f0Var4.a(strArrFormHeaderKey[i11]) + ", remove key:" + replacedHeaderKey[i11]);
                        bVarC2.g(replacedHeaderKey[i11]);
                        bVarC2.a(replacedHeaderKey[i11], f0Var4.a(strArrFormHeaderKey[i11]));
                        bVarC2.g(strArrFormHeaderKey[i11]);
                    }
                }
                e9.a.G("AcIntercept.replaceHeader", "replace Header and continue request！");
                return fVar4.b(bVarC2.b());
            case 5:
                return b(yVar);
            default:
                eg.f fVar5 = (eg.f) yVar;
                f0 f0Var5 = fVar5.f8760e;
                AcRequestTimeOut acRequestTimeOut = (AcRequestTimeOut) a8.e.t(f0Var5, AcRequestTimeOut.class);
                if (acRequestTimeOut == null) {
                    e9.a.G("AcIntercept.AcTimeout", "ignore intercept!");
                    return fVar5.b(f0Var5);
                }
                int timeOut = acRequestTimeOut.readTimeOut();
                int iConnectTimeOut = acRequestTimeOut.connectTimeOut();
                int iWriteTimeOut = acRequestTimeOut.writeTimeOut();
                StringBuilder sbT = androidx.view.e.t("Set readTimeOut:", timeOut, ", connectTimeOut:", iConnectTimeOut, ", writeTimeOut:");
                sbT.append(iWriteTimeOut);
                e9.a.G("AcIntercept.AcTimeout", sbT.toString());
                TimeUnit unit = TimeUnit.MILLISECONDS;
                kotlin.jvm.internal.j.g(unit, "unit");
                if (fVar5.d != null) {
                    throw new IllegalStateException("Timeouts can't be adjusted in a network interceptor");
                }
                eg.f fVarA = eg.f.a(fVar5, 0, null, null, 0, cg.b.b("readTimeout", timeOut, unit), 0, 47);
                if (fVarA.d != null) {
                    throw new IllegalStateException("Timeouts can't be adjusted in a network interceptor");
                }
                eg.f fVarA2 = eg.f.a(fVarA, 0, null, null, cg.b.b("connectTimeout", iConnectTimeOut, unit), 0, 0, 55);
                if (fVarA2.d == null) {
                    return eg.f.a(fVarA2, 0, null, null, 0, 0, cg.b.b("writeTimeout", iWriteTimeOut, unit), 31).b(f0Var5);
                }
                throw new IllegalStateException("Timeouts can't be adjusted in a network interceptor");
        }
    }
}
