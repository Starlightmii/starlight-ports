package org.apache.commons.compress.utils;

import defpackage.k3;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class ParsingUtils {
    private ParsingUtils() {
    }

    public static int parseIntValue(String str, int i) throws IOException {
        try {
            return Integer.parseInt(str, i);
        } catch (NumberFormatException unused) {
            k3.v(str, "Unable to parse int from string value: ");
            return 0;
        }
    }

    public static long parseLongValue(String str, int i) throws IOException {
        try {
            return Long.parseLong(str, i);
        } catch (NumberFormatException unused) {
            k3.v(str, "Unable to parse long from string value: ");
            return 0L;
        }
    }

    public static int parseIntValue(String str) {
        return parseIntValue(str, 10);
    }

    public static long parseLongValue(String str) {
        return parseLongValue(str, 10);
    }
}
