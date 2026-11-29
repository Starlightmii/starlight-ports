package org.apache.commons.compress.harmony.pack200;

/* JADX INFO: loaded from: classes.dex */
public class CPFloat extends CPConstant<CPFloat> {
    private final float theFloat;

    public CPFloat(float f2) {
        this.theFloat = f2;
    }

    public float getFloat() {
        return this.theFloat;
    }

    @Override // java.lang.Comparable
    public int compareTo(CPFloat cPFloat) {
        return Float.compare(this.theFloat, cPFloat.theFloat);
    }
}
