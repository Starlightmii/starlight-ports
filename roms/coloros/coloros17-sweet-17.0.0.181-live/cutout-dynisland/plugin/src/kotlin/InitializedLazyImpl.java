package kotlin;

import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class InitializedLazyImpl<T> implements InterfaceC0206ge, Serializable {
    private final T value;

    /* JADX WARN: Multi-variable type inference failed */
    public InitializedLazyImpl(Object obj) {
        this.value = obj;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0206ge
    public final Object getValue() {
        return this.value;
    }

    public final String toString() {
        return String.valueOf(this.value);
    }
}
