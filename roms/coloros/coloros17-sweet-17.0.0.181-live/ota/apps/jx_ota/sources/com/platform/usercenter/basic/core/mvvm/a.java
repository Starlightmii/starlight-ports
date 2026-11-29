package com.platform.usercenter.basic.core.mvvm;

import androidx.lifecycle.m0;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a implements m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8428a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ NetworkBoundResource f8429b;

    public /* synthetic */ a(NetworkBoundResource networkBoundResource, int i9) {
        this.f8428a = i9;
        this.f8429b = networkBoundResource;
    }

    @Override // androidx.lifecycle.m0
    public final void onChanged(Object obj) {
        int i9 = this.f8428a;
        NetworkBoundResource networkBoundResource = this.f8429b;
        switch (i9) {
            case 0:
                networkBoundResource.lambda$fetchData$0(obj);
                break;
            case 1:
                networkBoundResource.lambda$fetchFromNetwork$2(obj);
                break;
            default:
                networkBoundResource.lambda$fetchFromNetwork$3(obj);
                break;
        }
    }
}
