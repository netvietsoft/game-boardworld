package com.badlogic.gdx.utils;

import androidx.core.app.NotificationCompat;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.shadow.okhttp3.HttpUrl;
import com.ironsource.U3;
import com.vungle.ads.internal.protos.Sdk;
import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public class JsonValue implements Iterable<JsonValue> {
    public JsonValue child;
    private double doubleValue;
    public JsonValue last;
    private long longValue;
    public String name;
    public JsonValue next;
    public JsonValue parent;
    public JsonValue prev;
    public int size;
    private String stringValue;
    private ValueType type;

    public class JsonIterator implements Iterator<JsonValue>, Iterable<JsonValue> {
        JsonValue current;
        JsonValue entry;

        public JsonIterator() {
            this.entry = JsonValue.this.child;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.entry != null;
        }

        @Override // java.lang.Iterable
        public Iterator<JsonValue> iterator() {
            return this;
        }

        @Override // java.util.Iterator
        public void remove() {
            this.current.remove();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.Iterator
        public JsonValue next() {
            JsonValue jsonValue = this.entry;
            this.current = jsonValue;
            if (jsonValue == null) {
                throw new NoSuchElementException();
            }
            this.entry = jsonValue.next;
            return jsonValue;
        }
    }

    public static class PrettyPrintSettings {
        public JsonWriter.OutputType outputType;
        public int singleLineColumns;
        public boolean wrapNumericArrays;
    }

    public enum ValueType {
        object,
        array,
        stringValue,
        doubleValue,
        longValue,
        booleanValue,
        nullValue
    }

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f33573a;

        static {
            int[] iArr = new int[ValueType.values().length];
            f33573a = iArr;
            try {
                iArr[ValueType.stringValue.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f33573a[ValueType.doubleValue.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f33573a[ValueType.longValue.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f33573a[ValueType.booleanValue.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f33573a[ValueType.nullValue.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public JsonValue(ValueType valueType) {
        this.type = valueType;
    }

    private static void indent(int i10, StringBuilder sb) {
        for (int i11 = 0; i11 < i10; i11++) {
            sb.append('\t');
        }
    }

    private static boolean isFlat(JsonValue jsonValue) {
        for (JsonValue jsonValue2 = jsonValue.child; jsonValue2 != null; jsonValue2 = jsonValue2.next) {
            if (jsonValue2.isObject() || jsonValue2.isArray()) {
                return false;
            }
        }
        return true;
    }

    private static boolean isNumeric(JsonValue jsonValue) {
        for (JsonValue jsonValue2 = jsonValue.child; jsonValue2 != null; jsonValue2 = jsonValue2.next) {
            if (!jsonValue2.isNumber()) {
                return false;
            }
        }
        return true;
    }

    public void addChild(String str, JsonValue jsonValue) {
        if (str == null) {
            throw new IllegalArgumentException("name cannot be null.");
        }
        jsonValue.name = str;
        addChild(jsonValue);
    }

    public void addChildFirst(JsonValue jsonValue) {
        if (this.type == ValueType.object && jsonValue.name == null) {
            throw new IllegalStateException("An object child requires a name: " + jsonValue);
        }
        jsonValue.parent = this;
        JsonValue jsonValue2 = this.child;
        jsonValue.next = jsonValue2;
        jsonValue.prev = null;
        if (jsonValue2 == null) {
            this.child = jsonValue;
            this.last = jsonValue;
        } else {
            jsonValue2.prev = jsonValue;
            this.child = jsonValue;
        }
        this.size++;
    }

    public boolean asBoolean() {
        int i10 = a.f33573a[this.type.ordinal()];
        if (i10 == 1) {
            return this.stringValue.equalsIgnoreCase(com.ironsource.mediationsdk.metadata.a.f51528h);
        }
        if (i10 == 2) {
            return this.doubleValue != 0.0d;
        }
        if (i10 == 3) {
            return this.longValue != 0;
        }
        if (i10 == 4) {
            return this.longValue != 0;
        }
        throw new IllegalStateException("Value cannot be converted to boolean: " + this.type);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002e  */
    /* JADX WARN: Code duplicated, block: B:17:0x0030  */
    public boolean[] asBooleanArray() {
        boolean z10;
        if (this.type != ValueType.array) {
            throw new IllegalStateException("Value is not an array: " + this.type);
        }
        boolean[] zArr = new boolean[this.size];
        JsonValue jsonValue = this.child;
        int i10 = 0;
        while (jsonValue != null) {
            int i11 = a.f33573a[jsonValue.type.ordinal()];
            if (i11 == 1) {
                z10 = Boolean.parseBoolean(jsonValue.stringValue);
            } else if (i11 != 2) {
                if (i11 != 3) {
                    if (i11 != 4) {
                        throw new IllegalStateException("Value cannot be converted to boolean: " + jsonValue.type);
                    }
                    if (jsonValue.longValue != 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                } else if (jsonValue.longValue == 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else if (jsonValue.doubleValue == 0.0d) {
                z10 = true;
            } else {
                z10 = false;
            }
            zArr[i10] = z10;
            jsonValue = jsonValue.next;
            i10++;
        }
        return zArr;
    }

    public byte asByte() {
        int i10 = a.f33573a[this.type.ordinal()];
        if (i10 == 1) {
            return Byte.parseByte(this.stringValue);
        }
        if (i10 == 2) {
            return (byte) this.doubleValue;
        }
        if (i10 == 3) {
            return (byte) this.longValue;
        }
        if (i10 == 4) {
            return this.longValue != 0 ? (byte) 1 : (byte) 0;
        }
        throw new IllegalStateException("Value cannot be converted to byte: " + this.type);
    }

    public byte[] asByteArray() {
        byte b10;
        int i10;
        if (this.type != ValueType.array) {
            throw new IllegalStateException("Value is not an array: " + this.type);
        }
        byte[] bArr = new byte[this.size];
        JsonValue jsonValue = this.child;
        int i11 = 0;
        while (jsonValue != null) {
            int i12 = a.f33573a[jsonValue.type.ordinal()];
            if (i12 != 1) {
                if (i12 == 2) {
                    i10 = (int) jsonValue.doubleValue;
                } else if (i12 == 3) {
                    i10 = (int) jsonValue.longValue;
                } else {
                    if (i12 != 4) {
                        throw new IllegalStateException("Value cannot be converted to byte: " + jsonValue.type);
                    }
                    b10 = jsonValue.longValue != 0 ? (byte) 1 : (byte) 0;
                }
                b10 = (byte) i10;
            } else {
                b10 = Byte.parseByte(jsonValue.stringValue);
            }
            bArr[i11] = b10;
            jsonValue = jsonValue.next;
            i11++;
        }
        return bArr;
    }

    public char asChar() {
        int i10 = a.f33573a[this.type.ordinal()];
        if (i10 == 1) {
            if (this.stringValue.length() == 0) {
                return (char) 0;
            }
            return this.stringValue.charAt(0);
        }
        if (i10 == 2) {
            return (char) this.doubleValue;
        }
        if (i10 == 3) {
            return (char) this.longValue;
        }
        if (i10 == 4) {
            return this.longValue != 0 ? (char) 1 : (char) 0;
        }
        throw new IllegalStateException("Value cannot be converted to char: " + this.type);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0030  */
    public char[] asCharArray() {
        char cCharAt;
        int i10;
        if (this.type != ValueType.array) {
            throw new IllegalStateException("Value is not an array: " + this.type);
        }
        char[] cArr = new char[this.size];
        JsonValue jsonValue = this.child;
        int i11 = 0;
        while (jsonValue != null) {
            int i12 = a.f33573a[jsonValue.type.ordinal()];
            if (i12 != 1) {
                if (i12 == 2) {
                    i10 = (int) jsonValue.doubleValue;
                } else if (i12 == 3) {
                    i10 = (int) jsonValue.longValue;
                } else {
                    if (i12 != 4) {
                        throw new IllegalStateException("Value cannot be converted to char: " + jsonValue.type);
                    }
                    if (jsonValue.longValue != 0) {
                        cCharAt = 1;
                    } else {
                        cCharAt = 0;
                    }
                }
                cCharAt = (char) i10;
            } else if (jsonValue.stringValue.length() == 0) {
                cCharAt = 0;
            } else {
                cCharAt = jsonValue.stringValue.charAt(0);
            }
            cArr[i11] = cCharAt;
            jsonValue = jsonValue.next;
            i11++;
        }
        return cArr;
    }

    public double asDouble() {
        int i10 = a.f33573a[this.type.ordinal()];
        if (i10 == 1) {
            return Double.parseDouble(this.stringValue);
        }
        if (i10 == 2) {
            return this.doubleValue;
        }
        if (i10 == 3) {
            return this.longValue;
        }
        if (i10 == 4) {
            return this.longValue != 0 ? 1.0d : 0.0d;
        }
        throw new IllegalStateException("Value cannot be converted to double: " + this.type);
    }

    public double[] asDoubleArray() {
        double d10;
        if (this.type != ValueType.array) {
            throw new IllegalStateException("Value is not an array: " + this.type);
        }
        double[] dArr = new double[this.size];
        JsonValue jsonValue = this.child;
        int i10 = 0;
        while (jsonValue != null) {
            int i11 = a.f33573a[jsonValue.type.ordinal()];
            if (i11 == 1) {
                d10 = Double.parseDouble(jsonValue.stringValue);
            } else if (i11 == 2) {
                d10 = jsonValue.doubleValue;
            } else if (i11 == 3) {
                d10 = jsonValue.longValue;
            } else {
                if (i11 != 4) {
                    throw new IllegalStateException("Value cannot be converted to double: " + jsonValue.type);
                }
                d10 = jsonValue.longValue != 0 ? 1.0d : 0.0d;
            }
            dArr[i10] = d10;
            jsonValue = jsonValue.next;
            i10++;
        }
        return dArr;
    }

    public float asFloat() {
        int i10 = a.f33573a[this.type.ordinal()];
        if (i10 == 1) {
            return Float.parseFloat(this.stringValue);
        }
        if (i10 == 2) {
            return (float) this.doubleValue;
        }
        if (i10 == 3) {
            return this.longValue;
        }
        if (i10 == 4) {
            if (this.longValue != 0) {
                return 1.0f;
            }
            return 0.0f;
        }
        throw new IllegalStateException("Value cannot be converted to float: " + this.type);
    }

    public float[] asFloatArray() {
        float f10;
        if (this.type != ValueType.array) {
            throw new IllegalStateException("Value is not an array: " + this.type);
        }
        float[] fArr = new float[this.size];
        JsonValue jsonValue = this.child;
        int i10 = 0;
        while (jsonValue != null) {
            int i11 = a.f33573a[jsonValue.type.ordinal()];
            if (i11 == 1) {
                f10 = Float.parseFloat(jsonValue.stringValue);
            } else if (i11 == 2) {
                f10 = (float) jsonValue.doubleValue;
            } else if (i11 == 3) {
                f10 = jsonValue.longValue;
            } else {
                if (i11 != 4) {
                    throw new IllegalStateException("Value cannot be converted to float: " + jsonValue.type);
                }
                f10 = jsonValue.longValue != 0 ? 1.0f : 0.0f;
            }
            fArr[i10] = f10;
            jsonValue = jsonValue.next;
            i10++;
        }
        return fArr;
    }

    public int asInt() {
        int i10 = a.f33573a[this.type.ordinal()];
        if (i10 == 1) {
            return Integer.parseInt(this.stringValue);
        }
        if (i10 == 2) {
            return (int) this.doubleValue;
        }
        if (i10 == 3) {
            return (int) this.longValue;
        }
        if (i10 == 4) {
            return this.longValue != 0 ? 1 : 0;
        }
        throw new IllegalStateException("Value cannot be converted to int: " + this.type);
    }

    public int[] asIntArray() {
        int i10;
        if (this.type != ValueType.array) {
            throw new IllegalStateException("Value is not an array: " + this.type);
        }
        int[] iArr = new int[this.size];
        JsonValue jsonValue = this.child;
        int i11 = 0;
        while (jsonValue != null) {
            int i12 = a.f33573a[jsonValue.type.ordinal()];
            if (i12 == 1) {
                i10 = Integer.parseInt(jsonValue.stringValue);
            } else if (i12 == 2) {
                i10 = (int) jsonValue.doubleValue;
            } else if (i12 == 3) {
                i10 = (int) jsonValue.longValue;
            } else {
                if (i12 != 4) {
                    throw new IllegalStateException("Value cannot be converted to int: " + jsonValue.type);
                }
                i10 = jsonValue.longValue != 0 ? 1 : 0;
            }
            iArr[i11] = i10;
            jsonValue = jsonValue.next;
            i11++;
        }
        return iArr;
    }

    public long asLong() {
        int i10 = a.f33573a[this.type.ordinal()];
        if (i10 == 1) {
            return Long.parseLong(this.stringValue);
        }
        if (i10 == 2) {
            return (long) this.doubleValue;
        }
        if (i10 == 3) {
            return this.longValue;
        }
        if (i10 == 4) {
            return this.longValue != 0 ? 1L : 0L;
        }
        throw new IllegalStateException("Value cannot be converted to long: " + this.type);
    }

    public long[] asLongArray() {
        long j10;
        if (this.type != ValueType.array) {
            throw new IllegalStateException("Value is not an array: " + this.type);
        }
        long[] jArr = new long[this.size];
        JsonValue jsonValue = this.child;
        int i10 = 0;
        while (jsonValue != null) {
            int i11 = a.f33573a[jsonValue.type.ordinal()];
            if (i11 == 1) {
                j10 = Long.parseLong(jsonValue.stringValue);
            } else if (i11 == 2) {
                j10 = (long) jsonValue.doubleValue;
            } else if (i11 == 3) {
                j10 = jsonValue.longValue;
            } else {
                if (i11 != 4) {
                    throw new IllegalStateException("Value cannot be converted to long: " + jsonValue.type);
                }
                j10 = 0;
                if (jsonValue.longValue != 0) {
                    j10 = 1;
                }
            }
            jArr[i10] = j10;
            jsonValue = jsonValue.next;
            i10++;
        }
        return jArr;
    }

    public short asShort() {
        int i10 = a.f33573a[this.type.ordinal()];
        if (i10 == 1) {
            return Short.parseShort(this.stringValue);
        }
        if (i10 == 2) {
            return (short) this.doubleValue;
        }
        if (i10 == 3) {
            return (short) this.longValue;
        }
        if (i10 == 4) {
            return this.longValue != 0 ? (short) 1 : (short) 0;
        }
        throw new IllegalStateException("Value cannot be converted to short: " + this.type);
    }

    public short[] asShortArray() {
        short s10;
        int i10;
        if (this.type != ValueType.array) {
            throw new IllegalStateException("Value is not an array: " + this.type);
        }
        short[] sArr = new short[this.size];
        JsonValue jsonValue = this.child;
        int i11 = 0;
        while (jsonValue != null) {
            int i12 = a.f33573a[jsonValue.type.ordinal()];
            if (i12 != 1) {
                if (i12 == 2) {
                    i10 = (int) jsonValue.doubleValue;
                } else if (i12 == 3) {
                    i10 = (int) jsonValue.longValue;
                } else {
                    if (i12 != 4) {
                        throw new IllegalStateException("Value cannot be converted to short: " + jsonValue.type);
                    }
                    s10 = jsonValue.longValue != 0 ? (short) 1 : (short) 0;
                }
                s10 = (short) i10;
            } else {
                s10 = Short.parseShort(jsonValue.stringValue);
            }
            sArr[i11] = s10;
            jsonValue = jsonValue.next;
            i11++;
        }
        return sArr;
    }

    public String asString() {
        int i10 = a.f33573a[this.type.ordinal()];
        if (i10 == 1) {
            return this.stringValue;
        }
        if (i10 == 2) {
            String str = this.stringValue;
            return str != null ? str : Double.toString(this.doubleValue);
        }
        if (i10 == 3) {
            String str2 = this.stringValue;
            return str2 != null ? str2 : Long.toString(this.longValue);
        }
        if (i10 == 4) {
            return this.longValue != 0 ? com.ironsource.mediationsdk.metadata.a.f51528h : "false";
        }
        if (i10 == 5) {
            return null;
        }
        throw new IllegalStateException("Value cannot be converted to string: " + this.type);
    }

    public String[] asStringArray() {
        String string;
        if (this.type != ValueType.array) {
            throw new IllegalStateException("Value is not an array: " + this.type);
        }
        String[] strArr = new String[this.size];
        JsonValue jsonValue = this.child;
        int i10 = 0;
        while (jsonValue != null) {
            int i11 = a.f33573a[jsonValue.type.ordinal()];
            if (i11 == 1) {
                string = jsonValue.stringValue;
            } else if (i11 == 2) {
                string = this.stringValue;
                if (string == null) {
                    string = Double.toString(jsonValue.doubleValue);
                }
            } else if (i11 == 3) {
                string = this.stringValue;
                if (string == null) {
                    string = Long.toString(jsonValue.longValue);
                }
            } else if (i11 == 4) {
                string = jsonValue.longValue != 0 ? com.ironsource.mediationsdk.metadata.a.f51528h : "false";
            } else {
                if (i11 != 5) {
                    throw new IllegalStateException("Value cannot be converted to string: " + jsonValue.type);
                }
                string = null;
            }
            strArr[i10] = string;
            jsonValue = jsonValue.next;
            i10++;
        }
        return strArr;
    }

    public JsonValue child() {
        return this.child;
    }

    public boolean equalsString(String str) {
        return Objects.equals(asString(), str);
    }

    public JsonValue get(int i10) {
        if (i10 == this.size - 1) {
            return this.last;
        }
        JsonValue jsonValue = this.child;
        while (jsonValue != null && i10 > 0) {
            i10--;
            jsonValue = jsonValue.next;
        }
        return jsonValue;
    }

    public boolean getBoolean(String str, boolean z10) {
        JsonValue jsonValue = get(str);
        return (jsonValue == null || !jsonValue.isValue() || jsonValue.isNull()) ? z10 : jsonValue.asBoolean();
    }

    public byte getByte(String str, byte b10) {
        JsonValue jsonValue = get(str);
        return (jsonValue == null || !jsonValue.isValue() || jsonValue.isNull()) ? b10 : jsonValue.asByte();
    }

    public char getChar(String str, char c10) {
        JsonValue jsonValue = get(str);
        return (jsonValue == null || !jsonValue.isValue() || jsonValue.isNull()) ? c10 : jsonValue.asChar();
    }

    public JsonValue getChild(String str) {
        JsonValue jsonValue = get(str);
        if (jsonValue == null) {
            return null;
        }
        return jsonValue.child;
    }

    public double getDouble(String str, double d10) {
        JsonValue jsonValue = get(str);
        return (jsonValue == null || !jsonValue.isValue() || jsonValue.isNull()) ? d10 : jsonValue.asDouble();
    }

    public float getFloat(String str, float f10) {
        JsonValue jsonValue = get(str);
        return (jsonValue == null || !jsonValue.isValue() || jsonValue.isNull()) ? f10 : jsonValue.asFloat();
    }

    public JsonValue getIgnoreCase(String str) {
        JsonValue jsonValue = this.child;
        while (jsonValue != null) {
            String str2 = jsonValue.name;
            if (str2 != null && str2.equalsIgnoreCase(str)) {
                break;
            }
            jsonValue = jsonValue.next;
        }
        return jsonValue;
    }

    public int getInt(String str, int i10) {
        JsonValue jsonValue = get(str);
        return (jsonValue == null || !jsonValue.isValue() || jsonValue.isNull()) ? i10 : jsonValue.asInt();
    }

    public long getLong(String str, long j10) {
        JsonValue jsonValue = get(str);
        return (jsonValue == null || !jsonValue.isValue() || jsonValue.isNull()) ? j10 : jsonValue.asLong();
    }

    public short getShort(String str, short s10) {
        JsonValue jsonValue = get(str);
        return (jsonValue == null || !jsonValue.isValue() || jsonValue.isNull()) ? s10 : jsonValue.asShort();
    }

    public String getString(String str, String str2) {
        JsonValue jsonValue = get(str);
        return (jsonValue == null || !jsonValue.isValue() || jsonValue.isNull()) ? str2 : jsonValue.asString();
    }

    public boolean has(String str) {
        return get(str) != null;
    }

    public boolean hasChild(String str) {
        return getChild(str) != null;
    }

    public boolean isArray() {
        return this.type == ValueType.array;
    }

    public boolean isBoolean() {
        return this.type == ValueType.booleanValue;
    }

    public boolean isDouble() {
        return this.type == ValueType.doubleValue;
    }

    public boolean isEmpty() {
        return this.size == 0;
    }

    public boolean isLong() {
        return this.type == ValueType.longValue;
    }

    public boolean isNull() {
        return this.type == ValueType.nullValue;
    }

    public boolean isNumber() {
        ValueType valueType = this.type;
        return valueType == ValueType.doubleValue || valueType == ValueType.longValue;
    }

    public boolean isObject() {
        return this.type == ValueType.object;
    }

    public boolean isString() {
        return this.type == ValueType.stringValue;
    }

    public boolean isValue() {
        int i10 = a.f33573a[this.type.ordinal()];
        return i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4 || i10 == 5;
    }

    public JsonValue last() {
        return this.last;
    }

    public String name() {
        return this.name;
    }

    public boolean nameEquals(String str) {
        return Objects.equals(this.name, str);
    }

    public JsonValue next() {
        return this.next;
    }

    public boolean notEmpty() {
        return this.size > 0;
    }

    public JsonValue parent() {
        return this.parent;
    }

    public String prettyPrint(JsonWriter.OutputType outputType, int i10) {
        PrettyPrintSettings prettyPrintSettings = new PrettyPrintSettings();
        prettyPrintSettings.outputType = outputType;
        prettyPrintSettings.singleLineColumns = i10;
        return prettyPrint(prettyPrintSettings);
    }

    public JsonValue prev() {
        return this.prev;
    }

    public JsonValue remove(int i10) {
        JsonValue jsonValue = get(i10);
        if (jsonValue == null) {
            return null;
        }
        if (this.last == jsonValue) {
            this.last = jsonValue.prev;
        }
        JsonValue jsonValue2 = jsonValue.prev;
        if (jsonValue2 == null) {
            JsonValue jsonValue3 = jsonValue.next;
            this.child = jsonValue3;
            if (jsonValue3 != null) {
                jsonValue3.prev = null;
            }
        } else {
            jsonValue2.next = jsonValue.next;
            JsonValue jsonValue4 = jsonValue.next;
            if (jsonValue4 != null) {
                jsonValue4.prev = jsonValue2;
            }
        }
        this.size--;
        return jsonValue;
    }

    public void replace(JsonValue jsonValue) {
        JsonValue jsonValue2 = this.parent;
        if (jsonValue2.last == this) {
            jsonValue2.last = jsonValue;
        }
        JsonValue jsonValue3 = this.prev;
        if (jsonValue3 != null) {
            jsonValue3.next = jsonValue;
        } else {
            jsonValue2.child = jsonValue;
        }
        jsonValue.prev = jsonValue3;
        jsonValue.next = this.next;
        JsonValue jsonValue4 = this.next;
        if (jsonValue4 != null) {
            jsonValue4.prev = jsonValue;
        }
        jsonValue.parent = jsonValue2;
        this.prev = null;
        this.next = null;
        this.parent = null;
    }

    public JsonValue require(int i10) {
        JsonValue jsonValue = get(i10);
        if (jsonValue != null) {
            return jsonValue;
        }
        throw new IllegalArgumentException("Child not found with index: " + i10);
    }

    public void set(JsonValue jsonValue) {
        this.type = jsonValue.type;
        this.stringValue = jsonValue.stringValue;
        this.doubleValue = jsonValue.doubleValue;
        this.longValue = jsonValue.longValue;
    }

    public void setChild(String str, JsonValue jsonValue) {
        if (str == null) {
            throw new IllegalArgumentException("name cannot be null.");
        }
        jsonValue.name = str;
        setChild(jsonValue);
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setNext(JsonValue jsonValue) {
        this.next = jsonValue;
    }

    public void setNull() {
        this.stringValue = null;
        this.type = ValueType.nullValue;
    }

    public void setPrev(JsonValue jsonValue) {
        this.prev = jsonValue;
    }

    public void setType(ValueType valueType) {
        if (valueType == null) {
            throw new IllegalArgumentException("type cannot be null.");
        }
        this.type = valueType;
    }

    @Deprecated
    public int size() {
        return this.size;
    }

    public String toJson(JsonWriter.OutputType outputType) {
        if (isValue()) {
            return asString();
        }
        StringWriter stringWriter = new StringWriter(NotificationCompat.FLAG_GROUP_SUMMARY);
        try {
            toJson(outputType, stringWriter);
            return stringWriter.toString();
        } catch (IOException e10) {
            throw new GdxRuntimeException(e10);
        }
    }

    public String toString() {
        String str;
        if (isValue()) {
            if (this.name == null) {
                return asString();
            }
            return this.name + ": " + asString();
        }
        StringBuilder sb = new StringBuilder();
        if (this.name == null) {
            str = "";
        } else {
            str = this.name + ": ";
        }
        sb.append(str);
        sb.append(prettyPrint(JsonWriter.OutputType.minimal, 0));
        return sb.toString();
    }

    public String trace() {
        JsonValue jsonValue = this.parent;
        String str = HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        if (jsonValue == null) {
            ValueType valueType = this.type;
            if (valueType == ValueType.array) {
                return HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
            }
            return valueType == ValueType.object ? JsonUtils.EMPTY_JSON : "";
        }
        if (jsonValue.type == ValueType.array) {
            JsonValue jsonValue2 = jsonValue.child;
            int i10 = 0;
            while (jsonValue2 != null) {
                if (jsonValue2 == this) {
                    str = U3.j.f49341d + i10 + U3.j.f49343e;
                    break;
                }
                jsonValue2 = jsonValue2.next;
                i10++;
            }
        } else if (this.name.indexOf(46) != -1) {
            str = ".\"" + this.name.replace("\"", "\\\"") + "\"";
        } else {
            str = '.' + this.name;
        }
        return this.parent.trace() + str;
    }

    public ValueType type() {
        return this.type;
    }

    private static void indent(int i10, Writer writer) throws IOException {
        for (int i11 = 0; i11 < i10; i11++) {
            writer.write(9);
        }
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [com.badlogic.gdx.utils.JsonValue$JsonIterator] */
    public JsonIterator iterator(String str) {
        JsonValue jsonValue = get(str);
        if (jsonValue != null) {
            return jsonValue.iterator2();
        }
        JsonIterator jsonIterator = new JsonIterator();
        jsonIterator.entry = null;
        return jsonIterator;
    }

    public JsonValue(String str) {
        set(str);
    }

    public boolean getBoolean(String str) {
        JsonValue jsonValue = get(str);
        if (jsonValue != null) {
            return jsonValue.asBoolean();
        }
        throw new IllegalArgumentException("Named value not found: " + str);
    }

    public byte getByte(String str) {
        JsonValue jsonValue = get(str);
        if (jsonValue != null) {
            return jsonValue.asByte();
        }
        throw new IllegalArgumentException("Named value not found: " + str);
    }

    public char getChar(String str) {
        JsonValue jsonValue = get(str);
        if (jsonValue != null) {
            return jsonValue.asChar();
        }
        throw new IllegalArgumentException("Named value not found: " + str);
    }

    public double getDouble(String str) {
        JsonValue jsonValue = get(str);
        if (jsonValue != null) {
            return jsonValue.asDouble();
        }
        throw new IllegalArgumentException("Named value not found: " + str);
    }

    public float getFloat(String str) {
        JsonValue jsonValue = get(str);
        if (jsonValue != null) {
            return jsonValue.asFloat();
        }
        throw new IllegalArgumentException("Named value not found: " + str);
    }

    public int getInt(String str) {
        JsonValue jsonValue = get(str);
        if (jsonValue != null) {
            return jsonValue.asInt();
        }
        throw new IllegalArgumentException("Named value not found: " + str);
    }

    public long getLong(String str) {
        JsonValue jsonValue = get(str);
        if (jsonValue != null) {
            return jsonValue.asLong();
        }
        throw new IllegalArgumentException("Named value not found: " + str);
    }

    public short getShort(String str) {
        JsonValue jsonValue = get(str);
        if (jsonValue != null) {
            return jsonValue.asShort();
        }
        throw new IllegalArgumentException("Named value not found: " + str);
    }

    public String getString(String str) {
        JsonValue jsonValue = get(str);
        if (jsonValue != null) {
            return jsonValue.asString();
        }
        throw new IllegalArgumentException("Named value not found: " + str);
    }

    public JsonValue require(String str) {
        JsonValue jsonValue = get(str);
        if (jsonValue != null) {
            return jsonValue;
        }
        throw new IllegalArgumentException("Child not found with name: " + str);
    }

    public void addChild(JsonValue jsonValue) {
        if (this.type == ValueType.object && jsonValue.name == null) {
            throw new IllegalStateException("An object child requires a name: " + jsonValue);
        }
        jsonValue.parent = this;
        jsonValue.next = null;
        if (this.child == null) {
            jsonValue.prev = null;
            this.child = jsonValue;
        } else {
            JsonValue jsonValue2 = this.last;
            jsonValue2.next = jsonValue;
            jsonValue.prev = jsonValue2;
        }
        this.last = jsonValue;
        this.size++;
    }

    public JsonValue get(String str) {
        JsonValue jsonValue = this.child;
        while (jsonValue != null) {
            String str2 = jsonValue.name;
            if (str2 != null && str2.equals(str)) {
                break;
            }
            jsonValue = jsonValue.next;
        }
        return jsonValue;
    }

    public void setChild(JsonValue jsonValue) {
        String str = jsonValue.name;
        if (str != null) {
            for (JsonValue jsonValue2 = this.child; jsonValue2 != null; jsonValue2 = jsonValue2.next) {
                if (jsonValue2.name.equals(str)) {
                    jsonValue2.replace(jsonValue);
                    return;
                }
            }
            addChild(jsonValue);
            return;
        }
        throw new IllegalStateException("An object child requires a name: " + jsonValue);
    }

    public JsonValue(double d10) {
        set(d10, (String) null);
    }

    public String prettyPrint(PrettyPrintSettings prettyPrintSettings) {
        StringBuilder sb = new StringBuilder(NotificationCompat.FLAG_GROUP_SUMMARY);
        prettyPrint(this, sb, 0, prettyPrintSettings);
        return sb.toString();
    }

    public void set(String str) {
        this.stringValue = str;
        this.type = str == null ? ValueType.nullValue : ValueType.stringValue;
    }

    public boolean getBoolean(int i10) {
        JsonValue jsonValue = get(i10);
        if (jsonValue != null) {
            return jsonValue.asBoolean();
        }
        throw new IllegalArgumentException("Indexed value not found: " + this.name);
    }

    public byte getByte(int i10) {
        JsonValue jsonValue = get(i10);
        if (jsonValue != null) {
            return jsonValue.asByte();
        }
        throw new IllegalArgumentException("Indexed value not found: " + this.name);
    }

    public char getChar(int i10) {
        JsonValue jsonValue = get(i10);
        if (jsonValue != null) {
            return jsonValue.asChar();
        }
        throw new IllegalArgumentException("Indexed value not found: " + this.name);
    }

    public double getDouble(int i10) {
        JsonValue jsonValue = get(i10);
        if (jsonValue != null) {
            return jsonValue.asDouble();
        }
        throw new IllegalArgumentException("Indexed value not found: " + this.name);
    }

    public float getFloat(int i10) {
        JsonValue jsonValue = get(i10);
        if (jsonValue != null) {
            return jsonValue.asFloat();
        }
        throw new IllegalArgumentException("Indexed value not found: " + this.name);
    }

    public int getInt(int i10) {
        JsonValue jsonValue = get(i10);
        if (jsonValue != null) {
            return jsonValue.asInt();
        }
        throw new IllegalArgumentException("Indexed value not found: " + this.name);
    }

    public long getLong(int i10) {
        JsonValue jsonValue = get(i10);
        if (jsonValue != null) {
            return jsonValue.asLong();
        }
        throw new IllegalArgumentException("Indexed value not found: " + this.name);
    }

    public short getShort(int i10) {
        JsonValue jsonValue = get(i10);
        if (jsonValue != null) {
            return jsonValue.asShort();
        }
        throw new IllegalArgumentException("Indexed value not found: " + this.name);
    }

    public String getString(int i10) {
        JsonValue jsonValue = get(i10);
        if (jsonValue != null) {
            return jsonValue.asString();
        }
        throw new IllegalArgumentException("Indexed value not found: " + this.name);
    }

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: iterator, reason: merged with bridge method [inline-methods] */
    public Iterator<JsonValue> iterator2() {
        return new JsonIterator();
    }

    public void toJson(JsonWriter.OutputType outputType, Writer writer) throws IOException {
        if (isObject()) {
            writer.write(Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE);
            for (JsonValue jsonValue = this.child; jsonValue != null; jsonValue = jsonValue.next) {
                writer.write(outputType.quoteName(jsonValue.name));
                writer.write(58);
                jsonValue.toJson(outputType, writer);
                if (jsonValue.next != null) {
                    writer.write(44);
                }
            }
            writer.write(Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE);
            return;
        }
        if (isArray()) {
            writer.write(91);
            for (JsonValue jsonValue2 = this.child; jsonValue2 != null; jsonValue2 = jsonValue2.next) {
                jsonValue2.toJson(outputType, writer);
                if (jsonValue2.next != null) {
                    writer.write(44);
                }
            }
            writer.write(93);
            return;
        }
        if (isString()) {
            writer.write(outputType.quoteValue(asString()));
            return;
        }
        if (isDouble()) {
            double dAsDouble = asDouble();
            long jAsLong = asLong();
            writer.write(dAsDouble == ((double) jAsLong) ? Long.toString(jAsLong) : Double.toString(dAsDouble));
        } else {
            if (isLong()) {
                writer.write(Long.toString(asLong()));
                return;
            }
            if (isBoolean()) {
                writer.write(asBoolean() ? com.ironsource.mediationsdk.metadata.a.f51528h : "false");
            } else {
                if (isNull()) {
                    writer.write("null");
                    return;
                }
                throw new SerializationException("Unknown object type: " + this);
            }
        }
    }

    public JsonValue(long j10) {
        set(j10, (String) null);
    }

    public void set(double d10, String str) {
        this.doubleValue = d10;
        this.longValue = (long) d10;
        this.stringValue = str;
        this.type = ValueType.doubleValue;
    }

    private void prettyPrint(JsonValue jsonValue, StringBuilder sb, int i10, PrettyPrintSettings prettyPrintSettings) {
        JsonWriter.OutputType outputType = prettyPrintSettings.outputType;
        if (jsonValue.isObject()) {
            if (jsonValue.child == null) {
                sb.append(JsonUtils.EMPTY_JSON);
                return;
            }
            boolean z10 = !isFlat(jsonValue);
            int length = sb.length();
            loop0: while (true) {
                sb.append(z10 ? "{\n" : "{ ");
                JsonValue jsonValue2 = jsonValue.child;
                while (true) {
                    if (jsonValue2 == null) {
                        break loop0;
                    }
                    if (z10) {
                        indent(i10, sb);
                    }
                    sb.append(outputType.quoteName(jsonValue2.name));
                    sb.append(": ");
                    prettyPrint(jsonValue2, sb, i10 + 1, prettyPrintSettings);
                    if ((!z10 || outputType != JsonWriter.OutputType.minimal) && jsonValue2.next != null) {
                        sb.append(',');
                    }
                    sb.append(z10 ? '\n' : ' ');
                    if (z10 || sb.length() - length <= prettyPrintSettings.singleLineColumns) {
                        jsonValue2 = jsonValue2.next;
                    }
                }
                sb.setLength(length);
                z10 = true;
            }
            if (z10) {
                indent(i10 - 1, sb);
            }
            sb.append('}');
            return;
        }
        if (jsonValue.isArray()) {
            if (jsonValue.child == null) {
                sb.append(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
                return;
            }
            boolean z11 = !isFlat(jsonValue);
            boolean z12 = prettyPrintSettings.wrapNumericArrays || !isNumeric(jsonValue);
            int length2 = sb.length();
            loop2: while (true) {
                sb.append(z11 ? "[\n" : "[ ");
                JsonValue jsonValue3 = jsonValue.child;
                while (true) {
                    if (jsonValue3 == null) {
                        break loop2;
                    }
                    if (z11) {
                        indent(i10, sb);
                    }
                    prettyPrint(jsonValue3, sb, i10 + 1, prettyPrintSettings);
                    if ((!z11 || outputType != JsonWriter.OutputType.minimal) && jsonValue3.next != null) {
                        sb.append(',');
                    }
                    sb.append(z11 ? '\n' : ' ');
                    if (!z12 || z11 || sb.length() - length2 <= prettyPrintSettings.singleLineColumns) {
                        jsonValue3 = jsonValue3.next;
                    }
                }
                sb.setLength(length2);
                z11 = true;
            }
            if (z11) {
                indent(i10 - 1, sb);
            }
            sb.append(']');
            return;
        }
        if (jsonValue.isString()) {
            sb.append(outputType.quoteValue(jsonValue.asString()));
            return;
        }
        if (jsonValue.isDouble()) {
            double dAsDouble = jsonValue.asDouble();
            double dAsLong = jsonValue.asLong();
            if (dAsDouble == dAsLong) {
                dAsDouble = dAsLong;
            }
            sb.append(dAsDouble);
            return;
        }
        if (jsonValue.isLong()) {
            sb.append(jsonValue.asLong());
            return;
        }
        if (jsonValue.isBoolean()) {
            sb.append(jsonValue.asBoolean());
        } else {
            if (jsonValue.isNull()) {
                sb.append("null");
                return;
            }
            throw new SerializationException("Unknown object type: " + jsonValue);
        }
    }

    public JsonValue(double d10, String str) {
        set(d10, str);
    }

    public JsonValue remove(String str) {
        JsonValue jsonValue = get(str);
        if (jsonValue == null) {
            return null;
        }
        if (this.last == jsonValue) {
            this.last = jsonValue.prev;
        }
        JsonValue jsonValue2 = jsonValue.prev;
        if (jsonValue2 == null) {
            JsonValue jsonValue3 = jsonValue.next;
            this.child = jsonValue3;
            if (jsonValue3 != null) {
                jsonValue3.prev = null;
            }
        } else {
            jsonValue2.next = jsonValue.next;
            JsonValue jsonValue4 = jsonValue.next;
            if (jsonValue4 != null) {
                jsonValue4.prev = jsonValue2;
            }
        }
        this.size--;
        return jsonValue;
    }

    public JsonValue(long j10, String str) {
        set(j10, str);
    }

    public void set(long j10, String str) {
        this.longValue = j10;
        this.doubleValue = j10;
        this.stringValue = str;
        this.type = ValueType.longValue;
    }

    public JsonValue(boolean z10) {
        set(z10);
    }

    public JsonValue(JsonValue jsonValue) {
        this(jsonValue, null, null);
    }

    public void set(boolean z10) {
        this.longValue = z10 ? 1L : 0L;
        this.type = ValueType.booleanValue;
    }

    private JsonValue(JsonValue jsonValue, JsonValue jsonValue2, JsonValue jsonValue3) {
        JsonValue jsonValue4;
        this.type = jsonValue.type;
        this.stringValue = jsonValue.stringValue;
        this.doubleValue = jsonValue.doubleValue;
        this.longValue = jsonValue.longValue;
        this.name = jsonValue.name;
        this.parent = jsonValue3;
        JsonValue jsonValue5 = jsonValue.child;
        if (jsonValue5 != null) {
            this.child = new JsonValue(jsonValue5, jsonValue.last, this);
        }
        if (jsonValue == jsonValue2) {
            jsonValue3.last = this;
        }
        if (jsonValue3 != null && (jsonValue4 = jsonValue.next) != null) {
            JsonValue jsonValue6 = new JsonValue(jsonValue4, jsonValue2, jsonValue3);
            this.next = jsonValue6;
            jsonValue6.prev = this;
        }
        this.size = jsonValue.size;
    }

    public void remove() {
        JsonValue jsonValue = this.parent;
        if (jsonValue != null) {
            if (jsonValue.last == this) {
                jsonValue.last = this.prev;
            }
            JsonValue jsonValue2 = this.prev;
            if (jsonValue2 == null) {
                JsonValue jsonValue3 = this.next;
                jsonValue.child = jsonValue3;
                if (jsonValue3 != null) {
                    jsonValue3.prev = null;
                }
            } else {
                jsonValue2.next = this.next;
                JsonValue jsonValue4 = this.next;
                if (jsonValue4 != null) {
                    jsonValue4.prev = jsonValue2;
                }
            }
            jsonValue.size--;
            return;
        }
        throw new IllegalStateException();
    }

    public void prettyPrint(JsonWriter.OutputType outputType, Writer writer) throws IOException {
        PrettyPrintSettings prettyPrintSettings = new PrettyPrintSettings();
        prettyPrintSettings.outputType = outputType;
        prettyPrint(this, writer, 0, prettyPrintSettings);
    }

    private void prettyPrint(JsonValue jsonValue, Writer writer, int i10, PrettyPrintSettings prettyPrintSettings) throws IOException {
        JsonWriter.OutputType outputType = prettyPrintSettings.outputType;
        if (jsonValue.isObject()) {
            if (jsonValue.child == null) {
                writer.write(JsonUtils.EMPTY_JSON);
                return;
            }
            boolean z10 = !isFlat(jsonValue) || jsonValue.size > 6;
            writer.write(z10 ? "{\n" : "{ ");
            for (JsonValue jsonValue2 = jsonValue.child; jsonValue2 != null; jsonValue2 = jsonValue2.next) {
                if (z10) {
                    indent(i10, writer);
                }
                writer.write(outputType.quoteName(jsonValue2.name));
                writer.write(": ");
                prettyPrint(jsonValue2, writer, i10 + 1, prettyPrintSettings);
                if ((!z10 || outputType != JsonWriter.OutputType.minimal) && jsonValue2.next != null) {
                    writer.write(44);
                }
                writer.write(z10 ? 10 : 32);
            }
            if (z10) {
                indent(i10 - 1, writer);
            }
            writer.write(Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE);
            return;
        }
        if (jsonValue.isArray()) {
            if (jsonValue.child == null) {
                writer.write(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
                return;
            }
            boolean zIsFlat = isFlat(jsonValue);
            writer.write(!zIsFlat ? "[\n" : "[ ");
            for (JsonValue jsonValue3 = jsonValue.child; jsonValue3 != null; jsonValue3 = jsonValue3.next) {
                if (!zIsFlat) {
                    indent(i10, writer);
                }
                prettyPrint(jsonValue3, writer, i10 + 1, prettyPrintSettings);
                if ((zIsFlat || outputType != JsonWriter.OutputType.minimal) && jsonValue3.next != null) {
                    writer.write(44);
                }
                writer.write(!zIsFlat ? 10 : 32);
            }
            if (!zIsFlat) {
                indent(i10 - 1, writer);
            }
            writer.write(93);
            return;
        }
        if (jsonValue.isString()) {
            writer.write(outputType.quoteValue(jsonValue.asString()));
            return;
        }
        if (jsonValue.isDouble()) {
            double dAsDouble = jsonValue.asDouble();
            double dAsLong = jsonValue.asLong();
            if (dAsDouble == dAsLong) {
                dAsDouble = dAsLong;
            }
            writer.write(Double.toString(dAsDouble));
            return;
        }
        if (jsonValue.isLong()) {
            writer.write(Long.toString(jsonValue.asLong()));
            return;
        }
        if (jsonValue.isBoolean()) {
            writer.write(Boolean.toString(jsonValue.asBoolean()));
        } else {
            if (jsonValue.isNull()) {
                writer.write("null");
                return;
            }
            throw new SerializationException("Unknown object type: " + jsonValue);
        }
    }
}
