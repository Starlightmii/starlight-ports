package com.google.common.base;

/* JADX INFO: loaded from: classes.dex */
public final class r extends s {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s f6033b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(s sVar, s sVar2) {
        super(sVar2);
        this.f6033b = sVar;
    }

    @Override // com.google.common.base.s
    public final CharSequence b(Object obj) {
        return obj == null ? "null" : this.f6033b.b(obj);
    }
}
