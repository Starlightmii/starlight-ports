package androidx.dynamicanimation.animation;

import android.util.FloatProperty;

/* JADX INFO: loaded from: classes.dex */
public abstract class g {
    final String mPropertyName;

    public g(String str) {
        this.mPropertyName = str;
    }

    public static <T> g createFloatPropertyCompat(FloatProperty<T> floatProperty) {
        return new f(floatProperty.getName(), floatProperty);
    }

    public abstract float getValue(Object obj);

    public abstract void setValue(Object obj, float f3);
}
