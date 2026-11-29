package com.oplus.systemui.plugins.shared.template.component.module;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.r8.H6;
import com.oplus.systemui.plugins.r8.T7;
import com.oplus.systemui.plugins.r8.Y4;
import com.oplus.systemui.plugins.shared.data.parse.LiveAreaType;
import com.oplus.systemui.plugins.shared.template.component.model.C0853i;
import com.oplus.systemui.plugins.shared.template.component.model.C0854j;
import com.oplus.systemui.plugins.shared.template.component.model.C0855k;
import com.oplus.systemui.plugins.shared.template.component.model.H;
import com.oplus.systemui.plugins.shared.template.component.model.InterfaceC0852h;
import com.oplus.systemui.plugins.shared.template.component.model.InterfaceC0856l;
import com.oplus.systemui.plugins.shared.template.component.model.K;
import com.oplus.systemui.plugins.shared.template.component.model.L;
import com.oplus.systemui.plugins.shared.template.component.model.LabelType;
import com.oplus.systemui.plugins.shared.template.component.model.SizeType;
import com.oplus.systemui.plugins.shared.template.component.view.ContentSwitchView;
import com.oplus.systemui.plugins.shared.template.component.view.CustomLottieView;
import com.oplus.systemui.plugins.shared.template.component.view.IconLabelView;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class n extends AbstractC0863a implements com.oplus.systemui.plugins.shared.template.action.b {
    public final int A;
    public final int B;
    public final p C;
    public final p D;
    public final i E;
    public boolean F;
    public final Class G;
    public final Context c;
    public final IconLabelView d;
    public final com.oplus.systemui.plugins.shared.template.action.a e;
    public final String f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;
    public final int l;
    public final int m;
    public final int n;
    public final int o;
    public final int p;
    public final int q;
    public final int r;
    public final int s;
    public final int t;
    public final int u;
    public final int v;
    public final int w;
    public final int x;
    public final int y;
    public final int z;

    public n(Context context, ViewGroup root, IconLabelView iconLabelView, com.oplus.systemui.plugins.shared.template.action.a aVar, String name) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(iconLabelView, "iconLabelView");
        Intrinsics.checkNotNullParameter(name, "name");
        this.c = context;
        this.d = iconLabelView;
        this.e = aVar;
        this.f = name;
        this.g = T7.a(context, R.color.label_default_color);
        this.h = T7.a(context, R.color.white_with_15_percent_alpha);
        this.i = context.getResources().getDimensionPixelSize(R.dimen.button_dense_padding);
        this.j = context.getResources().getDimensionPixelSize(R.dimen.button_padding);
        this.k = context.getResources().getDimensionPixelSize(R.dimen.button_text_min_padding);
        this.l = context.getResources().getDimensionPixelSize(R.dimen.button_text_padding);
        this.m = context.getResources().getDimensionPixelSize(R.dimen.button_radius);
        this.n = context.getResources().getDimensionPixelSize(R.dimen.button_mid_height);
        this.o = context.getResources().getDimensionPixelSize(R.dimen.button_height);
        this.p = context.getResources().getDimensionPixelSize(R.dimen.button_min_width);
        this.q = context.getResources().getDimensionPixelSize(R.dimen.button_min_width_header_area);
        this.r = context.getResources().getDimensionPixelSize(R.dimen.button_max_width);
        this.s = context.getResources().getDimensionPixelSize(R.dimen.label_button_min_width_assist_ext_area);
        this.t = context.getResources().getDimensionPixelSize(R.dimen.label_mini_icon_text_padding);
        this.u = context.getResources().getDimensionPixelSize(R.dimen.label_icon_text_padding);
        this.v = context.getResources().getDimensionPixelSize(R.dimen.label_padding);
        this.w = context.getResources().getDimensionPixelSize(R.dimen.label_stroke_width);
        this.x = context.getResources().getDimensionPixelSize(R.dimen.label_height);
        this.y = context.getResources().getDimensionPixelSize(R.dimen.label_radius);
        this.z = context.getResources().getDimensionPixelSize(R.dimen.label_icon_min_width);
        this.A = context.getResources().getDimensionPixelSize(R.dimen.label_icon_max_width);
        this.B = context.getResources().getDimensionPixelSize(R.dimen.label_text_max_width);
        this.C = new p(context, iconLabelView, iconLabelView.getIconView(), aVar, "");
        p pVar = new p(context, iconLabelView, iconLabelView.getBgView(), aVar, "bg");
        pVar.i = true;
        this.D = pVar;
        this.E = new i(context, iconLabelView, iconLabelView.getTextView(), aVar, "");
        this.G = com.oplus.systemui.plugins.shared.template.component.model.w.class;
    }

    public static H r(n nVar, Drawable drawable, InterfaceC0852h interfaceC0852h, int i) {
        Drawable drawable2 = (i & 1) != 0 ? null : drawable;
        InterfaceC0852h interfaceC0852h2 = (i & 2) != 0 ? null : interfaceC0852h;
        nVar.getClass();
        return new H(drawable2, interfaceC0852h2, 0, -1, -1, 0.0f, null, null, null, 1818);
    }

    @Override // com.oplus.systemui.plugins.shared.template.action.b
    public final void a(int i, boolean z) {
        this.E.a(i, z);
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.module.AbstractC0863a
    public final void f(boolean z) {
        this.a = z;
        this.E.a = z;
        this.C.f(z);
        this.D.f(z);
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.module.AbstractC0863a
    public final void h(boolean z) {
        this.d.setEnableStrokeLight(z);
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.module.AbstractC0863a
    public final Class j() {
        return this.G;
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.module.AbstractC0863a
    public final String k() {
        return this.f;
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.module.AbstractC0863a
    public final void l() {
        IconLabelView iconLabelView = this.d;
        iconLabelView.setVisibility(8);
        com.heytap.log.util.e eVar = iconLabelView.f;
        if (eVar != null) {
            View view = (View) eVar.b;
            if (view.getForeground() instanceof Y4) {
                view.setForeground(null);
            }
            view.removeOnLayoutChangeListener((com.oplus.systemui.plugins.seedling.capsule.a) eVar.c);
        }
        iconLabelView.f = null;
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.module.AbstractC0863a
    public final void n() {
        this.d.setVisibility(0);
    }

    /* JADX WARN: Code duplicated, block: B:118:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:119:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:121:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:122:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:125:0x0204  */
    /* JADX WARN: Code duplicated, block: B:126:0x0207  */
    /* JADX WARN: Code duplicated, block: B:129:0x0216  */
    /* JADX WARN: Code duplicated, block: B:130:0x021a  */
    /* JADX WARN: Code duplicated, block: B:135:0x0244  */
    /* JADX WARN: Code duplicated, block: B:138:0x0249  */
    /* JADX WARN: Code duplicated, block: B:140:0x0254  */
    /* JADX WARN: Code duplicated, block: B:145:0x025d  */
    /* JADX WARN: Code duplicated, block: B:148:? A[RETURN, SYNTHETIC] */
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
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public final void b(com.oplus.systemui.plugins.shared.template.component.model.w data) {
        boolean z;
        GradientDrawable gradientDrawable;
        int i;
        InterfaceC0856l interfaceC0856l;
        boolean z2;
        boolean z3;
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(data, "data");
        Intent intent = data.m;
        PendingIntent pendingIntent = data.n;
        boolean z4 = (intent == null && pendingIntent == null) ? false : true;
        p pVar = this.C;
        pVar.i = z4;
        boolean z5 = (intent == null && pendingIntent == null) ? false : true;
        i iVar = this.E;
        iVar.l = z5;
        IconLabelView.IconPosition iconPosition = data.h;
        IconLabelView iconLabelView = this.d;
        iconLabelView.setIconPosition(iconPosition);
        boolean z6 = data.f;
        iconLabelView.setIsButton(z6);
        Integer num = data.j;
        com.oplus.systemui.plugins.shared.template.component.model.r rVar = data.a;
        Pair pair = data.k;
        LabelType labelType = data.e;
        L l = data.b;
        if (!z6) {
            if (labelType == LabelType.b) {
                p();
                ViewGroup.LayoutParams layoutParams = iconLabelView.getLayoutParams();
                layoutParams.width = -2;
                layoutParams.height = -2;
                iconLabelView.setLayoutParams(layoutParams);
            } else {
                iVar.j = false;
                ContentSwitchView contentSwitchView = iVar.d;
                contentSwitchView.getCurrentView().setHorizontalFadingEdgeEnabled(false);
                contentSwitchView.getTargetView().setHorizontalFadingEdgeEnabled(false);
                if (l != null) {
                    iconLabelView.invalidate();
                }
                ViewGroup.LayoutParams layoutParams2 = iconLabelView.getLayoutParams();
                layoutParams2.width = -2;
                layoutParams2.height = num != null ? num.intValue() : this.x;
                int iOrdinal = labelType.ordinal();
                z = true;
                if (iOrdinal == 1) {
                    p();
                    layoutParams2.height = -2;
                    CustomLottieView iconView = iconLabelView.getIconView();
                    iconView.setMinimumWidth(this.z);
                    iconView.setMaxWidth(this.A);
                } else if (iOrdinal != 5) {
                    iconLabelView.setCornerRadius(this.y);
                    iconLabelView.setViewShape(IconLabelView.Shape.d);
                    if (labelType == LabelType.f) {
                        if (iconLabelView.getForeground() instanceof GradientDrawable) {
                            Drawable foreground = iconLabelView.getForeground();
                            Intrinsics.checkNotNull(foreground, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
                            gradientDrawable = (GradientDrawable) foreground;
                        } else {
                            Drawable drawable = this.c.getDrawable(R.drawable.icon_label_view_fg_ic);
                            Intrinsics.checkNotNull(drawable, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
                            gradientDrawable = (GradientDrawable) drawable;
                        }
                        int i4 = data.d;
                        Integer numValueOf = Integer.valueOf(i4);
                        if (i4 == 0) {
                            numValueOf = null;
                        }
                        gradientDrawable.setStroke(this.w, numValueOf != null ? numValueOf.intValue() : this.g);
                        gradientDrawable.setCornerRadius(data.g);
                        iconLabelView.setForeground(gradientDrawable);
                    }
                    LabelType labelType2 = LabelType.e;
                    int i5 = this.v;
                    int i6 = labelType == labelType2 ? 0 : i5;
                    if (rVar != null) {
                        iconLabelView.setIconMargin(i6);
                    } else {
                        iconLabelView.setIconMargin(0);
                    }
                    s(i5, data);
                } else {
                    p();
                    int i7 = pair.c() == SizeType.b ? this.t : this.u;
                    if (rVar != null) {
                        iconLabelView.setIconMargin(i7);
                    } else {
                        iconLabelView.setIconMargin(0);
                    }
                }
                iconLabelView.setLayoutParams(layoutParams2);
            }
            if (rVar != null) {
                iVar.n();
                iVar.b(rVar);
            } else {
                iVar.l();
            }
            if (l != null) {
                pVar.n();
                pVar.b(l);
            } else {
                pVar.l();
            }
            ContentSwitchView textView = iconLabelView.getTextView();
            if (pair.d() == LiveAreaType.e) {
                i = this.B;
            } else {
                i = IntCompanionObject.MAX_VALUE;
            }
            textView.setMaxTextWidth(i);
            iconLabelView.setContentDescription(data.o);
            interfaceC0856l = data.c;
            if (interfaceC0856l != null) {
                q(interfaceC0856l);
            } else {
                q(new C0854j(this.h));
            }
            if (z6 && H6.S(LabelType.c, LabelType.b, LabelType.g).contains(labelType)) {
                z2 = false;
                q(new C0854j(0));
            } else {
                z2 = false;
            }
            if (!this.F) {
                iconLabelView.setOnViewClickListener(new h(this, data, 1));
            }
            if (z6) {
            }
            if (data.m == null || pendingIntent != null) {
                z3 = z;
            } else {
                z3 = z2;
            }
            iconLabelView.setIconLabelViewClickable(z3);
        }
        iconLabelView.setCornerRadius(this.m);
        if (l != null) {
            iconLabelView.invalidate();
        }
        ViewGroup.LayoutParams layoutParams3 = iconLabelView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3;
        if (labelType == LabelType.c) {
            IconLabelView.Shape shape = data.i;
            iconLabelView.setViewShape(shape);
            if (shape == IconLabelView.Shape.d && (pair.d() == LiveAreaType.e || pair.d() == LiveAreaType.f)) {
                iconLabelView.setMinimumWidth(this.s);
            }
            int iIntValue = num != null ? num.intValue() : this.o;
            marginLayoutParams.height = iIntValue;
            marginLayoutParams.width = iIntValue;
            iconLabelView.setIconMargin(0);
            s(0, data);
        } else {
            SizeType sizeType = (SizeType) pair.c();
            boolean z7 = l instanceof K;
            iconLabelView.setViewShape(z7 ? IconLabelView.Shape.c : IconLabelView.Shape.d);
            marginLayoutParams.height = num != null ? num.intValue() : this.n;
            iconLabelView.setMinimumWidth(pair.d() == LiveAreaType.c ? this.q : this.p);
            if (z7) {
                i2 = ((K) l).g;
            } else {
                i2 = sizeType == SizeType.e ? IntCompanionObject.MAX_VALUE : this.r;
            }
            iconLabelView.setMaxWidth(i2);
            if (labelType == LabelType.e) {
                i3 = 0;
            } else {
                i3 = (sizeType == SizeType.b || sizeType == SizeType.c) ? this.k : this.l;
            }
            s(data.l != 0 ? this.i : this.j, data);
            if (rVar != null) {
                iconLabelView.setIconMargin(i3);
            } else {
                iconLabelView.setIconMargin(0);
            }
        }
        iconLabelView.setLayoutParams(marginLayoutParams);
        z = true;
        if (rVar != null) {
            iVar.n();
            iVar.b(rVar);
        } else {
            iVar.l();
        }
        if (l != null) {
            pVar.n();
            pVar.b(l);
        } else {
            pVar.l();
        }
        ContentSwitchView textView2 = iconLabelView.getTextView();
        if (pair.d() == LiveAreaType.e) {
            i = this.B;
        } else {
            i = IntCompanionObject.MAX_VALUE;
        }
        textView2.setMaxTextWidth(i);
        iconLabelView.setContentDescription(data.o);
        interfaceC0856l = data.c;
        if (interfaceC0856l != null) {
            q(interfaceC0856l);
        } else {
            q(new C0854j(this.h));
        }
        if (z6) {
            z2 = false;
        } else {
            z2 = false;
        }
        if (!this.F) {
            iconLabelView.setOnViewClickListener(new h(this, data, 1));
        }
        if (z6) {
            if (data.m == null) {
                z3 = z;
            } else {
                z3 = z;
            }
            iconLabelView.setIconLabelViewClickable(z3);
        }
    }

    public final void p() {
        IconLabelView.Shape shape = IconLabelView.Shape.b;
        IconLabelView iconLabelView = this.d;
        iconLabelView.setViewShape(shape);
        iconLabelView.setCornerRadius(0.0f);
        iconLabelView.setIconMargin(0);
        s(0, null);
    }

    public final void q(InterfaceC0856l bg) {
        Intrinsics.checkNotNullParameter(bg, "bg");
        boolean z = bg instanceof C0854j;
        IconLabelView iconLabelView = this.d;
        p pVar = this.D;
        if (z) {
            pVar.l();
            iconLabelView.setColorLabelBackground(((C0854j) bg).a);
            return;
        }
        if (bg instanceof C0855k) {
            iconLabelView.setBackground(null);
            iconLabelView.a();
            pVar.n();
            pVar.b(r(this, com.heytap.log.core.bean.b.L(((C0855k) bg).a), null, 2));
            return;
        }
        if (!(bg instanceof C0853i)) {
            throw new NoWhenBranchMatchedException();
        }
        iconLabelView.setBackground(null);
        iconLabelView.a();
        pVar.n();
        pVar.b(r(this, null, ((C0853i) bg).a, 1));
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0022  */
    public final void s(int i, com.oplus.systemui.plugins.shared.template.component.model.w wVar) {
        Object objB;
        int i2;
        InterfaceC0856l interfaceC0856l;
        if (wVar == null || (interfaceC0856l = wVar.c) == null || (objB = interfaceC0856l.b()) == null) {
            objB = 0;
        }
        if (Intrinsics.areEqual(objB, (Object) 0)) {
            i2 = (wVar != null ? wVar.e : null) == LabelType.f ? this.w : 0;
        }
        int i3 = i + i2;
        this.d.setPaddingRelative(i3, i2, i3, i2);
    }
}
