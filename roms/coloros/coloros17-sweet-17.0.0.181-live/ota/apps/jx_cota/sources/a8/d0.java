package a8;

import android.content.Context;
import android.content.Intent;
import android.util.ArrayMap;
import com.oplus.cota.CotaApplication;
import com.oplus.cota.main.activity.InterceptActivity;
import java.util.TimerTask;
import r8.f0;
import r8.g0;

/* JADX INFO: loaded from: classes.dex */
public final class d0 extends TimerTask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f142a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f143b;

    public /* synthetic */ d0(int i7, Object obj) {
        this.f142a = i7;
        this.f143b = obj;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        switch (this.f142a) {
            case 0:
                g0.a("InterceptActivity", "timeout, close intercept activity.");
                InterceptActivity interceptActivity = (InterceptActivity) this.f143b;
                Intent intent = interceptActivity.f5262z;
                if (intent == null) {
                    ka.i.h("mResultIntent");
                    throw null;
                }
                interceptActivity.setResult(1, intent);
                interceptActivity.finish();
                return;
            case 1:
                g0.a("NotificationHelper", "notification timeout happens.");
                f0 f0Var = (f0) this.f143b;
                f0Var.d.cancel(20230705);
                f0Var.e(20230705, 20230702);
                return;
            default:
                if (((z7.e) this.f143b).f11098k == 9) {
                    g0.a("DownloadHelper", "mount time out so send error mount status");
                    Context context = CotaApplication.f5245c;
                    if (r8.a.A0()) {
                        ((z7.e) this.f143b).c(11, "my_company");
                    } else {
                        ((z7.e) this.f143b).c(11, "my_carrier");
                    }
                    Context context2 = CotaApplication.f5245c;
                    ArrayMap arrayMap = new ArrayMap();
                    r8.a.c(arrayMap);
                    r8.a.b(arrayMap);
                    a0.c.u(arrayMap, new StringBuilder("report sendMountTimeout : "), "StatisticsUtil");
                    r8.a.Y0(context2, "cota_mount_timeout", arrayMap);
                    return;
                }
                return;
        }
    }
}
