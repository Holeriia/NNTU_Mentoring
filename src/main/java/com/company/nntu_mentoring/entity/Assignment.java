package com.company.nntu_mentoring.entity;

import io.jmix.core.annotation.TenantId;
import io.jmix.core.entity.annotation.JmixGeneratedValue;
import io.jmix.core.metamodel.annotation.JmixEntity;
import jakarta.persistence.*;

import java.util.UUID;

@JmixEntity
@Table(name = "ASSIGNMENT", indexes = {
        @Index(name = "IDX_ASSIGNMENT_APPLICATION", columnList = "APPLICATION_ID"),
        @Index(name = "IDX_ASSIGNMENT_MENTOR", columnList = "MENTOR_ID"),
        @Index(name = "IDX_ASSIGNMENT_EXECUTOR", columnList = "EXECUTOR_ID")
})
@Entity
public class Assignment {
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

    @JoinColumn(name = "MENTOR_ID")
    @ManyToOne(fetch = FetchType.LAZY)
    private User mentor;

    @JoinColumn(name = "EXECUTOR_ID")
    @ManyToOne(fetch = FetchType.LAZY)
    private User executor;

    @Column(name = "FINAL_TOPIC")
    private String finalTopic;

    public String getSysTenantId() {
        return sysTenantId;
    }

    public void setSysTenantId(String sysTenantId) {
        this.sysTenantId = sysTenantId;
    }

    public String getFinalTopic() {
        return finalTopic;
    }

    public void setFinalTopic(String finalTopic) {
        this.finalTopic = finalTopic;
    }

    public User getExecutor() {
        return executor;
    }

    public void setExecutor(User executor) {
        this.executor = executor;
    }

    public User getMentor() {
        return mentor;
    }

    public void setMentor(User mentor) {
        this.mentor = mentor;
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