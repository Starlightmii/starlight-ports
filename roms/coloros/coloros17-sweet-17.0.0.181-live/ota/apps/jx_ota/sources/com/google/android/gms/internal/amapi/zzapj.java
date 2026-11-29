package com.google.android.gms.internal.amapi;

import android.content.Context;
import com.google.common.collect.ImmutableSet;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class zzapj {
    public static zzbcx zza(Context context, ImmutableSet immutableSet, Executor executor) {
        return new zzapi(new zzapf(context), context.getPackageManager(), immutableSet, executor);
    }
}
