package com.oplus.pantanal.log.printer;

import android.util.Log;
import com.heytap.log.a;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* JADX INFO: loaded from: classes.dex */
public interface IPrinter {

    public static final class DefaultImpls {
        public static void appendCurTraceElementToNxtLine(IPrinter iPrinter, StringBuilder sb, int i, StackTraceElement stackTraceElement) {
            Intrinsics.checkNotNullParameter(sb, "sb");
            if (stackTraceElement == null || i <= 0) {
                return;
            }
            StringBuilder sb2 = new StringBuilder("|");
            for (int i2 = 0; i2 < i; i2++) {
                sb2.append("__");
            }
            sb.append("\n");
            sb.append((CharSequence) sb2);
            sb.append(stackTraceElement.toString());
        }

        public static void doPrint(IPrinter iPrinter, int i, String tag, String msg, Throwable th) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(msg, "msg");
        }

        private static StackTraceElement findTargetTraceElement(IPrinter iPrinter) {
            StackTraceElement[] stackTraceElements = Thread.currentThread().getStackTrace();
            Intrinsics.checkNotNullExpressionValue(stackTraceElements, "stackTraceElements");
            int length = stackTraceElements.length;
            int i = 0;
            int i2 = -1;
            int i3 = 0;
            while (i < length) {
                int i4 = i3 + 1;
                String className = stackTraceElements[i].getClassName();
                Intrinsics.checkNotNullExpressionValue(className, "element.className");
                if (StringsKt__StringsJVMKt.endsWith$default(className, iPrinter.getLogConfig().getLogClassName$OLog_release(), false, 2, null)) {
                    i2 = i3 + 2;
                }
                i++;
                i3 = i4;
            }
            if (i2 == -1 || i2 >= stackTraceElements.length) {
                return null;
            }
            return stackTraceElements[i2];
        }

        public static String formatClassNameAndMethodName(IPrinter iPrinter) {
            StackTraceElement stackTraceElementFindTargetTraceElement = findTargetTraceElement(iPrinter);
            return stackTraceElementFindTargetTraceElement == null ? "" : a.g(stackTraceElementFindTargetTraceElement.getClassName(), ".", stackTraceElementFindTargetTraceElement.getMethodName());
        }

        public static String formatThreadInfo(IPrinter iPrinter) {
            return a.C("t(", Thread.currentThread().getName(), ")");
        }

        public static String fortmatFileNameAndLineNumber(IPrinter iPrinter) {
            StackTraceElement stackTraceElementFindTargetTraceElement = findTargetTraceElement(iPrinter);
            if (stackTraceElementFindTargetTraceElement == null) {
                return "";
            }
            return "(" + stackTraceElementFindTargetTraceElement.getFileName() + ":" + stackTraceElementFindTargetTraceElement.getLineNumber() + ")";
        }

        public static String genEncryptedMsgViaRsa(IPrinter iPrinter, String sensitiveMsg, EncryptConfig encryptConfig) {
            Intrinsics.checkNotNullParameter(sensitiveMsg, "sensitiveMsg");
            if ((encryptConfig != null ? encryptConfig.getRsaTransformation() : null) == null || encryptConfig.getRsaPubKeyString() == null) {
                Log.w("OLog", "rsaPubKeyString or rsaTransformation is null.");
                return sensitiveMsg;
            }
            String rsaPubKeyString = encryptConfig.getRsaPubKeyString();
            Intrinsics.checkNotNull(rsaPubKeyString);
            String rsaTransformation = encryptConfig.getRsaTransformation();
            Intrinsics.checkNotNull(rsaTransformation);
            return EncryptUtilsKt.encryptedMsgViaRsa(sensitiveMsg, rsaPubKeyString, rsaTransformation);
        }

        public static StringBuilder handleLongMsg(IPrinter iPrinter, StringBuilder input, PrinterConfig logConfig) {
            Intrinsics.checkNotNullParameter(input, "input");
            Intrinsics.checkNotNullParameter(logConfig, "logConfig");
            if (input.length() <= logConfig.getMaxMsgLen$OLog_release()) {
                return input;
            }
            StringBuilder sb = new StringBuilder((input.length() / logConfig.getMaxMsgLen$OLog_release()) + input.length() + 1);
            int maxMsgLen$OLog_release = 0;
            while (maxMsgLen$OLog_release < input.length()) {
                int maxMsgLen$OLog_release2 = logConfig.getMaxMsgLen$OLog_release();
                int length = input.length() - maxMsgLen$OLog_release;
                if (maxMsgLen$OLog_release2 > length) {
                    maxMsgLen$OLog_release2 = length;
                }
                sb.append((CharSequence) input, maxMsgLen$OLog_release, maxMsgLen$OLog_release2 + maxMsgLen$OLog_release);
                maxMsgLen$OLog_release += logConfig.getMaxMsgLen$OLog_release();
                if (maxMsgLen$OLog_release < input.length()) {
                    sb.append("\n");
                }
            }
            return sb;
        }

