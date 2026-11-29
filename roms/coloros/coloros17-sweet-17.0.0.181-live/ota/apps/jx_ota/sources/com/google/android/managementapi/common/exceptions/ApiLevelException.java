package com.google.android.managementapi.common.exceptions;

import android.os.Build;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/google/android/managementapi/common/exceptions/ApiLevelException;", "Lcom/google/android/managementapi/common/exceptions/AmapiSdkException;", "requiredApiLevel", "", "<init>", "(I)V", "getRequiredApiLevel", "()I", "java.com.google.android.libraries.enterprise.amapi.src.com.google.android.managementapi.common.exceptions_exceptions"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ApiLevelException extends AmapiSdkException {
    public ApiLevelException(int i9) {
        super("This feature requires API level " + i9 + " or higher. Your device's current API level is " + Build.VERSION.SDK_INT + ".", null, null, 6, null);
    }
}
