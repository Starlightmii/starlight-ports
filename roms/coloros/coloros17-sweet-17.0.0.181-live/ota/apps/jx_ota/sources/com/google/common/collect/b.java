package com.google.common.collect;

import java.util.Collection;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class b extends f2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6274a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map.Entry f6275b;
    public final /* synthetic */ Object c;

    public /* synthetic */ b(Object obj, Map.Entry entry, int i9) {
        this.f6274a = i9;
        this.c = obj;
        this.f6275b = entry;
    }

    @Override // com.google.common.collect.f2
    public final Map.Entry a() {
        switch (this.f6274a) {
            case 0:
                break;
        }
        return this.f6275b;
    }

    @Override // com.google.common.collect.i2
    public final Object delegate() {
        switch (this.f6274a) {
            case 0:
                break;
        }
        return this.f6275b;
    }

    @Override // com.google.common.collect.f2, java.util.Map.Entry
    public Object getValue() {
        switch (this.f6274a) {
            case 1:
                return u6.d((Collection) this.f6275b.getValue(), ((Synchronized$SynchronizedAsMapEntries) ((k8) this.c).c).mutex);
            default:
                return super.getValue();
        }
    }

    @Override // com.google.common.collect.f2, java.util.Map.Entry
    public Object setValue(Object obj) {
        switch (this.f6274a) {
            case 0:
                AbstractBiMap abstractBiMap = (AbstractBiMap) this.c;
                abstractBiMap.checkValue(obj);
                com.google.common.base.y.p("entry no longer in map", abstractBiMap.entrySet().contains(this));
                if (Objects.equals(obj, getValue())) {
                    return obj;
                }
                com.google.common.base.y.i(!abstractBiMap.containsValue(obj), "value already present: %s", obj);
                Object value = this.f6275b.setValue(obj);
                com.google.common.base.y.p("entry no longer in map", Objects.equals(obj, abstractBiMap.get(getKey())));
                AbstractBiMap.access$500(abstractBiMap, getKey(), true, value, obj);
                return value;
            default:
                return super.setValue(obj);
        }
    }
}
