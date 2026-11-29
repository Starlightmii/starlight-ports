package kotlin.jvm.functions;

import com.oplus.systemui.plugins.r8.InterfaceC0677xb;
import kotlin.jvm.internal.FunctionBase;

/* JADX INFO: loaded from: classes2.dex */
public interface FunctionN<R> extends InterfaceC0677xb, FunctionBase<R> {
    @Override // kotlin.jvm.internal.FunctionBase
    int getArity();

    R invoke(Object... objArr);
}
