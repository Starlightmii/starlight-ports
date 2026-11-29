package org.apache.commons.compress.harmony.unpack200.bytecode;

import java.io.DataOutputStream;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class BCIRenumberedAttribute extends Attribute {
    protected boolean renumbered;

    public BCIRenumberedAttribute(CPUTF8 cputf8) {
        super(cputf8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$renumber$0(List list, int[] iArr, int i7) {
        return ((Integer) list.get(iArr[i7])).intValue();
    }

    @Override // org.apache.commons.compress.harmony.unpack200.bytecode.Attribute
    public abstract int getLength();

    public abstract int[] getStartPCs();

    @Override // org.apache.commons.compress.harmony.unpack200.bytecode.Attribute
    public boolean hasBCIRenumbering() {
        return true;
    }

    public void renumber(List<Integer> list) {
        if (this.renumbered) {
            throw new Error("Trying to renumber a line number table that has already been renumbered");
        }
        this.renumbered = true;
        int[] startPCs = getStartPCs();
        Arrays.setAll(startPCs, new org.apache.commons.compress.harmony.unpack200.a(1, list, startPCs));
    }

    @Override // org.apache.commons.compress.harmony.unpack200.bytecode.ClassFileEntry
    public abstract String toString();

    @Override // org.apache.commons.compress.harmony.unpack200.bytecode.Attribute
    public abstract void writeBody(DataOutputStream dataOutputStream);
}
