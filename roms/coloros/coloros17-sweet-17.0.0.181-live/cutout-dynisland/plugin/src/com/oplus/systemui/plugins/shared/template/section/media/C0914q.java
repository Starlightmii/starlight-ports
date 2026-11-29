package com.oplus.systemui.plugins.shared.template.section.media;

import android.content.Context;
import com.oplus.systemui.plugins.r8.C0294jj;
import com.oplus.systemui.plugins.r8.Lm;
import com.oplus.systemui.plugins.r8.Qa;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.section.media.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0914q implements com.oplus.systemui.plugins.shared.template.section.viewmodel.a {
    public final Context a;
    public final com.oplus.systemui.plugins.shared.template.section.viewmodel.a b;
    public final kotlinx.coroutines.flow.p c;
    public final C0294jj d;
    public final C0294jj e;
    public final C0294jj f;
    public final C0294jj g;
    public List h;
    public int i;
    public final C0294jj j;
    public final C0294jj k;
    public final C0294jj l;
    public final C0294jj m;

    /* JADX WARN: Failed to calculate best type for var: r1v20 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v20 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r7v18 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v18 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v16 ??, new type: boolean
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 5 more
        */
    public C0914q(android.content.Context r20, com.oplus.systemui.plugins.r8.InterfaceC0172f8 r21, com.oplus.systemui.plugins.r8.Lm r22, com.oplus.systemui.plugins.shared.template.section.viewmodel.a r23) {
        /*
            Method dump skipped, instruction units count: 575
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.shared.template.section.media.C0914q.<init>(android.content.Context, com.oplus.systemui.plugins.r8.f8, com.oplus.systemui.plugins.r8.Lm, com.oplus.systemui.plugins.shared.template.section.viewmodel.a):void");
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.viewmodel.a
    public final Qa a() {
        return this.b.a();
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.viewmodel.a
    public final Lm b() {
        return this.b.b();
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.viewmodel.a
    public final com.oplus.systemui.plugins.shared.template.action.a c() {
        return this.b.c();
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.viewmodel.a
    public final Lm d() {
        return this.b.d();
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.viewmodel.a
    public final Lm e() {
        return this.b.e();
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.viewmodel.a
    public final Qa f() {
        return this.b.f();
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.viewmodel.a
    public final Lm g() {
        return this.b.g();
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.viewmodel.a
    public final com.oplus.systemui.plugins.shared.template.animator.page.d h() {
        return this.b.h();
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.viewmodel.a
    public final Lm i() {
        return this.b.i();
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.viewmodel.a
    public final Qa j() {
        return this.b.j();
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.viewmodel.a
    public final Lm k() {
        return this.b.k();
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.viewmodel.a
    public final Lm l() {
        return this.b.l();
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.viewmodel.a
    public final Lm m() {
        return this.b.m();
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.viewmodel.a
    public final com.oplus.systemui.plugins.shared.template.component.model.v n(Class clazz, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return this.b.n(clazz, name);
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.viewmodel.a
    public final Lm o(Class clazz, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return this.b.o(clazz, name);
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.viewmodel.a
    public final Qa p() {
        return this.b.p();
    }

    public final boolean q() {
        return ((Boolean) ((kotlinx.coroutines.flow.p) this.k.b).getValue()).booleanValue();
    }
}
