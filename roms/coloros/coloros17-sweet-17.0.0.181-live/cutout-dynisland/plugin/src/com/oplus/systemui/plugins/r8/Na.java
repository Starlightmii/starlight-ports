package com.oplus.systemui.plugins.r8;

import android.util.FloatProperty;

/* JADX INFO: loaded from: classes.dex */
public abstract class Na {
    final String mPropertyName;

    public Na(String str) {
        this.mPropertyName = str;
    }

    public static <T> Na createFloatPropertyCompat(FloatProperty<T> floatProperty) {
        return new X3(floatProperty.getName(), floatProperty);
    }

    public abstract float getValue(Object obj);

    public abstract void setValue(Object obj, float f);
}
