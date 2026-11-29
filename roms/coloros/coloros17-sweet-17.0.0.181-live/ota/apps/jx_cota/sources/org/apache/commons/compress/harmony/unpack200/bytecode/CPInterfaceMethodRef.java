package org.apache.commons.compress.harmony.unpack200.bytecode;

/* JADX INFO: loaded from: classes.dex */
public class CPInterfaceMethodRef extends CPRef {
    private int cachedHashCode;
    private boolean hashCodeComputed;

    public CPInterfaceMethodRef(CPClass cPClass, CPNameAndType cPNameAndType, int i7) {
        super(ConstantPoolEntry.CP_InterfaceMethodref, cPClass, cPNameAndType, i7);
    }

    private void generateHashCode() {
        this.hashCodeComputed = true;
        this.cachedHashCode = this.nameAndType.hashCode() + ((this.className.hashCode() + 31) * 31);
    }

    @Override // org.apache.commons.compress.harmony.unpack200.bytecode.ConstantPoolEntry, org.apache.commons.compress.harmony.unpack200.bytecode.ClassFileEntry
    public int hashCode() {
        if (!this.hashCodeComputed) {
            generateHashCode();
        }
        return this.cachedHashCode;
    }

    public int invokeInterfaceCount() {
        return this.nameAndType.invokeInterfaceCount();
    }
}
