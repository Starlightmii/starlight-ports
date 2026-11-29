package org.apache.commons.compress;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class MemoryLimitException extends IOException {
    private static final long serialVersionUID = 1;
    private final int memoryLimitInKb;
    private final long memoryNeededInKb;

    public MemoryLimitException(long j, int i7) {
        super(buildMessage(j, i7));
        this.memoryNeededInKb = j;
        this.memoryLimitInKb = i7;
    }

    private static String buildMessage(long j, int i7) {
        return j + " kb of memory would be needed; limit was " + i7 + " kb. If the file is not corrupt, consider increasing the memory limit.";
    }

    public int getMemoryLimitInKb() {
        return this.memoryLimitInKb;
    }

    public long getMemoryNeededInKb() {
        return this.memoryNeededInKb;
    }

    public MemoryLimitException(long j, int i7, Exception exc) {
        super(buildMessage(j, i7), exc);
        this.memoryNeededInKb = j;
        this.memoryLimitInKb = i7;
    }
}
