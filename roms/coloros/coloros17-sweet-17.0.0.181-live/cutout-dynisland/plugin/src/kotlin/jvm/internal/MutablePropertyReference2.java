package kotlin.jvm.internal;

import com.oplus.systemui.plugins.r8.Bd;
import com.oplus.systemui.plugins.r8.Gd;
import com.oplus.systemui.plugins.r8.Hd;
import com.oplus.systemui.plugins.r8.Id;
import com.oplus.systemui.plugins.r8.InterfaceC0651wd;
import com.oplus.systemui.plugins.r8.Nd;

/* JADX INFO: loaded from: classes2.dex */
public abstract class MutablePropertyReference2 extends MutablePropertyReference implements Hd {
    public MutablePropertyReference2() {
    }

    @Override // kotlin.jvm.internal.CallableReference
    public InterfaceC0651wd computeReflected() {
        return Reflection.mutableProperty2(this);
    }

    public abstract /* synthetic */ Object get(Object obj, Object obj2);

    @Override // com.oplus.systemui.plugins.r8.Od
    public Object getDelegate(Object obj, Object obj2) {
        return ((Hd) getReflected()).getDelegate(obj, obj2);
    }

    @Override // kotlin.jvm.internal.MutablePropertyReference, kotlin.jvm.internal.PropertyReference
    public /* bridge */ /* synthetic */ Id getGetter() {
        getGetter();
        return null;
    }

    @Override // kotlin.jvm.internal.MutablePropertyReference
    public /* bridge */ /* synthetic */ Bd getSetter() {
        getSetter();
        return null;
    }

    @Override // kotlin.jvm.functions.Function2
    public Object invoke(Object obj, Object obj2) {
        return get(obj, obj2);
    }

    public abstract /* synthetic */ void set(Object obj, Object obj2, Object obj3);

    public MutablePropertyReference2(Class cls, String str, String str2, int i) {
        super(CallableReference.NO_RECEIVER, cls, str, str2, i);
    }

    @Override // kotlin.jvm.internal.MutablePropertyReference, kotlin.jvm.internal.PropertyReference
    public Nd getGetter() {
        ((Hd) getReflected()).getGetter();
        return null;
    }

    @Override // kotlin.jvm.internal.MutablePropertyReference
    public Gd getSetter() {
        ((Hd) getReflected()).getSetter();
        return null;
    }
}
