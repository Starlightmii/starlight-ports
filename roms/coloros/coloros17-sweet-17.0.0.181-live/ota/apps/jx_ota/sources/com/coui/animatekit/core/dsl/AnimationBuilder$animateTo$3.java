package com.coui.animatekit.core.dsl;

import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\t\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u0000\"\u0014\b\u0001\u0010\u0002*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0001\"\b\b\u0002\u0010\u0004*\u00020\u0003\"\u0014\b\u0003\u0010\u0005*\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0001H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"M", "Lcom/coui/animatekit/core/dsl/c;", "N", "", "T", "K", "Lcom/coui/animatekit/core/dsl/h;", "invoke", "()Lcom/coui/animatekit/core/dsl/h;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class AnimationBuilder$animateTo$3 extends Lambda implements sf.a {
    final /* synthetic */ sf.b $block;
    final /* synthetic */ c $builder;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnimationBuilder$animateTo$3(c cVar, c cVar2, sf.b bVar) {
        super(0);
        this.$builder = cVar;
        this.this$0 = cVar2;
        this.$block = bVar;
    }

    @Override // sf.a
    /* JADX INFO: renamed from: invoke */
    public final h mo43invoke() {
        c cVar = this.$builder;
        this.this$0.getClass();
        cVar.getClass();
        this.$block.invoke(cVar);
        return new f(this.$builder);
    }
}
