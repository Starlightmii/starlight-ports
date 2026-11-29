package com.google.common.util.concurrent;

import com.google.common.collect.j7;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
final class FuturesGetChecked$GetCheckedTypeValidatorHolder$WeakSetValidator {
    public static final FuturesGetChecked$GetCheckedTypeValidatorHolder$WeakSetValidator INSTANCE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final CopyOnWriteArraySet f6727a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ FuturesGetChecked$GetCheckedTypeValidatorHolder$WeakSetValidator[] f6728b;

    static {
        FuturesGetChecked$GetCheckedTypeValidatorHolder$WeakSetValidator futuresGetChecked$GetCheckedTypeValidatorHolder$WeakSetValidator = new FuturesGetChecked$GetCheckedTypeValidatorHolder$WeakSetValidator("INSTANCE", 0);
        INSTANCE = futuresGetChecked$GetCheckedTypeValidatorHolder$WeakSetValidator;
        f6728b = new FuturesGetChecked$GetCheckedTypeValidatorHolder$WeakSetValidator[]{futuresGetChecked$GetCheckedTypeValidatorHolder$WeakSetValidator};
        f6727a = new CopyOnWriteArraySet();
    }

    public static FuturesGetChecked$GetCheckedTypeValidatorHolder$WeakSetValidator valueOf(String str) {
        return (FuturesGetChecked$GetCheckedTypeValidatorHolder$WeakSetValidator) Enum.valueOf(FuturesGetChecked$GetCheckedTypeValidatorHolder$WeakSetValidator.class, str);
    }

    public static FuturesGetChecked$GetCheckedTypeValidatorHolder$WeakSetValidator[] values() {
        return (FuturesGetChecked$GetCheckedTypeValidatorHolder$WeakSetValidator[]) f6728b.clone();
    }

    public void validateClass(Class<? extends Exception> cls) {
        CopyOnWriteArraySet copyOnWriteArraySet = f6727a;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            if (cls.equals(((WeakReference) it.next()).get())) {
                return;
            }
        }
        j7 j7Var = y.f6774a;
        boolean z10 = true;
        com.google.common.base.y.i(!RuntimeException.class.isAssignableFrom(cls), "Futures.getChecked exception type (%s) must not be a RuntimeException", cls);
        try {
            y.a(cls, new Exception());
        } catch (Throwable unused) {
            z10 = false;
        }
        com.google.common.base.y.i(z10, "Futures.getChecked exception type (%s) must be an accessible class with an accessible constructor whose parameters (if any) must be of type String and/or Throwable", cls);
        if (copyOnWriteArraySet.size() > 1000) {
            copyOnWriteArraySet.clear();
        }
        copyOnWriteArraySet.add(new WeakReference(cls));
    }
}
