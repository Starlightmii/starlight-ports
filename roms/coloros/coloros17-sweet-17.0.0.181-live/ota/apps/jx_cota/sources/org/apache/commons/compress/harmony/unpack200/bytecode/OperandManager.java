package org.apache.commons.compress.harmony.unpack200.bytecode;

import org.apache.commons.compress.harmony.unpack200.Segment;
import org.apache.commons.compress.harmony.unpack200.SegmentConstantPool;

/* JADX INFO: loaded from: classes.dex */
public class OperandManager {
    int[] bcByte;
    int bcByteIndex;
    int[] bcCaseCount;
    int bcCaseCountIndex;
    int[] bcCaseValue;
    int bcCaseValueIndex;
    int[] bcClassRef;
    int bcClassRefIndex;
    int[] bcDoubleRef;
    int bcDoubleRefIndex;
    int[] bcFieldRef;
    int bcFieldRefIndex;
    int[] bcFloatRef;
    int bcFloatRefIndex;
    int[] bcIMethodRef;
    int bcIMethodRefIndex;
    int[] bcInitRef;
    int bcInitRefIndex;
    int[] bcIntRef;
    int bcIntRefIndex;
    int[] bcLabel;
    int bcLabelIndex;
    int[] bcLocal;
    int bcLocalIndex;
    int[] bcLongRef;
    int bcLongRefIndex;
    int[] bcMethodRef;
    int bcMethodRefIndex;
    int[] bcShort;
    int bcShortIndex;
    int[] bcStringRef;
    int bcStringRefIndex;
    int[] bcSuperField;
    int bcSuperFieldIndex;
    int[] bcSuperMethod;
    int bcSuperMethodIndex;
    int[] bcThisField;
    int bcThisFieldIndex;
    int[] bcThisMethod;
    int bcThisMethodIndex;
    String currentClass;
    String newClass;
    Segment segment;
    String superClass;
    int wideByteCodeIndex;
    int[] wideByteCodes;

    public OperandManager(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4, int[] iArr5, int[] iArr6, int[] iArr7, int[] iArr8, int[] iArr9, int[] iArr10, int[] iArr11, int[] iArr12, int[] iArr13, int[] iArr14, int[] iArr15, int[] iArr16, int[] iArr17, int[] iArr18, int[] iArr19, int[] iArr20, int[] iArr21) {
        this.bcCaseCount = iArr;
        this.bcCaseValue = iArr2;
        this.bcByte = iArr3;
        this.bcShort = iArr4;
        this.bcLocal = iArr5;
        this.bcLabel = iArr6;
        this.bcIntRef = iArr7;
        this.bcFloatRef = iArr8;
        this.bcLongRef = iArr9;
        this.bcDoubleRef = iArr10;
        this.bcStringRef = iArr11;
        this.bcClassRef = iArr12;
        this.bcFieldRef = iArr13;
        this.bcMethodRef = iArr14;
        this.bcIMethodRef = iArr15;
        this.bcThisField = iArr16;
        this.bcSuperField = iArr17;
        this.bcThisMethod = iArr18;
        this.bcSuperMethod = iArr19;
        this.bcInitRef = iArr20;
        this.wideByteCodes = iArr21;
    }

    public String getCurrentClass() {
        String str = this.currentClass;
        if (str != null) {
            return str;
        }
        throw new Error("Current class not set yet");
    }

    public String getNewClass() {
        String str = this.newClass;
        if (str != null) {
            return str;
        }
        throw new Error("New class not set yet");
    }

    public String getSuperClass() {
        String str = this.superClass;
        if (str != null) {
            return str;
        }
        throw new Error("SuperClass not set yet");
    }

    public SegmentConstantPool globalConstantPool() {
        return this.segment.getConstantPool();
    }

    public int nextByte() {
        int[] iArr = this.bcByte;
        int i7 = this.bcByteIndex;
        this.bcByteIndex = i7 + 1;
        return iArr[i7];
    }

    public int nextCaseCount() {
        int[] iArr = this.bcCaseCount;
        int i7 = this.bcCaseCountIndex;
        this.bcCaseCountIndex = i7 + 1;
        return iArr[i7];
    }

    public int nextCaseValues() {
        int[] iArr = this.bcCaseValue;
        int i7 = this.bcCaseValueIndex;
        this.bcCaseValueIndex = i7 + 1;
        return iArr[i7];
    }

