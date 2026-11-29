package org.apache.commons.compress.harmony.unpack200.bytecode.forms;

import defpackage.q9;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import org.apache.commons.compress.harmony.unpack200.bytecode.ByteCode;
import org.apache.commons.compress.harmony.unpack200.bytecode.OperandManager;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public class LookupSwitchForm extends SwitchForm {
    public LookupSwitchForm(int i, String str) {
        super(i, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$setByteCodeOperands$0(OperandManager operandManager, int i) {
        return operandManager.nextCaseValues();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$setByteCodeOperands$1(OperandManager operandManager, int i) {
        return operandManager.nextLabel();
    }

    @Override // org.apache.commons.compress.harmony.unpack200.bytecode.forms.ByteCodeForm
    public void setByteCodeOperands(ByteCode byteCode, OperandManager operandManager, int i) {
        int iNextCaseCount = operandManager.nextCaseCount();
        int iNextLabel = operandManager.nextLabel();
        int[] iArr = new int[iNextCaseCount];
        int i2 = 0;
        q9 q9Var = new q9(i2);
        q9Var.b = operandManager;
        VarHandle.storeStoreFence();
        Arrays.setAll(iArr, q9Var);
        int[] iArr2 = new int[iNextCaseCount];
        int i3 = 1;
        q9 q9Var2 = new q9(i3);
        q9Var2.b = operandManager;
        VarHandle.storeStoreFence();
        Arrays.setAll(iArr2, q9Var2);
        int[] iArr3 = new int[iNextCaseCount + 1];
        iArr3[0] = iNextLabel;
        System.arraycopy(iArr2, 0, iArr3, 1, iNextCaseCount);
        byteCode.setByteCodeTargets(iArr3);
        int i4 = i % 4;
        int i5 = 3 - i4;
        int i6 = iNextCaseCount * 4;
        int[] iArr4 = new int[(12 - i4) + i6 + i6];
        iArr4[0] = byteCode.getOpcode();
        int i7 = 0;
        while (i7 < i5) {
            iArr4[i3] = 0;
            i7++;
            i3++;
        }
        iArr4[i3] = -1;
        iArr4[i3 + 1] = -1;
        iArr4[i3 + 2] = -1;
        iArr4[i3 + 3] = -1;
        setRewrite4Bytes(iNextCaseCount, i3 + 4, iArr4);
        int i8 = i3 + 8;
        while (i2 < iNextCaseCount) {
            setRewrite4Bytes(iArr[i2], i8, iArr4);
            iArr4[i8 + 4] = -1;
            iArr4[i8 + 5] = -1;
            int i9 = i8 + 7;
            iArr4[i8 + 6] = -1;
            i8 += 8;
            iArr4[i9] = -1;
            i2++;
        }
        byteCode.setRewrite(iArr4);
    }
}
