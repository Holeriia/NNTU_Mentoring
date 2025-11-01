package com.company.nntu_mentoring.view.spacemembership;

import com.company.nntu_mentoring.entity.SpaceMembership;
import com.company.nntu_mentoring.view.main.MainView;
import com.vaadin.flow.router.Route;
import io.jmix.flowui.view.*;


@Route(value = "space-memberships", layout = MainView.class)
@ViewController(id = "SpaceMembership.list")
@ViewDescriptor(path = "space-membership-list-view.xml")
@LookupComponent("spaceMembershipsDataGrid")
@DialogMode(width = "64em")
public class SpaceMembershipListView extends StandardListView<SpaceMembership> {
}