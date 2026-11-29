package com.coui.animatekit.view.dsl;

import com.coui.animatekit.core.dsl.c;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.j;
import kotlin.n;
import sf.b;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroid/view/View;", "T", "Lcom/coui/animatekit/view/dsl/a;", "Lkotlin/n;", "invoke", "(Lcom/coui/animatekit/view/dsl/a;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class ViewDSLBuilder$scale$2 extends Lambda implements b {
    final /* synthetic */ a1.b $animCurve;
    final /* synthetic */ float $endX;
    final /* synthetic */ float $endY;
    final /* synthetic */ float $startX;
    final /* synthetic */ float $startY;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewDSLBuilder$scale$2(float f3, float f10, a1.b bVar, float f11, float f12) {
        super(1);
        this.$endX = f3;
        this.$startX = f10;
        this.$animCurve = bVar;
        this.$endY = f11;
        this.$startY = f12;
    }

    public final void invoke(a animateTo) {
        j.g(animateTo, "$this$animateTo");
        c.c(animateTo, c1.b.f2700b, this.$endX, Float.valueOf(this.$startX), this.$animCurve, 16);
        c.c(animateTo, c1.b.c, this.$endY, Float.valueOf(this.$startY), this.$animCurve, 16);
    }

    @Override // sf.b
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((a) obj);
        return n.f10928a;
    }
}
