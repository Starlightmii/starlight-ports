package androidx.core.view;

import android.view.ViewGroup;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlin/sequences/l;", "Landroid/view/View;", "Lkotlin/n;", "<anonymous>", "(Lkotlin/sequences/l;)V"}, k = 3, mv = {1, 7, 1})
@nf.c(c = "androidx.core.view.ViewGroupKt$descendants$1", f = "ViewGroup.kt", l = {119, 121}, m = "invokeSuspend")
final class ViewGroupKt$descendants$1 extends RestrictedSuspendLambda implements sf.c {
    final /* synthetic */ ViewGroup $this_descendants;
    int I$0;
    int I$1;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewGroupKt$descendants$1(ViewGroup viewGroup, kotlin.coroutines.c<? super ViewGroupKt$descendants$1> cVar) {
        super(2, cVar);
        this.$this_descendants = viewGroup;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<kotlin.n> create(Object obj, kotlin.coroutines.c<?> cVar) {
        ViewGroupKt$descendants$1 viewGroupKt$descendants$1 = new ViewGroupKt$descendants$1(this.$this_descendants, cVar);
        viewGroupKt$descendants$1.L$0 = obj;
        return viewGroupKt$descendants$1;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x004c  */
    /* JADX WARN: Code duplicated, block: B:14:0x0067 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:15:0x0068  */
    /* JADX WARN: Code duplicated, block: B:18:0x0071  */
    /* JADX WARN: Code duplicated, block: B:21:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:23:0x00a4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:26:0x00ac  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x00a5 -> B:25:0x00a7). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00ac -> B:27:0x00ae). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r11.label
            kotlin.n r2 = kotlin.n.f10928a
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L3c
            if (r1 == r4) goto L27
            if (r1 != r3) goto L1f
            int r1 = r11.I$1
            int r5 = r11.I$0
            java.lang.Object r6 = r11.L$1
            android.view.ViewGroup r6 = (android.view.ViewGroup) r6
            java.lang.Object r7 = r11.L$0
            kotlin.sequences.l r7 = (kotlin.sequences.l) r7
            kotlin.d.b(r12)
            goto La7
        L1f:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L27:
            int r1 = r11.I$1
            int r5 = r11.I$0
            java.lang.Object r6 = r11.L$2
            android.view.View r6 = (android.view.View) r6
            java.lang.Object r7 = r11.L$1
            android.view.ViewGroup r7 = (android.view.ViewGroup) r7
            java.lang.Object r8 = r11.L$0
            kotlin.sequences.l r8 = (kotlin.sequences.l) r8
            kotlin.d.b(r12)
            r12 = r8
            goto L6d
        L3c:
            kotlin.d.b(r12)
            java.lang.Object r12 = r11.L$0
            kotlin.sequences.l r12 = (kotlin.sequences.l) r12
            android.view.ViewGroup r1 = r11.$this_descendants
            int r5 = r1.getChildCount()
            r6 = 0
        L4a:
            if (r6 >= r5) goto Lb3
            android.view.View r7 = r1.getChildAt(r6)
            java.lang.String r8 = "getChildAt(index)"
            kotlin.jvm.internal.j.f(r7, r8)
            r11.L$0 = r12
            r11.L$1 = r1
            r11.L$2 = r7
            r11.I$0 = r6
            r11.I$1 = r5
            r11.label = r4
            kotlin.coroutines.intrinsics.CoroutineSingletons r8 = r12.c(r7, r11)
            if (r8 != r0) goto L68
            return r0
        L68:
            r10 = r7
            r7 = r1
            r1 = r5
            r5 = r6
            r6 = r10
        L6d:
            boolean r8 = r6 instanceof android.view.ViewGroup
            if (r8 == 0) goto Lac
            android.view.ViewGroup r6 = (android.view.ViewGroup) r6
            java.lang.String r8 = "<this>"
            kotlin.jvm.internal.j.g(r6, r8)
            androidx.core.view.ViewGroupKt$descendants$1 r8 = new androidx.core.view.ViewGroupKt$descendants$1
            r9 = 0
            r8.<init>(r6, r9)
            r11.L$0 = r12
            r11.L$1 = r7
            r11.L$2 = r9
            r11.I$0 = r5
            r11.I$1 = r1
            r11.label = r3
            r12.getClass()
            kotlin.sequences.k r6 = new kotlin.sequences.k
            r6.<init>()
            kotlin.coroutines.c r8 = v6.a.n(r8, r6, r6)
            r6.d = r8
            java.lang.Object r6 = r12.d(r6, r11)
            kotlin.coroutines.intrinsics.CoroutineSingletons r8 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            if (r6 != r8) goto La1
            goto La2
        La1:
            r6 = r2
        La2:
            if (r6 != r0) goto La5
            return r0
        La5:
            r6 = r7
            r7 = r12
        La7:
            r12 = r7
            r10 = r6
            r6 = r1
            r1 = r10
            goto Lae
        Lac:
            r6 = r1
            r1 = r7
        Lae:
            int r5 = r5 + r4
            r10 = r6
            r6 = r5
            r5 = r10
            goto L4a
        Lb3:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.ViewGroupKt$descendants$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // sf.c
    public final Object invoke(kotlin.sequences.l lVar, kotlin.coroutines.c<? super kotlin.n> cVar) {
        return ((ViewGroupKt$descendants$1) create(lVar, cVar)).invokeSuspend(kotlin.n.f10928a);
    }
}
