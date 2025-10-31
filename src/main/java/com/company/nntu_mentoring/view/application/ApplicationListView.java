package com.company.nntu_mentoring.view.application;

import com.company.nntu_mentoring.entity.Application;
import com.company.nntu_mentoring.view.main.MainView;
import com.vaadin.flow.router.Route;
import io.jmix.flowui.view.*;


@Route(value = "applications", layout = MainView.class)
@ViewController(id = "Application.list")
@ViewDescriptor(path = "application-list-view.xml")
@LookupComponent("applicationsDataGrid")
@DialogMode(width = "64em")
public class ApplicationListView extends StandardListView<Application> {
}