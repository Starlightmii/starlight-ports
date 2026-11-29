package org.apache.commons.compress.harmony.unpack200.bytecode;

import defpackage.k3;
import java.io.DataOutputStream;
import java.io.IOException;
import org.apache.commons.compress.harmony.unpack200.IcTuple;
import org.apache.commons.compress.harmony.unpack200.Segment;
import org.apache.commons.compress.harmony.unpack200.bytecode.forms.ByteCodeForm;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public class ByteCode extends ClassFileEntry {
    private static ByteCode[] noArgByteCodes = new ByteCode[255];
    private final ByteCodeForm byteCodeForm;
    private int byteCodeOffset;
    private int[] byteCodeTargets;
    private ClassFileEntry[] nested;
    private int[][] nestedPositions;
    private int[] rewrite;

    public ByteCode(int i, ClassFileEntry[] classFileEntryArr) {
        this.byteCodeOffset = -1;
        ByteCodeForm byteCodeForm = ByteCodeForm.get(i);
        this.byteCodeForm = byteCodeForm;
        this.rewrite = byteCodeForm.getRewriteCopy();
        this.nested = classFileEntryArr;
    }

    public static ByteCode getByteCode(int i) {
        int i2 = i & 255;
        if (!ByteCodeForm.get(i2).hasNoOperand()) {
            return new ByteCode(i2);
        }
        ByteCode[] byteCodeArr = noArgByteCodes;
        if (byteCodeArr[i2] == null) {
            byteCodeArr[i2] = new ByteCode(i2);
        }
        return noArgByteCodes[i2];
    }

    public void applyByteCodeTargetFixup(CodeAttribute codeAttribute) {
        getByteCodeForm().fixUpByteCodeTargets(this, codeAttribute);
    }

    @Override // org.apache.commons.compress.harmony.unpack200.bytecode.ClassFileEntry
    public void doWrite(DataOutputStream dataOutputStream) throws IOException {
        for (int i : this.rewrite) {
            dataOutputStream.writeByte(i);
        }
    }

    @Override // org.apache.commons.compress.harmony.unpack200.bytecode.ClassFileEntry
    public boolean equals(Object obj) {
        return this == obj;
    }

    public void extractOperands(OperandManager operandManager, Segment segment, int i) {
        getByteCodeForm().setByteCodeOperands(this, operandManager, i);
    }

    public ByteCodeForm getByteCodeForm() {
        return this.byteCodeForm;
    }

    public int getByteCodeIndex() {
        return this.byteCodeOffset;
    }

    public int[] getByteCodeTargets() {
        return this.byteCodeTargets;
    }

    public int getLength() {
        return this.rewrite.length;
    }

    public String getName() {
        return getByteCodeForm().getName();
    }

    @Override // org.apache.commons.compress.harmony.unpack200.bytecode.ClassFileEntry
    public ClassFileEntry[] getNestedClassFileEntries() {
        return this.nested;
    }

    public int[] getNestedPosition(int i) {
        return getNestedPositions()[i];
    }

    public int[][] getNestedPositions() {
        return this.nestedPositions;
    }

    public int getOpcode() {
        return getByteCodeForm().getOpcode();
    }

    public int[] getRewrite() {
        return this.rewrite;
    }

    public boolean hasMultipleByteCodes() {
        return getByteCodeForm().hasMultipleByteCodes();
    }

    @Override // org.apache.commons.compress.harmony.unpack200.bytecode.ClassFileEntry
    public int hashCode() {
        return objectHashCode();
    }

    public boolean nestedMustStartClassPool() {
        return this.byteCodeForm.nestedMustStartClassPool();
    }

    @Override // org.apache.commons.compress.harmony.unpack200.bytecode.ClassFileEntry
    public void resolve(ClassConstantPool classConstantPool) {
        super.resolve(classConstantPool);
        if (this.nested.length > 0) {
            for (int i = 0; i < this.nested.length; i++) {
                int i2 = getNestedPosition(i)[1];
                if (i2 == 1) {
                    setOperandByte(classConstantPool.indexOf(this.nested[i]), getNestedPosition(i)[0]);
                } else {
                    if (i2 != 2) {
                        throw new Error("Unhandled resolve " + this);
                    }
                    setOperand2Bytes(classConstantPool.indexOf(this.nested[i]), getNestedPosition(i)[0]);
                }
            }
        }
    }

    public void setByteCodeIndex(int i) {
        this.byteCodeOffset = i;
    }

    public void setByteCodeTargets(int[] iArr) {
        this.byteCodeTargets = iArr;
    }

    public void setNested(ClassFileEntry[] classFileEntryArr) {
        this.nested = classFileEntryArr;
    }

    public void setNestedPositions(int[][] iArr) {
        this.nestedPositions = iArr;
    }

    public void setOperand2Bytes(int i, int i2) {
        int iFirstOperandIndex = getByteCodeForm().firstOperandIndex();
        int length = getByteCodeForm().getRewrite().length;
        if (iFirstOperandIndex < 1) {
            k3.g(this, " that has no rewrite");
            return;
        }
        int i3 = iFirstOperandIndex + i2;
        int i4 = i3 + 1;
        if (i4 > length) {
            k3.h(this, " with an int at position ", i2);
            return;
        }
        int[] iArr = this.rewrite;
        iArr[i3] = (65280 & i) >> 8;
        iArr[i4] = i & 255;
    }

    public void setOperandByte(int i, int i2) {
        int iFirstOperandIndex = getByteCodeForm().firstOperandIndex();
        int iOperandLength = getByteCodeForm().operandLength();
        if (iFirstOperandIndex < 1) {
            k3.g(this, " that has no rewrite");
            return;
        }
        int i3 = iFirstOperandIndex + i2;
        if (i3 <= iOperandLength) {
            this.rewrite[i3] = i & 255;
        } else {
            k3.h(this, " with an byte at position ", i2);
        }
    }

    public void setOperandBytes(int[] iArr) {
        int iFirstOperandIndex = getByteCodeForm().firstOperandIndex();
        int iOperandLength = getByteCodeForm().operandLength();
        if (iFirstOperandIndex < 1) {
            k3.g(this, " that has no rewrite");
            return;
        }
        if (iOperandLength == iArr.length) {
            for (int i = 0; i < iOperandLength; i++) {
                this.rewrite[i + iFirstOperandIndex] = iArr[i] & 255;
            }
            return;
        }
        StringBuilder sb = new StringBuilder("Trying to rewrite ");
        sb.append(this);
        int length = iArr.length;
        int iOperandLength2 = this.byteCodeForm.operandLength();
        sb.append(" with ");
        sb.append(length);
        sb.append(" but bytecode has length ");
        sb.append(iOperandLength2);
        throw new Error(sb.toString());
    }

    public void setOperandSigned2Bytes(int i, int i2) {
        if (i >= 0) {
            setOperand2Bytes(i, i2);
        } else {
            setOperand2Bytes(i + IcTuple.NESTED_CLASS_FLAG, i2);
        }
    }

    public void setRewrite(int[] iArr) {
        this.rewrite = iArr;
    }

    @Override // org.apache.commons.compress.harmony.unpack200.bytecode.ClassFileEntry
    public String toString() {
        return getByteCodeForm().getName();
    }

    public ByteCode(int i) {
        this(i, ClassFileEntry.NONE);
    }
}
