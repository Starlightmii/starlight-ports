package com.google.android.managementapi.commands;

import com.heytap.mcssdk.mode.Message;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/google/android/managementapi/commands/CommandException;", "Ljava/lang/Exception;", Message.MESSAGE, "", "cause", "", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "java.com.google.android.libraries.enterprise.amapi.src.com.google.android.managementapi.commands_client"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CommandException extends Exception {
    public CommandException(String str, Throwable th) {
        super(str, th);
    }
}
