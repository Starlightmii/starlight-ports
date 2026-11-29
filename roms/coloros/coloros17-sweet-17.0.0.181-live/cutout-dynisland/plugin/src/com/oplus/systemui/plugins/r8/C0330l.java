package com.oplus.systemui.plugins.r8;

import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0330l {
    public static void a(int i, int i2, int i3) {
        if (i < 0 || i2 > i3) {
            StringBuilder sbN = com.heytap.log.a.n("startIndex: ", i, i2, ", endIndex: ", ", size: ");
            sbN.append(i3);
            throw new IndexOutOfBoundsException(sbN.toString());
        }
        if (i > i2) {
            throw new IllegalArgumentException(AbstractC0517rj.g(i, i2, "startIndex: ", " > endIndex: "));
        }
    }

    public static void b(int i, int i2) {
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException(AbstractC0517rj.g(i, i2, "index: ", ", size: "));
        }
    }

    public static void c(int i, int i2) {
        if (i < 0 || i > i2) {
            throw new IndexOutOfBoundsException(AbstractC0517rj.g(i, i2, "index: ", ", size: "));
        }
    }

    public static void d(int i, int i2, int i3) {
        if (i < 0 || i2 > i3) {
            StringBuilder sbN = com.heytap.log.a.n("fromIndex: ", i, i2, ", toIndex: ", ", size: ");
            sbN.append(i3);
            throw new IndexOutOfBoundsException(sbN.toString());
        }
        if (i > i2) {
            throw new IllegalArgumentException(AbstractC0517rj.g(i, i2, "fromIndex: ", " > toIndex: "));
        }
    }

    public static int e(int i, int i2) {
        int i3 = i + (i >> 1);
        if (i3 - i2 < 0) {
            i3 = i2;
        }
        if (i3 - 2147483639 <= 0) {
            return i3;
        }
        if (i2 > 2147483639) {
            return IntCompanionObject.MAX_VALUE;
        }
        return 2147483639;
    }
}
