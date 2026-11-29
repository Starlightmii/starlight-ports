package kotlin.jvm.internal;

import com.oplus.systemui.plugins.r8.Id;
import com.oplus.systemui.plugins.r8.InterfaceC0651wd;
import com.oplus.systemui.plugins.r8.Ld;
import com.oplus.systemui.plugins.r8.Md;

/* JADX INFO: loaded from: classes.dex */
public abstract class PropertyReference1 extends PropertyReference implements Md {
    public PropertyReference1() {
    }

    @Override // kotlin.jvm.internal.CallableReference
    public InterfaceC0651wd computeReflected() {
        return Reflection.property1(this);
    }

    public abstract /* synthetic */ Object get(Object obj);

    @Override // com.oplus.systemui.plugins.r8.Md
    public Object getDelegate(Object obj) {
        return ((Md) getReflected()).getDelegate(obj);
    }

    @Override // kotlin.jvm.internal.PropertyReference
    public /* bridge */ /* synthetic */ Id getGetter() {
        getGetter();
        return null;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return get(obj);
    }

    public PropertyReference1(Object obj) {
        super(obj);
    }

    @Override // kotlin.jvm.internal.PropertyReference
    public Ld getGetter() {
        ((Md) getReflected()).getGetter();
        return null;
    }

    public PropertyReference1(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, i);
    }
}
