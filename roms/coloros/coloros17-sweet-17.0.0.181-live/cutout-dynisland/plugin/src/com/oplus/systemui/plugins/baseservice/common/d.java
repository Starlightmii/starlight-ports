package com.oplus.systemui.plugins.baseservice.common;

import android.animation.ValueAnimator;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.android.systemui.plugins.statusbar.SeedlingPlugin;
import com.google.gson.internal.LinkedTreeMap;
import com.heytap.log.uploader.j;
import com.oplus.pantanal.log.common.ILog;
import com.oplus.pantanal.log.printer.IPrinter;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.livealert.lib.ViewSize;
import com.oplus.systemui.plugins.livealert.lib.k;
import com.oplus.systemui.plugins.r8.C0372md;
import com.oplus.systemui.plugins.r8.C0400nd;
import com.oplus.systemui.plugins.r8.C0428od;
import com.oplus.systemui.plugins.r8.O3;
import com.oplus.systemui.plugins.r8.Pa;
import com.oplus.systemui.plugins.r8.Qa;
import com.oplus.systemui.plugins.r8.Ra;
import com.oplus.systemui.plugins.r8.Tb;
import com.oplus.systemui.plugins.seedling.animatorscenes.M;
import com.oplus.systemui.plugins.seedling.capsule.animation.C0793b;
import com.oplus.systemui.plugins.seedling.capsule.animation.C0803l;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleContainer;
import com.oplus.systemui.plugins.seedling.card.ui.model.n;
import com.oplus.systemui.plugins.seedling.card.ui.view.CardView;
import com.oplus.systemui.plugins.seedling.card.ui.view.InstantContainer;
import com.oplus.systemui.plugins.seedling.common.transition.r;
import com.oplus.systemui.plugins.seedling.plugin.process.ChangeListenerManager;
import com.oplus.systemui.plugins.seedling.plugin.process.HiddenStatusIconManager;
import com.oplus.systemui.plugins.shared.template.component.view.CustomLottieView;
import com.oplus.systemui.plugins.shared.template.component.view.CustomProgressBarView;
import com.oplus.systemui.plugins.shared.template.component.view.h;
import com.oplus.systemui.plugins.shared.template.component.view.l;
import com.oplus.systemui.plugins.shared.template.page.entity.i;
import com.oplus.systemui.plugins.shared.template.section.media.C0912p;
import com.oplus.systemui.plugins.shared.template.section.media.J0;
import com.oplus.systemui.plugins.shared.template.section.media.Y0;
import com.oplus.wrapper.os.Trace;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class d implements ILog, j, com.oplus.systemui.plugins.shared.api.b, com.oplus.systemui.plugins.livealert.lib.j, com.oplus.systemui.plugins.seedling.capsule.ui.view.d, k, com.oplus.systemui.plugins.seedling.card.ui.view.touch.a, l, h, Qa, com.oplus.systemui.plugins.shared.template.action.a {
    public final /* synthetic */ int b;
    public Object c;

    public /* synthetic */ d(int i, Object obj) {
        this.b = i;
        this.c = obj;
    }

    public static String F(com.heytap.log.collect.c cVar) {
        String str;
        long j;
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(cVar.b)) {
            sb.append(cVar.b);
            sb.append("|");
        }
        StringBuilder sb2 = new StringBuilder();
        HashMap map = cVar.e;
        if (map != null) {
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                String string = null;
                try {
                    str = (String) entry.getKey();
                    try {
                        string = (String) entry.getValue();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    str = null;
                }
                if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(string)) {
                    long j2 = 0;
                    if ("RAMSize".equals(str)) {
                        StringBuilder sb3 = new StringBuilder();
                        try {
                            j = Long.parseLong(string);
                        } catch (Throwable unused3) {
                            j = 0;
                        }
                        sb3.append(new DecimalFormat("##.##").format(j / 1048576.0f));
                        sb3.append("GB");
                        string = sb3.toString();
                    }
                    if ("InternalFreeSpace".equals(str)) {
                        StringBuilder sb4 = new StringBuilder();
                        try {
                            j2 = Long.parseLong(string);
                        } catch (Throwable unused4) {
                        }
                        sb4.append(new DecimalFormat("##.##").format(j2 / 1048576.0f));
                        sb4.append("GB");
                        string = sb4.toString();
                    }
                    sb2.append(str);
                    sb2.append(":");
                    sb2.append(string);
                    if (it.hasNext()) {
                        sb2.append(", ");
                    }
                }
            }
            sb2.append("|");
        }
        sb.append(sb2.toString());
        sb.append((Object) cVar.a);
        return sb.toString();
    }

    public void B(com.heytap.log.collect.c cVar, int i) {
        com.heytap.log.appender.a aVar;
        if (cVar == null || (aVar = (com.heytap.log.appender.a) this.c) == null || cVar.a == null) {
            return;
        }
        aVar.j(cVar.d, F(cVar), cVar.c, i);
    }

    public void C(Bundle bundle, String event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        i iVar = ((Y0) this.c).b;
        if (iVar != null) {
            iVar.h(bundle, event);
        }
    }

    public String D(byte b, String str, String str2) {
        C0400nd c0400nd = new C0400nd();
        LinkedTreeMap linkedTreeMap = c0400nd.b;
        try {
            String strJ = com.heytap.log.util.a.j(com.heytap.log.util.a.e);
            Object c0428od = C0372md.b;
            linkedTreeMap.put("m", str2 == null ? c0428od : new C0428od(str2));
            linkedTreeMap.put("t", str == null ? c0428od : new C0428od(str));
            linkedTreeMap.put("l", new C0428od(Byte.valueOf(b)));
            if (strJ != null) {
                c0428od = new C0428od(strJ);
            }
            linkedTreeMap.put("p", c0428od);
            linkedTreeMap.put("pid", new C0428od(Integer.valueOf(Process.myPid())));
            return ((Tb) this.c).i(c0400nd);
        } catch (Exception e) {
            Log.e("SimpleLogFormatter", "format : " + e);
            return "";
        }
    }

    public ValueAnimator E(Pa fromState, Pa toState, C0793b properties) {
        Intrinsics.checkNotNullParameter(fromState, "fromState");
        Intrinsics.checkNotNullParameter(toState, "toState");
        Intrinsics.checkNotNullParameter(properties, "properties");
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(properties.a);
        valueAnimatorOfFloat.setDuration(properties.b);
        valueAnimatorOfFloat.setStartDelay(properties.c);
        valueAnimatorOfFloat.addListener(new M(fromState, this, toState, 6));
        valueAnimatorOfFloat.addUpdateListener(new C0803l(this, fromState, toState, 2));
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        return valueAnimatorOfFloat;
    }

    public void G(int i, String str, String str2, boolean z, String str3, boolean z2, int i2, boolean z3, Throwable th) {
        Iterator it = ((CopyOnWriteArraySet) this.c).iterator();
        while (it.hasNext()) {
            ((IPrinter) it.next()).println(i, str, str2, z, str3, z2, i2, z3, th);
        }
    }

    public void H(float f) {
        CustomProgressBarView customProgressBarView = (CustomProgressBarView) this.c;
        CustomLottieView customLottieView = customProgressBarView.c;
        if (customLottieView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("trackerIcon");
            customLottieView = null;
        }
        customLottieView.setTranslationX(f);
        l lVar = customProgressBarView.k;
        if (lVar != null) {
            ((d) lVar).H(f);
        }
    }

    public void I(com.oplus.systemui.plugins.seedling.capsule.ui.model.f uiState) {
        Intrinsics.checkNotNullParameter(uiState, "uiState");
        o.d("Capsule", "CapsuleContainer", String.valueOf(uiState), null, 8);
        int i = CapsuleContainer.y;
        ((CapsuleContainer) this.c).h(uiState, false);
    }

    public void J(n newUiState) {
        Intrinsics.checkNotNullParameter(newUiState, "newUiState");
        InstantContainer instantContainer = (InstantContainer) this.c;
        o.d("CapsuleCard", "InstantContainer", "onUiStateChanged: " + newUiState + " " + instantContainer.n, null, 8);
        instantContainer.setOldUiState(instantContainer.n);
        instantContainer.setUiState(newUiState);
    }

    @Override // com.oplus.systemui.plugins.seedling.card.ui.view.touch.a
    public void b(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // com.oplus.systemui.plugins.seedling.capsule.ui.view.d
    public void c(MotionEvent event) {
        if (event != null) {
            com.oplus.systemui.plugins.seedling.capsule.i iVarU = com.oplus.systemui.plugins.seedling.capsule.i.e.u(((com.oplus.systemui.plugins.seedling.capsule.n) this.c).K);
            Intrinsics.checkNotNullParameter(event, "event");
            long j = Trace.TRACE_TAG_VIEW;
            Trace.traceBegin(j, "dispatch to Stub: " + event);
            SeedlingPlugin.IStub iStub = iVarU.b;
            if (iStub != null) {
                iStub.dispatchEvent(event);
            }
            Trace.traceEnd(j);
        }
    }

    @Override // com.oplus.pantanal.log.common.ILog
    public void d(String tag, String msg, boolean z, String sensitiveMsg, boolean z2, int i, boolean z3, Throwable th) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(sensitiveMsg, "sensitiveMsg");
        G(3, tag, msg, z, sensitiveMsg, z2, i, z3, th);
    }

    @Override // com.oplus.pantanal.log.common.ILog
    public void e(String tag, String msg, boolean z, String sensitiveMsg, boolean z2, int i, boolean z3, Throwable th) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(sensitiveMsg, "sensitiveMsg");
        G(6, tag, msg, z, sensitiveMsg, z2, i, z3, th);
    }

    @Override // com.oplus.systemui.plugins.shared.template.action.a
    public boolean f(PendingIntent pi) {
        boolean zAreEqual;
        com.oplus.systemui.plugins.shared.template.wrapper.impl.k kVar = (com.oplus.systemui.plugins.shared.template.wrapper.impl.k) this.c;
        Intrinsics.checkNotNullParameter(pi, "pi");
        try {
            Trace.traceBegin(Trace.TRACE_TAG_VIEW, "NormalCapsuleWrapper pendingIntentStart");
            com.oplus.systemui.plugins.shared.template.page.entity.g gVar = kVar.g;
            if (gVar == null || gVar.d() == null) {
                zAreEqual = false;
            } else {
                com.heytap.log.collect.auto.d dVar = kVar.h;
                zAreEqual = Intrinsics.areEqual(dVar != null ? Boolean.valueOf(dVar.G(kVar.j, pi)) : null, Boolean.TRUE);
            }
            return zAreEqual;
        } finally {
            Trace.traceEnd(Trace.TRACE_TAG_VIEW);
        }
    }

    @Override // com.oplus.systemui.plugins.seedling.card.ui.view.touch.a
    public void g(View view, MotionEvent mv) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(mv, "mv");
    }

    @Override // com.oplus.systemui.plugins.seedling.card.ui.view.touch.a
    public void h(View view) {
        View contentView;
        Intrinsics.checkNotNullParameter(view, "view");
        CardView cardView = view instanceof CardView ? (CardView) view : null;
        if (cardView == null || (contentView = cardView.getContentView()) == null) {
            return;
        }
        com.oplus.systemui.plugins.seedling.card.ui.adapter.d dVar = (com.oplus.systemui.plugins.seedling.card.ui.adapter.d) this.c;
        com.oplus.systemui.plugins.seedling.card.ui.model.o oVar = (com.oplus.systemui.plugins.seedling.card.ui.model.o) dVar.c.get(contentView);
        if (oVar != null) {
            com.oplus.systemui.plugins.seedling.card.ui.model.c cVar = new com.oplus.systemui.plugins.seedling.card.ui.model.c(oVar);
            com.oplus.systemui.plugins.seedling.card.ui.viewmodel.h hVar = dVar.e;
            if (hVar != null) {
                hVar.f(cVar);
            }
        }
    }

    @Override // com.oplus.systemui.plugins.seedling.card.ui.view.touch.a
    public void i(View view, MotionEvent mv) {
        View contentView;
        com.oplus.systemui.plugins.seedling.card.ui.model.o oVar;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(mv, "mv");
        com.oplus.systemui.plugins.seedling.card.ui.adapter.d dVar = (com.oplus.systemui.plugins.seedling.card.ui.adapter.d) this.c;
        if (com.oplus.systemui.plugins.seedling.card.ui.adapter.d.a(dVar, view)) {
            O3 o3B = com.oplus.systemui.plugins.seedling.card.ui.adapter.d.b(dVar, view);
            if (o3B != null) {
                o3B.a(mv);
            }
            CardView cardView = view instanceof CardView ? (CardView) view : null;
            if (cardView == null || (contentView = cardView.getContentView()) == null || (oVar = (com.oplus.systemui.plugins.seedling.card.ui.model.o) dVar.c.get(contentView)) == null) {
                return;
            }
            com.oplus.systemui.plugins.seedling.card.ui.model.a aVar = new com.oplus.systemui.plugins.seedling.card.ui.model.a(oVar);
            com.oplus.systemui.plugins.seedling.card.ui.viewmodel.h hVar = dVar.e;
            if (hVar != null) {
                hVar.g(aVar);
            }
        }
    }

    @Override // com.oplus.systemui.plugins.seedling.card.ui.view.touch.a
    public void j(View view) {
        View contentView;
        com.oplus.systemui.plugins.seedling.card.ui.model.o oVar;
        Intrinsics.checkNotNullParameter(view, "view");
        com.oplus.systemui.plugins.seedling.card.ui.adapter.d dVar = (com.oplus.systemui.plugins.seedling.card.ui.adapter.d) this.c;
        if (com.oplus.systemui.plugins.seedling.card.ui.adapter.d.a(dVar, view)) {
            O3 o3B = com.oplus.systemui.plugins.seedling.card.ui.adapter.d.b(dVar, view);
            if (o3B != null) {
                o3B.b();
            }
            CardView cardView = view instanceof CardView ? (CardView) view : null;
            if (cardView == null || (contentView = cardView.getContentView()) == null || (oVar = (com.oplus.systemui.plugins.seedling.card.ui.model.o) dVar.c.get(contentView)) == null) {
                return;
            }
            com.oplus.systemui.plugins.seedling.card.ui.model.b bVar = new com.oplus.systemui.plugins.seedling.card.ui.model.b(oVar);
            com.oplus.systemui.plugins.seedling.card.ui.viewmodel.h hVar = dVar.e;
            if (hVar != null) {
                hVar.g(bVar);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [com.oplus.systemui.plugins.r8.ge, java.lang.Object] */
    @Override // com.oplus.systemui.plugins.livealert.lib.j
    public void k(ViewSize oldSize, ViewSize newSize) {
        Intrinsics.checkNotNullParameter(oldSize, "oldSize");
        Intrinsics.checkNotNullParameter(newSize, "newSize");
        if (com.oplus.systemui.livealert.template.origin.b.w((com.oplus.systemui.livealert.template.origin.b) this.c).length() == 0) {
            return;
        }
        ((com.oplus.systemui.livealert.template.common.a) com.oplus.systemui.livealert.template.common.a.c.getValue()).a().post(new com.oplus.systemui.livealert.template.origin.a(1));
    }

    @Override // com.oplus.systemui.plugins.r8.Qa
    public Object l(Ra ra, Continuation continuation) {
        switch (this.b) {
            case 23:
                Object objL = ((kotlinx.coroutines.flow.h) this.c).l(new C0912p(ra), continuation);
                return objL == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL : Unit.a;
            default:
                Object objL2 = ((kotlinx.coroutines.flow.j) this.c).l(new J0(ra), continuation);
                return objL2 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL2 : Unit.a;
        }
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.k
    public void m(Bundle params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    /* JADX WARN: Type inference failed for: r1v10, types: [com.oplus.systemui.plugins.r8.ge, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v5, types: [com.oplus.systemui.plugins.r8.ge, java.lang.Object] */
    @Override // com.oplus.systemui.plugins.livealert.lib.j
    public void onHide() {
        com.oplus.systemui.livealert.template.origin.b bVar = (com.oplus.systemui.livealert.template.origin.b) this.c;
        bVar.i = false;
        if (bVar.h) {
            synchronized (bVar) {
                try {
                    bVar.h = true;
                    if (!bVar.i) {
                        ArrayList arrayList = bVar.j;
                        if (arrayList.size() > 0) {
                            com.heytap.log.a.s(arrayList.get(0));
                            throw null;
                        }
                        if (bVar.j.size() > 0 && com.oplus.systemui.livealert.template.origin.b.w((com.oplus.systemui.livealert.template.origin.b) bVar.k.c).length() != 0) {
                            ((com.oplus.systemui.livealert.template.common.a) com.oplus.systemui.livealert.template.common.a.c.getValue()).a().post(new com.oplus.systemui.livealert.template.origin.a(3));
                        }
                        bVar.j.clear();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (com.oplus.systemui.livealert.template.origin.b.w((com.oplus.systemui.livealert.template.origin.b) this.c).length() == 0) {
            return;
        }
        ((com.oplus.systemui.livealert.template.common.a) com.oplus.systemui.livealert.template.common.a.c.getValue()).a().post(new com.oplus.systemui.livealert.template.origin.a(2));
    }

    /* JADX WARN: Type inference failed for: r2v5, types: [com.oplus.systemui.plugins.r8.ge, java.lang.Object] */
    @Override // com.oplus.systemui.plugins.livealert.lib.j
    public void onShow() {
        com.oplus.systemui.livealert.template.origin.b bVar = (com.oplus.systemui.livealert.template.origin.b) this.c;
        bVar.i = true;
        if (com.oplus.systemui.livealert.template.origin.b.w(bVar).length() == 0) {
            return;
        }
        ((com.oplus.systemui.livealert.template.common.a) com.oplus.systemui.livealert.template.common.a.c.getValue()).a().post(new com.oplus.systemui.livealert.template.origin.a(0));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.oplus.systemui.plugins.shared.api.b
    public void onStatusChanged(String str, Bundle params) {
        Intrinsics.checkNotNullParameter(params, "params");
        int iHashCode = str.hashCode();
        k kVar = (k) this.c;
        switch (iHashCode) {
            case -1948534917:
                if (str.equals("StrokeColorChange") && kVar != null) {
                    kVar.m(params);
                }
                break;
            case -455139192:
                if (str.equals("SizeChangeAnimationEnd") && kVar != null) {
                    kVar.q(params);
                }
                break;
            case 711009487:
                if (str.equals("SizeChangeAnimationStart")) {
                    o.d("StatusBar", "NotificationViewWrapper", "onStatusChanged SizeChangeAnimationStart: " + params, null, 8);
                    if (kVar != null) {
                        kVar.x(params);
                    }
                    break;
                }
                break;
            case 814100552:
                if (str.equals("onExtensionClick") && kVar != null) {
                    kVar.p(params);
                }
                break;
            case 1280754213:
                if (str.equals("onCardBgColorChanged") && kVar != null) {
                    kVar.y();
                }
                break;
            case 1984957126:
                if (str.equals("SizeChangeAnimationProcessing") && kVar != null) {
                    kVar.d(params);
                }
                break;
        }
    }

    @Override // com.heytap.log.uploader.j
    public void onUploaderFailed(String str) {
        com.heytap.log.config.b bVar = (com.heytap.log.config.b) this.c;
        bVar.c.g();
        bVar.c.c("NearX-HLog_MultiConfigManager", "push log failure with remote push config !");
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.k
    public void p(Bundle params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.k
    public void q(Bundle params) {
        Intrinsics.checkNotNullParameter(params, "params");
        int i = params.getInt("width", -1);
        o.t("Capsule", "CardsRepository", "onSizeChangeAnimationEnd " + i);
        if (i >= 0) {
            ((com.oplus.systemui.plugins.seedling.card.ui.view.j) this.c).getClass();
        }
    }

    @Override // com.oplus.systemui.plugins.seedling.card.ui.view.touch.a
    public void s(View view) {
        View contentView;
        Intrinsics.checkNotNullParameter(view, "view");
        CardView cardView = view instanceof CardView ? (CardView) view : null;
        if (cardView == null || (contentView = cardView.getContentView()) == null) {
            return;
        }
        com.oplus.systemui.plugins.seedling.card.ui.adapter.d dVar = (com.oplus.systemui.plugins.seedling.card.ui.adapter.d) this.c;
        com.oplus.systemui.plugins.seedling.card.ui.model.o oVar = (com.oplus.systemui.plugins.seedling.card.ui.model.o) dVar.c.get(contentView);
        if (oVar != null) {
            com.oplus.systemui.plugins.seedling.card.ui.model.h hVar = new com.oplus.systemui.plugins.seedling.card.ui.model.h(oVar);
            com.oplus.systemui.plugins.seedling.card.ui.viewmodel.h hVar2 = dVar.e;
            if (hVar2 != null) {
                hVar2.f(hVar);
            }
        }
    }

    @Override // com.oplus.systemui.plugins.seedling.card.ui.view.touch.a
    public void t(View view) {
        View contentView;
        com.oplus.systemui.plugins.seedling.card.ui.model.o oVar;
        Intrinsics.checkNotNullParameter(view, "view");
        com.oplus.systemui.plugins.seedling.card.ui.adapter.d dVar = (com.oplus.systemui.plugins.seedling.card.ui.adapter.d) this.c;
        if (com.oplus.systemui.plugins.seedling.card.ui.adapter.d.a(dVar, view)) {
            CardView cardView = view instanceof CardView ? (CardView) view : null;
            if (cardView == null || (contentView = cardView.getContentView()) == null || (oVar = (com.oplus.systemui.plugins.seedling.card.ui.model.o) dVar.c.get(contentView)) == null) {
                return;
            }
            oVar.c.performHapticFeedback(0);
            com.oplus.systemui.plugins.seedling.card.ui.model.e eVar = new com.oplus.systemui.plugins.seedling.card.ui.model.e(oVar);
            com.oplus.systemui.plugins.seedling.card.ui.viewmodel.h hVar = dVar.e;
            if (hVar != null) {
                hVar.f(eVar);
            }
        }
    }

    @Override // com.oplus.systemui.plugins.shared.template.action.a
    public boolean u(Intent intent) {
        boolean zAreEqual;
        com.oplus.systemui.plugins.shared.template.wrapper.impl.k kVar = (com.oplus.systemui.plugins.shared.template.wrapper.impl.k) this.c;
        Intrinsics.checkNotNullParameter(intent, "intent");
        try {
            Trace.traceBegin(Trace.TRACE_TAG_VIEW, "NormalCapsuleWrapper intentStart");
            com.oplus.systemui.plugins.shared.template.page.entity.g gVar = kVar.g;
            if (gVar == null || gVar.d() == null) {
                zAreEqual = false;
            } else {
                com.heytap.log.collect.auto.d dVar = kVar.h;
                zAreEqual = Intrinsics.areEqual(dVar != null ? Boolean.valueOf(dVar.H(kVar.j, intent)) : null, Boolean.TRUE);
            }
            return zAreEqual;
        } finally {
            Trace.traceEnd(Trace.TRACE_TAG_VIEW);
        }
    }

    @Override // com.oplus.pantanal.log.common.ILog
    public void v(String tag, String msg, boolean z, String sensitiveMsg, boolean z2, int i, boolean z3, Throwable th) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(sensitiveMsg, "sensitiveMsg");
        G(2, tag, msg, z, sensitiveMsg, z2, i, z3, th);
    }

    @Override // com.oplus.systemui.plugins.seedling.card.ui.view.touch.a
    public void w(View view) {
        View contentView;
        Intrinsics.checkNotNullParameter(view, "view");
        CardView cardView = view instanceof CardView ? (CardView) view : null;
        if (cardView == null || (contentView = cardView.getContentView()) == null) {
            return;
        }
        com.oplus.systemui.plugins.seedling.card.ui.adapter.d dVar = (com.oplus.systemui.plugins.seedling.card.ui.adapter.d) this.c;
        com.oplus.systemui.plugins.seedling.card.ui.model.o oVar = (com.oplus.systemui.plugins.seedling.card.ui.model.o) dVar.c.get(contentView);
        if (oVar != null) {
            com.oplus.systemui.plugins.seedling.card.ui.model.i iVar = new com.oplus.systemui.plugins.seedling.card.ui.model.i(oVar);
            com.oplus.systemui.plugins.seedling.card.ui.viewmodel.h hVar = dVar.e;
            if (hVar != null) {
                hVar.f(iVar);
            }
        }
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.k
    public void x(Bundle params) {
        Intrinsics.checkNotNullParameter(params, "params");
        boolean z = params.getBoolean("needBlurEffect", false);
        int i = params.getInt("startWidth", -1);
        int i2 = params.getInt("endWidth", -1);
        o.t("Capsule", "CardsRepository", "onSizeChangeAnimationStart " + z + ", " + i + ", " + i2 + ", " + params.getLong("animationTime", 0L));
        if (i < 0 || i2 < 0) {
            return;
        }
        com.oplus.systemui.plugins.seedling.card.ui.view.j jVar = (com.oplus.systemui.plugins.seedling.card.ui.view.j) this.c;
        jVar.getClass();
        o.d("Origin", "InstantContainer", "onSizeChangeAnimationStart: " + i + " -> " + i2, null, 8);
        InstantContainer instantContainer = jVar.a;
        if (instantContainer.i) {
            return;
        }
        n nVar = jVar.b;
        if (i2 != 0) {
            HiddenStatusIconManager.Companion.getInstance().notifyHideStatusBarIcon(true, nVar.a);
        } else {
            HiddenStatusIconManager.Companion.getInstance().notifyHideStatusBarIcon(false, nVar.a);
        }
        ChangeListenerManager.Companion.getInstance().notifyPlaceHolderWidth(3, i2 + (i2 != 0 ? (int) instantContainer.getResources().getDimension(R.dimen.offset_security_movement_distance) : 0), "instant_card_size_change_animation_start");
    }

    @Override // com.oplus.systemui.plugins.seedling.card.ui.view.touch.a
    public boolean z() {
        return true;
    }

    public d(FrameLayout miniView) {
        this.b = 10;
        Intrinsics.checkNotNullParameter(miniView, "miniView");
        this.c = miniView;
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.k
    public void d(Bundle params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.getInt("width", -1) >= 0) {
            ((com.oplus.systemui.plugins.seedling.card.ui.view.j) this.c).getClass();
        }
    }

    public d(int i) {
        this.b = i;
        switch (i) {
            case 1:
                break;
            case 3:
                this.c = new Tb();
                break;
            case 19:
                this.c = new AtomicLong(0L);
                break;
            default:
                this.c = new CopyOnWriteArrayList();
                new c(this);
                break;
        }
    }

    @Override // com.oplus.pantanal.log.common.ILog
    public void w(String tag, String msg, boolean z, String sensitiveMsg, boolean z2, int i, boolean z3, Throwable th) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(sensitiveMsg, "sensitiveMsg");
        G(5, tag, msg, z, sensitiveMsg, z2, i, z3, th);
    }

    @Override // com.oplus.pantanal.log.common.ILog
    public void i(String tag, String msg, boolean z, String sensitiveMsg, boolean z2, int i, boolean z3, Throwable th) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(sensitiveMsg, "sensitiveMsg");
        G(4, tag, msg, z, sensitiveMsg, z2, i, z3, th);
    }

    public d(r rVar, Context context) {
        this.b = 15;
        this.c = rVar;
    }

    public d(com.oplus.systemui.plugins.seedling.engine.taskengine.c actionBase) {
        this.b = 18;
        Intrinsics.checkNotNullParameter(actionBase, "actionBase");
        this.c = actionBase;
    }
}
