package org.apache.commons.compress.harmony.unpack200.bytecode.forms;

import org.apache.commons.compress.harmony.unpack200.bytecode.ByteCode;
import org.apache.commons.compress.harmony.unpack200.bytecode.CodeAttribute;
import org.apache.commons.compress.harmony.unpack200.bytecode.OperandManager;

/* JADX INFO: loaded from: classes.dex */
public class LabelForm extends ByteCodeForm {
    protected boolean widened;

    public LabelForm(int i7, String str, int[] iArr) {
        super(i7, str, iArr);
    }

    @Override // org.apache.commons.compress.harmony.unpack200.bytecode.forms.ByteCodeForm
    public void fixUpByteCodeTargets(ByteCode byteCode, CodeAttribute codeAttribute) {
        int i7 = byteCode.getByteCodeTargets()[0];
        int byteCodeIndex = byteCode.getByteCodeIndex();
        byteCode.setOperandSigned2Bytes(codeAttribute.byteCodeOffsets.get(i7 + byteCodeIndex).intValue() - codeAttribute.byteCodeOffsets.get(byteCodeIndex).intValue(), 0);
        if (this.widened) {
            byteCode.setNestedPositions(new int[][]{new int[]{0, 4}});
        } else {
            byteCode.setNestedPositions(new int[][]{new int[]{0, 2}});
        }
    }

    @Override // org.apache.commons.compress.harmony.unpack200.bytecode.forms.ByteCodeForm
    public void setByteCodeOperands(ByteCode byteCode, OperandManager operandManager, int i7) {
        byteCode.setByteCodeTargets(new int[]{operandManager.nextLabel()});
    }

    public LabelForm(int i7, String str, int[] iArr, boolean z10) {
        this(i7, str, iArr);
        this.widened = z10;
    }
}
