package com.oplus.systemui.plugins.shared.template.component.light;

import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class MultiLightDrawable$setSpreadLightParam$1 extends FunctionReferenceImpl implements Function3<Float, Float, Float, Unit> {
    @Override // kotlin.jvm.functions.Function3
    public final Unit invoke(Float f, Float f2, Float f3) {
        float fFloatValue = f.floatValue();
        float fFloatValue2 = f2.floatValue();
        float fFloatValue3 = f3.floatValue();
        g gVar = (g) this.receiver;
        float[] fArr = gVar.t;
        fArr[5] = fFloatValue;
        fArr[6] = fFloatValue2;
        fArr[7] = fFloatValue3;
        gVar.u = true;
        return Unit.a;
    }
}
