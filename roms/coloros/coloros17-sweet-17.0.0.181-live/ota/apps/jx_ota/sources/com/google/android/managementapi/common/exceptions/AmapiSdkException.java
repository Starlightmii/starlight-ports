package com.google.android.managementapi.common.exceptions;

import com.heytap.mcssdk.mode.Message;
import dc.a;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0005\b\u0017\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bB\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\t¨\u0006\n"}, d2 = {"Lcom/google/android/managementapi/common/exceptions/AmapiSdkException;", "Ljava/lang/Exception;", Message.MESSAGE, "", "cause", "", "requestId", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;)V", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "java.com.google.android.libraries.enterprise.amapi.src.com.google.android.managementapi.common.exceptions_exceptions"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class AmapiSdkException extends Exception {
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AmapiSdkException(String message, Throwable th) {
        this(message, th, null);
        j.g(message, "message");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AmapiSdkException(String message, Throwable th, String str) {
        super(message.concat(str != null ? a.u(" [Request ID: ", str, "]") : ""), th);
        j.g(message, "message");
    }

    public /* synthetic */ AmapiSdkException(String str, Throwable th, String str2, int i9, f fVar) {
        this(str, (i9 & 2) != 0 ? null : th, (i9 & 4) != 0 ? null : str2);
    }
}
