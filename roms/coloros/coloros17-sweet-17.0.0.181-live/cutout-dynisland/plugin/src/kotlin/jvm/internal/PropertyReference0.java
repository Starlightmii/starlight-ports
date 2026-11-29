package kotlin.jvm.internal;

import com.oplus.systemui.plugins.r8.Id;
import com.oplus.systemui.plugins.r8.InterfaceC0651wd;
import com.oplus.systemui.plugins.r8.Jd;
import com.oplus.systemui.plugins.r8.Kd;

/* JADX INFO: loaded from: classes.dex */
public abstract class PropertyReference0 extends PropertyReference implements Kd {
    public PropertyReference0() {
    }

    @Override // kotlin.jvm.internal.CallableReference
    public InterfaceC0651wd computeReflected() {
        return Reflection.property0(this);
    }

    public abstract /* synthetic */ Object get();

    @Override // com.oplus.systemui.plugins.r8.Kd
    public Object getDelegate() {
        return ((Kd) getReflected()).getDelegate();
    }

    @Override // kotlin.jvm.internal.PropertyReference
    public /* bridge */ /* synthetic */ Id getGetter() {
        getGetter();
        return null;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return get();
    }

    public PropertyReference0(Object obj) {
        super(obj);
    }

    @Override // kotlin.jvm.internal.PropertyReference
    public Jd getGetter() {
        ((Kd) getReflected()).getGetter();
        return null;
    }

    public PropertyReference0(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, i);
    }
}
