package s0;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public final class f extends z7.d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextView f8760f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final d f8761g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f8762h = true;

    public f(TextView textView) {
        this.f8760f = textView;
        this.f8761g = new d(textView);
    }

    @Override // z7.d
    public final InputFilter[] j(InputFilter[] inputFilterArr) {
        if (!this.f8762h) {
            SparseArray sparseArray = new SparseArray(1);
            for (int i7 = 0; i7 < inputFilterArr.length; i7++) {
                InputFilter inputFilter = inputFilterArr[i7];
                if (inputFilter instanceof d) {
                    sparseArray.put(i7, inputFilter);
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
            d dVar = this.f8761g;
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

    @Override // z7.d
    public final boolean k() {
        return this.f8762h;
    }

    @Override // z7.d
    public final void t(boolean z10) {
        if (z10) {
            TextView textView = this.f8760f;
            textView.setTransformationMethod(x(textView.getTransformationMethod()));
        }
    }

    @Override // z7.d
    public final void u(boolean z10) {
        this.f8762h = z10;
        TextView textView = this.f8760f;
        textView.setTransformationMethod(x(textView.getTransformationMethod()));
        textView.setFilters(j(textView.getFilters()));
    }

    @Override // z7.d
    public final TransformationMethod x(TransformationMethod transformationMethod) {
        if (this.f8762h) {
            return ((transformationMethod instanceof i) || (transformationMethod instanceof PasswordTransformationMethod)) ? transformationMethod : new i(transformationMethod);
        }
        return transformationMethod instanceof i ? ((i) transformationMethod).f8767a : transformationMethod;
    }
}
