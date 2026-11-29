package org.apache.commons.compress.harmony.pack200;

import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes.dex */
public class IcBands extends BandSet {
    private int bit16Count;
    private final CpBands cpBands;
    private final Set<IcTuple> innerClasses;
    private final Map<String, List<IcTuple>> outerToInner;

    public static class IcTuple implements Comparable<IcTuple> {
        protected CPClass C;
        protected CPClass C2;
        protected int F;
        protected CPUTF8 N;

        public IcTuple(CPClass cPClass, int i7, CPClass cPClass2, CPUTF8 cputf8) {
            this.C = cPClass;
            this.F = i7;
            this.C2 = cPClass2;
            this.N = cputf8;
        }

        public boolean equals(Object obj) {
            if (obj instanceof IcTuple) {
                IcTuple icTuple = (IcTuple) obj;
                if (this.C.equals(icTuple.C) && this.F == icTuple.F && Objects.equals(this.C2, icTuple.C2) && Objects.equals(this.N, icTuple.N)) {
                    return true;
                }
            }
            return false;
        }

        public boolean isAnonymous() {
            String string = this.C.toString();
            return Character.isDigit(string.substring(string.lastIndexOf(36) + 1).charAt(0));
        }

        public String toString() {
            return this.C.toString();
        }

        @Override // java.lang.Comparable
        public int compareTo(IcTuple icTuple) {
            return this.C.compareTo(icTuple.C);
        }
    }

    public IcBands(SegmentHeader segmentHeader, CpBands cpBands, int i7) {
        super(i7, segmentHeader);
        this.innerClasses = new TreeSet();
        this.outerToInner = new HashMap();
        this.cpBands = cpBands;
    }

    private void addToMap(String str, IcTuple icTuple) {
        List<IcTuple> arrayList = this.outerToInner.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.outerToInner.put(str, arrayList);
        } else {
            Iterator<IcTuple> it = arrayList.iterator();
            while (it.hasNext()) {
                if (icTuple.equals(it.next())) {
                    return;
                }
            }
        }
        arrayList.add(icTuple);
    }

    private String getOuter(String str) {
        return str.substring(0, str.lastIndexOf(36));
    }

    private boolean namesArePredictable(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder();
        sb.append(str2);
        sb.append('$');
        sb.append(str3);
        return str.equals(sb.toString()) && str3.indexOf(36) == -1;
    }

    public void addInnerClass(String str, String str2, String str3, int i7) {
        if (str2 == null && str3 == null) {
            IcTuple icTuple = new IcTuple(this.cpBands.getCPClass(str), i7, null, null);
            addToMap(getOuter(str), icTuple);
            this.innerClasses.add(icTuple);
        } else if (namesArePredictable(str, str2, str3)) {
            IcTuple icTuple2 = new IcTuple(this.cpBands.getCPClass(str), i7, null, null);
            addToMap(str2, icTuple2);
            this.innerClasses.add(icTuple2);
        } else {
            IcTuple icTuple3 = new IcTuple(this.cpBands.getCPClass(str), i7 | org.apache.commons.compress.harmony.unpack200.IcTuple.NESTED_CLASS_FLAG, this.cpBands.getCPClass(str2), this.cpBands.getCPUtf8(str3));
            if (this.innerClasses.add(icTuple3)) {
                this.bit16Count++;
                addToMap(str2, icTuple3);
            }
        }
    }

    public void finaliseBands() {
        this.segmentHeader.setIc_count(this.innerClasses.size());
    }

    public IcTuple getIcTuple(CPClass cPClass) {
        for (IcTuple icTuple : this.innerClasses) {
            if (icTuple.C.equals(cPClass)) {
                return icTuple;
            }
        }
        return null;
    }

    public List<IcTuple> getInnerClassesForOuter(String str) {
        return this.outerToInner.get(str);
    }

    @Override // org.apache.commons.compress.harmony.pack200.BandSet
    public void pack(OutputStream outputStream) {
        PackingUtils.log("Writing internal class bands...");
        int size = this.innerClasses.size();
        int[] iArr = new int[size];
        int size2 = this.innerClasses.size();
        int[] iArr2 = new int[size2];
        int i7 = this.bit16Count;
        int[] iArr3 = new int[i7];
        int[] iArr4 = new int[i7];
        ArrayList arrayList = new ArrayList(this.innerClasses);
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            IcTuple icTuple = (IcTuple) arrayList.get(i11);
            iArr[i11] = icTuple.C.getIndex();
            int i12 = icTuple.F;
            iArr2[i11] = i12;
            if ((i12 & org.apache.commons.compress.harmony.unpack200.IcTuple.NESTED_CLASS_FLAG) != 0) {
                CPClass cPClass = icTuple.C2;
                iArr3[i10] = cPClass == null ? 0 : cPClass.getIndex() + 1;
                CPUTF8 cputf8 = icTuple.N;
                iArr4[i10] = cputf8 == null ? 0 : cputf8.getIndex() + 1;
                i10++;
            }
        }
        byte[] bArrEncodeBandInt = encodeBandInt("ic_this_class", iArr, Codec.UDELTA5);
        okio.a.r(okio.a.n(outputStream, bArrEncodeBandInt, "Wrote "), bArrEncodeBandInt.length, " bytes from ic_this_class[", size, "]");
        byte[] bArrEncodeBandInt2 = encodeBandInt("ic_flags", iArr2, Codec.UNSIGNED5);
        okio.a.r(okio.a.n(outputStream, bArrEncodeBandInt2, "Wrote "), bArrEncodeBandInt2.length, " bytes from ic_flags[", size2, "]");
        BHSDCodec bHSDCodec = Codec.DELTA5;
        byte[] bArrEncodeBandInt3 = encodeBandInt("ic_outer_class", iArr3, bHSDCodec);
        okio.a.r(okio.a.n(outputStream, bArrEncodeBandInt3, "Wrote "), bArrEncodeBandInt3.length, " bytes from ic_outer_class[", i7, "]");
        byte[] bArrEncodeBandInt4 = encodeBandInt("ic_name", iArr4, bHSDCodec);
        okio.a.r(okio.a.n(outputStream, bArrEncodeBandInt4, "Wrote "), bArrEncodeBandInt4.length, " bytes from ic_name[", i7, "]");
    }
}
