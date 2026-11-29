package com.heytap.log.config;

import android.text.TextUtils;
import com.heytap.log.Logger;
import com.heytap.log.dto.TraceConfigDto;
import com.heytap.log.strategy.e;
import com.heytap.log.util.f;
import com.oplus.utrace.lib.ConstValuesKt;
import com.oplus.utrace.lib.HLogConst;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public final long a;
    public long b = 0;
    public final Logger c;
    public String d;
    public final String e;

    public b(Logger logger, String str) {
        this.a = ConstValuesKt.WEEK;
        this.c = logger;
        this.a = ((long) logger.k.j) * ConstValuesKt.DAY;
        String strB = com.heytap.log.a.B("opush-nx-dto-", str);
        this.e = strB;
        if (TextUtils.isEmpty(this.d)) {
            this.d = f.a().a.getString(strB, "");
            logger.c("HLog", "findCurrentTraceDto existPushInfo : " + this.d);
        }
        if (TextUtils.isEmpty(this.d)) {
            return;
        }
        String[] strArrSplit = this.d.split("#");
        if (strArrSplit.length > 0) {
            TraceConfigDto traceConfigDto = null;
            for (String str2 : strArrSplit) {
                TraceConfigDto traceConfigDtoL = l(str2);
                if (traceConfigDtoL != null && (traceConfigDto == null || (traceConfigDtoL.r() > traceConfigDto.r() && logger.k.k.equalsIgnoreCase(traceConfigDtoL.b())))) {
                    traceConfigDto = traceConfigDtoL;
                }
            }
            if (traceConfigDto != null) {
                logger.j.q(traceConfigDto);
            }
        }
    }

    public final void a() {
        Logger logger = this.c;
        logger.c("NearX-HLog_MultiConfigManager", "checkAllPushTask");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis < this.b + 15000) {
            logger.c("NearX-HLog_MultiConfigManager", "检查是否需要上传太频繁,忽略");
            return;
        }
        this.b = jCurrentTimeMillis;
        if (TextUtils.isEmpty(this.d)) {
            this.d = f.a().a.getString(this.e, "");
        }
        logger.c("NearX-HLog_MultiConfigManager", "checkAllPushTask existPushInfo : " + this.d);
        if (TextUtils.isEmpty(this.d)) {
            return;
        }
        b();
        for (String str : this.d.split("#")) {
            logger.b("NearX-HLog_MultiConfigManager", "任务info : " + str);
            TraceConfigDto traceConfigDtoL = l(str);
            logger.b("NearX-HLog_MultiConfigManager", "dto " + traceConfigDtoL);
            if (traceConfigDtoL != null) {
                if (traceConfigDtoL.h() == 1) {
                    logger.c("NearX-HLog_MultiConfigManager", "checkAllPushTask dto 已经上传或者kit任务 : " + traceConfigDtoL.r());
                } else {
                    String str2 = logger.k.k;
                    if (TextUtils.isEmpty(str2) || !str2.equalsIgnoreCase(traceConfigDtoL.b())) {
                        logger.b("NearX-HLog_MultiConfigManager", "checkAllPushTask 任务 business 不匹配 : " + traceConfigDtoL.b());
                    } else if (System.currentTimeMillis() > traceConfigDtoL.e()) {
                        if (traceConfigDtoL.p() == 1) {
                            logger.b("NearX-HLog_MultiConfigManager", "kit 任务ID : " + traceConfigDtoL.r());
                            if (com.heytap.log.util.a.i()) {
                                logger.b("NearX-HLog_MultiConfigManager", "是系统应用,采用SDK模式上传");
                                logger.k(traceConfigDtoL);
                            } else {
                                StringBuilder sb = new StringBuilder("KitStrategyHelper:");
                                sb.append(e.h());
                                sb.append(" isCanUseKitMode : ");
                                sb.append(e.h() != null && e.h().o());
                                logger.b("NearX-HLog_MultiConfigManager", sb.toString());
                                if (e.h() != null && e.h().o()) {
                                    logger.b("NearX-HLog_MultiConfigManager", "开始触发kit 任务ID : " + traceConfigDtoL.r() + " 上传");
                                    e.h().s(traceConfigDtoL.b(), traceConfigDtoL.r() + "");
                                    j(traceConfigDtoL.r());
                                }
                            }
                        } else {
                            logger.k(traceConfigDtoL);
                        }
                    }
                }
            }
        }
    }

    public final void b() {
        boolean zIsEmpty = TextUtils.isEmpty(this.d);
        String str = this.e;
        if (zIsEmpty) {
            this.d = f.a().a.getString(str, "");
        }
        if (TextUtils.isEmpty(this.d)) {
            return;
        }
        String[] strArrSplit = this.d.split("#");
        if (strArrSplit.length > 0) {
            for (String str2 : strArrSplit) {
                TraceConfigDto traceConfigDtoL = l(str2);
                if (traceConfigDtoL != null && System.currentTimeMillis() - traceConfigDtoL.e() > this.a) {
                    d(traceConfigDtoL.r());
                    f.a().f(str, this.d);
                }
            }
        }
    }

    public final String c(TraceConfigDto traceConfigDto) {
        if (traceConfigDto == null) {
            return "";
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("action", "enable_log_upload");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(HLogConst.KEY_BUSINESS, traceConfigDto.b());
            jSONObject2.put("traceId", traceConfigDto.r());
            jSONObject2.put("imei", traceConfigDto.m());
            jSONObject2.put("openId", traceConfigDto.l());
            jSONObject2.put("registrationId", "");
            jSONObject2.put("beginTime", traceConfigDto.a());
            jSONObject2.put("endTime", traceConfigDto.e());
            jSONObject2.put("force", traceConfigDto.g());
            jSONObject2.put(HLogConst.KEY_TRACE_PKG, traceConfigDto.s());
            jSONObject2.put("level", traceConfigDto.j());
            jSONObject2.put("console", traceConfigDto.c());
            jSONObject2.put("maxLogSize", traceConfigDto.k());
            jSONObject2.put("configurationChecks", traceConfigDto.q());
            jSONObject2.put("maxLogInCache", traceConfigDto.n());
            jSONObject2.put("nearxTraceSimpleRate", traceConfigDto.o());
            jSONObject2.put("keyWords", traceConfigDto.i());
            jSONObject2.put("source", traceConfigDto.p());
            jSONObject2.put("isUpload", traceConfigDto.h());
            jSONObject.put("content", jSONObject2);
            return jSONObject.toString();
        } catch (JSONException e) {
            this.c.g().e("NearX-HLog_MultiConfigManager", e.toString());
            return "";
        }
    }

    public final void d(long j) {
        Logger logger;
        boolean zIsEmpty = TextUtils.isEmpty(this.d);
        String strG = "";
        String str = this.e;
        if (zIsEmpty) {
            this.d = f.a().a.getString(str, "");
        }
        if (TextUtils.isEmpty(this.d)) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArrSplit = this.d.split("#");
        if (strArrSplit.length > 0) {
            int length = strArrSplit.length;
            int i = 0;
            while (true) {
                logger = this.c;
                if (i >= length) {
                    break;
                }
                String str2 = strArrSplit[i];
                TraceConfigDto traceConfigDtoL = l(str2);
                if (traceConfigDtoL != null && j == traceConfigDtoL.r()) {
                    logger.c("NearX-HLog_MultiConfigManager", "删除指定info 信息 : " + str2);
                    logger.c("NearX-HLog_MultiConfigManager", "删除指定traceid 信息 : " + j);
                    logger.c("NearX-HLog_MultiConfigManager", "删除指定existPushInfo 信息 : " + this.d);
                } else if (traceConfigDtoL != null) {
                    logger.c("NearX-HLog_MultiConfigManager", "不需要删除指定info 信息 : " + str2);
                    arrayList.add(traceConfigDtoL);
                }
                i++;
            }
            if (arrayList.size() >= 0) {
                logger.c("NearX-HLog_MultiConfigManager", "不需要删除指定info 信息 : " + arrayList);
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    TraceConfigDto traceConfigDto = (TraceConfigDto) obj;
                    if (traceConfigDto != null) {
                        String strC = c(traceConfigDto);
                        if (!TextUtils.isEmpty(strC)) {
                            strG = com.heytap.log.a.g(strG, "#", strC);
                        }
                    }
                }
                this.d = strG;
                logger.c("NearX-HLog_MultiConfigManager", "删除后existPushInfo 信息 : " + this.d);
                f.a().f(str, this.d);
            }
        }
    }

    public final synchronized void e() {
        try {
            if (TextUtils.isEmpty(this.d)) {
                this.d = f.a().a.getString(this.e, "");
            }
            this.c.c("HLog", "findCurrentTraceDto existPushInfo : " + this.d);
            if (!TextUtils.isEmpty(this.d)) {
                String[] strArrSplit = this.d.split("#");
                if (strArrSplit.length > 0) {
                    TraceConfigDto traceConfigDto = null;
                    for (String str : strArrSplit) {
                        TraceConfigDto traceConfigDtoL = l(str);
                        if (traceConfigDtoL != null && traceConfigDtoL.h() != 1 && ((traceConfigDto == null && traceConfigDtoL.t()) || (traceConfigDtoL.t() && traceConfigDtoL.r() > traceConfigDto.r() && this.c.k.k.equalsIgnoreCase(traceConfigDtoL.b())))) {
                            traceConfigDto = traceConfigDtoL;
                        }
                    }
                    if (traceConfigDto == null || !traceConfigDto.t()) {
                        this.c.j.q(null);
                    } else {
                        this.c.c("NearX-HLog_MultiConfigManager", "开始生效的配置 : " + traceConfigDto);
                        this.c.j.q(traceConfigDto);
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final TraceConfigDto f(long j) {
        if (TextUtils.isEmpty(this.d)) {
            this.d = f.a().a.getString(this.e, "");
        }
        if (TextUtils.isEmpty(this.d)) {
            return null;
        }
        for (String str : this.d.split("#")) {
            TraceConfigDto traceConfigDtoL = l(str);
            if (traceConfigDtoL != null && j == traceConfigDtoL.r()) {
                return traceConfigDtoL;
            }
        }
        return null;
    }

    public final void g() {
        this.d = f.a().a.getString(this.e, "");
        this.c.c("HLog", "flushCurrentTraceDto existPushInfo : " + this.d);
        e();
    }

    public final boolean h(TraceConfigDto traceConfigDto) {
        if (TextUtils.isEmpty(this.d)) {
            this.d = f.a().a.getString(this.e, "");
        }
        if (!TextUtils.isEmpty(this.d)) {
            String[] strArrSplit = this.d.split("#");
            if (strArrSplit.length > 0) {
                for (String str : strArrSplit) {
                    TraceConfigDto traceConfigDtoL = l(str);
                    if (traceConfigDtoL != null && traceConfigDto.r() == traceConfigDtoL.r()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean i(long j) {
        if (TextUtils.isEmpty(this.d)) {
            this.d = f.a().a.getString(this.e, "");
        }
        if (TextUtils.isEmpty(this.d)) {
            return true;
        }
        String[] strArrSplit = this.d.split("#");
        if (strArrSplit.length <= 0) {
            return true;
        }
        for (String str : strArrSplit) {
            TraceConfigDto traceConfigDtoL = l(str);
            if (traceConfigDtoL != null && j == traceConfigDtoL.r()) {
                String str2 = "traceId " + traceConfigDtoL.r() + " have already exsited in local !";
                Logger logger = this.c;
                logger.c("NearX-HLog_MultiConfigManager", str2);
                if (traceConfigDtoL.h() == 0) {
                    return true;
                }
                logger.c("NearX-HLog_MultiConfigManager", "traceId " + traceConfigDtoL.r() + " have already uploaded in local !");
                return false;
            }
        }
        return true;
    }

    public final void j(long j) {
        TraceConfigDto traceConfigDtoF = f(j);
        synchronized (this) {
            if (traceConfigDtoF != null) {
                try {
                    if (TextUtils.isEmpty(this.d)) {
                        this.d = f.a().a.getString(this.e, "");
                    }
                    if (!TextUtils.isEmpty(this.d)) {
                        ArrayList arrayList = new ArrayList();
                        String[] strArrSplit = this.d.split("#");
                        if (strArrSplit.length > 0) {
                            int i = 0;
                            for (String str : strArrSplit) {
                                TraceConfigDto traceConfigDtoL = l(str);
                                if (traceConfigDtoL != null && traceConfigDtoF.r() == traceConfigDtoL.r()) {
                                    traceConfigDtoL.C(1);
                                }
                                if (traceConfigDtoL != null) {
                                    arrayList.add(traceConfigDtoL);
                                }
                            }
                            if (!arrayList.isEmpty()) {
                                StringBuilder sb = new StringBuilder();
                                int size = arrayList.size();
                                while (i < size) {
                                    Object obj = arrayList.get(i);
                                    i++;
                                    TraceConfigDto traceConfigDto = (TraceConfigDto) obj;
                                    if (traceConfigDto != null) {
                                        String strC = c(traceConfigDto);
                                        if (!TextUtils.isEmpty(strC)) {
                                            sb.append("#");
                                            sb.append(strC);
                                        }
                                    }
                                }
                                this.d = sb.toString();
                                f.a().f(this.e, this.d);
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004b  */
    public final void k(ArrayList arrayList) {
        ArrayList arrayList2;
        if (arrayList.size() == 0) {
            return;
        }
        if (TextUtils.isEmpty(this.d)) {
            this.d = f.a().a.getString(this.e, "");
        }
        if (TextUtils.isEmpty(this.d)) {
            arrayList2 = null;
        } else {
            String[] strArrSplit = this.d.split("#");
            if (strArrSplit.length > 0) {
                arrayList2 = new ArrayList();
                for (String str : strArrSplit) {
                    TraceConfigDto traceConfigDtoL = l(str);
                    if (traceConfigDtoL != null) {
                        arrayList2.add(traceConfigDtoL);
                    }
                }
            } else {
                arrayList2 = null;
            }
        }
        if (arrayList2 == null || arrayList2.size() <= 0) {
            return;
        }
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            TraceConfigDto traceConfigDto = (TraceConfigDto) obj;
            if (traceConfigDto != null) {
                long jR = traceConfigDto.r();
                int size2 = arrayList.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size2) {
                        d(jR);
                        break;
                    }
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    TraceConfigDto traceConfigDto2 = (TraceConfigDto) obj2;
                    if (traceConfigDto2 != null && jR == traceConfigDto2.r()) {
                        break;
                    }
                }
            }
        }
    }

    public final TraceConfigDto l(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if ("enable_log_upload".equalsIgnoreCase(jSONObject.optString("action"))) {
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("content");
                    TraceConfigDto traceConfigDto = new TraceConfigDto();
                    traceConfigDto.v(jSONObjectOptJSONObject.optString(HLogConst.KEY_BUSINESS));
                    traceConfigDto.L(jSONObjectOptJSONObject.optInt("traceId"));
                    traceConfigDto.G(jSONObjectOptJSONObject.optString("imei"));
                    traceConfigDto.y(jSONObjectOptJSONObject.optString("openId"));
                    traceConfigDto.u(jSONObjectOptJSONObject.optLong("beginTime"));
                    traceConfigDto.z(jSONObjectOptJSONObject.optLong("endTime"));
                    traceConfigDto.B(jSONObjectOptJSONObject.optInt("force"));
                    traceConfigDto.M(jSONObjectOptJSONObject.optString(HLogConst.KEY_TRACE_PKG));
                    traceConfigDto.E(jSONObjectOptJSONObject.optInt("level"));
                    traceConfigDto.x(jSONObjectOptJSONObject.optInt("console"));
                    traceConfigDto.F(jSONObjectOptJSONObject.optInt("maxLogSize"));
                    traceConfigDto.K(jSONObjectOptJSONObject.optInt("configurationChecks"));
                    traceConfigDto.H(jSONObjectOptJSONObject.optInt("maxLogInCache"));
                    traceConfigDto.I(jSONObjectOptJSONObject.optInt("nearxTraceSimpleRate"));
                    traceConfigDto.D(jSONObjectOptJSONObject.optString("keyWords"));
                    traceConfigDto.C(jSONObjectOptJSONObject.optInt("isUpload", 0));
                    traceConfigDto.J(jSONObjectOptJSONObject.optInt("source", 0));
                    return traceConfigDto;
                }
            } catch (JSONException e) {
                this.c.g().e("NearX-HLog_MultiConfigManager", e.toString());
                return null;
            }
        }
        return null;
    }

    public final void m() {
        String string = f.a().a.getString(this.e, "");
        this.d = string;
        Logger logger = this.c;
        logger.c("NearX-HLog_MultiConfigManager", string);
        logger.c("HLog", "updateMemoryCache existPushInfo : " + this.d);
    }

    public final void n(TraceConfigDto traceConfigDto) {
        if (h(traceConfigDto)) {
            return;
        }
        String strC = c(traceConfigDto);
        if (TextUtils.isEmpty(strC)) {
            return;
        }
        synchronized (this) {
            try {
                if (TextUtils.isEmpty(strC)) {
                    return;
                }
                if (h(l(strC))) {
                    return;
                }
                if (TextUtils.isEmpty(this.d)) {
                    this.d = f.a().a.getString(this.e, "");
                }
                this.d += "#" + strC;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
