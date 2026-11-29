package com.oplus.systemui.plugins.shared.template.page.viewmodel;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.SystemProperties;
import com.oplus.systemui.plugins.r8.AbstractC0249i1;
import com.oplus.systemui.plugins.r8.AbstractC0324kl;
import com.oplus.systemui.plugins.r8.AbstractC0423o8;
import com.oplus.systemui.plugins.r8.Ae;
import com.oplus.systemui.plugins.r8.C0294jj;
import com.oplus.systemui.plugins.r8.I6;
import com.oplus.systemui.plugins.r8.InterfaceC0172f8;
import com.oplus.systemui.plugins.r8.Lm;
import com.oplus.systemui.plugins.r8.Qa;
import com.oplus.systemui.plugins.shared.data.model.LACardSectionStyle;
import com.oplus.systemui.plugins.shared.template.component.model.PositionEnum;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class Q extends AbstractC0249i1 {
    public final Context c;
    public final InterfaceC0172f8 d;
    public final C0294jj e;
    public final C0294jj f;
    public final Lm g;
    public final com.oplus.systemui.plugins.shared.template.action.a h;
    public final com.oplus.systemui.plugins.shared.template.animator.page.d i;
    public final C0294jj j;
    public final C0294jj k;
    public final C0294jj l;
    public final C0294jj m;
    public final C0294jj n;
    public final C0294jj o;
    public final C0294jj p;
    public final kotlinx.coroutines.flow.p q;
    public boolean r;
    public final Qa s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q(Context context, InterfaceC0172f8 coroutineScope, C0294jj pageInteractor, C0294jj dataRepoFlow, Lm configFlow, com.oplus.systemui.plugins.shared.template.action.a aVar, com.oplus.systemui.plugins.shared.template.animator.page.d dVar) {
        super(coroutineScope, configFlow);
        int i = 5;
        int i2 = 4;
        int i3 = 3;
        int i4 = 2;
        int i5 = 1;
        int i6 = 0;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(pageInteractor, "pageInteractor");
        Intrinsics.checkNotNullParameter(dataRepoFlow, "dataRepoFlow");
        Intrinsics.checkNotNullParameter(configFlow, "configFlow");
        this.c = context;
        this.d = coroutineScope;
        this.e = pageInteractor;
        this.f = dataRepoFlow;
        this.g = configFlow;
        this.h = aVar;
        this.i = dVar;
        C0866b c0866b = new C0866b(pageInteractor, 6);
        kotlinx.coroutines.flow.o oVar = new kotlinx.coroutines.flow.o();
        Map map = ((com.oplus.systemui.plugins.shared.data.model.b) pageInteractor.getValue()).f;
        LinkedHashMap linkedHashMap = new LinkedHashMap(kotlin.collections.a.H(map.size()));
        Iterator it = map.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            Object objA = ((com.oplus.systemui.plugins.shared.data.model.f) entry.getValue()).a();
            LACardSectionStyle lACardSectionStyle = objA instanceof LACardSectionStyle ? (LACardSectionStyle) objA : null;
            if (lACardSectionStyle == null) {
                lACardSectionStyle = LACardSectionStyle.b;
            }
            linkedHashMap.put(key, lACardSectionStyle);
        }
        this.j = kotlinx.coroutines.flow.c.f(c0866b, coroutineScope, oVar, linkedHashMap);
        Lm lm = this.g;
        this.k = kotlinx.coroutines.flow.c.f(new kotlinx.coroutines.flow.k(kotlinx.coroutines.flow.c.f(new F(lm, i4), this.d, new kotlinx.coroutines.flow.o(), Boolean.valueOf(((com.oplus.systemui.plugins.shared.data.model.h) lm.getValue()).a && ((com.oplus.systemui.plugins.shared.data.model.h) this.g.getValue()).G)), new C0873i(this.e, 8), new SingleCardPageViewModel$strokeColor$2(this, null)), this.d, new kotlinx.coroutines.flow.o(), Integer.valueOf(((com.oplus.systemui.plugins.shared.data.model.b) this.e.getValue()).c));
        Lm lm2 = this.g;
        this.l = kotlinx.coroutines.flow.c.f(new F(lm2, i3), this.d, new kotlinx.coroutines.flow.o(), Boolean.valueOf(((com.oplus.systemui.plugins.shared.data.model.h) lm2.getValue()).F && ((com.oplus.systemui.plugins.shared.data.model.h) this.g.getValue()).x));
        C0294jj c0294jj = this.e;
        this.m = kotlinx.coroutines.flow.c.f(new C0873i(c0294jj, 9), this.d, new kotlinx.coroutines.flow.o(), ((com.oplus.systemui.plugins.shared.data.model.b) c0294jj.getValue()).a);
        C0294jj c0294jj2 = this.e;
        this.n = kotlinx.coroutines.flow.c.f(new C0873i(c0294jj2, 10), this.d, new kotlinx.coroutines.flow.o(), Integer.valueOf(((com.oplus.systemui.plugins.shared.data.model.b) c0294jj2.getValue()).b));
        Lm lm3 = this.g;
        this.o = kotlinx.coroutines.flow.c.f(new F(lm3, i2), this.d, new kotlinx.coroutines.flow.o(), Integer.valueOf(((com.oplus.systemui.plugins.shared.data.model.h) lm3.getValue()).o));
        C0294jj c0294jj3 = this.e;
        this.p = kotlinx.coroutines.flow.c.f(new C0873i(c0294jj3, 11), this.d, new kotlinx.coroutines.flow.o(), Integer.valueOf(((com.oplus.systemui.plugins.shared.data.model.b) c0294jj3.getValue()).c));
        Lm lm4 = this.g;
        C0294jj c0294jjF = kotlinx.coroutines.flow.c.f(new F(lm4, i), this.d, new kotlinx.coroutines.flow.o(), Boolean.valueOf(((com.oplus.systemui.plugins.shared.data.model.h) lm4.getValue()).G));
        Lm lm5 = this.g;
        kotlinx.coroutines.flow.c.f(new F(lm5, i6), this.d, new kotlinx.coroutines.flow.o(), Boolean.valueOf(((com.oplus.systemui.plugins.shared.data.model.h) lm5.getValue()).H));
        Lm lm6 = this.g;
        C0294jj c0294jjF2 = kotlinx.coroutines.flow.c.f(new F(lm6, i5), this.d, new kotlinx.coroutines.flow.o(), Boolean.valueOf(((com.oplus.systemui.plugins.shared.data.model.h) lm6.getValue()).I));
        kotlinx.coroutines.flow.p pVarA = AbstractC0423o8.a(kotlin.collections.a.E());
        this.q = pVarA;
        C0294jj c0294jj4 = this.e;
        this.s = kotlinx.coroutines.flow.c.c(new kotlinx.coroutines.flow.j(new Qa[]{kotlinx.coroutines.flow.c.f(new com.heytap.log.collect.auto.d(20, c0294jj4, this), this.d, new kotlinx.coroutines.flow.o(), q(((com.oplus.systemui.plugins.shared.data.model.b) c0294jj4.getValue()).i)), pVarA, c0294jjF, c0294jjF2}, new SingleCardPageViewModel$effectiveMultiLight$1(5, null)));
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0249i1
    public final C0294jj g() {
        return this.j;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0249i1
    public final com.oplus.systemui.plugins.shared.template.section.viewmodel.p h(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        C0294jj c0294jj = this.e;
        C0870f c0870f = new C0870f(c0294jj, name, 1);
        kotlinx.coroutines.flow.o oVar = new kotlinx.coroutines.flow.o();
        Object obj = ((com.oplus.systemui.plugins.shared.data.model.b) c0294jj.getValue()).f.get(name);
        InterfaceC0172f8 interfaceC0172f8 = this.d;
        return new com.oplus.systemui.plugins.shared.template.section.viewmodel.p(interfaceC0172f8, kotlinx.coroutines.flow.c.f(c0870f, interfaceC0172f8, oVar, obj), this.f, this.g, this.h, this.i);
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0249i1
    public final Lm i() {
        return this.k;
    }

    public final List q(List list) {
        Ae ae;
        Ae ae2;
        if (!SystemProperties.getBoolean("persist.template.default_light", true) || !this.r) {
            return list;
        }
        ArrayList arrayList = new ArrayList(I6.W(list));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            com.oplus.systemui.plugins.shared.template.component.model.F fB = (com.oplus.systemui.plugins.shared.template.component.model.F) it.next();
            int i = fB.b;
            int i2 = fB.c;
            if (i != 1) {
                if (i == 2) {
                    if (i2 == 0) {
                        fB = com.oplus.systemui.plugins.shared.template.component.model.F.b(fB, null, false, 2043);
                    }
                    Integer num = fB.d;
                    if (num != null && num.intValue() == 0) {
                        fB = com.oplus.systemui.plugins.shared.template.component.model.F.b(fB, -1, false, 2039);
                    }
                }
            } else if (i2 == 0) {
                fB = com.oplus.systemui.plugins.shared.template.component.model.F.b(fB, null, false, 2043);
            }
            arrayList.add(fB);
        }
        ListBuilder listBuilder = new ListBuilder(10);
        listBuilder.addAll(arrayList);
        if (!listBuilder.isEmpty()) {
            ListIterator listIterator = listBuilder.listIterator(0);
            do {
                ae2 = (Ae) listIterator;
                if (!ae2.hasNext()) {
                    listBuilder.add(new com.oplus.systemui.plugins.shared.template.component.model.F(null, 1, 0, null, PositionEnum.SPECIFIED, false, 0, null, null, 0.0f, 0.0f, 2029));
                    break;
                }
            } while (((com.oplus.systemui.plugins.shared.template.component.model.F) ae2.next()).b != 1);
        } else {
            listBuilder.add(new com.oplus.systemui.plugins.shared.template.component.model.F(null, 1, 0, null, PositionEnum.SPECIFIED, false, 0, null, null, 0.0f, 0.0f, 2029));
            break;
        }
        if (!listBuilder.isEmpty()) {
            ListIterator listIterator2 = listBuilder.listIterator(0);
            do {
                ae = (Ae) listIterator2;
                if (!ae.hasNext()) {
                    listBuilder.add(new com.oplus.systemui.plugins.shared.template.component.model.F(null, 2, -1, -1, PositionEnum.SPECIFIED, false, 0, null, null, 0.0f, 0.0f, 2017));
                    break;
                }
            } while (((com.oplus.systemui.plugins.shared.template.component.model.F) ae.next()).b != 2);
        } else {
            listBuilder.add(new com.oplus.systemui.plugins.shared.template.component.model.F(null, 2, -1, -1, PositionEnum.SPECIFIED, false, 0, null, null, 0.0f, 0.0f, 2017));
            break;
        }
        return AbstractC0324kl.h(listBuilder);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x005a A[Catch: all -> 0x0058, TryCatch #1 {all -> 0x0058, blocks: (B:8:0x0051, B:14:0x005d, B:13:0x005a), top: B:48:0x0051, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x006a A[Catch: all -> 0x007a, TRY_LEAVE, TryCatch #2 {all -> 0x007a, blocks: (B:17:0x0064, B:19:0x006a, B:16:0x0060, B:8:0x0051, B:14:0x005d, B:13:0x005a), top: B:48:0x0051, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x007c  */
    /* JADX WARN: Code duplicated, block: B:28:0x0084 A[Catch: all -> 0x0093, TRY_ENTER, TryCatch #0 {all -> 0x0093, blocks: (B:28:0x0084, B:31:0x008c, B:36:0x0096, B:37:0x009a), top: B:46:0x0082 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x008a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:36:0x0096 A[Catch: all -> 0x0093, TryCatch #0 {all -> 0x0093, blocks: (B:28:0x0084, B:31:0x008c, B:36:0x0096, B:37:0x009a), top: B:46:0x0082 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x009a A[Catch: all -> 0x0093, TRY_LEAVE, TryCatch #0 {all -> 0x0093, blocks: (B:28:0x0084, B:31:0x008c, B:36:0x0096, B:37:0x009a), top: B:46:0x0082 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:43:0x00bf  */
    /* JADX WARN: Instruction removed from duplicated block: B:19:0x006a, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:42:0x00ad, please report this as an issue */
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
    public final boolean r(Context context) {
        Object objA;
        Throwable thA;
        boolean zIsActivity;
        Object objA2;
        Throwable thA2;
        Intrinsics.checkNotNullParameter(context, "context");
        Pair pair = ((com.oplus.systemui.plugins.shared.data.model.b) this.e.getValue()).g;
        if (pair == null) {
            return false;
        }
        Intent intent = (Intent) pair.c();
        PendingIntent pendingIntent = (PendingIntent) pair.d();
        com.oplus.systemui.plugins.common.util.o.d("Template", "SingleCardPageViewModel", "intent=" + intent + " pendingIntent=" + pendingIntent, null, 8);
        com.oplus.systemui.plugins.shared.template.action.a aVar = this.h;
        boolean z = true;
        if (intent != null) {
            try {
                intent.setFlags(intent.getFlags() | 268435456);
                if (aVar != null) {
                    try {
                        try {
                            if (!aVar.u(intent)) {
                                context.startActivity(intent);
                            }
                            objA = Unit.a;
                        } catch (Throwable th) {
                            objA = kotlin.b.a(th);
                        }
                        thA = Result.a(objA);
                        if (thA != null) {
                            com.oplus.systemui.plugins.common.util.o.j("Template", "SingleCardPageViewModel", "click: startActivity failed--" + thA, 8);
                            zIsActivity = false;
                        } else {
                            zIsActivity = true;
                        }
                        try {
                            if (pendingIntent != null) {
                                zIsActivity = pendingIntent.isActivity();
                                if (zIsActivity || aVar == null || !aVar.f(pendingIntent)) {
                                    pendingIntent.send();
                                    objA2 = pendingIntent;
                                } else {
                                    objA2 = pendingIntent;
                                }
                            } else {
                                com.oplus.systemui.plugins.common.util.o.t("Template", "SingleCardPageViewModel", "click: do nothing");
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
                        com.oplus.systemui.plugins.common.util.o.j("Template", "SingleCardPageViewModel", "click: onFailure--" + thA2, 8);
                        return false;
                    }
                } else {
                    context.startActivity(intent);
                    objA = Unit.a;
                    thA = Result.a(objA);
                    if (thA != null) {
                        com.oplus.systemui.plugins.common.util.o.j("Template", "SingleCardPageViewModel", "click: startActivity failed--" + thA, 8);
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
                        com.oplus.systemui.plugins.common.util.o.t("Template", "SingleCardPageViewModel", "click: do nothing");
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
                com.oplus.systemui.plugins.common.util.o.t("Template", "SingleCardPageViewModel", "click: do nothing");
                objA2 = Unit.a;
            }
        }
        thA2 = Result.a(objA2);
        if (thA2 != null) {
            return zIsActivity;
        }
        com.oplus.systemui.plugins.common.util.o.j("Template", "SingleCardPageViewModel", "click: onFailure--" + thA2, 8);
        return false;
    }
}
