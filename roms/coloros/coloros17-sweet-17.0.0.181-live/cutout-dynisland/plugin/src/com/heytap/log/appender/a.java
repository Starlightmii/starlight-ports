package com.heytap.log.appender;

import android.app.PendingIntent;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.android.systemui.plugins.statusbar.SeedlingPlugin;
import com.heytap.log.Logger;
import com.heytap.log.NLogWriter;
import com.oplus.systemui.livealert.seedling.origin.u;
import com.oplus.systemui.livealert.seedling.origin.v;
import com.oplus.systemui.livealert.seedling.source.g;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.livealert.lib.b;
import com.oplus.systemui.plugins.livealert.lib.i;
import com.oplus.systemui.plugins.livealert.lib.k;
import com.oplus.systemui.plugins.livealert.lib.m;
import com.oplus.systemui.plugins.r8.AbstractC0324kl;
import com.oplus.systemui.plugins.r8.AbstractC0594uc;
import com.oplus.systemui.plugins.r8.C0086c5;
import com.oplus.systemui.plugins.r8.C0253i5;
import com.oplus.systemui.plugins.r8.C0555t1;
import com.oplus.systemui.plugins.r8.D4;
import com.oplus.systemui.plugins.r8.I6;
import com.oplus.systemui.plugins.r8.L6;
import com.oplus.systemui.plugins.r8.Pa;
import com.oplus.systemui.plugins.r8.Q4;
import com.oplus.systemui.plugins.r8.W3;
import com.oplus.systemui.plugins.r8.X;
import com.oplus.systemui.plugins.seedling.animatorscenes.I;
import com.oplus.systemui.plugins.seedling.animatorscenes.InterfaceC0750a0;
import com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.C;
import com.oplus.systemui.plugins.seedling.card.animation.C0812b;
import com.oplus.systemui.plugins.seedling.card.animation.C0818h;
import com.oplus.systemui.plugins.seedling.card.animation.x;
import com.oplus.systemui.plugins.seedling.card.ui.view.CardView;
import com.oplus.systemui.plugins.seedling.card.ui.view.InstantContainer;
import com.oplus.systemui.plugins.seedling.data.interactor.n;
import com.oplus.systemui.plugins.seedling.engine.animatorengine.c;
import com.oplus.systemui.plugins.seedling.engine.animatorengine.d;
import com.oplus.systemui.plugins.seedling.engine.animatorengine.h;
import com.oplus.systemui.plugins.seedling.notification.j;
import com.oplus.systemui.plugins.seedling.util.CapsuleCardUtil$RoundCornerSize;
import com.oplus.systemui.plugins.shared.api.LiveAlertStyle;
import com.oplus.systemui.plugins.shared.template.component.model.C0860p;
import com.oplus.systemui.plugins.shared.template.component.model.M;
import com.oplus.systemui.plugins.shared.template.component.model.r;
import com.oplus.systemui.plugins.shared.template.component.model.w;
import com.oplus.systemui.plugins.shared.template.component.view.ProgressBarSubView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Triple;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import pantanal.app.Card;

/* JADX INFO: loaded from: classes.dex */
public final class a implements b, i, InterfaceC0750a0, k {
    public final /* synthetic */ int b;
    public Object c;
    public final Object d;
    public Object e;

    public /* synthetic */ a(Object obj, Object obj2, Object obj3, int i) {
        this.b = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }

    public static final void g(a aVar, d dVar) {
        synchronized (aVar) {
            ((ArrayList) aVar.c).remove(dVar);
            if (((ArrayList) aVar.c).isEmpty() && !((ArrayList) aVar.d).isEmpty()) {
                while (!((ArrayList) aVar.d).isEmpty()) {
                    d dVar2 = (d) ((ArrayList) aVar.d).remove(0);
                    if (Intrinsics.areEqual(dVar2, (d) aVar.e)) {
                        break;
                    } else {
                        aVar.A(dVar2);
                    }
                }
            }
        }
    }

    public void A(d dVar) {
        ((ArrayList) this.c).add(dVar);
        c cVar = new c(dVar.c, dVar);
        h hVar = dVar.a;
        hVar.h(cVar);
        System.currentTimeMillis();
        hVar.b(dVar.b);
    }

