package com.platform.usercenter.basic.core.mvvm;

import androidx.lifecycle.g0;
import androidx.lifecycle.m0;
import com.platform.usercenter.basic.core.mvvm.protocol.BaseProtocolTokenHandleBound;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c implements m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8432a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8433b;
    public final /* synthetic */ Object c;

    public /* synthetic */ c(int i9, Object obj, Object obj2) {
        this.f8432a = i9;
        this.f8433b = obj;
        this.c = obj2;
    }

    @Override // androidx.lifecycle.m0
    public final void onChanged(Object obj) {
        switch (this.f8432a) {
            case 0:
                ((NetworkBoundResource) this.f8433b).lambda$fetchFromNetwork$6((ApiResponse) this.c, obj);
                break;
            case 1:
                ((NetworkBoundResource) this.f8433b).lambda$fetchData$1((g0) this.c, obj);
                break;
            case 2:
                ((NetworkResource) this.f8433b).lambda$fetchFromNetwork$3((g0) this.c, (ApiResponse) obj);
                break;
            case 3:
                ((NetworkResource) this.f8433b).lambda$fetchFromNetwork$1((ApiResponse) this.c, obj);
                break;
            default:
                ((BaseProtocolTokenHandleBound) this.f8433b).lambda$fetchFromNetwork$6((CoreResponse) this.c, obj);
                break;
        }
    }
}
