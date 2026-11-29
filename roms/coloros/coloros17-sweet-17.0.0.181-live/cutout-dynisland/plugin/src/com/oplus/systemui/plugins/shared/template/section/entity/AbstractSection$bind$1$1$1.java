package com.oplus.systemui.plugins.shared.template.section.entity;

import com.oplus.systemui.plugins.r8.InterfaceC0172f8;
import com.oplus.systemui.plugins.r8.Lm;
import com.oplus.systemui.plugins.shared.template.component.module.AbstractC0863a;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
@DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.entity.AbstractSection$bind$1$1$1", f = "AbstractSection.kt", i = {}, l = {79}, m = "invokeSuspend", n = {}, s = {})
final class AbstractSection$bind$1$1$1 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
    final /* synthetic */ Map.Entry<String, AbstractC0863a> $module;
    int label;
    final /* synthetic */ d this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractSection$bind$1$1$1(d dVar, Map.Entry entry, Continuation continuation) {
        super(2, continuation);
        this.this$0 = dVar;
        this.$module = entry;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AbstractSection$bind$1$1$1(this.this$0, this.$module, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
        return ((AbstractSection$bind$1$1$1) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            kotlin.b.b(obj);
            Lm lmO = this.this$0.c().o(this.$module.getValue().j(), this.$module.getValue().k());
            a aVar = new a(0, this.$module, this.this$0);
            this.label = 1;
            if (lmO.l(aVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.b.b(obj);
        }
        throw new KotlinNothingValueException();
    }
}
