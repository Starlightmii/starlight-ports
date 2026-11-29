package com.oplus.systemui.plugins.shared.template.section.media;

import com.oplus.systemui.plugins.r8.C0294jj;
import com.oplus.systemui.plugins.r8.InterfaceC0172f8;
import kotlin.KotlinNothingValueException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import pantanal.annotaions.EntranceTypeKt;

/* JADX INFO: loaded from: classes.dex */
@DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerImmersiveAdapter$bind$2", f = "MediaPlayerImmersiveAdapter.kt", i = {}, l = {EntranceTypeKt.ENTRANCE_HOST_ID_POI}, m = "invokeSuspend", n = {}, s = {})
final class MediaPlayerImmersiveAdapter$bind$2 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ T0 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaPlayerImmersiveAdapter$bind$2(T0 t0, Continuation continuation) {
        super(2, continuation);
        this.this$0 = t0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MediaPlayerImmersiveAdapter$bind$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
        return ((MediaPlayerImmersiveAdapter$bind$2) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            kotlin.b.b(obj);
            T0 t0 = this.this$0;
            C0294jj c0294jj = t0.c.Z;
            P0 p0 = new P0(t0, 1);
            this.label = 1;
            if (((kotlinx.coroutines.flow.p) c0294jj.b).l(p0, this) == coroutine_suspended) {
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
