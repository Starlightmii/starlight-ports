package org.apache.commons.lang3.text.translate;

import java.io.Writer;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class CodePointTranslator extends CharSequenceTranslator {
    @Override // org.apache.commons.lang3.text.translate.CharSequenceTranslator
    public final int translate(CharSequence charSequence, int i7, Writer writer) {
        return translate(Character.codePointAt(charSequence, i7), writer) ? 1 : 0;
    }

    public abstract boolean translate(int i7, Writer writer);
}
