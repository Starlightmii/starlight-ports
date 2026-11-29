package kotlin.jvm.internal;

import com.oplus.systemui.plugins.r8.Id;
import com.oplus.systemui.plugins.r8.InterfaceC0651wd;
import com.oplus.systemui.plugins.r8.Nd;
import com.oplus.systemui.plugins.r8.Od;

/* JADX INFO: loaded from: classes2.dex */
public abstract class PropertyReference2 extends PropertyReference implements Od {
    public PropertyReference2() {
    }

    @Override // kotlin.jvm.internal.CallableReference
    public InterfaceC0651wd computeReflected() {
        return Reflection.property2(this);
    }

    public abstract /* synthetic */ Object get(Object obj, Object obj2);

    @Override // com.oplus.systemui.plugins.r8.Od
    public Object getDelegate(Object obj, Object obj2) {
        return ((Od) getReflected()).getDelegate(obj, obj2);
    }

    @Override // kotlin.jvm.internal.PropertyReference
    public /* bridge */ /* synthetic */ Id getGetter() {
        getGetter();
        return null;
    }

    @Override // kotlin.jvm.functions.Function2
    public Object invoke(Object obj, Object obj2) {
        return get(obj, obj2);
    }

    public PropertyReference2(Class cls, String str, String str2, int i) {
        super(CallableReference.NO_RECEIVER, cls, str, str2, i);
    }

    @Override // kotlin.jvm.internal.PropertyReference
    public Nd getGetter() {
        ((Od) getReflected()).getGetter();
        return null;
    }
}
