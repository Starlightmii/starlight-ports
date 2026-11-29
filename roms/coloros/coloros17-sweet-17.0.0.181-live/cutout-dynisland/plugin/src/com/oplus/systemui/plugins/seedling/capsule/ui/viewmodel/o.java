package com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel;

import android.content.Context;
import com.oplus.systemui.plugins.seedling.capsule.data.model.ContentState;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.InterfaceC0831e;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class o implements InterfaceC0831e {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final int e;
    public final boolean f;
    public final /* synthetic */ u g;
    public final /* synthetic */ com.oplus.systemui.plugins.seedling.capsule.ui.model.f h;
    public final /* synthetic */ Boolean i;
    public final /* synthetic */ com.oplus.systemui.plugins.seedling.capsule.ui.model.f j;
    public final /* synthetic */ boolean k;

    /* JADX WARN: Code duplicated, block: B:31:0x008a A[EDGE_INSN: B:31:0x008a->B:32:0x008b BREAK  A[LOOP:0: B:24:0x006f->B:60:0x006f]] */
    /* JADX WARN: Type inference failed for: r10v13, types: [java.lang.Iterable, java.lang.Object, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r11v10, types: [java.lang.Iterable, java.lang.Object, java.util.Collection] */
    public o(boolean z, boolean z2, boolean z3, u uVar, boolean z4, com.oplus.systemui.plugins.seedling.capsule.ui.model.f fVar, Boolean bool, com.oplus.systemui.plugins.seedling.capsule.ui.model.f fVar2, boolean z5) {
        boolean z6;
        ?? r11;
        this.g = uVar;
        this.h = fVar;
        this.i = bool;
        this.j = fVar2;
        this.k = z5;
        this.a = z;
        this.b = z2;
        this.c = z3;
        com.oplus.systemui.plugins.seedling.capsule.ui.model.f fVar3 = fVar == null ? uVar.g : fVar;
        uVar.getClass();
        com.oplus.systemui.plugins.common.util.o.d("Capsule", "BaseCapsuleContainerViewModel", "seizeInstant-->isAppToCapsule=" + z3 + " isMiniToNormal=" + z4, null, 8);
        boolean z7 = false;
        if (!z3 && !z4) {
            com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e eVar = com.oplus.systemui.plugins.seedling.card.ui.viewmodel.s.o;
            Context context = uVar.a;
            com.oplus.systemui.plugins.seedling.card.data.model.a aVar = eVar.r(context).f;
            int i = aVar != null ? aVar.C : 0;
            com.oplus.systemui.plugins.seedling.card.data.model.a aVar2 = eVar.r(context).f;
            if (aVar2 == null) {
                z6 = false;
                break;
            }
            z6 = true;
            if (aVar2.B && ((r11 = fVar3.a) == 0 || !r11.isEmpty())) {
                Iterator it = r11.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z6 = false;
                        break;
                    }
                    com.oplus.systemui.plugins.seedling.capsule.ui.model.g gVar = (com.oplus.systemui.plugins.seedling.capsule.ui.model.g) it.next();
                    if (Intrinsics.areEqual(gVar.a, fVar3.b) && i == gVar.d) {
                        break;
                    }
                }
            } else {
                z6 = false;
                break;
            }
            if (z6) {
                if (u.r()) {
                    if (!com.oplus.systemui.plugins.seedling.state.q.i.D().b.h) {
                        ?? r10 = fVar3.a;
                        if (r10 == 0 || !r10.isEmpty()) {
                            Iterator it2 = r10.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    com.oplus.systemui.plugins.seedling.capsule.ui.model.g gVar2 = (com.oplus.systemui.plugins.seedling.capsule.ui.model.g) it2.next();
                                    if (!Intrinsics.areEqual(gVar2.a, fVar3.b) || gVar2.e) {
                                    }
                                }
                            }
                        }
                        z7 = z6;
                    }
                    eVar.r(context).e();
                } else {
                    z7 = z6;
                }
            }
        }
        this.d = z7;
        this.e = u.f(uVar, fVar == null ? uVar.g : fVar);
        this.f = uVar.l;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.List] */
    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.InterfaceC0831e
    public final int a() {
        com.oplus.systemui.plugins.seedling.capsule.ui.model.f fVar = this.h;
        if (fVar == null) {
            fVar = this.g.g;
        }
        return fVar.a.size();
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.InterfaceC0831e
    public final boolean b() {
        return this.a;
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.InterfaceC0831e
    public final int c() {
        com.oplus.systemui.plugins.seedling.card.ui.viewmodel.o oVarQ = com.oplus.systemui.plugins.seedling.card.ui.viewmodel.o.z.q(this.g.a);
        if (oVarQ.j) {
            return oVarQ.n.size();
        }
        ArrayList arrayList = oVarQ.g;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.InterfaceC0831e
    public final boolean f() {
        return this.b;
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.InterfaceC0831e
    public final boolean g() {
        Boolean bool = this.i;
        if (bool != null) {
            return bool.booleanValue();
        }
        ArrayList arrayList = this.g.m;
        if (arrayList == null || !arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (((com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj).e) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.x
    public final int h() {
        return this.e;
    }

    public final String toString() {
        com.oplus.systemui.plugins.seedling.capsule.ui.model.f fVar = this.j;
        u uVar = this.g;
        boolean zB = (fVar == null ? uVar.f : fVar).b();
        com.oplus.systemui.plugins.seedling.capsule.ui.model.f fVar2 = this.h;
        boolean z = zB != (fVar2 == null ? uVar.g : fVar2).b();
        if (fVar == null) {
            fVar = uVar.f;
        }
        String str = fVar.b;
        if (fVar2 == null) {
            fVar2 = uVar.g;
        }
        boolean z2 = !Intrinsics.areEqual(str, fVar2.b);
        StringBuilder sb = new StringBuilder("a2C: ");
        sb.append(this.c);
        sb.append(", ls: ");
        com.heytap.log.a.A(sb, this.f, ", tSC: ", z, ", cSC: ");
        sb.append(z2);
        sb.append(", t: ");
        sb.append(this.k);
        return sb.toString();
    }

    public final boolean y() {
        u uVar = this.g;
        com.oplus.systemui.plugins.seedling.capsule.ui.model.f fVar = this.j;
        if (fVar == null) {
            fVar = uVar.f;
        }
        ContentState contentState = fVar.c;
        ContentState contentState2 = ContentState.d;
        boolean z = contentState == contentState2;
        com.oplus.systemui.plugins.seedling.capsule.ui.model.f fVar2 = this.h;
        if (fVar2 == null) {
            fVar2 = uVar.g;
        }
        return z != (fVar2.c == contentState2);
    }

    public final com.oplus.systemui.plugins.seedling.capsule.ui.model.f z() {
        com.oplus.systemui.plugins.seedling.capsule.ui.model.f fVar = this.h;
        return fVar == null ? this.g.g : fVar;
    }
}
