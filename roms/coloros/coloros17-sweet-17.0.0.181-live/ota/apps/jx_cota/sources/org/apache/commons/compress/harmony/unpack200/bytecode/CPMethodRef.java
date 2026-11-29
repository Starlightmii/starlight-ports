package org.apache.commons.compress.harmony.unpack200.bytecode;

/* JADX INFO: loaded from: classes.dex */
public class CPMethodRef extends CPRef {
    private int cachedHashCode;
    private boolean hashCodeComputed;

    public CPMethodRef(CPClass cPClass, CPNameAndType cPNameAndType, int i7) {
        super((byte) 10, cPClass, cPNameAndType, i7);
    }

    private void generateHashCode() {
        this.hashCodeComputed = true;
        this.cachedHashCode = this.nameAndType.hashCode() + ((this.className.hashCode() + 31) * 31);
    }

    @Override // org.apache.commons.compress.harmony.unpack200.bytecode.CPRef, org.apache.commons.compress.harmony.unpack200.bytecode.ClassFileEntry
    public ClassFileEntry[] getNestedClassFileEntries() {
        return new ClassFileEntry[]{this.className, this.nameAndType};
    }

    @Override // org.apache.commons.compress.harmony.unpack200.bytecode.ConstantPoolEntry, org.apache.commons.compress.harmony.unpack200.bytecode.ClassFileEntry
    public int hashCode() {
        if (!this.hashCodeComputed) {
            generateHashCode();
        }
        return this.cachedHashCode;
    }
}
