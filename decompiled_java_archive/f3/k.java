package f3;

import android.opengl.GLES20;
import androidx.core.app.NotificationCompat;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;

/* JADX INFO: loaded from: classes.dex */
public class k implements com.badlogic.gdx.graphics.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f65027a = new int[1];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f65028b = new int[1];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f65029c = new int[1];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f65030d = new byte[NotificationCompat.FLAG_GROUP_SUMMARY];

    @Override // com.badlogic.gdx.graphics.d
    public void A(int i10, int i11, int i12, int i13) {
        GLES20.glViewport(i10, i11, i12, i13);
    }

    @Override // com.badlogic.gdx.graphics.d
    public void B(int i10) {
        GLES20.glEnableVertexAttribArray(i10);
    }

    @Override // com.badlogic.gdx.graphics.d
    public void C(int i10, int i11, int i12) {
        GLES20.glTexParameteri(i10, i11, i12);
    }

    @Override // com.badlogic.gdx.graphics.d
    public void D(float f10, float f11, float f12, float f13) {
        GLES20.glClearColor(f10, f11, f12, f13);
    }

    @Override // com.badlogic.gdx.graphics.d
    public void E(int i10, int i11, IntBuffer intBuffer) {
        GLES20.glGetProgramiv(i10, i11, intBuffer);
    }

    @Override // com.badlogic.gdx.graphics.d
    public void F(int i10) {
        GLES20.glDeleteProgram(i10);
    }

    @Override // com.badlogic.gdx.graphics.d
    public void G(int i10, int i11, IntBuffer intBuffer) {
        GLES20.glGetShaderiv(i10, i11, intBuffer);
    }

    @Override // com.badlogic.gdx.graphics.d
    public int H() {
        GLES20.glGenBuffers(1, this.f65027a, 0);
        return this.f65027a[0];
    }

    @Override // com.badlogic.gdx.graphics.d
    public String I(int i10) {
        return GLES20.glGetString(i10);
    }

    @Override // com.badlogic.gdx.graphics.d
    public void J(int i10, int i11, int i12) {
        GLES20.glDrawArrays(i10, i11, i12);
    }

    @Override // com.badlogic.gdx.graphics.d
    public void K(int i10) {
        int[] iArr = this.f65027a;
        iArr[0] = i10;
        GLES20.glDeleteRenderbuffers(1, iArr, 0);
    }

    @Override // com.badlogic.gdx.graphics.d
    public void L(int i10, int i11, int i12, Buffer buffer) {
        GLES20.glBufferSubData(i10, i11, i12, buffer);
    }

    @Override // com.badlogic.gdx.graphics.d
    public String M(int i10) {
        return GLES20.glGetProgramInfoLog(i10);
    }

    @Override // com.badlogic.gdx.graphics.d
    public void N(float f10) {
        GLES20.glLineWidth(f10);
    }

    @Override // com.badlogic.gdx.graphics.d
    public void O(int i10) {
        GLES20.glDeleteShader(i10);
    }

    @Override // com.badlogic.gdx.graphics.d
    public void P(int i10, int i11) {
        GLES20.glAttachShader(i10, i11);
    }

    @Override // com.badlogic.gdx.graphics.d
    public void Q(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, Buffer buffer) {
        GLES20.glTexImage2D(i10, i11, i12, i13, i14, i15, i16, i17, buffer);
    }

    @Override // com.badlogic.gdx.graphics.d
    public void R(int i10) {
        GLES20.glDisable(i10);
    }

    @Override // com.badlogic.gdx.graphics.d
    public int S() {
        return GLES20.glCreateProgram();
    }

    @Override // com.badlogic.gdx.graphics.d
    public void T(int i10) {
        int[] iArr = this.f65027a;
        iArr[0] = i10;
        GLES20.glDeleteFramebuffers(1, iArr, 0);
    }

    @Override // com.badlogic.gdx.graphics.d
    public void U(int i10, float f10) {
        GLES20.glUniform1f(i10, f10);
    }

    @Override // com.badlogic.gdx.graphics.d
    public void V(int i10, int i11) {
        GLES20.glBindTexture(i10, i11);
    }

    @Override // com.badlogic.gdx.graphics.d
    public void X(int i10, int i11, int i12, boolean z10, int i13, Buffer buffer) {
        GLES20.glVertexAttribPointer(i10, i11, i12, z10, i13, buffer);
    }

    @Override // com.badlogic.gdx.graphics.d
    public void Y(int i10) {
        GLES20.glCompileShader(i10);
    }

    @Override // com.badlogic.gdx.graphics.d
    public void Z(int i10, int i11, int i12, int i13) {
        GLES20.glBlendFuncSeparate(i10, i11, i12, i13);
    }

    @Override // com.badlogic.gdx.graphics.d
    public void a(boolean z10, boolean z11, boolean z12, boolean z13) {
        GLES20.glColorMask(z10, z11, z12, z13);
    }

    @Override // com.badlogic.gdx.graphics.d
    public void a0(int i10, int i11, float f10) {
        GLES20.glTexParameterf(i10, i11, f10);
    }

    @Override // com.badlogic.gdx.graphics.d
    public void b(int i10) {
        GLES20.glEnable(i10);
    }

    @Override // com.badlogic.gdx.graphics.d
    public int b0() {
        GLES20.glGenFramebuffers(1, this.f65027a, 0);
        return this.f65027a[0];
    }

    @Override // com.badlogic.gdx.graphics.d
    public void c(int i10, String str) {
        GLES20.glShaderSource(i10, str);
    }

    @Override // com.badlogic.gdx.graphics.d
    public String d(int i10, int i11, IntBuffer intBuffer, IntBuffer intBuffer2) {
        byte[] bArr = this.f65030d;
        GLES20.glGetActiveUniform(i10, i11, bArr.length, this.f65027a, 0, this.f65028b, 0, this.f65029c, 0, bArr, 0);
        intBuffer.put(this.f65028b[0]);
        intBuffer2.put(this.f65029c[0]);
        return new String(this.f65030d, 0, this.f65027a[0]);
    }

    @Override // com.badlogic.gdx.graphics.d
    public void d0(int i10, int i11, Buffer buffer, int i12) {
        GLES20.glBufferData(i10, i11, buffer, i12);
    }

    @Override // com.badlogic.gdx.graphics.d
    public int e() {
        GLES20.glGenTextures(1, this.f65027a, 0);
        return this.f65027a[0];
    }

    @Override // com.badlogic.gdx.graphics.d
    public int e0(int i10, String str) {
        return GLES20.glGetUniformLocation(i10, str);
    }

    @Override // com.badlogic.gdx.graphics.d
    public void f(int i10) {
        int[] iArr = this.f65027a;
        iArr[0] = i10;
        GLES20.glDeleteBuffers(1, iArr, 0);
    }

    @Override // com.badlogic.gdx.graphics.d
    public void f0(boolean z10) {
        GLES20.glDepthMask(z10);
    }

    @Override // com.badlogic.gdx.graphics.d
    public void g0(int i10, int i11, int i12) {
        GLES20.glStencilOp(i10, i11, i12);
    }

    @Override // com.badlogic.gdx.graphics.d
    public void h(int i10, int i11, int i12, boolean z10, int i13, int i14) {
        GLES20.glVertexAttribPointer(i10, i11, i12, z10, i13, i14);
    }

    @Override // com.badlogic.gdx.graphics.d
    public String h0(int i10) {
        return GLES20.glGetShaderInfoLog(i10);
    }

    @Override // com.badlogic.gdx.graphics.d
    public void i(int i10) {
        GLES20.glUseProgram(i10);
    }

    @Override // com.badlogic.gdx.graphics.d
    public int i0(int i10, String str) {
        return GLES20.glGetAttribLocation(i10, str);
    }

    @Override // com.badlogic.gdx.graphics.d
    public void j0(int i10, int i11, int i12, int i13) {
        GLES20.glScissor(i10, i11, i12, i13);
    }

    @Override // com.badlogic.gdx.graphics.d
    public void k(int i10, IntBuffer intBuffer) {
        GLES20.glGetIntegerv(i10, intBuffer);
    }

    @Override // com.badlogic.gdx.graphics.d
    public void k0(int i10) {
        int[] iArr = this.f65027a;
        iArr[0] = i10;
        GLES20.glDeleteTextures(1, iArr, 0);
    }

    @Override // com.badlogic.gdx.graphics.d
    public String l(int i10, int i11, IntBuffer intBuffer, IntBuffer intBuffer2) {
        byte[] bArr = this.f65030d;
        GLES20.glGetActiveAttrib(i10, i11, bArr.length, this.f65027a, 0, this.f65028b, 0, this.f65029c, 0, bArr, 0);
        intBuffer.put(this.f65028b[0]);
        intBuffer2.put(this.f65029c[0]);
        return new String(this.f65030d, 0, this.f65027a[0]);
    }

    @Override // com.badlogic.gdx.graphics.d
    public void l0(int i10, int i11, boolean z10, float[] fArr, int i12) {
        GLES20.glUniformMatrix4fv(i10, i11, z10, fArr, i12);
    }

    @Override // com.badlogic.gdx.graphics.d
    public void m(int i10, int i11) {
        GLES20.glBindFramebuffer(i10, i11);
    }

    @Override // com.badlogic.gdx.graphics.d
    public int m0(int i10) {
        return GLES20.glCreateShader(i10);
    }

    @Override // com.badlogic.gdx.graphics.d
    public void n(int i10) {
        GLES20.glClear(i10);
    }

    @Override // com.badlogic.gdx.graphics.d
    public void o(int i10, int i11) {
        GLES20.glUniform1i(i10, i11);
    }

    @Override // com.badlogic.gdx.graphics.d
    public void p(int i10, int i11) {
        GLES20.glBindBuffer(i10, i11);
    }

    @Override // com.badlogic.gdx.graphics.d
    public void q(int i10, int i11) {
        GLES20.glPixelStorei(i10, i11);
    }

    @Override // com.badlogic.gdx.graphics.d
    public void r(int i10) {
        GLES20.glGenerateMipmap(i10);
    }

    @Override // com.badlogic.gdx.graphics.d
    public void s(int i10) {
        GLES20.glLinkProgram(i10);
    }

    @Override // com.badlogic.gdx.graphics.d
    public void t(int i10, int i11) {
        GLES20.glBlendFunc(i10, i11);
    }

    @Override // com.badlogic.gdx.graphics.d
    public void u(int i10, int i11, int i12, int i13, int i14, int i15, int i16, Buffer buffer) {
        GLES20.glCompressedTexImage2D(i10, i11, i12, i13, i14, i15, i16, buffer);
    }

    @Override // com.badlogic.gdx.graphics.d
    public void v(int i10, FloatBuffer floatBuffer) {
        GLES20.glGetFloatv(i10, floatBuffer);
    }

    @Override // com.badlogic.gdx.graphics.d
    public void w(int i10, int i11, int i12, Buffer buffer) {
        GLES20.glDrawElements(i10, i11, i12, buffer);
    }

    @Override // com.badlogic.gdx.graphics.d
    public void x(int i10) {
        GLES20.glDisableVertexAttribArray(i10);
    }

    @Override // com.badlogic.gdx.graphics.d
    public void y(int i10, int i11, int i12) {
        GLES20.glStencilFunc(i10, i11, i12);
    }

    @Override // com.badlogic.gdx.graphics.d
    public void z(int i10, int i11, int i12, int i13) {
        GLES20.glDrawElements(i10, i11, i12, i13);
    }
}
