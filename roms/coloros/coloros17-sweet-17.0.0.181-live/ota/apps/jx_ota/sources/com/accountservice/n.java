package com.accountservice;

import android.content.Context;
import com.platform.usercenter.account.ams.apis.beans.AcApiResponse;
import com.platform.usercenter.common.util.AcLogUtil;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class n extends j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3010b;
    public long c;

    public n(JSONObject jSONObject, Context context) {
        super(context);
        try {
            this.f3010b = jSONObject.getInt("errorCount");
            this.c = jSONObject.getLong("errorFreq");
        } catch (Exception e3) {
            AcLogUtil.e("AcFailControlStrategy", "parse config failed! " + e3);
            this.f3010b = 10;
            this.c = 60000L;
        }
        StringBuilder sbA = g.a("init maxFailCount: ");
        sbA.append(this.f3010b);
        sbA.append(", controlFeq: ");
        sbA.append(this.c);
        AcLogUtil.i("AcFailControlStrategy", sbA.toString());
    }

    @Override // com.accountservice.l0
    public void a(String str) {
    }

    @Override // com.accountservice.l0
    public boolean b(String str) {
        int iIntValue = ((Integer) j0.a(this.f2999a).a(o.a(str), 0)).intValue();
        long jLongValue = ((Long) j0.a(this.f2999a).a(o.b(str), 0L)).longValue();
        long jCurrentTimeMillis = System.currentTimeMillis() - jLongValue;
        AcLogUtil.i("AcFailControlStrategy", "isInterrupted invoke, apiName: " + str + ", failCount: " + iIntValue + ", firstFailTime: " + jLongValue + ", duration: " + jCurrentTimeMillis);
        if (jCurrentTimeMillis < 0) {
            j0.a(this.f2999a).a(o.a(str));
            j0.a(this.f2999a).a(o.b(str));
            return false;
        }
        if (jLongValue <= 0 || jCurrentTimeMillis <= this.c) {
            return iIntValue >= this.f3010b;
        }
        j0.a(this.f2999a).a(o.a(str));
        j0.a(this.f2999a).a(o.b(str));
        return false;
    }

    @Override // com.accountservice.l0
    public String a() {
        return "STRATEGY_ERROR";
    }

    @Override // com.accountservice.l0
    public void a(String str, AcApiResponse<?> acApiResponse) {
        if (acApiResponse.isSuccess()) {
            return;
        }
        int iIntValue = ((Integer) j0.a(this.f2999a).a(o.a(str), 0)).intValue() + 1;
        j0.a(this.f2999a).b(o.a(str), Integer.valueOf(iIntValue));
        AcLogUtil.i("AcFailControlStrategy", "updateCount apiName: " + str + ", count: " + iIntValue);
        if (((Long) j0.a(this.f2999a).a(o.b(str), 0L)).longValue() == 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            j0.a(this.f2999a).b(o.b(str), Long.valueOf(jCurrentTimeMillis));
            AcLogUtil.i("AcFailControlStrategy", "updateTime apiName: " + str + ", time: " + jCurrentTimeMillis);
        }
    }
}
