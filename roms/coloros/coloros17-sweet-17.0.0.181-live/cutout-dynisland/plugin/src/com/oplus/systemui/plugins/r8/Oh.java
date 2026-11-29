package com.oplus.systemui.plugins.r8;

import com.oplus.pantanal.log.common.ILog;
import com.oplus.pantanal.log.printer.EncryptConfig;
import com.oplus.pantanal.log.printer.EncryptType;
import com.oplus.pantanal.log.printer.IPrinter;
import com.oplus.pantanal.log.printer.PrinterConfig;
import com.pantanal.fundation.internal.log.LogcatPrinter;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class Oh implements ILog {
    public static final Oh b = new Oh();
    public static final com.oplus.systemui.plugins.baseservice.common.d c;
    public static final LogcatPrinter d;
    public static String e = null;
    public static String f = null;
    public static volatile String g = "";
    public static String h = null;
    public static String i = null;
    public static String j = "";

    static {
        LogcatPrinter logcatPrinter = new LogcatPrinter(PrinterConfig.Builder.maxTotalMsgLen$default(PrinterConfig.Builder.maxMsgLen$default(new PrinterConfig.Builder().logFloorLevel(3).logMsgSuffix("").logTagPrefix("PantaCard").logClassName("PantaLog").printFileNameAndLineNumber(false).msgEncryptType(Intrinsics.areEqual("release", g) ? EncryptType.BASE64 : EncryptType.NONE), 1000, false, 2, null), 500000, false, 2, null).msgEncryptConfig(Intrinsics.areEqual("release", g) ? new EncryptConfig("xxx", "yyy", "#", true, null, null, 48, null) : null).build());
        d = logcatPrinter;
        com.oplus.systemui.plugins.baseservice.common.d dVar = new com.oplus.systemui.plugins.baseservice.common.d(1);
        CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
        dVar.c = copyOnWriteArraySet;
        c = dVar;
        IPrinter[] elements = {logcatPrinter};
        Intrinsics.checkNotNullParameter(elements, "printers");
        Intrinsics.checkNotNullParameter(copyOnWriteArraySet, "<this>");
        Intrinsics.checkNotNullParameter(elements, "elements");
        copyOnWriteArraySet.addAll(AbstractC0423o8.b(elements));
    }

    public static String a() {
        String str;
        String str2 = e;
        if ((str2 == null || str2.length() == 0) && ((str = j) == null || str.length() == 0)) {
            return "[sdk:v" + h + "-" + i + "]";
        }
        String str3 = e;
        if (str3 == null || str3.length() == 0) {
            return com.heytap.log.a.j(AbstractC0517rj.m("[sdk:v", h, "-", i, ",app:v"), j, "]");
        }
        String str4 = h;
        String str5 = i;
        String str6 = e;
        String str7 = f;
        String str8 = j;
        StringBuilder sbM = AbstractC0517rj.m("[sdk:v", str4, "-", str5, ",seed-plugin:v");
        com.heytap.log.a.z(sbM, str6, "-", str7, ",app:v");
        return com.heytap.log.a.j(sbM, str8, "]");
    }

    @Override // com.oplus.pantanal.log.common.ILog
    public final void d(String tag, String msg, boolean z, String sensitiveMsg, boolean z2, int i2, boolean z3, Throwable th) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(sensitiveMsg, "sensitiveMsg");
        c.d(tag, msg, z, sensitiveMsg, z2, i2, z3, th);
    }

    @Override // com.oplus.pantanal.log.common.ILog
    public final void e(String tag, String msg, boolean z, String sensitiveMsg, boolean z2, int i2, boolean z3, Throwable th) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(sensitiveMsg, "sensitiveMsg");
        c.e(tag, msg, z, sensitiveMsg, z2, i2, z3, th);
    }

    @Override // com.oplus.pantanal.log.common.ILog
    public final void i(String tag, String msg, boolean z, String sensitiveMsg, boolean z2, int i2, boolean z3, Throwable th) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(sensitiveMsg, "sensitiveMsg");
        c.i(tag, msg, z, sensitiveMsg, z2, i2, z3, th);
    }

    @Override // com.oplus.pantanal.log.common.ILog
    public final void v(String tag, String msg, boolean z, String sensitiveMsg, boolean z2, int i2, boolean z3, Throwable th) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(sensitiveMsg, "sensitiveMsg");
        c.v(tag, msg, z, sensitiveMsg, z2, i2, z3, th);
    }

    @Override // com.oplus.pantanal.log.common.ILog
    public final void w(String tag, String msg, boolean z, String sensitiveMsg, boolean z2, int i2, boolean z3, Throwable th) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(sensitiveMsg, "sensitiveMsg");
        c.w(tag, msg, z, sensitiveMsg, z2, i2, z3, th);
    }
}
