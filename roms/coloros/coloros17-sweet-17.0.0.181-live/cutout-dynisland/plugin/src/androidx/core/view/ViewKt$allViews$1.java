package androidx.core.view;

import android.view.View;
import com.oplus.systemui.plugins.r8.AbstractC0519rl;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
@DebugMetadata(c = "androidx.core.view.ViewKt$allViews$1", f = "View.kt", i = {0}, l = {409, 411}, m = "invokeSuspend", n = {"$this$sequence"}, s = {"L$0"})
final class ViewKt$allViews$1 extends RestrictedSuspendLambda implements Function2<AbstractC0519rl, Continuation<? super Unit>, Object> {
    final /* synthetic */ View $this_allViews;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewKt$allViews$1(View view, Continuation continuation) {
        super(2, continuation);
        this.$this_allViews = view;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ViewKt$allViews$1 viewKt$allViews$1 = new ViewKt$allViews$1(this.$this_allViews, continuation);
        viewKt$allViews$1.L$0 = obj;
        return viewKt$allViews$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(AbstractC0519rl abstractC0519rl, Continuation<? super Unit> continuation) {
        return ((ViewKt$allViews$1) create(abstractC0519rl, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0087, code lost:
    
        if (r5 == r0) goto L30;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r2 = 1
            r3 = 2
            if (r1 == 0) goto L23
            if (r1 == r2) goto L1b
            if (r1 != r3) goto L13
            kotlin.b.b(r6)
            goto L8a
        L13:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L1b:
            java.lang.Object r1 = r5.L$0
            com.oplus.systemui.plugins.r8.rl r1 = (com.oplus.systemui.plugins.r8.AbstractC0519rl) r1
            kotlin.b.b(r6)
            goto L38
        L23:
            kotlin.b.b(r6)
            java.lang.Object r6 = r5.L$0
            r1 = r6
            com.oplus.systemui.plugins.r8.rl r1 = (com.oplus.systemui.plugins.r8.AbstractC0519rl) r1
            android.view.View r6 = r5.$this_allViews
            r5.L$0 = r1
            r5.label = r2
            java.lang.Object r6 = r1.a(r6, r5)
            if (r6 != r0) goto L38
            goto L89
        L38:
            android.view.View r6 = r5.$this_allViews
            boolean r2 = r6 instanceof android.view.ViewGroup
            if (r2 == 0) goto L8a
            android.view.ViewGroup r6 = (android.view.ViewGroup) r6
            r2 = 0
            r5.L$0 = r2
            r5.label = r3
            r1.getClass()
            androidx.core.view.a r2 = new androidx.core.view.a
            com.oplus.systemui.plugins.r8.cq r4 = new com.oplus.systemui.plugins.r8.cq
            r4.<init>(r6)
            androidx.core.view.ViewGroupKt$descendants$1$1 r6 = androidx.core.view.ViewGroupKt$descendants$1$1.b
            r2.<init>(r4, r6)
            com.oplus.systemui.plugins.r8.ql r1 = (com.oplus.systemui.plugins.r8.C0492ql) r1
            java.util.Iterator r6 = r2.d
            boolean r6 = r6.hasNext()
            if (r6 != 0) goto L61
            kotlin.Unit r5 = kotlin.Unit.a
            goto L7e
        L61:
            r1.d = r2
            r1.b = r3
            r1.e = r5
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r6 != r1) goto L74
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r5)
        L74:
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r6 != r5) goto L7c
            r5 = r6
            goto L7e
        L7c:
            kotlin.Unit r5 = kotlin.Unit.a
        L7e:
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r5 != r6) goto L85
            goto L87
        L85:
            kotlin.Unit r5 = kotlin.Unit.a
        L87:
            if (r5 != r0) goto L8a
        L89:
            return r0
        L8a:
            kotlin.Unit r5 = kotlin.Unit.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.ViewKt$allViews$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
