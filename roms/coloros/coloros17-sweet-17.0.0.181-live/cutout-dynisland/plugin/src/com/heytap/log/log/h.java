package com.heytap.log.log;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Process;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Log;
import android.view.SurfaceControl;
import android.view.View;
import android.view.ViewGroup;
import com.heytap.log.ISimpleLog;
import com.heytap.log.Logger;
import com.heytap.log.Settings;
import com.heytap.log.dto.TraceConfigDto;
import com.oplus.graphics.OplusBlurManager;
import com.oplus.graphics.OplusBlurParam;
import com.oplus.systemui.plugins.r8.AbstractC0324kl;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.C0156ek;
import com.oplus.systemui.plugins.r8.C0426ob;
import com.oplus.systemui.plugins.r8.C0435ok;
import com.oplus.systemui.plugins.r8.G3;
import com.oplus.systemui.plugins.r8.H6;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.seedling.common.transition.j;
import com.oplus.systemui.plugins.shared.template.component.model.C0860p;
import com.oplus.systemui.plugins.shared.template.component.model.M;
import com.oplus.systemui.plugins.shared.template.component.model.r;
import com.oplus.systemui.plugins.shared.template.component.model.w;
import com.oplus.systemui.plugins.shared.template.component.view.m;
import com.oplus.systemui.plugins.shared.template.component.view.o;
import com.oplus.systemui.plugins.shared.template.section.media.C0882a;
import com.oplus.systemui.plugins.shared.template.section.media.InterfaceC0884b;
import com.oplus.wrapper.view.SyncRtSurfaceTransactionApplier;
import com.oplus.wrapper.view.ViewRootImpl;
import java.lang.ref.WeakReference;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class h implements ISimpleLog, InterfaceC0884b {
    public final /* synthetic */ int a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public h(Resources resources, TextPaint labelTextPaint, m onBandLayoutChanged) {
        this.a = 6;
        Intrinsics.checkNotNullParameter(resources, "resources");
        Intrinsics.checkNotNullParameter(labelTextPaint, "labelTextPaint");
        Intrinsics.checkNotNullParameter(onBandLayoutChanged, "onBandLayoutChanged");
        this.b = resources;
        this.c = labelTextPaint;
        this.d = onBandLayoutChanged;
        this.e = com.oplus.systemui.plugins.shared.template.component.view.progressBar.m.f;
    }

    public static int l(List list) {
        int i = 0;
        if (list != null && list.isEmpty()) {
            return 0;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String strP = p((M) it.next());
            if (strP != null && !StringsKt.isBlank(strP) && (i = i + 1) < 0) {
                H6.U();
                throw null;
            }
        }
        return i;
    }

    public static String p(M m) {
        CharSequence charSequenceG;
        w wVar;
        r rVar = (m == null || (wVar = m.d) == null) ? null : wVar.a;
        C0860p c0860p = rVar instanceof C0860p ? (C0860p) rVar : null;
        if (c0860p == null || (charSequenceG = c0860p.g()) == null) {
            return null;
        }
        return charSequenceG.toString();
    }

    public static boolean r(o data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (!data.m) {
            r rVar = data.o;
            C0860p c0860p = rVar instanceof C0860p ? (C0860p) rVar : null;
            CharSequence charSequenceG = c0860p != null ? c0860p.g() : null;
            return !(charSequenceG == null || StringsKt.isBlank(charSequenceG));
        }
        List list = data.h;
        if (list == null || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String strP = p((M) it.next());
                if (strP != null && !StringsKt.isBlank(strP)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void x(String str, c cVar) {
        byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
        int length = bytes.length;
        if (length <= 3980) {
            cVar.a(str);
            return;
        }
        int iCeil = (int) Math.ceil(((double) length) / ((double) 3980));
        int i = 0;
        int i2 = 0;
        while (i < length) {
            i2++;
            int iMin = Math.min(i + 3980, length);
            while (iMin < length && (bytes[iMin] & 192) == 128) {
                iMin--;
            }
            int i3 = iMin - i;
            byte[] bArr = new byte[i3];
            System.arraycopy(bytes, i, bArr, 0, i3);
            cVar.a(new String(bArr, StandardCharsets.UTF_8).concat(String.format("[%d/%d] ", Integer.valueOf(i2), Integer.valueOf(iCeil))));
            i = iMin;
        }
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.media.InterfaceC0884b
    public void b() {
        com.oplus.systemui.plugins.common.util.o.d("Template", "ModeFlowRenderer", "[onExit]", null, 8);
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.media.InterfaceC0884b
    public void c(ViewGroup host) {
        Intrinsics.checkNotNullParameter(host, "host");
        com.oplus.systemui.plugins.common.util.o.d("Template", "ModeFlowRenderer", "[attachHost] host: " + host, null, 8);
        this.c = host;
        if (Intrinsics.areEqual(m().getParent(), host)) {
            return;
        }
        host.addView(m());
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.media.InterfaceC0884b
    public View d() {
        return m();
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.media.InterfaceC0884b
    public void dispose() {
        ((C0882a) this.e).b = null;
        ViewGroup viewGroup = (ViewGroup) this.c;
        if (viewGroup != null) {
            viewGroup.removeView(m());
        }
        this.c = null;
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.media.InterfaceC0884b
    public List e() {
        return (List) this.f;
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.media.InterfaceC0884b
    public void f(boolean z) {
        com.oplus.systemui.plugins.common.util.o.d("Template", "ModeFlowRenderer", AbstractC0517rj.j("[setAnimStart] start=", z), null, 8);
        ((C0882a) this.e).b(z);
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.media.InterfaceC0884b
    public void g() {
        com.oplus.systemui.plugins.common.util.o.d("Template", "ModeFlowRenderer", "[onEnter]", null, 8);
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.media.InterfaceC0884b
    public void h(com.oplus.systemui.plugins.shared.template.section.model.media.a aVar, boolean z) {
        View view;
        com.oplus.systemui.plugins.shared.template.section.model.media.c model = (com.oplus.systemui.plugins.shared.template.section.model.media.c) aVar;
        Intrinsics.checkNotNullParameter(model, "model");
        com.oplus.systemui.plugins.common.util.o.d("Template", "ModeFlowRenderer", "[renderModel] " + model + ", animate: " + z + ", view: " + m(), null, 8);
        View view2 = m();
        int[] colors = {model.b, model.c, model.d, model.e};
        C0882a c0882a = (C0882a) this.e;
        c0882a.getClass();
        Intrinsics.checkNotNullParameter(view2, "view");
        Intrinsics.checkNotNullParameter(colors, "colors");
        c0882a.b = view2;
        c0882a.e = colors[0];
        c0882a.f = colors[1];
        c0882a.g = colors[2];
        c0882a.h = colors[3];
        if (c0882a.c == null) {
            View view3 = c0882a.b;
            Intrinsics.checkNotNull(view3);
            Context context = view3.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            G3 g3 = new G3(context, new C0156ek());
            if (g3.g) {
                g3.g = false;
                WeakReference weakReference = g3.h;
                if (weakReference != null && (view = (View) weakReference.get()) != null) {
                    view.invalidate();
                }
            }
            int i = c0882a.a;
            Integer numValueOf = Integer.valueOf(i);
            C0426ob c0426ob = g3.l;
            c0426ob.getClass();
            if (i <= 0) {
                c0426ob.a = null;
                Log.d("FpsControl", "invalidateGap null");
            } else {
                Long lValueOf = Long.valueOf(960000000 / ((long) i));
                c0426ob.a = lValueOf;
                Log.d("FpsControl", "fps:" + numValueOf + ", invalidateGap:" + lValueOf);
            }
            c0882a.c = g3;
        }
        View view4 = c0882a.b;
        if (view4 != null) {
            view4.setForeground(c0882a.c);
        }
        G3 g4 = c0882a.c;
        if (g4 != null) {
            View view5 = c0882a.b;
            Intrinsics.checkNotNull(view5);
            g4.b("u_density", Float.valueOf(view5.getContext().getResources().getDisplayMetrics().density));
        }
        com.oplus.systemui.plugins.common.util.o.d("Template", "FlowColorShaderAdapter", AbstractC0517rj.j("COEShadowDrawable attached ", c0882a.d), null, 8);
        G3 g5 = c0882a.c;
        if (g5 != null) {
            Color colorValueOf = Color.valueOf(c0882a.e);
            Intrinsics.checkNotNullExpressionValue(colorValueOf, "valueOf(...)");
            C0882a.a(g5, "color1", colorValueOf);
            Color colorValueOf2 = Color.valueOf(c0882a.f);
            Intrinsics.checkNotNullExpressionValue(colorValueOf2, "valueOf(...)");
            C0882a.a(g5, "color2", colorValueOf2);
            Color colorValueOf3 = Color.valueOf(c0882a.g);
            Intrinsics.checkNotNullExpressionValue(colorValueOf3, "valueOf(...)");
            C0882a.a(g5, "color3", colorValueOf3);
            Color colorValueOf4 = Color.valueOf(c0882a.h);
            Intrinsics.checkNotNullExpressionValue(colorValueOf4, "valueOf(...)");
            C0882a.a(g5, "color4", colorValueOf4);
            g5.b("color_alpha", Float.valueOf(1.0f));
            g5.b("color_scale", Float.valueOf(0.45f));
            g5.b("u_strength", Float.valueOf(1.0f));
            g5.b("color_speed", Float.valueOf(0.2f), Float.valueOf(0.4f), Float.valueOf(0.5f), Float.valueOf(-0.7f));
            g5.b("color_shake_speed", Float.valueOf(1.0f), Float.valueOf(1.0f), Float.valueOf(0.5f), Float.valueOf(-1.0f));
            g5.b("offsetParam", Float.valueOf(-4.4f), Float.valueOf(-0.3f), Float.valueOf(-0.2f));
        }
        c0882a.b(c0882a.d);
        m().setBackgroundColor(model.f);
    }

    public void i(com.heytap.log.collect.c cVar) {
        d dVar = new d();
        dVar.i = false;
        dVar.d = cVar;
        dVar.e = 104;
        dVar.f = 1;
        dVar.g = Thread.currentThread().getName();
        dVar.h = Process.myTid();
        f fVar = (f) this.b;
        if (fVar != null) {
            fVar.b(dVar);
            return;
        }
        com.oplus.systemui.plugins.baseservice.common.d dVar2 = (com.oplus.systemui.plugins.baseservice.common.d) this.e;
        if (dVar2 != null) {
            dVar2.B(cVar, 104);
        }
    }

    public void j(long j) {
        switch (this.a) {
            case 2:
                if (!((SurfaceControl) this.c).isValid()) {
                    Log.e("ActivityTransitionAnimator", "Fail to apply transaction on a invalid surfaceControl");
                } else {
                    ViewRootImpl viewRootImpl = (ViewRootImpl) this.b;
                    SurfaceControl.Transaction transaction = (SurfaceControl.Transaction) this.e;
                    viewRootImpl.mergeWithNextTransaction(transaction, j);
                    transaction.close();
                }
                break;
            default:
                ((SyncRtSurfaceTransactionApplier) this.b).scheduleApply(new SyncRtSurfaceTransactionApplier.SurfaceParams[]{((SyncRtSurfaceTransactionApplier.SurfaceParams.Builder) this.f).build()});
                Pair pair = (Pair) this.d;
                if (pair != null) {
                    SurfaceControl.Transaction transaction2 = new SurfaceControl.Transaction();
                    boolean zBooleanValue = ((Boolean) j.f.getValue()).booleanValue();
                    SurfaceControl surfaceControl = (SurfaceControl) this.c;
                    if (zBooleanValue) {
                        OplusBlurManager.setBackgroundBlurRadius(transaction2, surfaceControl, ((Number) pair.c()).intValue(), (OplusBlurParam) pair.d());
                    }
                    Pair pair2 = (Pair) this.e;
                    if (pair2 != null) {
                        new com.oplus.wrapper.view.SurfaceControl.Transaction(transaction2).setSmoothCornerRadius(surfaceControl, ((Number) pair2.c()).floatValue(), ((Number) pair2.d()).floatValue());
                    }
                    transaction2.apply();
                }
                break;
        }
    }

    public void k() {
        ValueAnimator valueAnimator = (ValueAnimator) this.d;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = (ValueAnimator) this.d;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllListeners();
        }
        this.d = null;
        com.oplus.systemui.plugins.shared.template.component.view.r rVar = (com.oplus.systemui.plugins.shared.template.component.view.r) this.e;
        if (rVar != null) {
            rVar.setTranslationX(0.0f);
            rVar.setTranslationY(0.0f);
            rVar.setScaleX(1.0f);
            rVar.setScaleY(1.0f);
            rVar.setAlpha(1.0f);
            rVar.setClipBounds(null);
            rVar.setRenderEffect(null);
        }
        com.oplus.systemui.plugins.shared.template.component.view.r rVar2 = (com.oplus.systemui.plugins.shared.template.component.view.r) this.f;
        if (rVar2 != null) {
            rVar2.setTranslationX(0.0f);
            rVar2.setTranslationY(0.0f);
            rVar2.setScaleX(1.0f);
            rVar2.setScaleY(1.0f);
            rVar2.setAlpha(1.0f);
            rVar2.setClipBounds(null);
            rVar2.setRenderEffect(null);
        }
        this.e = null;
        this.f = null;
    }

    public View m() {
        return (View) ((InterfaceC0206ge) this.d).getValue();
    }

    public String n() {
        if (TextUtils.isEmpty((String) this.b)) {
            this.b = "POST";
        }
        return (String) this.b;
    }

    public int o(int i) {
        TextPaint textPaint = (TextPaint) this.c;
        textPaint.setTextSize(i);
        Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
        return (int) (fontMetrics.descent - fontMetrics.ascent);
    }

    public void q(final byte b, final String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        if (str2.length() > 25600) {
            str2 = str2.substring(0, 25600) + "...";
        }
        x(str2, new c() { // from class: com.heytap.log.log.b
            @Override // com.heytap.log.log.c
            public final void a(String str3) {
                h hVar = this.a;
                hVar.getClass();
                d dVar = new d();
                dVar.f = 0;
                dVar.i = false;
                dVar.a = str;
                dVar.b = b;
                dVar.c = str3;
                dVar.g = Thread.currentThread().getName();
                dVar.h = Process.myTid();
                ((f) hVar.b).b(dVar);
            }
        });
    }

    public void s(float f) {
        switch (this.a) {
            case 2:
                ((SurfaceControl.Transaction) this.e).setAlpha((SurfaceControl) this.c, f);
                break;
            default:
                ((SyncRtSurfaceTransactionApplier.SurfaceParams.Builder) this.f).withAlpha(f);
                break;
        }
    }

    public void t(Matrix matrix) {
        switch (this.a) {
            case 2:
                Intrinsics.checkNotNullParameter(matrix, "matrix");
                ((com.oplus.wrapper.view.SurfaceControl.Transaction) ((InterfaceC0206ge) this.f).getValue()).setMatrix((SurfaceControl) this.c, matrix, (float[]) this.d);
                break;
            default:
                Intrinsics.checkNotNullParameter(matrix, "matrix");
                ((SyncRtSurfaceTransactionApplier.SurfaceParams.Builder) this.f).withMatrix(matrix);
                break;
        }
    }

    public void u() {
        switch (this.a) {
            case 2:
                ((com.oplus.wrapper.view.SurfaceControl.Transaction) ((InterfaceC0206ge) this.f).getValue()).show((SurfaceControl) this.c);
                break;
            default:
                ((SyncRtSurfaceTransactionApplier.SurfaceParams.Builder) this.f).withVisibility(true);
                break;
        }
    }

    @Override // com.heytap.log.ISimpleLog
    public void v(String str, String str2) {
        w(1, str, str2);
        f fVar = (f) this.b;
        if (fVar == null || !fVar.a()) {
            return;
        }
        q((byte) 1, str, str2);
    }

    public void w(final int i, final String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        com.heytap.log.config.a aVar = (com.heytap.log.config.a) this.c;
        if (aVar != null) {
            TraceConfigDto traceConfigDto = (TraceConfigDto) aVar.c;
            if (traceConfigDto == null || !traceConfigDto.t()) {
                if (((TraceConfigDto) aVar.b) == null) {
                    Settings settings = ((Logger) aVar.d).k;
                    if (settings != null) {
                        aVar.j(settings.i);
                    } else {
                        aVar.j(3);
                    }
                }
                if (i < ((TraceConfigDto) aVar.b).c() || i >= 6) {
                    return;
                }
            } else if (i < ((TraceConfigDto) aVar.c).c() || i >= 6) {
                return;
            }
        }
        if (str2.length() > 25600) {
            str2 = str2.substring(0, 25600) + "...";
        }
        x(str2, new c() { // from class: com.heytap.log.log.a
            @Override // com.heytap.log.log.c
            public final void a(String str3) {
                this.a.getClass();
                int i2 = i;
                String str4 = str;
                if (i2 == 1) {
                    Log.v(str4, str3);
                    return;
                }
                if (i2 == 2) {
                    Log.d(str4, str3);
                    return;
                }
                if (i2 == 3) {
                    Log.i(str4, str3);
                } else if (i2 == 4) {
                    Log.w(str4, str3);
                } else {
                    if (i2 != 5) {
                        return;
                    }
                    Log.e(str4, str3);
                }
            }
        });
    }

    @Override // com.heytap.log.ISimpleLog
    public void d(String str, String str2) {
        w(2, str, str2);
        f fVar = (f) this.b;
        if (fVar == null || !fVar.a()) {
            return;
        }
        q((byte) 2, str, str2);
    }

    @Override // com.heytap.log.ISimpleLog
    public void e(String str, String str2) {
        w(5, str, str2);
        f fVar = (f) this.b;
        if (fVar == null || !fVar.a()) {
            return;
        }
        q((byte) 5, str, str2);
    }

    public void v(Rect windowCrop) {
        switch (this.a) {
            case 2:
                Intrinsics.checkNotNullParameter(windowCrop, "windowCrop");
                ((SurfaceControl.Transaction) this.e).setCrop((SurfaceControl) this.c, windowCrop);
                break;
            default:
                Intrinsics.checkNotNullParameter(windowCrop, "windowCrop");
                ((SyncRtSurfaceTransactionApplier.SurfaceParams.Builder) this.f).withWindowCrop(windowCrop);
                break;
        }
    }

    public h(int i) {
        this.a = i;
        switch (i) {
            case 1:
                this.b = "POST";
                break;
            default:
                this.f = null;
                this.d = null;
                System.currentTimeMillis();
                break;
        }
    }

    public h(Context context) {
        this.a = 7;
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = context;
        this.d = kotlin.a.b(new com.oplus.systemui.plugins.shared.data.media.model.w(17, this));
        this.e = new C0882a();
        this.f = AbstractC0324kl.B(new com.oplus.systemui.plugins.shared.template.animator.media.immersive.b(m(), new com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e(24)));
    }

    @Override // com.heytap.log.ISimpleLog
    public void i(String str, String str2) {
        w(3, str, str2);
        f fVar = (f) this.b;
        if (fVar == null || !fVar.a()) {
            return;
        }
        q((byte) 3, str, str2);
    }

    @Override // com.heytap.log.ISimpleLog
    public void w(String str, String str2) {
        w(4, str, str2);
        f fVar = (f) this.b;
        if (fVar == null || !fVar.a()) {
            return;
        }
        q((byte) 4, str, str2);
    }

    public h(com.heytap.log.appender.a aVar, com.heytap.log.config.a aVar2, com.oplus.systemui.plugins.baseservice.common.d dVar, Logger logger) {
        this.a = 0;
        this.b = null;
        this.f = null;
        this.e = dVar;
        f fVar = new f();
        fVar.e = 0;
        fVar.h = 0L;
        fVar.a = this;
        fVar.g = dVar;
        fVar.b = aVar;
        g gVar = new g();
        gVar.a = 50000;
        gVar.b = null;
        gVar.c = null;
        gVar.d = new AtomicBoolean(false);
        gVar.e = new AtomicInteger(0);
        gVar.f = 500L;
        gVar.g = 0L;
        if (logger == null) {
            Log.e("SafeConLinkedQueue", "SafeConLinkedQueue init failure");
        } else {
            gVar.c = logger;
            int i = logger.i.k;
            logger.c("SafeConLinkedQueue", "SafeConLinkedQueue init maxSize : " + i);
            if (i > 50000) {
                gVar.a = i;
            }
            if (gVar.b == null) {
                gVar.b = new ConcurrentLinkedQueue();
            }
        }
        fVar.i = gVar;
        fVar.d = new Object();
        e eVar = new e(fVar, gVar);
        fVar.c = eVar;
        eVar.setName("logan-thread-1");
        fVar.c.start();
        this.b = fVar;
        this.d = aVar;
        this.c = aVar2;
        this.f = logger;
        System.currentTimeMillis();
    }

    public h(View rootView, ViewGroup leftSectionView, ViewGroup rightSectionView, List transitionData, C0435ok c0435ok) {
        this.a = 4;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(leftSectionView, "leftSectionView");
        Intrinsics.checkNotNullParameter(rightSectionView, "rightSectionView");
        Intrinsics.checkNotNullParameter(transitionData, "transitionData");
        this.b = rootView;
        this.c = leftSectionView;
        this.d = rightSectionView;
        this.e = transitionData;
        this.f = c0435ok;
    }

    public h(Function0 onAnimationEnd, Function0 onAnimationCancel) {
        this.a = 5;
        Intrinsics.checkNotNullParameter(onAnimationEnd, "onAnimationEnd");
        Intrinsics.checkNotNullParameter(onAnimationCancel, "onAnimationCancel");
        this.b = onAnimationEnd;
        this.c = onAnimationCancel;
    }

    public h(ViewRootImpl viewRootImpl, SurfaceControl surfaceControl, float[] tmpFloatArray) {
        this.a = 2;
        Intrinsics.checkNotNullParameter(viewRootImpl, "viewRootImpl");
        Intrinsics.checkNotNullParameter(surfaceControl, "surfaceControl");
        Intrinsics.checkNotNullParameter(tmpFloatArray, "tmpFloatArray");
        this.b = viewRootImpl;
        this.c = surfaceControl;
        this.d = tmpFloatArray;
        this.e = new SurfaceControl.Transaction();
        this.f = kotlin.a.b(new com.oplus.systemui.livealert.classic.origin.a(10, this));
    }

    public h(SyncRtSurfaceTransactionApplier applier, SurfaceControl surfaceControl) {
        this.a = 3;
        Intrinsics.checkNotNullParameter(applier, "applier");
        Intrinsics.checkNotNullParameter(surfaceControl, "surfaceControl");
        this.b = applier;
        this.c = surfaceControl;
        this.f = new SyncRtSurfaceTransactionApplier.SurfaceParams.Builder(surfaceControl);
    }
}
