package kotlinx.coroutines.flow;

import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: loaded from: classes2.dex */
public final class l2 implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ref$BooleanRef f11119a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f11120b;

    public l2(Ref$BooleanRef ref$BooleanRef, g gVar) {
        this.f11119a = ref$BooleanRef;
        this.f11120b = gVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(int i9, kotlin.coroutines.c cVar) {
        StartedLazily$command$1$1$emit$1 startedLazily$command$1$1$emit$1;
        if (cVar instanceof StartedLazily$command$1$1$emit$1) {
            startedLazily$command$1$1$emit$1 = (StartedLazily$command$1$1$emit$1) cVar;
            int i10 = startedLazily$command$1$1$emit$1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                startedLazily$command$1$1$emit$1.label = i10 - Integer.MIN_VALUE;
            } else {
                startedLazily$command$1$1$emit$1 = new StartedLazily$command$1$1$emit$1(this, cVar);
            }
        } else {
            startedLazily$command$1$1$emit$1 = new StartedLazily$command$1$1$emit$1(this, cVar);
        }
        Object obj = startedLazily$command$1$1$emit$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = startedLazily$command$1$1$emit$1.label;
        kotlin.n nVar = kotlin.n.f10928a;
        if (i11 == 0) {
            kotlin.d.b(obj);
            if (i9 > 0) {
                Ref$BooleanRef ref$BooleanRef = this.f11119a;
                if (!ref$BooleanRef.element) {
                    ref$BooleanRef.element = true;
                    SharingCommand sharingCommand = SharingCommand.START;
                    startedLazily$command$1$1$emit$1.label = 1;
                    if (this.f11120b.emit(sharingCommand, startedLazily$command$1$1$emit$1) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.d.b(obj);
        }
        return nVar;
    }

    @Override // kotlinx.coroutines.flow.g
    public final /* bridge */ /* synthetic */ Object emit(Object obj, kotlin.coroutines.c cVar) {
        return a(((Number) obj).intValue(), cVar);
    }
}
