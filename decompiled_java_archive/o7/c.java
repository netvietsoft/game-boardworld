package o7;

import com.badlogic.gdx.scenes.scene2d.Group;
/* JADX INFO: loaded from: classes5.dex */
public class c extends Group {
    @Override // com.badlogic.gdx.scenes.scene2d.Group, com.badlogic.gdx.scenes.scene2d.Actor
    public void draw(com.badlogic.gdx.graphics.g2d.a aVar, float f10) {
        setTransform((getScaleX() == 1.0f && getScaleY() == 1.0f && getRotation() == 0.0f) ? false : true);
        super.draw(aVar, f10);
    }
}
