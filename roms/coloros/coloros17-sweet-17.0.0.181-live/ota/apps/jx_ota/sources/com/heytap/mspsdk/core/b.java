package com.heytap.mspsdk.core;

import android.content.Context;
import android.os.IBinder;
import com.accountservice.k;
import ec.f;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements IBinder.DeathRecipient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7108b;

    public /* synthetic */ b(Object obj, int i9) {
        this.f7107a = i9;
        this.f7108b = obj;
    }

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        int i9 = this.f7107a;
        Object obj = this.f7108b;
        switch (i9) {
            case 0:
                ((SdkRunTime) obj).lambda$new$0();
                break;
            case 1:
                f.a((f) obj);
                break;
            default:
                k.b((Context) obj);
                break;
        }
    }
}
