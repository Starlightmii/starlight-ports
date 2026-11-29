package pantanal.app.seedling;

import android.content.Context;
import android.os.Handler;
import android.view.View;
import com.coui.appcompat.vibrateutil.VibrateUtils;
import com.oplus.pantanal.log.common.ILog;
import com.oplus.seedling.sdk.seedling.ISeedling;
import com.oplus.seedling.sdk.seedling.SeedlingCallback;
import com.oplus.seedling.sdk.seedling.SeedlingUIData;
import com.oplus.systemui.plugins.r8.L5;
import com.oplus.systemui.plugins.r8.Oh;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import pantanal.app.CardLaunchInterceptor;
import pantanal.app.bean.CardViewInfo;
import pantanal.app.bean.CardViewInfoKt;
import pantanal.decision.ServiceInfo;

/* JADX INFO: loaded from: classes.dex */
public final class c implements SeedlingCallback {
    public final /* synthetic */ d a;

    public c(d dVar) {
        this.a = dVar;
    }

    @Override // com.oplus.seedling.sdk.seedling.SeedlingCallback
    public final void onFailed(int i, String errorMsg) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Oh oh = Oh.b;
        d dVar = this.a;
        String str = dVar.e;
        int size = dVar.n.size();
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(",startSeedling,onFailed,listener size = ");
        sb.append(size);
        sb.append(",errorCode = ");
        sb.append(i);
        ILog.DefaultImpls.e$default(oh, "SeedCardEngine", com.heytap.log.a.j(sb, " ,msg= ", errorMsg), false, null, false, 0, false, null, 252, null);
        d.a(dVar, i, errorMsg);
    }

    @Override // com.oplus.seedling.sdk.seedling.SeedlingCallback
    public final void onFirstFrame(ISeedling seedling, View view) {
        Intrinsics.checkNotNullParameter(seedling, "seedling");
        Oh oh = Oh.b;
        d dVar = this.a;
        ILog.DefaultImpls.i$default(oh, "SeedCardEngine", dVar.e + ",onFirstFrame,seedling = " + seedling + ",view = " + view, false, null, false, 0, false, null, 252, null);
        dVar.b.onFirstFrame(view);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0177  */
    /* JADX WARN: Code duplicated, block: B:33:0x017f  */
    /* JADX WARN: Code duplicated, block: B:34:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:39:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:42:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:45:0x0222  */
    /* JADX WARN: Code duplicated, block: B:48:0x0251  */
    /* JADX WARN: Code duplicated, block: B:49:0x025c  */
    /* JADX WARN: Code duplicated, block: B:51:0x0276  */
    /* JADX WARN: Code duplicated, block: B:52:0x028d  */
    /* JADX WARN: Instruction removed from duplicated block: B:33:0x017f, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:42:0x01ed, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:52:0x028d, please report this as an issue */
    @Override // com.oplus.seedling.sdk.seedling.SeedlingCallback
    public final void onLoadFinished(ISeedling seedling) {
        ServiceInfo serviceInfo;
        boolean z;
        ISeedling iSeedling;
        Intrinsics.checkNotNullParameter(seedling, "seedling");
        Oh oh = Oh.b;
        d dVar = this.a;
        ILog.DefaultImpls.i$default(oh, "SeedCardEngine", dVar.e + ",startSeedling,onLoadFinished,listener size = " + dVar.n.size() + ",isRelease = " + this.a.l + ",seedling = " + seedling + ".seedling.getCodeContext() " + seedling.getCodeContext(), false, null, false, 0, false, null, 252, null);
        if (this.a.l) {
            d dVar2 = this.a;
            StringBuilder sb = new StringBuilder();
            sb.append(dVar2.e);
            sb.append(",handleReleaseCard,");
            String strJ = com.heytap.log.a.j(sb, dVar2.g, ",startSeedling,onLoadFinished but Card isReleased,no more notify.");
            ILog.DefaultImpls.i$default(oh, "SeedCardEngine", strJ, false, null, false, 0, false, null, 252, null);
            seedling.destroy();
            Context context = com.pantanal.fundation.internal.track.a.f.i().b;
            if (context != null) {
                CardViewInfoKt.getLoadEvent(dVar2.a).o(context, strJ);
                return;
            }
            return;
        }
        CardViewInfoKt.getLoadEvent(this.a.a).a(VibrateUtils.STRENGTH_OFFSET, 60, false);
        d dVar3 = this.a;
        dVar3.q = seedling;
        dVar3.j = false;
        dVar3.k = true;
        dVar3.r = new SeedlingEngine$saveSeedlingData$1(dVar3);
        ISeedling iSeedling2 = dVar3.q;
        dVar3.s = iSeedling2 != null ? iSeedling2.getUpkVersion() : null;
        d dVar4 = this.a;
        CardLaunchInterceptor cardLaunchInterceptor = dVar4.a.getCardLaunchInterceptor();
        ILog.DefaultImpls.v$default(oh, "SeedCardEngine", dVar4.e + ",setCardLaunchInterceptor cardLaunchInterceptor=" + cardLaunchInterceptor + ",iSeedling=" + dVar4.q, false, null, false, 0, false, null, 252, null);
        if (cardLaunchInterceptor == null) {
            ILog.DefaultImpls.w$default(oh, "SeedCardEngine", com.heytap.log.a.f(dVar4.e, ",obtainDefaultView, cardLaunchInterceptor is null, not set interceptor"), false, null, false, 0, false, null, 252, null);
        } else {
            ISeedling iSeedling3 = dVar4.q;
            if (iSeedling3 != null) {
                b bVar = dVar4.c;
                String str = dVar4.g;
                L5 l5 = new L5();
                l5.a = cardLaunchInterceptor;
                l5.b = bVar;
                l5.c = str;
                iSeedling3.interceptStartActivity(l5);
            }
        }
        d dVar5 = this.a;
        byte[] bArr = dVar5.h;
        if (bArr == null) {
            if (dVar5.a.getWaitCardDataTimeOut() <= 0) {
                ILog.DefaultImpls.i$default(oh, "SeedCardEngine", dVar5.e + ",shouldNotifySuccessImmediately return true,waitCardDataTimeOut = " + dVar5.a.getWaitCardDataTimeOut(), false, null, false, 0, false, null, 252, null);
            } else {
                CardViewInfo cardViewInfo = dVar5.a;
                serviceInfo = cardViewInfo.getServiceInfo();
                if (serviceInfo == null && serviceInfo.getNeedToWaitCardData()) {
                    z = true;
                } else {
                    z = false;
                }
                ILog.DefaultImpls.i$default(oh, "SeedCardEngine", dVar5.e + ",checkCurCardNeedWaitCardData,result = " + z + ",serviceInfo = " + cardViewInfo.getServiceInfo(), false, null, false, 0, false, null, 252, null);
                if (z) {
                    ILog.DefaultImpls.i$default(oh, "SeedCardEngine", com.heytap.log.a.f(dVar5.e, ",shouldNotifySuccessImmediately go default,return false,need to wait card data,then notify success."), false, null, false, 0, false, null, 252, null);
                    if (dVar5.m) {
                        ILog.DefaultImpls.w$default(oh, "SeedCardEngine", com.heytap.log.a.f(dVar5.e, ",handleNotifyResultImmediatelyOrDelay,isWaitingCardData = true,already posted delay task,do nothing."), false, null, false, 0, false, null, 252, null);
                    } else {
                        ILog.DefaultImpls.i$default(oh, "SeedCardEngine", dVar5.e + ",handleNotifyResultImmediatelyOrDelay,startSeedling,onLoadFinished,post delay notify task,delay = " + dVar5.a.getWaitCardDataTimeOut() + " seconds.", false, null, false, 0, false, null, 252, null);
                        dVar5.m = true;
                        ((Handler) dVar5.o.getValue()).postDelayed((Runnable) dVar5.p.getValue(), ((long) dVar5.a.getWaitCardDataTimeOut()) * 1000);
                    }
                } else {
                    ILog.DefaultImpls.i$default(oh, "SeedCardEngine", dVar5.e + ",shouldNotifySuccessImmediately return true,service no need wait card data.serviceId = " + dVar5.a.getServiceId() + ",", false, null, false, 0, false, null, 252, null);
                }
            }
            String str2 = dVar5.e;
            ISeedling iSeedling4 = dVar5.q;
            ILog.DefaultImpls.v$default(oh, "SeedCardEngine", str2 + ",handleNotifyResultImmediatelyOrDelay,startSeedling,onLoadFinished,notify onSuccess,view = " + (iSeedling4 != null ? iSeedling4.getView() : null) + ".", false, null, false, 0, false, null, 252, null);
            iSeedling = dVar5.q;
            if (iSeedling != null) {
                dVar5.b.onSuccess(iSeedling.getView());
            }
        } else {
            if (!(bArr.length == 0)) {
                String str3 = dVar5.e;
                byte[] bArr2 = dVar5.h;
                ILog.DefaultImpls.i$default(oh, "SeedCardEngine", str3 + ",shouldNotifySuccessImmediately return true,data size = " + (bArr2 != null ? Integer.valueOf(bArr2.length) : null), false, null, false, 0, false, null, 252, null);
            } else if (dVar5.a.getWaitCardDataTimeOut() <= 0) {
                ILog.DefaultImpls.i$default(oh, "SeedCardEngine", dVar5.e + ",shouldNotifySuccessImmediately return true,waitCardDataTimeOut = " + dVar5.a.getWaitCardDataTimeOut(), false, null, false, 0, false, null, 252, null);
            } else {
                CardViewInfo cardViewInfo2 = dVar5.a;
                serviceInfo = cardViewInfo2.getServiceInfo();
                if (serviceInfo == null) {
                    z = false;
                } else {
                    z = false;
                }
                ILog.DefaultImpls.i$default(oh, "SeedCardEngine", dVar5.e + ",checkCurCardNeedWaitCardData,result = " + z + ",serviceInfo = " + cardViewInfo2.getServiceInfo(), false, null, false, 0, false, null, 252, null);
                if (z) {
                    ILog.DefaultImpls.i$default(oh, "SeedCardEngine", dVar5.e + ",shouldNotifySuccessImmediately return true,service no need wait card data.serviceId = " + dVar5.a.getServiceId() + ",", false, null, false, 0, false, null, 252, null);
                } else {
                    ILog.DefaultImpls.i$default(oh, "SeedCardEngine", com.heytap.log.a.f(dVar5.e, ",shouldNotifySuccessImmediately go default,return false,need to wait card data,then notify success."), false, null, false, 0, false, null, 252, null);
                    if (dVar5.m) {
                        ILog.DefaultImpls.w$default(oh, "SeedCardEngine", com.heytap.log.a.f(dVar5.e, ",handleNotifyResultImmediatelyOrDelay,isWaitingCardData = true,already posted delay task,do nothing."), false, null, false, 0, false, null, 252, null);
                    } else {
                        ILog.DefaultImpls.i$default(oh, "SeedCardEngine", dVar5.e + ",handleNotifyResultImmediatelyOrDelay,startSeedling,onLoadFinished,post delay notify task,delay = " + dVar5.a.getWaitCardDataTimeOut() + " seconds.", false, null, false, 0, false, null, 252, null);
                        dVar5.m = true;
                        ((Handler) dVar5.o.getValue()).postDelayed((Runnable) dVar5.p.getValue(), ((long) dVar5.a.getWaitCardDataTimeOut()) * 1000);
                    }
                }
            }
            String str4 = dVar5.e;
            ISeedling iSeedling5 = dVar5.q;
            if (iSeedling5 != null) {
            }
            ILog.DefaultImpls.v$default(oh, "SeedCardEngine", str4 + ",handleNotifyResultImmediatelyOrDelay,startSeedling,onLoadFinished,notify onSuccess,view = " + (iSeedling5 != null ? iSeedling5.getView() : null) + ".", false, null, false, 0, false, null, 252, null);
            iSeedling = dVar5.q;
            if (iSeedling != null) {
                dVar5.b.onSuccess(iSeedling.getView());
            }
        }
        this.a.f();
        d dVar6 = this.a;
        dVar6.getClass();
        ILog.DefaultImpls.i$default(oh, "SeedCardEngine", dVar6.e + ",executePendingTasks begin,pendingTasks size = " + dVar6.n.size(), false, null, false, 0, false, null, 252, null);
        synchronized (dVar6.n) {
            try {
                Iterator it = dVar6.n.iterator();
                while (it.hasNext()) {
                    ((Function0) it.next()).invoke();
                }
                dVar6.n.clear();
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.oplus.seedling.sdk.seedling.SeedlingCallback
    public final void onReceiveData(ISeedling iSeedling, SeedlingUIData seedlingUIData) {
        SeedlingCallback.DefaultImpls.onReceiveData(this, iSeedling, seedlingUIData);
    }

    @Override // com.oplus.seedling.sdk.seedling.SeedlingCallback
    public final void onFailed(String errorMsg) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Oh oh = Oh.b;
        d dVar = this.a;
        ILog.DefaultImpls.i$default(oh, "SeedCardEngine", com.heytap.log.a.g(dVar.e, ",startSeedling,onFailed: errorMsg = ", errorMsg), false, null, false, 0, false, null, 252, null);
        d.a(dVar, 2048, errorMsg);
    }
}
