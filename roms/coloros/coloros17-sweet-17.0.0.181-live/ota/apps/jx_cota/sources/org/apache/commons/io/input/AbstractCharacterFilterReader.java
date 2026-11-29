package org.apache.commons.io.input;

import java.io.FilterReader;
import java.io.IOException;
import java.io.Reader;
import java.util.function.IntPredicate;

/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractCharacterFilterReader extends FilterReader {
    protected static final IntPredicate SKIP_NONE = new a();
    private final IntPredicate skip;

    public AbstractCharacterFilterReader(Reader reader) {
        this(reader, SKIP_NONE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$static$0(int i7) {
        return false;
    }

    public boolean filter(int i7) {
        return this.skip.test(i7);
    }

    @Override // java.io.FilterReader, java.io.Reader
    public int read() throws IOException {
        int i7;
        do {
            i7 = ((FilterReader) this).in.read();
            if (i7 == -1) {
                break;
            }
        } while (filter(i7));
        return i7;
    }

    public AbstractCharacterFilterReader(Reader reader, IntPredicate intPredicate) {
        super(reader);
        this.skip = intPredicate == null ? SKIP_NONE : intPredicate;
    }

    @Override // java.io.FilterReader, java.io.Reader
    public int read(char[] cArr, int i7, int i10) throws IOException {
        int i11 = super.read(cArr, i7, i10);
        if (i11 == -1) {
            return -1;
        }
        int i12 = i7 - 1;
        for (int i13 = i7; i13 < i7 + i11; i13++) {
            if (!filter(cArr[i13]) && (i12 = i12 + 1) < i13) {
                cArr[i12] = cArr[i13];
            }
        }
        return (i12 - i7) + 1;
    }
}
