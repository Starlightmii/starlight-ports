package com.accountservice;

import android.content.Context;
import android.text.TextUtils;
import com.platform.usercenter.account.ams.interfaces.IAcTraceStorage;
import com.platform.usercenter.account.ams.trace.Chain;
import com.platform.usercenter.common.util.AcJsonUtils;
import com.platform.usercenter.common.util.AcLogUtil;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class u implements IAcTraceStorage {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f3022a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public i0 f3023b;
    public i0 c;

    public u(Context context) {
        if (context != null) {
            this.f3022a = context.getApplicationContext();
        }
        StringBuilder sbA = g.a("init mContext not null=");
        sbA.append(this.f3022a != null);
        AcLogUtil.d("AcIDTraceStorage", sbA.toString());
    }

    public final synchronized void a() {
        Context context;
        try {
            if (this.f3023b == null && (context = this.f3022a) != null) {
                this.f3023b = j0.c("SP_CHAIN", context);
            }
            StringBuilder sbA = g.a("checkChainSp mChainSp not null=");
            sbA.append(this.f3023b != null);
            sbA.append(" mContext not null=");
            sbA.append(this.f3022a != null);
            AcLogUtil.d("AcIDTraceStorage", sbA.toString());
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void b() {
        Context context;
        try {
            if (this.c == null && (context = this.f3022a) != null) {
                this.c = j0.b("SP_CHAIN_UPLOAD_CONFIG", context);
            }
            StringBuilder sbA = g.a("checkTimeSp mTimeSp not null=");
            sbA.append(this.c != null);
            sbA.append(" mContext not null=");
            sbA.append(this.f3022a != null);
            AcLogUtil.d("AcIDTraceStorage", sbA.toString());
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.platform.usercenter.account.ams.interfaces.IAcTraceStorage
    public void clearTraceChain() {
        Context context;
        a();
        i0 i0Var = this.f3023b;
        if (i0Var == null || (context = this.f3022a) == null) {
            AcLogUtil.d("AcIDTraceStorage", "clearTraceChain mChainSp or mContext is null");
        } else {
            i0Var.a(context);
            AcLogUtil.d("AcIDTraceStorage", "clearTraceChain chain has clear");
        }
    }

    @Override // com.platform.usercenter.account.ams.interfaces.IAcTraceStorage
    public List<Chain> getTraceChainAll() {
        Map<String, ?> all;
        Chain chain;
        a();
        ArrayList arrayList = new ArrayList();
        i0 i0Var = this.f3023b;
        if (i0Var == null) {
            AcLogUtil.d("AcIDTraceStorage", "getTraceChainAll mChainSp is null");
            return arrayList;
        }
        try {
            all = i0Var.f2997a.getAll();
        } catch (Throwable th) {
            AcLogUtil.e("AcSpUtils", "getAll error: " + th);
            all = null;
        }
        if (all == null) {
            AcLogUtil.d("AcIDTraceStorage", "getTraceChainAll storage cache is null");
            return arrayList;
        }
        for (Object obj : all.values()) {
            if ((obj instanceof String) && (chain = (Chain) AcJsonUtils.stringToClass((String) obj, Chain.class)) != null) {
                arrayList.add(chain);
            }
        }
        StringBuilder sbA = g.a("getTraceChainAll storage cache size = ");
        sbA.append(arrayList.size());
        AcLogUtil.d("AcIDTraceStorage", sbA.toString());
        return arrayList;
    }

    @Override // com.platform.usercenter.account.ams.interfaces.IAcTraceStorage
    public long getTraceConfig(String str, long j2) {
        b();
        if (this.c == null || TextUtils.isEmpty(str)) {
            AcLogUtil.d("AcIDTraceStorage", "getTraceConfig mTimeSp or key is null");
            return j2;
        }
        long jLongValue = ((Long) this.c.a(str, Long.valueOf(j2))).longValue();
        AcLogUtil.d("AcIDTraceStorage", "getTraceConfig storage has cache,key=" + str + " value=" + jLongValue);
        return jLongValue;
    }

    @Override // com.platform.usercenter.account.ams.interfaces.IAcTraceStorage
    public void removeTraceChain(String str) {
        a();
        if (this.f3023b == null || TextUtils.isEmpty(str)) {
            AcLogUtil.d("AcIDTraceStorage", "removeTraceChain mChainSp or traceId is null");
            return;
        }
        this.f3023b.a(str);
        AcLogUtil.d("AcIDTraceStorage", "removeTraceChain chain has remove ,traceId" + str);
    }

    @Override // com.platform.usercenter.account.ams.interfaces.IAcTraceStorage
    public void removeTraceConfig(String str) {
        b();
        if (this.c == null || TextUtils.isEmpty(str)) {
            AcLogUtil.d("AcIDTraceStorage", "removeTraceConfig mTimeSp or key is null");
            return;
        }
        this.c.a(str);
        AcLogUtil.d("AcIDTraceStorage", "removeTraceConfig removed,key=" + str);
    }

    @Override // com.platform.usercenter.account.ams.interfaces.IAcTraceStorage
    public void saveTraceChain(Chain chain) {
        a();
        i0 i0Var = this.f3023b;
        if (i0Var == null || chain == null) {
            AcLogUtil.d("AcIDTraceStorage", "saveTraceChain mChainSp or chain is null");
            return;
        }
        i0Var.b(chain.getTraceId(), chain.toString());
        AcLogUtil.d("AcIDTraceStorage", "saveTraceChain chain has save,traceId" + chain.getTraceId());
    }

    @Override // com.platform.usercenter.account.ams.interfaces.IAcTraceStorage
    public void saveTraceConfig(String str, long j2) {
        b();
        if (this.c == null || TextUtils.isEmpty(str)) {
            AcLogUtil.d("AcIDTraceStorage", "saveTraceConfig mTimeSp or key is null");
            return;
        }
        this.c.b(str, Long.valueOf(j2));
        AcLogUtil.d("AcIDTraceStorage", "saveTraceConfig saved,key=" + str + " value=" + j2);
    }
}
