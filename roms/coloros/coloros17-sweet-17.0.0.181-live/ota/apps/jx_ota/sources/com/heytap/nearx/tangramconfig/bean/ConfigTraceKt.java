package com.heytap.nearx.tangramconfig.bean;

import com.heytap.nearx.tangramconfig.BuildConfig;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0010\b\n\u0002\b\u0005\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0004\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0005\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0006\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0007"}, d2 = {"isExist", "", "", "isFailed", "isLoaded", "isLoading", "isSuccess", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class ConfigTraceKt {
    public static final boolean isExist(int i9) {
        return i9 % 10 == 1;
    }

    public static final boolean isFailed(int i9) {
        return i9 >= 200;
    }

    public static final boolean isLoaded(int i9) {
        return i9 >= 101;
    }

    public static final boolean isLoading(int i9) {
        return i9 >= 10 && i9 < 101;
    }

    public static final boolean isSuccess(int i9) {
        return i9 >= 101 && i9 < 200;
    }
}
