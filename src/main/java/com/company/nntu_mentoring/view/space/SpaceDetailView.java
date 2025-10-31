package com.company.nntu_mentoring.view.space;

import com.company.nntu_mentoring.entity.Space;
import com.company.nntu_mentoring.view.main.MainView;
import com.vaadin.flow.router.Route;
import io.jmix.flowui.view.EditedEntityContainer;
import io.jmix.flowui.view.StandardDetailView;
import io.jmix.flowui.view.ViewController;
import io.jmix.flowui.view.ViewDescriptor;

@Route(value = "spaces/:id", layout = MainView.class)
@ViewController(id = "Space_.detail")
@ViewDescriptor(path = "space-detail-view.xml")
@EditedEntityContainer("spaceDc")
public class SpaceDetailView extends StandardDetailView<Space> {
}