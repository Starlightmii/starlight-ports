package com.oplus.seedling.sdk.task;

import com.heytap.log.a;
import com.oplus.pantanal.log.common.ILog;
import com.oplus.systemui.plugins.r8.Oh;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public class SeedlingTaskCompatibleImpl implements ISeedlingTask {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "SeedlingTaskCompatibleImpl";

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    private final void defaultLog(String str) {
        ILog.DefaultImpls.w$default(Oh.b, TAG, a.B("warning, default impl! maybe version is not compatible, methodName:", str), false, null, false, 0, false, null, 252, null);
    }

    @Override // com.oplus.seedling.sdk.task.ISeedlingTask
    public boolean cancel() {
        defaultLog("cancel");
        return false;
    }

    @Override // com.oplus.seedling.sdk.task.ISeedlingTask
    public Object getStatus() {
        defaultLog("getStatus");
        return new Object();
    }

    @Override // com.oplus.seedling.sdk.task.ISeedlingTask
    public Object getTaskName() {
        defaultLog("getTaskName");
        return new Object();
    }

    @Override // com.oplus.seedling.sdk.task.ISeedlingTask
    public boolean isCanceled() {
        defaultLog("isCanceled");
        return false;
    }
}
