package org.apache.commons.lang3.time;

import java.util.Calendar;
import java.util.Locale;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Calendar f12431a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Locale f12432b;

    static {
        new d(Calendar.getInstance(), Locale.getDefault());
    }

    public d(Calendar calendar, Locale locale) {
        Objects.requireNonNull(calendar, "calendar");
        this.f12431a = calendar;
        Objects.requireNonNull(locale, "locale");
        this.f12432b = locale;
    }
}
