package com.coui.animatekit.core.dsl;

import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\u0014\b\u0001\u0010\u0003*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "T", "Lcom/coui/animatekit/core/dsl/c;", "K", "Lcom/coui/animatekit/core/dsl/h;", "invoke", "()Lcom/coui/animatekit/core/dsl/h;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class AnimationBuilder$option$1 extends Lambda implements sf.a {
    final /* synthetic */ a1.b $animCurve;
    final /* synthetic */ sf.b $buildAction;
    final /* synthetic */ float $finalValue;
    final /* synthetic */ Float $initialValue;
    final /* synthetic */ z0.h $property;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnimationBuilder$option$1(z0.h hVar, c cVar, float f3, Float f10, a1.b bVar, sf.b bVar2) {
        super(0);
        this.$property = hVar;
        this.this$0 = cVar;
        this.$finalValue = f3;
        this.$initialValue = f10;
        this.$animCurve = bVar;
        this.$buildAction = bVar2;
    }

    @Override // sf.a
    /* JADX INFO: renamed from: invoke */
    public final h mo43invoke() {
        z0.h hVar = this.$property;
        Object target = this.this$0.f3106a;
        j.g(hVar, "<this>");
        j.g(target, "target");
        return new g(new z0.b(hVar, target), this.$finalValue, this.$initialValue, this.$animCurve, this.$buildAction);
    }
}
