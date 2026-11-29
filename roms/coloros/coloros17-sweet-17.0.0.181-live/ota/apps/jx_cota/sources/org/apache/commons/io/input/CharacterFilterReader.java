package org.apache.commons.io.input;

import java.io.Reader;
import java.util.function.IntPredicate;

/* JADX INFO: loaded from: classes.dex */
public class CharacterFilterReader extends AbstractCharacterFilterReader {
    public CharacterFilterReader(Reader reader, final int i7) {
        super(reader, new IntPredicate() { // from class: org.apache.commons.io.input.c
            @Override // java.util.function.IntPredicate
            public final boolean test(int i10) {
                return CharacterFilterReader.lambda$new$0(i7, i10);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$new$0(int i7, int i10) {
        return i10 == i7;
    }

    public CharacterFilterReader(Reader reader, IntPredicate intPredicate) {
        super(reader, intPredicate);
    }
}
