package org.apache.commons.compress.harmony.unpack200.bytecode.forms;

import java.util.Arrays;
import org.apache.commons.compress.harmony.unpack200.bytecode.ByteCode;
import org.apache.commons.compress.harmony.unpack200.bytecode.OperandManager;

/* JADX INFO: loaded from: classes.dex */
public class TableSwitchForm extends SwitchForm {
    public TableSwitchForm(int i7, String str) {
        super(i7, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$setByteCodeOperands$0(OperandManager operandManager, int i7) {
        return operandManager.nextLabel();
    }

    @Override // org.apache.commons.compress.harmony.unpack200.bytecode.forms.ByteCodeForm
    public void setByteCodeOperands(ByteCode byteCode, OperandManager operandManager, int i7) {
        int iNextCaseCount = operandManager.nextCaseCount();
        int iNextLabel = operandManager.nextLabel();
        int iNextCaseValues = operandManager.nextCaseValues();
        int[] iArr = new int[iNextCaseCount];
        Arrays.setAll(iArr, new a(operandManager, 2));
        int[] iArr2 = new int[iNextCaseCount + 1];
        iArr2[0] = iNextLabel;
        int i10 = 1;
        System.arraycopy(iArr, 0, iArr2, 1, iNextCaseCount);
        byteCode.setByteCodeTargets(iArr2);
        int i11 = (iNextCaseValues + iNextCaseCount) - 1;
        int i12 = i7 % 4;
        int i13 = 3 - i12;
        int[] iArr3 = new int[(iNextCaseCount * 4) + (16 - i12)];
        iArr3[0] = byteCode.getOpcode();
        int i14 = 0;
        while (i14 < i13) {
            iArr3[i10] = 0;
            i14++;
            i10++;
        }
        iArr3[i10] = -1;
        iArr3[i10 + 1] = -1;
        iArr3[i10 + 2] = -1;
        iArr3[i10 + 3] = -1;
        setRewrite4Bytes(iNextCaseValues, i10 + 4, iArr3);
        setRewrite4Bytes(i11, i10 + 8, iArr3);
        int i15 = i10 + 12;
        for (int i16 = 0; i16 < iNextCaseCount; i16++) {
            iArr3[i15] = -1;
            iArr3[i15 + 1] = -1;
            int i17 = i15 + 3;
            iArr3[i15 + 2] = -1;
            i15 += 4;
            iArr3[i17] = -1;
        }
        byteCode.setRewrite(iArr3);
    }
}
