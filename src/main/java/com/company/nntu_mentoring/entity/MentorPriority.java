package com.company.nntu_mentoring.entity;

import io.jmix.core.annotation.TenantId;
import io.jmix.core.entity.annotation.JmixGeneratedValue;
import io.jmix.core.metamodel.annotation.JmixEntity;
import jakarta.persistence.*;

import java.util.UUID;

@JmixEntity
@Table(name = "MENTOR_PRIORITY", indexes = {
        @Index(name = "IDX_MENTOR_PRIORITY_APPLICATION", columnList = "APPLICATION_ID"),
        @Index(name = "IDX_MENTOR_PRIORITY_PRIORITY_USER", columnList = "PRIORITY_USER_ID")
})
@Entity
public class MentorPriority {
    @JmixGeneratedValue
    @Column(name = "ID", nullable = false)
    @Id
    private UUID id;

    @TenantId
    @Column(name = "SYS_TENANT_ID")
    private String sysTenantId;

    @JoinColumn(name = "APPLICATION_ID")
    @ManyToOne(fetch = FetchType.LAZY)
    private Application application;

    @JoinColumn(name = "PRIORITY_USER_ID")
    @ManyToOne(fetch = FetchType.LAZY)
    private User priorityUser;

    @Column(name = "PRIORITY_NUMBER")
    private Integer priorityNumber;

    public String getSysTenantId() {
        return sysTenantId;
    }

    public void setSysTenantId(String sysTenantId) {
        this.sysTenantId = sysTenantId;
    }

    public Integer getPriorityNumber() {
        return priorityNumber;
    }

    public void setPriorityNumber(Integer priorityNumber) {
        this.priorityNumber = priorityNumber;
    }

    public User getPriorityUser() {
        return priorityUser;
    }

    public void setPriorityUser(User priorityUser) {
        this.priorityUser = priorityUser;
    }

    public Application getApplication() {
        return application;
    }

    public void setApplication(Application application) {
        this.application = application;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

}