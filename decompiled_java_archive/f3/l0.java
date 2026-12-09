package f3;

import android.app.Activity;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.media.AudioAttributes;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.media.SoundPool;
import com.badlogic.gdx.Files;
import com.badlogic.gdx.utils.GdxRuntimeException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class l0 implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SoundPool f65031a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AudioManager f65032b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<e0> f65033c = new ArrayList();

    public l0(Context context, c cVar) {
        this.f65031a = new SoundPool.Builder().setAudioAttributes(new AudioAttributes.Builder().setUsage(14).setContentType(4).build()).setMaxStreams(cVar.f64998p).build();
        this.f65032b = (AudioManager) context.getSystemService("audio");
        if (context instanceof Activity) {
            ((Activity) context).setVolumeControlStream(3);
        }
    }

    public MediaPlayer F() {
        MediaPlayer mediaPlayer = new MediaPlayer();
        mediaPlayer.setAudioAttributes(new AudioAttributes.Builder().setContentType(2).setUsage(14).build());
        return mediaPlayer;
    }

    @Override // d3.e
    public e3.a d(i3.a aVar) {
        i iVar = (i) aVar;
        MediaPlayer mediaPlayerF = F();
        if (iVar.r() != Files.FileType.Internal) {
            try {
                mediaPlayerF.setDataSource(iVar.e().getPath());
                mediaPlayerF.prepare();
                e0 e0Var = new e0(this, mediaPlayerF);
                synchronized (this.f65033c) {
                    this.f65033c.add(e0Var);
                }
                return e0Var;
            } catch (Exception e10) {
                throw new GdxRuntimeException("Error loading audio file: " + aVar, e10);
            }
        }
        try {
            AssetFileDescriptor assetFileDescriptorU = iVar.u();
            mediaPlayerF.setDataSource(assetFileDescriptorU.getFileDescriptor(), assetFileDescriptorU.getStartOffset(), assetFileDescriptorU.getLength());
            assetFileDescriptorU.close();
            mediaPlayerF.prepare();
            e0 e0Var2 = new e0(this, mediaPlayerF);
            synchronized (this.f65033c) {
                this.f65033c.add(e0Var2);
            }
            return e0Var2;
        } catch (Exception e11) {
            throw new GdxRuntimeException("Error loading audio file: " + aVar + "\nNote: Internal audio files must be placed in the assets directory.", e11);
        }
    }

    @Override // com.badlogic.gdx.utils.n
    public void dispose() {
        synchronized (this.f65033c) {
            try {
                Iterator it = new ArrayList(this.f65033c).iterator();
                while (it.hasNext()) {
                    ((e0) it.next()).dispose();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f65031a.release();
    }

    @Override // d3.e
    public e3.b o(i3.a aVar) {
        i iVar = (i) aVar;
        if (iVar.r() != Files.FileType.Internal) {
            try {
                SoundPool soundPool = this.f65031a;
                return new h0(soundPool, this.f65032b, soundPool.load(iVar.e().getPath(), 1));
            } catch (Exception e10) {
                throw new GdxRuntimeException("Error loading audio file: " + aVar, e10);
            }
        }
        try {
            AssetFileDescriptor assetFileDescriptorU = iVar.u();
            SoundPool soundPool2 = this.f65031a;
            h0 h0Var = new h0(soundPool2, this.f65032b, soundPool2.load(assetFileDescriptorU, 1));
            assetFileDescriptorU.close();
            return h0Var;
        } catch (IOException e11) {
            throw new GdxRuntimeException("Error loading audio file: " + aVar + "\nNote: Internal audio files must be placed in the assets directory.", e11);
        }
    }

    @Override // f3.e
    public void pause() {
        synchronized (this.f65033c) {
            try {
                for (e0 e0Var : this.f65033c) {
                    if (e0Var.isPlaying()) {
                        e0Var.pause();
                        e0Var.f65012d = true;
                    } else {
                        e0Var.f65012d = false;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f65031a.autoPause();
    }

    @Override // f3.e
    public void resume() {
        synchronized (this.f65033c) {
            for (int i10 = 0; i10 < this.f65033c.size(); i10++) {
                try {
                    if (this.f65033c.get(i10).f65012d) {
                        this.f65033c.get(i10).play();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.f65031a.autoResume();
    }

    @Override // f3.e
    public void x(e0 e0Var) {
        synchronized (this.f65033c) {
            this.f65033c.remove(this);
        }
    }
}
