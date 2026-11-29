package com.oplus.systemui.plugins.r8;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public final class I9 extends AbstractC0324kl {
    public final TextView w;
    public final E9 x;
    public boolean y = true;

    public I9(TextView textView) {
        this.w = textView;
        this.x = new E9(textView);
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0324kl
    public final boolean A() {
        return this.y;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0324kl
    public final void L(boolean z) {
        if (z) {
            TextView textView = this.w;
            textView.setTransformationMethod(Q(textView.getTransformationMethod()));
        }
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0324kl
    public final void M(boolean z) {
        this.y = z;
        TextView textView = this.w;
        textView.setTransformationMethod(Q(textView.getTransformationMethod()));
        textView.setFilters(s(textView.getFilters()));
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0324kl
    public final TransformationMethod Q(TransformationMethod transformationMethod) {
        if (this.y) {
            return ((transformationMethod instanceof M9) || (transformationMethod instanceof PasswordTransformationMethod)) ? transformationMethod : new M9(transformationMethod);
        }
        return transformationMethod instanceof M9 ? ((M9) transformationMethod).a : transformationMethod;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0324kl
    public final InputFilter[] s(InputFilter[] inputFilterArr) {
        if (!this.y) {
            SparseArray sparseArray = new SparseArray(1);
            for (int i = 0; i < inputFilterArr.length; i++) {
                InputFilter inputFilter = inputFilterArr[i];
                if (inputFilter instanceof E9) {
                    sparseArray.put(i, inputFilter);
                }
            }
            if (sparseArray.size() == 0) {
                return inputFilterArr;
            }
            int length = inputFilterArr.length;
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length - sparseArray.size()];
            int i2 = 0;
            for (int i3 = 0; i3 < length; i3++) {
                if (sparseArray.indexOfKey(i3) < 0) {
                    inputFilterArr2[i2] = inputFilterArr[i3];
                    i2++;
                }
            }
            return inputFilterArr2;
        }
        int length2 = inputFilterArr.length;
        int i4 = 0;
        while (true) {
            E9 e9 = this.x;
            if (i4 >= length2) {
                InputFilter[] inputFilterArr3 = new InputFilter[inputFilterArr.length + 1];
                System.arraycopy(inputFilterArr, 0, inputFilterArr3, 0, length2);
                inputFilterArr3[length2] = e9;
                return inputFilterArr3;
            }
            if (inputFilterArr[i4] == e9) {
                return inputFilterArr;
            }
            i4++;
        }
    }
}
