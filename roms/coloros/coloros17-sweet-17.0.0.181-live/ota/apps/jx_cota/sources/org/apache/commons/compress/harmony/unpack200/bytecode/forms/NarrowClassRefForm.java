package org.apache.commons.compress.harmony.unpack200.bytecode.forms;

import org.apache.commons.compress.harmony.unpack200.bytecode.ByteCode;
import org.apache.commons.compress.harmony.unpack200.bytecode.OperandManager;

/* JADX INFO: loaded from: classes.dex */
public class NarrowClassRefForm extends ClassRefForm {
    public NarrowClassRefForm(int i7, String str, int[] iArr) {
        super(i7, str, iArr);
    }

    @Override // org.apache.commons.compress.harmony.unpack200.bytecode.forms.ByteCodeForm
    public boolean nestedMustStartClassPool() {
        return !this.widened;
    }

    @Override // org.apache.commons.compress.harmony.unpack200.bytecode.forms.ClassRefForm, org.apache.commons.compress.harmony.unpack200.bytecode.forms.ReferenceForm
    public void setNestedEntries(ByteCode byteCode, OperandManager operandManager, int i7) {
        super.setNestedEntries(byteCode, operandManager, i7);
        if (this.widened) {
            return;
        }
        byteCode.setNestedPositions(new int[][]{new int[]{0, 1}});
    }

    public NarrowClassRefForm(int i7, String str, int[] iArr, boolean z10) {
        super(i7, str, iArr, z10);
    }
}
