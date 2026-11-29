package kotlin.jvm.internal;

import com.oplus.systemui.plugins.r8.InterfaceC0679xd;
import com.oplus.systemui.plugins.r8.InterfaceC0735zd;

/* JADX INFO: loaded from: classes2.dex */
public class PropertyReference2Impl extends PropertyReference2 {
    public PropertyReference2Impl(InterfaceC0735zd interfaceC0735zd, String str, String str2) {
        super(((ClassBasedDeclarationContainer) interfaceC0735zd).getJClass(), str, str2, !(interfaceC0735zd instanceof InterfaceC0679xd) ? 1 : 0);
    }

    @Override // kotlin.jvm.internal.PropertyReference2
    public Object get(Object obj, Object obj2) {
        getGetter();
        throw null;
    }

    public PropertyReference2Impl(Class cls, String str, String str2, int i) {
        super(cls, str, str2, i);
    }
}
