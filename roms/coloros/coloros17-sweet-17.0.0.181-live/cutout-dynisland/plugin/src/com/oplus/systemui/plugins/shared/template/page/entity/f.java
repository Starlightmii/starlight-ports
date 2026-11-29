package com.oplus.systemui.plugins.shared.template.page.entity;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.r8.AbstractC0249i1;
import com.oplus.systemui.plugins.r8.Nf;
import com.oplus.systemui.plugins.r8.V8;
import com.oplus.systemui.plugins.shared.data.model.LACapsuleSectionStyle;
import com.oplus.systemui.plugins.shared.template.component.view.CustomLottieView;
import com.oplus.systemui.plugins.shared.template.page.viewmodel.v;
import com.oplus.systemui.plugins.shared.template.section.entity.w;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class f extends u {
    public final Context h;
    public final Context i;
    public final v j;
    public final ViewGroup k;
    public com.oplus.systemui.plugins.shared.template.common.a l;
    public final View m;
    public com.oplus.systemui.plugins.shared.template.common.a n;
    public ViewGroup o;
    public CustomLottieView p;
    public final int q;
    public final LinkedHashMap r;
    public final ViewGroup s;
    public final ViewGroup t;
    public final Object u;
    public final boolean v;
    public final LinkedHashMap w;

    public f(Context context, Context hostContext, v vm, ViewGroup rootView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(hostContext, "hostContext");
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.h = context;
        this.i = hostContext;
        this.j = vm;
        this.k = rootView;
        View viewFindViewById = rootView.findViewById(R.id.space);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.m = viewFindViewById;
        this.q = com.oplus.systemui.plugins.common.config.a.d() ? context.getResources().getDimensionPixelOffset(R.dimen.capsule_view_max_width_tablet) : ((Boolean) com.oplus.systemui.plugins.common.config.a.i.getValue()).booleanValue() && com.oplus.systemui.plugins.common.config.b.d.q().b ? context.getResources().getDimensionPixelOffset(R.dimen.capsule_view_max_width_left_corner) : context.getResources().getDimensionPixelOffset(R.dimen.capsule_view_max_width);
        LinkedHashMap linkedHashMapK = kotlin.collections.a.K(new Pair("left", null), new Pair("right", null));
        this.r = linkedHashMapK;
        View viewFindViewById2 = rootView.findViewById(R.id.left_section);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewFindViewById2;
        this.s = viewGroup;
        View viewFindViewById3 = rootView.findViewById(R.id.right_section);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        ViewGroup viewGroup2 = (ViewGroup) viewFindViewById3;
        this.t = viewGroup2;
        this.u = kotlin.collections.a.J(new Pair("left", viewGroup), new Pair("right", viewGroup2));
        ConstraintLayout constraintLayout = rootView instanceof ConstraintLayout ? (ConstraintLayout) rootView : null;
        if (constraintLayout != null) {
            constraintLayout.setMinWidth(com.oplus.systemui.plugins.common.config.a.d() ? context.getResources().getDimensionPixelOffset(R.dimen.capsule_view_min_width_tablet) : context.getResources().getDimensionPixelOffset(R.dimen.capsule_view_min_width));
        }
        this.v = true;
        this.w = linkedHashMapK;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003f A[Catch: all -> 0x003d, TryCatch #2 {all -> 0x003d, blocks: (B:8:0x0036, B:14:0x0042, B:13:0x003f), top: B:50:0x0036, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x004f A[Catch: all -> 0x005f, TRY_LEAVE, TryCatch #3 {all -> 0x005f, blocks: (B:17:0x0049, B:19:0x004f, B:16:0x0045, B:8:0x0036, B:14:0x0042, B:13:0x003f), top: B:50:0x0036, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x0061  */
    /* JADX WARN: Code duplicated, block: B:28:0x0069 A[Catch: all -> 0x0078, TRY_ENTER, TryCatch #1 {all -> 0x0078, blocks: (B:28:0x0069, B:31:0x0071, B:36:0x007b, B:37:0x007f), top: B:48:0x0067 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x006f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:36:0x007b A[Catch: all -> 0x0078, TryCatch #1 {all -> 0x0078, blocks: (B:28:0x0069, B:31:0x0071, B:36:0x007b, B:37:0x007f), top: B:48:0x0067 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x007f A[Catch: all -> 0x0078, TRY_LEAVE, TryCatch #1 {all -> 0x0078, blocks: (B:28:0x0069, B:31:0x0071, B:36:0x007b, B:37:0x007f), top: B:48:0x0067 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x0092  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a4  */
    /* JADX WARN: Instruction removed from duplicated block: B:19:0x004f, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:42:0x0092, please report this as an issue */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.oplus.systemui.plugins.shared.template.page.entity.g
    public final boolean a() {
        Object objA;
        Throwable thA;
        boolean zIsActivity;
        Object objA2;
        Throwable thA2;
        v vVar = this.j;
        Pair pair = ((com.oplus.systemui.plugins.shared.data.model.b) vVar.e.getValue()).g;
        if (pair == null) {
            return false;
        }
        Intent intent = (Intent) pair.c();
        PendingIntent pendingIntent = (PendingIntent) pair.d();
        Context context = vVar.c;
        com.oplus.systemui.plugins.baseservice.common.d dVar = vVar.h;
        boolean z = true;
        if (intent != null) {
            try {
                intent.setFlags(intent.getFlags() | 268435456);
                if (dVar != null) {
                    try {
                        try {
                            if (!dVar.u(intent)) {
                                context.startActivity(intent);
                            }
                            objA = Unit.a;
                        } catch (Throwable th) {
                            objA = kotlin.b.a(th);
                        }
                        thA = Result.a(objA);
                        if (thA != null) {
                            com.oplus.systemui.plugins.common.util.o.j("Template", "CapsulePageViewModel", "click: startActivity failed--" + thA, 8);
                            zIsActivity = false;
                        } else {
                            zIsActivity = true;
                        }
                        try {
                            if (pendingIntent != null) {
                                zIsActivity = pendingIntent.isActivity();
                                if (zIsActivity || dVar == null || !dVar.f(pendingIntent)) {
                                    pendingIntent.send();
                                    objA2 = pendingIntent;
                                } else {
                                    objA2 = pendingIntent;
                                }
                            } else {
                                com.oplus.systemui.plugins.common.util.o.t("Template", "CapsulePageViewModel", "click: do nothing");
                                objA2 = Unit.a;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            z = zIsActivity;
                            objA2 = kotlin.b.a(th);
                            zIsActivity = z;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        objA2 = kotlin.b.a(th);
                        zIsActivity = z;
                        thA2 = Result.a(objA2);
                        if (thA2 != null) {
                            return zIsActivity;
                        }
                        com.oplus.systemui.plugins.common.util.o.j("Template", "CapsulePageViewModel", "click: onFailure--" + thA2, 8);
                        return false;
                    }
                } else {
                    context.startActivity(intent);
                    objA = Unit.a;
                    thA = Result.a(objA);
                    if (thA != null) {
                        com.oplus.systemui.plugins.common.util.o.j("Template", "CapsulePageViewModel", "click: startActivity failed--" + thA, 8);
                        zIsActivity = false;
                    } else {
                        zIsActivity = true;
                    }
                    if (pendingIntent != null) {
                        zIsActivity = pendingIntent.isActivity();
                        if (zIsActivity) {
                            pendingIntent.send();
                            objA2 = pendingIntent;
                        } else {
                            pendingIntent.send();
                            objA2 = pendingIntent;
                        }
                    } else {
                        com.oplus.systemui.plugins.common.util.o.t("Template", "CapsulePageViewModel", "click: do nothing");
                        objA2 = Unit.a;
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                z = false;
            }
        } else {
            zIsActivity = false;
            if (pendingIntent != null) {
                zIsActivity = pendingIntent.isActivity();
                if (zIsActivity) {
                    pendingIntent.send();
                    objA2 = pendingIntent;
                } else {
                    pendingIntent.send();
                    objA2 = pendingIntent;
                }
            } else {
                com.oplus.systemui.plugins.common.util.o.t("Template", "CapsulePageViewModel", "click: do nothing");
                objA2 = Unit.a;
            }
        }
        thA2 = Result.a(objA2);
        if (thA2 != null) {
            return zIsActivity;
        }
        com.oplus.systemui.plugins.common.util.o.j("Template", "CapsulePageViewModel", "click: onFailure--" + thA2, 8);
        return false;
    }

    @Override // com.oplus.systemui.plugins.shared.template.page.entity.u, com.oplus.systemui.plugins.shared.template.page.entity.g
    public final V8 b() {
        super.b();
        ViewGroup viewGroup = this.o;
        this.n = viewGroup != null ? com.oplus.systemui.plugins.shared.template.common.b.a(viewGroup, Nf.a.e, new CapsulePage$bind$1(this, null)) : null;
        com.oplus.systemui.plugins.shared.template.common.a aVarA = com.oplus.systemui.plugins.shared.template.common.b.a(this.k, Nf.a.e, new CapsulePage$bind$2(this, null));
        this.l = aVarA;
        return aVarA;
    }

    @Override // com.oplus.systemui.plugins.shared.template.page.entity.g
    public final AbstractC0249i1 c() {
        return this.j;
    }

    @Override // com.oplus.systemui.plugins.shared.template.page.entity.g
    public final ViewGroup d() {
        return this.k;
    }

    @Override // com.oplus.systemui.plugins.shared.template.page.entity.u, com.oplus.systemui.plugins.shared.template.page.entity.g
    public final void dispose() {
        super.dispose();
        ViewGroup viewGroup = this.o;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        com.oplus.systemui.plugins.shared.template.common.a aVar = this.n;
        if (aVar != null) {
            aVar.dispose();
        }
        com.oplus.systemui.plugins.shared.template.common.a aVar2 = this.l;
        if (aVar2 != null) {
            aVar2.dispose();
        }
        this.n = null;
        this.l = null;
    }

    @Override // com.oplus.systemui.plugins.shared.template.page.entity.c
    public final boolean i() {
        return this.v;
    }

    @Override // com.oplus.systemui.plugins.shared.template.page.entity.u
    public final LinkedHashMap k() {
        return this.w;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map] */
    @Override // com.oplus.systemui.plugins.shared.template.page.entity.u
    public final void l(String sectionName) {
        Intrinsics.checkNotNullParameter(sectionName, "sectionName");
        ?? r0 = this.u;
        ViewGroup viewGroup = (ViewGroup) r0.get(sectionName);
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        LinkedHashMap linkedHashMap = this.r;
        w wVar = (w) linkedHashMap.get(sectionName);
        if (wVar != null) {
            wVar.dispose();
        }
        linkedHashMap.put(sectionName, null);
        ViewGroup viewGroup2 = (ViewGroup) r0.get(sectionName);
        if (viewGroup2 != null) {
            viewGroup2.setVisibility(8);
        }
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Object, java.util.Map] */
    @Override // com.oplus.systemui.plugins.shared.template.page.entity.u
    public final void m(String name, Object obj, com.oplus.systemui.plugins.shared.template.section.viewmodel.a vm) {
        LACapsuleSectionStyle sectionStyle = (LACapsuleSectionStyle) obj;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(sectionStyle, "toStyle");
        Intrinsics.checkNotNullParameter(vm, "sectionViewModel");
        com.oplus.systemui.plugins.shared.template.section.factory.a aVar = com.oplus.systemui.plugins.shared.template.section.factory.a.a;
        Context context = this.h;
        Context hostContext = this.i;
        aVar.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(hostContext, "hostContext");
        Intrinsics.checkNotNullParameter(sectionStyle, "sectionStyle");
        Intrinsics.checkNotNullParameter(vm, "vm");
        Integer num = (Integer) com.oplus.systemui.plugins.shared.template.section.factory.a.b.get(sectionStyle);
        w gVar = null;
        if (num != null) {
            View viewInflate = LayoutInflater.from(context).inflate(num.intValue(), (ViewGroup) null, false);
            ViewGroup viewGroup = viewInflate instanceof ViewGroup ? (ViewGroup) viewInflate : null;
            if (viewGroup != null) {
                viewGroup.setImportantForAccessibility(2);
                int iOrdinal = sectionStyle.ordinal();
                if (iOrdinal == 1) {
                    gVar = new com.oplus.systemui.plugins.shared.template.section.entity.g(context, vm, viewGroup);
                } else if (iOrdinal == 2) {
                    gVar = new com.oplus.systemui.plugins.shared.template.section.entity.i(context, vm, viewGroup);
                } else if (iOrdinal == 3) {
                    gVar = new com.oplus.systemui.plugins.shared.template.section.entity.e(context, vm, viewGroup);
                }
            }
        }
        if (gVar != null) {
            ?? r9 = this.u;
            com.oplus.systemui.plugins.common.util.o.t("Template", "CapsulePage", "capsule--sectionStyleChange: name: " + name + ", toStyle:" + sectionStyle + ", " + gVar + ", " + r9.get(name));
            ViewGroup viewGroup2 = (ViewGroup) r9.get(name);
            if (viewGroup2 != null) {
                viewGroup2.removeAllViews();
            }
            this.r.put(name, gVar);
            ViewGroup viewGroup3 = (ViewGroup) r9.get(name);
            if (viewGroup3 != null) {
                viewGroup3.addView(gVar.h());
            }
            ViewGroup viewGroup4 = (ViewGroup) r9.get(name);
            if (viewGroup4 != null) {
                viewGroup4.setVisibility(0);
            }
        }
    }
}
