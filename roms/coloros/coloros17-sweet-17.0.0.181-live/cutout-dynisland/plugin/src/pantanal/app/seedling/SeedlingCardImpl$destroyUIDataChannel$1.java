package pantanal.app.seedling;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import pantanal.app.bean.PantanalUIData;

/* JADX INFO: loaded from: classes2.dex */
final /* synthetic */ class SeedlingCardImpl$destroyUIDataChannel$1 extends FunctionReferenceImpl implements Function1<PantanalUIData, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(PantanalUIData pantanalUIData) {
        PantanalUIData p0 = pantanalUIData;
        Intrinsics.checkNotNullParameter(p0, "p0");
        b.a(p0, (b) this.receiver);
        return Unit.a;
    }
}
