package com.oplus.systemui.plugins.shared.template.section.viewmodel;

import com.oplus.systemui.plugins.shared.template.component.model.v;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: classes.dex */
@DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.viewmodel.SectionViewModelImpl$getModuleModelFlow$1", f = "SectionViewModelImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class SectionViewModelImpl$getModuleModelFlow$1 extends SuspendLambda implements Function3<com.oplus.systemui.plugins.shared.data.model.f, Map<String, ? extends Object>, Continuation<v>, Object> {
    final /* synthetic */ String $name;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SectionViewModelImpl$getModuleModelFlow$1(String str, Continuation continuation) {
        super(3, continuation);
        this.$name = str;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(com.oplus.systemui.plugins.shared.data.model.f fVar, Map<String, ? extends Object> map, Continuation<v> continuation) {
        SectionViewModelImpl$getModuleModelFlow$1 sectionViewModelImpl$getModuleModelFlow$1 = new SectionViewModelImpl$getModuleModelFlow$1(this.$name, continuation);
        sectionViewModelImpl$getModuleModelFlow$1.L$0 = fVar;
        return sectionViewModelImpl$getModuleModelFlow$1.invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Map mapB;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.b.b(obj);
        com.oplus.systemui.plugins.shared.data.model.f fVar = (com.oplus.systemui.plugins.shared.data.model.f) this.L$0;
        v vVar = (fVar == null || (mapB = fVar.b()) == null) ? null : (v) mapB.get(this.$name);
        if (vVar != null) {
            return vVar;
        }
        return null;
    }
}
