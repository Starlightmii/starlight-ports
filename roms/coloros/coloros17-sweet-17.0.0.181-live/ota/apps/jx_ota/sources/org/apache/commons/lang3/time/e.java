package org.apache.commons.lang3.time;

import java.text.DateFormat;
import java.text.Format;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.Objects;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import org.apache.commons.lang3.ObjectUtils$Null;

/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ConcurrentHashMap f12435b = new ConcurrentHashMap(7);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f12436a = new ConcurrentHashMap(7);

    public final Format a(final Integer num, final Integer num2, TimeZone timeZone, Locale locale) {
        Locale localeA = org.apache.commons.lang3.m.a(locale);
        final Locale localeA2 = org.apache.commons.lang3.m.a(localeA);
        return b((String) f12435b.computeIfAbsent(new c(num, num2, localeA2), new Function() { // from class: org.apache.commons.lang3.time.a
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                DateFormat dateInstance;
                Integer num3 = num;
                Integer num4 = num2;
                Locale locale2 = localeA2;
                try {
                    if (num3 == null) {
                        dateInstance = DateFormat.getTimeInstance(num4.intValue(), locale2);
                    } else {
                        dateInstance = num4 == null ? DateFormat.getDateInstance(num3.intValue(), locale2) : DateFormat.getDateTimeInstance(num3.intValue(), num4.intValue(), locale2);
                    }
                    return ((SimpleDateFormat) dateInstance).toPattern();
                } catch (ClassCastException unused) {
                    throw new IllegalArgumentException("No date time pattern for locale: " + locale2);
                }
            }
        }), timeZone, localeA);
    }

    public final Format b(final String str, final TimeZone timeZone, Locale locale) {
        Objects.requireNonNull(str, "pattern");
        int i9 = i0.f12449a;
        ObjectUtils$Null objectUtils$Null = org.apache.commons.lang3.n.f12371a;
        if (timeZone == null) {
            timeZone = TimeZone.getDefault();
        }
        final Locale localeA = org.apache.commons.lang3.m.a(locale);
        return (Format) this.f12436a.computeIfAbsent(new c(str, timeZone, localeA), new Function() { // from class: org.apache.commons.lang3.time.b
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                this.f12423a.getClass();
                return new FastDateFormat(str, timeZone, localeA);
            }
        });
    }
}
