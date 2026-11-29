package org.apache.commons.lang3.text.translate;

import java.io.IOException;
import java.io.Writer;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class NumericEntityEscaper extends CodePointTranslator {
    private final int above;
    private final int below;
    private final boolean between;

    public NumericEntityEscaper() {
        this(0, Integer.MAX_VALUE, true);
    }

    public static NumericEntityEscaper above(int i7) {
        return outsideOf(0, i7);
    }

    public static NumericEntityEscaper below(int i7) {
        return outsideOf(i7, Integer.MAX_VALUE);
    }

    public static NumericEntityEscaper between(int i7, int i10) {
        return new NumericEntityEscaper(i7, i10, true);
    }

    public static NumericEntityEscaper outsideOf(int i7, int i10) {
        return new NumericEntityEscaper(i7, i10, false);
    }

    @Override // org.apache.commons.lang3.text.translate.CodePointTranslator
    public boolean translate(int i7, Writer writer) throws IOException {
        if (this.between) {
            if (i7 < this.below || i7 > this.above) {
                return false;
            }
        } else if (i7 >= this.below && i7 <= this.above) {
            return false;
        }
        writer.write("&#");
        writer.write(Integer.toString(i7, 10));
        writer.write(59);
        return true;
    }

    private NumericEntityEscaper(int i7, int i10, boolean z10) {
        this.below = i7;
        this.above = i10;
        this.between = z10;
    }
}
