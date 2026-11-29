package com.coloros.operationmanual.sdk;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.util.Log;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.r0;
import androidx.lifecycle.w;
import androidx.lifecycle.y;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver;
import com.oplus.drs.track.init.m;
import com.oplus.drs.track.internal2.common.AppLifeManager;
import com.oplus.ota.OTAApplication;
import com.oplus.ota.amapi.OtaAmapiOemClientHooks;
import com.oplus.ota.enterprise.EnterpriseJobService;
import com.oplus.ota.strategy.ConnectivityJobService;
import hg.k;
import java.util.ArrayList;
import n8.g;
import n8.l;
import pb.a;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3080a;

    public /* synthetic */ b(int i9) {
        this.f3080a = i9;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00aa  */
    @Override // java.lang.Runnable
    public final void run() {
        ComponentName service;
        ComponentName service2;
        switch (this.f3080a) {
            case 0:
                OperationManualHelper.unbindRunnable$lambda$0();
                break;
            case 1:
                ((AppLifeManager) AppLifeManager.f7845i.getValue()).ensureColdStartCompensation();
                break;
            case 2:
                m.c();
                break;
            case 3:
                OTAApplication oTAApplication = OTAApplication.f7930i;
                if (!g.A1(oTAApplication)) {
                    g.Q2(oTAApplication);
                }
                OTAApplication oTAApplication2 = OTAApplication.f7930i;
                ArrayList arrayList = dd.a.f8590a;
                ComponentName componentName = new ComponentName(oTAApplication2.getPackageName(), ConnectivityJobService.class.getName());
                JobInfo pendingJob = ((JobScheduler) oTAApplication2.getSystemService("jobscheduler")).getPendingJob(20190905);
                if (pendingJob != null) {
                    l.c("OTAStrategy", "job id is " + pendingJob.getId() + ",job persisted is " + pendingJob.isPersisted());
                    if (pendingJob.getId() != 20190905 || pendingJob.isPersisted() || (service2 = pendingJob.getService()) == null || !service2.getClassName().equals(componentName.getClassName())) {
                        dd.a.g0(oTAApplication2);
                    } else {
                        l.c("OTAStrategy", "job 20190905 already exists");
                    }
                } else {
                    dd.a.g0(oTAApplication2);
                }
                if (g.B1()) {
                    dd.a.D(OTAApplication.f7930i);
                }
                if (OTAApplication.f7930i.getPackageManager().hasSystemFeature("customize.version.my_company")) {
                    OTAApplication oTAApplication3 = OTAApplication.f7930i;
                    ComponentName componentName2 = new ComponentName(oTAApplication3.getPackageName(), EnterpriseJobService.class.getName());
                    JobInfo pendingJob2 = ((JobScheduler) oTAApplication3.getSystemService("jobscheduler")).getPendingJob(20200628);
                    if (pendingJob2 != null) {
                        l.c("EnterpriseOTAStrategy", "job id is " + pendingJob2.getId() + ",job persisted is " + pendingJob2.isPersisted());
                        if (pendingJob2.getId() == 20200628 && !pendingJob2.isPersisted() && (service = pendingJob2.getService()) != null && service.getClassName().equals(componentName2.getClassName())) {
                            l.c("EnterpriseOTAStrategy", "job 20200628 already exists");
                        }
                    }
                    k.I(oTAApplication3);
                }
                break;
            case 4:
                OtaAmapiOemClientHooks.lambda$onDownloadFinishedSuccess$4();
                break;
            case 5:
                if (l.f11878b) {
                    hd.b.d();
                }
                break;
            case 6:
                if (l.f11878b) {
                    hd.b.d();
                }
                break;
            case 7:
                try {
                    r0.f1845h.f1849f.a(new w() { // from class: com.oplus.drs.track.routing.direct.DirectTrackApiImpl$registerLifecycleObserver$action$1$1
                        @Override // androidx.lifecycle.w
                        public final void onStateChanged(y yVar, Lifecycle$Event lifecycle$Event) {
                            int i9 = a.$EnumSwitchMapping$0[lifecycle$Event.ordinal()];
                            if (i9 == 1) {
                                Log.d("DirectTrackApiImpl", "application entry foreground");
                            } else {
                                if (i9 != 2) {
                                    return;
                                }
                                Log.d("DirectTrackApiImpl", "app enter background");
                            }
                        }
                    });
                } catch (Throwable th) {
                    Log.e("DirectTrackApiImpl", "registerLifecycleObserver failed", th);
                    return;
                }
                break;
            default:
                int i9 = AlarmManagerSchedulerBroadcastReceiver.f4940a;
                break;
        }
    }
}
