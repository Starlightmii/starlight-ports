package com.google.android.setupcompat.partnerconfig;

import aa.c;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.util.TypedValue;
import java.util.EnumMap;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static a c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bundle f5954a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final EnumMap f5955b;

    public a(Context context) {
        this.f5954a = null;
        EnumMap enumMap = new EnumMap(PartnerConfig.class);
        this.f5955b = enumMap;
        Bundle bundle = this.f5954a;
        if (bundle == null || bundle.isEmpty()) {
            try {
                this.f5954a = context.getContentResolver().call(new Uri.Builder().scheme("content").authority("com.google.android.setupwizard.partner").appendPath("getOverlayConfig").build(), "getOverlayConfig", (String) null, (Bundle) null);
                enumMap.clear();
            } catch (IllegalArgumentException unused) {
                Log.w("a", "Fail to get config from suw provider");
            }
        }
    }

    public static synchronized a a(Context context) {
        try {
            if (c == null) {
                c = new a(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return c;
    }

    public static Resources g(Context context, String str) {
        return context.getPackageManager().getResourcesForApplication(str);
    }

    public final boolean b(Context context, PartnerConfig partnerConfig) {
        if (partnerConfig.getResourceType() != PartnerConfig.ResourceType.BOOL) {
            throw new IllegalArgumentException("Not a bool resource");
        }
        EnumMap enumMap = this.f5955b;
        if (enumMap.containsKey(partnerConfig)) {
            return ((Boolean) enumMap.get(partnerConfig)).booleanValue();
        }
        boolean z10 = false;
        try {
            c cVarF = f(partnerConfig.getResourceName());
            z10 = g(context, cVarF.f184a).getBoolean(cVarF.f185b);
            enumMap.put(partnerConfig, Boolean.valueOf(z10));
            return z10;
        } catch (PackageManager.NameNotFoundException | NullPointerException unused) {
            return z10;
        }
    }

    public final int c(Context context, PartnerConfig partnerConfig) {
        if (partnerConfig.getResourceType() != PartnerConfig.ResourceType.COLOR) {
            throw new IllegalArgumentException("Not a color resource");
        }
        EnumMap enumMap = this.f5955b;
        if (enumMap.containsKey(partnerConfig)) {
            return ((Integer) enumMap.get(partnerConfig)).intValue();
        }
        int color = 0;
        try {
            c cVarF = f(partnerConfig.getResourceName());
            color = g(context, cVarF.f184a).getColor(cVarF.f185b, null);
            enumMap.put(partnerConfig, Integer.valueOf(color));
            return color;
        } catch (PackageManager.NameNotFoundException | NullPointerException unused) {
            return color;
        }
    }

    public final float d(Context context, PartnerConfig partnerConfig) {
        if (partnerConfig.getResourceType() != PartnerConfig.ResourceType.DIMENSION) {
            throw new IllegalArgumentException("Not a dimension resource");
        }
        EnumMap enumMap = this.f5955b;
        if (enumMap.containsKey(partnerConfig)) {
            return ((Float) enumMap.get(partnerConfig)).floatValue();
        }
        float dimension = 0.0f;
        try {
            c cVarF = f(partnerConfig.getResourceName());
            dimension = g(context, cVarF.f184a).getDimension(cVarF.f185b);
            enumMap.put(partnerConfig, Float.valueOf(dimension));
            return dimension;
        } catch (PackageManager.NameNotFoundException | NullPointerException unused) {
            return dimension;
        }
    }

    public final Drawable e(Context context, PartnerConfig partnerConfig) {
        if (partnerConfig.getResourceType() != PartnerConfig.ResourceType.DRAWABLE) {
            throw new IllegalArgumentException("Not a drawable resource");
        }
        EnumMap enumMap = this.f5955b;
        if (enumMap.containsKey(partnerConfig)) {
            return (Drawable) enumMap.get(partnerConfig);
        }
        Drawable drawable = null;
        try {
            c cVarF = f(partnerConfig.getResourceName());
            String str = cVarF.f184a;
            int i9 = cVarF.f185b;
            Resources resourcesG = g(context, str);
            TypedValue typedValue = new TypedValue();
            resourcesG.getValue(i9, typedValue, true);
            if (typedValue.type == 1 && typedValue.data == 0) {
                return null;
            }
            drawable = resourcesG.getDrawable(i9, null);
            enumMap.put(partnerConfig, drawable);
            return drawable;
        } catch (PackageManager.NameNotFoundException | Resources.NotFoundException | NullPointerException unused) {
            return drawable;
        }
    }

    public final c f(String str) {
        Bundle bundle = this.f5954a;
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = bundle.getBundle(str);
        if (!bundle2.containsKey("packageName") || !bundle2.containsKey("resourceName") || !bundle2.containsKey("resourceId")) {
            return null;
        }
        String string = bundle2.getString("packageName");
        bundle2.getString("resourceName");
        return new c(string, bundle2.getInt("resourceId"));
    }

    public final String h(Context context, PartnerConfig partnerConfig) {
        if (partnerConfig.getResourceType() != PartnerConfig.ResourceType.STRING) {
            throw new IllegalArgumentException("Not a string resource");
        }
        EnumMap enumMap = this.f5955b;
        if (enumMap.containsKey(partnerConfig)) {
            return (String) enumMap.get(partnerConfig);
        }
        String string = null;
        try {
            c cVarF = f(partnerConfig.getResourceName());
            string = g(context, cVarF.f184a).getString(cVarF.f185b);
            enumMap.put(partnerConfig, string);
            return string;
        } catch (PackageManager.NameNotFoundException | NullPointerException unused) {
            return string;
        }
    }
}
