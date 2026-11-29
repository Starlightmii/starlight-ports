package com.oplus.systemui.plugins.shared.utils;

import com.oplus.systemui.plugins.r8.AbstractC0594uc;
import com.oplus.systemui.plugins.r8.Kf;
import java.util.Set;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {
    public static final Set a = AbstractC0594uc.E(65455, 65470, 65471, 65519);
    public static final Kf b = new Kf(2);

    public static String a(String str) {
        if (str != null && str.length() != 0 && str.length() >= 100) {
            String strTake = StringsKt.take(str, 50);
            int i = 0;
            for (int i2 = 0; i2 < strTake.length(); i2++) {
                if (a.contains(Integer.valueOf(strTake.charAt(i2)))) {
                    i++;
                }
            }
            if (i / strTake.length() >= 0.6f) {
                return strTake;
            }
        }
        return str;
    }
}
