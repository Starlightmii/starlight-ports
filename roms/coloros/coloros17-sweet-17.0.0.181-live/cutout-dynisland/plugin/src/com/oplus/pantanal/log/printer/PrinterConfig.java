package com.oplus.pantanal.log.printer;

import android.util.Log;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class PrinterConfig {
    private Builder builder;
    private volatile EncryptConfig encryptConfig;
    private volatile EncryptType encryptType;
    private final String logClassName;
    private volatile int logFloorLevel;
    private volatile String logMsgSuffix;
    private final Set<String> logTagBlackSet;
    private String logTagPrefix;
    private String logTagSecondaryPrefix;
    private final Set<String> logTagWhiteSet;
    private int maxMsgLen;
    private int maxTagLen;
    private int maxTotalMsgLen;
    private final boolean printFileNameAndLineNumber;

    public static final class Builder {
        private EncryptConfig encryptConfig;
        private int logLevel = 1;
        private String logTagPrefix = "";
        private String logTagSecondaryPrefix = "";
        private String logMsgSuffix = "";
        private final Set<String> logTagBlackSet = new LinkedHashSet();
        private final Set<String> logTagWhiteSet = new LinkedHashSet();
        private boolean printFileNameAndLineNumber = true;
        private String logClassName = "";
        private EncryptType encryptType = EncryptType.NONE;
        private int maxTagLen = 84;
        private int maxMsgLen = PrinterConfigKt.MSG_LEN_DEFAULT;
        private int maxMsgTotalLen = 10000;

        public static /* synthetic */ Builder maxMsgLen$default(Builder builder, int i, boolean z, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                z = true;
            }
            return builder.maxMsgLen(i, z);
        }

        public static /* synthetic */ Builder maxTotalMsgLen$default(Builder builder, int i, boolean z, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                z = true;
            }
            return builder.maxTotalMsgLen(i, z);
        }

        public final PrinterConfig build() {
            return new PrinterConfig(this);
        }

        public final EncryptConfig getEncryptConfig$OLog_release() {
            return this.encryptConfig;
        }

        public final EncryptType getEncryptType$OLog_release() {
            return this.encryptType;
        }

        public final String getLogClassName$OLog_release() {
            return this.logClassName;
        }

        public final int getLogLevel$OLog_release() {
            return this.logLevel;
        }

        public final String getLogMsgSuffix$OLog_release() {
            return this.logMsgSuffix;
        }

        public final Set<String> getLogTagBlackSet$OLog_release() {
            return this.logTagBlackSet;
        }

        public final String getLogTagPrefix$OLog_release() {
            return this.logTagPrefix;
        }

        public final String getLogTagSecondaryPrefix$OLog_release() {
            return this.logTagSecondaryPrefix;
        }

        public final Set<String> getLogTagWhiteSet$OLog_release() {
            return this.logTagWhiteSet;
        }

        public final int getMaxMsgLen$OLog_release() {
            return this.maxMsgLen;
        }

        public final int getMaxMsgTotalLen$OLog_release() {
            return this.maxMsgTotalLen;
        }

        public final int getMaxTagLen$OLog_release() {
            return this.maxTagLen;
        }

        public final boolean getPrintFileNameAndLineNumber$OLog_release() {
            return this.printFileNameAndLineNumber;
        }

        public final Builder logClassName(String logClassName) {
            Intrinsics.checkNotNullParameter(logClassName, "logClassName");
            this.logClassName = logClassName;
            return this;
        }

        public final Builder logFloorLevel(int i) {
            this.logLevel = i;
            return this;
        }

        public final Builder logMsgSuffix(String logMsgSuffix) {
            Intrinsics.checkNotNullParameter(logMsgSuffix, "logMsgSuffix");
            this.logMsgSuffix = logMsgSuffix;
            return this;
        }

        public final Builder logTagBlackSet(Set<String> tagSet) {
            Intrinsics.checkNotNullParameter(tagSet, "tagSet");
            this.logTagBlackSet.addAll(tagSet);
            return this;
        }

        public final Builder logTagPrefix(String logTagPrefix) {
            Intrinsics.checkNotNullParameter(logTagPrefix, "logTagPrefix");
            this.logTagPrefix = logTagPrefix;
            return this;
        }

        public final Builder logTagSecondaryPrefix(String logTagSecondaryPrefix) {
            Intrinsics.checkNotNullParameter(logTagSecondaryPrefix, "logTagSecondaryPrefix");
            this.logTagSecondaryPrefix = logTagSecondaryPrefix;
            return this;
        }

        public final Builder logTagWhiteSet(Set<String> tagSet) {
            Intrinsics.checkNotNullParameter(tagSet, "tagSet");
            this.logTagWhiteSet.addAll(tagSet);
            return this;
        }

        public final Builder maxMsgLen(int i, boolean z) {
            if (z) {
                if (i <= 100) {
                    this.maxMsgLen = 100;
                    return this;
                }
                if (i >= 4000) {
                    this.maxMsgLen = PrinterConfigKt.MSG_LEN_MAX;
                    return this;
                }
            }
            this.maxMsgLen = i;
            return this;
        }

        public final Builder maxTagLen(int i) {
            if (i <= 10) {
                this.maxTagLen = 10;
                return this;
            }
            if (i >= 99) {
                this.maxTagLen = 99;
                return this;
            }
            this.maxTagLen = i;
            return this;
        }

        public final Builder maxTotalMsgLen(int i, boolean z) {
            int i2;
            if (!z || i >= (i2 = this.maxMsgLen)) {
                this.maxMsgTotalLen = i;
                return this;
            }
            this.maxMsgTotalLen = i2;
            return this;
        }

        public final Builder msgEncryptConfig(EncryptConfig encryptConfig) {
            this.encryptConfig = encryptConfig;
            return this;
        }

        public final Builder msgEncryptType(EncryptType encryptType) {
            Intrinsics.checkNotNullParameter(encryptType, "encryptType");
            this.encryptType = encryptType;
            return this;
        }

        public final Builder printFileNameAndLineNumber(boolean z) {
            this.printFileNameAndLineNumber = z;
            return this;
        }

        public final void setEncryptConfig$OLog_release(EncryptConfig encryptConfig) {
            this.encryptConfig = encryptConfig;
        }

        public final void setEncryptType$OLog_release(EncryptType encryptType) {
            Intrinsics.checkNotNullParameter(encryptType, "<set-?>");
            this.encryptType = encryptType;
        }

        public final void setLogClassName$OLog_release(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.logClassName = str;
        }

        public final void setLogLevel$OLog_release(int i) {
            this.logLevel = i;
        }

        public final void setLogMsgSuffix$OLog_release(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.logMsgSuffix = str;
        }

        public final void setLogTagPrefix$OLog_release(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.logTagPrefix = str;
        }

        public final void setLogTagSecondaryPrefix$OLog_release(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.logTagSecondaryPrefix = str;
        }

        public final void setMaxMsgLen$OLog_release(int i) {
            this.maxMsgLen = i;
        }

        public final void setMaxMsgTotalLen$OLog_release(int i) {
            this.maxMsgTotalLen = i;
        }

        public final void setMaxTagLen$OLog_release(int i) {
            this.maxTagLen = i;
        }

        public final void setPrintFileNameAndLineNumber$OLog_release(boolean z) {
            this.printFileNameAndLineNumber = z;
        }
    }

    public PrinterConfig(Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.builder = builder;
        this.logFloorLevel = builder.getLogLevel$OLog_release();
        this.logTagPrefix = this.builder.getLogTagPrefix$OLog_release();
        this.logTagSecondaryPrefix = this.builder.getLogTagSecondaryPrefix$OLog_release();
        this.logMsgSuffix = this.builder.getLogMsgSuffix$OLog_release();
        this.logTagWhiteSet = this.builder.getLogTagWhiteSet$OLog_release();
        this.logTagBlackSet = this.builder.getLogTagBlackSet$OLog_release();
        this.printFileNameAndLineNumber = this.builder.getPrintFileNameAndLineNumber$OLog_release();
        this.logClassName = this.builder.getLogClassName$OLog_release();
        this.encryptType = this.builder.getEncryptType$OLog_release();
        this.encryptConfig = this.builder.getEncryptConfig$OLog_release();
        this.maxTagLen = this.builder.getMaxTagLen$OLog_release();
        this.maxMsgLen = this.builder.getMaxMsgLen$OLog_release();
        this.maxTotalMsgLen = this.builder.getMaxMsgTotalLen$OLog_release();
    }

    public static /* synthetic */ PrinterConfig copy$default(PrinterConfig printerConfig, Builder builder, int i, Object obj) {
        if ((i & 1) != 0) {
            builder = printerConfig.builder;
        }
        return printerConfig.copy(builder);
    }

    public final void addLogTagToBlackSet(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.logTagBlackSet.add(tag);
    }

    public final void addLogTagToWhiteSet(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.logTagWhiteSet.add(tag);
    }

    public final Builder component1() {
        return this.builder;
    }

    public final PrinterConfig copy(Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        return new PrinterConfig(builder);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PrinterConfig) && Intrinsics.areEqual(this.builder, ((PrinterConfig) obj).builder);
    }

    public final Builder getBuilder() {
        return this.builder;
    }

    public final EncryptConfig getEncryptConfig$OLog_release() {
        return this.encryptConfig;
    }

    public final EncryptType getEncryptType$OLog_release() {
        return this.encryptType;
    }

    public final String getLogClassName$OLog_release() {
        return this.logClassName;
    }

    public final int getLogFloorLevel$OLog_release() {
        return this.logFloorLevel;
    }

    public final String getLogMsgSuffix$OLog_release() {
        return this.logMsgSuffix;
    }

    public final Set<String> getLogTagBlackSet$OLog_release() {
        return this.logTagBlackSet;
    }

    public final String getLogTagPrefix$OLog_release() {
        return this.logTagPrefix;
    }

    public final String getLogTagSecondaryPrefix$OLog_release() {
        return this.logTagSecondaryPrefix;
    }

    public final Set<String> getLogTagWhiteSet$OLog_release() {
        return this.logTagWhiteSet;
    }

    public final int getMaxMsgLen$OLog_release() {
        return this.maxMsgLen;
    }

    public final int getMaxTagLen$OLog_release() {
        return this.maxTagLen;
    }

    public final int getMaxTotalMsgLen$OLog_release() {
        return this.maxTotalMsgLen;
    }

    public final boolean getPrintFileNameAndLineNumber$OLog_release() {
        return this.printFileNameAndLineNumber;
    }

    public int hashCode() {
        return this.builder.hashCode();
    }

    public final void removeTagFromBlackSet(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.logTagBlackSet.remove(tag);
    }

    public final void removeTagFromWhiteSet(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.logTagWhiteSet.remove(tag);
    }

    public final void resetLogFloorLevel(int i) {
        Log.i("OLog", "resetLogFloorLevel from " + this.logFloorLevel + " to " + i);
        this.logFloorLevel = i;
    }

    public final void resetLogMsgSuffix(String logMsgSuffix) {
        Intrinsics.checkNotNullParameter(logMsgSuffix, "logMsgSuffix");
        this.logMsgSuffix = logMsgSuffix;
    }

    public final void resetLogTagPrefix(String newTagPrefix) {
        Intrinsics.checkNotNullParameter(newTagPrefix, "newTagPrefix");
        this.logTagPrefix = newTagPrefix;
    }

    public final void resetLogTagSecondaryPrefix(String logTagSecondaryPrefix) {
        Intrinsics.checkNotNullParameter(logTagSecondaryPrefix, "logTagSecondaryPrefix");
        this.logTagSecondaryPrefix = logTagSecondaryPrefix;
    }

    public final void resetMsgEncryptConfig(EncryptConfig encryptConfig) {
        this.encryptConfig = encryptConfig;
    }

    public final void resetMsgEncryptType(EncryptType encryptType) {
        Intrinsics.checkNotNullParameter(encryptType, "encryptType");
        this.encryptType = encryptType;
    }

    public final void setBuilder(Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "<set-?>");
        this.builder = builder;
    }

    public final void setEncryptConfig$OLog_release(EncryptConfig encryptConfig) {
        this.encryptConfig = encryptConfig;
    }

    public final void setEncryptType$OLog_release(EncryptType encryptType) {
        Intrinsics.checkNotNullParameter(encryptType, "<set-?>");
        this.encryptType = encryptType;
    }

    public final void setLogFloorLevel$OLog_release(int i) {
        this.logFloorLevel = i;
    }

    public final void setLogMsgSuffix$OLog_release(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.logMsgSuffix = str;
    }

    public final void setLogTagPrefix$OLog_release(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.logTagPrefix = str;
    }

    public final void setLogTagSecondaryPrefix$OLog_release(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.logTagSecondaryPrefix = str;
    }

    public final void setMaxMsgLen$OLog_release(int i) {
        this.maxMsgLen = i;
    }

    public final void setMaxTagLen$OLog_release(int i) {
        this.maxTagLen = i;
    }

    public final void setMaxTotalMsgLen$OLog_release(int i) {
        this.maxTotalMsgLen = i;
    }

    public String toString() {
        return "PrinterConfig(builder=" + this.builder + ")";
    }
}
