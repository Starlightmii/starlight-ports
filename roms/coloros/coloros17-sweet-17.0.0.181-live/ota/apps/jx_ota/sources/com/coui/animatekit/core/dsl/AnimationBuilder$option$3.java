package com.coui.animatekit.core.dsl;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\u0014\b\u0001\u0010\u0003*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "T", "Lcom/coui/animatekit/core/dsl/c;", "K", "Lcom/coui/animatekit/core/dsl/h;", "invoke", "()Lcom/coui/animatekit/core/dsl/h;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class AnimationBuilder$option$3 extends Lambda implements sf.a {
    final /* synthetic */ a1.b $animCurve;
    final /* synthetic */ sf.b $buildAction;
    final /* synthetic */ z0.c $comboProperty;
    final /* synthetic */ float[] $finalValues;
    final /* synthetic */ float[] $startValues;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnimationBuilder$option$3(z0.c cVar, c cVar2, float[] fArr, float[] fArr2, a1.b bVar, sf.b bVar2) {
        super(0);
        this.this$0 = cVar2;
        this.$startValues = fArr;
        this.$finalValues = fArr2;
        this.$animCurve = bVar;
        this.$buildAction = bVar2;
    }

    @Override // sf.a
    /* JADX INFO: renamed from: invoke */
    public final h mo43invoke() {
        float[] fArrCopyOf;
        z0.c cVar = this.$comboProperty;
        Object target = this.this$0.f3106a;
        float[] fArr = this.$startValues;
        j.g(cVar, "<this>");
        j.g(target, "target");
        z0.a aVar = new z0.a(cVar, target);
        if (fArr != null) {
            float[] fArr2 = aVar.f13704b;
            System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
        }
        float[] fArr3 = this.$startValues;
        if (fArr3 != null) {
            fArrCopyOf = Arrays.copyOf(fArr3, fArr3.length);
            j.f(fArrCopyOf, "copyOf(this, size)");
        } else {
            fArrCopyOf = null;
        }
        float[] fArr4 = fArrCopyOf;
        float[] fArr5 = this.$finalValues;
        float[] fArrCopyOf2 = Arrays.copyOf(fArr5, fArr5.length);
        j.f(fArrCopyOf2, "copyOf(this, size)");
        return new e(aVar, fArr4, fArrCopyOf2, this.$animCurve, this.$buildAction);
    }
}
