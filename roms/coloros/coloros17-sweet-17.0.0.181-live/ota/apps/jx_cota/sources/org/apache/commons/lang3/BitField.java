package org.apache.commons.lang3;

/* JADX INFO: loaded from: classes.dex */
public class BitField {
    private final int mask;
    private final int shiftCount;

    public BitField(int i7) {
        this.mask = i7;
        this.shiftCount = i7 == 0 ? 0 : Integer.numberOfTrailingZeros(i7);
    }

    public int clear(int i7) {
        return (~this.mask) & i7;
    }

    public byte clearByte(byte b10) {
        return (byte) clear(b10);
    }

    public short clearShort(short s9) {
        return (short) clear(s9);
    }

    public int getRawValue(int i7) {
        return this.mask & i7;
    }

    public short getShortRawValue(short s9) {
        return (short) getRawValue(s9);
    }

    public short getShortValue(short s9) {
        return (short) getValue(s9);
    }

    public int getValue(int i7) {
        return getRawValue(i7) >> this.shiftCount;
    }

    public boolean isAllSet(int i7) {
        int i10 = this.mask;
        return (i7 & i10) == i10;
    }

    public boolean isSet(int i7) {
        return (this.mask & i7) != 0;
    }

    public int set(int i7) {
        return this.mask | i7;
    }

    public int setBoolean(int i7, boolean z10) {
        return z10 ? set(i7) : clear(i7);
    }

    public byte setByte(byte b10) {
        return (byte) set(b10);
    }

    public byte setByteBoolean(byte b10, boolean z10) {
        return z10 ? setByte(b10) : clearByte(b10);
    }

    public short setShort(short s9) {
        return (short) set(s9);
    }

    public short setShortBoolean(short s9, boolean z10) {
        return z10 ? setShort(s9) : clearShort(s9);
    }

    public short setShortValue(short s9, short s10) {
        return (short) setValue(s9, s10);
    }

    public int setValue(int i7, int i10) {
        int i11 = this.mask;
        return ((i10 << this.shiftCount) & i11) | (i7 & (~i11));
    }
}
