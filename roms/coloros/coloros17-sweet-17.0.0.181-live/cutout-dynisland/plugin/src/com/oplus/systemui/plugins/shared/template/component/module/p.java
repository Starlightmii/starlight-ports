package com.oplus.systemui.plugins.shared.template.component.module;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BlendMode;
import android.graphics.Paint;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Animatable2;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.ViewGroup;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.r8.AbstractC0594uc;
import com.oplus.systemui.plugins.shared.template.component.model.G;
import com.oplus.systemui.plugins.shared.template.component.model.H;
import com.oplus.systemui.plugins.shared.template.component.model.InterfaceC0852h;
import com.oplus.systemui.plugins.shared.template.component.model.K;
import com.oplus.systemui.plugins.shared.template.component.model.L;
import com.oplus.systemui.plugins.shared.template.component.model.SizeType;
import com.oplus.systemui.plugins.shared.template.component.view.CircularProgressDrawable$DisplayMode;
import com.oplus.systemui.plugins.shared.template.component.view.CircularProgressDrawable$GlowType;
import com.oplus.systemui.plugins.shared.template.component.view.CustomLottieView;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class p extends AbstractC0863a {
    public final Context c;
    public final CustomLottieView d;
    public final com.oplus.systemui.plugins.shared.template.action.a e;
    public final String f;
    public final com.oplus.systemui.plugins.shared.template.component.module.animator.k g;
    public final com.oplus.systemui.plugins.shared.template.component.module.animator.c h;
    public boolean i;
    public final Class j;

    public p(Context context, ViewGroup root, CustomLottieView picView, com.oplus.systemui.plugins.shared.template.action.a aVar, String name) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(picView, "picView");
        Intrinsics.checkNotNullParameter(name, "name");
        this.c = context;
        this.d = picView;
        this.e = aVar;
        this.f = name;
        this.g = new com.oplus.systemui.plugins.shared.template.component.module.animator.k(picView);
        Intrinsics.checkNotNullParameter("PictureModule", "tag");
        Intrinsics.checkNotNullParameter(picView, "picView");
        this.h = new com.oplus.systemui.plugins.shared.template.component.module.animator.c(picView, new com.oplus.systemui.plugins.baseservice.common.d(20, picView));
        this.j = L.class;
    }

    public static float q(Context context, int i) {
        return context.getResources().getDimension(i);
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.module.AbstractC0863a
    public final void c(boolean z) {
        CustomLottieView customLottieView = this.d;
        if (z) {
            customLottieView.m = false;
            customLottieView.i.j();
            return;
        }
        com.oplus.systemui.plugins.shared.template.component.module.animator.c cVar = this.h;
        if (cVar.d) {
            return;
        }
        com.oplus.systemui.plugins.shared.template.component.module.animator.a aVar = cVar.c;
        if (aVar.e != 0 && aVar.d && cVar.e) {
            customLottieView.f();
        }
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.module.AbstractC0863a
    public final void f(boolean z) {
        boolean z2 = !z;
        com.oplus.systemui.plugins.shared.template.component.module.animator.c cVar = this.h;
        if (cVar.d != z2) {
            cVar.d = z2;
            cVar.d();
        }
        this.a = z;
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.module.AbstractC0863a
    public final Class j() {
        return this.j;
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.module.AbstractC0863a
    public final String k() {
        return this.f;
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.module.AbstractC0863a
    public final void l() {
        com.oplus.systemui.plugins.shared.template.component.module.animator.k kVar = this.g;
        kVar.b();
        kVar.b = null;
        kVar.c = null;
        com.oplus.systemui.plugins.common.util.n.a(new o(this, 0));
        this.d.setVisibility(8);
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.module.AbstractC0863a
    public final void n() {
        com.oplus.systemui.plugins.common.util.n.a(new o(this, 1));
        this.d.setVisibility(0);
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.module.AbstractC0863a
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public final void b(L data) {
        Intrinsics.checkNotNullParameter(data, "data");
        boolean z = this.a;
        com.oplus.systemui.plugins.shared.template.component.module.animator.k kVar = this.g;
        if (z) {
            kVar.a(data, new com.oplus.systemui.livealert.seedling.source.g(10, this));
        } else {
            kVar.b();
            p(data);
        }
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
    public final void p(L l) {
        CustomLottieView.Shape shape;
        float fQ;
        float fQ2;
        CircularProgressDrawable$DisplayMode circularProgressDrawable$DisplayMode;
        CircularProgressDrawable$GlowType value;
        Pair pair;
        com.oplus.systemui.plugins.shared.template.component.module.animator.c cVar = this.h;
        com.oplus.systemui.plugins.shared.template.component.module.animator.a aVar = cVar.c;
        Object drawable = aVar.a;
        CustomLottieView customLottieView = (CustomLottieView) cVar.b.c;
        if (drawable != null) {
            if (drawable instanceof Animatable2) {
                ((Animatable) drawable).stop();
            }
            Intrinsics.checkNotNullParameter(drawable, "drawable");
            if (Intrinsics.areEqual(customLottieView.getDrawable(), drawable)) {
                customLottieView.setImageDrawable(null);
            }
        }
        if (aVar.b != null) {
            customLottieView.clearAnimation();
        }
        aVar.a = null;
        aVar.b = null;
        Intrinsics.checkNotNullParameter("", "<set-?>");
        aVar.c = "";
        aVar.d = false;
        aVar.e = 0;
        aVar.f = null;
        int iN = l.n();
        if (iN != 1) {
            shape = iN != 2 ? CustomLottieView.Shape.b : CustomLottieView.Shape.d;
        } else {
            shape = CustomLottieView.Shape.c;
        }
        String strE = l.e();
        CustomLottieView customLottieView2 = this.d;
        customLottieView2.setContentDescription(strE);
        customLottieView2.setShape(shape);
        ViewGroup.LayoutParams layoutParams = customLottieView2.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = l.f() == 0 ? -2 : l.f();
            layoutParams.width = l.l() != 0 ? l.l() : -2;
            customLottieView2.setLayoutParams(layoutParams);
        }
        boolean z = l instanceof K;
        if (!z) {
            customLottieView2.setCornerRadius(l.m());
            customLottieView2.setBackgroundColor(l.a());
        }
        if (l.o() != null) {
            InterfaceC0852h interfaceC0852hO = l.o();
            Intrinsics.checkNotNull(interfaceC0852hO);
            cVar.a(interfaceC0852hO);
        } else if (l instanceof H) {
            customLottieView2.setVisibility(0);
            H h = (H) l;
            Drawable drawable2 = h.a;
            Integer num = h.b;
            if (num != null) {
                int iIntValue = num.intValue();
                if (drawable2 != null) {
                    drawable2.mutate();
                }
                if (drawable2 != null) {
                    drawable2.setTint(iIntValue);
                }
                if (drawable2 != null) {
                    drawable2.setTintBlendMode(BlendMode.SRC_IN);
                }
            }
            customLottieView2.setImageDrawable(drawable2);
        } else if (l instanceof G) {
            customLottieView2.setVisibility(0);
            customLottieView2.setImageBitmap(((G) l).a);
        } else {
            if (!z) {
                throw new NoWhenBranchMatchedException();
            }
            K k = (K) l;
            Drawable drawable3 = customLottieView2.getDrawable();
            com.oplus.systemui.plugins.shared.template.component.view.a aVar2 = drawable3 instanceof com.oplus.systemui.plugins.shared.template.component.view.a ? (com.oplus.systemui.plugins.shared.template.component.view.a) drawable3 : null;
            if (aVar2 == null) {
                aVar2 = new com.oplus.systemui.plugins.shared.template.component.view.a();
                customLottieView2.setImageDrawable(null);
            }
            int iE = AbstractC0594uc.e(k.e, 0, aVar2.n);
            aVar2.C = aVar2.z;
            aVar2.z = iE;
            aVar2.B = true;
            aVar2.E = SystemClock.uptimeMillis();
            aVar2.invalidateSelf();
            Paint paint = aVar2.a;
            paint.setColor(k.l);
            aVar2.invalidateSelf();
            List colors = k.i;
            Intrinsics.checkNotNullParameter(colors, "colors");
            int size = colors.size();
            Paint paint2 = aVar2.b;
            if (size == 1) {
                aVar2.j = null;
                paint2.setColor(((Number) colors.get(0)).intValue());
                aVar2.invalidateSelf();
            } else if (colors.size() >= 2) {
                aVar2.j = colors;
                aVar2.invalidateSelf();
            }
            com.oplus.systemui.plugins.shared.template.component.model.u uVar = k.j;
            boolean z2 = uVar != null;
            aVar2.s = z2;
            Paint paint3 = aVar2.f;
            if (!z2) {
                aVar2.p = 0.0f;
                paint3.setStrokeWidth(0.0f);
                aVar2.invalidateSelf();
                aVar2.q = 0.0f;
                aVar2.invalidateSelf();
                aVar2.r = 0.0f;
                aVar2.invalidateSelf();
            }
            aVar2.invalidateSelf();
            boolean zIsEmpty = colors.isEmpty();
            Paint paint4 = aVar2.d;
            if (!zIsEmpty) {
                paint4.setColor(((Number) colors.get(0)).intValue());
                aVar2.invalidateSelf();
            }
            boolean z3 = aVar2.s;
            SizeType sizeType = k.h;
            int iOrdinal = sizeType.ordinal();
            Context context = this.c;
            if (iOrdinal == 0) {
                fQ = q(context, R.dimen.progress_widget_mini_text_size);
            } else if (iOrdinal != 1) {
                fQ = z3 ? q(context, R.dimen.progress_widget_large_text_size_has_ring) : q(context, R.dimen.progress_widget_large_text_size);
            } else {
                fQ = z3 ? q(context, R.dimen.progress_widget_small_text_size_has_ring) : q(context, R.dimen.progress_widget_small_text_size);
            }
            paint4.setTextSize(fQ);
            aVar2.invalidateSelf();
            boolean z4 = aVar2.s;
            int iOrdinal2 = sizeType.ordinal();
            if (iOrdinal2 == 0) {
                fQ2 = q(context, R.dimen.progress_widget_mini_stroke_width);
            } else if (iOrdinal2 != 1) {
                fQ2 = z4 ? q(context, R.dimen.progress_widget_large_stroke_width_has_ring) : q(context, R.dimen.progress_widget_large_stroke_width);
            } else {
                fQ2 = z4 ? q(context, R.dimen.progress_widget_small_stroke_width_has_ring) : q(context, R.dimen.progress_widget_small_stroke_width);
            }
            aVar2.m = fQ2;
            paint.setStrokeWidth(fQ2);
            paint2.setStrokeWidth(fQ2);
            aVar2.invalidateSelf();
            if (aVar2.s) {
                int iOrdinal3 = sizeType.ordinal();
                if (iOrdinal3 != 0) {
                    pair = iOrdinal3 != 1 ? new Pair(Float.valueOf(q(context, R.dimen.progress_widget_large_glow_stroke_width)), Float.valueOf(context.getResources().getDimension(R.dimen.progress_widget_large_glow_stroke_margin))) : new Pair(Float.valueOf(q(context, R.dimen.progress_widget_small_glow_stroke_width)), Float.valueOf(context.getResources().getDimension(R.dimen.progress_widget_small_glow_stroke_margin)));
                } else {
                    pair = new Pair(Float.valueOf(q(context, R.dimen.progress_widget_mini_glow_stroke_width)), Float.valueOf(context.getResources().getDimension(R.dimen.progress_widget_mini_glow_stroke_margin)));
                }
                float fFloatValue = ((Number) pair.c()).floatValue();
                aVar2.p = fFloatValue;
                paint3.setStrokeWidth(fFloatValue);
                aVar2.invalidateSelf();
                aVar2.q = q(context, R.dimen.progress_widget_glow_margin);
                aVar2.invalidateSelf();
                aVar2.r = ((Number) pair.d()).floatValue();
                aVar2.invalidateSelf();
            }
            if (uVar != null) {
                int iOrdinal4 = uVar.a.ordinal();
                if (iOrdinal4 == 1) {
                    value = CircularProgressDrawable$GlowType.c;
                } else if (iOrdinal4 != 2) {
                    value = iOrdinal4 != 3 ? CircularProgressDrawable$GlowType.b : CircularProgressDrawable$GlowType.e;
                } else {
                    value = CircularProgressDrawable$GlowType.d;
                }
                Intrinsics.checkNotNullParameter(value, "value");
                aVar2.t = value;
                aVar2.invalidateSelf();
                aVar2.v = uVar.b % 360.0f;
                aVar2.invalidateSelf();
                ArrayList arrayList = uVar.c;
                Intrinsics.checkNotNullParameter(arrayList, "<this>");
                int[] colors2 = new int[arrayList.size()];
                int size2 = arrayList.size();
                int i = 0;
                int i2 = 0;
                while (i2 < size2) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    colors2[i] = ((Number) obj).intValue();
                    i++;
                }
                Intrinsics.checkNotNullParameter(colors2, "colors");
                aVar2.u = colors2;
                aVar2.invalidateSelf();
            }
            if (k.f) {
                circularProgressDrawable$DisplayMode = CircularProgressDrawable$DisplayMode.c;
            } else {
                Bitmap bitmap = k.a;
                if (bitmap != null) {
                    Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                    aVar2.x = bitmap;
                    aVar2.invalidateSelf();
                    circularProgressDrawable$DisplayMode = CircularProgressDrawable$DisplayMode.d;
                } else {
                    aVar2.x = null;
                    aVar2.invalidateSelf();
                    circularProgressDrawable$DisplayMode = CircularProgressDrawable$DisplayMode.b;
                }
            }
            Intrinsics.checkNotNullParameter(circularProgressDrawable$DisplayMode, "<set-?>");
            aVar2.w = circularProgressDrawable$DisplayMode;
            customLottieView2.setImageDrawable(aVar2);
        }
        if (this.i) {
            customLottieView2.setOnViewClickListener(null);
            customLottieView2.setPicViewClickable(false);
        } else {
            customLottieView2.setOnViewClickListener(new h(this, l, 2));
            customLottieView2.setPicViewClickable((l.c() == null && l.d() == null) ? false : true);
        }
    }
}
