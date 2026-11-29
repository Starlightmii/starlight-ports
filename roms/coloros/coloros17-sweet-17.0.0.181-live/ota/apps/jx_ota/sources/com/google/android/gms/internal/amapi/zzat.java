package com.google.android.gms.internal.amapi;

import android.content.Intent;
import androidx.fragment.app.h0;
import androidx.lifecycle.g;
import androidx.lifecycle.y;
import androidx.view.result.f;
import kotlin.jvm.internal.j;
import sf.b;

/* JADX INFO: loaded from: classes.dex */
public final class zzat implements g {
    private final f zza;
    private final b zzb;
    private androidx.view.result.b zzc;

    public zzat(f registry, b onResultCallback) {
        j.g(registry, "registry");
        j.g(onResultCallback, "onResultCallback");
        this.zza = registry;
        this.zzb = onResultCallback;
    }

    @Override // androidx.lifecycle.g
    public final void onCreate(y owner) {
        j.g(owner, "owner");
        this.zzc = this.zza.c("ANDROID_DEVICE_MANAGEMENT_ADD_ACCOUNT_KEY", owner, new h0(2), new zzas(this.zzb));
    }

    @Override // androidx.lifecycle.g
    public final void onDestroy(y owner) {
        j.g(owner, "owner");
    }

    @Override // androidx.lifecycle.g
    public final void onPause(y owner) {
        j.g(owner, "owner");
    }

    @Override // androidx.lifecycle.g
    public final void onResume(y owner) {
        j.g(owner, "owner");
    }

    @Override // androidx.lifecycle.g
    public final void onStart(y owner) {
        j.g(owner, "owner");
    }

    @Override // androidx.lifecycle.g
    public final void onStop(y owner) {
        j.g(owner, "owner");
    }

    public final void zza(Intent intent) {
        j.g(intent, "intent");
        if (!zzb()) {
            throw new IllegalStateException("Could not resolve activity result launcher. Was the AccountSetupClient's lifecycleObserver registered?");
        }
        androidx.view.result.b bVar = this.zzc;
        if (bVar != null) {
            bVar.a(intent);
        } else {
            j.n("addAccountLauncher");
            throw null;
        }
    }

    public final boolean zzb() {
        return this.zzc != null;
    }
}
