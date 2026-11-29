package org.apache.commons.io;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
public class EndianUtils {
    private static int read(InputStream inputStream) throws IOException {
        int i7 = inputStream.read();
        if (-1 != i7) {
            return i7;
        }
        throw new EOFException("Unexpected EOF reached");
    }

    public static double readSwappedDouble(byte[] bArr, int i7) {
        return Double.longBitsToDouble(readSwappedLong(bArr, i7));
    }

    public static float readSwappedFloat(byte[] bArr, int i7) {
        return Float.intBitsToFloat(readSwappedInteger(bArr, i7));
    }

    public static int readSwappedInteger(byte[] bArr, int i7) {
        return (bArr[i7] & 255) + ((bArr[i7 + 1] & 255) << 8) + ((bArr[i7 + 2] & 255) << 16) + ((bArr[i7 + 3] & 255) << 24);
    }

    public static long readSwappedLong(byte[] bArr, int i7) {
        return (((long) readSwappedInteger(bArr, i7 + 4)) << 32) + (((long) readSwappedInteger(bArr, i7)) & 4294967295L);
    }

    public static short readSwappedShort(byte[] bArr, int i7) {
        return (short) ((bArr[i7] & 255) + ((bArr[i7 + 1] & 255) << 8));
    }

    public static long readSwappedUnsignedInteger(byte[] bArr, int i7) {
        return (((long) (bArr[i7 + 3] & 255)) << 24) + (((long) ((bArr[i7] & 255) + ((bArr[i7 + 1] & 255) << 8) + ((bArr[i7 + 2] & 255) << 16))) & 4294967295L);
    }

    public static int readSwappedUnsignedShort(byte[] bArr, int i7) {
        return (bArr[i7] & 255) + ((bArr[i7 + 1] & 255) << 8);
    }

    public static double swapDouble(double d) {
        return Double.longBitsToDouble(swapLong(Double.doubleToLongBits(d)));
    }

    public static float swapFloat(float f2) {
        return Float.intBitsToFloat(swapInteger(Float.floatToIntBits(f2)));
    }

    public static int swapInteger(int i7) {
        return ((i7 & 255) << 24) + (((i7 >> 8) & 255) << 16) + (((i7 >> 16) & 255) << 8) + ((i7 >> 24) & 255);
    }

    public static long swapLong(long j) {
        return ((j & 255) << 56) + (((j >> 8) & 255) << 48) + (((j >> 16) & 255) << 40) + (((j >> 24) & 255) << 32) + (((j >> 32) & 255) << 24) + (((j >> 40) & 255) << 16) + (((j >> 48) & 255) << 8) + ((j >> 56) & 255);
    }

    public static short swapShort(short s9) {
        return (short) (((s9 & 255) << 8) + ((s9 >> 8) & 255));
    }

    public static void writeSwappedDouble(byte[] bArr, int i7, double d) {
        writeSwappedLong(bArr, i7, Double.doubleToLongBits(d));
    }

    public static void writeSwappedFloat(byte[] bArr, int i7, float f2) {
        writeSwappedInteger(bArr, i7, Float.floatToIntBits(f2));
    }

    public static void writeSwappedInteger(byte[] bArr, int i7, int i10) {
        bArr[i7] = (byte) (i10 & 255);
        bArr[i7 + 1] = (byte) ((i10 >> 8) & 255);
        bArr[i7 + 2] = (byte) ((i10 >> 16) & 255);
        bArr[i7 + 3] = (byte) ((i10 >> 24) & 255);
    }

    public static void writeSwappedLong(byte[] bArr, int i7, long j) {
        bArr[i7] = (byte) (j & 255);
        bArr[i7 + 1] = (byte) ((j >> 8) & 255);
        bArr[i7 + 2] = (byte) ((j >> 16) & 255);
        bArr[i7 + 3] = (byte) ((j >> 24) & 255);
        bArr[i7 + 4] = (byte) ((j >> 32) & 255);
        bArr[i7 + 5] = (byte) ((j >> 40) & 255);
        bArr[i7 + 6] = (byte) ((j >> 48) & 255);
        bArr[i7 + 7] = (byte) ((j >> 56) & 255);
    }

    public static void writeSwappedShort(byte[] bArr, int i7, short s9) {
        bArr[i7] = (byte) (s9 & 255);
        bArr[i7 + 1] = (byte) ((s9 >> 8) & 255);
    }

    public static double readSwappedDouble(InputStream inputStream) {
        return Double.longBitsToDouble(readSwappedLong(inputStream));
    }

    public static float readSwappedFloat(InputStream inputStream) {
        return Float.intBitsToFloat(readSwappedInteger(inputStream));
    }

    public static int readSwappedInteger(InputStream inputStream) throws IOException {
        return (read(inputStream) & 255) + ((read(inputStream) & 255) << 8) + ((read(inputStream) & 255) << 16) + ((read(inputStream) & 255) << 24);
    }

    public static short readSwappedShort(InputStream inputStream) {
        return (short) ((read(inputStream) & 255) + ((read(inputStream) & 255) << 8));
    }

    public static int readSwappedUnsignedShort(InputStream inputStream) throws IOException {
        return (read(inputStream) & 255) + ((read(inputStream) & 255) << 8);
    }

    public static void writeSwappedDouble(OutputStream outputStream, double d) throws IOException {
        writeSwappedLong(outputStream, Double.doubleToLongBits(d));
    }

    public static void writeSwappedFloat(OutputStream outputStream, float f2) throws IOException {
        writeSwappedInteger(outputStream, Float.floatToIntBits(f2));
    }

    public static long readSwappedLong(InputStream inputStream) {
        byte[] bArr = new byte[8];
        for (int i7 = 0; i7 < 8; i7++) {
            bArr[i7] = (byte) read(inputStream);
        }
        return readSwappedLong(bArr, 0);
    }

    public static long readSwappedUnsignedInteger(InputStream inputStream) throws IOException {
        return (((long) (read(inputStream) & 255)) << 24) + (((long) ((read(inputStream) & 255) + ((read(inputStream) & 255) << 8) + ((read(inputStream) & 255) << 16))) & 4294967295L);
    }

    public static void writeSwappedShort(OutputStream outputStream, short s9) throws IOException {
        outputStream.write((byte) (s9 & 255));
        outputStream.write((byte) ((s9 >> 8) & 255));
    }

    public static void writeSwappedInteger(OutputStream outputStream, int i7) throws IOException {
        outputStream.write((byte) (i7 & 255));
        outputStream.write((byte) ((i7 >> 8) & 255));
        outputStream.write((byte) ((i7 >> 16) & 255));
        outputStream.write((byte) ((i7 >> 24) & 255));
    }

    public static void writeSwappedLong(OutputStream outputStream, long j) throws IOException {
        outputStream.write((byte) (j & 255));
        outputStream.write((byte) ((j >> 8) & 255));
        outputStream.write((byte) ((j >> 16) & 255));
        outputStream.write((byte) ((j >> 24) & 255));
        outputStream.write((byte) ((j >> 32) & 255));
        outputStream.write((byte) ((j >> 40) & 255));
        outputStream.write((byte) ((j >> 48) & 255));
        outputStream.write((byte) ((j >> 56) & 255));
    }
}