    public int nextClassRef() {
        int[] iArr = this.bcClassRef;
        int i7 = this.bcClassRefIndex;
        this.bcClassRefIndex = i7 + 1;
        return iArr[i7];
    }

    public int nextDoubleRef() {
        int[] iArr = this.bcDoubleRef;
        int i7 = this.bcDoubleRefIndex;
        this.bcDoubleRefIndex = i7 + 1;
        return iArr[i7];
    }

    public int nextFieldRef() {
        int[] iArr = this.bcFieldRef;
        int i7 = this.bcFieldRefIndex;
        this.bcFieldRefIndex = i7 + 1;
        return iArr[i7];
    }

    public int nextFloatRef() {
        int[] iArr = this.bcFloatRef;
        int i7 = this.bcFloatRefIndex;
        this.bcFloatRefIndex = i7 + 1;
        return iArr[i7];
    }

    public int nextIMethodRef() {
        int[] iArr = this.bcIMethodRef;
        int i7 = this.bcIMethodRefIndex;
        this.bcIMethodRefIndex = i7 + 1;
        return iArr[i7];
    }

    public int nextInitRef() {
        int[] iArr = this.bcInitRef;
        int i7 = this.bcInitRefIndex;
        this.bcInitRefIndex = i7 + 1;
        return iArr[i7];
    }

    public int nextIntRef() {
        int[] iArr = this.bcIntRef;
        int i7 = this.bcIntRefIndex;
        this.bcIntRefIndex = i7 + 1;
        return iArr[i7];
    }

    public int nextLabel() {
        int[] iArr = this.bcLabel;
        int i7 = this.bcLabelIndex;
        this.bcLabelIndex = i7 + 1;
        return iArr[i7];
    }

    public int nextLocal() {
        int[] iArr = this.bcLocal;
        int i7 = this.bcLocalIndex;
        this.bcLocalIndex = i7 + 1;
        return iArr[i7];
    }

    public int nextLongRef() {
        int[] iArr = this.bcLongRef;
        int i7 = this.bcLongRefIndex;
        this.bcLongRefIndex = i7 + 1;
        return iArr[i7];
    }

    public int nextMethodRef() {
        int[] iArr = this.bcMethodRef;
        int i7 = this.bcMethodRefIndex;
        this.bcMethodRefIndex = i7 + 1;
        return iArr[i7];
    }

    public int nextShort() {
        int[] iArr = this.bcShort;
        int i7 = this.bcShortIndex;
        this.bcShortIndex = i7 + 1;
        return iArr[i7];
    }

    public int nextStringRef() {
        int[] iArr = this.bcStringRef;
        int i7 = this.bcStringRefIndex;
        this.bcStringRefIndex = i7 + 1;
        return iArr[i7];
    }

    public int nextSuperFieldRef() {
        int[] iArr = this.bcSuperField;
        int i7 = this.bcSuperFieldIndex;
        this.bcSuperFieldIndex = i7 + 1;
        return iArr[i7];
    }

    public int nextSuperMethodRef() {
        int[] iArr = this.bcSuperMethod;
        int i7 = this.bcSuperMethodIndex;
        this.bcSuperMethodIndex = i7 + 1;
        return iArr[i7];
    }

    public int nextThisFieldRef() {
        int[] iArr = this.bcThisField;
        int i7 = this.bcThisFieldIndex;
        this.bcThisFieldIndex = i7 + 1;
        return iArr[i7];
    }

    public int nextThisMethodRef() {
        int[] iArr = this.bcThisMethod;
        int i7 = this.bcThisMethodIndex;
        this.bcThisMethodIndex = i7 + 1;
        return iArr[i7];
    }

    public int nextWideByteCode() {
        int[] iArr = this.wideByteCodes;
        int i7 = this.wideByteCodeIndex;
        this.wideByteCodeIndex = i7 + 1;
        return iArr[i7];
    }

    public void setCurrentClass(String str) {
        this.currentClass = str;
    }

    public void setNewClass(String str) {
        this.newClass = str;
    }

    public void setSegment(Segment segment) {
        this.segment = segment;
    }

    public void setSuperClass(String str) {
        this.superClass = str;
    }
}
