package kotlin;

import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.r8.P3;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
final class SafePublicationLazyImpl<T> implements InterfaceC0206ge, Serializable {
    public static final AtomicReferenceFieldUpdater b = AtomicReferenceFieldUpdater.newUpdater(SafePublicationLazyImpl.class, Object.class, "_value");
    private volatile Object _value;

    /* JADX INFO: renamed from: final, reason: not valid java name */
    private final Object f0final;
    private volatile Function0<? extends T> initializer;

    public SafePublicationLazyImpl(Function0 initializer) {
        Intrinsics.checkNotNullParameter(initializer, "initializer");
        this.initializer = initializer;
        P3 p3 = P3.q;
        this._value = p3;
        this.f0final = p3;
    }

    private final Object writeReplace() {
        return new InitializedLazyImpl(getValue());
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0206ge
    public final Object getValue() {
        Object obj = this._value;
        P3 p3 = P3.q;
        if (obj != p3) {
            return obj;
        }
        Function0<? extends T> function0 = this.initializer;
        if (function0 != null) {
            T tInvoke = function0.invoke();
            if (b.compareAndSet(this, p3, tInvoke)) {
                this.initializer = null;
                return tInvoke;
            }
        }
        return this._value;
    }

    public final String toString() {
        return this._value != P3.q ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
