package org.apache.commons.compress.harmony.unpack200.bytecode;

import java.io.DataOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.apache.commons.compress.harmony.pack200.Pack200Exception;

/* JADX INFO: loaded from: classes.dex */
public class LocalVariableTableAttribute extends BCIRenumberedAttribute {
    private static CPUTF8 attributeName;
    private int codeLength;
    private int[] descriptorIndexes;
    private final CPUTF8[] descriptors;
    private final int[] indexes;
    private final int[] lengths;
    private final int localVariableTableLength;
    private int[] nameIndexes;
    private final CPUTF8[] names;
    private final int[] startPcs;

    public LocalVariableTableAttribute(int i7, int[] iArr, int[] iArr2, CPUTF8[] cputf8Arr, CPUTF8[] cputf8Arr2, int[] iArr3) {
        super(attributeName);
        this.localVariableTableLength = i7;
        this.startPcs = iArr;
        this.lengths = iArr2;
        this.names = cputf8Arr;
        this.descriptors = cputf8Arr2;
        this.indexes = iArr3;
    }

    public static void setAttributeName(CPUTF8 cputf8) {
        attributeName = cputf8;
    }

    @Override // org.apache.commons.compress.harmony.unpack200.bytecode.BCIRenumberedAttribute, org.apache.commons.compress.harmony.unpack200.bytecode.Attribute
    public int getLength() {
        return (this.localVariableTableLength * 10) + 2;
    }

    @Override // org.apache.commons.compress.harmony.unpack200.bytecode.Attribute, org.apache.commons.compress.harmony.unpack200.bytecode.ClassFileEntry
    public ClassFileEntry[] getNestedClassFileEntries() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(getAttributeName());
        for (int i7 = 0; i7 < this.localVariableTableLength; i7++) {
            arrayList.add(this.names[i7]);
            arrayList.add(this.descriptors[i7]);
        }
        return (ClassFileEntry[]) arrayList.toArray(ClassFileEntry.NONE);
    }

    @Override // org.apache.commons.compress.harmony.unpack200.bytecode.BCIRenumberedAttribute
    public int[] getStartPCs() {
        return this.startPcs;
    }

    @Override // org.apache.commons.compress.harmony.unpack200.bytecode.BCIRenumberedAttribute
    public void renumber(List<Integer> list) throws Pack200Exception {
        int[] iArr = this.startPcs;
        int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
        super.renumber(list);
        int i7 = this.codeLength;
        int i10 = 0;
        while (true) {
            int[] iArr2 = this.lengths;
            if (i10 >= iArr2.length) {
                return;
            }
            int i11 = this.startPcs[i10];
            int i12 = iArrCopyOf[i10] + iArr2[i10];
            if (i12 < 0) {
                throw new Pack200Exception("Error renumbering bytecode indexes");
            }
            this.lengths[i10] = i12 == list.size() ? i7 - i11 : list.get(i12).intValue() - i11;
            i10++;
        }
    }

    @Override // org.apache.commons.compress.harmony.unpack200.bytecode.Attribute, org.apache.commons.compress.harmony.unpack200.bytecode.ClassFileEntry
    public void resolve(ClassConstantPool classConstantPool) {
        super.resolve(classConstantPool);
        int i7 = this.localVariableTableLength;
        this.nameIndexes = new int[i7];
        this.descriptorIndexes = new int[i7];
        for (int i10 = 0; i10 < this.localVariableTableLength; i10++) {
            this.names[i10].resolve(classConstantPool);
            this.descriptors[i10].resolve(classConstantPool);
            this.nameIndexes[i10] = classConstantPool.indexOf(this.names[i10]);
            this.descriptorIndexes[i10] = classConstantPool.indexOf(this.descriptors[i10]);
        }
    }

    public void setCodeLength(int i7) {
        this.codeLength = i7;
    }

    @Override // org.apache.commons.compress.harmony.unpack200.bytecode.BCIRenumberedAttribute, org.apache.commons.compress.harmony.unpack200.bytecode.ClassFileEntry
    public String toString() {
        return okio.a.l(new StringBuilder("LocalVariableTable: "), this.localVariableTableLength, " variables");
    }

    @Override // org.apache.commons.compress.harmony.unpack200.bytecode.BCIRenumberedAttribute, org.apache.commons.compress.harmony.unpack200.bytecode.Attribute
    public void writeBody(DataOutputStream dataOutputStream) throws IOException {
        dataOutputStream.writeShort(this.localVariableTableLength);
        for (int i7 = 0; i7 < this.localVariableTableLength; i7++) {
            dataOutputStream.writeShort(this.startPcs[i7]);
            dataOutputStream.writeShort(this.lengths[i7]);
            dataOutputStream.writeShort(this.nameIndexes[i7]);
            dataOutputStream.writeShort(this.descriptorIndexes[i7]);
            dataOutputStream.writeShort(this.indexes[i7]);
        }
    }
}
