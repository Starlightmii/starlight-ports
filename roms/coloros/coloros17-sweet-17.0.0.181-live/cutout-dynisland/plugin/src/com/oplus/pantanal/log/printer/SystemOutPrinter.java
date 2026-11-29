package com.oplus.pantanal.log.printer;

import com.heytap.log.a;
import com.oplus.pantanal.log.common.OLogLevel;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class SystemOutPrinter implements IPrinter {
    private PrinterConfig logConfig;

    public SystemOutPrinter(PrinterConfig logConfig) {
        Intrinsics.checkNotNullParameter(logConfig, "logConfig");
        this.logConfig = logConfig;
    }

    private final String buildMsg(int i, String str, String str2) {
        String str3 = OLogLevel.INSTANCE.getShortLevelName(i) + " " + str + " " + str2;
        Intrinsics.checkNotNullExpressionValue(str3, "builder.toString()");
        return str3;
    }

    @Override // com.oplus.pantanal.log.printer.IPrinter
    public void appendCurTraceElementToNxtLine(StringBuilder sb, int i, StackTraceElement stackTraceElement) {
        IPrinter.DefaultImpls.appendCurTraceElementToNxtLine(this, sb, i, stackTraceElement);
    }

    @Override // com.oplus.pantanal.log.printer.IPrinter
    public void doPrint(int i, String tag, String msg, Throwable th) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        System.out.println((Object) buildMsg(i, tag, msg));
    }

    @Override // com.oplus.pantanal.log.printer.IPrinter
    public String formatClassNameAndMethodName() {
        return IPrinter.DefaultImpls.formatClassNameAndMethodName(this);
    }

    @Override // com.oplus.pantanal.log.printer.IPrinter
    public String formatThreadInfo() {
        return a.C("[t-", Thread.currentThread().getName(), "]");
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
