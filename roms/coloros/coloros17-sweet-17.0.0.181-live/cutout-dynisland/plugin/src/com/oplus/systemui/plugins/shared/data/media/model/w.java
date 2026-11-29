package com.oplus.systemui.plugins.shared.data.media.model;

import android.animation.ValueAnimator;
import android.app.PendingIntent;
import android.content.Context;
import android.text.Annotation;
import android.text.Spanned;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.oplus.seedling.sdk.seedling.SeedlingUIData;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.r8.C0057b4;
import com.oplus.systemui.plugins.r8.C0388n1;
import com.oplus.systemui.plugins.r8.C0448p5;
import com.oplus.systemui.plugins.r8.C0709yf;
import com.oplus.systemui.plugins.r8.H4;
import com.oplus.systemui.plugins.shared.template.component.media.view.MediaFullScreenContentView;
import com.oplus.systemui.plugins.shared.template.component.media.view.ViewPager2Container;
import com.oplus.systemui.plugins.shared.template.component.model.C0859o;
import com.oplus.systemui.plugins.shared.template.component.model.C0860p;
import com.oplus.systemui.plugins.shared.template.component.model.PositionEnum;
import com.oplus.systemui.plugins.shared.template.component.view.CustomProgressBarView;
import com.oplus.systemui.plugins.shared.template.section.media.BackdropBlurView;
import com.oplus.systemui.plugins.shared.template.section.media.C0914q;
import com.oplus.systemui.plugins.shared.template.section.media.T0;
import com.oplus.systemui.plugins.shared.template.section.media.X0;
import com.oplus.systemui.plugins.shared.template.section.media.Y0;
import com.oplus.systemui.plugins.shared.template.section.media.e1;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class w implements Function0 {
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ w(int i, Object obj) {
        this.b = i;
        this.c = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        C0388n1 c0388n1 = null;
        int i = 0;
        Object obj = this.c;
        switch (this.b) {
            case 0:
                x xVar = (x) obj;
                String str = xVar.a;
                int iHashCode = (str != null ? str.hashCode() : 0) * 31;
                String str2 = xVar.b;
                int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
                i iVar = xVar.c;
                int iHashCode3 = (xVar.d.hashCode() + ((iHashCode2 + (iVar != null ? iVar.hashCode() : 0)) * 31)) * 31;
                String str3 = xVar.e;
                int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
                PendingIntent pendingIntent = xVar.f;
                int iHashCode5 = (iHashCode4 + (pendingIntent != null ? pendingIntent.hashCode() : 0)) * 31;
                o oVar = xVar.g;
                return Integer.valueOf(xVar.i.hashCode() + com.heytap.log.a.d((iHashCode5 + (oVar != null ? oVar.hashCode() : 0)) * 31, 31, xVar.h));
            case 1:
                com.oplus.systemui.plugins.shared.template.component.light.f fVar = (com.oplus.systemui.plugins.shared.template.component.light.f) obj;
                return kotlin.collections.a.I(new Pair(PositionEnum.DEFAULT, new Pair(Float.valueOf(fVar.a.getResources().getDimension(R.dimen.multilight_circle_default_offset_x)), Float.valueOf(fVar.a.getResources().getDimension(R.dimen.multilight_circle_default_offset_y)))));
            case 2:
                ((com.oplus.systemui.plugins.shared.template.component.media.view.r) obj).a();
                return Unit.a;
            case 3:
                com.oplus.systemui.plugins.shared.template.component.media.view.u uVar = (com.oplus.systemui.plugins.shared.template.component.media.view.u) obj;
                uVar.getClass();
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat.setDuration(300L);
                valueAnimatorOfFloat.setInterpolator(new C0057b4(2));
                valueAnimatorOfFloat.addUpdateListener(new C0709yf(14, uVar));
                Intrinsics.checkNotNull(valueAnimatorOfFloat);
                valueAnimatorOfFloat.addListener(new com.oplus.systemui.plugins.seedling.capsule.data.model.b(3, uVar));
                Intrinsics.checkNotNull(valueAnimatorOfFloat);
                return valueAnimatorOfFloat;
            case 4:
                int i2 = ViewPager2Container.f;
                ViewPager2Container viewPager2Container = (ViewPager2Container) obj;
                int childCount = viewPager2Container.getChildCount();
                while (i < childCount) {
                    View childAt = viewPager2Container.getChildAt(i);
                    if (childAt instanceof ViewPager2) {
                        return (ViewPager2) childAt;
                    }
                    i++;
                }
                return null;
            case 5:
                C0859o c0859o = (C0859o) obj;
                return com.heytap.log.strategy.f.j(c0859o.a, c0859o.h);
            case 6:
                C0860p c0860p = (C0860p) obj;
                CharSequence charSequence = c0860p.a;
                if (charSequence != null && charSequence.length() != 0 && (charSequence instanceof Spanned)) {
                    Spanned spanned = (Spanned) charSequence;
                    Object[] spans = spanned.getSpans(0, spanned.length(), Annotation.class);
                    Intrinsics.checkNotNullExpressionValue(spans, "getSpans(...)");
                    int length = spans.length;
                    while (i < length) {
                        if (Intrinsics.areEqual(((Annotation) spans[i]).getKey(), "android.app.notification.semanticStyle")) {
                            return charSequence;
                        }
                        i++;
                    }
                }
                return com.heytap.log.strategy.f.j(charSequence, c0860p.h);
            case 7:
                return Boolean.valueOf(((C0448p5) obj).isChecked());
            case 8:
                C0388n1 c0388n2 = ((CustomProgressBarView) obj).e;
                if (c0388n2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tracker");
                } else {
                    c0388n1 = c0388n2;
                }
                c0388n1.o();
                return Unit.a;
            case 9:
                com.oplus.systemui.plugins.shared.template.component.view.coniclight.c cVar = (com.oplus.systemui.plugins.shared.template.component.view.coniclight.c) obj;
                cVar.h = false;
                cVar.f();
                cVar.a.invoke();
                return Unit.a;
            case 10:
                com.oplus.systemui.plugins.shared.template.animator.transition.c cVar2 = new com.oplus.systemui.plugins.shared.template.animator.transition.c(((com.oplus.systemui.plugins.shared.template.page.entity.c) obj).d());
                cVar2.b();
                cVar2.c(com.oplus.systemui.plugins.shared.template.page.entity.c.f);
                return cVar2;
            case SeedlingUIData.REMIND_LEVEL_STRONG_SHORT /* 11 */:
                return (ViewPager2) ((com.oplus.systemui.plugins.shared.template.page.entity.l) ((com.oplus.systemui.plugins.shared.template.page.entity.q) obj)).q.findViewById(R.id.viewpager);
            case SeedlingUIData.REMIND_LEVEL_STRONG_LONG /* 12 */:
                com.oplus.systemui.plugins.shared.template.animator.transition.c cVar3 = new com.oplus.systemui.plugins.shared.template.animator.transition.c(((com.oplus.systemui.plugins.shared.template.section.entity.x) obj).h());
                cVar3.b();
                cVar3.c(com.oplus.systemui.plugins.shared.template.section.entity.x.j);
                return cVar3;
            case SeedlingUIData.REMIND_LEVEL_STRONG_ALWAYS /* 13 */:
                T0 t0 = (T0) obj;
                return new com.oplus.systemui.plugins.shared.template.animator.media.card.b(t0.a, t0.b);
            case 14:
                Y0 y0 = (Y0) obj;
                Context context = y0.d;
                C0914q c0914q = y0.e;
                com.oplus.systemui.plugins.shared.template.animator.media.immersive.e eVar = new com.oplus.systemui.plugins.shared.template.animator.media.immersive.e(context, y0.f, ((Boolean) ((kotlinx.coroutines.flow.p) c0914q.l.b).getValue()).booleanValue(), ((kotlinx.coroutines.flow.p) c0914q.m.b).getValue() instanceof com.oplus.systemui.plugins.shared.template.section.model.media.b, y0.x, y0.b);
                eVar.m(((Number) ((kotlinx.coroutines.flow.p) c0914q.d.b).getValue()).intValue());
                X0 listener = new X0(y0);
                Intrinsics.checkNotNullParameter(listener, "listener");
                CopyOnWriteArrayList copyOnWriteArrayList = eVar.v;
                if (!copyOnWriteArrayList.contains(listener)) {
                    copyOnWriteArrayList.add(listener);
                }
                return eVar;
            case 15:
                return LayoutInflater.from(((e1) obj).k);
            case 16:
                View view = new View((Context) ((com.heytap.log.config.a) obj).a);
                view.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                view.setId(R.id.immersive_gradient_bg);
                return view;
            case 17:
                FrameLayout frameLayout = new FrameLayout((Context) ((com.heytap.log.log.h) obj).b);
                frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                return frameLayout;
            default:
                Context context2 = ((H4) obj).a;
                Intrinsics.checkNotNullParameter(context2, "context");
                com.oplus.systemui.plugins.shared.template.component.media.view.q qVar = new com.oplus.systemui.plugins.shared.template.component.media.view.q(context2, null, 0);
                LayoutInflater.from(qVar.getContext()).inflate(R.layout.media_immersive_bg_fullscreen, qVar);
                qVar.e = qVar.findViewById(R.id.content_mask);
                BackdropBlurView backdropBlurView = (BackdropBlurView) qVar.findViewById(R.id.topMask);
                qVar.b = backdropBlurView;
                BackdropBlurView backdropBlurView2 = (BackdropBlurView) qVar.findViewById(R.id.bottomMask);
                qVar.c = backdropBlurView2;
                qVar.d = (MediaFullScreenContentView) qVar.findViewById(R.id.contentContainer);
                backdropBlurView.b = 120.0f;
                backdropBlurView.c = 0.0f;
                backdropBlurView.d = true;
                backdropBlurView.e = 1.4f;
                backdropBlurView.b();
                backdropBlurView2.b = 0.0f;
                backdropBlurView2.c = 120.0f;
                backdropBlurView2.d = true;
                backdropBlurView2.e = 1.4f;
                backdropBlurView2.b();
                backdropBlurView.setVisibility(0);
                backdropBlurView2.setVisibility(0);
                qVar.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                return qVar;
        }
    }
}
