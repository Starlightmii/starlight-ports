package org.apache.commons.compress.harmony.unpack200.bytecode;

import defpackage.k3;
import java.io.DataOutputStream;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public abstract class ClassFileEntry {
    protected static final ClassFileEntry[] NONE = new ClassFileEntry[0];
    private boolean resolved;

    public abstract void doWrite(DataOutputStream dataOutputStream);

    public abstract boolean equals(Object obj);

    public ClassFileEntry[] getNestedClassFileEntries() {
        return NONE;
    }

    public abstract int hashCode();

    public int objectHashCode() {
        return super.hashCode();
    }

    public void resolve(ClassConstantPool classConstantPool) {
        this.resolved = true;
    }

    public abstract String toString();

    public final void write(DataOutputStream dataOutputStream) {
        if (this.resolved) {
            doWrite(dataOutputStream);
        } else {
            k3.k("Entry has not been resolved");
        }
    }
}
