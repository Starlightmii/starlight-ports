package com.oplus.systemui.plugins.shared.template.component.module;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.r8.AbstractC0594uc;
import com.oplus.systemui.plugins.r8.C0057b4;
import com.oplus.systemui.plugins.r8.X;
import com.oplus.systemui.plugins.shared.template.component.model.C0860p;
import com.oplus.systemui.plugins.shared.template.component.model.C0861q;
import com.oplus.systemui.plugins.shared.template.component.model.FontWeight;
import com.oplus.systemui.plugins.shared.template.component.view.ContentSwitchView;
import com.oplus.systemui.plugins.shared.template.component.view.SmartChronometer$Mode;
import com.oplus.systemui.plugins.shared.template.component.view.r;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class i extends AbstractC0863a implements com.oplus.systemui.plugins.shared.template.animator.page.e, com.oplus.systemui.plugins.shared.template.action.b {
    public final Context c;
    public final ContentSwitchView d;
    public final com.oplus.systemui.plugins.shared.template.action.a e;
    public final String f;
    public com.oplus.systemui.plugins.shared.template.component.view.r g;
    public final com.oplus.systemui.plugins.shared.template.component.view.r h;
    public Integer i;
    public boolean j;
    public boolean k;
    public boolean l;
    public com.oplus.systemui.plugins.shared.template.component.model.r m;
    public boolean n;
    public final Class o;
    public final com.heytap.log.log.h p;

    public i(Context context, ViewGroup root, ContentSwitchView contentView, com.oplus.systemui.plugins.shared.template.action.a aVar, String name) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        Intrinsics.checkNotNullParameter(name, "name");
        this.c = context;
        this.d = contentView;
        this.e = aVar;
        this.f = name;
        this.g = contentView.getCurrentView();
        this.h = contentView.getTargetView();
        this.j = true;
        this.n = true;
        this.o = com.oplus.systemui.plugins.shared.template.component.model.r.class;
        this.p = new com.heytap.log.log.h(new ContentModule$contentSwitchAnimator$1(0, this, i.class, "onSwitchAnimationEnd", "onSwitchAnimationEnd()V", 0), new ContentModule$contentSwitchAnimator$2(0, this, i.class, "onSwitchAnimationCancel", "onSwitchAnimationCancel()V", 0));
    }

    public static void o(ContentSwitchView contentSwitchView) {
        CharSequence text = contentSwitchView.getCurrentView().getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        contentSwitchView.setVisibility(text.length() == 0 ? 8 : 0);
    }

    public static void s(com.oplus.systemui.plugins.shared.template.component.view.r rVar) {
        if (!rVar.getAutoStart()) {
            rVar.d();
            return;
        }
        int iOrdinal = rVar.getCurrentMode().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                rVar.start();
            } else {
                if (iOrdinal != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                rVar.b();
            }
        }
    }

    @Override // com.oplus.systemui.plugins.shared.template.action.b
    public final void a(int i, boolean z) {
        this.i = Integer.valueOf(i);
        ContentSwitchView contentSwitchView = this.d;
        contentSwitchView.getCurrentView().setTextColor(i);
        contentSwitchView.getTargetView().setTextColor(i);
    }

    @Override // com.oplus.systemui.plugins.shared.template.animator.page.e
    public final void d() {
    }

    @Override // com.oplus.systemui.plugins.shared.template.animator.page.e
    public final Animator e() {
        return (ValueAnimator) this.p.d;
    }

    @Override // com.oplus.systemui.plugins.shared.template.animator.page.e
    public final void i() {
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.module.AbstractC0863a
    public final Class j() {
        return this.o;
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.module.AbstractC0863a
    public final String k() {
        return this.f;
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.module.AbstractC0863a
    public final void l() {
        this.p.k();
        this.m = null;
        ContentSwitchView contentSwitchView = this.d;
        contentSwitchView.a();
        contentSwitchView.b();
        contentSwitchView.setVisibility(8);
        contentSwitchView.getCurrentView().d();
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.module.AbstractC0863a
    public final void n() {
        this.d.setVisibility(0);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.oplus.systemui.plugins.shared.template.component.module.AbstractC0863a
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public final void b(com.oplus.systemui.plugins.shared.template.component.model.r data) {
        Intrinsics.checkNotNullParameter(data, "data");
        boolean z = this.a;
        com.heytap.log.log.h hVar = this.p;
        boolean z2 = false;
        ContentSwitchView contentSwitchView = this.d;
        if (!z) {
            hVar.k();
            this.m = null;
            contentSwitchView.a();
            contentSwitchView.b();
            t(data, contentSwitchView.getCurrentView());
            contentSwitchView.getCurrentView().setVisibility(0);
            this.g = contentSwitchView.getCurrentView();
            o(contentSwitchView);
            return;
        }
        if (((ValueAnimator) hVar.d) != null) {
            this.m = data;
            return;
        }
        hVar.k();
        this.m = null;
        final float f = contentSwitchView.getResources().getDisplayMetrics().density * 22.0f;
        com.oplus.systemui.plugins.shared.template.component.view.r currentView = this.g;
        if (currentView == null) {
            currentView = contentSwitchView.getCurrentView();
        }
        final com.oplus.systemui.plugins.shared.template.component.view.r fromView = currentView;
        com.oplus.systemui.plugins.shared.template.component.view.r targetView = this.h;
        if (targetView == null) {
            targetView = contentSwitchView.getTargetView();
        }
        final com.oplus.systemui.plugins.shared.template.component.view.r toView = targetView;
        toView.setTag(R.id.tag_content_switch_data, data);
        com.oplus.systemui.plugins.shared.template.component.view.r currentView2 = this.g;
        if (currentView2 == null) {
            currentView2 = contentSwitchView.getCurrentView();
        }
        toView.setIncludeFontPadding(currentView2.getIncludeFontPadding());
        toView.setGravity(currentView2.getGravity());
        toView.setTextAlignment(currentView2.getTextAlignment());
        toView.setTextDirection(currentView2.getTextDirection());
        toView.setLayoutDirection(currentView2.getLayoutDirection());
        toView.setTypeface(currentView2.getTypeface());
        toView.setTextSize(0, currentView2.getTextSize());
        toView.setTextColor(currentView2.getCurrentTextColor());
        toView.setPadding(currentView2.getPaddingLeft(), currentView2.getPaddingTop(), currentView2.getPaddingRight(), currentView2.getPaddingBottom());
        toView.setCustomFadingEdgeEnabled(this.k);
        toView.setHorizontalFadingEdgeEnabled(this.j);
        t(data, toView);
        toView.setContentViewClickable(false);
        boolean z3 = this.n;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(fromView, "currentView");
        Intrinsics.checkNotNullParameter(toView, "targetView");
        if (com.oplus.systemui.plugins.common.util.a.b() && (data instanceof C0860p)) {
            C0860p c0860p = (C0860p) data;
            if (c0860p.l != -1 && fromView.getVisibility() == 0 && fromView.isShown() && fromView.getWidth() > 0 && fromView.getHeight() > 0 && fromView.getCurrentMode() == SmartChronometer$Mode.b && !TextUtils.equals(fromView.getPlainText(), c0860p.g())) {
                hVar.e = fromView;
                hVar.f = toView;
                PathInterpolator pathInterpolator = com.oplus.systemui.plugins.shared.template.component.module.animator.g.a;
                Intrinsics.checkNotNullParameter(fromView, "fromView");
                Intrinsics.checkNotNullParameter(toView, "toView");
                boolean z4 = true;
                final int i = c0860p.l;
                long j = 633;
                if (i != 0) {
                    if (i == 1 || i == 2) {
                        j = 600;
                    } else if (i == 3) {
                        j = 400;
                    }
                }
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, (int) j);
                valueAnimatorOfInt.setDuration(j);
                valueAnimatorOfInt.setInterpolator(com.oplus.systemui.plugins.shared.template.component.module.animator.g.e);
                final int i2 = c0860p.k;
                valueAnimatorOfInt.addListener(new com.oplus.systemui.plugins.shared.template.component.module.animator.f(fromView, toView, i2, i, f));
                valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.systemui.plugins.shared.template.component.module.animator.d
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator va) {
                        Intrinsics.checkNotNullParameter(va, "va");
                        Object animatedValue = va.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                        long jIntValue = ((Integer) animatedValue).intValue();
                        PathInterpolator pathInterpolator2 = g.b;
                        r rVar = fromView;
                        r rVar2 = toView;
                        int i3 = i;
                        float f2 = f;
                        if (i3 == 0) {
                            Pair pairD = g.d(rVar, rVar2, f2);
                            int iIntValue = ((Number) pairD.a()).intValue();
                            int iIntValue2 = ((Number) pairD.b()).intValue();
                            int i4 = i2;
                            e eVarC = g.c(iIntValue, iIntValue2, i4);
                            rVar.setTranslationX(g.a(pathInterpolator2, jIntValue, 0L, 250L, 0.0f, eVarC.a));
                            rVar.setTranslationY(g.a(pathInterpolator2, jIntValue, 0L, 250L, 0.0f, eVarC.b));
                            PathInterpolator pathInterpolator3 = g.c;
                            rVar.setAlpha(g.a(pathInterpolator3, jIntValue, 100L, 150L, 1.0f, 0.0f));
                            e eVarC2 = g.c(iIntValue, iIntValue2, i4);
                            PathInterpolator pathInterpolator4 = g.a;
                            rVar2.setTranslationX(g.a(pathInterpolator4, jIntValue, 250L, 383L, eVarC2.c, 0.0f));
                            rVar2.setTranslationY(g.a(pathInterpolator4, jIntValue, 250L, 383L, eVarC2.d, 0.0f));
                            rVar2.setAlpha(g.a(pathInterpolator3, jIntValue, 250L, 183L, 0.0f, 1.0f));
                            return;
                        }
                        if (i3 != 1) {
                            if (i3 != 2) {
                                if (i3 != 3) {
                                    return;
                                }
                                rVar.setTranslationX(0.0f);
                                rVar.setTranslationY(0.0f);
                                rVar2.setTranslationX(0.0f);
                                rVar2.setTranslationY(0.0f);
                                LinearInterpolator linearInterpolator = g.e;
                                rVar.setAlpha(g.a(linearInterpolator, jIntValue, 0L, 200L, 1.0f, 0.0f));
                                rVar2.setAlpha(g.a(linearInterpolator, jIntValue, 200L, 200L, 0.0f, 1.0f));
                                return;
                            }
                            int height = rVar.getHeight();
                            int height2 = rVar2.getHeight();
                            if (height < height2) {
                                height = height2;
                            }
                            int i5 = (height > 0 || (height = (int) f2) >= 1) ? height : 1;
                            rVar.setTranslationX(0.0f);
                            float f3 = i5;
                            rVar.setTranslationY(g.a(pathInterpolator2, jIntValue, 0L, 300L, 0.0f, f3));
                            rVar.setAlpha(1.0f);
                            rVar2.setTranslationX(0.0f);
                            rVar2.setTranslationY(g.a(pathInterpolator2, jIntValue, 300L, 300L, f3, 0.0f));
                            rVar2.setAlpha(1.0f);
                            return;
                        }
                        C0057b4 c0057b4 = g.d;
                        if (jIntValue > 300) {
                            rVar.setVisibility(8);
                            float interpolation = c0057b4.getInterpolation(AbstractC0594uc.d((jIntValue - 300) / 300, 0.0f, 1.0f));
                            rVar2.setScaleX(o.v(1.22f, 1.0f, interpolation));
                            rVar2.setScaleY(o.v(1.22f, 1.0f, interpolation));
                            rVar2.setAlpha(o.v(0.0f, 1.0f, interpolation));
                            float f4 = (1.0f - interpolation) * 10.0f;
                            if (f4 < 0.6f) {
                                rVar2.setRenderEffect(null);
                            } else {
                                rVar2.setRenderEffect(RenderEffect.createBlurEffect(f4, f4, Shader.TileMode.CLAMP));
                            }
                            rVar.setRenderEffect(null);
                            return;
                        }
                        float interpolation2 = c0057b4.getInterpolation(AbstractC0594uc.d(jIntValue / 300, 0.0f, 1.0f));
                        rVar.setScaleX(o.v(1.0f, 1.22f, interpolation2));
                        rVar.setScaleY(o.v(1.0f, 1.22f, interpolation2));
                        rVar.setAlpha(o.v(1.0f, 0.0f, interpolation2));
                        float f5 = interpolation2 * 10.0f;
                        if (f5 < 0.6f) {
                            rVar.setRenderEffect(null);
                        } else {
                            rVar.setRenderEffect(RenderEffect.createBlurEffect(f5, f5, Shader.TileMode.CLAMP));
                        }
                        rVar2.setAlpha(0.0f);
                        rVar2.setScaleX(1.22f);
                        rVar2.setScaleY(1.22f);
                        rVar2.setRenderEffect(null);
                    }
                });
                Intrinsics.checkNotNullExpressionValue(valueAnimatorOfInt, "apply(...)");
                valueAnimatorOfInt.addListener(new X(14, hVar));
                hVar.d = valueAnimatorOfInt;
                if (z3) {
                    valueAnimatorOfInt.start();
                }
                ViewGroup.LayoutParams layoutParams = contentSwitchView.getLayoutParams();
                if (layoutParams == null) {
                    return;
                }
                boolean z5 = layoutParams.width == -2;
                boolean z6 = layoutParams.height == -2;
                if (!z5 && !z6) {
                    contentSwitchView.requestLayout();
                    return;
                }
                com.oplus.systemui.plugins.shared.template.component.view.r rVar = contentSwitchView.b;
                int layoutWidth = rVar.getLayoutWidth();
                ViewGroup.LayoutParams layoutParams2 = rVar.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) layoutParams2;
                if (layoutParams3.width != layoutWidth) {
                    layoutParams3.width = layoutWidth;
                    rVar.setLayoutParams(layoutParams3);
                }
                com.oplus.systemui.plugins.shared.template.component.view.r rVar2 = contentSwitchView.c;
                int layoutWidth2 = rVar2.getLayoutWidth();
                ViewGroup.LayoutParams layoutParams4 = rVar2.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams4, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) layoutParams4;
                if (layoutParams5.width != layoutWidth2) {
                    layoutParams5.width = layoutWidth2;
                    rVar2.setLayoutParams(layoutParams5);
                }
                int i3 = contentSwitchView.d;
                rVar2.measure(i3 != Integer.MAX_VALUE ? View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE) : View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                Pair pair = new Pair(Integer.valueOf(contentSwitchView.getPaddingRight() + contentSwitchView.getPaddingLeft() + rVar2.getMeasuredWidth()), Integer.valueOf(contentSwitchView.getPaddingBottom() + contentSwitchView.getPaddingTop() + rVar2.getMeasuredHeight()));
                int iIntValue = ((Number) pair.c()).intValue();
                int iIntValue2 = ((Number) pair.d()).intValue();
                if (z5 && iIntValue > 0 && layoutParams.width != iIntValue) {
                    contentSwitchView.e = true;
                    layoutParams.width = iIntValue;
                    z2 = true;
                }
                if (!z6 || iIntValue2 <= 0 || layoutParams.height == iIntValue2) {
                    z4 = z2;
                } else {
                    contentSwitchView.f = true;
                    layoutParams.height = iIntValue2;
                }
                if (z4) {
                    contentSwitchView.setLayoutParams(layoutParams);
                    return;
                } else {
                    contentSwitchView.requestLayout();
                    return;
                }
            }
        }
        contentSwitchView.a();
        contentSwitchView.b();
        t(data, contentSwitchView.getCurrentView());
        contentSwitchView.getCurrentView().setVisibility(0);
        this.g = contentSwitchView.getCurrentView();
        o(contentSwitchView);
    }

    public final void q(boolean z) {
        com.oplus.systemui.plugins.shared.template.component.view.r rVar = this.g;
        if (rVar != null) {
            if (!z) {
                s(rVar);
                return;
            }
            if (rVar.getCurrentMode() == SmartChronometer$Mode.c && rVar.getAutoStart()) {
                rVar.setBaseTime(rVar.getBaseTime());
            }
            rVar.d();
        }
    }

    public final void r() {
        this.k = true;
        ContentSwitchView contentSwitchView = this.d;
        contentSwitchView.getCurrentView().setCustomFadingEdgeEnabled(true);
        contentSwitchView.getTargetView().setCustomFadingEdgeEnabled(true);
    }

    public final void t(com.oplus.systemui.plugins.shared.template.component.model.r rVar, com.oplus.systemui.plugins.shared.template.component.view.r rVar2) {
        int i;
        Integer num = this.i;
        if (num != null) {
            rVar2.setTextColor(num.intValue());
        } else {
            Integer numK = rVar.k();
            if (numK != null) {
                rVar2.setTextColor(numK.intValue());
            }
        }
        FontWeight fontWeightJ = rVar.j();
        if (fontWeightJ != null) {
            int iOrdinal = fontWeightJ.ordinal();
            if (iOrdinal == 0) {
                i = R.style.TextAppearance_Regular;
            } else if (iOrdinal == 1) {
                i = R.style.TextAppearance_Medium;
            } else {
                if (iOrdinal != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                i = R.style.TextAppearance_SemiBold;
            }
            rVar2.setTextAppearance(i);
        }
        Integer numH = rVar.h();
        if (numH != null) {
            rVar2.setTypeface(Typeface.create(rVar2.getTypeface(), numH.intValue()));
        }
        if (rVar instanceof C0861q) {
            rVar2.setFontFeatureSettings("tnum");
            C0861q c0861q = (C0861q) rVar;
            rVar2.setShowMs(c0861q.e);
            boolean z = c0861q.f;
            boolean z2 = c0861q.c;
            rVar2.setChipsCountdown(z && z2);
            String str = c0861q.g;
            if (str == null) {
                str = "%s";
            }
            Long l = c0861q.b;
            boolean z3 = c0861q.d;
            long j = c0861q.a;
            if (z2) {
                rVar2.setMode(SmartChronometer$Mode.d);
                long jCurrentTimeMillis = (z3 || l == null) ? j : (System.currentTimeMillis() - l.longValue()) + j;
                rVar2.setCountDownTime(jCurrentTimeMillis);
                rVar2.setCountDownFormat(str);
                com.oplus.systemui.plugins.common.util.o.d("Template", "ContentModule", "Timer-countdown: when=" + j + " countDownDeadline=" + jCurrentTimeMillis + " timeFormat=" + str, null, 8);
            } else {
                rVar2.setMode(SmartChronometer$Mode.c);
                long jCurrentTimeMillis2 = (z3 || l == null) ? System.currentTimeMillis() : l.longValue();
                long jElapsedRealtime = SystemClock.elapsedRealtime() + (j != 0 ? j - jCurrentTimeMillis2 : 0L);
                rVar2.setBaseTime(jElapsedRealtime);
                rVar2.setCountUpFormat(str);
                com.oplus.systemui.plugins.common.util.o.d("Template", "ContentModule", "Timer-countup: when=" + j + " actualTime=" + jCurrentTimeMillis2 + " baseTime=" + jElapsedRealtime + " timeFormat=" + str, null, 8);
            }
            rVar2.setAutoStart(z3);
            s(rVar2);
        } else if (rVar instanceof C0860p) {
            rVar2.setFontFeatureSettings(null);
            rVar2.setChipsCountdown(false);
            rVar2.setMode(SmartChronometer$Mode.b);
            C0860p c0860p = (C0860p) rVar;
            rVar2.a(c0860p.g(), c0860p.f, c0860p.g);
        }
        Float fI = rVar.i();
        if (fI != null) {
            rVar2.setTextSize(0, fI.floatValue());
        }
        rVar2.setHorizontalFadingEdgeEnabled(this.j);
        rVar2.setFadingEdgeLength(this.c.getResources().getDimensionPixelSize(R.dimen.button_text_edge_fade_length));
        rVar2.setBackgroundColor(rVar.a());
        rVar2.setContentDescription(rVar.e());
        if (this.l) {
            rVar2.setOnViewClickListener(null);
            rVar2.setContentViewClickable(false);
        } else {
            rVar2.setOnViewClickListener(new h(this, rVar, 0));
            rVar2.setContentViewClickable((rVar.c() == null && rVar.d() == null) ? false : true);
        }
    }
}
