package com.google.android.managementapi.environment.exception;

import kotlin.Metadata;
import kotlin.jvm.internal.f;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/google/android/managementapi/environment/exception/AndroidDevicePolicyInstallOrUpdateUnrecoverableException;", "Lcom/google/android/managementapi/environment/exception/EnvironmentNotPreparedException;", "cause", "", "<init>", "(Ljava/lang/Throwable;)V", "java.com.google.android.libraries.enterprise.amapi.src.com.google.android.managementapi.environment.exception_exception"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AndroidDevicePolicyInstallOrUpdateUnrecoverableException extends EnvironmentNotPreparedException {
    /* JADX WARN: Multi-variable type inference failed */
    public AndroidDevicePolicyInstallOrUpdateUnrecoverableException() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public AndroidDevicePolicyInstallOrUpdateUnrecoverableException(Throwable th) {
        super("Android Device Policy app is not installed or not up to date.", th, null);
    }

    public /* synthetic */ AndroidDevicePolicyInstallOrUpdateUnrecoverableException(Throwable th, int i9, f fVar) {
        this(1 == (i9 & 1) ? null : th);
    }
}
