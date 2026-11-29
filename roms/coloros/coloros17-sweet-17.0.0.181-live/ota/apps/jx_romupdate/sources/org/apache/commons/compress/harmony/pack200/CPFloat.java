package org.apache.commons.compress.harmony.pack200;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public class CPFloat extends CPConstant<CPFloat> {
    private final float theFloat;

    public CPFloat(float f) {
        this.theFloat = f;
    }

    @Override // java.lang.Comparable
    public int compareTo(CPFloat cPFloat) {
        return Float.compare(this.theFloat, cPFloat.theFloat);
    }

    public float getFloat() {
        return this.theFloat;
    }
}
