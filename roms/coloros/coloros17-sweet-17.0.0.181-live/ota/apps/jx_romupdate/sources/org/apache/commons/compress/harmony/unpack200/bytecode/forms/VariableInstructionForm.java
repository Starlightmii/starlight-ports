package org.apache.commons.compress.harmony.unpack200.bytecode.forms;

import defpackage.k3;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public abstract class VariableInstructionForm extends ByteCodeForm {
    public VariableInstructionForm(int i, String str) {
        super(i, str);
    }

    public void setRewrite2Bytes(int i, int i2, int[] iArr) {
        if (i2 < 0) {
            k3.g(this, " but there is no room for 4 bytes");
            return;
        }
        int i3 = i2 + 1;
        if (i3 > iArr.length) {
            k3.h(this, " with an int at position ", i2);
        } else {
            iArr[i2] = (65280 & i) >> 8;
            iArr[i3] = i & 255;
        }
    }

    public void setRewrite4Bytes(int i, int i2, int[] iArr) {
        if (i2 < 0) {
            k3.g(this, " but there is no room for 4 bytes");
            return;
        }
        int i3 = i2 + 3;
        if (i3 > iArr.length) {
            k3.h(this, " with an int at position ", i2);
            return;
        }
        iArr[i2] = ((-16777216) & i) >> 24;
        iArr[i2 + 1] = (16711680 & i) >> 16;
        iArr[i2 + 2] = (65280 & i) >> 8;
        iArr[i3] = i & 255;
    }

    public void setRewrite4Bytes(int i, int[] iArr) {
        int i2 = 0;
        while (i2 < iArr.length - 3) {
            if (iArr[i2] == -1 && iArr[i2 + 1] == -1 && iArr[i2 + 2] == -1 && iArr[i2 + 3] == -1) {
                setRewrite4Bytes(i, i2, iArr);
            }
            i2++;
        }
        i2 = -1;
        setRewrite4Bytes(i, i2, iArr);
    }
}
