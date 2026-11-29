package org.apache.commons.compress.utils;

import java.io.IOException;
import okio.a;

/* JADX INFO: loaded from: classes.dex */
public final class ParsingUtils {
    private ParsingUtils() {
    }

    public static int parseIntValue(String str) {
        return parseIntValue(str, 10);
    }

    public static long parseLongValue(String str) {
        return parseLongValue(str, 10);
    }

    public static int parseIntValue(String str, int i7) throws IOException {
        try {
            return Integer.parseInt(str, i7);
        } catch (NumberFormatException unused) {
            throw new IOException(a.k("Unable to parse int from string value: ", str));
        }
    }

    public static long parseLongValue(String str, int i7) throws IOException {
        try {
            return Long.parseLong(str, i7);
        } catch (NumberFormatException unused) {
            throw new IOException(a.k("Unable to parse long from string value: ", str));
        }
    }
}
