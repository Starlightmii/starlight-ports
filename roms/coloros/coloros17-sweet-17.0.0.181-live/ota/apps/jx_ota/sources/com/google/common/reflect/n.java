package com.google.common.reflect;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class n extends q {
    public final /* synthetic */ int c;

    public /* synthetic */ n(int i9) {
        this.c = i9;
    }

    @Override // com.google.common.reflect.q
    public final Iterable c(Object obj) {
        switch (this.c) {
            case 0:
                return ((TypeToken) obj).getGenericInterfaces();
            default:
                return Arrays.asList(((Class) obj).getInterfaces());
        }
    }

    @Override // com.google.common.reflect.q
    public final Class d(Object obj) {
        switch (this.c) {
            case 0:
                return ((TypeToken) obj).getRawType();
            default:
                return (Class) obj;
        }
    }

    @Override // com.google.common.reflect.q
    public final Object e(Object obj) {
        switch (this.c) {
            case 0:
                return ((TypeToken) obj).getGenericSuperclass();
            default:
                return ((Class) obj).getSuperclass();
        }
    }
}
