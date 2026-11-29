package com.coui.animatekit.core.dsl;

import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\u0014\b\u0001\u0010\u0003*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "T", "Lcom/coui/animatekit/core/dsl/c;", "K", "Lcom/coui/animatekit/core/dsl/h;", "invoke", "()Lcom/coui/animatekit/core/dsl/h;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class AnimationBuilder$animateTo$2 extends Lambda implements sf.a {
    final /* synthetic */ sf.b $block;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnimationBuilder$animateTo$2(c cVar, sf.b bVar) {
        super(0);
        this.this$0 = cVar;
        this.$block = bVar;
    }

    @Override // sf.a
    /* JADX INFO: renamed from: invoke */
    public final h mo43invoke() {
        c cVarB = this.this$0.b();
        this.this$0.getClass();
        cVarB.getClass();
        this.$block.invoke(cVarB);
        return new f(cVarB);
    }
}
