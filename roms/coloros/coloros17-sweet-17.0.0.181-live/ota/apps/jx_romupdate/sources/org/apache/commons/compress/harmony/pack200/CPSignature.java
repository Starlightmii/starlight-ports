package org.apache.commons.compress.harmony.pack200;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public class CPSignature extends ConstantPoolEntry implements Comparable {
    private final List<CPClass> classes;
    private final boolean formStartsWithBracket;
    private final String signature;
    private final CPUTF8 signatureForm;

    public CPSignature(String str, CPUTF8 cputf8, List<CPClass> list) {
        this.signature = str;
        this.signatureForm = cputf8;
        this.classes = list;
        this.formStartsWithBracket = cputf8.toString().startsWith("(");
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        CPSignature cPSignature = (CPSignature) obj;
        if (this.signature.equals(cPSignature.signature)) {
            return 0;
        }
        boolean z = this.formStartsWithBracket;
        if (z && !cPSignature.formStartsWithBracket) {
            return 1;
        }
        if (cPSignature.formStartsWithBracket && !z) {
            return -1;
        }
        int size = this.classes.size() - cPSignature.classes.size();
        List<CPClass> list = this.classes;
        if (size != 0) {
            return list.size() - cPSignature.classes.size();
        }
        if (list.size() > 0) {
            for (int size2 = this.classes.size() - 1; size2 >= 0; size2--) {
                int iCompareTo = this.classes.get(size2).compareTo(cPSignature.classes.get(size2));
                if (iCompareTo != 0) {
                    return iCompareTo;
                }
            }
        }
        return this.signature.compareTo(cPSignature.signature);
    }

    public List<CPClass> getClasses() {
        return this.classes;
    }

    public int getIndexInCpUtf8() {
        return this.signatureForm.getIndex();
    }

    public CPUTF8 getSignatureForm() {
        return this.signatureForm;
    }

    public String getUnderlyingString() {
        return this.signature;
    }

    public String toString() {
        return this.signature;
    }
}