    public void B() {
        View view = (View) this.c;
        float width = view.getWidth();
        float height = view.getHeight();
        if (o.s(view).a == -1.0f) {
            o.s(view).a = width;
        }
        if (o.s(view).b == -1.0f) {
            o.s(view).b = height;
        }
        float fMin = Math.min(o.s(view).a, width);
        float fMin2 = Math.min(o.s(view).b, height);
        float f = (width - fMin) / 2.0f;
        float f2 = (height - fMin2) / 2.0f;
        com.oplus.systemui.plugins.common.util.k.c(view, new Rect((int) f, (int) f2, (int) (fMin + f), (int) (fMin2 + f2)), 0.0f, new Triple(Integer.valueOf(o.s(view).f), Float.valueOf(o.s(view).d), Float.valueOf(o.s(view).e)), 12);
    }

    public String C(M m, int i) {
        CharSequence charSequenceG;
        ProgressBarSubView progressBarSubView = (ProgressBarSubView) this.c;
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.d;
        if (m == null) {
            TextView textView = (TextView) linkedHashMap.remove(Integer.valueOf(i));
            if (textView != null) {
                progressBarSubView.removeView(textView);
                return null;
            }
        } else {
            w wVar = m.d;
            r rVar = wVar != null ? wVar.a : null;
            C0860p c0860p = rVar instanceof C0860p ? (C0860p) rVar : null;
            String string = (c0860p == null || (charSequenceG = c0860p.g()) == null) ? null : charSequenceG.toString();
            if (string != null && !StringsKt.isBlank(string)) {
                return string;
            }
            TextView textView2 = (TextView) linkedHashMap.remove(Integer.valueOf(i));
            if (textView2 != null) {
                progressBarSubView.removeView(textView2);
            }
        }
        return null;
    }

