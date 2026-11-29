package com.oplus.systemui.plugins.seedling.plugin;

import android.os.Bundle;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class BundleSingletonProvider {
    public static final BundleSingletonProvider INSTANCE = new BundleSingletonProvider();
    private static final Bundle tmpBundle = new Bundle();

    private BundleSingletonProvider() {
    }

    @JvmStatic
    public static final Bundle getBundle(String method) {
        Intrinsics.checkNotNullParameter(method, "method");
        Bundle bundle = tmpBundle;
        bundle.clear();
        bundle.putString("method", method);
        return bundle;
    }

    @JvmStatic
    public static final Bundle getBundle(String method, String paramKey, int i) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(paramKey, "paramKey");
        Bundle bundle = tmpBundle;
        bundle.clear();
        bundle.putString("method", method);
        bundle.putInt(paramKey, i);
        return bundle;
    }

    @JvmStatic
    public static final Bundle getBundle(String method, String paramKey, String value) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(paramKey, "paramKey");
        Intrinsics.checkNotNullParameter(value, "value");
        Bundle bundle = tmpBundle;
        bundle.clear();
        bundle.putString("method", method);
        bundle.putString(paramKey, value);
        return bundle;
    }
}
