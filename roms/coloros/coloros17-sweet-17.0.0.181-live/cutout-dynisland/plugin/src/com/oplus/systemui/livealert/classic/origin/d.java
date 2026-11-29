package com.oplus.systemui.livealert.classic.origin;

import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.view.SurfaceControl;
import android.view.View;
import com.oplus.channel.server.ClientProxyImpl;
import com.oplus.channel.server.statistics.PullDataManager;
import com.oplus.channel.server.statistics.RequestActionData;
import com.oplus.seedling.sdk.seedling.ISeedling;
import com.oplus.seedling.sdk.seedling.SeedlingUIData;
import com.oplus.systemui.livealert.seedling.origin.AbstractC0018d;
import com.oplus.systemui.livealert.seedling.origin.F;
import com.oplus.systemui.livealert.seedling.origin.G;
import com.oplus.systemui.livealert.seedling.origin.u;
import com.oplus.systemui.livealert.seedling.origin.v;
import com.oplus.systemui.plugins.livealert.lib.EntryType;
import com.oplus.systemui.plugins.livealert.lib.ViewSize;
import com.oplus.systemui.plugins.r8.AbstractC0423o8;
import com.oplus.systemui.plugins.r8.C0036ab;
import com.oplus.systemui.plugins.r8.C0064bb;
import com.oplus.systemui.plugins.r8.C0731z9;
import com.oplus.systemui.plugins.r8.L6;
import com.oplus.systemui.plugins.r8.Ti;
import com.oplus.systemui.plugins.r8.fr;
import com.oplus.systemui.plugins.seedling.capsule.animation.C0799h;
import com.oplus.systemui.plugins.seedling.capsule.animation.C0800i;
import com.oplus.systemui.plugins.seedling.plugin.process.StatusBarAnimationData;
import com.oplus.systemui.plugins.shared.data.media.model.w;
import com.oplus.utrace.hlog.HLogUploaderTask;
import com.oplus.utrace.utils.UtilsKt;
import com.oplus.wrapper.os.Trace;
import com.oplus.wrapper.view.CompositionSamplingListener;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ThreadPoolExecutor;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import pantanal.app.Card;
import pantanal.app.SeedlingCard;
import pantanal.app.bean.CardViewInfo;
import pantanal.app.bean.Entrance;
import pantanal.app.bean.PantanalUIData;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ d(Object obj, Object obj2, Object obj3, int i) {
        this.b = i;
        this.e = obj;
        this.c = obj2;
        this.d = obj3;
    }

    /* JADX WARN: Code duplicated, block: B:183:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x0078  */
    /* JADX WARN: Instruction removed from duplicated block: B:22:0x0078, please report this as an issue */
    @Override // java.lang.Runnable
    public final void run() {
        List<Integer> sizeList;
        List<Integer> sizeList2;
        List<Integer> sizeList3;
        Object obj;
        String str;
        long jLongValue;
        int i = 0;
        switch (this.b) {
            case 0:
                e eVar = (e) this.e;
                ViewSize viewSize = (ViewSize) this.c;
                ViewSize viewSize2 = (ViewSize) this.d;
                try {
                    com.oplus.systemui.plugins.livealert.lib.l lVar = com.oplus.systemui.livealert.classic.common.c.b.i().a;
                    if (lVar != null) {
                        ContentResolver contentResolver = lVar.a.getContentResolver();
                        String strW = e.w(eVar);
                        Bundle bundle = new Bundle(eVar.k);
                        bundle.putInt("oldSize", viewSize.ordinal());
                        bundle.putInt("newSize", viewSize2.ordinal());
                        Unit unit = Unit.a;
                        contentResolver.call(strW, "onLiveAlertSizeChanged", "", bundle);
                        return;
                    }
                    return;
                } catch (IllegalArgumentException e) {
                    com.heytap.log.a.q(8, "onSizeChanged: call error: ", e.getMessage(), "EntryData", "DefaultLiveAlertDataModel");
                    return;
                }
            case 1:
                long j = Trace.TRACE_TAG_VIEW;
                com.oplus.systemui.livealert.notification.origin.d dVar = (com.oplus.systemui.livealert.notification.origin.d) this.e;
                EntryType entryType = dVar.c;
                String strW2 = com.oplus.systemui.livealert.notification.origin.d.w(dVar);
                StringBuilder sb = new StringBuilder("NotificationLADataModel-onSizeChanged ");
                sb.append(entryType);
                sb.append(" ");
                com.heytap.log.a.z(sb, dVar.n, " ", strW2, " ");
                ViewSize viewSize3 = (ViewSize) this.c;
                sb.append(viewSize3);
                sb.append(" ");
                ViewSize viewSize4 = (ViewSize) this.d;
                sb.append(viewSize4);
                Trace.traceBegin(j, sb.toString());
                try {
                    try {
                        com.oplus.systemui.plugins.livealert.lib.l lVar2 = com.oplus.systemui.livealert.notification.common.b.b.k().a;
                        if (lVar2 != null) {
                            ContentResolver contentResolver2 = lVar2.a.getContentResolver();
                            String strW3 = com.oplus.systemui.livealert.notification.origin.d.w(dVar);
                            Bundle bundle2 = new Bundle(dVar.k);
                            bundle2.putInt("oldSize", viewSize3.ordinal());
                            bundle2.putInt("newSize", viewSize4.ordinal());
                            Unit unit2 = Unit.a;
                            contentResolver2.call(strW3, "onSizeChanged", "", bundle2);
                            break;
                        }
                        Trace.traceEnd(j);
                        return;
                    } catch (IllegalArgumentException e2) {
                        com.oplus.systemui.plugins.common.util.o.j("EntryData", "NotificationLADataModel", "onSizeChanged: call error: " + e2.getMessage(), 8);
                        Trace.traceEnd(Trace.TRACE_TAG_VIEW);
                        return;
                    }
                } catch (Throwable th) {
                    Trace.traceEnd(Trace.TRACE_TAG_VIEW);
                    throw th;
                }
            case 2:
                long j2 = Trace.TRACE_TAG_VIEW;
                Trace.traceBegin(j2, "onReceiveUIData");
                SeedlingUIData seedlingUIData = ((PantanalUIData) this.d).getSeedlingUIData();
                AbstractC0018d abstractC0018d = (AbstractC0018d) this.e;
                LinkedHashMap linkedHashMap = abstractC0018d.d.b;
                v vVar = (v) this.c;
                String str2 = vVar.C;
                if (linkedHashMap.get(str2) == null || vVar.H == 3) {
                    com.oplus.systemui.plugins.common.util.o.t("Origin", "BaseDataManager", "illegal data, entrance: " + abstractC0018d.b + ", key: " + str2);
                } else {
                    abstractC0018d.f(vVar, seedlingUIData);
                }
                Trace.traceEnd(j2);
                return;
            case 3:
                String str3 = (String) this.c;
                v info = (v) this.e;
                info.t = str3;
                info.C();
                ArrayList arrayList = info.K;
                arrayList.clear();
                ArrayList arrayList2 = new ArrayList();
                CardViewInfo cardViewInfo = info.D;
                int i2 = info.a;
                if (cardViewInfo != null && (sizeList3 = cardViewInfo.getSizeList()) != null && sizeList3.contains(7) && i2 == 8) {
                    arrayList2.add(ViewSize.c);
                }
                CardViewInfo cardViewInfo2 = info.D;
                if (cardViewInfo2 != null && (sizeList2 = cardViewInfo2.getSizeList()) != null && sizeList2.contains(8)) {
                    arrayList2.add(ViewSize.d);
                }
                CardViewInfo cardViewInfo3 = info.D;
                if (cardViewInfo3 != null && (sizeList = cardViewInfo3.getSizeList()) != null && sizeList.contains(9)) {
                    arrayList2.add(ViewSize.e);
                }
                if (i2 == 16) {
                    arrayList2.add(ViewSize.c);
                    arrayList2.add(ViewSize.f);
                }
                int size = arrayList2.size();
                while (i < size) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    F f = new F(info, (ViewSize) obj2);
                    View viewF = f.f(true);
                    if (viewF != null) {
                        Card card = info.E;
                        SeedlingCard seedlingCard = card instanceof SeedlingCard ? (SeedlingCard) card : null;
                        if (seedlingCard != null) {
                            seedlingCard.setViewStatusListener(viewF, f);
                        }
                    }
                    arrayList.add(f);
                }
                com.heytap.log.config.a aVar = info.L;
                if (aVar != null) {
                    List listR0 = L6.r0(arrayList);
                    Intrinsics.checkNotNullParameter(listR0, "<set-?>");
                    aVar.d = listR0;
                }
                AbstractC0018d abstractC0018d2 = info.c;
                Intrinsics.checkNotNullParameter(info, "info");
                G g = abstractC0018d2.e;
                LinkedHashMap linkedHashMap2 = g.b;
                String str4 = info.C;
                if (linkedHashMap2.containsKey(str4) || abstractC0018d2.d.b.get(str4) == null || info.H != 1) {
                    com.oplus.systemui.plugins.common.util.o.B("Origin", "BaseDataManager", str4 + " card already exit", 8);
                } else {
                    Card card2 = info.E;
                    Object innerCard = card2 != null ? card2.getInnerCard() : null;
                    ISeedling seedling = innerCard instanceof ISeedling ? (ISeedling) innerCard : null;
                    Entrance entrance = abstractC0018d2.b;
                    if (seedling != null) {
                        Card card3 = info.E;
                        if (card3 != null) {
                            card3.onSubscribe();
                        }
                        Card card4 = info.E;
                        if (card4 != null) {
                            card4.onCreate();
                        }
                        Intrinsics.checkNotNullParameter(info, "info");
                        Intrinsics.checkNotNullParameter(seedling, "seedling");
                        com.oplus.systemui.plugins.common.track.k.g.r().j(str4, "loadFinishTime", System.currentTimeMillis());
                        info.F = seedling;
                        info.H = 2;
                        info.K();
                        com.oplus.systemui.plugins.common.util.o.t("Origin", "BaseDataManager", "onLoadFinished, key:" + str4 + ", entry:" + entrance + ", mileStone:" + info.E() + ", seedling:" + info.F + ",");
                        g.a(info);
                    } else {
                        com.oplus.systemui.plugins.common.util.o.B("Origin", "BaseDataManager", "seedling is null, entrance: " + entrance + ", key: " + str4, 8);
                    }
                }
                ((com.oplus.systemui.livealert.seedling.source.g) this.d).invoke(Boolean.TRUE);
                return;
            case 4:
                v vVar2 = (v) this.e;
                String str5 = vVar2.C;
                int i3 = vVar2.H;
                int i4 = vVar2.J;
                StringBuilder sbO = com.heytap.log.a.o("load, key:", str5, ", entry:");
                sbO.append(vVar2.d);
                sbO.append(", state: ");
                sbO.append(i3);
                sbO.append(", retryTimes: ");
                sbO.append(i4);
                com.oplus.systemui.plugins.common.util.o.t("Origin", "SeedlingDataModel", sbO.toString());
                ((Card) this.c).load((u) this.d);
                return;
            case 5:
                com.oplus.systemui.livealert.seedling.origin.l.h((com.oplus.systemui.livealert.seedling.origin.l) this.e, (v) this.c, (SeedlingUIData) this.d);
                return;
            case 6:
                ClientProxyImpl.m2requestOnce$lambda1((ClientProxyImpl) this.e, this.c, (Ref.ObjectRef) this.d);
                return;
            case 7:
                Ti ti = (Ti) this.e;
                AbstractC0423o8 abstractC0423o8 = (AbstractC0423o8) this.c;
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.d;
                ti.getClass();
                try {
                    C0064bb c0064bbN = fr.n(ti.a);
                    if (c0064bbN == null) {
                        throw new RuntimeException("EmojiCompat font provider not available on this device.");
                    }
                    C0036ab c0036ab = (C0036ab) c0064bbN.a;
                    synchronized (c0036ab.d) {
                        c0036ab.f = threadPoolExecutor;
                        break;
                    }
                    c0064bbN.a.a(new C0731z9(abstractC0423o8, threadPoolExecutor));
                    return;
                } catch (Throwable th2) {
                    abstractC0423o8.E(th2);
                    threadPoolExecutor.shutdown();
                    return;
                }
            case 8:
                PullDataManager.m13createChannelState$lambda1$lambda0((RequestActionData) this.e, (Context) this.c, (String) this.d);
                return;
            case 9:
                com.oplus.systemui.plugins.seedling.capsule.h hVar = (com.oplus.systemui.plugins.seedling.capsule.h) this.c;
                Rect rect = (Rect) this.d;
                SurfaceControl surfaceControl = (SurfaceControl) this.e;
                if (surfaceControl.isValid()) {
                    try {
                        com.oplus.systemui.plugins.common.util.o.d("Capsule", "CapsuleContainerViewController", "startSamplingListener " + hVar.D + ", " + rect + ", " + hVar.E, null, 8);
                        CompositionSamplingListener.register(hVar.J, 0, surfaceControl, rect);
                        return;
                    } catch (Exception e3) {
                        com.oplus.systemui.plugins.common.util.o.B("Capsule", "CapsuleContainerViewController", "startSamplingListener " + e3, 8);
                        return;
                    }
                }
                return;
            case 10:
                if (((C0800i) this.e).d) {
                    ((C0799h) this.c).a.notifyAnimationStart((StatusBarAnimationData) this.d);
                    return;
                }
                return;
            case SeedlingUIData.REMIND_LEVEL_STRONG_SHORT /* 11 */:
                com.oplus.systemui.plugins.livealert.lib.m mVar = ((com.oplus.systemui.plugins.seedling.data.interactor.n) this.e).a;
                StringBuilder sbO2 = com.heytap.log.a.o("notifySizeChange ", mVar.getKey(), " notifySizeChange ");
                ViewSize viewSize5 = (ViewSize) this.c;
                sbO2.append(viewSize5);
                sbO2.append(" --> ");
                ViewSize viewSize6 = (ViewSize) this.d;
                sbO2.append(viewSize6);
                com.oplus.systemui.plugins.common.util.o.d("Capsule", "CapsulesRepository", sbO2.toString(), null, 8);
                mVar.l().k(viewSize5, viewSize6);
                return;
            case SeedlingUIData.REMIND_LEVEL_STRONG_LONG /* 12 */:
                ArrayList arrayList3 = (ArrayList) this.e;
                com.oplus.systemui.plugins.seedling.data.config.g gVar = (com.oplus.systemui.plugins.seedling.data.config.g) this.c;
                Context context = (Context) this.d;
                int size2 = arrayList3.size();
                do {
                    if (i < size2) {
                        obj = arrayList3.get(i);
                        i++;
                    } else {
                        obj = null;
                    }
                    str = (String) obj;
                    if (str != null) {
                        Pair pairA = com.oplus.systemui.plugins.seedling.data.config.h.a(context, str);
                        String str6 = (String) pairA.a();
                        jLongValue = ((Number) pairA.b()).longValue();
                        com.oplus.systemui.plugins.common.util.o.d("EntryData", "RusDataManager", "savedVersion " + gVar.f + " xmlVersion " + jLongValue, null, 8);
                        if (jLongValue > gVar.f || !gVar.c(str6)) {
                            return;
                        }
                        com.oplus.systemui.plugins.seedling.data.config.n nVar = gVar.a;
                        if (nVar != null) {
                            nVar.h(gVar.c);
                        }
                        gVar.f = jLongValue;
                        return;
                    }
                    return;
                } while (!Intrinsics.areEqual((String) obj, com.oplus.systemui.plugins.common.config.a.b() ? "sys_systemui_seedling_package_config_lite" : "sys_systemui_seedling_package_config"));
                str = (String) obj;
                if (str != null) {
                    Pair pairA2 = com.oplus.systemui.plugins.seedling.data.config.h.a(context, str);
                    String str7 = (String) pairA2.a();
                    jLongValue = ((Number) pairA2.b()).longValue();
                    com.oplus.systemui.plugins.common.util.o.d("EntryData", "RusDataManager", "savedVersion " + gVar.f + " xmlVersion " + jLongValue, null, 8);
                    if (jLongValue > gVar.f) {
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case SeedlingUIData.REMIND_LEVEL_STRONG_ALWAYS /* 13 */:
                ((Ref.BooleanRef) this.e).element = true;
                Unit unit3 = Unit.a;
                ((Ref.BooleanRef) this.c).element = ((Boolean) ((w) this.d).invoke()).booleanValue();
                return;
            case 14:
                HLogUploaderTask.receiveLogFiles$lambda$16((HLogUploaderTask) this.e, (String) this.c, (Map) this.d);
                return;
            default:
                UtilsKt.submit$lambda$27((Handler) this.e, (CompletableFuture) this.c, (Callable) this.d);
                return;
        }
    }

    public /* synthetic */ d(Ref.BooleanRef booleanRef, com.oplus.systemui.plugins.seedling.notification.rule.c cVar, Ref.BooleanRef booleanRef2, w wVar) {
        this.b = 13;
        this.e = booleanRef;
        this.c = booleanRef2;
        this.d = wVar;
    }
}
