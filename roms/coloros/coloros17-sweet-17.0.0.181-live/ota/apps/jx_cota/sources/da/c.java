package da;

import java.io.Serializable;
import ka.i;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f5508a;

    public c(Enum[] enumArr) {
        Class<?> componentType = enumArr.getClass().getComponentType();
        i.b(componentType);
        this.f5508a = componentType;
    }

    private final Object readResolve() {
        Object[] enumConstants = this.f5508a.getEnumConstants();
        i.d(enumConstants, "getEnumConstants(...)");
        return new b((Enum[]) enumConstants);
    }
}