    public void D(h hVar) {
        List listB = AbstractC0324kl.B(hVar);
        ArrayList arrayList = (ArrayList) this.d;
        List listW = w();
        Iterator it = listB.iterator();
        while (it.hasNext()) {
            arrayList.add(new d(this, (h) it.next(), new com.oplus.systemui.plugins.seedling.engine.animatorengine.o(listW)));
        }
        arrayList.add((d) this.e);
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.b
    public void b(g callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.c = callback;
        v vVar = (v) ((m) this.d);
        vVar.getClass();
        Function1 handler = (Function1) this.e;
        Intrinsics.checkNotNullParameter(handler, "handler");
        o.t("Origin", "SeedlingDataModel", "load, key:" + vVar.C + ", entry:" + vVar.d + ", state: " + vVar.H + ", retryTimes: " + vVar.J + ", card: " + vVar.E);
        if (vVar.H != 0) {
            return;
        }
        Card card = vVar.E;
        if (card == null) {
            callback.invoke(Boolean.FALSE);
            return;
        }
        vVar.H = 1;
        vVar.p = false;
        card.load(new u(vVar, handler, callback, card));
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.b
    public boolean c() {
        v vVar = (v) ((m) this.d);
        return (vVar.E != null && vVar.H == 0) || vVar.H == 3;
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.b
    public void cancel() {
        g gVar = (g) this.c;
        if (gVar != null) {
            gVar.invoke(Boolean.FALSE);
        }
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.k
    public void d(Bundle params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.k
    public void e(Bundle params) {
        Intrinsics.checkNotNullParameter(params, "params");
        j jVarY = j.w.y(((com.oplus.systemui.plugins.seedling.notification.m) this.e).a);
        Intrinsics.checkNotNullParameter(params, "params");
        params.putString("method", "setProcessFps");
        SeedlingPlugin.IStub iStub = jVarY.c;
        if (iStub != null) {
            iStub.call(params);
        }
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.i
    public boolean f(m model, View view, List intentList, boolean z, PendingIntent pendingIntent, Bundle bundle) {
        Object obj;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(intentList, "intentList");
        C.H.x(((com.oplus.systemui.plugins.seedling.capsule.data.repo.h) this.c).a);
        n nVar = (n) this.d;
        m mVar = nVar.a;
        boolean zL = C.L(mVar.q());
        String key = mVar.getKey();
        boolean zO = nVar.O();
        com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.i iVar = (com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.i) this.e;
        iVar.getClass();
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(intentList, "intentList");
        int iM = com.heytap.log.core.bean.b.m(intentList, pendingIntent, bundle);
        com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.u uVar = iVar.a;
        ArrayList arrayList = uVar.m;
        int size = arrayList.size();
        int i = 0;
        do {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i);
            i++;
        } while (!Intrinsics.areEqual(((com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj).a, key));
        com.oplus.systemui.plugins.seedling.capsule.data.model.a aVar = (com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj;
        uVar.J(uVar.A, key, com.heytap.log.core.bean.b.e(iM, key, aVar != null ? aVar.C : null, aVar != null ? Integer.valueOf(aVar.z) : null));
        return iVar.a.c(key, view, intentList, zL, zO, pendingIntent, bundle);
    }

    public C0086c5 h(W3 property, float f, com.oplus.systemui.plugins.shared.template.animator.spring.d config, boolean z) {
        C0086c5 c0086c5;
        Intrinsics.checkNotNullParameter(property, "property");
        Intrinsics.checkNotNullParameter(config, "config");
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.d;
        Object obj = concurrentHashMap.get(property);
        View view = (View) this.c;
        Object obj2 = obj;
        if (obj == null) {
            c0086c5 = new C0086c5(view, property);
            c0086c5.z = new C0253i5();
            c0086c5.h(config.c);
            Object objPutIfAbsent = concurrentHashMap.putIfAbsent(property, c0086c5);
            if (objPutIfAbsent != null) {
                obj2 = c0086c5;
                obj2 = objPutIfAbsent;
            }
        }
        obj2 = c0086c5;
        C0086c5 c0086c6 = (C0086c5) obj2;
        c0086c6.z.a(config.b);
        c0086c6.z.b(config.a);
        c0086c6.j(property.getValue(view));
        if (z) {
            c0086c6.k(f);
        } else {
            c0086c6.z.i = f;
        }
        Intrinsics.checkNotNull(c0086c6);
        return c0086c6;
    }

    public C0086c5 i(String str, float f, float f2, com.oplus.systemui.plugins.shared.template.animator.spring.d dVar, boolean z, Function1 function1, Function1 function2) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.e;
        Object obj = concurrentHashMap.get(str);
        if (obj == null) {
            C0086c5 c0086c5 = new C0086c5(new Pa(f));
            c0086c5.z = new C0253i5();
            c0086c5.b(new Q4(8, function1));
            c0086c5.a(new D4(7, function2));
            Object objPutIfAbsent = concurrentHashMap.putIfAbsent(str, c0086c5);
            obj = objPutIfAbsent == null ? c0086c5 : objPutIfAbsent;
        }
        C0086c5 c0086c6 = (C0086c5) obj;
        c0086c6.z.a(dVar.b);
        c0086c6.z.b(dVar.a);
        c0086c6.j(f);
        if (z) {
            c0086c6.k(f2);
        } else {
            c0086c6.z.i = f2;
        }
        Intrinsics.checkNotNull(c0086c6);
        return c0086c6;
    }

    public void j(String str, String str2, byte b, int i) {
        u();
        NLogWriter nLogWriter = (NLogWriter) this.c;
        if (nLogWriter != null) {
            try {
                nLogWriter.a.d(str, str2, b, i);
            } catch (Exception e) {
                Log.e("NLogWriter", "append : " + e.toString());
            }
        }
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.InterfaceC0750a0
    public h k() {
        switch (this.b) {
            case 3:
                boolean z = true;
                h hVar = new h(true);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                Iterator it = ((List) this.c).iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    CardView cardView = (CardView) this.d;
                    if (!zHasNext) {
                        int size = arrayList2.size();
                        int i = 0;
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList2.get(i2);
                            i2++;
                            CardView cardView2 = (CardView) obj;
                            h hVar2 = new h(z);
                            hVar2.t(new C0812b(cardView2, 1.0f, 0.0f, 100L, 0, (byte) 0)).R(new C0812b(cardView2, 0.8f, 0.0f, 100L, 48));
                            hVar2.f(new I(cardView2, 5));
                            arrayList.add(hVar2);
                            z = true;
                        }
                        h hVarK = new com.heytap.log.collect.auto.d(cardView, (com.oplus.systemui.plugins.seedling.common.transition.w) this.e).k();
                        hVarK.f(new X(7, this));
                        com.heytap.log.collect.auto.d dVarT = hVar.t(hVarK);
                        int size2 = arrayList.size();
                        while (i < size2) {
                            Object obj2 = arrayList.get(i);
                            i++;
                            dVarT.R((h) obj2);
                        }
                        return hVar;
                    }
                    Object next = it.next();
                    if (!Intrinsics.areEqual((CardView) next, cardView)) {
                        arrayList2.add(next);
                    }
                }
                break;
            case 4:
                View view = (View) this.e;
                if (view == null) {
                    return new h(true);
                }
                Resources resources = ((InstantContainer) this.d).getContext().getResources();
                int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.card_middle_width);
                int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.card_middle_height);
                resources.getDimensionPixelSize(CapsuleCardUtil$RoundCornerSize.FLUID_CLOUD.a());
                h hVar3 = new h(true);
                hVar3.t(new x(view, (com.oplus.systemui.plugins.seedling.common.transition.w) this.c, dimensionPixelSize, dimensionPixelSize2));
                return hVar3;
            default:
                h hVar4 = new h(true);
                hVar4.t(new C0555t1(2, (com.oplus.systemui.plugins.seedling.card.ui.model.n) this.d, (View) this.e).k()).R(new com.oplus.systemui.plugins.seedling.engine.animatorengine.i(new C0818h((com.oplus.systemui.plugins.seedling.common.transition.w) this.c), 83L));
                return hVar4;
        }
    }

    public com.oplus.systemui.plugins.shared.template.component.view.progressBar.j l(int i, float f, ArrayList arrayList, M m) {
        float fFloatValue;
        float fFloatValue2;
        com.oplus.systemui.plugins.shared.template.component.view.progressBar.i iVar;
        float paddingStart;
        float f2;
        int iE;
        float paddingStart2;
        float f3;
        ProgressBarSubView progressBarSubView = (ProgressBarSubView) this.c;
        int size = progressBarSubView.getProgressPoints().size();
        int i2 = m.a;
        boolean z = i == 0;
        boolean z2 = i == size + (-1);
        boolean z3 = z && i2 == 0;
        boolean z4 = z2 && i2 == progressBarSubView.getProgressMax();
        if (z3) {
            if (size > 1) {
                Float f4 = (Float) L6.d0(arrayList, 1);
                float fFloatValue3 = f4 != null ? f4.floatValue() : f;
                paddingStart2 = progressBarSubView.getPaddingStart();
                f3 = ((f + fFloatValue3) / 2.0f) - (progressBarSubView.getPointLabelGap$SystemUIPlugin_release() / 2.0f);
            } else {
                paddingStart2 = progressBarSubView.getPaddingStart();
                f3 = progressBarSubView.f();
            }
            float f5 = paddingStart2;
            iVar = new com.oplus.systemui.plugins.shared.template.component.view.progressBar.i(f5, f3, f5, Paint.Align.LEFT, 8388611);
        } else if (z4) {
            if (size > 1) {
                Float f6 = (Float) L6.d0(arrayList, i - 1);
                paddingStart = (progressBarSubView.getPointLabelGap$SystemUIPlugin_release() / 2.0f) + (((f6 != null ? f6.floatValue() : f) + f) / 2.0f);
                f2 = progressBarSubView.f();
            } else {
                paddingStart = progressBarSubView.getPaddingStart();
                f2 = progressBarSubView.f();
            }
            float f7 = f2;
            iVar = new com.oplus.systemui.plugins.shared.template.component.view.progressBar.i(paddingStart, f7, f7, Paint.Align.RIGHT, 8388611);
        } else {
            if (z) {
                fFloatValue = progressBarSubView.getPaddingStart();
            } else {
                Float f8 = (Float) L6.d0(arrayList, i - 1);
                fFloatValue = f8 != null ? f8.floatValue() : f;
            }
            if (z2) {
                fFloatValue2 = progressBarSubView.f();
            } else {
                Float f9 = (Float) L6.d0(arrayList, i + 1);
                fFloatValue2 = f9 != null ? f9.floatValue() : f;
            }
            iVar = new com.oplus.systemui.plugins.shared.template.component.view.progressBar.i((progressBarSubView.getPointLabelGap$SystemUIPlugin_release() / 2.0f) + ((fFloatValue + f) / 2.0f), ((f + fFloatValue2) / 2.0f) - (progressBarSubView.getPointLabelGap$SystemUIPlugin_release() / 2.0f), f, Paint.Align.CENTER, 1);
        }
        float f10 = iVar.b;
        float f11 = iVar.a;
        int i3 = (int) (f10 - f11);
        int i4 = i3 >= 0 ? i3 : 0;
        int paddingStart3 = progressBarSubView.getPaddingStart();
        float f12 = i4;
        int iF = (int) (progressBarSubView.f() - f12);
        if (iF < paddingStart3) {
            iF = paddingStart3;
        }
        int i5 = com.oplus.systemui.plugins.shared.template.component.view.progressBar.k.a[iVar.d.ordinal()];
        if (i5 != 1) {
            float f13 = iVar.c;
            if (i5 != 2) {
                iE = i5 != 3 ? AbstractC0594uc.e((int) f11, paddingStart3, iF) : AbstractC0594uc.e((int) (f13 - (f12 / 2.0f)), paddingStart3, iF);
            } else {
                iE = AbstractC0594uc.e((int) (f13 - f12), paddingStart3, iF);
            }
        } else {
            iE = AbstractC0594uc.e((int) f11, paddingStart3, iF);
        }
        return new com.oplus.systemui.plugins.shared.template.component.view.progressBar.j(iE, i4, iVar.e);
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.k
    public void m(Bundle params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    public int n(int i, String str) {
        if (i > 0) {
            return i;
        }
        ProgressBarSubView progressBarSubView = (ProgressBarSubView) this.c;
        progressBarSubView.getLabelTextPaint$SystemUIPlugin_release().setTextSize(progressBarSubView.d());
        progressBarSubView.getLabelTextPaint$SystemUIPlugin_release().setTypeface(Typeface.create("sans-serif-medium", 0));
        int iMeasureText = (int) progressBarSubView.getLabelTextPaint$SystemUIPlugin_release().measureText(str);
        if (iMeasureText < 50) {
            return 50;
        }
        return iMeasureText;
    }

    public ArrayList o() {
        ArrayList arrayList = new ArrayList();
        ProgressBarSubView progressBarSubView = (ProgressBarSubView) this.c;
        int size = progressBarSubView.i.size();
        for (int i = 0; i < size; i++) {
            com.oplus.systemui.plugins.shared.template.component.view.progressBar.a aVar = (com.oplus.systemui.plugins.shared.template.component.view.progressBar.a) progressBarSubView.i.get(i);
            if (aVar instanceof com.oplus.systemui.plugins.shared.template.component.view.progressBar.b) {
                arrayList.add(Float.valueOf((aVar.a + aVar.b) / 2.0f));
            }
        }
        return arrayList;
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.k
    public void p(Bundle params) {
        Intrinsics.checkNotNullParameter(params, "params");
        o.d("Template", "NofificationInfoConvert", "onExtensionClick params=" + params, null, 8);
        int i = params.getInt("from", -1);
        n nVar = (n) this.d;
        com.oplus.systemui.plugins.seedling.notification.c cVar = (com.oplus.systemui.plugins.seedling.notification.c) this.c;
        m mVar = nVar.a;
        if (i == 201) {
            cVar.d(1, 201, mVar.getKey());
        } else {
            if (i != 211) {
                return;
            }
            cVar.d(1, 211, mVar.getKey());
        }
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.k
    public void q(Bundle params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.k
    public void r(Bundle params) {
        Intrinsics.checkNotNullParameter(params, "params");
        j jVarY = j.w.y(((com.oplus.systemui.plugins.seedling.notification.m) this.e).a);
        Intrinsics.checkNotNullParameter(params, "params");
        params.putString("method", "resetProcessFps");
        SeedlingPlugin.IStub iStub = jVarY.c;
        if (iStub != null) {
            iStub.call(params);
        }
    }

    public AppCompatTextView s() {
        ProgressBarSubView progressBarSubView = (ProgressBarSubView) this.c;
        AppCompatTextView appCompatTextView = new AppCompatTextView(progressBarSubView.getContext(), null);
        appCompatTextView.setTextSize(progressBarSubView.d() / progressBarSubView.getContext().getResources().getDisplayMetrics().scaledDensity);
        appCompatTextView.setTypeface(Typeface.create("sans-serif-medium", 0));
        appCompatTextView.setIncludeFontPadding(false);
        appCompatTextView.setMaxLines(1);
        appCompatTextView.setSingleLine(true);
        appCompatTextView.setEllipsize(TextUtils.TruncateAt.END);
        appCompatTextView.setMarqueeRepeatLimit(0);
        appCompatTextView.setSelected(false);
        appCompatTextView.setVisibility(0);
        appCompatTextView.setWillNotDraw(false);
        appCompatTextView.setHorizontalFadingEdgeEnabled(false);
        appCompatTextView.setFadingEdgeLength(0);
        return appCompatTextView;
    }

    public com.oplus.systemui.plugins.shared.template.wrapper.impl.u t(LiveAlertStyle style, com.oplus.systemui.plugins.shared.api.d initData, Bundle bundle) {
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(initData, "initData");
        int iOrdinal = style.ordinal();
        Handler workHandler = (Handler) this.e;
        Context hostContext = (Context) this.d;
        Context context = (Context) this.c;
        com.oplus.systemui.plugins.shared.data.model.g initData2 = initData.a;
        if (iOrdinal == 1) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(hostContext, "hostContext");
            Intrinsics.checkNotNullParameter(workHandler, "workHandler");
            Intrinsics.checkNotNullParameter(initData2, "initData");
            com.oplus.systemui.plugins.shared.template.wrapper.impl.k kVar = new com.oplus.systemui.plugins.shared.template.wrapper.impl.k(context, hostContext, workHandler, bundle, initData2, "capsule");
            FrameLayout frameLayout = kVar.j;
            frameLayout.setClipChildren(false);
            frameLayout.setClipToPadding(false);
            return kVar;
        }
        if (iOrdinal == 3) {
            Bundle bundle2 = new Bundle();
            bundle2.putAll(bundle);
            bundle2.putBoolean("isNotificationCard", false);
            bundle2.putBoolean("supportMultiCard", false);
            return new com.oplus.systemui.plugins.shared.template.wrapper.impl.h(context, hostContext, workHandler, bundle2, initData2);
        }
        if (iOrdinal == 4) {
            Bundle bundle3 = new Bundle();
            bundle3.putAll(bundle);
            bundle3.putBoolean("isNotificationCard", true);
            bundle3.putBoolean("supportMultiCard", true);
            return new com.oplus.systemui.plugins.shared.template.wrapper.impl.h(context, hostContext, workHandler, bundle3, initData2);
        }
        if (iOrdinal == 6) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(hostContext, "hostContext");
            Intrinsics.checkNotNullParameter(workHandler, "workHandler");
            Intrinsics.checkNotNullParameter(initData2, "initData");
            return new com.oplus.systemui.plugins.shared.template.wrapper.impl.h(context, hostContext, workHandler, bundle, initData2, "miniCard");
        }
        if (iOrdinal != 7) {
            return null;
        }
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(hostContext, "hostContext");
        Intrinsics.checkNotNullParameter(workHandler, "workHandler");
        Intrinsics.checkNotNullParameter(initData2, "initData");
        com.oplus.systemui.plugins.shared.template.wrapper.impl.d dVar = new com.oplus.systemui.plugins.shared.template.wrapper.impl.d(context, hostContext, workHandler, bundle, initData2, "immersiveCard");
        dVar.j.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        return dVar;
    }

    public void u() {
        if (((AtomicBoolean) this.e).get()) {
            return;
        }
        synchronized (this) {
            try {
                if (!((AtomicBoolean) this.e).get()) {
                    NLogWriter nLogWriter = (NLogWriter) this.c;
                    com.heytap.log.core.c cVar = ((Logger) this.d).i;
                    nLogWriter.a();
                    ((AtomicBoolean) this.e).set(true);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void v() {
        com.heytap.log.core.i iVar;
        u();
        NLogWriter nLogWriter = (NLogWriter) this.c;
        if (nLogWriter != null) {
            try {
                com.heytap.log.core.d dVar = (com.heytap.log.core.d) nLogWriter.a.b;
                if (dVar == null) {
                    throw new RuntimeException("Please initialize Logan first");
                }
                if (TextUtils.isEmpty(dVar.b) || (iVar = dVar.d) == null) {
                    return;
                }
                iVar.e();
            } catch (Exception e) {
                Log.e("NLogWriter", "flushSync : " + e.toString());
            }
        }
    }

    public List w() {
        ArrayList arrayList = (ArrayList) this.d;
        if (!arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            for (int size = arrayList.size() - 2; -1 < size && !Intrinsics.areEqual(arrayList.get(size), (d) this.e); size--) {
                arrayList2.add(((d) arrayList.get(size)).b);
            }
            return L6.r0(arrayList2);
        }
        ArrayList arrayList3 = (ArrayList) this.c;
        if (arrayList3.isEmpty()) {
            return EmptyList.b;
        }
        ArrayList arrayList4 = new ArrayList(I6.W(arrayList3));
        int size2 = arrayList3.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList3.get(i);
            i++;
            arrayList4.add(((d) obj).b);
        }
        return L6.r0(arrayList4);
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.k
    public void x(Bundle params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    public boolean z() {
        if (!((LinkedHashMap) this.d).isEmpty()) {
            return true;
        }
        AppCompatTextView appCompatTextView = (AppCompatTextView) this.e;
        return (appCompatTextView == null || appCompatTextView.getParent() == null || appCompatTextView.getVisibility() == 8) ? false : true;
    }

    public a(List cardList, CardView currentCard, com.oplus.systemui.plugins.seedling.common.transition.w wVar) {
        this.b = 3;
        Intrinsics.checkNotNullParameter(cardList, "cardList");
        Intrinsics.checkNotNullParameter(currentCard, "currentCard");
        this.c = cardList;
        this.d = currentCard;
        this.e = wVar;
    }

    public a(Logger logger) {
        this.b = 0;
        this.e = new AtomicBoolean(false);
        this.d = logger;
        NLogWriter nLogWriter = new NLogWriter();
        nLogWriter.a = null;
        nLogWriter.b = logger;
        this.c = nLogWriter;
    }

    public a(com.oplus.systemui.plugins.seedling.common.transition.w windowData, com.oplus.systemui.plugins.seedling.card.ui.model.n nVar, View view) {
        this.b = 5;
        Intrinsics.checkNotNullParameter(windowData, "windowData");
        this.c = windowData;
        this.d = nVar;
        this.e = view;
    }

    public a() {
        this.b = 6;
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = new d(this, new h(false), new com.oplus.systemui.plugins.seedling.engine.animatorengine.o(EmptyList.b));
    }

    public a(com.oplus.systemui.plugins.seedling.common.transition.w windowData, InstantContainer card) {
        this.b = 4;
        View instantView = card.getInstantView();
        Intrinsics.checkNotNullParameter(windowData, "windowData");
        Intrinsics.checkNotNullParameter(card, "card");
        this.c = windowData;
        this.d = card;
        this.e = instantView;
    }

    public a(View targetView) {
        this.b = 9;
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        this.c = targetView;
        this.d = new ConcurrentHashMap();
        this.e = new ConcurrentHashMap();
    }

    public a(m mVar, Function1 function1) {
        this.b = 1;
        this.d = mVar;
        this.e = function1;
    }

    public a(ProgressBarSubView host) {
        this.b = 10;
        Intrinsics.checkNotNullParameter(host, "host");
        this.c = host;
        this.d = new LinkedHashMap();
    }
}
