package org.apache.commons.compress.harmony.unpack200.bytecode.forms;

/* JADX INFO: loaded from: classes.dex */
public abstract class VariableInstructionForm extends ByteCodeForm {
    public VariableInstructionForm(int i7, String str) {
        super(i7, str);
    }

    public void setRewrite2Bytes(int i7, int i10, int[] iArr) {
        if (i10 < 0) {
            throw new Error("Trying to rewrite " + this + " but there is no room for 4 bytes");
        }
        int i11 = i10 + 1;
        if (i11 <= iArr.length) {
            iArr[i10] = (65280 & i7) >> 8;
            iArr[i11] = i7 & 255;
            return;
        }
        throw new Error("Trying to rewrite " + this + " with an int at position " + i10 + " but this won't fit in the rewrite array");
    }

    public void setRewrite4Bytes(int i7, int i10, int[] iArr) {
        if (i10 < 0) {
            throw new Error("Trying to rewrite " + this + " but there is no room for 4 bytes");
        }
        int i11 = i10 + 3;
        if (i11 <= iArr.length) {
            iArr[i10] = ((-16777216) & i7) >> 24;
            iArr[i10 + 1] = (16711680 & i7) >> 16;
            iArr[i10 + 2] = (65280 & i7) >> 8;
            iArr[i11] = i7 & 255;
            return;
        }
        throw new Error("Trying to rewrite " + this + " with an int at position " + i10 + " but this won't fit in the rewrite array");
    }

    public void setRewrite4Bytes(int i7, int[] iArr) {
        int i10 = 0;
        while (i10 < iArr.length - 3) {
            if (iArr[i10] == -1 && iArr[i10 + 1] == -1 && iArr[i10 + 2] == -1 && iArr[i10 + 3] == -1) {
                setRewrite4Bytes(i7, i10, iArr);
            }
            i10++;
        }
        i10 = -1;
        setRewrite4Bytes(i7, i10, iArr);
    }
}
