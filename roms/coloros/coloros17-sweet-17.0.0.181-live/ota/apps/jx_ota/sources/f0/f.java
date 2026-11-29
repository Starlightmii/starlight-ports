package f0;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public final class f extends u4.d {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextView f8780i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final d f8781j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f8782k = true;

    public f(TextView textView) {
        this.f8780i = textView;
        this.f8781j = new d(textView);
    }

    @Override // u4.d
    public final boolean P() {
        return this.f8782k;
    }

    @Override // u4.d
    public final void b0(boolean z10) {
        if (z10) {
            TextView textView = this.f8780i;
            textView.setTransformationMethod(d0(textView.getTransformationMethod()));
        }
    }

    @Override // u4.d
    public final void c0(boolean z10) {
        this.f8782k = z10;
        TextView textView = this.f8780i;
        textView.setTransformationMethod(d0(textView.getTransformationMethod()));
        textView.setFilters(z(textView.getFilters()));
    }

    @Override // u4.d
    public final TransformationMethod d0(TransformationMethod transformationMethod) {
        if (this.f8782k) {
            return ((transformationMethod instanceof i) || (transformationMethod instanceof PasswordTransformationMethod)) ? transformationMethod : new i(transformationMethod);
        }
        return transformationMethod instanceof i ? ((i) transformationMethod).f8786a : transformationMethod;
    }

    @Override // u4.d
    public final InputFilter[] z(InputFilter[] inputFilterArr) {
        if (!this.f8782k) {
            SparseArray sparseArray = new SparseArray(1);
            for (int i9 = 0; i9 < inputFilterArr.length; i9++) {
                InputFilter inputFilter = inputFilterArr[i9];
                if (inputFilter instanceof d) {
                    sparseArray.put(i9, inputFilter);
                }
            }
            if (sparseArray.size() == 0) {
                return inputFilterArr;
            }
            int length = inputFilterArr.length;
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length - sparseArray.size()];
            int i10 = 0;
            for (int i11 = 0; i11 < length; i11++) {
                if (sparseArray.indexOfKey(i11) < 0) {
                    inputFilterArr2[i10] = inputFilterArr[i11];
                    i10++;
                }
            }
            return inputFilterArr2;
        }
        int length2 = inputFilterArr.length;
        int i12 = 0;
        while (true) {
            d dVar = this.f8781j;
            if (i12 >= length2) {
                InputFilter[] inputFilterArr3 = new InputFilter[inputFilterArr.length + 1];
                System.arraycopy(inputFilterArr, 0, inputFilterArr3, 0, length2);
                inputFilterArr3[length2] = dVar;
                return inputFilterArr3;
            }
            if (inputFilterArr[i12] == dVar) {
                return inputFilterArr;
            }
            i12++;
        }
    }
}
