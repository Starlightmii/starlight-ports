package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001JV\u0010\u000b\u001a\u00020\n\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\"\u0010\u0007\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00042\u0006\u0010\b\u001a\u00028\u00002\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005H\u0087\u0002¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u000e\u001a\u00020\r8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000fj\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u0016"}, d2 = {"Lkotlinx/coroutines/CoroutineStart;", "", "R", "T", "Lkotlin/Function2;", "Lkotlin/coroutines/c;", "", "block", "receiver", "completion", "Lkotlin/n;", "invoke", "(Lsf/c;Ljava/lang/Object;Lkotlin/coroutines/c;)V", "", "isLazy", "()Z", "isLazy$annotations", "()V", "DEFAULT", "LAZY", "ATOMIC", "UNDISPATCHED", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CoroutineStart {
    public static final CoroutineStart ATOMIC;
    public static final CoroutineStart DEFAULT;
    public static final CoroutineStart LAZY;
    public static final CoroutineStart UNDISPATCHED;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ CoroutineStart[] f10984a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ kotlin.enums.a f10985b;

    static {
        CoroutineStart coroutineStart = new CoroutineStart("DEFAULT", 0);
        DEFAULT = coroutineStart;
        CoroutineStart coroutineStart2 = new CoroutineStart("LAZY", 1);
        LAZY = coroutineStart2;
        CoroutineStart coroutineStart3 = new CoroutineStart("ATOMIC", 2);
        ATOMIC = coroutineStart3;
        CoroutineStart coroutineStart4 = new CoroutineStart("UNDISPATCHED", 3);
        UNDISPATCHED = coroutineStart4;
        CoroutineStart[] coroutineStartArr = {coroutineStart, coroutineStart2, coroutineStart3, coroutineStart4};
        f10984a = coroutineStartArr;
        f10985b = kotlin.enums.b.a(coroutineStartArr);
    }

    public static kotlin.enums.a getEntries() {
        return f10985b;
    }

    public static /* synthetic */ void isLazy$annotations() {
    }

    public static CoroutineStart valueOf(String str) {
        return (CoroutineStart) Enum.valueOf(CoroutineStart.class, str);
    }

    public static CoroutineStart[] values() {
        return (CoroutineStart[]) f10984a.clone();
    }

    public final <R, T> void invoke(sf.c block, R receiver, kotlin.coroutines.c<? super T> completion) {
        Object objInvoke;
        int i9 = z.$EnumSwitchMapping$0[ordinal()];
        if (i9 == 1) {
            v6.a.d0(block, receiver, completion);
            return;
        }
        if (i9 == 2) {
            kotlin.jvm.internal.j.g(block, "<this>");
            kotlin.jvm.internal.j.g(completion, "completion");
            v6.a.A(v6.a.n(block, receiver, completion)).resumeWith(Result.m48constructorimpl(kotlin.n.f10928a));
            return;
        }
        if (i9 != 3) {
            if (i9 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            return;
        }
        kotlin.jvm.internal.j.g(completion, "completion");
        try {
            kotlin.coroutines.i context = completion.getContext();
            Object objN = kotlinx.coroutines.internal.a.n(context, null);
            try {
                if (block instanceof BaseContinuationImpl) {
                    kotlin.jvm.internal.n.a(2, block);
                    objInvoke = block.invoke(receiver, completion);
                } else {
                    objInvoke = v6.a.g0(block, receiver, completion);
                }
                kotlinx.coroutines.internal.a.i(context, objN);
                if (objInvoke != CoroutineSingletons.COROUTINE_SUSPENDED) {
                    completion.resumeWith(Result.m48constructorimpl(objInvoke));
                }
            } catch (Throwable th) {
                kotlinx.coroutines.internal.a.i(context, objN);
                throw th;
            }
        } catch (Throwable th2) {
            completion.resumeWith(Result.m48constructorimpl(kotlin.d.a(th2)));
        }
    }

    public final boolean isLazy() {
        return this == LAZY;
    }
}
