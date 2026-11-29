package com.oplus.systemui.plugins.r8;

import android.os.LocaleList;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Re {
    public static LocaleList a(Locale... localeArr) {
        return new LocaleList(localeArr);
    }

    public static LocaleList b() {
        return LocaleList.getAdjustedDefault();
    }

    public static LocaleList c() {
        return LocaleList.getDefault();
    }
}
