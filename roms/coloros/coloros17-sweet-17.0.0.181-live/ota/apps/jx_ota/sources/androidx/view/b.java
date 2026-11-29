package androidx.view;

import android.content.Context;
import android.graphics.Typeface;
import android.text.Layout;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.app.h0;
import androidx.emoji2.text.q;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.r0;
import androidx.lifecycle.y;
import androidx.window.layout.WindowLayoutInfo;
import com.allawn.cryptography.security.cert.SelfSignedCert;
import com.coui.appcompat.poplist.COUIPopupMenuRootView;
import com.coui.appcompat.progressbar.COUICompProgressIndicator;
import com.coui.appcompat.reddot.COUIRedDotFrameLayout;
import com.customer.feedback.sdk.activity.FeedbackActivity;
import com.customer.feedback.sdk.util.LogUtil;
import com.google.android.material.appbar.AppBarLayout;
import com.google.common.util.concurrent.k;
import com.heytap.nearx.tangramconfig.TangramConfigCtrl;
import com.heytap.nearx.tangramconfig.receiver.NetStateChangeReceiver;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.anim.j;
import com.oplus.anim.l;
import com.oplus.anim.n;
import com.oplus.drs.track.ITrackApi;
import com.oplus.drs.track.init.m;
import com.oplus.drs.track.internal2.autoevent.StatExceptionHandler;
import com.oplus.drs.track.internal2.common.AppLifeManager;
import com.oplus.drs.track.utils.ExceptionHandler;
import com.oplus.ota.R;
import com.oplus.ota.amapi.OtaAmapiOemClientHooks;
import com.oplus.ota.service.i;
import com.oplus.otaui.activity.ContributorsListActivity;
import com.oplus.otaui.activity.OpexUpdateActivity;
import com.oplus.otaui.view.LoadingTextView;
import com.oplus.otaui.view.MaterialLoadingView;
import com.platform.usercenter.basic.core.mvvm.NetworkBoundResource;
import feedbackf.feedbackh$feedbacka;
import ic.f;
import java.nio.MappedByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;
import k9.a;
import kd.o;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.w;
import kotlinx.coroutines.a0;
import l8.c;
import o9.e;
import u.g;
import y.h;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f332b;

    public /* synthetic */ b(Object obj, int i9) {
        this.f331a = i9;
        this.f332b = obj;
    }

    private final void a() {
        n nVar = (n) this.f332b;
        l lVar = nVar.d;
        if (lVar == null) {
            return;
        }
        Object obj = lVar.f7305a;
        if (obj != null) {
            synchronized (nVar) {
                Iterator it = new ArrayList(nVar.f7319a).iterator();
                while (it.hasNext()) {
                    ((j) it.next()).onResult(obj);
                }
            }
            return;
        }
        Throwable th = lVar.f7306b;
        synchronized (nVar) {
            ArrayList arrayList = new ArrayList(nVar.f7320b);
            if (arrayList.isEmpty()) {
                c.c("EffectiveAnimation encountered an error but no failure listener was added:", th);
                return;
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ((j) it2.next()).onResult(th);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r6v16, types: [kotlin.jvm.internal.Lambda, sf.a] */
    @Override // java.lang.Runnable
    public final void run() {
        int width = 0;
        switch (this.f331a) {
            case 0:
                ((ComponentActivity) this.f332b).invalidateOptionsMenu();
                return;
            case 1:
                h0.a((h0) this.f332b);
                return;
            case 2:
                ((n) this.f332b).b();
                return;
            case 3:
                q qVar = (q) this.f332b;
                synchronized (qVar.d) {
                    try {
                        if (qVar.f1581h == null) {
                            return;
                        }
                        try {
                            h hVarC = qVar.c();
                            int i9 = hVarC.f13634e;
                            if (i9 == 2) {
                                synchronized (qVar.d) {
                                }
                            }
                            if (i9 != 0) {
                                throw new RuntimeException("fetchFonts result is not OK. (" + i9 + ")");
                            }
                            try {
                                androidx.core.os.h.a("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                                a aVar = qVar.c;
                                Context context = qVar.f1576a;
                                aVar.getClass();
                                Typeface typefaceA = g.a(context, new h[]{hVarC}, 0);
                                MappedByteBuffer mappedByteBufferG = s4.a.G(qVar.f1576a, hVarC.f13632a);
                                if (mappedByteBufferG == null || typefaceA == null) {
                                    throw new RuntimeException("Unable to open file.");
                                }
                                try {
                                    androidx.core.os.h.a("EmojiCompat.MetadataRepo.create");
                                    cb.a aVar2 = new cb.a(typefaceA, e.N(mappedByteBufferG));
                                    androidx.core.os.h.b();
                                    androidx.core.os.h.b();
                                    synchronized (qVar.d) {
                                        try {
                                            w wVar = qVar.f1581h;
                                            if (wVar != null) {
                                                wVar.D(aVar2);
                                            }
                                        } catch (Throwable th) {
                                            throw th;
                                        }
                                        break;
                                    }
                                    qVar.b();
                                    return;
                                } catch (Throwable th2) {
                                    androidx.core.os.h.b();
                                    throw th2;
                                }
                            } catch (Throwable th3) {
                                androidx.core.os.h.b();
                                throw th3;
                            }
                            break;
                        } catch (Throwable th4) {
                            synchronized (qVar.d) {
                                try {
                                    w wVar2 = qVar.f1581h;
                                    if (wVar2 != null) {
                                        wVar2.C(th4);
                                    }
                                    qVar.b();
                                    return;
                                } catch (Throwable th5) {
                                    throw th5;
                                }
                            }
                        }
                    } catch (Throwable th6) {
                        throw th6;
                    }
                }
            case 4:
                androidx.core.util.a callback = (androidx.core.util.a) this.f332b;
                kotlin.jvm.internal.j.g(callback, "$callback");
                callback.accept(new WindowLayoutInfo(EmptyList.INSTANCE));
                return;
            case 5:
                ((SelfSignedCert) this.f332b).lambda$init$0();
                return;
            case 6:
                ((Lambda) this.f332b).mo43invoke();
                return;
            case 7:
                ((com.coui.appcompat.anim.ability.b) this.f332b).c();
                return;
            case 8:
                COUIPopupMenuRootView cOUIPopupMenuRootView = (COUIPopupMenuRootView) this.f332b;
                cOUIPopupMenuRootView.f3837s = false;
                if (cOUIPopupMenuRootView.f3829e) {
                    cOUIPopupMenuRootView.d(true);
                    return;
                }
                return;
            case 9:
                try {
                    ((AutoCloseable) this.f332b).close();
                    return;
                } catch (Exception e3) {
                    if (e3 instanceof InterruptedException) {
                        Thread.currentThread().interrupt();
                    }
                    k.f6756a.a().log(Level.WARNING, "thrown by close()", (Throwable) e3);
                    return;
                }
            case 10:
                TangramConfigCtrl.init$lambda$0((TangramConfigCtrl) this.f332b);
                return;
            case 11:
                a();
                return;
            case 12:
                com.oplus.drs.track.init.a this$0 = (com.oplus.drs.track.init.a) this.f332b;
                kotlin.jvm.internal.j.g(this$0, "this$0");
                AtomicReference atomicReference = m.f7840a;
                ITrackApi iTrackApiG = m.g(this$0.f7818a);
                if (iTrackApiG != null) {
                    iTrackApiG.flush();
                    return;
                }
                return;
            case 13:
                com.oplus.drs.rom.sdk.comm.b bVar = (com.oplus.drs.rom.sdk.comm.b) this.f332b;
                com.oplus.drs.rom.sdk.comm.log.c.e("TrackApiBootstrapper", "bgInit, de = " + a8.e.s().isDeviceProtectedStorage(), new Object[0]);
                ExceptionHandler.init();
                ExceptionHandler.addExceptionListener((AppLifeManager) AppLifeManager.f7845i.getValue());
                if (bVar.d) {
                    StatExceptionHandler.f7844a.init$obus_sdk_release();
                    return;
                }
                return;
            case 14:
                final com.oplus.drs.track.routing.remote.c this$1 = (com.oplus.drs.track.routing.remote.c) this.f332b;
                kotlin.jvm.internal.j.g(this$1, "this$0");
                try {
                    r0.f1845h.f1849f.a(new androidx.lifecycle.w() { // from class: com.oplus.drs.track.routing.remote.RemoteTrackApiImpl$registerLifecycleObserver$action$1$1
                        @Override // androidx.lifecycle.w
                        public final void onStateChanged(y yVar, Lifecycle$Event lifecycle$Event) {
                            int i10 = a.$EnumSwitchMapping$0[lifecycle$Event.ordinal()];
                            if (i10 == 1) {
                                com.oplus.drs.rom.sdk.comm.log.c.b("DRSTrackImpl", "application entry foreground", new Object[0]);
                            } else {
                                if (i10 != 2) {
                                    return;
                                }
                                com.oplus.drs.rom.sdk.comm.log.c.b("DRSTrackImpl", "app enter background, force upload.", new Object[0]);
                                c cVar = this$1;
                                a0.p(cVar.c, null, null, new RemoteTrackApiImpl$registerLifecycleObserver$action$1$1$onStateChanged$1(cVar, null), 3);
                            }
                        }
                    });
                    return;
                } catch (Throwable th7) {
                    com.oplus.drs.rom.sdk.comm.log.c.c("DRSTrackImpl", "registerLifecycleObserver failed", th7, new Object[0]);
                    return;
                }
            case 15:
                i iVar = (i) this.f332b;
                iVar.getClass();
                try {
                    f.f9938f.s("receiver_new_version_global_time_ms", com.oplus.ota.downloader.util.b.p(iVar.f8116a.f8096i));
                    break;
                } catch (Throwable th8) {
                    n8.l.i("OTAService", "MSG_OTA_HAS_UPDATE global ts: " + th8);
                }
                OtaAmapiOemClientHooks.onNewVersionDiscovered(iVar.f8116a.f8096i);
                return;
            case 16:
                ((NetworkBoundResource) this.f332b).lambda$fetchFromNetwork$4();
                return;
            case 17:
                OtaAmapiOemClientHooks.lambda$onOtaAborted$6((String) this.f332b);
                return;
            case 18:
                int i10 = COUIRedDotFrameLayout.f4510p;
                ((COUIRedDotFrameLayout) this.f332b).requestLayout();
                return;
            case 19:
                TextView textView = (TextView) this.f332b;
                if (textView.getLineCount() == 1) {
                    textView.setGravity(17);
                    return;
                }
                return;
            case 20:
                ((FeedbackActivity) this.f332b).backEvent();
                return;
            case 21:
                ((FeedbackActivity.feedbackf) this.f332b).feedbacka();
                return;
            case 22:
                ((feedbackh$feedbacka) this.f332b).invoke(p000if.g.f9967a);
                return;
            case 23:
                ((ContributorsListActivity) this.f332b).L.setVisibility(8);
                return;
            case 24:
                int i11 = OpexUpdateActivity.V;
                OpexUpdateActivity opexUpdateActivity = (OpexUpdateActivity) this.f332b;
                e eVarK0 = opexUpdateActivity.k0();
                if (eVarK0 != null) {
                    eVarK0.i0();
                }
                opexUpdateActivity.v0();
                return;
            case 25:
                StringBuilder sb2 = new StringBuilder("backEvent: listener=");
                jf.e eVar = (jf.e) this.f332b;
                sb2.append(eVar.d);
                LogUtil.d("FeedbackDialog", sb2.toString());
                jf.b bVar2 = eVar.d;
                if (bVar2 != null) {
                    bVar2.feedbacka();
                    return;
                }
                return;
            case 26:
                o oVar = (o) this.f332b;
                AppBarLayout appBarLayout = (AppBarLayout) oVar.f10834j0.findViewById(R.id.app_barLayout);
                FrameLayout frameLayout = (FrameLayout) oVar.f10834j0.findViewById(android.R.id.list_container);
                if (appBarLayout == null || frameLayout == null || oVar.f10833i0 == null) {
                    return;
                }
                int measuredHeight = appBarLayout.getMeasuredHeight();
                p.e eVar2 = (p.e) frameLayout.getLayoutParams();
                ((ViewGroup.MarginLayoutParams) eVar2).topMargin = measuredHeight;
                ((ViewGroup.MarginLayoutParams) eVar2).bottomMargin = n8.g.E(oVar.f10833i0, n8.g.e0(oVar.f10833i0));
                frameLayout.setLayoutParams(eVar2);
                return;
            case 27:
                LoadingTextView loadingTextView = (LoadingTextView) this.f332b;
                ViewGroup.LayoutParams layoutParams = loadingTextView.d.getLayoutParams();
                if (layoutParams == null || !(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                    return;
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.bottomMargin = Math.round((loadingTextView.c.getLineHeight() - n8.g.E(loadingTextView.f8304b, 14)) / 2.0f);
                TextView textView2 = loadingTextView.c;
                if (textView2.getLayout() != null) {
                    Layout layout = textView2.getLayout();
                    width = (int) layout.getPrimaryHorizontal(layout.getLineEnd(layout.getLineCount() - 1));
                }
                if (n8.g.w1(loadingTextView.f8304b) && width <= 0) {
                    width = loadingTextView.c.getWidth();
                }
                marginLayoutParams.setMarginStart(width - n8.g.E(loadingTextView.f8304b, 14));
                loadingTextView.d.setLayoutParams(marginLayoutParams);
                return;
            case 28:
                int i12 = MaterialLoadingView.f8305s;
                EffectiveAnimationView animationView = ((COUICompProgressIndicator) this.f332b).getAnimationView();
                if (animationView != null) {
                    animationView.setRepeatCount(-1);
                    return;
                }
                return;
            default:
                NetStateChangeReceiver.checkRunnable$lambda$0((NetStateChangeReceiver) this.f332b);
                return;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ b(sf.a aVar) {
        this.f331a = 6;
        this.f332b = (Lambda) aVar;
    }
}
