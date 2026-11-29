package org.apache.commons.lang3.builder;

import java.util.Arrays;
import org.apache.commons.lang3.l;
import org.apache.commons.lang3.r;

/* JADX INFO: loaded from: classes2.dex */
public class MultilineRecursiveToStringStyle extends RecursiveToStringStyle {
    private static final long serialVersionUID = 1;
    private int spaces = 2;

    public MultilineRecursiveToStringStyle() {
        a();
    }

    public static String b(int i9) {
        int i10 = r.f12375a;
        if (i9 <= 0) {
            return "";
        }
        char[] cArr = new char[i9];
        Arrays.fill(cArr, ' ');
        return new String(cArr);
    }

    public final void a() {
        setArrayStart("{" + System.lineSeparator() + b(this.spaces));
        setArraySeparator("," + System.lineSeparator() + b(this.spaces));
        setArrayEnd(System.lineSeparator() + b(this.spaces + (-2)) + "}");
        StringBuilder sb2 = new StringBuilder("[");
        sb2.append(System.lineSeparator());
        sb2.append(b(this.spaces));
        setContentStart(sb2.toString());
        setFieldSeparator("," + System.lineSeparator() + b(this.spaces));
        setContentEnd(System.lineSeparator() + b(this.spaces + (-2)) + "]");
    }

    @Override // org.apache.commons.lang3.builder.ToStringStyle
    public void appendDetail(StringBuffer stringBuffer, String str, boolean[] zArr) {
        this.spaces += 2;
        a();
        super.appendDetail(stringBuffer, str, zArr);
        this.spaces -= 2;
        a();
    }

    @Override // org.apache.commons.lang3.builder.ToStringStyle
    public void reflectionAppendArrayDetail(StringBuffer stringBuffer, String str, Object obj) {
        this.spaces += 2;
        a();
        super.reflectionAppendArrayDetail(stringBuffer, str, obj);
        this.spaces -= 2;
        a();
    }

    @Override // org.apache.commons.lang3.builder.ToStringStyle
    public void appendDetail(StringBuffer stringBuffer, String str, byte[] bArr) {
        this.spaces += 2;
        a();
        super.appendDetail(stringBuffer, str, bArr);
        this.spaces -= 2;
        a();
    }

    @Override // org.apache.commons.lang3.builder.ToStringStyle
    public void appendDetail(StringBuffer stringBuffer, String str, char[] cArr) {
        this.spaces += 2;
        a();
        super.appendDetail(stringBuffer, str, cArr);
        this.spaces -= 2;
        a();
    }

    @Override // org.apache.commons.lang3.builder.ToStringStyle
    public void appendDetail(StringBuffer stringBuffer, String str, double[] dArr) {
        this.spaces += 2;
        a();
        super.appendDetail(stringBuffer, str, dArr);
        this.spaces -= 2;
        a();
    }

    @Override // org.apache.commons.lang3.builder.ToStringStyle
    public void appendDetail(StringBuffer stringBuffer, String str, float[] fArr) {
        this.spaces += 2;
        a();
        super.appendDetail(stringBuffer, str, fArr);
        this.spaces -= 2;
        a();
    }

    @Override // org.apache.commons.lang3.builder.ToStringStyle
    public void appendDetail(StringBuffer stringBuffer, String str, int[] iArr) {
        this.spaces += 2;
        a();
        super.appendDetail(stringBuffer, str, iArr);
        this.spaces -= 2;
        a();
    }

    @Override // org.apache.commons.lang3.builder.ToStringStyle
    public void appendDetail(StringBuffer stringBuffer, String str, long[] jArr) {
        this.spaces += 2;
        a();
        super.appendDetail(stringBuffer, str, jArr);
        this.spaces -= 2;
        a();
    }

    @Override // org.apache.commons.lang3.builder.RecursiveToStringStyle, org.apache.commons.lang3.builder.ToStringStyle
    public void appendDetail(StringBuffer stringBuffer, String str, Object obj) {
        if (!l.f12368b.containsKey(obj.getClass()) && !String.class.equals(obj.getClass()) && accept(obj.getClass())) {
            this.spaces += 2;
            a();
            stringBuffer.append(new b(obj, this).toString());
            this.spaces -= 2;
            a();
            return;
        }
        super.appendDetail(stringBuffer, str, obj);
    }

    @Override // org.apache.commons.lang3.builder.ToStringStyle
    public void appendDetail(StringBuffer stringBuffer, String str, Object[] objArr) {
        this.spaces += 2;
        a();
        super.appendDetail(stringBuffer, str, objArr);
        this.spaces -= 2;
        a();
    }

    @Override // org.apache.commons.lang3.builder.ToStringStyle
    public void appendDetail(StringBuffer stringBuffer, String str, short[] sArr) {
        this.spaces += 2;
        a();
        super.appendDetail(stringBuffer, str, sArr);
        this.spaces -= 2;
        a();
    }
}
