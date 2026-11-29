package org.apache.commons.compress.archivers.sevenz;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class SevenZFileOptions {
    public static final SevenZFileOptions DEFAULT = new SevenZFileOptions(Integer.MAX_VALUE, false, false);
    private final int maxMemoryLimitKb;
    private final boolean tryToRecoverBrokenArchives;
    private final boolean useDefaultNameForUnnamedEntries;

    public static class Builder {
        private int maxMemoryLimitKb = Integer.MAX_VALUE;
        private boolean useDefaultNameForUnnamedEntries = false;
        private boolean tryToRecoverBrokenArchives = false;

        public SevenZFileOptions build() {
            return new SevenZFileOptions(this.maxMemoryLimitKb, this.useDefaultNameForUnnamedEntries, this.tryToRecoverBrokenArchives);
        }

        public Builder withMaxMemoryLimitInKb(int i7) {
            this.maxMemoryLimitKb = i7;
            return this;
        }

        public Builder withTryToRecoverBrokenArchives(boolean z10) {
            this.tryToRecoverBrokenArchives = z10;
            return this;
        }

        public Builder withUseDefaultNameForUnnamedEntries(boolean z10) {
            this.useDefaultNameForUnnamedEntries = z10;
            return this;
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public int getMaxMemoryLimitInKb() {
        return this.maxMemoryLimitKb;
    }

    public boolean getTryToRecoverBrokenArchives() {
        return this.tryToRecoverBrokenArchives;
    }

    public boolean getUseDefaultNameForUnnamedEntries() {
        return this.useDefaultNameForUnnamedEntries;
    }

    private SevenZFileOptions(int i7, boolean z10, boolean z11) {
        this.maxMemoryLimitKb = i7;
        this.useDefaultNameForUnnamedEntries = z10;
        this.tryToRecoverBrokenArchives = z11;
    }
}
