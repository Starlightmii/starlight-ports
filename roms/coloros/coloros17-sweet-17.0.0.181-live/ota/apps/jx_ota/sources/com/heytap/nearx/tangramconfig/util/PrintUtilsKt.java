package com.heytap.nearx.tangramconfig.util;

import com.heytap.nearx.tangramconfig.BuildConfig;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.text.Regex;
import kotlin.text.h;
import kotlin.text.k;
import kotlin.text.o;
import kotlin.text.v;
import sf.b;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u001a%\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u00012\u0012\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003\"\u00020\u0004¢\u0006\u0002\u0010\u0005\u001a'\u0010\u0006\u001a\u00020\u0001*\u0004\u0018\u00010\u00072\u0014\b\u0002\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003\"\u00020\u0004¢\u0006\u0002\u0010\b\u001a'\u0010\t\u001a\u00020\u0001*\u0004\u0018\u00010\u00072\u0014\b\u0002\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003\"\u00020\u0004¢\u0006\u0002\u0010\b\u001a'\u0010\n\u001a\u00020\u0001*\u0004\u0018\u00010\u00072\u0014\b\u0002\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003\"\u00020\u0004¢\u0006\u0002\u0010\b¨\u0006\u000b"}, d2 = {"desensitize", "", "patterns", "", "Lkotlin/text/Regex;", "(Ljava/lang/String;[Lkotlin/text/Regex;)Ljava/lang/String;", "printDesensitize", "", "(Ljava/lang/Object;[Lkotlin/text/Regex;)Ljava/lang/String;", "printHostDesensitize", "printUrlDesensitize", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class PrintUtilsKt {
    public static final String desensitize(String str, Regex... patterns) {
        j.g(patterns, "patterns");
        if (str == null || o.h0(str)) {
            return "";
        }
        for (Regex regex : patterns) {
            str = regex.replace(str, new b() { // from class: com.heytap.nearx.tangramconfig.util.PrintUtilsKt$desensitize$1$1
                @Override // sf.b
                public final CharSequence invoke(h it) {
                    j.g(it, "it");
                    String strGroup = ((k) it).f10974a.group();
                    j.f(strGroup, "group(...)");
                    return v.Q(strGroup.length(), "*");
                }
            });
        }
        return str;
    }

    public static final String printDesensitize(Object obj, Regex... patterns) {
        j.g(patterns, "patterns");
        return obj == null ? "" : desensitize(obj.toString(), (Regex[]) Arrays.copyOf(patterns, patterns.length));
    }

    public static /* synthetic */ String printDesensitize$default(Object obj, Regex[] regexArr, int i9, Object obj2) {
        if ((i9 & 1) != 0) {
            PrintUtils.Companion companion = PrintUtils.INSTANCE;
            regexArr = new Regex[]{companion.getOS_VERSION(), companion.getOS_VERSION_JSON(), companion.getOTA_VERSION(), companion.getOTA_VERSION_JSON(), companion.getURL_DOMAIN()};
        }
        return printDesensitize(obj, regexArr);
    }

    public static final String printHostDesensitize(Object obj, Regex... patterns) {
        j.g(patterns, "patterns");
        return printDesensitize(obj, (Regex[]) Arrays.copyOf(patterns, patterns.length));
    }

    public static /* synthetic */ String printHostDesensitize$default(Object obj, Regex[] regexArr, int i9, Object obj2) {
        if ((i9 & 1) != 0) {
            regexArr = new Regex[]{PrintUtils.INSTANCE.getHOST_HTTP()};
        }
        return printHostDesensitize(obj, regexArr);
    }

    public static final String printUrlDesensitize(Object obj, Regex... patterns) {
        j.g(patterns, "patterns");
        return printDesensitize(obj, (Regex[]) Arrays.copyOf(patterns, patterns.length));
    }

    public static /* synthetic */ String printUrlDesensitize$default(Object obj, Regex[] regexArr, int i9, Object obj2) {
        if ((i9 & 1) != 0) {
            regexArr = new Regex[]{PrintUtils.INSTANCE.getURL_DOMAIN()};
        }
        return printUrlDesensitize(obj, regexArr);
    }
}
