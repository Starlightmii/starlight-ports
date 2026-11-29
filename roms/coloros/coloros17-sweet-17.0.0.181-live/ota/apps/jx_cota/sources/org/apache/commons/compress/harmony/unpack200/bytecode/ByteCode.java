package org.apache.commons.compress.harmony.unpack200.bytecode;

import java.io.DataOutputStream;
import java.io.IOException;
import org.apache.commons.compress.harmony.unpack200.IcTuple;
import org.apache.commons.compress.harmony.unpack200.Segment;
import org.apache.commons.compress.harmony.unpack200.bytecode.forms.ByteCodeForm;

/* JADX INFO: loaded from: classes.dex */
public class ByteCode extends ClassFileEntry {
    private static ByteCode[] noArgByteCodes = new ByteCode[255];
    private final ByteCodeForm byteCodeForm;
    private int byteCodeOffset;
    private int[] byteCodeTargets;
    private ClassFileEntry[] nested;
    private int[][] nestedPositions;
    private int[] rewrite;

    public ByteCode(int i7) {
        this(i7, ClassFileEntry.NONE);
    }

    public static ByteCode getByteCode(int i7) {
        int i10 = i7 & 255;
        if (!ByteCodeForm.get(i10).hasNoOperand()) {
            return new ByteCode(i10);
        }
        ByteCode[] byteCodeArr = noArgByteCodes;
        if (byteCodeArr[i10] == null) {
            byteCodeArr[i10] = new ByteCode(i10);
        }
        return noArgByteCodes[i10];
    }

    public void applyByteCodeTargetFixup(CodeAttribute codeAttribute) {
        getByteCodeForm().fixUpByteCodeTargets(this, codeAttribute);
    }

    @Override // org.apache.commons.compress.harmony.unpack200.bytecode.ClassFileEntry
    public void doWrite(DataOutputStream dataOutputStream) throws IOException {
        for (int i7 : this.rewrite) {
            dataOutputStream.writeByte(i7);
        }
    }

    @Override // org.apache.commons.compress.harmony.unpack200.bytecode.ClassFileEntry
    public boolean equals(Object obj) {
        return this == obj;
    }

    public void extractOperands(OperandManager operandManager, Segment segment, int i7) {
        getByteCodeForm().setByteCodeOperands(this, operandManager, i7);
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

    public int[] getNestedPosition(int i7) {
        return getNestedPositions()[i7];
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
            for (int i7 = 0; i7 < this.nested.length; i7++) {
                int i10 = getNestedPosition(i7)[1];
                if (i10 == 1) {
                    setOperandByte(classConstantPool.indexOf(this.nested[i7]), getNestedPosition(i7)[0]);
                } else {
                    if (i10 != 2) {
                        throw new Error("Unhandled resolve " + this);
                    }
                    setOperand2Bytes(classConstantPool.indexOf(this.nested[i7]), getNestedPosition(i7)[0]);
                }
            }
        }
    }

    public void setByteCodeIndex(int i7) {
        this.byteCodeOffset = i7;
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

    public void setOperand2Bytes(int i7, int i10) {
        int iFirstOperandIndex = getByteCodeForm().firstOperandIndex();
        int length = getByteCodeForm().getRewrite().length;
        if (iFirstOperandIndex < 1) {
            throw new Error("Trying to rewrite " + this + " that has no rewrite");
        }
        int i11 = iFirstOperandIndex + i10;
        int i12 = i11 + 1;
        if (i12 <= length) {
            int[] iArr = this.rewrite;
            iArr[i11] = (65280 & i7) >> 8;
            iArr[i12] = i7 & 255;
        } else {
            throw new Error("Trying to rewrite " + this + " with an int at position " + i10 + " but this won't fit in the rewrite array");
        }
    }

    public void setOperandByte(int i7, int i10) {
        int iFirstOperandIndex = getByteCodeForm().firstOperandIndex();
        int iOperandLength = getByteCodeForm().operandLength();
        if (iFirstOperandIndex < 1) {
            throw new Error("Trying to rewrite " + this + " that has no rewrite");
        }
        int i11 = iFirstOperandIndex + i10;
        if (i11 <= iOperandLength) {
            this.rewrite[i11] = i7 & 255;
            return;
        }
        throw new Error("Trying to rewrite " + this + " with an byte at position " + i10 + " but this won't fit in the rewrite array");
    }

    public void setOperandBytes(int[] iArr) {
        int iFirstOperandIndex = getByteCodeForm().firstOperandIndex();
        int iOperandLength = getByteCodeForm().operandLength();
        if (iFirstOperandIndex < 1) {
            throw new Error("Trying to rewrite " + this + " that has no rewrite");
        }
        if (iOperandLength == iArr.length) {
            for (int i7 = 0; i7 < iOperandLength; i7++) {
                this.rewrite[i7 + iFirstOperandIndex] = iArr[i7] & 255;
            }
            return;
        }
        throw new Error("Trying to rewrite " + this + " with " + iArr.length + " but bytecode has length " + this.byteCodeForm.operandLength());
    }

    public void setOperandSigned2Bytes(int i7, int i10) {
        if (i7 >= 0) {
            setOperand2Bytes(i7, i10);
        } else {
            setOperand2Bytes(i7 + IcTuple.NESTED_CLASS_FLAG, i10);
        }
    }

    public void setRewrite(int[] iArr) {
        this.rewrite = iArr;
    }

    @Override // org.apache.commons.compress.harmony.unpack200.bytecode.ClassFileEntry
    public String toString() {
        return getByteCodeForm().getName();
    }

    public ByteCode(int i7, ClassFileEntry[] classFileEntryArr) {
        this.byteCodeOffset = -1;
        ByteCodeForm byteCodeForm = ByteCodeForm.get(i7);
        this.byteCodeForm = byteCodeForm;
        this.rewrite = byteCodeForm.getRewriteCopy();
        this.nested = classFileEntryArr;
    }
}
