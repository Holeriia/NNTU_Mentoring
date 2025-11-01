package com.company.nntu_mentoring.view.mentorpriority;

import com.company.nntu_mentoring.entity.MentorPriority;
import com.company.nntu_mentoring.view.main.MainView;
import com.vaadin.flow.router.Route;
import io.jmix.flowui.view.EditedEntityContainer;
import io.jmix.flowui.view.StandardDetailView;
import io.jmix.flowui.view.ViewController;
import io.jmix.flowui.view.ViewDescriptor;

@Route(value = "mentor-priorities/:id", layout = MainView.class)
@ViewController(id = "MentorPriority.detail")
@ViewDescriptor(path = "mentor-priority-detail-view.xml")
@EditedEntityContainer("mentorPriorityDc")
public class MentorPriorityDetailView extends StandardDetailView<MentorPriority> {
}