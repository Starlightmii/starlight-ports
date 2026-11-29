package com.google.common.collect;

import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class d7 extends f2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6308a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Map.Entry f6309b;

    public /* synthetic */ d7(Map.Entry entry, int i9) {
        this.f6308a = i9;
        this.f6309b = entry;
    }

    @Override // com.google.common.collect.f2
    public final Map.Entry a() {
        switch (this.f6308a) {
            case 0:
                break;
        }
        return this.f6309b;
    }

    @Override // com.google.common.collect.i2
    public final Object delegate() {
        switch (this.f6308a) {
            case 0:
                break;
        }
        return this.f6309b;
    }

    @Override // com.google.common.collect.f2, java.util.Map.Entry
    public boolean equals(Object obj) {
        switch (this.f6308a) {
            case 1:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                return Objects.equals(getKey(), entry.getKey()) && Objects.equals(getValue(), entry.getValue());
            default:
                return super.equals(obj);
        }
    }

    @Override // com.google.common.collect.f2, java.util.Map.Entry
    public final Object setValue(Object obj) {
        switch (this.f6308a) {
            case 0:
                MutableClassToInstanceMap.access$000((Class) getKey(), obj);
                break;
            default:
                obj.getClass();
                break;
        }
        return super.setValue(obj);
    }
}
