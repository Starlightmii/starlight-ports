package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.TimeoutCancellationException;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0001\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
@nf.c(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$timeoutInternal$1$1$2", f = "Delay.kt", l = {}, m = "invokeSuspend")
public final class FlowKt__DelayKt$timeoutInternal$1$1$2 extends SuspendLambda implements sf.b {
    final /* synthetic */ long $timeout;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowKt__DelayKt$timeoutInternal$1$1$2(long j2, kotlin.coroutines.c<? super FlowKt__DelayKt$timeoutInternal$1$1$2> cVar) {
        super(1, cVar);
        this.$timeout = j2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<kotlin.n> create(kotlin.coroutines.c<?> cVar) {
        return new FlowKt__DelayKt$timeoutInternal$1$1$2(this.$timeout, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String string;
        int i9;
        int i10;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.d.b(obj);
        StringBuilder sb2 = new StringBuilder("Timed out waiting for ");
        long j2 = this.$timeout;
        if (j2 == 0) {
            int i11 = kotlin.time.b.c;
            string = "0s";
        } else if (j2 == kotlin.time.b.f10979a) {
            string = "Infinity";
        } else if (j2 != kotlin.time.b.f10980b) {
            boolean z10 = j2 < 0;
            StringBuilder sb3 = new StringBuilder();
            if (z10) {
                sb3.append('-');
            }
            if (j2 < 0) {
                j2 = ((-(j2 >> 1)) << 1) + ((long) (((int) j2) & 1));
                int i12 = kotlin.time.c.f10981a;
            }
            long jD = kotlin.time.b.d(j2, DurationUnit.DAYS);
            int iD = kotlin.time.b.c(j2) ? 0 : (int) (kotlin.time.b.d(j2, DurationUnit.HOURS) % ((long) 24));
            int iD2 = kotlin.time.b.c(j2) ? 0 : (int) (kotlin.time.b.d(j2, DurationUnit.MINUTES) % ((long) 60));
            int iD3 = kotlin.time.b.c(j2) ? 0 : (int) (kotlin.time.b.d(j2, DurationUnit.SECONDS) % ((long) 60));
            if (kotlin.time.b.c(j2)) {
                i9 = 0;
            } else {
                i9 = (int) ((((int) j2) & 1) == 1 ? ((j2 >> 1) % ((long) 1000)) * ((long) 1000000) : (j2 >> 1) % ((long) 1000000000));
            }
            boolean z11 = jD != 0;
            boolean z12 = iD != 0;
            boolean z13 = iD2 != 0;
            boolean z14 = (iD3 == 0 && i9 == 0) ? false : true;
            if (z11) {
                sb3.append(jD);
                sb3.append('d');
                i10 = 1;
            } else {
                i10 = 0;
            }
            if (z12 || (z11 && (z13 || z14))) {
                int i13 = i10 + 1;
                if (i10 > 0) {
                    sb3.append(' ');
                }
                sb3.append(iD);
                sb3.append('h');
                i10 = i13;
            }
            if (z13 || (z14 && (z12 || z11))) {
                int i14 = i10 + 1;
                if (i10 > 0) {
                    sb3.append(' ');
                }
                sb3.append(iD2);
                sb3.append('m');
                i10 = i14;
            }
            if (z14) {
                int i15 = i10 + 1;
                if (i10 > 0) {
                    sb3.append(' ');
                }
                if (iD3 != 0 || z11 || z12 || z13) {
                    kotlin.time.b.b(sb3, iD3, i9, 9, "s");
                } else if (i9 >= 1000000) {
                    kotlin.time.b.b(sb3, i9 / 1000000, i9 % 1000000, 6, "ms");
                } else if (i9 >= 1000) {
                    kotlin.time.b.b(sb3, i9 / 1000, i9 % 1000, 3, "us");
                } else {
                    sb3.append(i9);
                    sb3.append("ns");
                }
                i10 = i15;
            }
            if (z10 && i10 > 1) {
                sb3.insert(1, '(').append(')');
            }
            string = sb3.toString();
            kotlin.jvm.internal.j.f(string, "toString(...)");
        } else {
            string = "-Infinity";
        }
        sb2.append((Object) string);
        throw new TimeoutCancellationException(sb2.toString());
    }

    @Override // sf.b
    public final Object invoke(kotlin.coroutines.c<?> cVar) {
        return ((FlowKt__DelayKt$timeoutInternal$1$1$2) create(cVar)).invokeSuspend(kotlin.n.f10928a);
    }
}
