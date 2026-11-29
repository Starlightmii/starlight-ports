package l8;

import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.OplusUsageManager;
import com.oplus.cota.querysn.QuerySnService;
import r8.g0;
import ra.i;

/* JADX INFO: loaded from: classes.dex */
public final class f extends CountDownTimer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ QuerySnService f7063a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(QuerySnService querySnService) {
        super(com.heytap.mcssdk.constant.a.f5015r, com.heytap.mcssdk.constant.a.f5015r);
        this.f7063a = querySnService;
    }

    @Override // android.os.CountDownTimer
    public final void onFinish() {
        if (!i.f8717f) {
            i.f8717f = true;
            g0.a("QuerySerialNumber", "CountDownTimer.onFinish()");
            Bundle bundle = new Bundle();
            bundle.putInt("result", -7);
            OplusUsageManager.getOplusUsageManager().notifySnQueryCompleted(bundle);
        }
        cancel();
        this.f7063a.stopSelf();
    }

    @Override // android.os.CountDownTimer
    public final void onTick(long j) {
        g0.a("QuerySerialNumber", "CountDownTimer.onTick()");
    }
}
