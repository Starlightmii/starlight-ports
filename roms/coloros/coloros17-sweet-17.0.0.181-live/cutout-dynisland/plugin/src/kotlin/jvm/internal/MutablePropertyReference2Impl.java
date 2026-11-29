package kotlin.jvm.internal;

import com.oplus.systemui.plugins.r8.InterfaceC0679xd;
import com.oplus.systemui.plugins.r8.InterfaceC0735zd;

/* JADX INFO: loaded from: classes2.dex */
public class MutablePropertyReference2Impl extends MutablePropertyReference2 {
    public MutablePropertyReference2Impl(InterfaceC0735zd interfaceC0735zd, String str, String str2) {
        super(((ClassBasedDeclarationContainer) interfaceC0735zd).getJClass(), str, str2, !(interfaceC0735zd instanceof InterfaceC0679xd) ? 1 : 0);
    }

    @Override // kotlin.jvm.internal.MutablePropertyReference2
    public Object get(Object obj, Object obj2) {
        getGetter();
        throw null;
    }

    @Override // kotlin.jvm.internal.MutablePropertyReference2
    public void set(Object obj, Object obj2, Object obj3) {
        getSetter();
        throw null;
    }

    public MutablePropertyReference2Impl(Class cls, String str, String str2, int i) {
        super(cls, str, str2, i);
    }
}
