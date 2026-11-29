package androidx.core.view;

import android.view.View;
import android.view.ViewGroup;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlin/sequences/l;", "Landroid/view/View;", "Lkotlin/n;", "<anonymous>", "(Lkotlin/sequences/l;)V"}, k = 3, mv = {1, 7, 1})
@nf.c(c = "androidx.core.view.ViewKt$allViews$1", f = "View.kt", l = {414, 416}, m = "invokeSuspend")
final class ViewKt$allViews$1 extends RestrictedSuspendLambda implements sf.c {
    final /* synthetic */ View $this_allViews;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewKt$allViews$1(View view, kotlin.coroutines.c<? super ViewKt$allViews$1> cVar) {
        super(2, cVar);
        this.$this_allViews = view;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<kotlin.n> create(Object obj, kotlin.coroutines.c<?> cVar) {
        ViewKt$allViews$1 viewKt$allViews$1 = new ViewKt$allViews$1(this.$this_allViews, cVar);
        viewKt$allViews$1.L$0 = obj;
        return viewKt$allViews$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlin.sequences.l lVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i9 = this.label;
        kotlin.n nVar = kotlin.n.f10928a;
        if (i9 != 0) {
            if (i9 == 1) {
                lVar = (kotlin.sequences.l) this.L$0;
                kotlin.d.b(obj);
            } else {
                if (i9 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.d.b(obj);
            }
            return nVar;
        }
        kotlin.d.b(obj);
        lVar = (kotlin.sequences.l) this.L$0;
        View view = this.$this_allViews;
        this.L$0 = lVar;
        this.label = 1;
        if (lVar.c(view, this) == coroutineSingletons) {
            return coroutineSingletons;
        }
        View view2 = this.$this_allViews;
        if (view2 instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view2;
            kotlin.jvm.internal.j.g(viewGroup, "<this>");
            ViewGroupKt$descendants$1 viewGroupKt$descendants$1 = new ViewGroupKt$descendants$1(viewGroup, null);
            this.L$0 = null;
            this.label = 2;
            lVar.getClass();
            kotlin.sequences.k kVar = new kotlin.sequences.k();
            kVar.d = v6.a.n(viewGroupKt$descendants$1, kVar, kVar);
            Object objD = lVar.d(kVar, this);
            if (objD != coroutineSingletons) {
                objD = nVar;
            }
            if (objD == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return nVar;
    }

    @Override // sf.c
    public final Object invoke(kotlin.sequences.l lVar, kotlin.coroutines.c<? super kotlin.n> cVar) {
        return ((ViewKt$allViews$1) create(lVar, cVar)).invokeSuspend(kotlin.n.f10928a);
    }
}
