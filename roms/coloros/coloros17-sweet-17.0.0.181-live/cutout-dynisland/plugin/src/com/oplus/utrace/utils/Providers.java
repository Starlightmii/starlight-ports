package com.oplus.utrace.utils;

import android.content.ComponentName;
import android.content.ContentProvider;
import android.content.ContentProviderClient;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import com.heytap.log.a;
import com.oplus.systemui.plugins.r8.AbstractC0324kl;
import com.oplus.utrace.lib.PackageNames;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.b;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class Providers {
    public static final Providers INSTANCE = new Providers();
    private static volatile String coreAuthority;
    private static volatile long coreResolveTime;
    private static volatile Uri coreUri;

    private Providers() {
    }

    public static /* synthetic */ Bundle callCoreProvider$default(Providers providers, Context context, String str, Bundle bundle, int i, Object obj) {
        if ((i & 4) != 0) {
            bundle = new Bundle();
        }
        return providers.callCoreProvider(context, str, bundle);
    }

    private final boolean checkAuthority(Context context, String str) {
        Object objA;
        try {
            objA = context.getPackageManager().resolveContentProvider(str, PackageManager.ComponentInfoFlags.of(128L));
        } catch (Throwable th) {
            objA = b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            Logs.INSTANCE.w("UTrace.Lib.Providers", "checkAuthority() exception=" + thA.getMessage(), thA);
        }
        ProviderInfo providerInfo = null;
        if (objA instanceof Result.Failure) {
            objA = null;
        }
        ProviderInfo providerInfo2 = (ProviderInfo) objA;
        if (providerInfo2 != null) {
            Logs.INSTANCE.d("UTrace.Lib.Providers", "checkAuthority() authority=" + str + " result=" + providerInfo2);
            providerInfo = providerInfo2;
        }
        return providerInfo != null;
    }

    private final String resolveCoreAuthority(Context context, String str) {
        Object obj;
        String[] core_apps = PackageNames.INSTANCE.getCORE_APPS();
        ArrayList arrayList = new ArrayList(core_apps.length);
        int i = 0;
        for (String str2 : core_apps) {
            arrayList.add(str2 + '.' + str);
        }
        int size = arrayList.size();
        while (i < size) {
            obj = arrayList.get(i);
            i++;
            if (INSTANCE.checkAuthority(context, (String) obj)) {
                return (String) obj;
            }
        }
        obj = null;
        return (String) obj;
    }

    public static /* synthetic */ Uri resolveUriWithComponent$default(Providers providers, Context context, ComponentName componentName, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = true;
        }
        return providers.resolveUriWithComponent(context, componentName, z);
    }

    public static /* synthetic */ Bundle unstableProviderCall$default(Providers providers, Context context, Uri uri, String str, String str2, Bundle bundle, int i, Object obj) {
        if ((i & 8) != 0) {
            str2 = "";
        }
        String str3 = str2;
        if ((i & 16) != 0) {
            bundle = new Bundle();
        }
        return providers.unstableProviderCall(context, uri, str, str3, bundle);
    }

    public final Bundle callCoreProvider(Context context, String method, Bundle extras) {
        String str;
        Object objA;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(extras, "extras");
        Logs.INSTANCE.d("UTrace.Lib.Providers", "callCoreProvider, method = " + method);
        try {
            Uri uriResolveCoreUri = resolveCoreUri(context);
            if (uriResolveCoreUri != null) {
                str = method;
                try {
                    objA = unstableProviderCall$default(this, context, uriResolveCoreUri, str, null, extras, 8, null);
                } catch (Throwable th) {
                    th = th;
                    objA = b.a(th);
                }
            } else {
                str = method;
                objA = null;
            }
        } catch (Throwable th2) {
            th = th2;
            str = method;
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            Logs logs = Logs.INSTANCE;
            StringBuilder sbO = a.o("callCoreProvider() method=", str, " exception=");
            sbO.append(thA.getMessage());
            logs.w("UTrace.Lib.Providers", sbO.toString(), thA);
        }
        return (Bundle) (objA instanceof Result.Failure ? null : objA);
    }

    public final Uri resolveCoreUri(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = coreResolveTime / 60000 != jElapsedRealtime / 60000;
        String strResolveCoreAuthority = coreAuthority;
        if (z || strResolveCoreAuthority == null) {
            strResolveCoreAuthority = resolveCoreAuthority(context, "UTraceProvider");
            coreAuthority = strResolveCoreAuthority;
            coreResolveTime = jElapsedRealtime;
        }
        Uri uri = coreUri;
        if ((!z && uri != null) || strResolveCoreAuthority == null) {
            return uri;
        }
        Uri uri2 = Uri.parse("content://".concat(strResolveCoreAuthority));
        coreUri = uri2;
        coreResolveTime = jElapsedRealtime;
        return uri2;
    }

    public final Uri resolveCoreUriWithAuthority(Context context, String authoritySuffix) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(authoritySuffix, "authoritySuffix");
        String strResolveCoreAuthority = resolveCoreAuthority(context, authoritySuffix);
        if (strResolveCoreAuthority != null) {
            return Uri.parse("content://".concat(strResolveCoreAuthority));
        }
        return null;
    }

    public final <T extends ContentProvider> Uri resolveUriWithClass(Context context, Class<T> clazz) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return resolveUriWithComponent$default(this, context, new ComponentName(context, (Class<?>) clazz), false, 4, null);
    }

    public final Uri resolveUriWithComponent(Context context, ComponentName name, boolean z) {
        Object objA;
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(name, "name");
        try {
            objA = context.getPackageManager().getProviderInfo(name, PackageManager.ComponentInfoFlags.of(128L));
        } catch (Throwable th) {
            objA = b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            Logs.INSTANCE.println(z ? 5 : 3, "UTrace.Lib.Providers", "resolveUriWithComponent() name=" + name + " exception=" + thA);
        }
        Uri uri = null;
        if (objA instanceof Result.Failure) {
            objA = null;
        }
        ProviderInfo providerInfo = (ProviderInfo) objA;
        if (providerInfo != null && (str = providerInfo.authority) != null) {
            uri = Uri.parse("content://".concat(str));
        }
        Logs.INSTANCE.d("UTrace.Lib.Providers", "resolveUriWithComponent() name=" + name + " result=" + uri);
        return uri;
    }

    public final Bundle unstableProviderCall(Context context, Uri uri, String method, String arg, Bundle extras) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(arg, "arg");
        Intrinsics.checkNotNullParameter(extras, "extras");
        Logs.INSTANCE.d("UTrace.Lib.Providers", "unstableProviderCall(" + uri + ", " + method + ", " + arg + ", " + extras + ')');
        ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(uri);
        if (contentProviderClientAcquireUnstableContentProviderClient == null) {
            return null;
        }
        try {
            String authority = uri.getAuthority();
            Bundle bundleCall = authority != null ? contentProviderClientAcquireUnstableContentProviderClient.call(authority, method, arg, extras) : null;
            AbstractC0324kl.n(contentProviderClientAcquireUnstableContentProviderClient, null);
            return bundleCall;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC0324kl.n(contentProviderClientAcquireUnstableContentProviderClient, th);
                throw th2;
            }
        }
    }
}
