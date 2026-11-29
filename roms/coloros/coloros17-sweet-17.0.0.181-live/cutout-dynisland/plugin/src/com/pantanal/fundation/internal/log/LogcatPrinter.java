package com.pantanal.fundation.internal.log;

import com.oplus.pantanal.log.printer.EncryptConfig;
import com.oplus.pantanal.log.printer.IPrinter;
import com.oplus.pantanal.log.printer.PrinterConfig;
import com.oplus.utrace.sdk.ULog;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class LogcatPrinter implements IPrinter {
    private PrinterConfig logConfig;

    public LogcatPrinter(PrinterConfig logConfig) {
        Intrinsics.checkNotNullParameter(logConfig, "logConfig");
        this.logConfig = logConfig;
    }

    @Override // com.oplus.pantanal.log.printer.IPrinter
    public void appendCurTraceElementToNxtLine(StringBuilder sb, int i, StackTraceElement stackTraceElement) {
        IPrinter.DefaultImpls.appendCurTraceElementToNxtLine(this, sb, i, stackTraceElement);
    }

    @Override // com.oplus.pantanal.log.printer.IPrinter
    public void doPrint(int i, String tag, String msg, Throwable th) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (th == null) {
            ULog.println(i, tag, msg);
            return;
        }
        if (i == 2) {
            ULog.v(tag, msg, th);
            return;
        }
        if (i == 3) {
            ULog.d(tag, msg, th);
            return;
        }
        if (i == 4) {
            ULog.i(tag, msg, th);
            return;
        }
        if (i == 5) {
            ULog.w(tag, msg, th);
        } else if (i != 6) {
            ULog.i("olog", "log level not match.");
        } else {
            ULog.e(tag, msg, th);
        }
    }

    @Override // com.oplus.pantanal.log.printer.IPrinter
    public String formatClassNameAndMethodName() {
        return IPrinter.DefaultImpls.formatClassNameAndMethodName(this);
    }

    @Override // com.oplus.pantanal.log.printer.IPrinter
    public String formatThreadInfo() {
        return IPrinter.DefaultImpls.formatThreadInfo(this);
    }

    @Override // com.oplus.pantanal.log.printer.IPrinter
    public String fortmatFileNameAndLineNumber() {
        return IPrinter.DefaultImpls.fortmatFileNameAndLineNumber(this);
    }

    @Override // com.oplus.pantanal.log.printer.IPrinter
    public String genEncryptedMsgViaRsa(String str, EncryptConfig encryptConfig) {
        return IPrinter.DefaultImpls.genEncryptedMsgViaRsa(this, str, encryptConfig);
    }

    @Override // com.oplus.pantanal.log.printer.IPrinter
    public PrinterConfig getLogConfig() {
        return this.logConfig;
    }

    @Override // com.oplus.pantanal.log.printer.IPrinter
    public StringBuilder handleLongMsg(StringBuilder sb, PrinterConfig printerConfig) {
        return IPrinter.DefaultImpls.handleLongMsg(this, sb, printerConfig);
    }

    @Override // com.oplus.pantanal.log.printer.IPrinter
    public StringBuilder handleLongMsgV2(StringBuilder sb, PrinterConfig printerConfig) {
        return IPrinter.DefaultImpls.handleLongMsgV2(this, sb, printerConfig);
    }

    @Override // com.oplus.pantanal.log.printer.IPrinter
    public String handleOriginMsg(String str, boolean z) {
        return IPrinter.DefaultImpls.handleOriginMsg(this, str, z);
    }

    @Override // com.oplus.pantanal.log.printer.IPrinter
    public String handleSensitiveMsg(String str) {
        return IPrinter.DefaultImpls.handleSensitiveMsg(this, str);
    }

    @Override // com.oplus.pantanal.log.printer.IPrinter
    public String handleTag(String str, PrinterConfig printerConfig) {
        return IPrinter.DefaultImpls.handleTag(this, str, printerConfig);
    }

    @Override // com.oplus.pantanal.log.printer.IPrinter
    public void println(int i, String str, String str2, boolean z, String str3, boolean z2, int i2, boolean z3, Throwable th) {
        IPrinter.DefaultImpls.println(this, i, str, str2, z, str3, z2, i2, z3, th);
    }

    @Override // com.oplus.pantanal.log.printer.IPrinter
    public void setLogConfig(PrinterConfig printerConfig) {
        Intrinsics.checkNotNullParameter(printerConfig, "<set-?>");
        this.logConfig = printerConfig;
    }

    @Override // com.oplus.pantanal.log.printer.IPrinter
    public boolean shouldPrint(int i, String str, String str2) {
        return IPrinter.DefaultImpls.shouldPrint(this, i, str, str2);
    }
}
