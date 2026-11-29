package com.google.android.gms.internal.amapi;

import android.content.Context;
import android.content.pm.PackageManager;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public final class zzaja {
    public static final boolean zza(Context context) {
        j.g(context, "<this>");
        try {
            context.getPackageManager().getPackageInfo("com.google.android.apps.work.clouddpc", 0);
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }
}
