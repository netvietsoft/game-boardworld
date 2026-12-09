package f3;

import android.opengl.GLES30;
import java.nio.Buffer;
import java.nio.IntBuffer;

/* JADX INFO: loaded from: classes.dex */
public class l extends k implements com.badlogic.gdx.graphics.e {
    @Override // com.badlogic.gdx.graphics.e
    public void W(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, Buffer buffer) {
        if (buffer == null) {
            GLES30.glTexImage3D(i10, i11, i12, i13, i14, i15, i16, i17, i18, 0);
        } else {
            GLES30.glTexImage3D(i10, i11, i12, i13, i14, i15, i16, i17, i18, buffer);
        }
    }

    @Override // com.badlogic.gdx.graphics.e
    public void c0(int i10, IntBuffer intBuffer) {
        GLES30.glGenVertexArrays(i10, intBuffer);
    }

    @Override // com.badlogic.gdx.graphics.e
    public void g(int i10, IntBuffer intBuffer) {
        GLES30.glDeleteVertexArrays(i10, intBuffer);
    }

    @Override // com.badlogic.gdx.graphics.e
    public void j(int i10) {
        GLES30.glBindVertexArray(i10);
    }
}
