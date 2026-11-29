package com.google.common.reflect;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class k extends a {
    public final /* synthetic */ TypeToken c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(TypeToken typeToken, Method method) {
        super(method);
        this.c = typeToken;
    }

    @Override // com.google.common.reflect.a
    public final TypeToken a() {
        return this.c;
    }

    public final String toString() {
        return this.c + "." + this.f6695b.toString();
    }
}
