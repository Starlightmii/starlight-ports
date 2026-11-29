package com.google.android.gms.internal.amapi;

import android.app.admin.DevicePolicyManager;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public final class zzajb {
    public static final boolean zza(DevicePolicyManager devicePolicyManager, String packageName) {
        j.g(devicePolicyManager, "<this>");
        j.g(packageName, "packageName");
        return devicePolicyManager.isDeviceOwnerApp(packageName) || devicePolicyManager.isOrganizationOwnedDeviceWithManagedProfile();
    }
}
