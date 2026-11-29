package org.apache.commons.compress.harmony.pack200;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public class CPDouble extends CPConstant<CPDouble> {
    private final double theDouble;

    public CPDouble(double d) {
        this.theDouble = d;
    }

    @Override // java.lang.Comparable
    public int compareTo(CPDouble cPDouble) {
        return Double.compare(this.theDouble, cPDouble.theDouble);
    }

    public double getDouble() {
        return this.theDouble;
    }
}
