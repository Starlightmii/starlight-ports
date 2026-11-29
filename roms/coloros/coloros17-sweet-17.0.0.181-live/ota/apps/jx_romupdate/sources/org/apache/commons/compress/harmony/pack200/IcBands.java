package org.apache.commons.compress.harmony.pack200;

import defpackage.a9;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;
import org.apache.commons.compress.harmony.unpack200.IcTuple;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public class IcBands extends BandSet {
    private int bit16Count;
    private final CpBands cpBands;
    private final Set<a> innerClasses;
    private final Map<String, List<a>> outerToInner;

    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    public static class a implements Comparable {
        protected CPClass C;
        protected CPClass C2;
        protected int F;
        protected CPUTF8 N;

        public a(CPClass cPClass, int i, CPClass cPClass2, CPUTF8 cputf8) {
            this.C = cPClass;
            this.F = i;
            this.C2 = cPClass2;
            this.N = cputf8;
        }

        @Override // java.lang.Comparable
        public int compareTo(a aVar) {
            return this.C.compareTo(aVar.C);
        }

        public boolean equals(Object obj) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (this.C.equals(aVar.C) && this.F == aVar.F && Objects.equals(this.C2, aVar.C2) && Objects.equals(this.N, aVar.N)) {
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
    }

    public IcBands(SegmentHeader segmentHeader, CpBands cpBands, int i) {
        super(i, segmentHeader);
        this.innerClasses = new TreeSet();
        this.outerToInner = new HashMap();
        this.cpBands = cpBands;
    }

    private void addToMap(String str, a aVar) {
        List<a> arrayList = this.outerToInner.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.outerToInner.put(str, arrayList);
        } else {
            Iterator<a> it = arrayList.iterator();
            while (it.hasNext()) {
                if (aVar.equals(it.next())) {
                    return;
                }
            }
        }
        arrayList.add(aVar);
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

    public void addInnerClass(String str, String str2, String str3, int i) {
        if (str2 == null && str3 == null) {
            a aVar = new a(this.cpBands.getCPClass(str), i, null, null);
            addToMap(getOuter(str), aVar);
            this.innerClasses.add(aVar);
            return;
        }
        boolean zNamesArePredictable = namesArePredictable(str, str2, str3);
        CpBands cpBands = this.cpBands;
        if (zNamesArePredictable) {
            a aVar2 = new a(cpBands.getCPClass(str), i, null, null);
            addToMap(str2, aVar2);
            this.innerClasses.add(aVar2);
        } else {
            a aVar3 = new a(cpBands.getCPClass(str), i | IcTuple.NESTED_CLASS_FLAG, this.cpBands.getCPClass(str2), this.cpBands.getCPUtf8(str3));
            if (this.innerClasses.add(aVar3)) {
                this.bit16Count++;
                addToMap(str2, aVar3);
            }
        }
    }

    public void finaliseBands() {
        this.segmentHeader.setIc_count(this.innerClasses.size());
    }

    public a getIcTuple(CPClass cPClass) {
        for (a aVar : this.innerClasses) {
            if (aVar.C.equals(cPClass)) {
                return aVar;
            }
        }
        return null;
    }

    public List<a> getInnerClassesForOuter(String str) {
        return this.outerToInner.get(str);
    }

    @Override // org.apache.commons.compress.harmony.pack200.BandSet
    public void pack(OutputStream outputStream) {
        PackingUtils.log("Writing internal class bands...");
        int size = this.innerClasses.size();
        int[] iArr = new int[size];
        int size2 = this.innerClasses.size();
        int[] iArr2 = new int[size2];
        int i = this.bit16Count;
        int[] iArr3 = new int[i];
        int[] iArr4 = new int[i];
        ArrayList arrayList = new ArrayList(this.innerClasses);
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            a aVar = (a) arrayList.get(i3);
            iArr[i3] = aVar.C.getIndex();
            int i4 = aVar.F;
            iArr2[i3] = i4;
            if ((i4 & IcTuple.NESTED_CLASS_FLAG) != 0) {
                CPClass cPClass = aVar.C2;
                iArr3[i2] = cPClass == null ? 0 : cPClass.getIndex() + 1;
                CPUTF8 cputf8 = aVar.N;
                iArr4[i2] = cputf8 == null ? 0 : cputf8.getIndex() + 1;
                i2++;
            }
        }
        byte[] bArrEncodeBandInt = encodeBandInt("ic_this_class", iArr, Codec.UDELTA5);
        a9.j(a9.g(outputStream, bArrEncodeBandInt, "Wrote "), bArrEncodeBandInt.length, " bytes from ic_this_class[", size, "]");
        byte[] bArrEncodeBandInt2 = encodeBandInt("ic_flags", iArr2, Codec.UNSIGNED5);
        a9.j(a9.g(outputStream, bArrEncodeBandInt2, "Wrote "), bArrEncodeBandInt2.length, " bytes from ic_flags[", size2, "]");
        BHSDCodec bHSDCodec = Codec.DELTA5;
        byte[] bArrEncodeBandInt3 = encodeBandInt("ic_outer_class", iArr3, bHSDCodec);
        a9.j(a9.g(outputStream, bArrEncodeBandInt3, "Wrote "), bArrEncodeBandInt3.length, " bytes from ic_outer_class[", i, "]");
        byte[] bArrEncodeBandInt4 = encodeBandInt("ic_name", iArr4, bHSDCodec);
        a9.j(a9.g(outputStream, bArrEncodeBandInt4, "Wrote "), bArrEncodeBandInt4.length, " bytes from ic_name[", i, "]");
    }
}
