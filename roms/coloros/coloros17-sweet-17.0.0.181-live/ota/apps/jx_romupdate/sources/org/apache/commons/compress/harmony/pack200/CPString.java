package org.apache.commons.compress.harmony.pack200;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public class CPString extends CPConstant<CPString> {
    private final String string;
    private final CPUTF8 utf8;

    public CPString(CPUTF8 cputf8) {
        this.utf8 = cputf8;
        this.string = cputf8.getUnderlyingString();
    }

    @Override // java.lang.Comparable
    public int compareTo(CPString cPString) {
        return this.string.compareTo(cPString.string);
    }

    public int getIndexInCpUtf8() {
        return this.utf8.getIndex();
    }

    public String toString() {
        return this.string;
    }
}
