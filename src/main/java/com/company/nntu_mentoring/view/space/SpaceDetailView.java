package com.company.nntu_mentoring.view.space;

import com.company.nntu_mentoring.entity.Space;
import com.company.nntu_mentoring.entity.User;
import com.company.nntu_mentoring.view.main.MainView;
import com.vaadin.flow.router.Route;
import io.jmix.core.security.CurrentAuthentication;
import io.jmix.flowui.view.*;
import org.springframework.beans.factory.annotation.Autowired;

@Route(value = "spaces/:id", layout = MainView.class)
@ViewController(id = "Space_.detail")
@ViewDescriptor(path = "space-detail-view.xml")
@EditedEntityContainer("spaceDc")
public class SpaceDetailView extends StandardDetailView<Space> {

    @Autowired
    private CurrentAuthentication currentAuthentication;


    //Владельцем пространства автоматически становится тот, кто его создает
    @Subscribe
    public void onInitEntity(final InitEntityEvent<Space> event) {
        Space space = event.getEntity();
        User currentUser = (User) currentAuthentication.getUser();
        space.setOwner(currentUser);
    }

}