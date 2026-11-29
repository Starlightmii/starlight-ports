package org.apache.commons.compress.harmony.unpack200.bytecode;

import defpackage.k3;
import defpackage.x3;
import java.io.DataOutputStream;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public abstract class BCIRenumberedAttribute extends Attribute {
    protected boolean renumbered;

    public BCIRenumberedAttribute(CPUTF8 cputf8) {
        super(cputf8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$renumber$0(List list, int[] iArr, int i) {
        return ((Integer) list.get(iArr[i])).intValue();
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
            k3.A("Trying to renumber a line number table that has already been renumbered");
            return;
        }
        this.renumbered = true;
        int[] startPCs = getStartPCs();
        x3 x3Var = new x3(0);
        x3Var.b = list;
        x3Var.c = startPCs;
        VarHandle.storeStoreFence();
        Arrays.setAll(startPCs, x3Var);
    }

    @Override // org.apache.commons.compress.harmony.unpack200.bytecode.ClassFileEntry
    public abstract String toString();

    @Override // org.apache.commons.compress.harmony.unpack200.bytecode.Attribute
    public abstract void writeBody(DataOutputStream dataOutputStream);
}
