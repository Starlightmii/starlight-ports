package kotlinx.coroutines.flow;

import com.oplus.systemui.plugins.r8.Ra;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes2.dex */
public final class m implements Ra {
    public final /* synthetic */ Ref.BooleanRef b;
    public final /* synthetic */ Ra c;

    public m(Ref.BooleanRef booleanRef, Ra ra) {
        this.b = booleanRef;
        this.c = ra;
    }

    @Override // com.oplus.systemui.plugins.r8.Ra
    public final /* bridge */ /* synthetic */ Object a(Object obj, Continuation continuation) {
        return b(((Number) obj).intValue(), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(int i, Continuation continuation) {
        StartedLazily$command$1$1$emit$1 startedLazily$command$1$1$emit$1;
        if (continuation instanceof StartedLazily$command$1$1$emit$1) {
            startedLazily$command$1$1$emit$1 = (StartedLazily$command$1$1$emit$1) continuation;
            int i2 = startedLazily$command$1$1$emit$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                startedLazily$command$1$1$emit$1.label = i2 - Integer.MIN_VALUE;
            } else {
                startedLazily$command$1$1$emit$1 = new StartedLazily$command$1$1$emit$1(this, continuation);
            }
        } else {
            startedLazily$command$1$1$emit$1 = new StartedLazily$command$1$1$emit$1(this, continuation);
        }
        Object obj = startedLazily$command$1$1$emit$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = startedLazily$command$1$1$emit$1.label;
        if (i3 == 0) {
            kotlin.b.b(obj);
            if (i > 0) {
                Ref.BooleanRef booleanRef = this.b;
                if (!booleanRef.element) {
                    booleanRef.element = true;
                    SharingCommand sharingCommand = SharingCommand.b;
                    startedLazily$command$1$1$emit$1.label = 1;
                    if (this.c.a(sharingCommand, startedLazily$command$1$1$emit$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            return Unit.a;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.b.b(obj);
        return Unit.a;
    }
}
