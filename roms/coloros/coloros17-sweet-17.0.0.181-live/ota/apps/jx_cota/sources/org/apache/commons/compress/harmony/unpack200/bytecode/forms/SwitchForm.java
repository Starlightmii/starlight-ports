package org.apache.commons.compress.harmony.unpack200.bytecode.forms;

import org.apache.commons.compress.harmony.unpack200.bytecode.ByteCode;
import org.apache.commons.compress.harmony.unpack200.bytecode.CodeAttribute;

/* JADX INFO: loaded from: classes.dex */
public abstract class SwitchForm extends VariableInstructionForm {
    public SwitchForm(int i7, String str) {
        super(i7, str);
    }

    @Override // org.apache.commons.compress.harmony.unpack200.bytecode.forms.ByteCodeForm
    public void fixUpByteCodeTargets(ByteCode byteCode, CodeAttribute codeAttribute) {
        int[] byteCodeTargets = byteCode.getByteCodeTargets();
        int length = byteCodeTargets.length;
        int[] iArr = new int[length];
        int byteCodeIndex = byteCode.getByteCodeIndex();
        int iIntValue = codeAttribute.byteCodeOffsets.get(byteCodeIndex).intValue();
        for (int i7 = 0; i7 < length; i7++) {
            iArr[i7] = codeAttribute.byteCodeOffsets.get(byteCodeTargets[i7] + byteCodeIndex).intValue() - iIntValue;
        }
        int[] rewrite = byteCode.getRewrite();
        for (int i10 = 0; i10 < length; i10++) {
            setRewrite4Bytes(iArr[i10], rewrite);
        }
    }
}
