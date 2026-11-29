package org.apache.commons.compress.harmony.unpack200.bytecode.forms;

import defpackage.q9;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import org.apache.commons.compress.harmony.unpack200.bytecode.ByteCode;
import org.apache.commons.compress.harmony.unpack200.bytecode.OperandManager;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public class TableSwitchForm extends SwitchForm {
    public TableSwitchForm(int i, String str) {
        super(i, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$setByteCodeOperands$0(OperandManager operandManager, int i) {
        return operandManager.nextLabel();
    }

    @Override // org.apache.commons.compress.harmony.unpack200.bytecode.forms.ByteCodeForm
    public void setByteCodeOperands(ByteCode byteCode, OperandManager operandManager, int i) {
        int iNextCaseCount = operandManager.nextCaseCount();
        int iNextLabel = operandManager.nextLabel();
        int iNextCaseValues = operandManager.nextCaseValues();
        int[] iArr = new int[iNextCaseCount];
        q9 q9Var = new q9(2);
        q9Var.b = operandManager;
        VarHandle.storeStoreFence();
        Arrays.setAll(iArr, q9Var);
        int[] iArr2 = new int[iNextCaseCount + 1];
        iArr2[0] = iNextLabel;
        int i2 = 1;
        System.arraycopy(iArr, 0, iArr2, 1, iNextCaseCount);
        byteCode.setByteCodeTargets(iArr2);
        int i3 = (iNextCaseValues + iNextCaseCount) - 1;
        int i4 = i % 4;
        int i5 = 3 - i4;
        int[] iArr3 = new int[(iNextCaseCount * 4) + (16 - i4)];
        iArr3[0] = byteCode.getOpcode();
        int i6 = 0;
        while (i6 < i5) {
            iArr3[i2] = 0;
            i6++;
            i2++;
        }
        iArr3[i2] = -1;
        iArr3[i2 + 1] = -1;
        iArr3[i2 + 2] = -1;
        iArr3[i2 + 3] = -1;
        setRewrite4Bytes(iNextCaseValues, i2 + 4, iArr3);
        setRewrite4Bytes(i3, i2 + 8, iArr3);
        int i7 = i2 + 12;
        for (int i8 = 0; i8 < iNextCaseCount; i8++) {
            iArr3[i7] = -1;
            iArr3[i7 + 1] = -1;
            int i9 = i7 + 3;
            iArr3[i7 + 2] = -1;
            i7 += 4;
            iArr3[i9] = -1;
        }
        byteCode.setRewrite(iArr3);
    }
}
