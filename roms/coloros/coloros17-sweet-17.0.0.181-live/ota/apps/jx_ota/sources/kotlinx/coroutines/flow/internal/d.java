package kotlinx.coroutines.flow.internal;

import com.allawn.cryptography.util.cbor.CborTagType;
import java.util.ArrayList;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.y;

/* JADX INFO: loaded from: classes2.dex */
public abstract class d implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlin.coroutines.i f11093a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f11094b;
    public final BufferOverflow c;

    public d(kotlin.coroutines.i iVar, int i9, BufferOverflow bufferOverflow) {
        this.f11093a = iVar;
        this.f11094b = i9;
        this.c = bufferOverflow;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0015  */
    @Override // kotlinx.coroutines.flow.internal.o
    public final kotlinx.coroutines.flow.f a(kotlin.coroutines.i iVar, int i9, BufferOverflow bufferOverflow) {
        kotlin.coroutines.i iVar2 = this.f11093a;
        kotlin.coroutines.i iVarPlus = iVar.plus(iVar2);
        BufferOverflow bufferOverflow2 = BufferOverflow.SUSPEND;
        BufferOverflow bufferOverflow3 = this.c;
        int i10 = this.f11094b;
        if (bufferOverflow == bufferOverflow2) {
            if (i10 != -3) {
                if (i9 == -3) {
                    i9 = i10;
                } else if (i10 != -2) {
                    if (i9 == -2) {
                        i9 = i10;
                    } else {
                        i9 += i10;
                        if (i9 < 0) {
                            i9 = CborTagType.MAX_VALUE;
                        }
                    }
                }
            }
            bufferOverflow = bufferOverflow3;
        }
        return (kotlin.jvm.internal.j.b(iVarPlus, iVar2) && i9 == i10 && bufferOverflow == bufferOverflow3) ? this : e(iVarPlus, i9, bufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.f
    public Object collect(kotlinx.coroutines.flow.g gVar, kotlin.coroutines.c cVar) throws Throwable {
        Object objD = a0.d(new ChannelFlow$collect$2(gVar, this, null), cVar);
        return objD == CoroutineSingletons.COROUTINE_SUSPENDED ? objD : kotlin.n.f10928a;
    }

    public abstract Object d(kotlinx.coroutines.channels.s sVar, kotlin.coroutines.c cVar);

    public abstract d e(kotlin.coroutines.i iVar, int i9, BufferOverflow bufferOverflow);

    public final kotlinx.coroutines.channels.r f(y yVar) {
        int i9 = this.f11094b;
        if (i9 == -3) {
            i9 = -2;
        }
        CoroutineStart coroutineStart = CoroutineStart.ATOMIC;
        ChannelFlow$collectToFun$1 channelFlow$collectToFun$1 = new ChannelFlow$collectToFun$1(this, null);
        kotlinx.coroutines.channels.r rVar = new kotlinx.coroutines.channels.r(a0.q(yVar, this.f11093a), kotlinx.coroutines.channels.n.a(i9, this.c, 4));
        coroutineStart.invoke(channelFlow$collectToFun$1, rVar, rVar);
        return rVar;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList(4);
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.INSTANCE;
        kotlin.coroutines.i iVar = this.f11093a;
        if (iVar != emptyCoroutineContext) {
            arrayList.add("context=" + iVar);
        }
        int i9 = this.f11094b;
        if (i9 != -3) {
            arrayList.add("capacity=" + i9);
        }
        BufferOverflow bufferOverflow = BufferOverflow.SUSPEND;
        BufferOverflow bufferOverflow2 = this.c;
        if (bufferOverflow2 != bufferOverflow) {
            arrayList.add("onBufferOverflow=" + bufferOverflow2);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getClass().getSimpleName());
        sb2.append('[');
        return androidx.view.e.o(sb2, kotlin.collections.n.D0(arrayList, ", ", null, null, null, 62), ']');
    }
}
