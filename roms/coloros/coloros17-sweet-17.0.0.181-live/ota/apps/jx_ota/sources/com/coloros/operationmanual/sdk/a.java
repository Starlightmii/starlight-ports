package com.coloros.operationmanual.sdk;

import android.content.Context;
import com.allawn.cryptography.security.keystore.CryptoKeyStore;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f3079b;
    public final /* synthetic */ Context c;

    public /* synthetic */ a(Context context, int i9, String str) {
        this.f3078a = i9;
        this.f3079b = str;
        this.c = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3078a) {
            case 0:
                OperationManualHelper.sendTag$lambda$6(this.c, this.f3079b);
                break;
            case 1:
                CryptoKeyStore.lambda$createOrGetSecretKey$0(this.f3079b, this.c);
                break;
            default:
                CryptoKeyStore.lambda$createOrGetSecretKeyToSP$1(this.f3079b, this.c);
                break;
        }
    }

    public /* synthetic */ a(Context context, String str) {
        this.f3078a = 0;
        this.c = context;
        this.f3079b = str;
    }
}
