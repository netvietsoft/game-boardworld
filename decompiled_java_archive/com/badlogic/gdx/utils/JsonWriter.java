package com.badlogic.gdx.utils;

import com.vungle.ads.internal.protos.Sdk;
import java.io.IOException;
import java.io.Writer;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public class JsonWriter extends Writer {
    private static final int array = 186;
    private static final int isObject = 64;
    private static final int needsComma = 1;
    private static final int none = 0;
    private static final int object = 250;
    private int current;
    private boolean named;
    private boolean quoteLongValues;
    Writer writer;
    private final s stack = new s();
    private OutputType outputType = OutputType.json;

    public enum OutputType {
        json,
        javascript,
        minimal;

        private static Pattern javascriptPattern = Pattern.compile("^[a-zA-Z_$][a-zA-Z_$0-9]*$");
        private static Pattern minimalNamePattern = Pattern.compile("^[^\":,}/ ][^:]*$");
        private static Pattern minimalValuePattern = Pattern.compile("^[^\":,{\\[\\]/ ][^}\\],]*$");

        private static String escape(String str, int i10) {
            StringBuilder sb = new StringBuilder(str.length() + 6);
            sb.append((CharSequence) str, 0, i10);
            while (i10 < str.length()) {
                char cCharAt = str.charAt(i10);
                if (cCharAt == '\t') {
                    sb.append("\\t");
                } else if (cCharAt == '\n') {
                    sb.append("\\n");
                } else if (cCharAt == '\r') {
                    sb.append("\\r");
                } else if (cCharAt != '\\') {
                    sb.append(cCharAt);
                } else {
                    sb.append("\\\\");
                }
                i10++;
            }
            return sb.toString();
        }

        private static String escapeQuote(String str) {
            StringBuilder sb = new StringBuilder(str.length() + 6);
            sb.append('\"');
            for (int i10 = 0; i10 < str.length(); i10++) {
                char cCharAt = str.charAt(i10);
                if (cCharAt == '\"') {
                    sb.append("\\\"");
                } else {
                    sb.append(cCharAt);
                }
            }
            sb.append('\"');
            return sb.toString();
        }

        /* JADX WARN: Code duplicated, block: B:34:0x0065  */
        /* JADX WARN: Code duplicated, block: B:36:0x006a  */
        /* JADX WARN: Instruction removed from duplicated block: B:36:0x006a, please report this as an issue */
        public String quoteName(String str) {
            boolean z10 = false;
            for (int i10 = 0; i10 < str.length(); i10++) {
                char cCharAt = str.charAt(i10);
                if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\r') {
                    if (cCharAt == '\"') {
                        z10 = true;
                    } else if (cCharAt != '\\') {
                    }
                }
                str = escape(str, i10);
                z10 = true;
            }
            int i11 = a.f33574a[ordinal()];
            if (i11 != 1) {
                if (i11 == 2) {
                }
                if (z10) {
                    return escapeQuote(str);
                }
                return '\"' + str + '\"';
            }
            if (!str.contains("//") && !str.contains("/*") && minimalNamePattern.matcher(str).matches()) {
                return str;
            }
            if (javascriptPattern.matcher(str).matches()) {
                return str;
            }
            if (z10) {
                return escapeQuote(str);
            }
            return '\"' + str + '\"';
        }

        public String quoteValue(Object obj) {
            int length;
            if (obj == null) {
                return "null";
            }
            String string = obj.toString();
            if ((obj instanceof Number) || (obj instanceof Boolean)) {
                return string;
            }
            boolean z10 = false;
            for (int i10 = 0; i10 < string.length(); i10++) {
                char cCharAt = string.charAt(i10);
                if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\r') {
                    if (cCharAt == '\"') {
                        z10 = true;
                    } else if (cCharAt != '\\') {
                    }
                }
                string = escape(string, i10);
                z10 = true;
            }
            if (this == minimal && !string.equals(com.ironsource.mediationsdk.metadata.a.f51528h) && !string.equals("false") && !string.equals("null") && !string.contains("//") && !string.contains("/*") && (length = string.length()) > 0 && string.charAt(length - 1) != ' ' && minimalValuePattern.matcher(string).matches()) {
                return string;
            }
            if (z10) {
                return escapeQuote(string);
            }
            return '\"' + string + '\"';
        }
    }

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f33574a;

        static {
            int[] iArr = new int[OutputType.values().length];
            f33574a = iArr;
            try {
                iArr[OutputType.minimal.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f33574a[OutputType.javascript.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public JsonWriter(Writer writer) {
        this.writer = writer;
    }

    private void nameValue(String str) throws IOException {
        int i10 = this.current;
        if ((i10 & 64) == 0) {
            throw new IllegalStateException("Current item must be an object.");
        }
        if ((i10 & 1) != 0) {
            this.writer.write(44);
        } else {
            this.current = i10 | 1;
        }
        this.writer.write(this.outputType.quoteName(str));
        this.writer.write(58);
    }

    private void requireCommaOrName() throws IOException {
        int i10 = this.current;
        if ((i10 & 64) != 0) {
            if (!this.named) {
                throw new IllegalStateException("Name must be set.");
            }
            this.named = false;
        } else if ((i10 & 1) != 0) {
            this.writer.write(44);
        } else if (i10 != 0) {
            this.current = i10 | 1;
        }
    }

    public JsonWriter array() throws IOException {
        requireCommaOrName();
        this.writer.write(91);
        this.stack.a(this.current);
        this.current = array;
        return this;
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        while (this.stack.f33719b > 0) {
            pop();
        }
        this.writer.close();
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() throws IOException {
        this.writer.flush();
    }

    public Writer getWriter() {
        return this.writer;
    }

    public JsonWriter json(String str) throws IOException {
        requireCommaOrName();
        this.writer.write(str);
        return this;
    }

    public JsonWriter name(String str) throws IOException {
        nameValue(str);
        this.named = true;
        return this;
    }

    public JsonWriter object() throws IOException {
        requireCommaOrName();
        this.writer.write(Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE);
        this.stack.a(this.current);
        this.current = 250;
        return this;
    }

    public JsonWriter pop() throws IOException {
        int i10;
        if (this.named) {
            throw new IllegalStateException("Expected an object, array, or value since a name was set.");
        }
        this.writer.write((char) (this.current >> 1));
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

    public JsonWriter set(String str, Object obj) throws IOException {
        name(str);
        value(obj);
        return this;
    }

    public void setOutputType(OutputType outputType) {
        this.outputType = outputType;
    }

    public void setQuoteLongValues(boolean z10) {
        this.quoteLongValues = z10;
    }

    public void setWriter(Writer writer) {
        this.writer = writer;
    }

    public JsonWriter value(Object obj) throws IOException {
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
        this.writer.write(this.outputType.quoteValue(obj));
        return this;
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i10, int i11) throws IOException {
        this.writer.write(cArr, i10, i11);
    }

    public JsonWriter json(String str, String str2) throws IOException {
        nameValue(str);
        this.writer.write(str2);
        return this;
    }

    public JsonWriter set(String str, String str2) throws IOException {
        nameValue(str);
        this.writer.write(this.outputType.quoteValue(str2));
        return this;
    }

    public JsonWriter() {
    }

    public JsonWriter array(String str) throws IOException {
        nameValue(str);
        this.writer.write(91);
        this.stack.a(this.current);
        this.current = array;
        return this;
    }

    public JsonWriter object(String str) throws IOException {
        nameValue(str);
        this.writer.write(Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE);
        this.stack.a(this.current);
        this.current = 250;
        return this;
    }

    public JsonWriter set(String str, boolean z10) throws IOException {
        nameValue(str);
        this.writer.write(z10 ? com.ironsource.mediationsdk.metadata.a.f51528h : "false");
        return this;
    }

    public JsonWriter set(String str, int i10) throws IOException {
        nameValue(str);
        this.writer.write(Integer.toString(i10));
        return this;
    }

    public JsonWriter set(String str, long j10) throws IOException {
        if (this.quoteLongValues) {
            set(str, Long.toString(j10));
            return this;
        }
        nameValue(str);
        this.writer.write(Long.toString(j10));
        return this;
    }

    public JsonWriter value(String str) throws IOException {
        requireCommaOrName();
        this.writer.write(this.outputType.quoteValue(str));
        return this;
    }

    public JsonWriter value(boolean z10) throws IOException {
        requireCommaOrName();
        this.writer.write(z10 ? com.ironsource.mediationsdk.metadata.a.f51528h : "false");
        return this;
    }

    public JsonWriter set(String str, float f10) throws IOException {
        nameValue(str);
        this.writer.write(Float.toString(f10));
        return this;
    }

    public JsonWriter value(int i10) throws IOException {
        requireCommaOrName();
        this.writer.write(Integer.toString(i10));
        return this;
    }

    public JsonWriter set(String str, double d10) throws IOException {
        if (this.quoteLongValues) {
            set(str, Double.toString(d10));
            return this;
        }
        nameValue(str);
        this.writer.write(Double.toString(d10));
        return this;
    }

    public JsonWriter value(long j10) throws IOException {
        if (this.quoteLongValues) {
            value(Long.toString(j10));
            return this;
        }
        requireCommaOrName();
        this.writer.write(Long.toString(j10));
        return this;
    }

    public JsonWriter value(float f10) throws IOException {
        requireCommaOrName();
        this.writer.write(Float.toString(f10));
        return this;
    }

    public JsonWriter value(double d10) throws IOException {
        if (this.quoteLongValues) {
            value(Double.toString(d10));
            return this;
        }
        requireCommaOrName();
        this.writer.write(Double.toString(d10));
        return this;
    }
}
