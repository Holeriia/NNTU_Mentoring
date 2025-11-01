package com.company.nntu_mentoring.view.spacemembership;

import com.company.nntu_mentoring.entity.SpaceMembership;
import com.company.nntu_mentoring.view.main.MainView;
import com.vaadin.flow.router.Route;
import io.jmix.flowui.view.EditedEntityContainer;
import io.jmix.flowui.view.StandardDetailView;
import io.jmix.flowui.view.ViewController;
import io.jmix.flowui.view.ViewDescriptor;

@Route(value = "space-memberships/:id", layout = MainView.class)
@ViewController(id = "SpaceMembership.detail")
@ViewDescriptor(path = "space-membership-detail-view.xml")
@EditedEntityContainer("spaceMembershipDc")
public class SpaceMembershipDetailView extends StandardDetailView<SpaceMembership> {
}