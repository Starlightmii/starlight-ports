package androidx.appcompat.app;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.allawn.cryptography.Session;
import com.allawn.cryptography.core.CryptoCore;
import com.allawn.cryptography.entity.CryptoInitParameters;
import com.allawn.cryptography.keymanager.CertUpgradeManager;
import com.allawn.cryptography.keymanager.entity.UpgradeCertResponse;
import com.coloros.operationmanual.sdk.OperationManualHelper;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.coui.appcompat.reddot.COUIHintRedDot;
import com.coui.appcompat.reddot.COUIRedDotFrameLayout;
import com.coui.appcompat.toolbar.AppBarBlurOverlayBehavior;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.coui.appcompat.toolbar.ToolbarTextTransitionController;
import com.google.android.managementapi.oemsystemupdate.OemSystemUpdateClient;
import com.google.android.managementapi.oemsystemupdate.model.Instruction;
import com.google.android.material.appbar.COUICollapsingToolbarLayout;
import com.heytap.mspsdk.core.crash.AppCrashManager;
import com.heytap.mspsdk.executor.ThreadExecutor;
import com.heytap.mspsdk.proxy.InvokeRequest;
import com.heytap.mspsdk.proxy.PreConnectCoreInterceptor;
import com.heytap.nearx.tangramconfig.api.CheckUpdateStatus;
import com.heytap.nearx.tangramconfig.impl.InnerConfigUpdateListener;
import com.oplus.drs.track.ITrackApi;
import com.oplus.drs.track.ITrackEventCallBack;
import com.oplus.drs.track.TrackApi;
import com.oplus.drs.track.TrackConfig;
import com.oplus.drs.track.init.InitState;
import com.oplus.ota.amapi.OtaAmapiOemClientHooks;
import com.oplus.ota.strategy.StrategyReceiver;
import com.platform.usercenter.account.ams.AcIDAccountManager;
import com.platform.usercenter.account.ams.trace.AcChainManager;
import com.platform.usercenter.basic.core.mvvm.ApiResponse;
import com.platform.usercenter.basic.core.mvvm.NetworkBoundResource;
import com.platform.usercenter.basic.core.mvvm.NetworkResource;
import com.platform.usercenter.common.net.AcNetworkBase;
import com.platform.usercenter.common.util.Submitter;
import com.platform.usercenter.network.header.UcOpenIdHeaderHelper;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Result;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f484a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f485b;
    public final /* synthetic */ Object c;

    public /* synthetic */ l0(int i9, Object obj, Object obj2) {
        this.f484a = i9;
        this.c = obj;
        this.f485b = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object objM48constructorimpl;
        Instruction.InstructionType instructionTypeD;
        int i9 = 2;
        switch (this.f484a) {
            case 0:
                Runnable runnable = (Runnable) this.f485b;
                m0 m0Var = (m0) this.c;
                m0Var.getClass();
                try {
                    runnable.run();
                    return;
                } finally {
                    m0Var.a();
                }
            case 1:
                androidx.lifecycle.h this$0 = (androidx.lifecycle.h) this.c;
                kotlin.jvm.internal.j.g(this$0, "this$0");
                Runnable runnable2 = (Runnable) this.f485b;
                kotlin.jvm.internal.j.g(runnable2, "$runnable");
                if (!this$0.d.offer(runnable2)) {
                    throw new IllegalStateException("cannot enqueue any more runnables");
                }
                this$0.a();
                return;
            case 2:
                ((Session) this.c).lambda$acquire$0((AtomicInteger) this.f485b);
                return;
            case 3:
                CryptoCore.lambda$fetchByVersion$5((CertUpgradeManager) this.c, (UpgradeCertResponse) this.f485b);
                return;
            case 4:
                ((CryptoCore) this.c).lambda$getBizCertificate$2((String) this.f485b);
                return;
            case 5:
                ((CryptoCore) this.c).lambda$initCryptoResource$4((CryptoInitParameters) this.f485b);
                return;
            case 6:
                OperationManualHelper.sendEvent$lambda$7((Context) this.c, (Integer) this.f485b);
                return;
            case 7:
                com.coui.appcompat.anim.ability.g gVar = (com.coui.appcompat.anim.ability.g) this.c;
                com.coui.appcompat.anim.ability.h hVar = (com.coui.appcompat.anim.ability.h) this.f485b;
                gVar.run();
                hVar.run();
                return;
            case 8:
                COUICheckBox.a((COUICheckBox) this.c, (Drawable) this.f485b);
                return;
            case 9:
                ((AppBarBlurOverlayBehavior) this.c).lambda$scheduleDiscoverScrollTarget$2((CoordinatorLayout) this.f485b);
                return;
            case 10:
                COUIToolbar.lambda$scheduleEditModeButtonGroupSequence$5((int[]) this.c, (androidx.emoji2.text.k) this.f485b);
                return;
            case 11:
                ToolbarTextTransitionController.lambda$startCrossFade$0((int[]) this.c, (Runnable) this.f485b);
                return;
            case 12:
                ((COUICollapsingToolbarLayout) this.c).lambda$startParallelTitleExitForEditMode$4((Runnable) this.f485b);
                return;
            case 13:
                ((COUICollapsingToolbarLayout) this.c).lambda$performEditModeTransition$3((CharSequence) this.f485b);
                return;
            case 14:
                ((AppCrashManager) this.c).lambda$checkAppRecover$0((Context) this.f485b);
                return;
            case 15:
                ((ThreadExecutor) this.c).lambda$threadFactory$0((Runnable) this.f485b);
                return;
            case 16:
                ((PreConnectCoreInterceptor) this.c).lambda$startCoreActivity$0((InvokeRequest) this.f485b);
                return;
            case 17:
                InnerConfigUpdateListener.onCheckUpdateStatus$lambda$1((InnerConfigUpdateListener) this.c, (CheckUpdateStatus) this.f485b);
                return;
            case 18:
                if (((AtomicBoolean) this.c).compareAndSet(false, true)) {
                    com.oplus.drs.rom.sdk.comm.log.c.g("DRS_SDK_COMMON_DrsTrackImpl", "RT IPC timeout after %dms, fallback to batch", null, 10000L);
                    ((bf.b) this.f485b).run();
                    return;
                }
                return;
            case 19:
                com.oplus.drs.track.init.a this$1 = (com.oplus.drs.track.init.a) this.c;
                kotlin.jvm.internal.j.g(this$1, "this$0");
                TrackConfig config = (TrackConfig) this.f485b;
                kotlin.jvm.internal.j.g(config, "$config");
                AtomicReference atomicReference = com.oplus.drs.track.init.m.f7840a;
                long j2 = this$1.f7818a;
                ITrackApi iTrackApiG = com.oplus.drs.track.init.m.g(j2);
                if (iTrackApiG == null) {
                    com.oplus.drs.rom.sdk.comm.log.c.c("LazyDelegateTrackApi", "resolveRealDelegate null, skip init for appId=%s", null, Long.valueOf(j2));
                    return;
                }
                try {
                    objM48constructorimpl = Result.m48constructorimpl(Boolean.valueOf(iTrackApiG.init(config)));
                } catch (Throwable th) {
                    objM48constructorimpl = Result.m48constructorimpl(kotlin.d.a(th));
                }
                Throwable thM51exceptionOrNullimpl = Result.m51exceptionOrNullimpl(objM48constructorimpl);
                if (thM51exceptionOrNullimpl != null) {
                    com.oplus.drs.rom.sdk.comm.log.c.c("LazyDelegateTrackApi", "real.init failed, appId=%s", thM51exceptionOrNullimpl, Long.valueOf(j2));
                }
                Boolean bool = Boolean.FALSE;
                if (Result.m53isFailureimpl(objM48constructorimpl)) {
                    objM48constructorimpl = bool;
                }
                if (!((Boolean) objM48constructorimpl).booleanValue()) {
                    com.oplus.drs.rom.sdk.comm.log.c.g("LazyDelegateTrackApi", "real.init returned false, appId=%s, pending events kept cached", null, Long.valueOf(j2));
                    return;
                }
                AtomicReference atomicReference2 = com.oplus.drs.track.init.m.f7840a;
                com.oplus.drs.track.init.k kVar = new com.oplus.drs.track.init.k(j2, i9);
                if (kotlin.jvm.internal.j.b(com.oplus.drs.track.init.j.f7836a.get(), Boolean.TRUE)) {
                    kVar.run();
                    return;
                } else {
                    com.oplus.drs.track.init.j.a(kVar);
                    return;
                }
                break;
            case 20:
                com.oplus.drs.track.init.a this$2 = (com.oplus.drs.track.init.a) this.c;
                kotlin.jvm.internal.j.g(this$2, "this$0");
                sf.b callback = (sf.b) this.f485b;
                kotlin.jvm.internal.j.g(callback, "$callback");
                AtomicReference atomicReference3 = com.oplus.drs.track.init.m.f7840a;
                ITrackApi iTrackApiG2 = com.oplus.drs.track.init.m.g(this$2.f7818a);
                if (iTrackApiG2 != null) {
                    iTrackApiG2.getStdId(callback);
                    return;
                } else {
                    callback.invoke(null);
                    return;
                }
            case 21:
                Application application = (Application) this.c;
                TrackApi.StaticConfig staticConfig = (TrackApi.StaticConfig) this.f485b;
                AtomicReference atomicReference4 = com.oplus.drs.track.init.m.f7840a;
                kotlin.jvm.internal.j.g(application, "$application");
                kotlin.jvm.internal.j.g(staticConfig, "$staticConfig");
                try {
                    com.oplus.drs.track.init.m.b(application, staticConfig);
                    com.oplus.drs.track.init.m.f7840a.set(InitState.READY);
                    com.oplus.drs.rom.sdk.comm.log.c.e("TrackApiBootstrapper", "staticInit READY, cost=%sms", Long.valueOf(SystemClock.elapsedRealtime() - com.oplus.drs.track.init.m.c));
                    com.oplus.drs.track.init.m.f7841b.countDown();
                    com.oplus.drs.track.init.m.c();
                    return;
                } catch (Throwable th2) {
                    com.oplus.drs.rom.sdk.comm.log.c.c("TrackApiBootstrapper", "doHeavyStaticInit failed", th2, new Object[0]);
                    com.oplus.drs.track.init.m.f7840a.set(InitState.FAILED);
                    com.oplus.drs.track.init.m.f7841b.countDown();
                    ConcurrentLinkedDeque concurrentLinkedDeque = com.oplus.drs.track.init.g.f7829a;
                    int i10 = 0;
                    while (true) {
                        com.oplus.drs.track.init.h hVar2 = (com.oplus.drs.track.init.h) com.oplus.drs.track.init.g.f7829a.pollFirst();
                        if (hVar2 == null) {
                            if (i10 > 0) {
                                com.oplus.drs.rom.sdk.comm.log.c.g("PendingTrackBuffer", "drainAllAsFailed notified %s events", null, Integer.valueOf(i10));
                            }
                            com.oplus.drs.track.init.m.c();
                            return;
                        }
                        String str = hVar2.d;
                        String str2 = hVar2.c;
                        com.oplus.drs.track.init.g.f7830b.decrementAndGet();
                        try {
                            ITrackEventCallBack iTrackEventCallBack = hVar2.f7834f;
                            if (iTrackEventCallBack != null) {
                                iTrackEventCallBack.onTrackEvent(str2, str, false);
                            }
                            i10++;
                        } catch (Throwable th3) {
                            com.oplus.drs.rom.sdk.comm.log.c.c("PendingTrackBuffer", "failed callback throw for %s/%s", th3, str2, str);
                        }
                    }
                }
                break;
            case 22:
                AcIDAccountManager.lambda$initInMain$0((Context) this.c, (Submitter) this.f485b);
                return;
            case 23:
                AcChainManager.checkUpload$lambda$2((Context) this.c, (AcNetworkBase) this.f485b);
                return;
            case 24:
                ((NetworkBoundResource) this.c).lambda$fetchFromNetwork$5((ApiResponse) this.f485b);
                return;
            case 25:
                ((NetworkResource) this.c).lambda$fetchFromNetwork$2((ApiResponse) this.f485b);
                return;
            case 26:
                ((UcOpenIdHeaderHelper) this.c).lambda$getOpenIdHeader$0((Context) this.f485b);
                return;
            case 27:
                Context context = (Context) this.c;
                BroadcastReceiver.PendingResult pendingResult = (BroadcastReceiver.PendingResult) this.f485b;
                int i11 = StrategyReceiver.f8192a;
                try {
                    if (!ic.f.f9938f.c("is_local_update", false)) {
                        ic.h hVar3 = new ic.h(context, 0);
                        if (hVar3.c("upgrade_testing_notify_flag", false)) {
                            if (TextUtils.isEmpty((String) ic.g.f9939f.l("", "recruit_promote_recruitaid"))) {
                                hd.g.j(context).r();
                                hVar3.p("upgrade_testing_notify_flag", false);
                                if (pendingResult == null) {
                                    return;
                                }
                            } else {
                                hd.g.j(context).s();
                                hVar3.p("upgrade_testing_notify_flag", false);
                                if (pendingResult == null) {
                                    return;
                                }
                            }
                        } else if (ic.f.f9938f.c("download_flag", false)) {
                            ArrayList arrayList = dd.a.f8590a;
                            if (n8.g.h1()) {
                                n8.l.c("StrategyReceiver", "Is silence update, no need to remind user!");
                                if (pendingResult == null) {
                                    return;
                                }
                            } else {
                                if (dd.a.e(context)) {
                                    dd.a.l0(context, "at_night_install_entry");
                                }
                                if (OtaAmapiOemClientHooks.shouldRunAmapiUucHooks(context) && (instructionTypeD = fc.e.d("amapi_uuc_apply_instruction")) != null && (instructionTypeD == Instruction.InstructionType.FORCE || instructionTypeD == Instruction.InstructionType.BLOCK)) {
                                    n8.l.c("StrategyReceiver", "UUC APPLY is " + instructionTypeD + ", skip install remind");
                                } else if (dd.a.Q(context)) {
                                    if (StrategyReceiver.e(ic.f.f9938f.e(0, "key_install_remind_count"), ic.f.f9938f.e(5, "upgrade_show_install_dialog_max_count"), ic.f.f9938f.e(10, "upgrade_install_remind_max_count"), 2).equals("pop")) {
                                        StrategyReceiver.b("pop");
                                        new Handler(Looper.getMainLooper()).post(new n(context.getApplicationContext(), 3));
                                    } else {
                                        StrategyReceiver.b("notice");
                                        n8.g.M1(context);
                                    }
                                }
                            }
                        } else {
                            n8.g.r2(0, context);
                            if (pendingResult == null) {
                                return;
                            }
                        }
                        pendingResult.finish();
                        return;
                    }
                    n8.l.c("StrategyReceiver", "Local update do not allow popup dialog");
                    if (pendingResult == null) {
                        return;
                    }
                    pendingResult.finish();
                    return;
                } catch (Throwable th4) {
                    if (pendingResult != null) {
                        pendingResult.finish();
                    }
                    throw th4;
                }
            case 28:
                OtaAmapiOemClientHooks.lambda$reportCurrentUpdateControlStateToAmapi$1((Context) this.c, (OemSystemUpdateClient) this.f485b);
                return;
            default:
                int i12 = COUIRedDotFrameLayout.f4510p;
                ((COUIRedDotFrameLayout) this.c).addView((COUIHintRedDot) this.f485b);
                return;
        }
    }
}
