package kotlin;

import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.r8.P3;
import java.io.Serializable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
final class SynchronizedLazyImpl<T> implements InterfaceC0206ge, Serializable {
    private volatile Object _value;
    private Function0<? extends T> initializer;
    private final Object lock;

    public SynchronizedLazyImpl(Function0 initializer) {
        Intrinsics.checkNotNullParameter(initializer, "initializer");
        this.initializer = initializer;
        this._value = P3.q;
        this.lock = this;
    }

    private final Object writeReplace() {
        return new InitializedLazyImpl(getValue());
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0206ge
    public final Object getValue() {
        Object objInvoke;
        Object obj = this._value;
        P3 p3 = P3.q;
        if (obj != p3) {
            return obj;
        }
        synchronized (this.lock) {
            objInvoke = this._value;
            if (objInvoke == p3) {
                Function0<? extends T> function0 = this.initializer;
                Intrinsics.checkNotNull(function0);
                objInvoke = function0.invoke();
                this._value = objInvoke;
                this.initializer = null;
            }
        }
        return objInvoke;
    }

    public final String toString() {
        return this._value != P3.q ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
