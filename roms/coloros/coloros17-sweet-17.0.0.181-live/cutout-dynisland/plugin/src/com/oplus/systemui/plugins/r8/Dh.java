package com.oplus.systemui.plugins.r8;

import android.content.Context;
import android.os.Handler;
import com.oplus.drs.statistics.OplusTrack;
import com.oplus.drs.statistics.agent.StaticPeriodDataRecord;
import com.oplus.drs.statistics.data.PeriodDataBean;
import com.oplus.drs.statistics.data.SettingKeyDataBean;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class Dh implements Runnable {
    public final /* synthetic */ int b;
    public Object c;
    public Object d;
    public Object e;

    public /* synthetic */ Dh() {
        this.b = 2;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        Object objCall;
        switch (this.b) {
            case 0:
                StaticPeriodDataRecord.updateData((Context) this.c, ((OplusTrack) this.d).a, (PeriodDataBean) this.e);
                break;
            case 1:
                StaticPeriodDataRecord.updateSettingKeyList((Context) this.c, ((OplusTrack) this.d).a, (SettingKeyDataBean) this.e);
                break;
            case 2:
                try {
                    objCall = ((CallableC0092cb) this.c).call();
                } catch (Exception unused) {
                    objCall = null;
                }
                ((Handler) this.d).post(new RunnableC0192g0(7, (C0120db) this.e, objCall, false));
                break;
            case 3:
                String str = (String) this.d;
                Ti ti = (Ti) this.e;
                Boolean[] boolArr = (Boolean[]) this.c;
                try {
                    Boolean boolF = ti.f(str);
                    boolArr[0] = boolF;
                    if (boolF == null) {
                        boolArr[0] = ti.g(str);
                    }
                } catch (Throwable unused2) {
                    return;
                }
                break;
            default:
                ((AbstractC0249i1) this.d).m((Context) this.c, (ArrayList) this.e, true);
                break;
        }
    }

    public /* synthetic */ Dh(Object obj, Context context, Object obj2, int i) {
        this.b = i;
        this.d = obj;
        this.c = context;
        this.e = obj2;
    }

    public Dh(Boolean[] boolArr, Ti ti, String str) {
        this.b = 3;
        this.c = boolArr;
        this.e = ti;
        this.d = str;
    }
}
