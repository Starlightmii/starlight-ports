package com.oplus.systemui.plugins.seedling.engine.statemachineengine;

import com.oplus.systemui.plugins.r8.AbstractC0594uc;
import java.util.Locale;
import java.util.Set;
import java.util.function.Function;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: loaded from: classes.dex */
public abstract class D extends com.oplus.systemui.plugins.seedling.engine.utils.c {
    public static final Set j = AbstractC0594uc.E("shallow", "shallowhistory", "shallow-history");
    public static final Set k = AbstractC0594uc.E("deep", "deephistory", "deep-history");
    public final String d;
    public final String e;
    public final String f;
    public final boolean g;
    public final boolean h;
    public q i;

    public D(String name, String source, String target) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(target, "target");
        this.d = source;
        if (name.length() == 0) {
            this.e = source + "-to-" + target + "-" + this.b;
        } else {
            this.e = name;
        }
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) target, "@", 0, false, 6, (Object) null);
        if (iIndexOf$default <= 0) {
            this.f = target;
            this.h = false;
            this.g = false;
            return;
        }
        String strSubstring = target.substring(0, iIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        this.f = strSubstring;
        String strSubstring2 = target.substring(iIndexOf$default + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        String lowerCase = strSubstring2.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (j.contains(lowerCase)) {
            this.g = true;
            this.h = false;
        } else if (k.contains(lowerCase)) {
            this.h = true;
            this.g = false;
        } else {
            this.h = false;
            this.g = false;
        }
    }

    public abstract Function h();

    public abstract com.oplus.systemui.plugins.seedling.engine.taskengine.h i();

    public abstract Set j();
}
