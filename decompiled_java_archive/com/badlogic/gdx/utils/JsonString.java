package com.badlogic.gdx.utils;

import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes3.dex */
public class JsonString {
    private static final int array = 186;
    private static final int isObject = 64;
    private static final int needsComma = 1;
    private static final int none = 0;
    private static final int object = 250;
    final StringBuilder buffer;
    private int current;
    private boolean named;
    private JsonWriter.OutputType outputType;
    private boolean quoteLongValues;
    private final s stack;

    public JsonString() {
        this(64);
    }

    private void nameValue(String str) {
        int i10 = this.current;
        if ((i10 & 64) == 0) {
            throw new IllegalStateException("Current item must be an object.");
        }
        if ((i10 & 1) != 0) {
            this.buffer.append(',');
        } else {
            this.current = i10 | 1;
        }
        this.buffer.append(this.outputType.quoteName(str));
        this.buffer.append(':');
    }

    private void requireCommaOrName() {
        int i10 = this.current;
        if ((i10 & 64) != 0) {
            if (!this.named) {
                throw new IllegalStateException("Name must be set.");
            }
            this.named = false;
        } else if ((i10 & 1) != 0) {
            this.buffer.append(',');
        } else if (i10 != 0) {
            this.current = i10 | 1;
        }
    }

    public JsonString array() {
        requireCommaOrName();
        this.buffer.append('[');
        this.stack.a(this.current);
        this.current = array;
        return this;
    }

    public JsonString close() {
        while (this.stack.f33719b > 0) {
            pop();
        }
        return this;
    }

    public StringBuilder getBuffer() {
        return this.buffer;
    }

    public JsonString json(String str) {
        requireCommaOrName();
        this.buffer.append(str);
        return this;
    }

    public JsonString name(String str) {
        nameValue(str);
        this.named = true;
        return this;
    }

    public JsonString object() {
        requireCommaOrName();
        this.buffer.append('{');
        this.stack.a(this.current);
        this.current = 250;
        return this;
    }

    public JsonString pop() {
        int i10;
        if (this.named) {
            throw new IllegalStateException("Expected an object, array, or value since a name was set.");
        }
        this.buffer.append((char) (this.current >> 1));
        s sVar = this.stack;
        int i11 = sVar.f33719b;
        if (i11 == 0) {
            i10 = 0;
        } else {
            int[] iArr = sVar.f33718a;
            int i12 = i11 - 1;
            sVar.f33719b = i12;
            i10 = iArr[i12];
        }
        this.current = i10;
        return this;
    }

    public void reset() {
        this.buffer.setLength(0);
        this.stack.f33719b = 0;
        this.current = 0;
        this.named = false;
    }

    public JsonString set(String str, Object obj) {
        name(str);
        value(obj);
        return this;
    }

    public void setOutputType(JsonWriter.OutputType outputType) {
        this.outputType = outputType;
    }

    public void setQuoteLongValues(boolean z10) {
        this.quoteLongValues = z10;
    }

    public String toString() {
        return this.buffer.toString();
    }

    public JsonString value(Object obj) {
        if (this.quoteLongValues && ((obj instanceof Long) || (obj instanceof Double) || (obj instanceof BigDecimal) || (obj instanceof BigInteger))) {
            obj = obj.toString();
        } else if (obj instanceof Number) {
            Number number = (Number) obj;
            long jLongValue = number.longValue();
            if (number.doubleValue() == jLongValue) {
                obj = Long.valueOf(jLongValue);
            }
        }
        requireCommaOrName();
        this.buffer.append(this.outputType.quoteValue(obj));
        return this;
    }

    public JsonString(int i10) {
        this.stack = new s();
        this.outputType = JsonWriter.OutputType.json;
        this.buffer = new StringBuilder(i10);
    }

    public JsonString json(String str, String str2) {
        nameValue(str);
        this.buffer.append(str2);
        return this;
    }

    public JsonString set(String str, String str2) {
        nameValue(str);
        this.buffer.append(this.outputType.quoteValue(str2));
        return this;
    }

    public JsonString array(String str) {
        nameValue(str);
        this.buffer.append('[');
        this.stack.a(this.current);
        this.current = array;
        return this;
    }

    public JsonString object(String str) {
        nameValue(str);
        this.buffer.append('{');
        this.stack.a(this.current);
        this.current = 250;
        return this;
    }

    public JsonString set(String str, boolean z10) {
        nameValue(str);
        this.buffer.append(z10);
        return this;
    }

    public JsonString set(String str, int i10) {
        nameValue(str);
        this.buffer.append(i10);
        return this;
    }

    public JsonString set(String str, long j10) {
        if (this.quoteLongValues) {
            set(str, Long.toString(j10));
            return this;
        }
        nameValue(str);
        this.buffer.append(j10);
        return this;
    }

    public JsonString value(String str) {
        requireCommaOrName();
        this.buffer.append(this.outputType.quoteValue(str));
        return this;
    }

    public JsonString value(boolean z10) {
        requireCommaOrName();
        this.buffer.append(z10);
        return this;
    }

    public JsonString set(String str, float f10) {
        nameValue(str);
        this.buffer.append(f10);
        return this;
    }

    public JsonString value(int i10) {
        requireCommaOrName();
        this.buffer.append(i10);
        return this;
    }

    public JsonString set(String str, double d10) {
        if (this.quoteLongValues) {
            set(str, Double.toString(d10));
            return this;
        }
        nameValue(str);
        this.buffer.append(d10);
        return this;
    }

    public JsonString value(long j10) {
        if (this.quoteLongValues) {
            value(Long.toString(j10));
            return this;
        }
        requireCommaOrName();
        this.buffer.append(j10);
        return this;
    }

    public JsonString value(float f10) {
        requireCommaOrName();
        this.buffer.append(f10);
        return this;
    }

    public JsonString value(double d10) {
        if (this.quoteLongValues) {
            value(Double.toString(d10));
            return this;
        }
        requireCommaOrName();
        this.buffer.append(d10);
        return this;
    }
}
