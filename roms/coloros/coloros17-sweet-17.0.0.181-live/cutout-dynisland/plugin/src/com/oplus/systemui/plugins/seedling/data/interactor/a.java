package com.oplus.systemui.plugins.seedling.data.interactor;

import android.content.Context;
import android.os.Bundle;
import android.os.Process;
import android.provider.Settings;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.oplus.seedling.sdk.seedling.SeedlingUIData;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.r8.C0388n1;
import com.oplus.systemui.plugins.r8.D7;
import com.oplus.systemui.plugins.seedling.plugin.ContextHandler;
import com.oplus.systemui.plugins.seedling.plugin.process.CallHandler;
import com.oplus.systemui.plugins.seedling.state.u;
import com.oplus.systemui.plugins.shared.template.component.media.view.LiveAlertTextView;
import com.oplus.systemui.plugins.shared.template.component.media.view.OplusLottieAnimationView;
import com.oplus.systemui.plugins.shared.template.component.media.view.y;
import com.oplus.systemui.plugins.shared.template.component.model.ProgressModel$TrackPosition;
import com.oplus.systemui.plugins.shared.template.component.view.CustomLottieView;
import com.oplus.systemui.plugins.shared.template.component.view.CustomProgressBarView;
import com.oplus.systemui.plugins.shared.template.component.view.ProgressBarSubView;
import com.oplus.systemui.plugins.shared.template.section.media.e1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.PriorityBlockingQueue;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ a(int i, Object obj) {
        this.b = i;
        this.c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        switch (this.b) {
            case 0:
                StringBuilder sb = new StringBuilder("total list changed, notify liveAlert pkg list: ");
                LinkedHashSet linkedHashSet = (LinkedHashSet) this.c;
                sb.append(linkedHashSet);
                com.oplus.systemui.plugins.common.util.o.t("Origin", "LiveAlertInteractorImpl", sb.toString());
                com.oplus.systemui.plugins.baseservice.launcher.a aVar = (com.oplus.systemui.plugins.baseservice.launcher.a) com.heytap.log.strategy.f.r(com.oplus.systemui.plugins.baseservice.launcher.a.class);
                Bundle bundle = new Bundle();
                bundle.putStringArrayList("liveAlertPkgList", new ArrayList<>(linkedHashSet));
                ((com.oplus.systemui.plugins.baseservice.launcher.c) aVar).getClass();
                Intrinsics.checkNotNullParameter(bundle, "bundle");
                CallHandler.Companion.getInstance().notifyCapsuleChange(bundle);
                return;
            case 1:
                boolean zC = com.oplus.systemui.plugins.seedling.state.q.i.D().c();
                Iterator it = ((m) this.c).h.entrySet().iterator();
                while (it.hasNext()) {
                    Iterator it2 = ((List) ((Map.Entry) it.next()).getValue()).iterator();
                    while (it2.hasNext()) {
                        List<Object> listJ = ((com.oplus.systemui.plugins.livealert.lib.m) it2.next()).j();
                        if (listJ != null) {
                            for (Object obj : listJ) {
                                com.oplus.systemui.plugins.livealert.lib.a aVar2 = obj instanceof com.oplus.systemui.plugins.livealert.lib.a ? (com.oplus.systemui.plugins.livealert.lib.a) obj : null;
                                if (aVar2 != null) {
                                    aVar2.z(zC);
                                }
                            }
                        }
                    }
                }
                return;
            case 2:
                Process.setThreadPriority(-19);
                Runnable runnable = (Runnable) this.c;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 3:
                com.heytap.log.collect.auto.d dVar = (com.heytap.log.collect.auto.d) this.c;
                if (((PriorityBlockingQueue) dVar.d).size() > 0) {
                    ((Runnable) ((PriorityBlockingQueue) dVar.d).take()).run();
                    return;
                }
                return;
            case 4:
                com.oplus.systemui.plugins.seedling.engine.utils.a aVar3 = (com.oplus.systemui.plugins.seedling.engine.utils.a) this.c;
                if (aVar3.d.compareAndSet(0, 2)) {
                    synchronized (aVar3) {
                        com.oplus.systemui.plugins.common.util.n.a.removeCallbacks(aVar3.e);
                    }
                    Function1 function1 = aVar3.c;
                    if (function1 != null) {
                        function1.invoke(aVar3);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                com.oplus.systemui.plugins.seedling.notification.surface.viewholder.d.c((com.oplus.systemui.plugins.seedling.notification.surface.viewholder.d) this.c);
                return;
            case 6:
                Context sysUiCtx = ContextHandler.Companion.getInstance().getSysUiCtx();
                if (sysUiCtx != null) {
                    String string = ((u) this.c).b.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    com.oplus.systemui.plugins.common.util.o.t("Base", "WindowController", "updateJson " + string);
                    Settings.Global.putString(sysUiCtx.getContentResolver(), "statusbar_input_transfer", string);
                    return;
                }
                return;
            case 7:
                com.oplus.systemui.plugins.seedling.statemachine.event.a aVar4 = ((com.oplus.systemui.plugins.seedling.statemachine.event.c) this.c).f;
                if (aVar4 != null) {
                    aVar4.a();
                    return;
                }
                return;
            case 8:
                ((LiveAlertTextView) this.c).a();
                return;
            case 9:
                OplusLottieAnimationView.setImageDrawable$lambda$0((OplusLottieAnimationView) this.c);
                return;
            case 10:
                y yVar = (y) this.c;
                if (!yVar.d || yVar.g) {
                    return;
                }
                yVar.g = true;
                yVar.a.performLongClick();
                return;
            case SeedlingUIData.REMIND_LEVEL_STRONG_SHORT /* 11 */:
                ((CustomLottieView) this.c).a();
                return;
            case SeedlingUIData.REMIND_LEVEL_STRONG_LONG /* 12 */:
                int i2 = ProgressBarSubView.Q;
                ((ProgressBarSubView) this.c).i();
                return;
            case SeedlingUIData.REMIND_LEVEL_STRONG_ALWAYS /* 13 */:
                C0388n1 c0388n1 = (C0388n1) this.c;
                if (((CustomLottieView) c0388n1.d).getVisibility() == 0) {
                    CustomProgressBarView customProgressBarView = (CustomProgressBarView) c0388n1.a;
                    if (customProgressBarView.isAttachedToWindow()) {
                        ProgressBarSubView progressBarSubView = (ProgressBarSubView) c0388n1.c;
                        if (progressBarSubView.getMeasuredHeight() == 0) {
                            c0388n1.o();
                            return;
                        }
                        int dimensionPixelSize = customProgressBarView.getResources().getDimensionPixelSize(R.dimen.notification_progress_tracker_height);
                        com.oplus.systemui.plugins.shared.template.component.view.progressBar.l progressBandLayout = progressBarSubView.getProgressBandLayout();
                        int iOrdinal = ((ProgressModel$TrackPosition) c0388n1.e).ordinal();
                        if (iOrdinal == 0) {
                            i = progressBandLayout.a - dimensionPixelSize;
                        } else {
                            if (iOrdinal != 1) {
                                throw new NoWhenBranchMatchedException();
                            }
                            i = ((progressBandLayout.b - dimensionPixelSize) / 2) + progressBandLayout.a;
                        }
                        int i3 = i < 0 ? 0 : i;
                        D7 d7 = new D7();
                        ConstraintLayout constraintLayout = (ConstraintLayout) c0388n1.b;
                        d7.e(constraintLayout);
                        d7.f(progressBarSubView.getId(), 3, 0, 3);
                        d7.f(progressBarSubView.getId(), 4, 0, 4);
                        CustomLottieView customLottieView = (CustomLottieView) c0388n1.d;
                        d7.d(customLottieView.getId(), 3);
                        d7.d(customLottieView.getId(), 4);
                        d7.g(customLottieView.getId(), 3, 0, 3, i3);
                        d7.a(constraintLayout);
                        customLottieView.setTranslationY(i - i3);
                        return;
                    }
                    return;
                }
                return;
            default:
                com.oplus.systemui.plugins.common.util.o.d("Template", "MediaPlayerMultiCardPage", "settlingReset timeout, resetItemTransform", null, 8);
                ((e1) this.c).t();
                return;
        }
    }
}
