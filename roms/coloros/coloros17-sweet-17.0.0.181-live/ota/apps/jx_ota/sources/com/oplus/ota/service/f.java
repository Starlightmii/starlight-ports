package com.oplus.ota.service;

import android.content.Context;
import android.content.Intent;
import android.os.RemoteException;
import android.os.SystemProperties;
import android.provider.Settings;
import android.util.ArrayMap;
import com.oplus.drs.statistics.OplusTrack;
import hd.u;
import hd.v;
import hd.z;
import java.util.ArrayList;
import n8.l;

/* JADX INFO: loaded from: classes2.dex */
public final class f implements ec.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ OTAService f8113a;

    public f(OTAService oTAService) {
        this.f8113a = oTAService;
    }

    @Override // ec.e
    public final void a(float f3) {
        l.c("OTAService", "IABUpdateStateListener onUpdateFinalizing ,progress=" + f3);
        float f10 = f3 / 2.0f;
        l.c("OTAService", "need thermal delay reboot, reserve 10% progress for delay, current progress:" + f10);
        ic.f.f9938f.r(11, "update_state");
        ic.f.f9938f.n("ab_finalizing_progress_float", f10);
        if (ic.f.f9938f.c("is_local_update", false)) {
            hd.g.j(this.f8113a.f8096i).m();
        } else if (ic.f.f9938f.c("have_manually_download", false)) {
            ArrayList arrayList = dd.a.f8590a;
            if (!n8.g.h1()) {
                hd.g.j(this.f8113a.f8096i).m();
            }
        }
        IStatusObserver iStatusObserver = this.f8113a.f8098p;
        if (iStatusObserver != null) {
            try {
                iStatusObserver.abUpdateFinalizing(f10);
            } catch (RemoteException unused) {
                l.d("OTAService", "RemoteException error");
            }
        }
    }

    @Override // ec.e
    public final void b(int i9) {
        l.d("OTAService", "IABUpdateStateListener onUpdateError ,errorCode = " + i9);
        if (i9 != 60) {
            this.f8113a.x.p(this.f8113a.J);
            this.f8113a.f8105y.removeStageProtectInfo(this.f8113a.f8096i.getPackageName());
            ic.f.v().r(i9, "ab_update_error_code");
            ec.g.g(this.f8113a.f8096i, ec.a.d);
            if (ic.f.v().b("is_local_update")) {
                ic.f.v().r(16, "update_state");
                ic.f.v().r(i9, "local_update_failed_error_code");
                hd.g.j(this.f8113a.f8096i).n();
                if (this.f8113a.f8098p != null) {
                    try {
                        this.f8113a.f8098p.localUpdateFailed(i9);
                    } catch (RemoteException unused) {
                        l.d("OTAService", "RemoteException error");
                    }
                }
                ed.a.t(i9, this.f8113a.f8096i);
                dd.a.w(this.f8113a.f8096i, this.f8113a.f8097j, "", false, i9, "ABLocalUpdate", "local");
                ic.i.v().p("report_log_to_eap", true);
                this.f8113a.f8097j.execute(new z(this.f8113a.f8096i));
                return;
            }
            dd.a.a();
            ic.f.v().r(10, "update_state");
            switch (i9) {
                case -1003:
                case -1002:
                case -1001:
                    dd.a.m0();
                    break;
            }
            if (dd.a.c()) {
                l.c("OTAService", "auto retry install");
                OTAService.x(this.f8113a, true, true);
                return;
            }
            n8.g.p2(this.f8113a.f8096i, false);
            l.c("OTAService", "retry times run out, notify user");
            if (this.f8113a.f8098p != null) {
                try {
                    this.f8113a.f8098p.abUpdateError(i9);
                } catch (RemoteException unused2) {
                    l.d("OTAService", "RemoteException error");
                }
            }
            if (ic.f.v().c("have_manually_download", false) && !dd.a.W()) {
                hd.g.j(this.f8113a.f8096i).n();
            }
            ed.a.t(i9, this.f8113a.f8096i);
            dd.a.w(this.f8113a.f8096i, this.f8113a.f8097j, Settings.Global.getString(this.f8113a.f8096i.getContentResolver(), "recordOtaRecruitAid"), false, i9, "ABOTAUpdate", n8.g.G0(this.f8113a.f8096i));
            ic.i.v().p("report_log_to_eap", true);
            this.f8113a.f8097j.execute(new z(this.f8113a.f8096i));
            return;
        }
        l.c("OTAService", "not enough space error, directly call onLowMemory");
        long jN = (ic.b.e().n() * 3) / 2;
        if (jN < 524288000) {
            jN = 524288000;
        }
        long j2 = SystemProperties.getLong("persist.vendor.oplus.update_required_space", jN);
        l.c("OTAService", "origin spaceSize is: " + j2);
        long j3 = j2 + 524288000;
        l.c("OTAService", "after add 500MB spaceSize is: " + j3);
        ed.a.t(i9, this.f8113a.f8096i);
        ed.a.F(this.f8113a.f8096i, j3);
        OTAService oTAService = this.f8113a;
        oTAService.x.p(oTAService.J);
        OTAService oTAService2 = this.f8113a;
        oTAService2.f8105y.removeStageProtectInfo(oTAService2.f8096i.getPackageName());
        ec.g.g(this.f8113a.f8096i, ec.a.d);
        long jF = hd.e.f(hd.e.j());
        StringBuilder sbK = dc.a.k("IABUpdateStateListener onLowMemory ,needSpace = ", j3, ", availableSpace = ");
        sbK.append(jF);
        l.c("OTAService", sbK.toString());
        ic.f.f9938f.r(30, "update_state");
        if (ic.f.f9938f.c("is_local_update", false)) {
            ic.f.f9938f.s("ab_update_free_memory_size", j3 + ic.f.f9938f.g("local_pkg_size", -1L));
            hd.g.j(this.f8113a.f8096i).o();
        } else {
            ic.f.f9938f.s("ab_update_free_memory_size", j3);
            ArrayList arrayList = dd.a.f8590a;
            if (!n8.g.h1()) {
                hd.g.j(this.f8113a.f8096i).o();
            }
        }
        IStatusObserver iStatusObserver = this.f8113a.f8098p;
        if (iStatusObserver != null) {
            try {
                iStatusObserver.abUpdateLowMemory();
            } catch (RemoteException unused3) {
                l.d("OTAService", "RemoteException error");
            }
        }
        try {
            ic.i.f9941f.p("report_log_to_eap", true);
            OTAService oTAService3 = this.f8113a;
            oTAService3.f8097j.execute(new z(oTAService3.f8096i));
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    @Override // ec.e
    public final void c(float f3) {
        l.c("OTAService", "IABUpdateStateListener onProgressUpdated ,progress=" + f3);
        ic.f.f9938f.r(9, "update_state");
        ic.f.f9938f.n("ab_update_progress_float", f3);
        if (ic.f.f9938f.c("is_local_update", false)) {
            hd.g.j(this.f8113a.f8096i).p();
        } else if (ic.f.f9938f.c("have_manually_download", false)) {
            ArrayList arrayList = dd.a.f8590a;
            if (!n8.g.h1()) {
                hd.g.j(this.f8113a.f8096i).p();
            }
        }
        IStatusObserver iStatusObserver = this.f8113a.f8098p;
        if (iStatusObserver != null) {
            try {
                iStatusObserver.abUpdateProgress(f3);
            } catch (RemoteException unused) {
                l.d("OTAService", "RemoteException error");
            }
        }
    }

    @Override // ec.e
    public final void d(float f3) {
        l.c("OTAService", "IABUpdateStateListener onUpdateVerifying ,progress=" + f3);
        ic.f.f9938f.r(34, "update_state");
        ic.f.f9938f.n("ab_verifying_progress_float", f3);
        if (ic.f.f9938f.c("is_local_update", false)) {
            hd.g.j(this.f8113a.f8096i).q();
        } else if (ic.f.f9938f.c("have_manually_download", false)) {
            ArrayList arrayList = dd.a.f8590a;
            if (!n8.g.h1()) {
                hd.g.j(this.f8113a.f8096i).q();
            }
        }
        IStatusObserver iStatusObserver = this.f8113a.f8098p;
        if (iStatusObserver != null) {
            try {
                iStatusObserver.abUpdateVerifying(f3);
            } catch (RemoteException unused) {
                l.d("OTAService", "RemoteException error");
            }
        }
    }

    @Override // ec.e
    public final void e() {
        l.c("OTAService", "IABUpdateStateListener onUpdateSuccess");
        int i9 = v.c;
        float fB = u.f9696a.b();
        int iC = dd.a.C();
        dc.a.m(iC, "need thermal delay reboot, delay time:", "OTAService");
        for (int i10 = 1; i10 <= iC; i10++) {
            try {
                Thread.sleep(1000L);
                a((float) (((((double) i10) * 1.0d) / ((double) iC)) + 1.0d));
            } catch (InterruptedException unused) {
                l.d("OTAService", "thread interrupt exception, skip delay");
            }
        }
        long jCurrentTimeMillis = (System.currentTimeMillis() - this.f8113a.f8106z) / 1000;
        float fB2 = u.f9696a.b();
        Context context = this.f8113a.f8096i;
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put("total_time", String.valueOf(jCurrentTimeMillis));
        arrayMap.put("upgrade_type", String.valueOf(0));
        arrayMap.put("payload_temperature_before_delay", String.valueOf(fB));
        arrayMap.put("payload_temperature_success", String.valueOf(fB2));
        arrayMap.put("payload_success_delay_time", String.valueOf(iC));
        ed.a.d(arrayMap, "report payload success: ");
        ed.a.c(context, arrayMap);
        OplusTrack.getInstance("2002").onCommon(context, "ota_report", "payload_success", arrayMap);
        OTAService oTAService = this.f8113a;
        oTAService.x.p(oTAService.J);
        OTAService oTAService2 = this.f8113a;
        oTAService2.f8105y.removeStageProtectInfo(oTAService2.f8096i.getPackageName());
        ic.f.f9938f.n("ab_finalizing_progress_float", 100.0f);
        n8.g.p2(this.f8113a.f8096i, false);
        dd.a.o();
        n8.g.g2(Boolean.TRUE, this.f8113a.f8096i);
        hd.g.j(this.f8113a.f8096i).b();
        ic.f.f9938f.r(12, "update_state");
        ic.f.f9938f.p("is_enterprise_update", false);
        if (ic.f.f9938f.c("ab_update_should_auto_switch_slot", false)) {
            l.c("OTAService", "autoSwitchSlot onReceiveInstall");
            com.oplus.ota.opex.f.n(this.f8113a.f8096i);
        }
        if (ic.f.f9938f.c("is_local_update", false)) {
            n8.g.r2(1, this.f8113a.f8096i);
            new ic.h(this.f8113a.f8096i, 1).u("unknow", "ota_update_type");
            this.f8113a.I();
        } else if (!n8.g.h1()) {
            new ic.h(this.f8113a.f8096i, 1).u("ota", "ota_update_type");
            if (dd.a.e(this.f8113a.f8096i)) {
                ic.f.f9938f.u("at_night_install_entry", "install_entry");
                dd.a.l0(this.f8113a.f8096i, "at_night_install_entry");
            }
            this.f8113a.D();
        } else if (dd.a.T(this.f8113a.f8096i).booleanValue() && !(dd.a.T(this.f8113a.f8096i).booleanValue() && dd.a.c0())) {
            l.c("OTAService", "silence update ,can not update under pinLock!");
        } else if (dd.a.Y(this.f8113a.f8096i)) {
            l.c("OTAService", "silence update, we install now");
            ic.f.f9938f.u("silence_update", "install_entry");
            Intent intent = new Intent("oplus.intent.action.OTA_DELAY_AUTO_INSTALL");
            intent.setPackage("com.oplus.ota");
            this.f8113a.startService(intent);
        } else {
            l.c("OTAService", "silence update, set alarm");
            dd.a.l0(this.f8113a.f8096i, "silence_update");
        }
        IStatusObserver iStatusObserver = this.f8113a.f8098p;
        if (iStatusObserver != null) {
            try {
                iStatusObserver.abUpdateSuccess();
            } catch (RemoteException unused2) {
                l.d("OTAService", "RemoteException error");
            }
        }
        if (ic.f.f9938f.c("ab_update_power_wash", false)) {
            return;
        }
        Context context2 = this.f8113a.f8096i;
        Intent intent2 = new Intent("oplus.intent.action.OTA_VAB_PAYLOAD_SUCCESS");
        intent2.setPackage("android");
        intent2.addFlags(268435456);
        context2.sendBroadcast(intent2, "com.oplus.permission.safe.UPDATE");
    }

    @Override // ec.e
    public final void f(int i9) {
    }
}
