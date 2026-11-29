package com.accountservice;

import android.content.Context;
import com.platform.usercenter.account.ams.apis.beans.AcApiResponse;
import com.platform.usercenter.common.util.AcLogUtil;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class k0 extends j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3006b;
    public long c;

    public k0(JSONObject jSONObject, Context context) {
        super(context);
        try {
            this.f3006b = jSONObject.getInt("successCount");
            this.c = jSONObject.getLong("successFreq");
        } catch (Exception e3) {
            AcLogUtil.e("AcSuccessControlStrategy", "parse config failed! " + e3);
            this.f3006b = 2;
            this.c = 60000L;
        }
        StringBuilder sbA = g.a("init maxSuccessCount: ");
        sbA.append(this.f3006b);
        sbA.append(", controlFeq: ");
        sbA.append(this.c);
        AcLogUtil.i("AcSuccessControlStrategy", sbA.toString());
    }

    @Override // com.accountservice.l0
    public void a(String str) {
    }

    @Override // com.accountservice.l0
    public boolean b(String str) {
        int iIntValue = ((Integer) j0.b(this.f2999a).a(o.c(str), 0)).intValue();
        long jLongValue = ((Long) j0.b(this.f2999a).a(o.d(str), 0L)).longValue();
        long jCurrentTimeMillis = System.currentTimeMillis() - jLongValue;
        AcLogUtil.i("AcSuccessControlStrategy", "isInterrupted invoke, apiName: " + str + ", successCount: " + iIntValue + ", firstSuccessTime: " + jLongValue + ", duration: " + jCurrentTimeMillis);
        if (jCurrentTimeMillis < 0) {
            j0.b(this.f2999a).a(o.c(str));
            j0.b(this.f2999a).a(o.d(str));
            return false;
        }
        if (jLongValue <= 0 || jCurrentTimeMillis <= this.c) {
            return iIntValue >= this.f3006b;
        }
        j0.b(this.f2999a).a(o.c(str));
        j0.b(this.f2999a).a(o.d(str));
        return false;
    }

    @Override // com.accountservice.l0
    public String a() {
        return "STRATEGY_SUCCESS";
    }

    @Override // com.accountservice.l0
    public void a(String str, AcApiResponse<?> acApiResponse) {
        if (acApiResponse.isSuccess()) {
            int iIntValue = ((Integer) j0.b(this.f2999a).a(o.c(str), 0)).intValue() + 1;
            j0.b(this.f2999a).b(o.c(str), Integer.valueOf(iIntValue));
            AcLogUtil.i("AcSuccessControlStrategy", "updateCount apiName: " + str + ", count: " + iIntValue);
            if (((Long) j0.b(this.f2999a).a(o.d(str), 0L)).longValue() == 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                j0.b(this.f2999a).b(o.d(str), Long.valueOf(jCurrentTimeMillis));
                AcLogUtil.i("AcSuccessControlStrategy", "updateTime apiName: " + str + ", time: " + jCurrentTimeMillis);
            }
        }
    }
}
