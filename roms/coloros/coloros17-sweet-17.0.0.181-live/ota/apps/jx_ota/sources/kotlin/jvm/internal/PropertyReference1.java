package kotlin.jvm.internal;

import kotlin.reflect.p;
import kotlin.reflect.q;

/* JADX INFO: loaded from: classes2.dex */
public abstract class PropertyReference1 extends PropertyReference implements q {
    public PropertyReference1() {
    }

    @Override // kotlin.jvm.internal.CallableReference
    public kotlin.reflect.b computeReflected() {
        l.f10923a.getClass();
        return this;
    }

    public abstract /* synthetic */ Object get(Object obj);

    @Override // kotlin.reflect.q
    public Object getDelegate(Object obj) {
        return ((q) getReflected()).getDelegate(obj);
    }

    @Override // kotlin.jvm.internal.PropertyReference
    public /* bridge */ /* synthetic */ kotlin.reflect.m getGetter() {
        getGetter();
        return null;
    }

    @Override // sf.b
    public Object invoke(Object obj) {
        return get(obj);
    }

    public PropertyReference1(Object obj) {
        super(obj);
    }

    @Override // kotlin.jvm.internal.PropertyReference
    public p getGetter() {
        ((q) getReflected()).getGetter();
        return null;
    }

    public PropertyReference1(Object obj, Class cls, String str, String str2, int i9) {
        super(obj, cls, str, str2, i9);
    }
}
