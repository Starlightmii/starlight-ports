package com.oplus.systemui.plugins.shared.template.animator.immersive;

import android.view.View;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.r8.AbstractC0029a4;
import com.oplus.systemui.plugins.r8.C0086c5;
import com.oplus.systemui.plugins.r8.C0253i5;
import com.oplus.systemui.plugins.r8.D4;
import com.oplus.systemui.plugins.r8.Pa;
import com.oplus.systemui.plugins.r8.Q4;
import com.oplus.systemui.plugins.r8.W3;
import com.oplus.systemui.plugins.shared.template.animator.spring.f;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public class a {
    public final View a;
    public c b;
    public final com.heytap.log.appender.a c;

    public a(View targetView, c strategy) {
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        this.a = targetView;
        this.b = strategy;
        this.c = new com.heytap.log.appender.a(targetView);
    }

    public final ArrayList a(d context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return c(context, this.b.i(context));
    }

    public final ArrayList b(d context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return c(context, this.b.h(context));
    }

    public final ArrayList c(d context, com.oplus.systemui.plugins.shared.template.animator.spring.e path) {
        float f;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(path, "path");
        StringBuilder sb = new StringBuilder("[buildAnimations] target: ");
        View view = this.a;
        sb.append(view);
        sb.append(", ctx: ");
        sb.append(context);
        sb.append(", path: ");
        sb.append(path);
        o.d("Template", "BaseImmersiveViewAnimator", sb.toString(), null, 8);
        if (context.b) {
            f fVar = path.c;
            Float f2 = fVar.d;
            if (f2 != null) {
                view.setScaleX(f2.floatValue());
            }
            Float f3 = fVar.e;
            if (f3 != null) {
                view.setScaleY(f3.floatValue());
            }
            Float f4 = fVar.a;
            if (f4 != null) {
                view.setAlpha(f4.floatValue());
            }
            Float f5 = fVar.b;
            if (f5 != null) {
                view.setTranslationX(f5.floatValue());
            }
            Float f6 = fVar.c;
            if (f6 != null) {
                view.setTranslationY(f6.floatValue());
            }
        }
        ArrayList arrayList = new ArrayList();
        Float f7 = path.a.a;
        final com.heytap.log.appender.a aVar = this.c;
        boolean z = context.a;
        com.oplus.systemui.plugins.shared.template.animator.spring.b bVar = path.b;
        if (f7 != null) {
            float fFloatValue = f7.floatValue();
            W3 ALPHA = AbstractC0029a4.y;
            Intrinsics.checkNotNullExpressionValue(ALPHA, "ALPHA");
            arrayList.add(aVar.h(ALPHA, fFloatValue, bVar.b, z));
        }
        f fVar2 = path.a;
        Float f8 = fVar2.d;
        if (f8 != null) {
            float fFloatValue2 = f8.floatValue();
            W3 SCALE_X = AbstractC0029a4.t;
            Intrinsics.checkNotNullExpressionValue(SCALE_X, "SCALE_X");
            arrayList.add(aVar.h(SCALE_X, fFloatValue2, bVar.c, z));
        }
        Float f9 = fVar2.e;
        if (f9 != null) {
            float fFloatValue3 = f9.floatValue();
            W3 SCALE_Y = AbstractC0029a4.u;
            Intrinsics.checkNotNullExpressionValue(SCALE_Y, "SCALE_Y");
            arrayList.add(aVar.h(SCALE_Y, fFloatValue3, bVar.c, z));
        }
        Float f10 = fVar2.b;
        if (f10 != null) {
            float fFloatValue4 = f10.floatValue();
            W3 TRANSLATION_X = AbstractC0029a4.r;
            Intrinsics.checkNotNullExpressionValue(TRANSLATION_X, "TRANSLATION_X");
            arrayList.add(aVar.h(TRANSLATION_X, fFloatValue4, bVar.a, z));
        }
        Float f11 = fVar2.c;
        if (f11 != null) {
            float fFloatValue5 = f11.floatValue();
            W3 TRANSLATION_Y = AbstractC0029a4.s;
            Intrinsics.checkNotNullExpressionValue(TRANSLATION_Y, "TRANSLATION_Y");
            arrayList.add(aVar.h(TRANSLATION_Y, fFloatValue5, bVar.a, z));
        }
        f fVar3 = path.c;
        Float f12 = fVar2.f;
        if (f12 != null) {
            float fFloatValue6 = f12.floatValue();
            Float f13 = fVar3.f;
            float fFloatValue7 = f13 != null ? f13.floatValue() : 0.0f;
            com.oplus.systemui.plugins.shared.template.animator.spring.d config = bVar.e;
            aVar.getClass();
            Intrinsics.checkNotNullParameter(config, "config");
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) aVar.e;
            Object obj = concurrentHashMap.get("blur");
            if (obj == null) {
                C0086c5 c0086c5 = new C0086c5(new Pa(fFloatValue7));
                c0086c5.z = new C0253i5();
                c0086c5.h(config.c);
                f = 0.0f;
                c0086c5.b(new Q4(7, aVar));
                c0086c5.a(new D4(6, aVar));
                Object objPutIfAbsent = concurrentHashMap.putIfAbsent("blur", c0086c5);
                obj = objPutIfAbsent == null ? c0086c5 : objPutIfAbsent;
            } else {
                f = 0.0f;
            }
            C0086c5 c0086c6 = (C0086c5) obj;
            c0086c6.z.a(config.b);
            c0086c6.z.b(config.a);
            View view2 = (View) aVar.c;
            if (o.s(view2).c > f) {
                c0086c6.d = o.s(view2).c;
                c0086c6.e = true;
            } else {
                c0086c6.d = fFloatValue7;
                c0086c6.e = true;
            }
            if (z) {
                c0086c6.k(fFloatValue6);
            } else {
                c0086c6.z.i = fFloatValue6;
            }
            Intrinsics.checkNotNull(c0086c6);
            arrayList.add(c0086c6);
        } else {
            f = 0.0f;
        }
        Float f14 = fVar2.g;
        if (f14 != null) {
            float fFloatValue8 = f14.floatValue();
            Float f15 = fVar3.g;
            float fFloatValue9 = f15 != null ? f15.floatValue() : f;
            com.oplus.systemui.plugins.shared.template.animator.spring.d config2 = bVar.d;
            aVar.getClass();
            Intrinsics.checkNotNullParameter(config2, "config");
            View view3 = (View) aVar.c;
            if (o.s(view3).a > f) {
                fFloatValue9 = o.s(view3).a;
            }
            float f16 = fFloatValue9;
            final int i = 0;
            Function1 function1 = new Function1() { // from class: com.oplus.systemui.plugins.shared.template.animator.spring.c
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    switch (i) {
                        case 0:
                            float fFloatValue10 = ((Float) obj2).floatValue();
                            com.heytap.log.appender.a aVar2 = aVar;
                            o.s((View) aVar2.c).a = fFloatValue10;
                            aVar2.B();
                            break;
                        case 1:
                            if (!((Boolean) obj2).booleanValue()) {
                                o.s((View) aVar.c).a = -1.0f;
                            }
                            break;
                        case 2:
                            float fFloatValue11 = ((Float) obj2).floatValue();
                            com.heytap.log.appender.a aVar3 = aVar;
                            o.s((View) aVar3.c).b = fFloatValue11;
                            aVar3.B();
                            break;
                        default:
                            if (!((Boolean) obj2).booleanValue()) {
                                o.s((View) aVar.c).b = -1.0f;
                            }
                            break;
                    }
                    return Unit.a;
                }
            };
            final int i2 = 1;
            arrayList.add(aVar.i("clipWidth", f16, fFloatValue8, config2, context.a, function1, new Function1() { // from class: com.oplus.systemui.plugins.shared.template.animator.spring.c
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    switch (i2) {
                        case 0:
                            float fFloatValue10 = ((Float) obj2).floatValue();
                            com.heytap.log.appender.a aVar2 = aVar;
                            o.s((View) aVar2.c).a = fFloatValue10;
                            aVar2.B();
                            break;
                        case 1:
                            if (!((Boolean) obj2).booleanValue()) {
                                o.s((View) aVar.c).a = -1.0f;
                            }
                            break;
                        case 2:
                            float fFloatValue11 = ((Float) obj2).floatValue();
                            com.heytap.log.appender.a aVar3 = aVar;
                            o.s((View) aVar3.c).b = fFloatValue11;
                            aVar3.B();
                            break;
                        default:
                            if (!((Boolean) obj2).booleanValue()) {
                                o.s((View) aVar.c).b = -1.0f;
                            }
                            break;
                    }
                    return Unit.a;
                }
            }));
        }
        Float f17 = fVar2.h;
        if (f17 != null) {
            float fFloatValue10 = f17.floatValue();
            Float f18 = fVar3.h;
            float fFloatValue11 = f18 != null ? f18.floatValue() : f;
            com.oplus.systemui.plugins.shared.template.animator.spring.d config3 = bVar.d;
            aVar.getClass();
            Intrinsics.checkNotNullParameter(config3, "config");
            View view4 = (View) aVar.c;
            if (o.s(view4).b > f) {
                fFloatValue11 = o.s(view4).b;
            }
            float f19 = fFloatValue11;
            final int i3 = 2;
            Function1 function2 = new Function1() { // from class: com.oplus.systemui.plugins.shared.template.animator.spring.c
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    switch (i3) {
                        case 0:
                            float fFloatValue12 = ((Float) obj2).floatValue();
                            com.heytap.log.appender.a aVar2 = aVar;
                            o.s((View) aVar2.c).a = fFloatValue12;
                            aVar2.B();
                            break;
                        case 1:
                            if (!((Boolean) obj2).booleanValue()) {
                                o.s((View) aVar.c).a = -1.0f;
                            }
                            break;
                        case 2:
                            float fFloatValue13 = ((Float) obj2).floatValue();
                            com.heytap.log.appender.a aVar3 = aVar;
                            o.s((View) aVar3.c).b = fFloatValue13;
                            aVar3.B();
                            break;
                        default:
                            if (!((Boolean) obj2).booleanValue()) {
                                o.s((View) aVar.c).b = -1.0f;
                            }
                            break;
                    }
                    return Unit.a;
                }
            };
            final int i4 = 3;
            arrayList.add(aVar.i("clipHeight", f19, fFloatValue10, config3, context.a, function2, new Function1() { // from class: com.oplus.systemui.plugins.shared.template.animator.spring.c
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    switch (i4) {
                        case 0:
                            float fFloatValue12 = ((Float) obj2).floatValue();
                            com.heytap.log.appender.a aVar2 = aVar;
                            o.s((View) aVar2.c).a = fFloatValue12;
                            aVar2.B();
                            break;
                        case 1:
                            if (!((Boolean) obj2).booleanValue()) {
                                o.s((View) aVar.c).a = -1.0f;
                            }
                            break;
                        case 2:
                            float fFloatValue13 = ((Float) obj2).floatValue();
                            com.heytap.log.appender.a aVar3 = aVar;
                            o.s((View) aVar3.c).b = fFloatValue13;
                            aVar3.B();
                            break;
                        default:
                            if (!((Boolean) obj2).booleanValue()) {
                                o.s((View) aVar.c).b = -1.0f;
                            }
                            break;
                    }
                    return Unit.a;
                }
            }));
        }
        return arrayList;
    }

    public final ArrayList d(d context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return c(context, this.b.k(context));
    }

    public final ArrayList e(d context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return c(context, this.b.b(context));
    }

    public final ArrayList f(d context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return c(context, this.b.g(context));
    }

    public final ArrayList g(d context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return c(context, this.b.e(context));
    }
}
