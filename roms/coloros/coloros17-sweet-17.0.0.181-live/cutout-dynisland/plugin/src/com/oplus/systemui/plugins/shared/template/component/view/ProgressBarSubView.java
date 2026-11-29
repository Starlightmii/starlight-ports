package com.oplus.systemui.plugins.shared.template.component.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Typeface;
import android.os.Build;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.AbstractC0594uc;
import com.oplus.systemui.plugins.r8.C0057b4;
import com.oplus.systemui.plugins.r8.C0709yf;
import com.oplus.systemui.plugins.r8.H6;
import com.oplus.systemui.plugins.r8.I6;
import com.oplus.systemui.plugins.r8.L6;
import com.oplus.systemui.plugins.r8.T7;
import com.oplus.systemui.plugins.shared.template.component.model.C0860p;
import com.oplus.systemui.plugins.shared.template.component.model.H;
import com.oplus.systemui.plugins.shared.template.component.model.L;
import com.oplus.systemui.plugins.shared.template.component.model.M;
import com.oplus.systemui.plugins.shared.template.component.model.N;
import com.oplus.systemui.plugins.shared.template.component.model.w;
import com.oplus.systemui.plugins.shared.template.component.module.t;
import com.oplus.wrapper.os.Trace;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes2.dex */
public final class ProgressBarSubView extends FrameLayout {
    public static final /* synthetic */ int Q = 0;
    public Function0 A;
    public Function0 B;
    public final com.heytap.log.log.h C;
    public final com.heytap.log.appender.a D;
    public ValueAnimator E;
    public boolean F;
    public boolean G;
    public boolean H;
    public int I;
    public float J;
    public boolean K;
    public boolean L;
    public ValueAnimator M;
    public com.oplus.systemui.plugins.shared.template.component.view.coniclight.c N;
    public boolean O;
    public boolean P;
    public float b;
    public int c;
    public int d;
    public float e;
    public int f;
    public float g;
    public ArrayList h;
    public List i;
    public final ArrayList j;
    public final ArrayList k;
    public final ArrayList l;
    public l m;
    public int n;
    public boolean o;
    public o p;
    public final int q;
    public int r;
    public final int s;
    public final com.oplus.systemui.plugins.shared.template.component.view.progressBar.n t;
    public final com.oplus.systemui.plugins.shared.template.component.view.progressBar.g u;
    public final TextPaint v;
    public final int w;
    public final int x;
    public final int y;
    public final int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProgressBarSubView(Context ctx, AttributeSet attributeSet) {
        super(ctx, attributeSet, 0);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.c = 100;
        this.h = new ArrayList();
        this.i = new ArrayList();
        this.j = new ArrayList();
        this.k = new ArrayList();
        this.l = new ArrayList();
        this.p = new o(new ArrayList(), 0, 0, 0, false, 0, new ArrayList(), new ArrayList(), 0, 0, EmptyList.b, false, true, false, null);
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.custom_seg_point_gap);
        int dimensionPixelSize2 = getContext().getResources().getDimensionPixelSize(R.dimen.custom_seg_seg_gap);
        int dimensionPixelSize3 = getContext().getResources().getDimensionPixelSize(R.dimen.custom_point_radius);
        int dimensionPixelSize4 = getContext().getResources().getDimensionPixelSize(R.dimen.progressbar_height);
        this.q = dimensionPixelSize4;
        this.r = dimensionPixelSize4;
        this.s = getContext().getResources().getDimensionPixelSize(R.dimen.progressbar_section_height);
        this.t = new com.oplus.systemui.plugins.shared.template.component.view.progressBar.n(dimensionPixelSize3, dimensionPixelSize, dimensionPixelSize2);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.u = new com.oplus.systemui.plugins.shared.template.component.view.progressBar.g(context);
        TextPaint textPaint = new TextPaint(1);
        textPaint.setStyle(Paint.Style.FILL);
        textPaint.setTypeface(Typeface.create(Typeface.DEFAULT, 0));
        this.v = textPaint;
        this.w = getContext().getResources().getDimensionPixelSize(R.dimen.point_label_text_size);
        this.x = getContext().getResources().getDimensionPixelSize(R.dimen.point_label_gap);
        this.y = getContext().getResources().getDimensionPixelSize(R.dimen.point_label_marquee_fade_length);
        this.z = T7.a(getContext(), R.color.point_label_unreached_color);
        Resources resources = getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        this.C = new com.heytap.log.log.h(resources, textPaint, new m(this, 0));
        this.D = new com.heytap.log.appender.a(this);
        this.G = true;
        this.I = -1;
    }

    private final Float getProgressLightPositionX() {
        Float fValueOf;
        com.oplus.systemui.plugins.shared.template.component.view.coniclight.f fVar;
        com.oplus.systemui.plugins.shared.template.component.view.progressBar.h state = a();
        com.oplus.systemui.plugins.shared.template.component.view.progressBar.g gVar = this.u;
        gVar.getClass();
        Intrinsics.checkNotNullParameter(state, "state");
        List parts = state.t;
        Intrinsics.checkNotNullParameter(parts, "parts");
        int i = -1;
        int size = parts.size() - 1;
        if (size >= 0) {
            while (true) {
                int i2 = size - 1;
                com.oplus.systemui.plugins.shared.template.component.view.progressBar.a aVar = (com.oplus.systemui.plugins.shared.template.component.view.progressBar.a) parts.get(size);
                if ((aVar instanceof com.oplus.systemui.plugins.shared.template.component.view.progressBar.c) && !((com.oplus.systemui.plugins.shared.template.component.view.progressBar.c) aVar).d) {
                    i = size;
                    break;
                }
                if (i2 < 0) {
                    break;
                }
                size = i2;
            }
        }
        if (i >= 0) {
            Object obj = parts.get(i);
            com.oplus.systemui.plugins.shared.template.component.view.progressBar.c cVar = obj instanceof com.oplus.systemui.plugins.shared.template.component.view.progressBar.c ? (com.oplus.systemui.plugins.shared.template.component.view.progressBar.c) obj : null;
            if (cVar == null) {
                fValueOf = Float.valueOf(state.d);
            } else {
                fValueOf = com.oplus.systemui.plugins.shared.template.component.view.progressBar.g.r(state) ? Float.valueOf(gVar.s(state, i, cVar)) : Float.valueOf(cVar.b);
            }
        } else {
            fValueOf = null;
        }
        if (fValueOf != null) {
            return fValueOf;
        }
        if (this.p.l) {
            com.oplus.systemui.plugins.shared.template.component.view.coniclight.c cVarC = c();
            if (this.d <= 0 || this.H || ((cVarC != null && cVarC.d()) || (cVarC != null && (fVar = cVarC.c) != null && fVar.e.i))) {
                return Float.valueOf(getPaddingStart());
            }
        }
        return null;
    }

    public final com.oplus.systemui.plugins.shared.template.component.view.progressBar.h a() {
        com.oplus.systemui.plugins.shared.template.component.view.progressBar.l progressBandLayout = getProgressBandLayout();
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        int layoutDirection = getLayoutDirection();
        float paddingStart = getPaddingStart();
        float f = f();
        int iG = g();
        int i = progressBandLayout.a;
        float f2 = i;
        int i2 = progressBandLayout.b;
        float f3 = (i2 / 2.0f) + i;
        int i3 = this.r;
        int i4 = this.d;
        int i5 = this.c;
        ArrayList arrayList = this.l;
        ArrayList arrayList2 = this.k;
        o oVar = this.p;
        return new com.oplus.systemui.plugins.shared.template.component.view.progressBar.h(measuredWidth, measuredHeight, layoutDirection, paddingStart, f, iG, f2, i2, f3, i3, i4, i5, arrayList, arrayList2, oVar.j, oVar.m, this.o, this.f, this.b, this.i, this.h, this.J, this.K, this.L, this.I);
    }

    public final void b() {
        ValueAnimator valueAnimator = this.M;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.M = null;
    }

    public final com.oplus.systemui.plugins.shared.template.component.view.coniclight.c c() {
        if (this.N == null) {
            this.N = new com.oplus.systemui.plugins.shared.template.component.view.coniclight.c(new m(this, 1));
        }
        return this.N;
    }

    public final int d() {
        int i = ((com.oplus.systemui.plugins.shared.template.component.view.progressBar.m) this.C.e).d;
        Integer numValueOf = Integer.valueOf(i);
        if (i <= 0) {
            numValueOf = null;
        }
        return numValueOf != null ? numValueOf.intValue() : this.w;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) throws Throwable {
        com.oplus.systemui.plugins.shared.template.component.view.coniclight.c cVarC;
        com.oplus.systemui.plugins.shared.template.component.view.coniclight.c cVarC2;
        Canvas canvas2 = canvas;
        Intrinsics.checkNotNullParameter(canvas2, "canvas");
        long j = Trace.TRACE_TAG_VIEW;
        Trace.traceBegin(j, "ProgressBarSubView#dispatchDraw");
        l lVar = this.m;
        if (lVar != null) {
            ((com.oplus.systemui.plugins.baseservice.common.d) lVar).H(this.g);
        }
        com.oplus.systemui.plugins.shared.template.component.view.progressBar.h state = a();
        com.oplus.systemui.plugins.shared.template.component.view.progressBar.g gVar = this.u;
        gVar.getClass();
        Intrinsics.checkNotNullParameter(canvas2, "canvas");
        Intrinsics.checkNotNullParameter(state, "state");
        int iSave = canvas2.save();
        try {
            canvas2.translate(0.0f, state.g);
            int i = state.c;
            int i2 = state.a;
            if (i == 1) {
                canvas2.scale(-1.0f, 1.0f);
                canvas2.translate(i2 * (-1.0f), 0.0f);
            }
            int i3 = state.r;
            Float fValueOf = null;
            if (i3 != 0) {
                Paint paint = gVar.m;
                paint.setColor(i3);
                try {
                    com.oplus.systemui.plugins.shared.template.component.view.progressBar.g.g(gVar, canvas2, state, state.d, i2, null, null, state.r);
                    canvas2 = canvas2;
                    gVar.h(state);
                    paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
                    Bitmap bitmap = gVar.p;
                    if (bitmap != null) {
                        canvas2.drawBitmap(bitmap, ((state.s - 1) * state.f) + state.d, ((Number) com.oplus.systemui.plugins.shared.template.component.view.progressBar.g.q(state).a()).floatValue(), paint);
                    }
                    paint.setXfermode(null);
                } catch (Throwable th) {
                    th = th;
                    canvas2 = canvas2;
                    canvas2.restoreToCount(iSave);
                    throw th;
                }
            } else if (com.oplus.systemui.plugins.shared.template.component.view.progressBar.g.r(state)) {
                gVar.a(canvas2, state);
            } else {
                gVar.d(canvas2, state);
            }
            canvas2.restoreToCount(iSave);
            super.dispatchDraw(canvas);
            o oVar = this.p;
            if (oVar.l && com.heytap.log.core.bean.b.v(oVar.k)) {
                if (this.p.l && (cVarC2 = c()) != null) {
                    cVarC2.h(h());
                }
                if (h() || ((cVarC = c()) != null && cVarC.d())) {
                    boolean zH = h();
                    com.oplus.systemui.plugins.shared.template.component.view.coniclight.c cVarC3 = c();
                    if (cVarC3 != null) {
                        boolean z = getLayoutDirection() == 1;
                        Float progressLightPositionX = getProgressLightPositionX();
                        if (progressLightPositionX != null) {
                            float fFloatValue = progressLightPositionX.floatValue();
                            if (z) {
                                fFloatValue = getMeasuredWidth() - fFloatValue;
                            }
                            fValueOf = Float.valueOf(fFloatValue);
                        }
                        com.oplus.systemui.plugins.shared.template.component.view.progressBar.l progressBandLayout = getProgressBandLayout();
                        float f = (progressBandLayout.b / 2.0f) + progressBandLayout.a;
                        if (fValueOf != null) {
                            cVarC3.b(canvas2, getMeasuredWidth(), getMeasuredHeight(), fValueOf.floatValue(), f, z, zH);
                        } else if (cVarC3.d()) {
                            int measuredWidth = getMeasuredWidth();
                            int measuredHeight = getMeasuredHeight();
                            Intrinsics.checkNotNullParameter(canvas2, "canvas");
                            if (!Float.isNaN(cVarC3.i) && !Float.isNaN(cVarC3.j)) {
                                cVarC3.b(canvas2, measuredWidth, measuredHeight, cVarC3.i, cVarC3.j, z, cVarC3.g);
                            }
                        }
                    }
                }
            }
            Trace.traceEnd(j);
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final void e(int i, int i2) {
        boolean z = false;
        this.H = false;
        int i3 = this.p.j;
        ArrayList progressPoints = this.l;
        if (i3 != 1 || this.f != 0 || !isAttachedToWindow() || !isShown() || i2 <= i || !com.heytap.log.core.bean.b.y(i2, progressPoints) || this.d != i2) {
            b();
            if (com.heytap.log.core.bean.b.y(i2, progressPoints) && this.d == i2) {
                this.I = i2;
                this.J = 1.0f;
                this.K = true;
                Intrinsics.checkNotNullParameter(progressPoints, "progressPoints");
                Integer num = (Integer) L6.i0(com.heytap.log.core.bean.b.I(progressPoints));
                if (num != null && i2 == num.intValue()) {
                    z = true;
                }
                this.L = z;
            } else {
                this.I = -1;
                this.J = 0.0f;
                this.K = false;
                this.L = false;
            }
            i();
            invalidate();
            return;
        }
        b();
        this.I = i2;
        this.J = 0.0f;
        this.K = false;
        Intrinsics.checkNotNullParameter(progressPoints, "progressPoints");
        Integer num2 = (Integer) L6.i0(com.heytap.log.core.bean.b.I(progressPoints));
        if (num2 != null && i2 == num2.intValue()) {
            z = true;
        }
        this.L = z;
        com.oplus.systemui.plugins.common.util.o.t("Template", "ProgressView", "startMiddleNodeFillAnimation nodePosition=" + i2 + " endNode=" + z);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(60L);
        valueAnimatorOfFloat.setInterpolator(new C0057b4(2));
        valueAnimatorOfFloat.addUpdateListener(new C0709yf(15, this));
        valueAnimatorOfFloat.addListener(new n(this, i2));
        valueAnimatorOfFloat.start();
        this.M = valueAnimatorOfFloat;
    }

    public final float f() {
        return getMeasuredWidth() - getPaddingEnd();
    }

    public final int g() {
        int measuredWidth = (getMeasuredWidth() - getPaddingStart()) - getPaddingEnd();
        if (measuredWidth < 0) {
            return 0;
        }
        return measuredWidth;
    }

    public final boolean getCanStartAnimation() {
        return this.G;
    }

    public final float getGxValue() {
        return this.b;
    }

    public final int getIndeterminateColor() {
        return this.f;
    }

    public final TextPaint getLabelTextPaint$SystemUIPlugin_release() {
        return this.v;
    }

    public final int getPointLabelDefaultTextSize$SystemUIPlugin_release() {
        return this.w;
    }

    public final int getPointLabelGap$SystemUIPlugin_release() {
        return this.x;
    }

    public final int getPointLabelMarqueeFadeLength$SystemUIPlugin_release() {
        return this.y;
    }

    public final int getPointLabelUnreachedColor$SystemUIPlugin_release() {
        return this.z;
    }

    public final int getProgress() {
        return this.d;
    }

    public final com.oplus.systemui.plugins.shared.template.component.view.progressBar.l getProgressBandLayout() {
        com.oplus.systemui.plugins.shared.template.component.view.progressBar.m mVar = (com.oplus.systemui.plugins.shared.template.component.view.progressBar.m) this.C.e;
        int i = mVar.c;
        Integer numValueOf = Integer.valueOf(i);
        if (i <= 0) {
            numValueOf = null;
        }
        return new com.oplus.systemui.plugins.shared.template.component.view.progressBar.l(mVar.b, numValueOf != null ? numValueOf.intValue() : this.s);
    }

    public final float getProgressFraction() {
        return this.e;
    }

    public final com.oplus.systemui.plugins.shared.template.component.view.progressBar.m getProgressLayoutMetrics$SystemUIPlugin_release() {
        return (com.oplus.systemui.plugins.shared.template.component.view.progressBar.m) this.C.e;
    }

    public final int getProgressMax() {
        return this.c;
    }

    public final List<M> getProgressPoints() {
        return this.l;
    }

    public final List<N> getProgressSegments() {
        return this.k;
    }

    public final o getProgressViewData$SystemUIPlugin_release() {
        return this.p;
    }

    public final int getTrackerDrawWidth() {
        return this.n;
    }

    public final boolean h() {
        if (!this.p.l) {
            return false;
        }
        if (!this.K) {
            int i = this.I;
            int i2 = this.d;
            if (i == i2 && com.heytap.log.core.bean.b.y(i2, this.l)) {
                return true;
            }
        }
        if (this.H) {
            return (!this.O || this.P) && this.d > 0;
        }
        return false;
    }

    public final void i() {
        com.oplus.systemui.plugins.shared.template.component.view.coniclight.c cVarC;
        if (this.p.l && (cVarC = c()) != null) {
            cVarC.h(h());
        }
    }

    public final void j(o oVar) {
        com.oplus.systemui.plugins.shared.template.component.view.coniclight.b bVar;
        com.oplus.systemui.plugins.shared.template.component.view.coniclight.b bVar2;
        com.oplus.systemui.plugins.shared.template.component.view.coniclight.c cVarC = c();
        if (cVarC == null) {
            return;
        }
        cVarC.e = this.G;
        boolean z = oVar.l;
        boolean z2 = z && cVarC.b == null;
        if (cVarC.d != z || z2) {
            cVarC.d = z;
            com.heytap.log.a.u("setEnabled=", "Template", "ProgressConicLight", z);
            if (z) {
                cVarC.c();
                cVarC.f();
            } else {
                com.oplus.systemui.plugins.shared.template.component.view.coniclight.f fVar = cVarC.c;
                if (fVar != null) {
                    fVar.b();
                }
                cVarC.h = false;
                cVarC.f = false;
                cVarC.f();
                cVarC.g = false;
            }
            cVarC.a.invoke();
        }
        List multiLightModel = oVar.k;
        boolean z3 = oVar.l;
        if (z3) {
            N n = (N) L6.c0(this.k);
            int i = n != null ? n.b : -1;
            Intrinsics.checkNotNullParameter(multiLightModel, "multiLightModel");
            if (cVarC.d) {
                cVarC.c();
            }
            Pair pairG = com.heytap.log.core.bean.b.G(multiLightModel, i);
            int iIntValue = ((Number) pairG.a()).intValue();
            int iIntValue2 = ((Number) pairG.b()).intValue();
            String str = String.format("%08X", Arrays.copyOf(new Object[]{Integer.valueOf(iIntValue)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            String str2 = String.format("%08X", Arrays.copyOf(new Object[]{Integer.valueOf(iIntValue2)}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            String str3 = String.format("%08X", Arrays.copyOf(new Object[]{Integer.valueOf(i)}, 1));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            StringBuilder sbM = AbstractC0517rj.m("updateColors start=#", str, " end=#", str2, " fallback=#");
            sbM.append(str3);
            com.oplus.systemui.plugins.common.util.o.t("Template", "ProgressConicLight", sbM.toString());
            com.oplus.systemui.plugins.shared.template.component.view.coniclight.a aVar = cVarC.b;
            if (aVar != null && (bVar2 = aVar.a) != null) {
                float fRed = Color.red(iIntValue);
                float fGreen = Color.green(iIntValue);
                float fBlue = Color.blue(iIntValue);
                float fD = AbstractC0594uc.d(fRed, 0.0f, 255.0f);
                float[] fArr = bVar2.t;
                fArr[0] = fD;
                fArr[1] = AbstractC0594uc.d(fGreen, 0.0f, 255.0f);
                fArr[2] = AbstractC0594uc.d(fBlue, 0.0f, 255.0f);
                bVar2.u = true;
            }
            com.oplus.systemui.plugins.shared.template.component.view.coniclight.a aVar2 = cVarC.b;
            if (aVar2 != null && (bVar = aVar2.a) != null) {
                float fRed2 = Color.red(iIntValue2);
                float fGreen2 = Color.green(iIntValue2);
                float fBlue2 = Color.blue(iIntValue2);
                float fD2 = AbstractC0594uc.d(fRed2, 0.0f, 255.0f);
                float[] fArr2 = bVar.v;
                fArr2[0] = fD2;
                fArr2[1] = AbstractC0594uc.d(fGreen2, 0.0f, 255.0f);
                fArr2[2] = AbstractC0594uc.d(fBlue2, 0.0f, 255.0f);
                bVar.w = true;
            }
        }
        boolean zH = h();
        boolean z4 = this.G;
        int size = multiLightModel.size();
        int i2 = this.d;
        StringBuilder sbN = AbstractC0517rj.n("conicLight enabled=", z3, " show=", zH, " canStartAnim=");
        sbN.append(z4);
        sbN.append(" multiLightSize=");
        sbN.append(size);
        sbN.append(" progress=");
        sbN.append(i2);
        com.oplus.systemui.plugins.common.util.o.t("Template", "ProgressView", sbN.toString());
    }

    /* JADX WARN: Code duplicated, block: B:145:0x033c  */
    /* JADX WARN: Code duplicated, block: B:146:0x033e  */
    /* JADX WARN: Code duplicated, block: B:148:0x0342  */
    /* JADX WARN: Code duplicated, block: B:149:0x0344  */
    /* JADX WARN: Code duplicated, block: B:190:0x0448  */
    /* JADX WARN: Code duplicated, block: B:191:0x044c  */
    /* JADX WARN: Code duplicated, block: B:194:0x0452  */
    /* JADX WARN: Code duplicated, block: B:198:0x0459  */
    /* JADX WARN: Code duplicated, block: B:201:0x045f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:239:0x04f2  */
    /* JADX WARN: Code duplicated, block: B:283:0x05b9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:284:0x05bb  */
    /* JADX WARN: Code duplicated, block: B:285:0x05cd  */
    /* JADX WARN: Code duplicated, block: B:287:0x05df  */
    /* JADX WARN: Code duplicated, block: B:289:0x05eb  */
    /* JADX WARN: Code duplicated, block: B:291:0x05ff  */
    /* JADX WARN: Code duplicated, block: B:293:0x0603  */
    /* JADX WARN: Code duplicated, block: B:298:0x0632  */
    /* JADX WARN: Code duplicated, block: B:301:0x0643  */
    /* JADX WARN: Code duplicated, block: B:304:0x065f  */
    /* JADX WARN: Code duplicated, block: B:73:0x01da  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v9, types: [com.oplus.systemui.plugins.common.util.d] */
    public final void k() throws Throwable {
        com.oplus.systemui.plugins.shared.template.component.view.progressBar.e eVar;
        int i;
        int i2;
        float f;
        float f2;
        Throwable th;
        ArrayList arrayList;
        int i3;
        float f3;
        int i4;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        int i5;
        int i6;
        float f9;
        int i7;
        Pair pair;
        ArrayList arrayList2;
        int size;
        int i8;
        com.oplus.systemui.plugins.shared.template.component.view.progressBar.a cVar;
        float f10;
        boolean zIsEmpty;
        float f11;
        float fA;
        int i9;
        int i10;
        Pair pair2;
        ArrayList parts = this.j;
        int measuredWidth = getMeasuredWidth();
        int iG = g();
        float paddingStart = getPaddingStart();
        float f12 = f();
        int i11 = this.d;
        int i12 = this.c;
        int i13 = this.n;
        boolean z = this.o;
        o oVar = this.p;
        int i14 = oVar.j;
        com.oplus.systemui.plugins.shared.template.component.view.progressBar.d request = new com.oplus.systemui.plugins.shared.template.component.view.progressBar.d(parts, measuredWidth, iG, paddingStart, f12, i11, i12, i13, z, i14, oVar.m, this.l);
        com.oplus.systemui.plugins.shared.template.component.view.progressBar.n nVar = this.t;
        nVar.getClass();
        Intrinsics.checkNotNullParameter(request, "request");
        if (measuredWidth <= 0 || iG <= 0) {
            eVar = null;
        } else {
            Intrinsics.checkNotNullParameter(parts, "parts");
            int i15 = nVar.a;
            if (i14 == 1) {
                f = 2.0f;
                arrayList = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                i2 = 1;
                int size2 = parts.size();
                int i16 = 0;
                f2 = 0.0f;
                while (i16 < size2) {
                    Object obj = parts.get(i16);
                    i16++;
                    if (obj instanceof t) {
                        arrayList3.add(obj);
                    }
                }
                th = null;
                if (parts.isEmpty()) {
                    i10 = 0;
                } else {
                    int size3 = parts.size();
                    i10 = 0;
                    int i17 = 0;
                    while (i17 < size3) {
                        Object obj2 = parts.get(i17);
                        i17++;
                        if ((((com.oplus.systemui.plugins.shared.template.component.module.q) obj2) instanceof com.oplus.systemui.plugins.shared.template.component.module.r) && (i10 = i10 + 1) < 0) {
                            H6.U();
                            throw null;
                        }
                    }
                }
                int size4 = arrayList3.size();
                if (size4 <= 0 || i10 != size4 + 1) {
                    i = i14;
                    com.oplus.systemui.plugins.common.util.o.B("Template", "ProgressPartsCalculator", "segSpace=1 invalid: segments=" + size4 + " points=" + i10 + ", fallback discrete", 8);
                } else {
                    float f13 = i15 * 2.0f;
                    float f14 = iG;
                    float f15 = f14 - (i10 * f13);
                    if (f15 <= 1.0f) {
                        com.oplus.systemui.plugins.common.util.o.B("Template", "ProgressPartsCalculator", "segSpace=1 width too small, fallback discrete", 8);
                        i = i14;
                    } else {
                        int size5 = arrayList3.size();
                        i = i14;
                        double d = 0.0d;
                        for (int i18 = 0; i18 < size5; i18++) {
                            d += (double) ((t) arrayList3.get(i18)).a;
                            f15 = f15;
                            f13 = f13;
                        }
                        float f16 = f13;
                        float f17 = f15;
                        float f18 = (float) d;
                        if (f18 < 1.0E-4f) {
                            f18 = 1.0E-4f;
                        }
                        int size6 = parts.size();
                        int i19 = 0;
                        while (i19 < size6) {
                            com.oplus.systemui.plugins.shared.template.component.module.q qVar = (com.oplus.systemui.plugins.shared.template.component.module.q) parts.get(i19);
                            if (qVar instanceof com.oplus.systemui.plugins.shared.template.component.module.r) {
                                com.oplus.systemui.plugins.shared.template.component.view.progressBar.a aVar = (com.oplus.systemui.plugins.shared.template.component.view.progressBar.a) L6.i0(arrayList);
                                float f19 = aVar != null ? aVar.b : 0.0f;
                                if (i19 == H6.R(parts)) {
                                    float f20 = f14 - f16;
                                    if (f20 < 0.0f) {
                                        f20 = 0.0f;
                                    }
                                    pair2 = new Pair(Float.valueOf(f20), Float.valueOf(f14));
                                } else {
                                    pair2 = new Pair(Float.valueOf(f19), Float.valueOf(f19 + f16));
                                }
                                float fFloatValue = ((Number) pair2.a()).floatValue();
                                float fFloatValue2 = ((Number) pair2.b()).floatValue();
                                com.oplus.systemui.plugins.shared.template.component.module.r rVar = (com.oplus.systemui.plugins.shared.template.component.module.r) qVar;
                                int i20 = rVar.a;
                                L l = rVar.b;
                                H h = l instanceof H ? (H) l : null;
                                arrayList.add(new com.oplus.systemui.plugins.shared.template.component.view.progressBar.b(fFloatValue, fFloatValue2, i20, false, h != null ? h.a : null));
                            } else {
                                if (qVar instanceof t) {
                                    com.oplus.systemui.plugins.shared.template.component.view.progressBar.a aVar2 = (com.oplus.systemui.plugins.shared.template.component.view.progressBar.a) L6.i0(arrayList);
                                    if (aVar2 == null) {
                                        com.oplus.systemui.plugins.common.util.o.B("Template", "ProgressPartsCalculator", "segSpace=1: segment before first point", 8);
                                    } else {
                                        float f21 = aVar2.b;
                                        t tVar = (t) qVar;
                                        float f22 = ((tVar.a / f18) * f17) + f21;
                                        tVar.d = f21;
                                        tVar.e = f22;
                                        arrayList.add(new com.oplus.systemui.plugins.shared.template.component.view.progressBar.c(f21, f22, tVar.b, false));
                                    }
                                }
                                i19++;
                                f18 = f18;
                            }
                            i19++;
                            f18 = f18;
                        }
                        t tVar2 = arrayList != null ? null : null;
                        i5 = request.f;
                        i6 = request.g;
                        if (i6 > 0) {
                            f9 = i5 / i6;
                        } else {
                            f9 = f2;
                        }
                        if (request.i && request.k) {
                            i7 = 0;
                        } else {
                            i7 = i2;
                        }
                        if (f9 >= 1.0f && (i6 <= 0 || i5 < i6)) {
                            int i21 = -1;
                            if (i5 != 0) {
                                int size7 = parts.size();
                                float f23 = 0.0f;
                                int i22 = 0;
                                int i23 = 0;
                                while (true) {
                                    if (i22 < size7) {
                                        com.oplus.systemui.plugins.shared.template.component.module.q qVar2 = (com.oplus.systemui.plugins.shared.template.component.module.q) parts.get(i22);
                                        if (qVar2 instanceof t) {
                                            t tVar3 = (t) qVar2;
                                            int i24 = tVar3.c + i23;
                                            if (i23 == i5) {
                                                int i25 = i22 - 1;
                                                while (true) {
                                                    if (i21 < i25) {
                                                        if (parts.get(i25) instanceof com.oplus.systemui.plugins.shared.template.component.module.r) {
                                                            int i26 = 0;
                                                            for (int i27 = 0; i27 < i25; i27++) {
                                                                if (parts.get(i27) instanceof com.oplus.systemui.plugins.shared.template.component.module.r) {
                                                                    i26++;
                                                                }
                                                            }
                                                            int size8 = arrayList.size();
                                                            int i28 = 0;
                                                            int i29 = 0;
                                                            while (true) {
                                                                if (i29 < size8) {
                                                                    Object obj3 = arrayList.get(i29);
                                                                    i29++;
                                                                    com.oplus.systemui.plugins.shared.template.component.view.progressBar.a aVar3 = (com.oplus.systemui.plugins.shared.template.component.view.progressBar.a) obj3;
                                                                    if (aVar3 instanceof com.oplus.systemui.plugins.shared.template.component.view.progressBar.b) {
                                                                        if (i28 == i26) {
                                                                            fA = (aVar3.a + aVar3.b) / f;
                                                                        } else {
                                                                            i28++;
                                                                        }
                                                                    }
                                                                }
                                                                int i30 = i22;
                                                                i22 = i21;
                                                                i9 = i30;
                                                            }
                                                        } else {
                                                            i25--;
                                                        }
                                                    }
                                                    Object obj4 = parts.get(i22);
                                                    t tVar4 = obj4 instanceof t ? (t) obj4 : tVar2;
                                                    if (tVar4 != null) {
                                                        fA = tVar4.d;
                                                    } else {
                                                        fA = 0.0f;
                                                    }
                                                    int i31 = i22;
                                                    i22 = i21;
                                                    i9 = i31;
                                                }
                                            } else if (i24 == i5) {
                                                int i32 = i22 + 1;
                                                int size9 = parts.size();
                                                while (true) {
                                                    if (i32 < size9) {
                                                        if (parts.get(i32) instanceof com.oplus.systemui.plugins.shared.template.component.module.r) {
                                                            int i33 = 0;
                                                            for (int i34 = 0; i34 < i32; i34++) {
                                                                if (parts.get(i34) instanceof com.oplus.systemui.plugins.shared.template.component.module.r) {
                                                                    i33++;
                                                                }
                                                            }
                                                            int size10 = arrayList.size();
                                                            int i35 = 0;
                                                            int i36 = 0;
                                                            while (true) {
                                                                if (i36 < size10) {
                                                                    Object obj5 = arrayList.get(i36);
                                                                    i36++;
                                                                    com.oplus.systemui.plugins.shared.template.component.view.progressBar.a aVar4 = (com.oplus.systemui.plugins.shared.template.component.view.progressBar.a) obj5;
                                                                    if (aVar4 instanceof com.oplus.systemui.plugins.shared.template.component.view.progressBar.b) {
                                                                        if (i35 == i33) {
                                                                            com.oplus.systemui.plugins.shared.template.component.view.progressBar.b drawablePoint = (com.oplus.systemui.plugins.shared.template.component.view.progressBar.b) aVar4;
                                                                            Intrinsics.checkNotNullParameter(drawablePoint, "drawablePoint");
                                                                            ArrayList progressPoints = request.l;
                                                                            Intrinsics.checkNotNullParameter(progressPoints, "progressPoints");
                                                                            fA = (i == i2 && !com.heytap.log.core.bean.b.A(i5, progressPoints)) ? drawablePoint.a : (drawablePoint.a + drawablePoint.b) / f;
                                                                        } else {
                                                                            i35++;
                                                                        }
                                                                    }
                                                                }
                                                                int i37 = i22;
                                                                i22 = i21;
                                                                i9 = i37;
                                                            }
                                                        } else {
                                                            i32++;
                                                        }
                                                    }
                                                    Object obj6 = parts.get(i22);
                                                    t tVar5 = obj6 instanceof t ? (t) obj6 : tVar2;
                                                    if (tVar5 != null) {
                                                        fA = tVar5.e;
                                                    } else {
                                                        fA = 0.0f;
                                                    }
                                                    int i38 = i22;
                                                    i22 = i21;
                                                    i9 = i38;
                                                }
                                            } else {
                                                float f24 = tVar3.a;
                                                if (i23 >= i5 || i5 >= i24) {
                                                    f23 += f24;
                                                    i23 = i24;
                                                } else {
                                                    float f25 = tVar3.d;
                                                    fA = com.heytap.log.a.a(tVar3.e, f25, (f9 - f23) / f24, f25);
                                                    i9 = -1;
                                                }
                                            }
                                        }
                                        i22++;
                                        i = i;
                                        i21 = -1;
                                    } else {
                                        fA = 0.0f;
                                        i9 = -1;
                                        i22 = -1;
                                    }
                                    pair = i7 == 0 ? new Pair(arrayList, Float.valueOf(fA)) : new Pair(com.oplus.systemui.plugins.shared.template.component.view.progressBar.n.b(arrayList, i9, i22, fA), Float.valueOf(fA));
                                }
                            } else if (i7 == 0) {
                                pair = new Pair(arrayList, Float.valueOf(f2));
                            } else {
                                float f26 = f2;
                                pair = new Pair(com.oplus.systemui.plugins.shared.template.component.view.progressBar.n.b(arrayList, -1, -1, f26), Float.valueOf(f26));
                            }
                        } else if (i7 == 0) {
                            pair = new Pair(arrayList, Float.valueOf(((com.oplus.systemui.plugins.shared.template.component.view.progressBar.a) L6.h0(arrayList)).b));
                        } else {
                            arrayList2 = new ArrayList(I6.W(arrayList));
                            size = arrayList.size();
                            i8 = 0;
                            while (i8 < size) {
                                Object obj7 = arrayList.get(i8);
                                i8++;
                                cVar = (com.oplus.systemui.plugins.shared.template.component.view.progressBar.a) obj7;
                                if (cVar instanceof com.oplus.systemui.plugins.shared.template.component.view.progressBar.b) {
                                    cVar = new com.oplus.systemui.plugins.shared.template.component.view.progressBar.b(cVar.a, cVar.b, cVar.c, false, ((com.oplus.systemui.plugins.shared.template.component.view.progressBar.b) cVar).e);
                                } else {
                                    if (cVar instanceof com.oplus.systemui.plugins.shared.template.component.view.progressBar.c) {
                                        cVar = new com.oplus.systemui.plugins.shared.template.component.view.progressBar.c(cVar.a, cVar.b, cVar.c, false);
                                    }
                                    arrayList2.add(cVar);
                                }
                                arrayList2.add(cVar);
                            }
                            pair = new Pair(L6.s0(arrayList2), Float.valueOf(((com.oplus.systemui.plugins.shared.template.component.view.progressBar.a) L6.h0(arrayList)).b));
                        }
                        f10 = request.d;
                        com.oplus.systemui.plugins.shared.template.component.view.progressBar.n.a(arrayList, f10);
                        if (pair.c() != arrayList) {
                            com.oplus.systemui.plugins.shared.template.component.view.progressBar.n.a((List) pair.c(), f10);
                        }
                        zIsEmpty = arrayList.isEmpty();
                        f11 = request.e;
                        if (!zIsEmpty) {
                            ((com.oplus.systemui.plugins.shared.template.component.view.progressBar.a) L6.b0(arrayList)).a = f10;
                            ((com.oplus.systemui.plugins.shared.template.component.view.progressBar.a) L6.h0(arrayList)).b = f11;
                        }
                        if (!((Collection) pair.c()).isEmpty() && pair.c() != arrayList) {
                            ((com.oplus.systemui.plugins.shared.template.component.view.progressBar.a) L6.b0((List) pair.c())).a = f10;
                            ((com.oplus.systemui.plugins.shared.template.component.view.progressBar.a) L6.h0((List) pair.c())).b = f11;
                        }
                        float fFloatValue3 = ((Number) pair.d()).floatValue();
                        float f27 = request.h;
                        eVar = new com.oplus.systemui.plugins.shared.template.component.view.progressBar.e(arrayList, (List) pair.c(), f10 + AbstractC0594uc.d(fFloatValue3 - (f27 / f), 0.0f, iG - f27));
                    }
                }
                arrayList = null;
                if (arrayList != null) {
                }
                i5 = request.f;
                i6 = request.g;
                if (i6 > 0) {
                    f9 = i5 / i6;
                } else {
                    f9 = f2;
                }
                if (request.i) {
                    i7 = i2;
                } else {
                    i7 = i2;
                }
                if (f9 >= 1.0f) {
                    if (i7 == 0) {
                        pair = new Pair(arrayList, Float.valueOf(((com.oplus.systemui.plugins.shared.template.component.view.progressBar.a) L6.h0(arrayList)).b));
                    } else {
                        arrayList2 = new ArrayList(I6.W(arrayList));
                        size = arrayList.size();
                        i8 = 0;
                        while (i8 < size) {
                            Object obj8 = arrayList.get(i8);
                            i8++;
                            cVar = (com.oplus.systemui.plugins.shared.template.component.view.progressBar.a) obj8;
                            if (cVar instanceof com.oplus.systemui.plugins.shared.template.component.view.progressBar.b) {
                                cVar = new com.oplus.systemui.plugins.shared.template.component.view.progressBar.b(cVar.a, cVar.b, cVar.c, false, ((com.oplus.systemui.plugins.shared.template.component.view.progressBar.b) cVar).e);
                            } else {
                                if (cVar instanceof com.oplus.systemui.plugins.shared.template.component.view.progressBar.c) {
                                    cVar = new com.oplus.systemui.plugins.shared.template.component.view.progressBar.c(cVar.a, cVar.b, cVar.c, false);
                                }
                                arrayList2.add(cVar);
                            }
                            arrayList2.add(cVar);
                        }
                        pair = new Pair(L6.s0(arrayList2), Float.valueOf(((com.oplus.systemui.plugins.shared.template.component.view.progressBar.a) L6.h0(arrayList)).b));
                    }
                } else if (i7 == 0) {
                    pair = new Pair(arrayList, Float.valueOf(((com.oplus.systemui.plugins.shared.template.component.view.progressBar.a) L6.h0(arrayList)).b));
                } else {
                    arrayList2 = new ArrayList(I6.W(arrayList));
                    size = arrayList.size();
                    i8 = 0;
                    while (i8 < size) {
                        Object obj9 = arrayList.get(i8);
                        i8++;
                        cVar = (com.oplus.systemui.plugins.shared.template.component.view.progressBar.a) obj9;
                        if (cVar instanceof com.oplus.systemui.plugins.shared.template.component.view.progressBar.b) {
                            cVar = new com.oplus.systemui.plugins.shared.template.component.view.progressBar.b(cVar.a, cVar.b, cVar.c, false, ((com.oplus.systemui.plugins.shared.template.component.view.progressBar.b) cVar).e);
                        } else {
                            if (cVar instanceof com.oplus.systemui.plugins.shared.template.component.view.progressBar.c) {
                                cVar = new com.oplus.systemui.plugins.shared.template.component.view.progressBar.c(cVar.a, cVar.b, cVar.c, false);
                            }
                            arrayList2.add(cVar);
                        }
                        arrayList2.add(cVar);
                    }
                    pair = new Pair(L6.s0(arrayList2), Float.valueOf(((com.oplus.systemui.plugins.shared.template.component.view.progressBar.a) L6.h0(arrayList)).b));
                }
                f10 = request.d;
                com.oplus.systemui.plugins.shared.template.component.view.progressBar.n.a(arrayList, f10);
                if (pair.c() != arrayList) {
                    com.oplus.systemui.plugins.shared.template.component.view.progressBar.n.a((List) pair.c(), f10);
                }
                zIsEmpty = arrayList.isEmpty();
                f11 = request.e;
                if (!zIsEmpty) {
                    ((com.oplus.systemui.plugins.shared.template.component.view.progressBar.a) L6.b0(arrayList)).a = f10;
                    ((com.oplus.systemui.plugins.shared.template.component.view.progressBar.a) L6.h0(arrayList)).b = f11;
                }
                if (!((Collection) pair.c()).isEmpty()) {
                    ((com.oplus.systemui.plugins.shared.template.component.view.progressBar.a) L6.b0((List) pair.c())).a = f10;
                    ((com.oplus.systemui.plugins.shared.template.component.view.progressBar.a) L6.h0((List) pair.c())).b = f11;
                }
                float fFloatValue4 = ((Number) pair.d()).floatValue();
                float f28 = request.h;
                eVar = new com.oplus.systemui.plugins.shared.template.component.view.progressBar.e(arrayList, (List) pair.c(), f10 + AbstractC0594uc.d(fFloatValue4 - (f28 / f), 0.0f, iG - f28));
            } else {
                i = i14;
                i2 = 1;
                f = 2.0f;
                f2 = 0.0f;
                th = null;
            }
            arrayList = new ArrayList();
            if (parts == null || !parts.isEmpty()) {
                int size11 = parts.size();
                i3 = 0;
                int i39 = 0;
                while (i39 < size11) {
                    Object obj10 = parts.get(i39);
                    i39++;
                    if ((((com.oplus.systemui.plugins.shared.template.component.module.q) obj10) instanceof com.oplus.systemui.plugins.shared.template.component.module.r) && (i3 = i3 + 1) < 0) {
                        H6.U();
                        throw th;
                    }
                }
            } else {
                i3 = 0;
            }
            int size12 = parts.size();
            int i40 = 0;
            int i41 = 0;
            int i42 = 0;
            while (i40 < size12) {
                com.oplus.systemui.plugins.shared.template.component.module.q qVar3 = (com.oplus.systemui.plugins.shared.template.component.module.q) parts.get(i40);
                Object obj11 = i40 > 0 ? (com.oplus.systemui.plugins.shared.template.component.module.q) parts.get(i40 - 1) : th;
                int i43 = size12;
                Object obj12 = i40 < parts.size() + (-1) ? (com.oplus.systemui.plugins.shared.template.component.module.q) parts.get(i40 + 1) : th;
                int i44 = i40;
                if (qVar3 instanceof com.oplus.systemui.plugins.shared.template.component.module.r) {
                    if (obj11 instanceof t) {
                        i41++;
                    }
                    if (obj12 instanceof t) {
                        i41++;
                    }
                } else if ((qVar3 instanceof t) && (obj12 instanceof t)) {
                    i42++;
                }
                i40 = i44 + 1;
                size12 = i43;
            }
            int i45 = nVar.b;
            int i46 = nVar.c;
            float f29 = (iG - ((i3 * 2) * i15)) - ((i42 * i46) + (i41 * i45));
            StringBuilder sbN = com.heytap.log.a.n("processPartsAndConvertToProgressParts: totalWidth=", iG, i3, ", pointCount=", ", availableForSegments=");
            sbN.append(f29);
            com.oplus.systemui.plugins.common.util.o.d("Template", "ProgressPartsCalculator", sbN.toString(), th, 8);
            ArrayList arrayList4 = new ArrayList();
            int size13 = parts.size();
            int i47 = 0;
            while (i47 < size13) {
                Object obj13 = parts.get(i47);
                i47++;
                if (obj13 instanceof t) {
                    arrayList4.add(obj13);
                }
            }
            int size14 = arrayList4.size();
            double d2 = 0.0d;
            int i48 = 0;
            while (i48 < size14) {
                Object obj14 = arrayList4.get(i48);
                i48++;
                d2 += (double) ((t) obj14).a;
                request = request;
                f29 = f29;
            }
            com.oplus.systemui.plugins.shared.template.component.view.progressBar.d dVar = request;
            float f30 = f29;
            float f31 = (float) d2;
            int size15 = parts.size();
            float f32 = f2;
            int i49 = 0;
            while (i49 < size15) {
                com.oplus.systemui.plugins.shared.template.component.module.q qVar4 = (com.oplus.systemui.plugins.shared.template.component.module.q) parts.get(i49);
                com.oplus.systemui.plugins.shared.template.component.module.q qVar5 = i49 < parts.size() + (-1) ? (com.oplus.systemui.plugins.shared.template.component.module.q) parts.get(i49 + 1) : null;
                if (qVar4 instanceof t) {
                    float f33 = f31 > f2 ? (((t) qVar4).a / f31) * f30 : f2;
                    boolean z2 = qVar5 instanceof com.oplus.systemui.plugins.shared.template.component.module.r;
                    if (z2) {
                        f3 = f31;
                        i4 = size15;
                        if (i49 + 1 == parts.size() - 1) {
                            f7 = (iG - (2 * i15)) - i45;
                            if (f7 < f32) {
                                f7 = f32;
                            }
                        }
                        t tVar6 = (t) qVar4;
                        tVar6.d = f32;
                        tVar6.e = f7;
                        arrayList.add(new com.oplus.systemui.plugins.shared.template.component.view.progressBar.c(f32, f7, tVar6.b, false));
                        if (z2) {
                            f8 = i45;
                        } else if (qVar5 instanceof t) {
                            f8 = i46;
                        } else {
                            f8 = f2;
                        }
                        f32 = f7 + f8;
                    } else {
                        f3 = f31;
                        i4 = size15;
                    }
                    f7 = f32 + f33;
                    t tVar7 = (t) qVar4;
                    tVar7.d = f32;
                    tVar7.e = f7;
                    arrayList.add(new com.oplus.systemui.plugins.shared.template.component.view.progressBar.c(f32, f7, tVar7.b, false));
                    if (z2) {
                        f8 = i45;
                    } else if (qVar5 instanceof t) {
                        f8 = i46;
                    } else {
                        f8 = f2;
                    }
                    f32 = f7 + f8;
                } else {
                    f3 = f31;
                    i4 = size15;
                    if (qVar4 instanceof com.oplus.systemui.plugins.shared.template.component.module.r) {
                        if (i49 == 0) {
                            float f34 = 2 * i15;
                            f4 = qVar5 instanceof t ? i45 + f34 : f34;
                            f5 = f34;
                            f6 = f2;
                        } else {
                            if (i49 == parts.size() - 1) {
                                f4 = iG;
                                f5 = f4;
                            } else {
                                float f35 = (2 * i15) + f32;
                                f4 = qVar5 instanceof t ? i45 + f35 : f35;
                                f5 = f35;
                            }
                            f6 = f32;
                        }
                        com.oplus.systemui.plugins.shared.template.component.module.r rVar2 = (com.oplus.systemui.plugins.shared.template.component.module.r) qVar4;
                        int i50 = rVar2.a;
                        L l2 = rVar2.b;
                        H h2 = l2 instanceof H ? (H) l2 : null;
                        arrayList.add(new com.oplus.systemui.plugins.shared.template.component.view.progressBar.b(f6, f5, i50, false, h2 != null ? h2.a : null));
                        f32 = f4;
                    }
                }
                i49++;
                f31 = f3;
                size15 = i4;
            }
            com.oplus.systemui.plugins.common.util.o.d("Template", "ProgressPartsCalculator", AbstractC0517rj.g(iG, arrayList.size(), "=== Final DrawableParts Summary === totalWidth=", ", totalDrawableParts="), null, 8);
            int size16 = arrayList.size();
            for (int i51 = 0; i51 < size16; i51++) {
                com.oplus.systemui.plugins.shared.template.component.view.progressBar.a aVar5 = (com.oplus.systemui.plugins.shared.template.component.view.progressBar.a) arrayList.get(i51);
                if (aVar5 instanceof com.oplus.systemui.plugins.shared.template.component.view.progressBar.c) {
                    float f36 = aVar5.a;
                    float f37 = aVar5.b;
                    com.oplus.systemui.plugins.common.util.o.d("Template", "ProgressPartsCalculator", "DrawableSegment[" + i51 + "]: start=" + f36 + ", end=" + f37 + ", width=" + (f37 - f36), null, 8);
                } else if (aVar5 instanceof com.oplus.systemui.plugins.shared.template.component.view.progressBar.b) {
                    float f38 = aVar5.a;
                    float f39 = aVar5.b;
                    com.oplus.systemui.plugins.common.util.o.d("Template", "ProgressPartsCalculator", "DrawablePoint[" + i51 + "]: start=" + f38 + ", end=" + f39 + ", width=" + (f39 - f38), null, 8);
                }
            }
            request = dVar;
            i5 = request.f;
            i6 = request.g;
            if (i6 > 0) {
                f9 = i5 / i6;
            } else {
                f9 = f2;
            }
            if (request.i) {
                i7 = i2;
            } else {
                i7 = i2;
            }
            if (f9 >= 1.0f) {
                if (i7 == 0) {
                    pair = new Pair(arrayList, Float.valueOf(((com.oplus.systemui.plugins.shared.template.component.view.progressBar.a) L6.h0(arrayList)).b));
                } else {
                    arrayList2 = new ArrayList(I6.W(arrayList));
                    size = arrayList.size();
                    i8 = 0;
                    while (i8 < size) {
                        Object obj15 = arrayList.get(i8);
                        i8++;
                        cVar = (com.oplus.systemui.plugins.shared.template.component.view.progressBar.a) obj15;
                        if (cVar instanceof com.oplus.systemui.plugins.shared.template.component.view.progressBar.b) {
                            cVar = new com.oplus.systemui.plugins.shared.template.component.view.progressBar.b(cVar.a, cVar.b, cVar.c, false, ((com.oplus.systemui.plugins.shared.template.component.view.progressBar.b) cVar).e);
                        } else {
                            if (cVar instanceof com.oplus.systemui.plugins.shared.template.component.view.progressBar.c) {
                                cVar = new com.oplus.systemui.plugins.shared.template.component.view.progressBar.c(cVar.a, cVar.b, cVar.c, false);
                            }
                            arrayList2.add(cVar);
                        }
                        arrayList2.add(cVar);
                    }
                    pair = new Pair(L6.s0(arrayList2), Float.valueOf(((com.oplus.systemui.plugins.shared.template.component.view.progressBar.a) L6.h0(arrayList)).b));
                }
            } else if (i7 == 0) {
                pair = new Pair(arrayList, Float.valueOf(((com.oplus.systemui.plugins.shared.template.component.view.progressBar.a) L6.h0(arrayList)).b));
            } else {
                arrayList2 = new ArrayList(I6.W(arrayList));
                size = arrayList.size();
                i8 = 0;
                while (i8 < size) {
                    Object obj16 = arrayList.get(i8);
                    i8++;
                    cVar = (com.oplus.systemui.plugins.shared.template.component.view.progressBar.a) obj16;
                    if (cVar instanceof com.oplus.systemui.plugins.shared.template.component.view.progressBar.b) {
                        cVar = new com.oplus.systemui.plugins.shared.template.component.view.progressBar.b(cVar.a, cVar.b, cVar.c, false, ((com.oplus.systemui.plugins.shared.template.component.view.progressBar.b) cVar).e);
                    } else {
                        if (cVar instanceof com.oplus.systemui.plugins.shared.template.component.view.progressBar.c) {
                            cVar = new com.oplus.systemui.plugins.shared.template.component.view.progressBar.c(cVar.a, cVar.b, cVar.c, false);
                        }
                        arrayList2.add(cVar);
                    }
                    arrayList2.add(cVar);
                }
                pair = new Pair(L6.s0(arrayList2), Float.valueOf(((com.oplus.systemui.plugins.shared.template.component.view.progressBar.a) L6.h0(arrayList)).b));
            }
            f10 = request.d;
            com.oplus.systemui.plugins.shared.template.component.view.progressBar.n.a(arrayList, f10);
            if (pair.c() != arrayList) {
                com.oplus.systemui.plugins.shared.template.component.view.progressBar.n.a((List) pair.c(), f10);
            }
            zIsEmpty = arrayList.isEmpty();
            f11 = request.e;
            if (!zIsEmpty) {
                ((com.oplus.systemui.plugins.shared.template.component.view.progressBar.a) L6.b0(arrayList)).a = f10;
                ((com.oplus.systemui.plugins.shared.template.component.view.progressBar.a) L6.h0(arrayList)).b = f11;
            }
            if (!((Collection) pair.c()).isEmpty()) {
                ((com.oplus.systemui.plugins.shared.template.component.view.progressBar.a) L6.b0((List) pair.c())).a = f10;
                ((com.oplus.systemui.plugins.shared.template.component.view.progressBar.a) L6.h0((List) pair.c())).b = f11;
            }
            float fFloatValue5 = ((Number) pair.d()).floatValue();
            float f210 = request.h;
            eVar = new com.oplus.systemui.plugins.shared.template.component.view.progressBar.e(arrayList, (List) pair.c(), f10 + AbstractC0594uc.d(fFloatValue5 - (f210 / f), 0.0f, iG - f210));
        }
        if (eVar == null) {
            return;
        }
        this.h = eVar.a;
        this.i = eVar.b;
        this.g = eVar.c;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        ValueAnimator valueAnimator;
        super.onAttachedToWindow();
        j(this.p);
        if (this.F || (valueAnimator = this.E) == null) {
            return;
        }
        valueAnimator.start();
        this.F = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        b();
        com.oplus.systemui.plugins.shared.template.component.view.coniclight.c cVar = this.N;
        if (cVar != null) {
            com.oplus.systemui.plugins.shared.template.component.view.coniclight.f fVar = cVar.c;
            if (fVar != null) {
                fVar.b();
            }
            cVar.c = null;
            cVar.b = null;
            cVar.d = false;
            cVar.f = false;
            cVar.g = false;
            cVar.h = false;
            cVar.i = Float.NaN;
            cVar.j = Float.NaN;
        }
        this.N = null;
        super.onDetachedFromWindow();
    }

    /* JADX WARN: Code duplicated, block: B:31:0x009d  */
    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        Pair pair;
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        com.heytap.log.appender.a aVar = this.D;
        ProgressBarSubView progressBarSubView = (ProgressBarSubView) aVar.c;
        if (progressBarSubView.getMeasuredWidth() != 0 && progressBarSubView.getMeasuredHeight() != 0 && !progressBarSubView.i.isEmpty()) {
            ArrayList arrayListO = aVar.o();
            int size = progressBarSubView.i.size();
            int i6 = 0;
            for (int i7 = 0; i7 < size; i7++) {
                com.oplus.systemui.plugins.shared.template.component.view.progressBar.a aVar2 = (com.oplus.systemui.plugins.shared.template.component.view.progressBar.a) progressBarSubView.i.get(i7);
                if (aVar2 instanceof com.oplus.systemui.plugins.shared.template.component.view.progressBar.b) {
                    LinkedHashMap linkedHashMap = (LinkedHashMap) aVar.d;
                    TextView textView = (TextView) linkedHashMap.get(Integer.valueOf(i6));
                    ViewGroup.LayoutParams layoutParams = textView != null ? textView.getLayoutParams() : null;
                    FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
                    M m = (M) L6.d0(progressBarSubView.getProgressPoints(), i6);
                    String strC = aVar.C(m, i6);
                    if (textView != null && layoutParams2 != null && textView.getVisibility() == 0 && strC != null) {
                        float f = (aVar2.a + aVar2.b) / 2.0f;
                        Intrinsics.checkNotNull(m);
                        int iN = aVar.n(aVar.l(i6, f, arrayListO, m).b, strC);
                        if (i6 != progressBarSubView.getProgressPoints().size() - 1) {
                            z2 = false;
                        } else if (m.a == progressBarSubView.getProgressMax()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        boolean z3 = progressBarSubView.getLayoutDirection() == 1;
                        if (z2) {
                            progressBarSubView.getLabelTextPaint$SystemUIPlugin_release().setTextSize(progressBarSubView.d());
                            progressBarSubView.getLabelTextPaint$SystemUIPlugin_release().setTypeface(Typeface.create("sans-serif-medium", 0));
                            int iMeasureText = (int) progressBarSubView.getLabelTextPaint$SystemUIPlugin_release().measureText(strC);
                            if (iMeasureText <= iN) {
                                iN = iMeasureText;
                            }
                            int paddingStart = progressBarSubView.getPaddingStart();
                            int iF = (int) progressBarSubView.f();
                            if (!z3 && (i5 = iF - iN) >= paddingStart) {
                                paddingStart = i5;
                            }
                            pair = new Pair(Integer.valueOf(paddingStart), Integer.valueOf(iN));
                        } else {
                            int paddingStart2 = progressBarSubView.getPaddingStart();
                            int iF2 = (int) progressBarSubView.f();
                            int iE = AbstractC0594uc.e(layoutParams2.leftMargin, paddingStart2, iF2);
                            TextView textView2 = (TextView) linkedHashMap.get(Integer.valueOf(i6));
                            if (textView2 != null) {
                                iN = textView2.getMeasuredWidth();
                            }
                            int i8 = iF2 - iE;
                            if (iN > i8) {
                                iN = i8;
                            }
                            pair = new Pair(Integer.valueOf(iE), Integer.valueOf(iN));
                        }
                        int iIntValue = ((Number) pair.a()).intValue();
                        int iIntValue2 = ((Number) pair.b()).intValue();
                        int iE2 = AbstractC0594uc.e(layoutParams2.topMargin, 0, progressBarSubView.getMeasuredHeight());
                        textView.layout(iIntValue, iE2, iIntValue2 + iIntValue, textView.getMeasuredHeight() + iE2);
                    }
                    i6++;
                }
            }
        }
        AppCompatTextView appCompatTextView = (AppCompatTextView) aVar.e;
        if (appCompatTextView == null || progressBarSubView.getMeasuredWidth() == 0 || progressBarSubView.getMeasuredHeight() == 0) {
            return;
        }
        int measuredWidth = (progressBarSubView.getMeasuredWidth() - progressBarSubView.getPaddingStart()) - progressBarSubView.getPaddingEnd();
        int i9 = measuredWidth >= 0 ? measuredWidth : 0;
        int measuredHeight = appCompatTextView.getMeasuredHeight();
        int paddingStart3 = progressBarSubView.getPaddingStart();
        int measuredHeight2 = progressBarSubView.getMeasuredHeight() - measuredHeight;
        appCompatTextView.layout(paddingStart3, measuredHeight2, i9 + paddingStart3, measuredHeight + measuredHeight2);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) throws Throwable {
        int i3;
        com.oplus.systemui.plugins.shared.template.component.view.progressBar.m mVar;
        com.oplus.systemui.plugins.shared.template.component.view.progressBar.m mVar2;
        Integer num;
        boolean z;
        M m;
        String strC;
        int iIntValue;
        Integer num2;
        View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        o data = this.p;
        int dimensionPixelSize = this.r;
        com.heytap.log.log.h hVar = this.C;
        hVar.getClass();
        Intrinsics.checkNotNullParameter(data, "data");
        Resources resources = (Resources) hVar.b;
        resources.getDimensionPixelSize(R.dimen.custom_point_radius);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.point_label_text_size);
        int dimensionPixelSize3 = resources.getDimensionPixelSize(R.dimen.point_label_margin_top);
        boolean zR = com.heytap.log.log.h.r(data);
        boolean z2 = true;
        if (data.n) {
            i3 = 0;
            int i4 = data.j;
            boolean z3 = data.m;
            if (z3) {
                dimensionPixelSize = i4 == 1 ? resources.getDimensionPixelSize(R.dimen.card_progress_nodes_container_unified) : resources.getDimensionPixelSize(R.dimen.card_progress_nodes_container_discrete);
            }
            int dimensionPixelSize4 = resources.getDimensionPixelSize(R.dimen.card_progress_section_height);
            int dimensionPixelSize5 = resources.getDimensionPixelSize(R.dimen.card_progress_nodes_top_padding);
            int dimensionPixelSize6 = resources.getDimensionPixelSize(R.dimen.card_progress_label_text_size);
            int dimensionPixelSize7 = i4 == 1 ? resources.getDimensionPixelSize(R.dimen.card_progress_label_margin_unified) : resources.getDimensionPixelSize(R.dimen.card_progress_label_margin_discrete);
            int i5 = dimensionPixelSize < 0 ? 0 : dimensionPixelSize;
            if (z3 && zR) {
                mVar2 = new com.oplus.systemui.plugins.shared.template.component.view.progressBar.m(dimensionPixelSize5 + i5 + dimensionPixelSize7 + hVar.o(dimensionPixelSize6), dimensionPixelSize5, i5, dimensionPixelSize6, dimensionPixelSize7);
            } else {
                if (zR) {
                    int iO = dimensionPixelSize4 - hVar.o(dimensionPixelSize6);
                    if (iO < 0) {
                        iO = 0;
                    }
                    int i6 = (int) ((iO - i5) / 2.0f);
                    mVar = new com.oplus.systemui.plugins.shared.template.component.view.progressBar.m(dimensionPixelSize4, i6 < 0 ? 0 : i6, i5, dimensionPixelSize6, 0);
                } else {
                    int i7 = (int) ((dimensionPixelSize4 - i5) / 2.0f);
                    mVar = new com.oplus.systemui.plugins.shared.template.component.view.progressBar.m(dimensionPixelSize4, i7 < 0 ? 0 : i7, i5, dimensionPixelSize6, 0);
                }
                mVar2 = mVar;
            }
        } else {
            int iO2 = zR ? (zR ? hVar.o(dimensionPixelSize2) : 0) + dimensionPixelSize3 : 0;
            int i8 = this.s;
            i3 = 0;
            mVar2 = new com.oplus.systemui.plugins.shared.template.component.view.progressBar.m(iO2 + i8, 0, i8, dimensionPixelSize2, dimensionPixelSize3);
        }
        hVar.e = mVar2;
        int i9 = mVar2.a;
        if (mode == Integer.MIN_VALUE ? i9 <= size2 : mode != 1073741824) {
            size2 = i9;
        }
        setMeasuredDimension(size, size2);
        if (size <= 0 || Build.VERSION.SDK_INT < 36) {
            num = null;
        } else {
            k();
            com.heytap.log.appender.a aVar = this.D;
            LinkedHashMap linkedHashMap = (LinkedHashMap) aVar.d;
            boolean zIsEmpty = linkedHashMap.isEmpty();
            ProgressBarSubView progressBarSubView = (ProgressBarSubView) aVar.c;
            if (!zIsEmpty && progressBarSubView.getMeasuredWidth() != 0 && progressBarSubView.getMeasuredHeight() != 0 && !progressBarSubView.i.isEmpty()) {
                ArrayList arrayListO = aVar.o();
                int size3 = progressBarSubView.i.size();
                int i10 = i3;
                int i11 = i10;
                while (i10 < size3) {
                    com.oplus.systemui.plugins.shared.template.component.view.progressBar.a aVar2 = (com.oplus.systemui.plugins.shared.template.component.view.progressBar.a) progressBarSubView.i.get(i10);
                    if (aVar2 instanceof com.oplus.systemui.plugins.shared.template.component.view.progressBar.b) {
                        TextView textView = (TextView) linkedHashMap.get(Integer.valueOf(i11));
                        if (textView == null || (strC = aVar.C((m = (M) L6.d0(progressBarSubView.getProgressPoints(), i11)), i11)) == null) {
                            i11++;
                            z = z2;
                        } else {
                            float f = (aVar2.a + aVar2.b) / 2.0f;
                            Intrinsics.checkNotNull(m);
                            com.oplus.systemui.plugins.shared.template.component.view.progressBar.j jVarL = aVar.l(i11, f, arrayListO, m);
                            int iN = aVar.n(jVarL.b, strC);
                            w wVar = m.d;
                            com.oplus.systemui.plugins.shared.template.component.model.r rVar = wVar != null ? wVar.a : null;
                            C0860p c0860p = rVar instanceof C0860p ? (C0860p) rVar : null;
                            textView.setText(strC);
                            textView.setTextSize(progressBarSubView.d() / progressBarSubView.getResources().getDisplayMetrics().scaledDensity);
                            if (((com.oplus.systemui.plugins.shared.template.component.view.progressBar.b) aVar2).d) {
                                iIntValue = progressBarSubView.getPointLabelUnreachedColor$SystemUIPlugin_release();
                            } else {
                                iIntValue = (c0860p == null || (num2 = c0860p.b) == null) ? -1 : num2.intValue();
                            }
                            textView.setTextColor(iIntValue);
                            int i12 = jVarL.c;
                            textView.setGravity(i12);
                            textView.setVisibility(0);
                            Integer num3 = c0860p != null ? c0860p.g : null;
                            textView.setSelected(false);
                            textView.setMarqueeRepeatLimit(0);
                            if ((num3 != null ? num3.intValue() : 0) > 0) {
                                textView.setSingleLine(true);
                                textView.setEllipsize(TextUtils.TruncateAt.MARQUEE);
                                textView.setMarqueeRepeatLimit(1);
                                textView.setSelected(true);
                            } else {
                                textView.setSingleLine(true);
                                textView.setEllipsize(null);
                                textView.setMarqueeRepeatLimit(0);
                                textView.setSelected(false);
                                textView.setMaxWidth(iN);
                                textView.setHorizontallyScrolling(true);
                            }
                            com.oplus.systemui.plugins.shared.template.component.view.progressBar.m progressLayoutMetrics$SystemUIPlugin_release = progressBarSubView.getProgressLayoutMetrics$SystemUIPlugin_release();
                            int i13 = progressLayoutMetrics$SystemUIPlugin_release.e + progressLayoutMetrics$SystemUIPlugin_release.b + progressLayoutMetrics$SystemUIPlugin_release.c;
                            ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
                            FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
                            if (layoutParams2 == null) {
                                layoutParams2 = new FrameLayout.LayoutParams(0, 0);
                                textView.setLayoutParams(layoutParams2);
                            }
                            layoutParams2.width = iN;
                            layoutParams2.height = -2;
                            int paddingStart = progressBarSubView.getPaddingStart();
                            int iF = (int) progressBarSubView.f();
                            int i14 = jVarL.a;
                            layoutParams2.leftMargin = AbstractC0594uc.e(i14, paddingStart, iF);
                            if (i13 < 0) {
                                i13 = 0;
                            }
                            layoutParams2.topMargin = i13;
                            if (progressBarSubView.getLayoutDirection() == 1) {
                                layoutParams2.leftMargin = AbstractC0594uc.e((int) ((progressBarSubView.f() - i14) - iN), progressBarSubView.getPaddingStart(), (int) progressBarSubView.f());
                                if (i12 == 8388611) {
                                    i12 = 8388613;
                                } else if (i12 == 8388613) {
                                    i12 = 8388611;
                                }
                                layoutParams2.gravity = i12;
                            } else {
                                layoutParams2.gravity = i12;
                            }
                            textView.setLayoutParams(layoutParams2);
                            int iG = progressBarSubView.g();
                            if (iN > iG) {
                                iN = iG;
                            }
                            textView.measure(View.MeasureSpec.makeMeasureSpec(iN, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
                            z = true;
                            textView.setHorizontalFadingEdgeEnabled(true);
                            textView.setFadingEdgeLength(progressBarSubView.getPointLabelMarqueeFadeLength$SystemUIPlugin_release());
                            textView.setForeground(null);
                            i11++;
                        }
                    } else {
                        z = z2;
                    }
                    i10++;
                    z2 = z;
                    linkedHashMap = linkedHashMap;
                }
            }
            num = null;
            AppCompatTextView appCompatTextView = (AppCompatTextView) aVar.e;
            if (appCompatTextView != null) {
                int measuredWidth = (progressBarSubView.getMeasuredWidth() - progressBarSubView.getPaddingStart()) - progressBarSubView.getPaddingEnd();
                if (measuredWidth < 0) {
                    measuredWidth = 0;
                }
                appCompatTextView.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
            }
        }
        com.oplus.systemui.plugins.shared.template.component.view.progressBar.m mVar3 = (com.oplus.systemui.plugins.shared.template.component.view.progressBar.m) hVar.e;
        int i15 = mVar3.c;
        Integer numValueOf = Integer.valueOf(i15);
        if (i15 <= 0) {
            numValueOf = num;
        }
        com.oplus.systemui.plugins.shared.template.component.view.progressBar.l lVar = new com.oplus.systemui.plugins.shared.template.component.view.progressBar.l(mVar3.b, numValueOf != null ? numValueOf.intValue() : this.s);
        if (Intrinsics.areEqual(lVar, (com.oplus.systemui.plugins.shared.template.component.view.progressBar.l) hVar.f)) {
            return;
        }
        hVar.f = lVar;
        ((m) hVar.d).invoke();
    }

    public final void setCanStartAnimation(boolean z) {
        this.G = z;
    }

    public final void setGxValue(float f) {
        this.b = f;
    }

    public final void setIndeterminateColor(int i) {
        this.f = i;
    }

    public final void setOnBottomLabelVisibilityChangedListener(Function0<Unit> function0) {
        this.A = function0;
    }

    public final void setOnProgressBandLayoutChangedListener(Function0<Unit> function0) {
        this.B = function0;
    }

    public final void setOnProgressListener(l onProgressListener) {
        Intrinsics.checkNotNullParameter(onProgressListener, "onProgressListener");
        this.m = onProgressListener;
    }

    public final void setProgress(int i) {
        this.d = i;
    }

    /* JADX WARN: Code duplicated, block: B:297:0x04b1  */
    /* JADX WARN: Code duplicated, block: B:299:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:7:0x0043  */
    public final void setProgressBarViewData(o newData) throws Throwable {
        boolean z;
        int i;
        int i2;
        boolean z2;
        CharSequence charSequenceG;
        CharSequence charSequenceG2;
        boolean z3;
        CharSequence charSequenceG3;
        CharSequence charSequenceG4;
        w wVar;
        w wVar2;
        int i3;
        AppCompatTextView appCompatTextView;
        Function0 function0;
        Integer num;
        w wVar3;
        CharSequence charSequenceG5;
        String string;
        Object obj;
        CharSequence charSequenceG6;
        Intrinsics.checkNotNullParameter(newData, "data");
        o oldData = this.p;
        com.heytap.log.appender.a aVar = this.D;
        boolean z4 = aVar.z();
        this.C.getClass();
        Intrinsics.checkNotNullParameter(oldData, "oldData");
        Intrinsics.checkNotNullParameter(newData, "newData");
        boolean zR = com.heytap.log.log.h.r(oldData);
        boolean zR2 = com.heytap.log.log.h.r(newData);
        List list = oldData.h;
        int i4 = newData.d;
        int i5 = newData.i;
        List list2 = newData.a;
        List list3 = newData.h;
        if (zR != zR2) {
            z2 = true;
            z = true;
        } else {
            z = true;
            if (oldData.n != newData.n) {
                z2 = true;
            } else {
                boolean z5 = newData.m;
                boolean z6 = oldData.m;
                if (z6 == z5) {
                    if (!z6) {
                        com.oplus.systemui.plugins.shared.template.component.model.r rVar = oldData.o;
                        C0860p c0860p = rVar instanceof C0860p ? (C0860p) rVar : null;
                        String string2 = (c0860p == null || (charSequenceG2 = c0860p.g()) == null) ? null : charSequenceG2.toString();
                        com.oplus.systemui.plugins.shared.template.component.model.r rVar2 = newData.o;
                        C0860p c0860p2 = rVar2 instanceof C0860p ? (C0860p) rVar2 : null;
                        if (!Intrinsics.areEqual(string2, (c0860p2 == null || (charSequenceG = c0860p2.g()) == null) ? null : charSequenceG.toString())) {
                            z2 = true;
                        }
                    }
                    if (list.size() == list3.size()) {
                        List list4 = oldData.a;
                        if (list4 == null || !list4.isEmpty()) {
                            Iterator it = list4.iterator();
                            i = 0;
                            while (it.hasNext()) {
                                List list5 = list4;
                                if ((((com.oplus.systemui.plugins.shared.template.component.module.q) it.next()) instanceof t) && (i = i + 1) < 0) {
                                    H6.U();
                                    throw null;
                                }
                                list4 = list5;
                            }
                        } else {
                            i = 0;
                        }
                        List list6 = list4;
                        if (list2 == null || !list2.isEmpty()) {
                            Iterator it2 = list2.iterator();
                            i2 = 0;
                            while (it2.hasNext()) {
                                Iterator it3 = it2;
                                if ((((com.oplus.systemui.plugins.shared.template.component.module.q) it2.next()) instanceof t) && (i2 = i2 + 1) < 0) {
                                    H6.U();
                                    throw null;
                                }
                                it2 = it3;
                            }
                        } else {
                            i2 = 0;
                        }
                        if (i == i2 && list6.size() == list2.size() && oldData.i == i5 && oldData.j == newData.j && oldData.d == i4 && com.heytap.log.log.h.l(list) == com.heytap.log.log.h.l(list3)) {
                            if (zR && zR2) {
                                int size = list.size();
                                int i6 = 0;
                                while (true) {
                                    if (i6 < size) {
                                        if (Intrinsics.areEqual(com.heytap.log.log.h.p((M) L6.d0(list, i6)), com.heytap.log.log.h.p((M) L6.d0(list3, i6)))) {
                                            i6++;
                                        } else {
                                            z2 = true;
                                        }
                                    }
                                }
                            }
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                    } else {
                        z2 = true;
                    }
                } else {
                    z2 = true;
                }
            }
        }
        Intrinsics.checkNotNullParameter(oldData, "oldData");
        Intrinsics.checkNotNullParameter(newData, "newData");
        if (list.size() != list3.size()) {
            z3 = z;
            break;
        }
        int size2 = list.size();
        int i7 = 0;
        while (true) {
            if (i7 >= size2) {
                z3 = false;
                break;
            }
            M m = (M) L6.d0(list, i7);
            M m2 = (M) L6.d0(list3, i7);
            com.oplus.systemui.plugins.shared.template.component.model.r rVar3 = (m == null || (wVar2 = m.d) == null) ? null : wVar2.a;
            C0860p c0860p3 = rVar3 instanceof C0860p ? (C0860p) rVar3 : null;
            com.oplus.systemui.plugins.shared.template.component.model.r rVar4 = (m2 == null || (wVar = m2.d) == null) ? null : wVar.a;
            C0860p c0860p4 = rVar4 instanceof C0860p ? (C0860p) rVar4 : null;
            String string3 = (c0860p3 == null || (charSequenceG4 = c0860p3.g()) == null) ? null : charSequenceG4.toString();
            String string4 = (c0860p4 == null || (charSequenceG3 = c0860p4.g()) == null) ? null : charSequenceG3.toString();
            if ((!((string3 == null || StringsKt.isBlank(string3)) ? z : false)) != (!((string4 == null || StringsKt.isBlank(string4)) ? z : false))) {
                z3 = z;
                break;
            }
            i7++;
        }
        this.p = newData;
        int i8 = newData.b;
        this.d = i8;
        int i9 = newData.c;
        this.c = i9;
        this.n = i4;
        this.o = newData.e;
        this.f = newData.f;
        this.e = com.heytap.log.strategy.f.F(i8, i9);
        ArrayList arrayList = this.j;
        arrayList.clear();
        arrayList.addAll(list2);
        ArrayList arrayList2 = this.k;
        arrayList2.clear();
        arrayList2.addAll(newData.g);
        ArrayList progressPoints = this.l;
        progressPoints.clear();
        progressPoints.addAll(list3);
        if (!this.H) {
            ValueAnimator valueAnimator = this.M;
            if (valueAnimator == null || valueAnimator.isRunning() != z) {
                if (!com.heytap.log.core.bean.b.y(i8, progressPoints)) {
                    this.I = -1;
                    this.J = 0.0f;
                    this.K = false;
                    this.L = false;
                } else if (!this.K || this.I != i8) {
                    this.I = i8;
                    this.J = 1.0f;
                    this.K = true;
                    Intrinsics.checkNotNullParameter(progressPoints, "progressPoints");
                    Integer num2 = (Integer) L6.i0(com.heytap.log.core.bean.b.I(progressPoints));
                    this.L = num2 != null && i8 == num2.intValue();
                }
            } else if (i8 != this.I) {
                b();
                this.I = -1;
                this.J = 0.0f;
                this.K = false;
                this.L = false;
            }
        } else if (com.heytap.log.core.bean.b.y(i8, progressPoints) && (!this.K || this.I != i8)) {
            this.I = i8;
            this.J = 0.0f;
            this.K = false;
            Intrinsics.checkNotNullParameter(progressPoints, "progressPoints");
            Integer num3 = (Integer) L6.i0(com.heytap.log.core.bean.b.I(progressPoints));
            this.L = (num3 != null && i8 == num3.intValue()) ? z : false;
        }
        int iMin = this.q;
        if (i5 > 0) {
            iMin = Math.min((int) TypedValue.applyDimension(1, i5, getContext().getResources().getDisplayMetrics()), iMin);
        }
        this.r = iMin;
        j(newData);
        if (this.O && !this.P) {
            int i10 = this.c;
            if (2 <= i10) {
                i10 = 2;
            }
            if (this.d >= i10) {
                this.P = true;
                com.oplus.systemui.plugins.shared.template.component.view.coniclight.c cVarC = c();
                if (cVarC != null && cVarC.d) {
                    cVarC.g = true;
                    if (cVarC.e) {
                        cVarC.e();
                    } else {
                        cVarC.g();
                    }
                    cVarC.a.invoke();
                }
            }
        }
        if (getMeasuredWidth() > 0 && Build.VERSION.SDK_INT >= 36) {
            k();
        }
        ProgressBarSubView progressBarSubView = (ProgressBarSubView) aVar.c;
        LinkedHashMap linkedHashMap = (LinkedHashMap) aVar.d;
        if (z3) {
            Iterator<M> it4 = progressBarSubView.getProgressPoints().iterator();
            int i11 = 0;
            while (it4.hasNext()) {
                w wVar4 = it4.next().d;
                com.oplus.systemui.plugins.shared.template.component.model.r rVar5 = wVar4 != null ? wVar4.a : null;
                C0860p c0860p5 = rVar5 instanceof C0860p ? (C0860p) rVar5 : null;
                String string5 = (c0860p5 == null || (charSequenceG6 = c0860p5.g()) == null) ? null : charSequenceG6.toString();
                if (string5 == null || StringsKt.isBlank(string5)) {
                    TextView textView = (TextView) linkedHashMap.remove(Integer.valueOf(i11));
                    if (textView != null) {
                        progressBarSubView.removeView(textView);
                    }
                } else {
                    Integer numValueOf = Integer.valueOf(i11);
                    Object obj2 = linkedHashMap.get(numValueOf);
                    if (obj2 == null) {
                        obj = obj2;
                        AppCompatTextView appCompatTextViewS = aVar.s();
                        progressBarSubView.addView(appCompatTextViewS);
                        linkedHashMap.put(numValueOf, appCompatTextViewS);
                        obj = appCompatTextViewS;
                    }
                    obj = obj2;
                    TextView textView2 = (TextView) obj;
                    textView2.setText(string5);
                    textView2.setVisibility(0);
                }
                i11++;
            }
            Set setU0 = L6.u0(AbstractC0594uc.I(0, progressBarSubView.getProgressPoints().size()));
            Set setKeySet = linkedHashMap.keySet();
            ArrayList arrayList3 = new ArrayList();
            for (Object obj3 : setKeySet) {
                if (!setU0.contains(Integer.valueOf(((Number) obj3).intValue()))) {
                    arrayList3.add(obj3);
                }
            }
            int size3 = arrayList3.size();
            int i12 = 0;
            while (i12 < size3) {
                Object obj4 = arrayList3.get(i12);
                i12++;
                TextView textView3 = (TextView) linkedHashMap.remove(Integer.valueOf(((Number) obj4).intValue()));
                if (textView3 != null) {
                    progressBarSubView.removeView(textView3);
                }
            }
        }
        if (!progressBarSubView.getProgressViewData$SystemUIPlugin_release().n || progressBarSubView.getProgressViewData$SystemUIPlugin_release().m) {
            i3 = 0;
            appCompatTextView = (AppCompatTextView) aVar.e;
            if (appCompatTextView != null) {
                progressBarSubView.removeView(appCompatTextView);
            }
            aVar.e = null;
        } else {
            com.oplus.systemui.plugins.shared.template.component.model.r rVar6 = progressBarSubView.getProgressViewData$SystemUIPlugin_release().o;
            C0860p c0860p6 = rVar6 instanceof C0860p ? (C0860p) rVar6 : null;
            CharSequence charSequenceG7 = c0860p6 != null ? c0860p6.g() : null;
            if (charSequenceG7 == null || StringsKt.isBlank(charSequenceG7)) {
                i3 = 0;
                appCompatTextView = (AppCompatTextView) aVar.e;
                if (appCompatTextView != null) {
                    progressBarSubView.removeView(appCompatTextView);
                }
                aVar.e = null;
            } else {
                com.oplus.systemui.plugins.shared.template.component.model.r rVar7 = progressBarSubView.getProgressViewData$SystemUIPlugin_release().o;
                C0860p c0860p7 = rVar7 instanceof C0860p ? (C0860p) rVar7 : null;
                if (c0860p7 == null || (charSequenceG5 = c0860p7.g()) == null || (string = charSequenceG5.toString()) == null) {
                    i3 = 0;
                } else {
                    AppCompatTextView appCompatTextViewS2 = (AppCompatTextView) aVar.e;
                    if (appCompatTextViewS2 == null) {
                        appCompatTextViewS2 = aVar.s();
                        aVar.e = appCompatTextViewS2;
                        progressBarSubView.addView(appCompatTextViewS2);
                    }
                    appCompatTextViewS2.setText(string);
                    Integer num4 = c0860p7.b;
                    appCompatTextViewS2.setTextColor(num4 != null ? num4.intValue() : -1);
                    appCompatTextViewS2.setTextSize(progressBarSubView.d() / progressBarSubView.getResources().getDisplayMetrics().scaledDensity);
                    appCompatTextViewS2.setGravity(81);
                    appCompatTextViewS2.setVisibility(0);
                    ViewGroup.LayoutParams layoutParams = appCompatTextViewS2.getLayoutParams();
                    FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
                    if (layoutParams2 == null) {
                        layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
                        appCompatTextViewS2.setLayoutParams(layoutParams2);
                    }
                    layoutParams2.width = -1;
                    layoutParams2.height = -2;
                    layoutParams2.setMarginStart(progressBarSubView.getPaddingStart());
                    layoutParams2.setMarginEnd(progressBarSubView.getPaddingEnd());
                    i3 = 0;
                    layoutParams2.topMargin = 0;
                    layoutParams2.gravity = 81;
                    appCompatTextViewS2.setLayoutParams(layoutParams2);
                }
            }
        }
        if (!this.i.isEmpty() && !linkedHashMap.isEmpty() && !progressBarSubView.i.isEmpty() && progressBarSubView.getMeasuredWidth() != 0 && progressBarSubView.getMeasuredHeight() != 0 && !progressBarSubView.i.isEmpty()) {
            int size4 = progressBarSubView.i.size();
            int i13 = i3;
            while (i3 < size4) {
                com.oplus.systemui.plugins.shared.template.component.view.progressBar.a aVar2 = (com.oplus.systemui.plugins.shared.template.component.view.progressBar.a) progressBarSubView.i.get(i3);
                if (aVar2 instanceof com.oplus.systemui.plugins.shared.template.component.view.progressBar.b) {
                    TextView textView4 = (TextView) linkedHashMap.get(Integer.valueOf(i13));
                    if (textView4 != null) {
                        M m3 = (M) L6.d0(progressBarSubView.getProgressPoints(), i13);
                        com.oplus.systemui.plugins.shared.template.component.model.r rVar8 = (m3 == null || (wVar3 = m3.d) == null) ? null : wVar3.a;
                        C0860p c0860p8 = rVar8 instanceof C0860p ? (C0860p) rVar8 : null;
                        textView4.setTextColor(((com.oplus.systemui.plugins.shared.template.component.view.progressBar.b) aVar2).d ? progressBarSubView.getPointLabelUnreachedColor$SystemUIPlugin_release() : (c0860p8 == null || (num = c0860p8.b) == null) ? -1 : num.intValue());
                    }
                    i13++;
                }
                i3++;
            }
        }
        if (z4 != aVar.z() && (function0 = this.A) != null) {
            function0.invoke();
        }
        int measuredWidth = getMeasuredWidth();
        StringBuilder sbN = AbstractC0517rj.n("setProgressBarViewData: needsLayout=", z2, ", needsUpdateTextViews=", z3, ", measuredWidth=");
        sbN.append(measuredWidth);
        com.oplus.systemui.plugins.common.util.o.d("Template", "ProgressView", sbN.toString(), null, 8);
        if (z2) {
            requestLayout();
        } else {
            invalidate();
        }
    }

    public final void setProgressFraction(float f) {
        this.e = f;
    }

    public final void setProgressHorizontalInset(int i) throws Throwable {
        if (i < 0) {
            i = 0;
        }
        if (getPaddingStart() == i && getPaddingEnd() == i) {
            return;
        }
        setPaddingRelative(i, getPaddingTop(), i, getPaddingBottom());
        com.oplus.systemui.plugins.shared.template.component.view.progressBar.g gVar = this.u;
        gVar.p = null;
        gVar.q = 0;
        if (getMeasuredWidth() > 0 && Build.VERSION.SDK_INT >= 36) {
            k();
        }
        requestLayout();
        invalidate();
    }

    public final void setProgressMax(int i) {
        this.c = i;
    }

    public final void setProgressValueAnimating(boolean z) {
        this.H = z;
        com.oplus.systemui.plugins.shared.template.component.view.coniclight.c cVarC = c();
        if (cVarC != null) {
            cVarC.f = z;
            cVarC.a.invoke();
        }
    }

    public final void setStyleByProgress(boolean z) {
        this.o = z;
    }

    public final void setTrackerDrawWidth(int i) {
        this.n = i;
    }
}
