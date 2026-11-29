package com.oplus.systemui.plugins.shared.template.section.viewmodel;

import com.oplus.systemui.plugins.r8.Ra;
import com.oplus.systemui.plugins.shared.template.component.model.InterfaceC0856l;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;

/* JADX INFO: loaded from: classes.dex */
public final class g implements Ra {
    public final /* synthetic */ Ra b;

    public g(Ra ra) {
        this.b = ra;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.oplus.systemui.plugins.r8.Ra
    public final Object a(Object obj, Continuation continuation) {
        SectionViewModelImpl$special$$inlined$map$2$2$1 sectionViewModelImpl$special$$inlined$map$2$2$1;
        if (continuation instanceof SectionViewModelImpl$special$$inlined$map$2$2$1) {
            sectionViewModelImpl$special$$inlined$map$2$2$1 = (SectionViewModelImpl$special$$inlined$map$2$2$1) continuation;
            int i = sectionViewModelImpl$special$$inlined$map$2$2$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                sectionViewModelImpl$special$$inlined$map$2$2$1.label = i - Integer.MIN_VALUE;
            } else {
                sectionViewModelImpl$special$$inlined$map$2$2$1 = new SectionViewModelImpl$special$$inlined$map$2$2$1(this, continuation);
            }
        } else {
            sectionViewModelImpl$special$$inlined$map$2$2$1 = new SectionViewModelImpl$special$$inlined$map$2$2$1(this, continuation);
        }
        Object obj2 = sectionViewModelImpl$special$$inlined$map$2$2$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = sectionViewModelImpl$special$$inlined$map$2$2$1.label;
        if (i2 == 0) {
            kotlin.b.b(obj2);
            com.oplus.systemui.plugins.shared.data.model.f fVar = (com.oplus.systemui.plugins.shared.data.model.f) obj;
            com.oplus.systemui.plugins.shared.data.model.e eVar = fVar instanceof com.oplus.systemui.plugins.shared.data.model.e ? (com.oplus.systemui.plugins.shared.data.model.e) fVar : null;
            InterfaceC0856l interfaceC0856l = eVar != null ? eVar.d : null;
            sectionViewModelImpl$special$$inlined$map$2$2$1.label = 1;
            if (this.b.a(interfaceC0856l, sectionViewModelImpl$special$$inlined$map$2$2$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.b.b(obj2);
        }
        return Unit.a;
    }
}
