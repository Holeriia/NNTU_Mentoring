package com.company.nntu_mentoring.view.space;

import com.company.nntu_mentoring.entity.Space;
import com.company.nntu_mentoring.view.main.MainView;
import com.vaadin.flow.router.Route;
import io.jmix.flowui.view.*;


@Route(value = "spaces", layout = MainView.class)
@ViewController(id = "Space_.list")
@ViewDescriptor(path = "space-list-view.xml")
@LookupComponent("spacesDataGrid")
@DialogMode(width = "64em")
public class SpaceListView extends StandardListView<Space> {
}