        public static StringBuilder handleLongMsgV2(IPrinter iPrinter, StringBuilder input, PrinterConfig logConfig) {
            int length;
            Intrinsics.checkNotNullParameter(input, "input");
            Intrinsics.checkNotNullParameter(logConfig, "logConfig");
            int maxTotalMsgLen$OLog_release = logConfig.getMaxTotalMsgLen$OLog_release();
            int maxMsgLen$OLog_release = logConfig.getMaxMsgLen$OLog_release();
            if (input.length() <= maxMsgLen$OLog_release) {
                if (input.length() > maxTotalMsgLen$OLog_release) {
                    int length2 = input.length();
                    input.delete(maxTotalMsgLen$OLog_release, input.length());
                    input.append("\n...[DROPPED " + (length2 - maxTotalMsgLen$OLog_release) + " CHARS]");
                }
                return input;
            }
            boolean z = true;
            StringBuilder sb = new StringBuilder((input.length() / maxMsgLen$OLog_release) + input.length() + 1);
            int i = 0;
            while (true) {
                if (i >= input.length()) {
                    z = false;
                    break;
                }
                int length3 = input.length() - i;
                if (maxMsgLen$OLog_release <= length3) {
                    length3 = maxMsgLen$OLog_release;
                }
                int i2 = length3 + i;
                if (i2 > maxTotalMsgLen$OLog_release) {
                    int i3 = maxTotalMsgLen$OLog_release - i;
                    if (i3 <= 0) {
                        break;
                    }
                    int i4 = i3 + i;
                    sb.append((CharSequence) input, i, i4);
                    i = i4;
                    break;
                }
                sb.append((CharSequence) input, i, i2);
                if (i2 < input.length() && i2 < maxTotalMsgLen$OLog_release) {
                    sb.append("\n");
                }
                i = i2;
            }
            if ((z || i < input.length()) && (length = input.length() - i) > 0) {
                sb.append("\n...[DROPPED " + length + " CHARS]");
            }
            return sb;
        }

