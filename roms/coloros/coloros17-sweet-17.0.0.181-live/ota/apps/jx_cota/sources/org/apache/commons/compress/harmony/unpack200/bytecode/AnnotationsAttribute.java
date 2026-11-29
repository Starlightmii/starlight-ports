package org.apache.commons.compress.harmony.unpack200.bytecode;

import java.io.DataOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class AnnotationsAttribute extends Attribute {

    public static class Annotation {
        private final CPUTF8[] elementNames;
        private final ElementValue[] elementValues;
        private int[] nameIndexes;
        private final int numPairs;
        private final CPUTF8 type;
        private int typeIndex;

        public Annotation(int i7, CPUTF8 cputf8, CPUTF8[] cputf8Arr, ElementValue[] elementValueArr) {
            this.numPairs = i7;
            this.type = cputf8;
            this.elementNames = cputf8Arr;
            this.elementValues = elementValueArr;
        }

        public List<Object> getClassFileEntries() {
            ArrayList arrayList = new ArrayList();
            int i7 = 0;
            while (true) {
                CPUTF8[] cputf8Arr = this.elementNames;
                if (i7 >= cputf8Arr.length) {
                    arrayList.add(this.type);
                    return arrayList;
                }
                arrayList.add(cputf8Arr[i7]);
                arrayList.addAll(this.elementValues[i7].getClassFileEntries());
                i7++;
            }
        }

        public int getLength() {
            int length = 4;
            for (int i7 = 0; i7 < this.numPairs; i7++) {
                length = length + 2 + this.elementValues[i7].getLength();
            }
            return length;
        }

        public void resolve(ClassConstantPool classConstantPool) {
            this.type.resolve(classConstantPool);
            this.typeIndex = classConstantPool.indexOf(this.type);
            this.nameIndexes = new int[this.numPairs];
            int i7 = 0;
            while (true) {
                CPUTF8[] cputf8Arr = this.elementNames;
                if (i7 >= cputf8Arr.length) {
                    return;
                }
                cputf8Arr[i7].resolve(classConstantPool);
                this.nameIndexes[i7] = classConstantPool.indexOf(this.elementNames[i7]);
                this.elementValues[i7].resolve(classConstantPool);
                i7++;
            }
        }

        public void writeBody(DataOutputStream dataOutputStream) throws IOException {
            dataOutputStream.writeShort(this.typeIndex);
            dataOutputStream.writeShort(this.numPairs);
            for (int i7 = 0; i7 < this.numPairs; i7++) {
                dataOutputStream.writeShort(this.nameIndexes[i7]);
                this.elementValues[i7].writeBody(dataOutputStream);
            }
        }
    }

    public static class ElementValue {
        private int constantValueIndex = -1;
        private final int tag;
        private final Object value;

        public ElementValue(int i7, Object obj) {
            this.tag = i7;
            this.value = obj;
        }

        public List<Object> getClassFileEntries() {
            ArrayList arrayList = new ArrayList(1);
            Object obj = this.value;
            if (obj instanceof CPNameAndType) {
                arrayList.add(((CPNameAndType) obj).name);
                arrayList.add(((CPNameAndType) this.value).descriptor);
                return arrayList;
            }
            if (obj instanceof ClassFileEntry) {
                arrayList.add(obj);
                return arrayList;
            }
            if (obj instanceof ElementValue[]) {
                for (ElementValue elementValue : (ElementValue[]) obj) {
                    arrayList.addAll(elementValue.getClassFileEntries());
                }
            } else if (obj instanceof Annotation) {
                arrayList.addAll(((Annotation) obj).getClassFileEntries());
            }
            return arrayList;
        }

        public int getLength() {
            int i7 = this.tag;
            if (i7 == 64) {
                return ((Annotation) this.value).getLength() + 1;
            }
            int length = 3;
            if (i7 != 70 && i7 != 83 && i7 != 99) {
                if (i7 == 101) {
                    return 5;
                }
                if (i7 != 115 && i7 != 73 && i7 != 74 && i7 != 90) {
                    if (i7 == 91) {
                        for (ElementValue elementValue : (ElementValue[]) this.value) {
                            length += elementValue.getLength();
                        }
                        return length;
                    }
                    switch (i7) {
                        case 66:
                        case 67:
                        case 68:
                            break;
                        default:
                            return 0;
                    }
                }
            }
            return 3;
        }

        public void resolve(ClassConstantPool classConstantPool) {
            Object obj = this.value;
            if (obj instanceof CPConstant) {
                ((CPConstant) obj).resolve(classConstantPool);
                this.constantValueIndex = classConstantPool.indexOf((CPConstant) this.value);
                return;
            }
            if (obj instanceof CPClass) {
                ((CPClass) obj).resolve(classConstantPool);
                this.constantValueIndex = classConstantPool.indexOf((CPClass) this.value);
                return;
            }
            if (obj instanceof CPUTF8) {
                ((CPUTF8) obj).resolve(classConstantPool);
                this.constantValueIndex = classConstantPool.indexOf((CPUTF8) this.value);
                return;
            }
            if (obj instanceof CPNameAndType) {
                ((CPNameAndType) obj).resolve(classConstantPool);
                return;
            }
            if (obj instanceof Annotation) {
                ((Annotation) obj).resolve(classConstantPool);
                return;
            }
            if (obj instanceof ElementValue[]) {
                for (ElementValue elementValue : (ElementValue[]) obj) {
                    elementValue.resolve(classConstantPool);
                }
            }
        }

        public void writeBody(DataOutputStream dataOutputStream) throws IOException {
            dataOutputStream.writeByte(this.tag);
            int i7 = this.constantValueIndex;
            if (i7 != -1) {
                dataOutputStream.writeShort(i7);
                return;
            }
            Object obj = this.value;
            if (obj instanceof CPNameAndType) {
                ((CPNameAndType) obj).writeBody(dataOutputStream);
                return;
            }
            if (obj instanceof Annotation) {
                ((Annotation) obj).writeBody(dataOutputStream);
                return;
            }
            if (!(obj instanceof ElementValue[])) {
                throw new Error("");
            }
            ElementValue[] elementValueArr = (ElementValue[]) obj;
            dataOutputStream.writeShort(elementValueArr.length);
            for (ElementValue elementValue : elementValueArr) {
                elementValue.writeBody(dataOutputStream);
            }
        }
    }

    public AnnotationsAttribute(CPUTF8 cputf8) {
        super(cputf8);
    }
}
