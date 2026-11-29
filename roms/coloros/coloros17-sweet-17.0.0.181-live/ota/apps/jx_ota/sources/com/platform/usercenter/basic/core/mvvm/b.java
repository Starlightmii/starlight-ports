package com.platform.usercenter.basic.core.mvvm;

import androidx.lifecycle.g0;
import androidx.lifecycle.m0;
import com.platform.usercenter.basic.core.mvvm.protocol.BaseProtocolTokenHandleBound;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8430a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g0 f8431b;
    public final /* synthetic */ g0 c;
    public final /* synthetic */ Object d;

    public /* synthetic */ b(Object obj, g0 g0Var, g0 g0Var2, int i9) {
        this.f8430a = i9;
        this.d = obj;
        this.f8431b = g0Var;
        this.c = g0Var2;
    }

    @Override // androidx.lifecycle.m0
    public final void onChanged(Object obj) {
        switch (this.f8430a) {
            case 0:
                ((NetworkBoundResource) this.d).lambda$fetchFromNetwork$7(this.f8431b, this.c, (ApiResponse) obj);
                break;
            default:
                ((BaseProtocolTokenHandleBound) this.d).lambda$fetchFromNetwork$7(this.f8431b, this.c, (CoreResponse) obj);
                break;
        }
    }
}