        private static String handleMsg(IPrinter iPrinter, String str, boolean z, String str2, boolean z2, int i, boolean z3) {
            StringBuilder sb = new StringBuilder();
            if (z2) {
                sb.append(iPrinter.formatThreadInfo());
            }
            String strHandleOriginMsg = iPrinter.handleOriginMsg(str, z);
            sb.append(" ");
            sb.append(strHandleOriginMsg);
            String strHandleSensitiveMsg = iPrinter.handleSensitiveMsg(str2);
            if (str2.length() > 0) {
                sb.append(",");
                sb.append(strHandleSensitiveMsg);
            }
            sb.append(iPrinter.getLogConfig().getLogMsgSuffix$OLog_release());
            if (z3) {
                sb.append(" at ");
                sb.append(iPrinter.formatClassNameAndMethodName());
            }
            if (iPrinter.getLogConfig().getPrintFileNameAndLineNumber$OLog_release()) {
                sb.append(iPrinter.fortmatFileNameAndLineNumber());
            }
            StringBuilder sbHandleLongMsgV2 = iPrinter.handleLongMsgV2(sb, iPrinter.getLogConfig());
            handleStackTrace(iPrinter, sbHandleLongMsgV2, i);
            String string = sbHandleLongMsgV2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "sb.toString()");
            return string;
        }

        public static String handleOriginMsg(IPrinter iPrinter, String msg, boolean z) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            return msg;
        }

        public static String handleSensitiveMsg(IPrinter iPrinter, String sensitiveMsg) {
            Intrinsics.checkNotNullParameter(sensitiveMsg, "sensitiveMsg");
            int i = WhenMappings.$EnumSwitchMapping$0[iPrinter.getLogConfig().getEncryptType$OLog_release().ordinal()];
            if (i != 2) {
                return i != 3 ? sensitiveMsg : iPrinter.genEncryptedMsgViaRsa(sensitiveMsg, iPrinter.getLogConfig().getEncryptConfig$OLog_release());
            }
            return EncryptUtilsKt.encodeToBase64String(sensitiveMsg, iPrinter.getLogConfig().getEncryptConfig$OLog_release());
        }

        private static void handleStackTrace(IPrinter iPrinter, StringBuilder sb, int i) {
            if (i == 1) {
                return;
            }
            StackTraceElement[] stackTraceElements = Thread.currentThread().getStackTrace();
            Intrinsics.checkNotNullExpressionValue(stackTraceElements, "stackTraceElements");
            int length = stackTraceElements.length;
            int i2 = 0;
            int i3 = -1;
            int i4 = 0;
            while (i2 < length) {
                int i5 = i4 + 1;
                String className = stackTraceElements[i2].getClassName();
                Intrinsics.checkNotNullExpressionValue(className, "element.className");
                if (StringsKt__StringsJVMKt.endsWith$default(className, iPrinter.getLogConfig().getLogClassName$OLog_release(), false, 2, null)) {
                    i3 = i4 + 3;
                }
                i2++;
                i4 = i5;
            }
            int i6 = 1;
            while (i > 1 && i3 != -1 && i3 < stackTraceElements.length) {
                iPrinter.appendCurTraceElementToNxtLine(sb, i6, stackTraceElements[i3]);
                i3++;
                i6++;
                i--;
            }
        }

        public static String handleTag(IPrinter iPrinter, String tag, PrinterConfig logConfig) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(logConfig, "logConfig");
            String logTagPrefix$OLog_release = logConfig.getLogTagPrefix$OLog_release();
            if (logConfig.getLogTagSecondaryPrefix$OLog_release().length() > 0) {
                logTagPrefix$OLog_release = a.g(logTagPrefix$OLog_release, ".", logConfig.getLogTagSecondaryPrefix$OLog_release());
            }
            String strG = a.g(logTagPrefix$OLog_release, ".", tag);
            if (strG.length() < logConfig.getMaxTagLen$OLog_release()) {
                return strG;
            }
            String strSubstring = strG.substring(0, logConfig.getMaxTagLen$OLog_release());
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            return strSubstring;
        }

        public static void println(IPrinter iPrinter, int i, String tag, String msg, boolean z, String sensitiveMsg, boolean z2, int i2, boolean z3, Throwable th) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(msg, "msg");
            Intrinsics.checkNotNullParameter(sensitiveMsg, "sensitiveMsg");
            if (iPrinter.shouldPrint(i, tag, msg)) {
                iPrinter.doPrint(i, iPrinter.handleTag(tag, iPrinter.getLogConfig()), handleMsg(iPrinter, msg, z, sensitiveMsg, z2, i2, z3), th);
            }
        }

        public static boolean shouldPrint(IPrinter iPrinter, int i, String tag, String msg) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(msg, "msg");
            if (i < iPrinter.getLogConfig().getLogFloorLevel$OLog_release()) {
                return false;
            }
            if (iPrinter.getLogConfig().getLogTagWhiteSet$OLog_release().isEmpty()) {
                return !iPrinter.getLogConfig().getLogTagBlackSet$OLog_release().contains(tag);
            }
            if (iPrinter.getLogConfig().getLogTagWhiteSet$OLog_release().contains(tag)) {
                return true;
            }
            Log.i("OLog", "shouldPrint return false,tag:" + tag + " not in tagWhiteSet" + iPrinter.getLogConfig().getLogTagWhiteSet$OLog_release() + ",");
            return false;
        }
    }

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[EncryptType.values().length];
            try {
                iArr[EncryptType.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EncryptType.BASE64.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EncryptType.RSA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    void appendCurTraceElementToNxtLine(StringBuilder sb, int i, StackTraceElement stackTraceElement);

    void doPrint(int i, String str, String str2, Throwable th);

    String formatClassNameAndMethodName();

    String formatThreadInfo();

    String fortmatFileNameAndLineNumber();

    String genEncryptedMsgViaRsa(String str, EncryptConfig encryptConfig);

    PrinterConfig getLogConfig();

    StringBuilder handleLongMsg(StringBuilder sb, PrinterConfig printerConfig);

    StringBuilder handleLongMsgV2(StringBuilder sb, PrinterConfig printerConfig);

    String handleOriginMsg(String str, boolean z);

    String handleSensitiveMsg(String str);

    String handleTag(String str, PrinterConfig printerConfig);

    void println(int i, String str, String str2, boolean z, String str3, boolean z2, int i2, boolean z3, Throwable th);

    void setLogConfig(PrinterConfig printerConfig);

    boolean shouldPrint(int i, String str, String str2);
}
