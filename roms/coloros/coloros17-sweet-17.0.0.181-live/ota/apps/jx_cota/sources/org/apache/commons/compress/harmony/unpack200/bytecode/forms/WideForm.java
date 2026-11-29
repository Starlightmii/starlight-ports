package org.apache.commons.compress.harmony.unpack200.bytecode.forms;

import org.apache.commons.compress.harmony.unpack200.bytecode.ByteCode;
import org.apache.commons.compress.harmony.unpack200.bytecode.OperandManager;

/* JADX INFO: loaded from: classes.dex */
public class WideForm extends VariableInstructionForm {
    public WideForm(int i7, String str) {
        super(i7, str);
    }

    @Override // org.apache.commons.compress.harmony.unpack200.bytecode.forms.ByteCodeForm
    public void setByteCodeOperands(ByteCode byteCode, OperandManager operandManager, int i7) {
        int iNextWideByteCode = operandManager.nextWideByteCode();
        if (iNextWideByteCode == 132) {
            setByteCodeOperandsFormat2(iNextWideByteCode, byteCode, operandManager, i7);
        } else {
            setByteCodeOperandsFormat1(iNextWideByteCode, byteCode, operandManager, i7);
        }
    }

    public void setByteCodeOperandsFormat1(int i7, ByteCode byteCode, OperandManager operandManager, int i10) {
        int iNextLocal = operandManager.nextLocal();
        int[] iArr = {byteCode.getOpcode(), i7, 0, 0};
        setRewrite2Bytes(iNextLocal, 2, iArr);
        byteCode.setRewrite(iArr);
    }

    public void setByteCodeOperandsFormat2(int i7, ByteCode byteCode, OperandManager operandManager, int i10) {
        int iNextLocal = operandManager.nextLocal();
        int iNextShort = operandManager.nextShort();
        int[] iArr = new int[6];
        iArr[0] = byteCode.getOpcode();
        iArr[1] = i7;
        setRewrite2Bytes(iNextLocal, 2, iArr);
        setRewrite2Bytes(iNextShort, 4, iArr);
        byteCode.setRewrite(iArr);
    }
}
