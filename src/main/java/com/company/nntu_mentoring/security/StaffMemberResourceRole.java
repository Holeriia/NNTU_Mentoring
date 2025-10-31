package com.company.nntu_mentoring.security;

import com.company.nntu_mentoring.entity.Space;
import com.company.nntu_mentoring.entity.SpaceMembership;
import com.company.nntu_mentoring.entity.User;
import io.jmix.security.model.EntityAttributePolicyAction;
import io.jmix.security.model.EntityPolicyAction;
import io.jmix.security.role.annotation.EntityAttributePolicy;
import io.jmix.security.role.annotation.EntityPolicy;
import io.jmix.security.role.annotation.ResourceRole;
import io.jmix.security.role.annotation.SpecificPolicy;
import io.jmix.securityflowui.role.annotation.MenuPolicy;
import io.jmix.securityflowui.role.annotation.ViewPolicy;

@ResourceRole(name = "StaffMemberResourceRole", code = StaffMemberResourceRole.CODE)
public interface StaffMemberResourceRole {
    String CODE = "staff-member-resource-role";

    @EntityAttributePolicy(entityClass = Space.class, attributes = "*", action = EntityAttributePolicyAction.MODIFY)
    @EntityPolicy(entityClass = Space.class, actions = EntityPolicyAction.ALL)
    void space();

    @EntityAttributePolicy(entityClass = SpaceMembership.class, attributes = "*", action = EntityAttributePolicyAction.MODIFY)
    @EntityPolicy(entityClass = SpaceMembership.class, actions = EntityPolicyAction.ALL)
    void spaceMembership();

    @EntityAttributePolicy(entityClass = User.class, attributes = {"version", "username", "firstName", "lastName", "email"}, action = EntityAttributePolicyAction.VIEW)
    @EntityPolicy(entityClass = User.class, actions = EntityPolicyAction.READ)
    void user();

    @MenuPolicy(menuIds = {"Space_.list", "SpaceMembership.list"})
    @ViewPolicy(viewIds = {"Space_.list", "SpaceMembership.list", "LoginView", "MainView", "Space_.detail"})
    void screens();

    @SpecificPolicy(resources = {"ui.loginToUi", "rest.enabled"})
    void specific();
}