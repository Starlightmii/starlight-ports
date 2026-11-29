package org.apache.commons.compress.harmony.unpack200.bytecode;

import java.io.DataOutputStream;

/* JADX INFO: loaded from: classes.dex */
public class ClassFile {
    private static final int MAGIC = -889275714;
    public int accessFlags;
    public Attribute[] attributes;
    public ClassFileEntry[] fields;
    public int[] interfaces;
    public int major;
    public ClassFileEntry[] methods;
    public int minor;
    public ClassConstantPool pool = new ClassConstantPool();
    public int superClass;
    public int thisClass;

    public void write(DataOutputStream dataOutputStream) {
        dataOutputStream.writeInt(MAGIC);
        dataOutputStream.writeShort(this.minor);
        dataOutputStream.writeShort(this.major);
        dataOutputStream.writeShort(this.pool.size() + 1);
        int i7 = 1;
        while (i7 <= this.pool.size()) {
            ConstantPoolEntry constantPoolEntry = (ConstantPoolEntry) this.pool.get(i7);
            constantPoolEntry.doWrite(dataOutputStream);
            if (constantPoolEntry.getTag() == 6 || constantPoolEntry.getTag() == 5) {
                i7++;
            }
            i7++;
        }
        dataOutputStream.writeShort(this.accessFlags);
        dataOutputStream.writeShort(this.thisClass);
        dataOutputStream.writeShort(this.superClass);
        dataOutputStream.writeShort(this.interfaces.length);
        for (int i10 : this.interfaces) {
            dataOutputStream.writeShort(i10);
        }
        dataOutputStream.writeShort(this.fields.length);
        for (ClassFileEntry classFileEntry : this.fields) {
            classFileEntry.write(dataOutputStream);
        }
        dataOutputStream.writeShort(this.methods.length);
        for (ClassFileEntry classFileEntry2 : this.methods) {
            classFileEntry2.write(dataOutputStream);
        }
        dataOutputStream.writeShort(this.attributes.length);
        for (Attribute attribute : this.attributes) {
            attribute.write(dataOutputStream);
        }
    }
}
