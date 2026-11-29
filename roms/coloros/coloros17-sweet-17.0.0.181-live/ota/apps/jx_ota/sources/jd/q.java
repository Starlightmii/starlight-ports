package jd;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.heytap.mspsdk.constants.MspSdkCode;
import com.oplus.drs.statistics.DataTypeConstants;
import com.oplus.ota.R;
import com.oplus.otaui.activity.EntryActivity;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class q implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ EntryActivity f10487b;

    public /* synthetic */ q(EntryActivity entryActivity, int i9) {
        this.f10486a = i9;
        this.f10487b = entryActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f10486a) {
            case 0:
                EntryActivity entryActivity = this.f10487b;
                entryActivity.f8223l0 = false;
                entryActivity.m0 = false;
                entryActivity.W0(entryActivity.R);
                return;
            case 1:
                AtomicBoolean atomicBoolean = EntryActivity.r0;
                EntryActivity entryActivity2 = this.f10487b;
                entryActivity2.getClass();
                new Thread(new q(entryActivity2, 4)).start();
                return;
            case 2:
                AtomicBoolean atomicBoolean2 = EntryActivity.r0;
                this.f10487b.P0();
                return;
            case 3:
                AtomicBoolean atomicBoolean3 = EntryActivity.r0;
                EntryActivity entryActivity3 = this.f10487b;
                entryActivity3.c1();
                entryActivity3.P0();
                return;
            case 4:
                EntryActivity entryActivity4 = this.f10487b;
                EntryActivity entryActivity5 = entryActivity4.I;
                n8.l.c("OtaSelfUpdateUtils", "start check ota app self update");
                if (Math.abs(System.currentTimeMillis() - ic.f.f9938f.g("lastSelfUpdateDialogPopTime", 0L)) >= 86400000) {
                    if (n8.k.f11872h.contains(Integer.valueOf(ic.f.f9938f.e(-1, "update_state")))) {
                        n8.l.c("OtaSelfUpdateUtils", "No need to checkSelfUpdate, for the ota package has update");
                    } else {
                        String packageName = entryActivity5.getPackageName();
                        String string = entryActivity5.getString(R.string.check_software_self_update_title);
                        w1.f fVar = new w1.f();
                        ce.a aVar = new ce.a();
                        aVar.f2943j = false;
                        fa.j jVar = new fa.j(1);
                        jVar.f8911b = new WeakReference(aVar);
                        aVar.f2937b = entryActivity5;
                        aVar.f2940g = string;
                        aVar.f2938e = 1;
                        aVar.f2936a = fVar;
                        aVar.f2941h = packageName;
                        aVar.f2942i = Integer.MIN_VALUE;
                        Context applicationContext = entryActivity5.getApplicationContext();
                        if (ae.g.f247p == null) {
                            synchronized (ae.g.class) {
                                try {
                                    if (ae.g.f247p == null) {
                                        ae.g.f247p = new ae.g(applicationContext);
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        }
                        ae.g gVar = ae.g.f247p;
                        aVar.c = gVar;
                        aVar.f2944k = new Handler(Looper.getMainLooper());
                        if (aVar.e()) {
                            gVar.d = jVar;
                            ae.f fVar2 = gVar.f250e;
                            fVar2.sendEmptyMessage(DataTypeConstants.EXCEPTION);
                            Message messageObtainMessage = fVar2.obtainMessage(MspSdkCode.EXCEPTION_CODE_2001_DOWN_APP);
                            messageObtainMessage.obj = packageName;
                            messageObtainMessage.arg1 = 0;
                            messageObtainMessage.sendToTarget();
                        } else if (aVar.d()) {
                            be.f fVar3 = new be.f(entryActivity5, aVar);
                            aVar.d = fVar3;
                            int i9 = aVar.f2938e;
                            fVar3.c = string;
                            fVar3.d = i9;
                            fVar3.f2669e = packageName;
                            fVar3.f2670f = fVar;
                            if (entryActivity5.isFinishing()) {
                                Log.i("SauJar", "context is null or activity context is finishing");
                            } else {
                                StringBuilder sbA = kotlin.reflect.w.a("Activity context SauCheckUpdate , pkg = ");
                                sbA.append(fVar3.f2669e);
                                Log.i("SauJar", sbA.toString());
                                new be.e(fVar3, 0).execute("SAU");
                            }
                        }
                    }
                    break;
                } else {
                    n8.l.c("OtaSelfUpdateUtils", "No need to checkSelfUpdate, for the time interval less than 24 hours.");
                }
                n8.g.j2(0, entryActivity4.I);
                return;
            default:
                EntryActivity entryActivity6 = this.f10487b;
                if (entryActivity6.H == null) {
                    return;
                }
                if (!re.c.I(entryActivity6.I) || !re.c.a()) {
                }
                n8.g.k2(entryActivity6, true);
                n8.l.c("EntryActivity", "refreshLocalUpgradeMenuEnable: enable=true");
                return;
        }
    }
}
