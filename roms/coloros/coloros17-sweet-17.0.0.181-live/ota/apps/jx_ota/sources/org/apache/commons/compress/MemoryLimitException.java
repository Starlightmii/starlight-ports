package org.apache.commons.compress;

/* JADX INFO: loaded from: classes2.dex */
public class MemoryLimitException extends CompressException {
    private static final long serialVersionUID = 1;
    private final int memoryLimitKiB;
    private final long memoryNeededKiB;

    public MemoryLimitException(long j2, int i9) {
        super(String.format("%,d KiB of memory would be needed; limit was %,d KiB. If the file is not corrupt, consider increasing the memory limit.", Long.valueOf(j2), Integer.valueOf(i9)));
        this.memoryNeededKiB = j2;
        this.memoryLimitKiB = i9;
    }

    public int getMemoryLimitInKb() {
        return this.memoryLimitKiB;
    }

    public long getMemoryNeededInKb() {
        return this.memoryNeededKiB;
    }

    @Deprecated
    public MemoryLimitException(long j2, int i9, Exception exc) {
        super(String.format("%,d KiB of memory would be needed; limit was %,d KiB. If the file is not corrupt, consider increasing the memory limit.", Long.valueOf(j2), Integer.valueOf(i9)), exc);
        this.memoryNeededKiB = j2;
        this.memoryLimitKiB = i9;
    }

    public MemoryLimitException(long j2, int i9, Throwable th) {
        super(String.format("%,d KiB of memory would be needed; limit was %,d KiB. If the file is not corrupt, consider increasing the memory limit.", Long.valueOf(j2), Integer.valueOf(i9)), th);
        this.memoryNeededKiB = j2;
        this.memoryLimitKiB = i9;
    }
}
