package com.company.nntu_mentoring.entity;

import io.jmix.core.DeletePolicy;
import io.jmix.core.entity.annotation.JmixGeneratedValue;
import io.jmix.core.entity.annotation.OnDeleteInverse;
import io.jmix.core.metamodel.annotation.JmixEntity;
import jakarta.persistence.*;

import java.util.UUID;

@JmixEntity
@Table(name = "SPACE_MEMBERSHIP", indexes = {
        @Index(name = "IDX_SPACE_MEMBERSHIP_USER", columnList = "USER_ID"),
        @Index(name = "IDX_SPACE_MEMBERSHIP_SPACE", columnList = "SPACE_ID")
})
@Entity
public class SpaceMembership {
    @JmixGeneratedValue
    @Column(name = "ID", nullable = false)
    @Id
    private UUID id;

    @OnDeleteInverse(DeletePolicy.CASCADE)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "USER_ID")
    private User user;

    @JoinColumn(name = "SPACE_ID")
    @ManyToOne(fetch = FetchType.LAZY)
    private Space space;

    @Column(name = "CONTEXT_ROLE")
    private String contextRole;

    @Column(name = "MAX_ASSIGNMENTS")
    private Integer maxAssignments;

    public Integer getMaxAssignments() {
        return maxAssignments;
    }

    public void setMaxAssignments(Integer maxAssignments) {
        this.maxAssignments = maxAssignments;
    }

    public ContextRole getContextRole() {
        return contextRole == null ? null : ContextRole.fromId(contextRole);
    }

    public void setContextRole(ContextRole contextRole) {
        this.contextRole = contextRole == null ? null : contextRole.getId();
    }

    public Space getSpace() {
        return space;
    }

    public void setSpace(Space space) {
        this.space = space;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

}