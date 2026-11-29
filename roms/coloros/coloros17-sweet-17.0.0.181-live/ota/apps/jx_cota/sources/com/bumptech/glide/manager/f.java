package com.bumptech.glide.manager;

import androidx.lifecycle.w;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class f implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f2975a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x1.i f2976b;

    public f(x1.i iVar, w wVar) {
        this.f2976b = iVar;
        this.f2975a = wVar;
    }

    @Override // com.bumptech.glide.manager.e
    public final void b() {
    }

    @Override // com.bumptech.glide.manager.e
    public final void h() {
    }

    @Override // com.bumptech.glide.manager.e
    public final void i() {
        ((HashMap) this.f2976b.f10276b).remove(this.f2975a);
    }
}
