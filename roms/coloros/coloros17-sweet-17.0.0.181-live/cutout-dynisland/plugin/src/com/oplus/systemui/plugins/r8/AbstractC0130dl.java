package com.oplus.systemui.plugins.r8;

import android.net.Uri;
import java.util.LinkedHashSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.dl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0130dl {
    public static final ConcurrentHashMap a;
    public static final LinkedHashSet b;
    public static final LinkedHashSet c;
    public static boolean d;

    static {
        Intrinsics.checkNotNullExpressionValue(Uri.parse("content://com.oplus.seedlingsdk.developer/loadfail"), "parse(\"content://$AUTHORITY/$PATH_LOAD_FAIL\")");
        Intrinsics.checkNotNullExpressionValue(Uri.parse("content://com.oplus.seedlingsdk.developer/initsdkfail"), "parse(\"content://$AUTHORITY/$PATH_INIT_SDK_FAIL\")");
        a = new ConcurrentHashMap();
        new AtomicBoolean(false);
        b = new LinkedHashSet();
        c = new LinkedHashSet();
        new C0642w4(null, 5);
    }

    public static final synchronized boolean a(String serviceId, String str) {
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        String str2 = (String) a.get(serviceId);
        if (str2 == null) {
            Ze.f("SeedlingSdkDebugUtil", "last hash is null, need to copy from ums, isAlwaysUseUmsUpk = true");
            return true;
        }
        boolean zAreEqual = true ^ Intrinsics.areEqual(str2, str);
        Ze.f("SeedlingSdkDebugUtil", "lastHash = " + ((Object) str2) + ", fileHash = " + ((Object) str) + ", isAlwaysUseUmsUpk = " + zAreEqual);
        return zAreEqual;
    }
}
