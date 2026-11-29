package org.apache.commons.compress.harmony.pack200;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public class CPInt extends CPConstant<CPInt> {
    private final int theInt;

    public CPInt(int i) {
        this.theInt = i;
    }

    @Override // java.lang.Comparable
    public int compareTo(CPInt cPInt) {
        return Integer.compare(this.theInt, cPInt.theInt);
    }

    public int getInt() {
        return this.theInt;
    }
}
