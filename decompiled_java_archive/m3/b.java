package m3;

import com.badlogic.gdx.physics.box2d.Contact;
import com.badlogic.gdx.physics.box2d.ContactImpulse;
import com.badlogic.gdx.physics.box2d.Manifold;

/* JADX INFO: loaded from: classes3.dex */
public interface b {
    void a(Contact contact, Manifold manifold);

    void b(Contact contact);

    void c(Contact contact, ContactImpulse contactImpulse);

    void d(Contact contact);
}
